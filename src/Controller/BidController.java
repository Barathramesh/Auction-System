package Controller;

import Model.BidOffer;
import Model.Bidding;
import Model.Product;
import Model.User;
import View.BidView;
import View.MainView;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class BidController {
    private final BidView bidView = new BidView();

    public BidController() {
    }

    public void createBid(User user, MainView mainView) {
        int product_id = bidView.getProductId();
        LocalDateTime closed_at = bidView.getClosed_at();
        Bidding.createBid(user, product_id, closed_at);
        mainView.displaySuccess();
    }

    public void placeABid(User user) {
        viewAllBiddings();

        int bid_id = bidView.getBidId();
        Bidding bidding = Bidding.getABid(bid_id);

        if(bidding == null) {
           bidView.nobidID();
           return;
        }

        double quoted_amount = bidView.getQuotedAmount();
        Bidding.placeBid(bid_id, user.getUserId(), quoted_amount);
        bidView.success();
    }

    public void viewMyPlacedBids(User user) {
        List<BidOffer> myOffers = Bidding.getBidOffersByRetailer(user.getUserId());

        if(myOffers.isEmpty()) {
            bidView.error();
        } else {
            bidView.printMsg(myOffers.size());
            for(BidOffer offer : myOffers) {
                Bidding bid = Bidding.getABid(offer.getBid_id());
                double productPrice = Product.getProductPrice(bid.getProduct_id());
                BidOffer highestOffer = Bidding.getHighestOffer(offer.getBid_id());

                double highestAmount = (highestOffer != null) ? highestOffer.getBid_amount() : 0;
                boolean isWinning = (highestOffer != null && highestOffer.getOffer_id() == offer.getOffer_id());
                String closureTime = bid.getFormattedClosureTime();

                bidView.printMyBids(offer, productPrice, highestAmount, isWinning, closureTime);
            }
        }
    }

    public void viewABid() {
        int bid_id = bidView.getBidId();
        Bidding bidding = Bidding.getABid(bid_id);
        
        if(bidding == null) {
            bidView.nobidID();
            return;
        }

        bidView.printABidding(bidding);

        List<BidOffer> offers = Bidding.getBidOffersByBidId(bid_id);
        double productPrice = Product.getProductPrice(bidding.getProduct_id());
        BidOffer winningOffer = Bidding.getHighestOffer(bid_id);
        
        bidView.descx(productPrice, bidding);
        
        if(offers.isEmpty()) {
            bidView.nobid();
        } else {
            bidView.printMsg(offers.size());

            for(BidOffer offer : offers) {
                User retailer = User.getUser(offer.getRetailer_id());
                String retailerName = retailer.getUserName();
                
                boolean isWinning = (winningOffer != null && winningOffer.getOffer_id() == offer.getOffer_id());

                bidView.print(retailerName, offer, isWinning);

            }
        }
        System.out.println();
    }

    public void viewAllBiddings() {
        List<Bidding> biddings = Bidding.getAvailableBidsForBidding();
        if(biddings.isEmpty()) {
            bidView.nobid();
        } else {
            bidView.printAllBids(biddings.size());
            for(Bidding bid : biddings) {
                double productPrice = Product.getProductPrice(bid.getProduct_id());
                BidOffer highestOffer = Bidding.getHighestOffer(bid.getBid_id());
                double highestAmount = (highestOffer != null) ? highestOffer.getBid_amount() : 0;

                bidView.printAllBids(productPrice, highestAmount, bid);
            }
        }
    }


    public void viewMyCreatedBids(User user) {
        List<Bidding> myCreatedBids = Bidding.getAllBids(user);
        if(myCreatedBids.isEmpty()) {
           bidView.nobiddings();
        } else {
            bidView.printYourBids(myCreatedBids.size());
            for(Bidding bid : myCreatedBids) {
                double productPrice = Product.getProductPrice(bid.getProduct_id());
                BidOffer highestOffer = Bidding.getHighestOffer(bid.getBid_id());
                double highestAmount = (highestOffer != null) ? highestOffer.getBid_amount() : 0;
                int winnerRetailerId = (highestOffer != null) ? highestOffer.getRetailer_id() : 0;

                bidView.printYourBids(bid, productPrice, highestAmount, winnerRetailerId);
            }
        }
    }

    public void rateBid(User user) {
        List<BidOffer> myOffers = Bidding.getBidOffersByRetailer(user.getUserId());
        List<BidOffer> offersToRate = new ArrayList<>();

        for(BidOffer offer : myOffers) {
            Bidding bid = Bidding.getABid(offer.getBid_id());
            if(bid.isBidClosed()) {
                BidOffer highest = Bidding.getHighestOffer(offer.getBid_id());

                if(highest != null && highest.getOffer_id() == offer.getOffer_id()) {
                    offersToRate.add(offer);
                    bidView.offersToRate(offer);
                }
            }
        }

        if(offersToRate.isEmpty()) {
           bidView.noWin();
            return;
        }

        int offer_id = bidView.getBidId();
        BidOffer offer = null;
        for(BidOffer o : offersToRate) {
            if(o.getOffer_id() == offer_id) {
                offer = o;
                break;
            }
        }

        if(offer != null) {
            int rating = bidView.getRating();
            String description = bidView.getRatingDescription();
            Bidding.rateBid(offer_id, user.getUserId(), rating, description);
            bidView.displayRatingSubmitted();
        }
    }

    public void viewCompletedBidsForFarmer(User farmer) {
        List<Bidding> closedBids = Bidding.getClosedBidsForFarmer(farmer.getUserId());
        if(closedBids.isEmpty()) {
            bidView.noAuction();
        } else {
            bidView.printAllBids(closedBids.size());
            for(Bidding bid : closedBids) {
                double basePrice = Product.getProductPrice(bid.getProduct_id());
                BidOffer winningOffer = Bidding.getHighestOffer(bid.getBid_id());

                User winner = User.getUser(winningOffer.getRetailer_id());
                String winnerName = winner.getUserName();
                double finalPrice = winningOffer.getBid_amount();

                bidView.printWinners(bid, basePrice, finalPrice, winnerName, winningOffer);
            }
        }
    }

    public void viewCompletedBidsForRetailer(User retailer) {
        List<BidOffer> completedOffers = Bidding.getCompletedBidsForRetailer(retailer.getUserId());
        if(completedOffers.isEmpty()) {
           bidView.noAuction();
        } else {
            bidView.printYourBids(completedOffers.size());

            for(BidOffer offer : completedOffers) {
                Bidding bid = Bidding.getABid(offer.getBid_id());
                BidOffer winningOffer = Bidding.getHighestOffer(offer.getBid_id());
                double basePrice = Product.getProductPrice(bid.getProduct_id());
                
                boolean isWinner = (winningOffer != null && winningOffer.getOffer_id() == offer.getOffer_id());
                double finalPrice = (winningOffer != null) ? winningOffer.getBid_amount() : 0;

                bidView.printWinOrLose(bid,basePrice, finalPrice, offer,isWinner);
            }
        }
    }
}
