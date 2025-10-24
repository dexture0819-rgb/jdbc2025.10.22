package com.human.jdbc_ex;

import com.human.jdbc_ex.DAO.*;
import com.human.jdbc_ex.DTO.*;
import com.human.jdbc_ex.DTO.Process;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.InputMismatchException;
import java.util.List;
import java.util.Scanner;

@Component
@RequiredArgsConstructor
public class ConsoleRunner implements CommandLineRunner {
    private final Scanner sc = new Scanner(System.in);
    private final EquipmentDao equipmentDao;
    private final OperatorDao operatorDao;
    private final EquipmentOperatorDao equipmentOperatorDao;
    private final WorkOrderDao workOrderDao;
    private final ProcessDao processDao;
    private final LotDao lotDao;
    private final InventoryDao inventoryDao;

    @Override
    public void run(String... args) throws Exception {
        while (true) {
            System.out.println("자동차 부품공장 MES");
            System.out.println("[1]전체조회하기");
            System.out.println("[2]검색하기");
            System.out.println("[3]삽입하기");
            System.out.println("[4]수정하기");
            System.out.println("[5]삭제하기");
            System.out.println("[6]종료");

            int sel;
            try {
                sel = sc.nextInt();
            } catch (InputMismatchException e) {
                System.out.println();
                continue;
            }

            switch (sel) {
                case 1:
                    viewAll(); break;
                case 2:
                    search(); break;
                case 3:
                    insert(); break;
                case 4:
                    update(); break;
                case 5:
                    delete(); break;
                case 6:
                    System.out.println("프로그램을 종료합니다"); System.exit(0);
                default:
                    System.out.println("메뉴 중에서 선택해주세요");
                    sc.nextLine();
            }
        }
    }

    private void viewAll() {

        while (true){
            System.out.println("[1]전체설비보기");
            System.out.println("[2]전체작업자보기");
            System.out.println("[3]가용한 설비&작업자 쌍 보기");
            System.out.println("[4]전체작업지시보기");
            System.out.println("[5]전체공정보기");
            System.out.println("[6]전체LOT보기");
            System.out.println("[7]전체재고보기");
            System.out.println("[8]뒤로가기");

            int sel;
            try {
                sel = sc.nextInt();
            } catch (InputMismatchException e) {
                System.out.println();
                return;
            }

            switch (sel) {
                case 1:
                    System.out.println("=====전체설비목록=====");
                    for(Equipment e : equipmentDao.EquipmentList())
                        System.out.println(e);
                    System.out.println("====================");
                    break;
                case 2:
                    System.out.println("=====전체작업자목록=====");
                    for(Operator e : operatorDao.operatorList())
                        System.out.println(e);
                    System.out.println("====================");
                    break;
                case 3:
                    System.out.println("=====가용설비&작업자=====");
                    for(EquipmentOperator e : equipmentOperatorDao.equipmentOperatorList())
                        System.out.println(e);
                    System.out.println("====================");
                    break;
                case 4:
                    System.out.println("====전체작업지시목록====");
                    for(WorkOrder e : workOrderDao.workOrderList())
                        System.out.println(e);
                    System.out.println("====================");
                    break;
                case 5:
                    System.out.println("======전체공정목록======");
                    for(Process e : processDao.processList())
                        System.out.println(e);
                    System.out.println("====================");
                    break;
                case 6:
                    System.out.println("======전체LOT목록======");
                    for(Lot e : lotDao.lotList())
                        System.out.println(e);
                    System.out.println("====================");
                    break;
                case 7:
                    System.out.println("======전체재고목록======");
                    for(Inventory e : inventoryDao.inventoryList())
                        System.out.println(e);
                    System.out.println("====================");
                    break;
                case 8:
                    System.out.println("메인 메뉴로 돌아갑니다");
                    return;
                default:
                    System.out.println("메뉴 중에서 선택해주세요");
                    sc.nextLine();
            }
        }

    }

    private void search() {

        while (true) {
            System.out.println("[1]LOT로 공정찾기");
            System.out.println("[2]LOT로 설비찾기");
            System.out.println("[3]LOT로 작업자찾기");
            System.out.println("[4]뒤로가기");

            int sel;
            try {
                sel = sc.nextInt();
            } catch (InputMismatchException e) {
                System.out.println();
                return;
            }

            switch (sel) {
                case 1: searchProcessByLot(); break;
                case 2: searchEquipmentByLot(); break;
                case 3: searchOperatorByLot(); break;
                case 4:
                    System.out.println("메인 메뉴로 돌아갑니다");
                    return;
                default:
                    System.out.println("메뉴 중에서 선택해주세요");
                    sc.nextLine();
            }
        }
    }

