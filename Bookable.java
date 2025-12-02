

/**
 * 예약이 가능한지 여부를 담당하는 인터페이스이다.
 */
public interface Bookable {
	/**
	 * 예약 가능한지 여부를 반환한다.
	 * @return 예약 가능 불가능을 반환
	 */
	boolean isAvailable(); 
	/**
	 * 예약 여부를 세팅하는 과정이다.
	 * @param isAvailable 예약이 가능한지 불가능한지 설정해준다.
	 */
	void setAvailable(boolean isAvailable);
}
