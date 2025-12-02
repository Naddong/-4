import java.time.LocalDate;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.stream.Collectors;

/**
 * 호텔 예약 시스템의 총관리 클래스입니다.
 * 여러 데이터를 중앙에서 관리하고, 로그인 과정을 제어한다.
 */
public class Hotel {
	/**
	 * 방에 관련된 배열이다.
	 */
    private ArrayList<Room> rooms;
    /**
     * 예약 상태를 저장하기 위한 배열이다.
     */
    private ArrayList<Reservation> reservations;
    /**
     * guests를 지정하기 위한 배열이다.
     */
    private ArrayList<Guest> guests;
    /**
     * 후기를 관리하기 위한 배열이다.
     */
    private ArrayList<Feedback> feedbacks;
    /**
     * 서비스를 관리하기 위한 배열이다.
     */
    private ArrayList<Service> availableServices; 
    
	/**
	 * 로그인 관리를 하기 위한 매핑이다.
	 */
    private Map<String, Account> accounts; 
    /**
     * 로그인 관리를 위한 게스트 매핑이다.
     */
    private Map<String, Guest> guestMap; 
    
    /**
     * 현재 사용중인 사용자이다.
     */
    private Guest currentGuest; 
    /**
     * 예약번호이다.
     */
    private int reservationIdCounter = 1; // 예약 번호 자동 생성

    /**
     * 호텔을 생성하는 컨스트럭터이다.
     * 각 데이터를 초기화하고 또한 객실과 서비스를 생성한다!
     */
    public Hotel() {
        rooms = new ArrayList<>();
        reservations = new ArrayList<>();
        guests = new ArrayList<>();
        feedbacks = new ArrayList<>();
        accounts = new HashMap<>();
        guestMap = new HashMap<>();
        availableServices = new ArrayList<>();
        initServices();
        initRooms(); 
    }
    
    /**
     * 서비스를 초기화하는 매소드이다.
     */
    private void initServices() {
        availableServices.add(new Service("조식 뷔페", 20000));
        availableServices.add(new Service("헬스장 이용권", 10000));
        availableServices.add(new Service("전신 스파", 150000));
        availableServices.add(new Service("미니바 무제한", 50000));
    }
    
 
	/**
	 * 방을 초기화하는 매소드이다.
	 */
    private void initRooms() {
        rooms.add(new SingleRoom(101));
        rooms.add(new SingleRoom(102));
        rooms.add(new SuiteRoom(201));
        //컨퍼런스 룸은 방의 크기가 각각 다 다르므로 가격도 다 다르게 설정하였다.
        rooms.add(new ConferenceRoom(301, "Small", 150000));
        rooms.add(new ConferenceRoom(302, "Medium", 300000)); 
        rooms.add(new ConferenceRoom(303, "Large", 800000)); 
    }
    
    /**
     * 특정 방이 해당 날짜 기간에 예약 가능한지 확인하는 메서드
     */
    public boolean isBookable(int roomNum, LocalDate newCheckIn, LocalDate newCheckOut) {
        // 저장된 모든 예약을 확인
        for (Reservation res : reservations) {
            if (res.getRoomID() != roomNum) continue; //다른방은 pass

            //날짜가 겹치는지 확인
            LocalDate existingIn = res.getCheckIN();
            LocalDate existingOut = res.getCheckOUT();

            if (newCheckIn.isBefore(existingOut) && newCheckOut.isAfter(existingIn)) {
                return false; // 예약 불가
            }
        }
        return true; // 아니라면 가능
    }

    /**
     * 회원가입을 위한 매소드이다.
     * 게스트 정보와 로그인정보를 가져와 저장해둔다.
     * @param name 이름
     * @param personalId 개인 고유 아이디
     * @param phone 휴대폰 번호
     * @param email 이메일
     * @param uid 유저아이디
     * @param upw 유저패스워드
     */
    public void registerGuest(String name, int personalId, String phone, String email, String uid, String upw) {
        Guest newGuest = new Guest(name, personalId, phone, email);
        Account newAccount = new Account(uid, upw);
        
        guests.add(newGuest);
        accounts.put(uid, newAccount);
        guestMap.put(uid, newGuest); // ID를 통해 누군지 알아내기 위함이다.
        System.out.println("회원가입 완료! 로그인 해주세요.");
    }

    /**
     * 로그인 관련 매소드이다.
     * @param uid 유저아이디
     * @param upw 유저패스워드
     * @return 로그인 성공 여부
     */
    public boolean login(String uid, String upw) {
        if (!accounts.containsKey(uid)) { //아이디가 있는지 확인한다.
            throw new AccountException("존재하지 않는 아이디입니다.");
        }
        Account acc = accounts.get(uid); //비밀번호도 맞는지 확인한다.
        acc.login(uid, upw); 
        
        if (acc.logIn()) { //로그인이 성공했으므로, 현재사용자로 바꿔준다.
            this.currentGuest = guestMap.get(uid);
            return true;
        }
        return false;
    }
    
    /**
     * 로그아웃 관련 메소드이다.
     */
    public void logout() {
        this.currentGuest = null; //로그아웃시킨다.
        System.out.println("로그아웃 되었습니다.");
    }

    /**
     * 현재 로그인 되어 있는 사람을 반환하는 매소드이다.
     * @return 로그인되어있는 사람
     */
    public Guest getCurrentGuest() {
        return currentGuest;
    }

