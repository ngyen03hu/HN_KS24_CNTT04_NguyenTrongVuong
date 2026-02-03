import java.util.Scanner;

public class Main {
  static Scanner sc = new Scanner(System.in);
  static Student[] list = new Student[50];
  static int count = 0;

  public static void main(String[] args) {
    int choice;

    do {
      System.out.println("\n===== QUAN LY DIEM SINH VIEN =====");
      System.out.println("1. Nhap danh sach sinh vien");
      System.out.println("2. Hien thi danh sach sinh vien");
      System.out.println("3. Tim sinh vien theo hoc luc");
      System.out.println("4. Sap xep theo diem giam dan");
      System.out.println("5. Thoat");
      System.out.print("Chon: ");

      choice = sc.nextInt();
      sc.nextLine();

      switch (choice) {
        case 1:
          nhap();
          break;
        case 2:
          hienThi();
          break;
        case 3:
          timTheoHocLuc();
          break;
        case 4:
          sapXep();
          break;
        case 5:
          System.out.println("Ket thuc chuong trinh");
          break;
        default:
          System.out.println("Chon sai!");
      }
    } while (choice != 5);
  }

  // 1. Nhap sinh vien
  static void nhap() {
    System.out.print("Nhap so luong sinh vien: ");
    int n = sc.nextInt();
    sc.nextLine();

    for (int i = 0; i < n; i++) {
      System.out.println("Sinh vien " + (count + 1));

      System.out.print("Ma SV: ");
      String id = sc.nextLine();

      System.out.print("Ho ten: ");
      String name = sc.nextLine();

      System.out.print("Diem TB: ");
      double score = sc.nextDouble();
      sc.nextLine();

      list[count] = new Student(id, name, score);
      count++;
    }
  }

  // 2. Hien thi
  static void hienThi() {
    if (count == 0) {
      System.out.println("Chua co sinh vien!");
      return;
    }

    for (int i = 0; i < count; i++) {
      System.out.println(list[i]);
    }
  }

  // 3. Tim theo hoc luc
  static void timTheoHocLuc() {
    System.out.print("Nhap hoc luc can tim (Gioi/Kha/Trung Binh): ");
    String rank = sc.nextLine();

    for (int i = 0; i < count; i++) {
      if (list[i].getRank().equalsIgnoreCase(rank)) {
        System.out.println(list[i]);
      }
    }
  }

  // 4. Sap xep giam dan theo diem
  static void sapXep() {
    for (int i = 0; i < count - 1; i++) {
      for (int j = i + 1; j < count; j++) {
        if (list[i].getScore() < list[j].getScore()) {
          Student temp = list[i];
          list[i] = list[j];
          list[j] = temp;
        }
      }
    }
    System.out.println("Da sap xep xong!");
  }
}
