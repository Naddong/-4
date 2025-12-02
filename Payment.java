
public class Payment {

	private double amount;	//입금받는 금액
	private String status;	//결제, 환불 상태
	
	public void pay(Reservation r, double price_nights, double amount)	
	{	
		double totalAmount = r.total(price_nights);	//Reservation class에서 전체 비용을 가져옴
		
		if(amount<totalAmount)	//전체비용보다 결제하려고 입금된 금액이 적으면
		{
			throw new PaymentException("결제금액을 다시 입력하세요");	//금액을 다시 입력해야 함
		}
		this.amount = amount;	//결제하려고 입금한 금액
		this.status = "결제완료";	//결재완료로 상태 변경
	}
	
	public void refund(Reservation r, double amount)
	{
		if(amount<=0)	//환불받을 금액이 0보다 적으면
		{
			throw new PaymentException("환불금액을 입력하세요");	//다시 입력받고
		}
		this.status = "환불완료";	//환불완료로 상태 변경
	}
	
	public String getStatus()
	{
		return status;	//현재 상태를 알려줌
	}
}