    private void insert() {

        while (true) {
            System.out.println("[1]새 작업지시");
            System.out.println("[2]새 공정");
            System.out.println("[3]새 LOT기록");
            System.out.println("[4]새 재고");
            System.out.println("[5]뒤로가기");

            int sel;
            try {
                sel = sc.nextInt();
            } catch (InputMismatchException e) {
                System.out.println();
                return;
            }

            switch (sel) {
                case 1: insertWorkOrder(); break;
                case 2: insertProcess(); break;
                case 3: insertLot(); break;
                case 4: insertInventory(); break;
                case 5:
                    System.out.println("메인 메뉴로 돌아갑니다");
                    return;
                default:
                    System.out.println("메뉴 중에서 선택해주세요");
                    sc.nextLine();
            }
        }
    }

    private void update() {

        while (true) {
            System.out.println("[1]작업지시 수정");
            System.out.println("[2]공정 수정");
            System.out.println("[3]LOT기록 수정");
            System.out.println("[4]재고 수정");
            System.out.println("[5]뒤로가기");

            int sel;
            try {
                sel = sc.nextInt();
            } catch (InputMismatchException e) {
                System.out.println();
                return;
            }

            switch (sel) {
                case 1: updateWorkOrder(); break;
                case 2: updateProcess(); break;
                case 3: updateLot(); break;
                case 4: updateInventory(); break;
                case 5:
                    System.out.println("메인 메뉴로 돌아갑니다");
                    return;
                default:
                    System.out.println("메뉴 중에서 선택해주세요");
                    sc.nextLine();
            }
        }
    }

    private void delete() {

        while (true) {
            System.out.println("[1]작업지시 삭제");
            System.out.println("[2]공정 삭제");
            System.out.println("[3]LOT기록 삭제");
            System.out.println("[4]재고 삭제");
            System.out.println("[5]뒤로가기");

            int sel;
            try {
                sel = sc.nextInt();
            } catch (InputMismatchException e) {
                System.out.println();
                return;
            }

            switch (sel) {
                case 1: deleteWorkOrder(); break;
                case 2: deleteProcess(); break;
                case 3: deleteLot(); break;
                case 4: deleteInventory(); break;
                case 5:
                    System.out.println("메인 메뉴로 돌아갑니다");
                    return;
                default:
                    System.out.println("메뉴 중에서 선택해주세요");
                    sc.nextLine();
            }
        }
    }

    private void searchProcessByLot() {
        System.out.print("Lot ID : ");
        Lot lot = lotDao.searchLot(sc.next());
        if (lot != null) {
            Process process = processDao.searchProcess(lot.getProcessId());
            if (process != null) {
                System.out.println("======공정검색결과======");
                System.out.println(process);
            }
            else System.out.println("공정이 존재하지 않습니다");
        }
        else System.out.println("Lot가 존재하지 않습니다");
    }

    private void searchEquipmentByLot() {
        System.out.print("Lot ID : ");
        Lot lot = lotDao.searchLot(sc.next());
        if (lot != null) {
            Process process = processDao.searchProcess(lot.getProcessId());
            if (process != null) {
                Equipment equipment = equipmentDao.searchEquipment(process.getEquipmentId());
                if (equipment != null) {
                    System.out.println("======설비검색결과======");
                    System.out.println(equipment);
                }
                else System.out.println("설비가 존재하지 않습니다");
            }
            else System.out.println("공정이 존재하지 않습니다");
        }
        else System.out.println("Lot가 존재하지 않습니다");
    }

    private void searchOperatorByLot() {
        System.out.print("Lot ID : ");
        Lot lot = lotDao.searchLot(sc.next());
        if (lot != null) {
            Process process = processDao.searchProcess(lot.getProcessId());
            if (process != null) {
                Operator operator = operatorDao.searchOperator(process.getOperatorId());
                if (operator != null) {
                    System.out.println("=====작업자검색결과=====");
                    System.out.println(operator);
                }
                else System.out.println("작업자가 존재하지 않습니다");
            }
            else System.out.println("공정이 존재하지 않습니다");
        }
        else System.out.println("Lot가 존재하지 않습니다");
    }

