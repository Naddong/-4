import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;

public class Reservation {
	
	//호텔 숙박자의 예약번호, 아이디, 방번호, 체크인, 체크아웃 날짜, 서비스를 저장할 배열
	private int reservationID;	
	private int userID;
	private int roomID;
	private LocalDate checkIN;
	private LocalDate checkOUT;
	private ArrayList<Service> services = new ArrayList<>();
	
	public Reservation(int reservationID, int userID, int roomID, LocalDate checkIN, LocalDate checkOUT)
	{
		this.reservationID = reservationID;
		this.userID = userID;
		this.roomID = roomID;
		this.checkIN = checkIN;
		this.checkOUT = checkOUT;
	}
	
	public void addService(Service s)
	{	//서비스가 있다면 배열에 서비스를 추가
		services.add(s);
	}
	
	public double total(double price_night)
	{
		long nights = ChronoUnit.DAYS.between(checkIN, checkOUT);	//체크인과 아웃날짜를 계산하여 몇박을 하는지 계산
		if(nights<=0)	//숙박 일수가 0이하이면 날짜를 다시 입력받음
		{
			throw new ReservationException("날짜를 다시 확인해주세요");
		}
		double serviceTotal = services.stream().mapToDouble(Service::getPrice).sum();	//서비스의 가격들의 총 합을 계산
		
		return nights * price_night + serviceTotal;	//숙박하는 동안 청구되는 비용의 총 합을 반환
	}
	
	public int getRoomID() {
	    return roomID;
	}

	public LocalDate getCheckIN() {
	    return checkIN;
	}

	public LocalDate getCheckOUT() {
	    return checkOUT;
	}
	
	
}