    /**
     * 객실조회 관련 매소드이다, 예약가능한 객실 목록을 출력한다.
     * 이때 예약 가능한 것만 출력한다!
     */
    public void showAvailableRooms() {
        System.out.println("\n=== 객실 현황 및 예약 정보 ===");
        System.out.println("-------------------------------------------------------------------------------");
        // 상태 칸(%35s)을 넓게 잡았습니다.
        System.out.printf("%-6s | %-16s | %-12s | %-35s\n", "호실", "객실타입", "1박 가격", "예약 현황(월.일)");
        System.out.println("-------------------------------------------------------------------------------");
        
        for (Room r : rooms) {
            // 해당 방의 예약된 날짜 문자열을 가져옴
            String status = getBookedDatesString(r.getRoomNumber());
            
            // 표 출력
            System.out.printf("%-6d | %-16s | %-10.0f원 | %-35s\n", 
                    r.getRoomNumber(), 
                    r.getTpye(), 
                    r.getPrice(), 
                    status); // 여기에 날짜들이 찍힘
        }
        System.out.println("-------------------------------------------------------------------------------");
    }

    /**
     * 서비스의 목록을 보여주는 매소드이다.
     * 각각 서비스에는 번호가 있으며 그것을 통해 선택할 수 있다.
     */
    public void showServices() {
        System.out.println("\n--- 부가 서비스 목록 ---");
        for (int i = 0; i < availableServices.size(); i++) {
            Service s = availableServices.get(i);
            System.out.println((i + 1) + ". " + s.getName() + " (" + s.getPrice() + "원)");
        }
    }
    
    /**
     * 서비스 객체를 가져오는 매소드이다.
     * @param index 서비스 객체가 있는 인덱스
     * @return 해당 위치에 서비스 객체
     */
    public Service getService(int index) {
        if (index >= 0 && index < availableServices.size()) {
            return availableServices.get(index);
        }
        return null; 
    }
    
    /**
     * 예약 처리 관련 메소드이다. (결제전)
     * 결제 전에 로그인이 되어있는지, 객실이 있는지, 예약 가능한지를 체크해준다.
     * @param roomNumber 방번호
     * @param checkIn 체크인 날짜
     * @param checkOut 체크아웃날짜
     * @return 생성된 임시 예약 객체
     * @throws RuntimeException 로그인이 되어있지 않을때
     * @throws RoomException 방이없거나 예약이 이미 되어있는 경우
     */
    public Reservation createReservation(int roomNumber, LocalDate checkIn, LocalDate checkOut) {
        if (currentGuest == null) throw new RuntimeException("로그인이 필요합니다."); //로그인 체크
        
        if (!isBookable(roomNumber, checkIn, checkOut)) { //그 방이 이미 예약되어있는지 체크
            throw new RoomException("해당 날짜에 이미 예약이 잡혀있는 객실입니다.");
        }
        
        Room selectedRoom = null;
        for (Room r : rooms) { //객실이 있는지 체크
            if (r.getRoomNumber() == roomNumber) {
                selectedRoom = r;
                break;
            }
        }
        //방이 없거나 예약이 되어있는지 체크
        if (selectedRoom == null) throw new RoomException("존재하지 않는 객실 번호입니다.");
        if (!selectedRoom.isAvailable()) throw new RoomException("이미 예약된 객실입니다.");

       //예약을 관리하는 객체 생성
        Reservation newRes = new Reservation(
                reservationIdCounter++, 
                currentGuest.getID(), 
                selectedRoom.getRoomNumber(), 
                checkIn, 
                checkOut
        );
        
        return newRes;
    }
    
    /**
     * 결재를 한 후, 예약을 확정하는 매소드
     * 예약이 되어있다는 리스트에 추가하고, 객실의 상태를 예약불가로 바꾼다.
     * @param res 확정할 예약 객체
     * @param roomNumber 예약된 객실 번호
     */
    public void completeReservation(Reservation res, int roomNumber) {
        reservations.add(res); //예약 내역을 저장한다
        System.out.println("예약이 확정되었습니다.");
    }
    /**
     * 방 번호를 받아 객체를 반환하는 매소드
     * 가격을 조회하기 위함
     * @param roomNumber 객실 번호
     * @return 해당 방의 객체
     */
    public Room getRoom(int roomNumber) {
    	for(Room r : rooms) {
    		if(r.getRoomNumber() == roomNumber) return r;
    	}
    	return null;
    }

	/**
	 * 후기 작성 및 저장 관련 매소드
	 * @param comment 후기의 내용
	 * @param rating 평점
	 */
    public void addFeedback(String comment, int rating) {
        if (currentGuest == null) return;
        Feedback fb = new Feedback(currentGuest.getID(), comment, rating);
        feedbacks.add(fb);
        System.out.println("후기가 등록되었습니다.");
    }
    
    public void showFeedbacks() {
    	System.out.println("\n=== 고객 후기 ===");
    	for(Feedback f : feedbacks) {
    		System.out.println(f);
    	}
    }
    
    /**
     * 특정 방의 날짜에서 언제부터 언제까지 예약이 다 찼는지 알려주는 함수이다.
     * @param roomNumber 방의 번호
     * @return 그 방의 번호에 예약되어 있는 날짜
     */
    private String getBookedDatesString(int roomNumber) {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("MM.dd"); // 날짜 예쁘게 줄이기 (월.일)
        ArrayList<String> bookedRanges = new ArrayList<>();

        for (Reservation res : reservations) {
            if (res.getRoomID() == roomNumber) {
                // "체크인~체크아웃" 형태로 문자열 생성
                String range = res.getCheckIN().format(formatter) + "~" + 
                               res.getCheckOUT().format(formatter);
                bookedRanges.add(range);
            }
        }

        if (bookedRanges.isEmpty()) {
            return "예약가능"; // 예약이 하나도 없으면
        } else {
            // 예약된 날짜들을 쉼표로 연결해서 반환
            return "예약마감(" + String.join(", ", bookedRanges) + ")";
        }
    }
}