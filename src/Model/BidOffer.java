package Model;

import java.time.LocalDateTime;

public class BidOffer {
    private final int offer_id;
    private final int bid_id;
    private final int retailer_id;
    private final double bid_amount;
    private final LocalDateTime created_at;
    private LocalDateTime updated_at;

    public BidOffer(int offer_id, int bid_id, int retailer_id, double bid_amount) {
        this.offer_id = offer_id;
        this.bid_id = bid_id;
        this.retailer_id = retailer_id;
        this.bid_amount = bid_amount;
        this.created_at = LocalDateTime.now();
        this.updated_at = LocalDateTime.now();
    }

    public int getOffer_id() {
        return offer_id;
    }

    public int getBid_id() {
        return bid_id;
    }

    public int getRetailer_id() {
        return retailer_id;
    }

    public double getBid_amount() {
        return bid_amount;
    }

    public LocalDateTime getCreated_at() {
        return created_at;
    }

    public void setUpdated_at(LocalDateTime updated_at) {
        this.updated_at = updated_at;
    }

    @Override
    public String toString() {
        return "BidOffer{" +
                "offer_id=" + offer_id +
                ", bid_id=" + bid_id +
                ", retailer_id=" + retailer_id +
                ", bid_amount=" + bid_amount +
                ", created_at=" + created_at +
                ", updated_at=" + updated_at +
                '}';
    }
}
