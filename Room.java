

/**
 * 여러 방 중 가장 기본이 되는 토대를 제공하는 Room 클래스이다.
 */
public abstract class Room implements Bookable {
	/**
	 * 룸의 번호를 저장하는 변수이다.
	 */
	protected int roomNumber;
	/**
	 * 룸이 무슨 타입인지 저장하는 변수이다.
	 */
	protected String type;
	/**
	 * 룸읙 가격이 얼마인지 저장하는 변수이다.
	 */
	protected double price;
	/**
	 * 예약 가능 여부를 저장하는 변수이다.
	 */
	protected boolean isAvailable;
	
	/**
	 * 값을 초기화 해주는 컨스트럭터이다.
	 * @param roomNumber 방의 번호
	 * @param type 방의 타입
	 * @param price 방의 가격
	 */
	 public Room(int roomNumber, String type, double price) {
	        this.roomNumber = roomNumber;
	        this.type = type;
	        this.price = price;
	        this.isAvailable = true;
	    }
	/**
	 * 사용 가능 여부를 반환하는 매소드이다.
	 */
	 public boolean isAvailable() {
		 return isAvailable;
	 }
	 
	/**
	 * 인터페이스를 사용하기위하여 오버라이딩해준다.
	 */
	@Override
	public void setAvailable(boolean isAvailable) {
		this.isAvailable=isAvailable;
	}
	/**
	 * 룸의 번호를 반환하는 매소드이다.
	 * @return 룸의 번호
	 */
	public int getRoomNumber() {
		return roomNumber;
	}
	/**
	 * 방이 무슨 타입의 방인지 반환하는 매소드이다.
	 * @return 방의 타입
	 */
	public String getTpye() {
		return type;
	}
	/**
	 * 방의 가격을 반환하는 매소드이다.
	 * @return 방의 가격
	 */
    public double getPrice() {
        return price;
    }
    
	/**
	 * 저장된 정보를 문자열의 형식으로 반환하는 매소드이다.
	 */
	public String toString() {
		return "호실 | "+roomNumber+"타입 | "+type+"가격 | "+price+"상태 | "+isAvailable;
	}
}
