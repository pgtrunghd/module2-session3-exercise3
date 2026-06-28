package practice;

import java.util.Scanner;

public class exercise3 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int totalEmployee = 0;
        double totalSalary = 0;
        double maxSalary = 0;
        double minSalary = 500000000;
        double totalReward = 0;
        while (true) {
            System.out.println("======== MENU =======");
            System.out.println("1. Nhập lương nhân viên");
            System.out.println("2. Hiển thị thống kê");
            System.out.println("3. Tính tổng tiền thưởng nhân viên");
            System.out.println("4. Thoát");
            System.out.print("Lựa chọn của bạn: ");
            if (!scanner.hasNextInt()) {
                System.out.println("Lựa chọn không hợp lệ, vui lòng chọn lại!");
                scanner.next();
                continue;
            }
            int choice = Integer.parseInt(scanner.nextLine());
            switch (choice) {
                case 1:
                    System.out.println("-------- Nhập lương nhân viên (nhập -1 để kết thúc) -------");
                    while (true) {
                        System.out.print("Nhập lương: ");
                        float salary = Float.parseFloat(scanner.nextLine());
                        if (salary == -1) {
                            break;
                        }

                        if (salary >= 0 && salary <= 500000000) {
                            String ranking = "-> Phân loại: ";
                            if (salary < 5000000) {
                                ranking += "Thấp";
                            } else if (salary < 15000000) {
                                ranking += "Trung bình";
                            } else if (salary < 50000000) {
                                ranking += "Khá";
                            } else {
                                ranking += "Cao";
                            }
                            System.out.println(ranking);
                            totalEmployee++;
                            totalSalary += salary;
                            if (salary < 5000000) {
                                totalReward += salary * 0.05;
                            } else if (salary < 15000000) {
                                totalReward += salary * 0.1;
                            } else if (salary < 50000000) {
                                totalReward += salary * 0.15;
                            } else if (salary < 100000000) {
                                totalReward += salary * 0.2;
                            } else {
                                totalReward += salary * 0.25;
                            }
                            if (maxSalary < salary) {
                                maxSalary = salary;
                            }
                            if (minSalary > salary) {
                                minSalary = salary;
                            }
                        } else {
                            System.err.println("Lương không hợp lệ. Nhập lại.");
                        }
                    }
                    break;
                case 2:
                    System.out.println("-------- KẾT QUẢ -------");
                    if (totalEmployee == 0) {
                        System.out.println("Chưa có dữ liệu");
                    } else {
                        System.out.printf("Số nhân viên đã nhập: %d\n", totalEmployee);
                        System.out.printf("Tổng lương: %,.0f VND\n", totalSalary);
                        System.out.printf("Lương trung bình: %,.0f VND\n", totalSalary / totalEmployee);
                        System.out.printf("Lương cao nhất: %,.0f VND\n", maxSalary);
                        System.out.printf("Lương thấp nhất: %,.0f VND\n", minSalary);
                    }
                    break;
                case 3:
                    System.out.println("-------- Tính tổng số tiền thưởng cho nhân viên -------");
                    System.out.printf("Tổng tiền thưởng nhân viên: %,.0f VND\n", totalReward);
                    break;
                case 4:
                    System.out.println("Kết thúc chương trình");
                    scanner.close();
                    System.exit(0);
                    break;
                default:
                    System.out.println("Lựa chọn không hợp lệ, vui lòng chọn lại!");
                    break;
            }
        }
    }
}
