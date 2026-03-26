package Model;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public class Bidding {

    public static HashMap<Integer, Bidding> bids = new HashMap<>();
    public static HashMap<Integer, BidOffer> bidOffers = new HashMap<>();

    public static int bidId = 1;
    public static int offerId = 1;

    private final int bid_id;
    private final int user_id;
    private final int product_id;
    private final int buyer_id;
    private final double final_price;
    private int rating;
    private String desc;
    private final LocalDateTime created_at;
    private final LocalDateTime updated_at;
    private final LocalDateTime closed_at;

    public Bidding(int bid_id, int user_id, int product_id, LocalDateTime created_at, LocalDateTime closed_at) {
        this.bid_id = bid_id;
        this.user_id = user_id;
        this.product_id = product_id;
        this.buyer_id = 0;
        this.final_price = 0;
        this.rating = 0;
        this.desc = "";
        this.created_at = created_at;
        this.updated_at = LocalDateTime.now();
        this.closed_at = closed_at;
    }


    public int getBid_id() {
        return bid_id;
    }

    public LocalDateTime getClosed_at() {
        return closed_at;
    }

    public int getUser_id() {
        return user_id;
    }

    public LocalDateTime getCreated_at() {
        return created_at;
    }

    public int getProduct_id() {
        return product_id;
    }

    public int getRating() {
        return rating;
    }

    public void setRating(int rating) {
        this.rating = rating;
    }

    public String getDesc() {
        return desc;
    }

    public void setDesc(String desc) {
        this.desc = desc;
    }
    public String toString() {
        return "Bidding{" +
                "bid_id=" + bid_id +
                ", user_id=" + user_id +
                ", product_id=" + product_id +
                ", buyer_id=" + buyer_id +
                ", final_price=" + final_price +
                ", rating=" + rating +
                ", desc='" + desc + '\'' +
                ", created_at=" + created_at +
                ", updated_at=" + updated_at +
                ", closed_at=" + closed_at +
                '}';
    }
    
    public boolean isBidActive() {
        return LocalDateTime.now().isBefore(closed_at);
    }

    public boolean isBidClosed() {
        return LocalDateTime.now().isAfter(closed_at);
    }
    
    public String getFormattedClosureTime() {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm:ss");
        return closed_at.format(formatter);
    }
    
    public String getBidStatus() {
        if(isBidActive()) {
            return "ACTIVE - Closes at: " + getFormattedClosureTime();
        } else {
            return "CLOSED";
        }
    }

    public static void createBid(User user, int productId, LocalDateTime closed_at) {
        int id = bidId++;
        Bidding bidding = new Bidding(id, user.getUserId(), productId, LocalDateTime.now(), closed_at);
        bids.put(id, bidding);
    }

    public static void placeBid(int bidId, int retailerId, double quotedAmount) {
        Bidding bidding = bids.get(bidId);
        if(bidding != null && !bidding.isBidClosed()) {
            int id = offerId++;
            BidOffer offer = new BidOffer(id, bidId, retailerId, quotedAmount);
            bidOffers.put(id, offer);
        }
    }

    public static List<BidOffer> getBidOffersByRetailer(int retailerId) {
        List<BidOffer> retailerOffers = new ArrayList<>();

        for(BidOffer offer : bidOffers.values()) {
            if(offer.getRetailer_id() == retailerId) {
                retailerOffers.add(offer);
            }
        }
        return retailerOffers;
    }

    public static List<BidOffer> getBidOffersByBidId(int bidId) {
        List<BidOffer> bidOffersList = new ArrayList<>();
        for(BidOffer offer : bidOffers.values()) {
            if(offer.getBid_id() == bidId) {
                bidOffersList.add(offer);
            }
        }
        return bidOffersList;
    }

    public static void rateBid(int offerId, int retailerId, int rating, String description) {
        if(bidOffers.containsKey(offerId)) {
            BidOffer offer = bidOffers.get(offerId);
            if(offer.getRetailer_id() == retailerId) {
                offer.setUpdated_at(LocalDateTime.now());

                Bidding bidding = bids.get(offer.getBid_id());
                if(bidding != null) {
                    bidding.setRating(rating);
                    bidding.setDesc(description);
                }
            }
        }
    }

    public static List<Bidding> getAvailableBidsForBidding() {
        List<Bidding> availableBids = new ArrayList<>();
        for(Bidding bidding : bids.values()) {
            if(!bidding.isBidClosed()) {
                availableBids.add(bidding);
            }
        }
        return availableBids;
    }

    public static List<Bidding> getAllBids(User user) {
        List<Bidding> biddings = new ArrayList<>();
        for (Bidding bidding : bids.values()) {
            if(bidding.getUser_id() == user.getUserId()){
                biddings.add(bidding);
            }
        }
        return biddings;
    }

    public static Bidding getABid(int bidId) {
        return bids.get(bidId);
    }

    public static BidOffer getHighestOffer(int bidId) {
        BidOffer highest = null;
        for(BidOffer offer : bidOffers.values()) {
            if(offer.getBid_id() == bidId) {
                if(highest == null || offer.getBid_amount() > highest.getBid_amount()) {
                    highest = offer;
                }
            }
        }
        return highest;
    }

    public static List<Bidding> getClosedBidsForFarmer(int farmerId) {
        List<Bidding> closedBids = new ArrayList<>();
        for(Bidding bid : bids.values()) {
            if(bid.getUser_id() == farmerId && bid.isBidClosed()) {
                closedBids.add(bid);
            }
        }
        return closedBids;
    }

    public static List<BidOffer> getCompletedBidsForRetailer(int retailerId) {
        List<BidOffer> completedBids = new ArrayList<>();

        for(BidOffer offer : bidOffers.values()) {
            if(offer.getRetailer_id() == retailerId) {
                Bidding bid = bids.get(offer.getBid_id());
                if(bid != null && bid.isBidClosed()) {
                    completedBids.add(offer);
                }
            }
        }
        return completedBids;
    }
}