    private void insertWorkOrder() {
        System.out.println("============ 작업지시정보 신규 등록 =============");
        System.out.print("작업지시ID : ");
        sc.nextLine();
        String work_order_id = sc.nextLine();
        System.out.print("제품ID : ");
        String product_id = sc.nextLine();

        // 날짜 포맷 정의
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");
        // 작업지시일자 입력
        LocalDateTime order_date = null;
        while (order_date == null) {
            try {
                System.out.print("작업지시일자 (예: 2025-10-23 14:30): ");
                String orderDateStr = sc.nextLine();
                order_date = LocalDateTime.parse(orderDateStr, formatter);
            } catch (Exception e) {
                System.out.println("날짜 형식이 잘못되었습니다. 다시 입력해주세요.");
            }
        }
        // 작업기한 입력
        LocalDateTime due_date = null;
        while (due_date == null) {
            try {
                System.out.print("작업기한 (예: 2025-10-30 18:00): ");
                String dueDateStr = sc.nextLine();
                due_date = LocalDateTime.parse(dueDateStr, formatter);
            } catch (Exception e) {
                System.out.println("날짜 형식이 잘못되었습니다. 다시 입력해주세요.");
            }
        }
        // 작업량 입력
        Integer quantity = null;
        while (quantity == null) {
            try {
                System.out.print("작업량: ");
                quantity = Integer.parseInt(sc.nextLine());
            } catch (Exception e) {
                System.out.println("숫자 형식이 잘못되었습니다. 다시 입력해주세요.");
            }
        }
        // WorkOrder 객체 생성 후 DB에 등록
        WorkOrder workOrder = new WorkOrder(work_order_id, product_id, order_date, due_date, quantity);
        boolean isSuccess = workOrderDao.insertWorkOrder(workOrder);
        System.out.println("정보 입력 : " + (isSuccess ? "성공" : "실패"));
    }

    private void insertProcess() {
        System.out.println("============ 공정정보 신규 등록 =============");
        System.out.print("공정ID : ");
        int process_id = sc.nextInt();
        sc.nextLine();
        System.out.print("제품ID : ");
        String product_id = sc.nextLine();
        System.out.print("작업지시ID : ");
        String work_order_id = sc.nextLine();
        System.out.print("작업자ID : ");
        String operator_id = sc.nextLine();
        System.out.print("설비ID : ");
        String equipment_id = sc.nextLine();

        // 날짜 포맷 정의
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");
        // 공정시작일 입력
        LocalDateTime start_time = null;
        while (start_time == null) {
            try {
                System.out.print("공정 시작일자 (예: 2025-10-23 14:30): ");
                String orderDateStr = sc.nextLine();
                start_time = LocalDateTime.parse(orderDateStr, formatter);
            } catch (Exception e) {
                System.out.println("날짜 형식이 잘못되었습니다. 다시 입력해주세요.");
            }
        }
        // 공정종료일 입력
        LocalDateTime end_time = null;
        while (end_time == null) {
            try {
                System.out.print("공장 종료일자 (예: 2025-10-30 18:00): ");
                String dueDateStr = sc.nextLine();
                end_time = LocalDateTime.parse(dueDateStr, formatter);
            } catch (Exception e) {
                System.out.println("날짜 형식이 잘못되었습니다. 다시 입력해주세요.");
            }
        }
        System.out.print("공정 종류 : ");
        String process_type = sc.nextLine();

        // WorkOrder 객체 생성 후 DB에 등록
        Process process = new Process(process_id,product_id,work_order_id,operator_id,equipment_id,start_time,end_time,process_type);
        boolean isSuccess = processDao.insertProcess(process);
        System.out.println("정보 입력 : " + (isSuccess ? "성공" : "실패"));
    }

    private void insertLot() {
        System.out.println("============ LOT 신규 등록 =============");
        System.out.print("제조 단위 ID: ");
        sc.nextLine();
        String lot_no = sc.nextLine();
        System.out.print("제품ID : ");
        String product_id = sc.nextLine();
        System.out.print("공정ID : ");
        int process_id = sc.nextInt();


        // WorkOrder 객체 생성 후 DB에 등록
        Lot lot = new Lot(lot_no,product_id,process_id);
        boolean isSuccess = lotDao.insertLot(lot);
        System.out.println("LOT정보 입력 : " + (isSuccess ? "성공" : "실패"));
    }

