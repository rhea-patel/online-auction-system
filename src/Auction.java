import java.util.HashMap;
import java.util.ArrayList;

public class Auction {

    // Context about this auction
    private String auctionName = null;
    private int lotStart = 0;
    private int lotEnd = 0;
    private int minIncrement = 0;
    private int state = 1;     // Use 1 for a new auction, 2 for an open auction, and 3 for a closed auction

    // Context surrounding this auction
    private HashMap<Integer, Lot> lotSet = null;    // All the lots available
    private ArrayList<Bidder> bidderSet = null;      // All the bidders in the system

    // Helper variables for the class
    private HashMap<Integer, String> naming = null;
    private boolean auctionReady = false;

    public Auction( HashMap<Integer, Lot> auctionLots, ArrayList<Bidder> allBidders, String auctionName, int firstLotNumber, int lastLotNumber, int minBidIncrement ) {
        if ((firstLotNumber > 0) && (firstLotNumber <= lastLotNumber) && (auctionName != null) && (auctionName.length() > 0) && (minBidIncrement > 0)) {
            this.auctionName = auctionName;
            this.lotStart = firstLotNumber;
            this.lotEnd = lastLotNumber;
            this.minIncrement = minBidIncrement;
            this.state = 1;
            this.lotSet = auctionLots;
            this.bidderSet = allBidders;

            naming = new HashMap<Integer, String>();
            naming.put( 1, "new" );
            naming.put( 2, "open" );
            naming.put( 3, "closed" );

            // Make the lots for the auction

            for(int i = lotStart; i <= lotEnd; i++) {
                Lot newLot = new Lot( this, allBidders, i );
                lotSet.put( i, newLot );
            }

            auctionReady = true;
        }
    }

    public boolean openAuction( ) {
        boolean opened = false;

        if (state == 1) {
            state = 2;
            opened = true;
        }

        return opened;
    }

    public boolean closeAuction( ) {
        boolean closed = false;

        if (state == 2) {
            state = 3;

            closed = true;
        }

        return closed;
    }

    public String winningBids( ) {
        String bids = null;

        bids = "";
        for(int lot = lotStart; lot <= lotEnd; lot++ ) {
            bids += lotSet.get(lot).winningBidString();
        }

        return bids;
    }

    public int getMinIncrement( ) {
        return minIncrement;
    }

    public String getStatus() {
        String status = "";
        int bids = 0;

        // Find out all the bids

        for(int lot = lotStart; lot < lotEnd; lot++ ) {
            bids += lotSet.get(lot).currentBid();
        }

        // Make the return string.

        status = auctionName + "\t" + naming.get(state) + "\t" + bids + "\n";

        return status;
    }

    public int auctionBidTotal() {
        int bids = 0;

        // Find out all the bids

        for(int lot = lotStart; lot <= lotEnd; lot++ ) {
            bids += lotSet.get(lot).currentBid();
        }

        return bids;
    }

    public boolean auctionIsReady() {
        return auctionReady;
    }

    public boolean auctionIsOpen() {
        return state == 2;
    }

    public boolean auctionIsClosed() { return state == 3; }

    public String getAuctionName() { return auctionName; }

    public int getMinLot() {
        return lotStart;
    }

    public int getMaxLot() {
        return lotEnd;
    }
}
