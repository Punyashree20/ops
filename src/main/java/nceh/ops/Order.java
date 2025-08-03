package nceh.ops;

public class Order {
	private long ordId;
	private double ordDate;
	private double odrQty;
	private long prdId;
	
	public Order(long ordId, double ordDate, double odrQty, long prdId) {
		super();
		this.ordId = ordId;
		this.ordDate = ordDate;
		this.odrQty = odrQty;
		this.prdId = prdId;
	}

	@Override
	public String toString() {
		return "Order [ordId=" + ordId + ", ordDate=" + ordDate + ", odrQty=" + odrQty + ", prdId=" + prdId + "]";
	}

}
