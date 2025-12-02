
/**
 * 컨퍼런스룸을 생성하는 클래스이다.
 */
public class ConferenceRoom extends Room{
	/**
	 * 컨퍼런스 룸을 생성하는 생성자이다.
	 * @param roomNumber 방번호
	 * @param size 방의 크기
	 * @param price 방의 가격
	 */
    public ConferenceRoom(int roomNumber, String size, double price) {
        super(roomNumber, "Conference-" + size, price); 
    }
}