    private void insertInventory() {
        System.out.println("============ 재고 신규 등록 =============");
        System.out.print("재고 ID: ");
        sc.nextLine();
        String inventory_id = sc.nextLine();
        System.out.print("제품ID : ");
        String product_id = sc.nextLine();
        System.out.print("LOT 번호 : ");
        String lot_no = sc.nextLine();
        System.out.print("수량 : ");
        int quantity = sc.nextInt();
        System.out.print("단위 : ");
        sc.nextLine();
        String unit = sc.nextLine();
        System.out.print("저장 위치 : ");
        String location = sc.nextLine();
        System.out.print("재고 상태 : ");
        String status = sc.nextLine();
        System.out.print("비고 : ");
        String remarks = sc.nextLine();

        // 날짜 포맷 정의
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");
        // 업데이트 날짜 입력
        LocalDateTime last_update = null;
        while (last_update == null) {
            try {
                System.out.print("마지막 업데이트 (예: 2025-10-23 14:30): ");
                String orderDateStr = sc.nextLine();
                last_update = LocalDateTime.parse(orderDateStr, formatter);
            } catch (Exception e) {
                System.out.println("날짜 형식이 잘못되었습니다. 다시 입력해주세요.");
            }
        }

        // WorkOrder 객체 생성 후 DB에 등록
        Inventory inventory = new Inventory(inventory_id,product_id,lot_no,quantity,unit,location,status,last_update,remarks);
        boolean isSuccess = inventoryDao.insertInventory(inventory);
        System.out.println("재고정보 입력 : " + (isSuccess ? "성공" : "실패"));
    }

    private void updateWorkOrder() {
        System.out.println("============ 작업지시 정보 수정 =============");
        System.out.print("수정할 작업지시 ID 입력: ");
        sc.nextLine();
        String workOrderId = sc.nextLine();
        System.out.print("새 제품ID: ");
        String productId = sc.nextLine();

        // 날짜 포맷 정의
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");
        // 작업지시일자 입력
        LocalDateTime orderDate = null;
        while (orderDate == null) {
            try {
                System.out.print("새 작업지시일자 (예: 2025-10-23 14:30): ");
                String orderDateStr = sc.nextLine();
                orderDate = LocalDateTime.parse(orderDateStr, formatter);
            } catch (Exception e) {
                System.out.println("날짜 형식이 잘못되었습니다. 다시 입력해주세요.");
            }
        }
        // 작업기한 입력
        LocalDateTime dueDate = null;
        while (dueDate == null) {
            try {
                System.out.print("새 작업기한 (예: 2025-10-30 18:00): ");
                String dueDateStr = sc.nextLine();
                dueDate = LocalDateTime.parse(dueDateStr, formatter);
            } catch (Exception e) {
                System.out.println("날짜 형식이 잘못되었습니다. 다시 입력해주세요.");
            }
        }
        // 작업량 입력
        Integer quantity = null;
        while (quantity == null) {
            try {
                System.out.print("새 작업량: ");
                quantity = Integer.parseInt(sc.nextLine());
            } catch (Exception e) {
                System.out.println("숫자 형식이 잘못되었습니다. 다시 입력해주세요.");
            }
        }

        // WorkOrder 객체 생성 후 DB 수정
        WorkOrder workOrder = new WorkOrder(workOrderId, productId, orderDate, dueDate, quantity);
        boolean isSuccess = workOrderDao.updateWorkOrder(workOrder);

        System.out.println("작업지시 정보 수정 " + (isSuccess ? "성공" : "실패"));
    }

    private void updateProcess() {
        System.out.println("============ 공정 정보 수정 =============");

        System.out.print("수정할 공정 ID 입력: ");
        int process_id = sc.nextInt();

        System.out.print("수정할 제품 ID 입력: ");
        sc.nextLine();
        String product_id = sc.nextLine();

        System.out.print("수정할 작업지시 ID 입력: ");
        String work_order_id = sc.nextLine();

        System.out.print("새 작업자 ID: ");
        String operator_id = sc.nextLine();

        System.out.print("새 설비 ID: ");
        String equipment_id = sc.nextLine();

        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");
        LocalDateTime start_time = null;
        while (start_time == null) {
            try {
                System.out.print("새 공정 시작일 (예: 2025-10-23 14:30): ");
                String startTimeStr = sc.nextLine();
                start_time = LocalDateTime.parse(startTimeStr, formatter);
            } catch (Exception e) {
                System.out.println("날짜 형식이 잘못되었습니다. 다시 입력해주세요.");
            }
        }

        LocalDateTime end_time = null;
        while (end_time == null) {
            try {
                System.out.print("새 공정 종료일 (예: 2025-10-30 18:00): ");
                String endTimeStr = sc.nextLine();
                end_time = LocalDateTime.parse(endTimeStr, formatter);
            } catch (Exception e) {
                System.out.println("날짜 형식이 잘못되었습니다. 다시 입력해주세요.");
            }
        }
        System.out.print("새 공정 종류: ");
        String process_type = sc.nextLine();

        Process process = new Process(process_id,product_id,work_order_id,operator_id,equipment_id,start_time,end_time,process_type);
        boolean isSuccess = processDao.updateProcess(process); // DAO 이름 및 메서드명 가정

        System.out.println("공정 정보 수정 " + (isSuccess ? "성공" : "실패"));
    }

