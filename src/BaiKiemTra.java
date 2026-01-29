import java.util.Scanner;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class BaiKiemTra {
    static String[] mssvList = new String[100];
    static int size = 0;
    static Scanner scanner = new Scanner(System.in);

    static final String MSSV_REGEX = "^B\\d{7}$";

    public static void main(String[] args) {
        int choice;
        do {
            System.out.println("\n===== QUẢN LÝ MSSV =====");
            System.out.println("1. Hiển thị danh sách MSSV");
            System.out.println("2. Thêm mới MSSV");
            System.out.println("3. Cập nhật MSSV theo index");
            System.out.println("4. Xóa MSSV");
            System.out.println("5. Tìm kiếm MSSV");
            System.out.println("0. Thoát");
            System.out.println("=======================");
            System.out.print("Chọn chức năng: ");
            choice = readInt();

            switch (choice) {
                case 1:
                    hienThi();
                    break;
                case 2:
                    themMoi();
                    break;
                case 3:
                    capNhat();
                    break;
                case 4:
                    xoa();
                    break;
                case 5:
                    break;
                case 0:
                    System.out.println("Thoát chương trình");
                    break;
                default:
                    System.out.println("Lựa chọn không hợp lệ");
            }
        } while (choice != 0);
    }

    static void hienThi() {
        if (size == 0) {
            System.out.println("Danh sách MSSV đang rỗng");
            return;
        }
        System.out.println("Danh sách MSSV:");
        for (int i = 0; i < size; i++) {
            System.out.println((i + 1) + ". " + mssvList[i]);
        }
    }

    static void themMoi() {
        if (size == 100) {
            System.out.println("Mảng đã đầy không thể thêm");
            return;
        }

        String mssv;
        do {
            System.out.print("Nhập MSSV mới: ");
            mssv = scanner.nextLine();
        } while (!isValidMSSV(mssv));

        mssvList[size] = mssv;
        size++;
        System.out.println("Thêm MSSV thành công");
    }

    static void capNhat() {
        if (size == 0) {
            System.out.println("Danh sách đang rỗng");
            return;
        }

        System.out.print("Nhập index cần sửa (0 - " + (size - 1) + "): ");
        int index = readInt();

        if (index < 0 || index >= size) {
            System.out.println("Index không hợp lệ");
            return;
        }

        String newMSSV;
        do {
            System.out.print("Nhập MSSV mới: ");
            newMSSV = scanner.nextLine();
        } while (!isValidMSSV(newMSSV));

        mssvList[index] = newMSSV;
        System.out.println("Cập nhật MSSV thành công");
    }

    static void xoa() {
        if (size == 0) {
            System.out.println("Danh sách đang rỗng");
            return;
        }

        System.out.print("Nhập MSSV cần xóa: ");
        String target = scanner.nextLine();

        int index = -1;
        for (int i = 0; i < size; i++) {
            if (mssvList[i].equalsIgnoreCase(target)) {
                index = i;
                break;
            }
        }

        if (index == -1) {
            System.out.println("Không tìm thấy MSSV cần xóa");
            return;
        }

        for (int i = index; i < size - 1; i++) {
            mssvList[i] = mssvList[i + 1];
        }

        mssvList[size - 1] = null;
        size--;

        System.out.println("Xóa MSSV thành công");
    }
    static boolean isValidMSSV(String mssv) {
        Pattern pattern = Pattern.compile(MSSV_REGEX);
        Matcher matcher = pattern.matcher(mssv);

        if (!matcher.matches()) {
            System.out.println("MSSV không hợp lệ phải đúng định dạng");
            return false;
        }
        return true;
    }
    static int readInt() {
        while (true) {
            try {
                return Integer.parseInt(scanner.nextLine());
            } catch (NumberFormatException e) {
                System.out.print("Vui lòng nhập số nguyên: ");
            }
        }
    }
}
