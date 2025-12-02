import java.time.LocalDate;
import java.util.Scanner;
/**
 * 실제 작동을 담당하는 클래스
 */
public class Main {
    public static void main(String[] args) {
        Hotel hotel = new Hotel();
        Scanner sc = new Scanner(System.in);
        Payment paymentSystem = new Payment(); 

        boolean running = true;
        
        while (running) { //작동 중일동안 아래의 메시지를 무한 출력한다.
            System.out.println("\n========== 호텔 예약 시스템 ==========");
            if (hotel.getCurrentGuest() != null) {
                System.out.println("환영합니다, " + hotel.getCurrentGuest().getName() + "님!");
            }
            System.out.println("1. 로그인 / 2. 회원가입");
            System.out.println("3. 객실 조회");
            System.out.println("4. 객실 예약");
            System.out.println("5. 후기 작성 및 조회");
            System.out.println("6. 로그아웃");
            System.out.println("0. 종료");
            System.out.print("메뉴 선택 >> ");

            try {
                int menu = Integer.parseInt(sc.nextLine().trim()); //정수 값을 가져오고 아래 case에 넣는다.

                switch (menu) {
                    case 1: // 로그인
                        System.out.print("ID: "); String id = sc.nextLine().trim();
                        System.out.print("PW: "); String pw = sc.nextLine().trim();
                        hotel.login(id, pw);
                        break;
                        
                    case 2: // 회원가입
                        System.out.print("이름: "); String name = sc.nextLine().trim();
                        System.out.print("주민번호(ID용 숫자): "); int pid = Integer.parseInt(sc.nextLine().trim());
                        System.out.print("전화번호: "); String phone = sc.nextLine().trim();
                        System.out.print("이메일: "); String email = sc.nextLine().trim();
                        System.out.print("사용할 ID: "); String uid = sc.nextLine().trim();
                        System.out.print("사용할 PW: "); String upw = sc.nextLine().trim();
                        hotel.registerGuest(name, pid, phone, email, uid, upw);
                        break;

                    case 3: // 객실 조회
                        hotel.showAvailableRooms();
                        break;

                    case 4: //예약 및 결제
                        if (hotel.getCurrentGuest() == null) {
                            System.out.println(">> [알림] 로그인이 필요한 서비스입니다.");
                            break;
                        }
                        
                        // 객실 목록을 표 형태로 보여줌
                        hotel.showAvailableRooms();
                        
                        System.out.print("예약할 방 번호 입력: ");
                        int roomNum = Integer.parseInt(sc.nextLine().trim());

                        System.out.print("체크인 날짜(YYYY-MM-DD): ");
                        LocalDate inDate = LocalDate.parse(sc.nextLine().trim());
                        System.out.print("체크아웃 날짜(YYYY-MM-DD): ");
                        LocalDate outDate = LocalDate.parse(sc.nextLine().trim());

                        try {
                            // 예약 생성 시도
                            Reservation res = hotel.createReservation(roomNum, inDate, outDate);
                            Room room = hotel.getRoom(roomNum);

                            // 서비스 추가 
                            while (true) {
                                System.out.println("\n부가 서비스를 추가하시겠습니까?");
                                hotel.showServices();
                                System.out.print("추가할 서비스 번호 (없으면 0 입력): ");
                                int svcNum = Integer.parseInt(sc.nextLine().trim());
                                if (svcNum == 0) break;

                                Service selectedService = hotel.getService(svcNum - 1);
                                if (selectedService != null) {
                                    res.addService(selectedService);
                                    System.out.println(">> [" + selectedService.getName() + "] 추가됨");
                                } else {
                                    System.out.println(">> 잘못된 번호입니다.");
                                }
                            }

                            // 결제 금액 안내
                            double expectedAmount = res.total(room.getPrice());
                            System.out.println("\n==================================");
                            System.out.printf(" 총 결제 금액: %.0f원\n", expectedAmount);
                            System.out.println("==================================");

                            System.out.print("입금할 금액 입력: ");
                            double inputMoney = Double.parseDouble(sc.nextLine().trim());

                            //결제 시도 (여기서 금액 틀리면 PaymentException 발생)
                            paymentSystem.pay(res, room.getPrice(), inputMoney);

                            // 결제가 정상적으로 끝나면 예약 확정
                            if (paymentSystem.getStatus().equals("결제완료")) {
                                hotel.completeReservation(res, roomNum);
                            }

                        } catch (PaymentException e) {
                            // 결제 금액이 틀렸을 때 여기로 옴
                            System.out.println("\n!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!");
                            System.out.println("           예약 실패");
                            System.out.println("   사유: " + e.getMessage()); // "결제금액을 다시 입력하세요" 등
                            System.out.println("!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!");
                            // 여기서 break 되면 다시 메뉴 선택으로 돌아감
                            
                        } catch (RoomException e) {
                            // 날짜 중복이나 방 번호 틀렸을 때 여기로 옴
                            System.out.println("\n>> 예약 실패: " + e.getMessage());
                        }
                        
                        break;

                    case 5: // 후기
                    	System.out.println("1.조회 2.작성");
                    	int subMenu = Integer.parseInt(sc.nextLine().trim());
                    	if(subMenu == 1) hotel.showFeedbacks();
                    	else {
                    		if(hotel.getCurrentGuest() == null) {
                    			System.out.println("로그인 후 작성 가능합니다.");
                    			break;
                    		}
                    		System.out.print("평점(1~5): ");
                    		int rating = Integer.parseInt(sc.nextLine().trim());
                    		System.out.print("내용: ");
                    		String comment = sc.nextLine();
                    		hotel.addFeedback(comment, rating);
                    	}
                    	break;
                    
                    case 6:
                        if (hotel.getCurrentGuest() != null) {
                            hotel.logout(); // Hotel 클래스의 로그아웃 메서드 호출
                        } else {
                            System.out.println("이미 로그아웃 상태입니다.");
                        }
                        break;
                    
                    case 0:
                        System.out.println("시스템을 종료합니다.");
                        running = false;
                        break;
                        
                    default:
                        System.out.println("잘못된 입력입니다.");
                }

            } catch (AccountException | PaymentException | ReservationException | RoomException e) {
                System.out.println("[오류 발생] " + e.getMessage());
            } catch (Exception e) {
                System.out.println("[시스템 오류] 입력 값을 확인해주세요. " + e.getMessage());
            }
        }
        sc.close();
    }
}