    private void updateLot() {
        System.out.println("============ LOT 정보 수정 =============");
        System.out.print("수정할 Lot NO 입력: ");
        sc.nextLine();
        String lot_no = sc.nextLine();
        System.out.print("제품 ID: ");
        String product_Id = sc.nextLine();
        System.out.print("공정 ID: ");
        int process_Id = sc.nextInt();


        // WorkOrder 객체 생성 후 DB 수정
        Lot lot = new Lot(lot_no,product_Id,process_Id);
        boolean isSuccess = lotDao.updateLot(lot);

        System.out.println("LOR 정보 수정 " + (isSuccess ? "성공" : "실패"));
    }

    private void updateInventory() {
        System.out.println("============  재고정보 수정 =============");
        System.out.print("수정할 재고 ID 입력: ");
        sc.nextLine();
        String inventory_id = sc.nextLine();
        System.out.print("제품 ID: ");
        String product_Id = sc.nextLine();
        System.out.print("LOT 번호: ");
        String lot_no = sc.nextLine();
        System.out.print("수량 : ");
        int quantity = sc.nextInt();
        System.out.print("단위 : ");
        sc.nextLine();
        String unit = sc.nextLine();
        System.out.print("저장위치 : ");
        String location = sc.nextLine();
        System.out.print("재고 상태 : ");
        String status = sc.nextLine();

        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");
        LocalDateTime last_update = null;
        while (last_update == null) {
            try {
                System.out.print("마지막 업데이트 기한 (예: 2025-10-30 18:00): ");
                String lastDateStr = sc.nextLine();
                last_update = LocalDateTime.parse(lastDateStr, formatter);
            } catch (Exception e) {
                System.out.println("날짜 형식이 잘못되었습니다. 다시 입력해주세요.");
            }
        }

        System.out.print("비고 : ");
        String remarks = sc.nextLine();

        // WorkOrder 객체 생성 후 DB 수정
        Inventory inventory = new Inventory(inventory_id,product_Id,lot_no,quantity,unit,location,status,last_update,remarks);
        boolean isSuccess = inventoryDao.updateInventory(inventory);

        System.out.println(" 재고정보 수정 " + (isSuccess ? "성공" : "실패"));
    }

    private void deleteWorkOrder() {
        System.out.println("============ 작업 정보 삭제 =============");
        System.out.print("삭제할 작업지시번호 입력: ");
        sc.nextLine();
        String workOrderId = sc.nextLine();

        boolean isSuccess = workOrderDao.deleteWorkOrder(workOrderId);
        System.out.println("작업 정보 삭제 " + (isSuccess ? "성공 " : "실패 "));
    }

    private void deleteProcess() {
        System.out.println("============  공정정보 삭제 =============");
        System.out.print("삭제할 공정 입력: ");
        int processId = sc.nextInt();

        boolean isSuccess = processDao.deleteProcess(processId);
        System.out.println("공정정보 삭제 " + (isSuccess ? "성공 " : "실패 "));
    }

    private void deleteLot() {
        System.out.println("============ LOT정보 삭제 =============");
        System.out.print("LOT 입력: ");
        sc.nextLine();
        String lotno = sc.nextLine();

        boolean isSuccess = lotDao.deleteLot(lotno);
        System.out.println("LOT정보 삭제 " + (isSuccess ? "성공 " : "실패 "));
    }

    private void deleteInventory() {
        System.out.println("============ 재고정보 삭제 =============");
        System.out.print("재고 ID입력: ");
        sc.nextLine();
        String inventory_id = sc.nextLine();

        boolean isSuccess = inventoryDao.deleteInventory(inventory_id);
        System.out.println("재고정보 삭제 " + (isSuccess ? "성공 " : "실패 "));
    }
}
