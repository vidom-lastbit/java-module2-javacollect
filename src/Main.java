import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        ProductManager manager = new ProductManager();
        Scanner scanner = new Scanner(System.in);
        int idCounter = 1;

        manager.addProduct(new Product(idCounter++, "iPhone 13", 20000000));
        manager.addProduct(new Product(idCounter++, "Samsung Galaxy S22", 18000000));
        manager.addProduct(new Product(idCounter++, "Oppo Reno7", 12000000));

        while (true) {
            System.out.println("\n--- MENU QUAN LY SAN PHAM (ArrayList) ---");
            System.out.println("1. Them san pham");
            System.out.println("2. Sua thong tin san pham (theo ID)");
            System.out.println("3. Xoa san pham (theo ID)");
            System.out.println("4. Hien thi danh sach san pham");
            System.out.println("5. Tim kiem san pham (theo ten)");
            System.out.println("6. Sap xep tang dan (theo gia)");
            System.out.println("7. Sap xep giam dan (theo gia)");
            System.out.println("0. Thoat");
            System.out.print("Chon chuc nang: ");

            int choice = -1;
            try {
                choice = Integer.parseInt(scanner.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Vui long nhap so.");
                continue;
            }

            switch (choice) {
                case 1:
                    System.out.print("Nhap ten san pham: ");
                    String name = scanner.nextLine();
                    System.out.print("Nhap gia san pham: ");
                    double price = 0;
                    try {
                        price = Double.parseDouble(scanner.nextLine());
                    } catch (NumberFormatException e) {
                        System.out.println("Gia khong hop le. Dat gia la 0.");
                    }
                    manager.addProduct(new Product(idCounter++, name, price));
                    System.out.println("Da them san pham.");
                    break;
                case 2:
                    System.out.print("Nhap ID san pham can sua: ");
                    int editId = Integer.parseInt(scanner.nextLine());
                    System.out.print("Nhap ten moi: ");
                    String newName = scanner.nextLine();
                    System.out.print("Nhap gia moi: ");
                    double newPrice = Double.parseDouble(scanner.nextLine());

                    if (manager.editProduct(editId, newName, newPrice)) {
                        System.out.println("Cap nhat thanh cong.");
                    } else {
                        System.out.println("Khong tim thay ID.");
                    }
                    break;
                case 3:
                    System.out.print("Nhap ID san pham can xoa: ");
                    int deleteId = Integer.parseInt(scanner.nextLine());
                    if (manager.deleteProduct(deleteId)) {
                        System.out.println("Xoa thanh cong.");
                    } else {
                        System.out.println("Khong tim thay ID.");
                    }
                    break;
                case 4:
                    System.out.println("--- Danh sach san pham ---");
                    manager.displayProducts();
                    break;
                case 5:
                    System.out.print("Nhap ten can tim: ");
                    String searchName = scanner.nextLine();
                    manager.searchProductByName(searchName);
                    break;
                case 6:
                    manager.sortProductsByPriceAsc();
                    System.out.println("Da sap xep tang dan theo gia:");
                    manager.displayProducts();
                    break;
                case 7:
                    manager.sortProductsByPriceDesc();
                    System.out.println("Da sap xep giam dan theo gia:");
                    manager.displayProducts();
                    break;
                case 0:
                    System.out.println("Tam biet!");
                    scanner.close();
                    return;
                default:
                    System.out.println("Lua chon khong hop le.");
            }
        }
    }
}