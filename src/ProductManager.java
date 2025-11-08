import java.util.ArrayList;
import java.util.List;
import java.util.Comparator;

public class ProductManager {
    private List<Product> productList;

    public ProductManager() {
        this.productList = new ArrayList<>();
    }

    public void addProduct(Product product) {
        this.productList.add(product);
    }

    private int findIndexById(int id) {
        for (int i = 0; i < productList.size(); i++) {
            if (productList.get(i).getId() == id) {
                return i;
            }
        }
        return -1;
    }

    public boolean editProduct(int id, String newName, double newPrice) {
        int index = findIndexById(id);
        if (index != -1) {
            Product product = productList.get(index);
            product.setName(newName);
            product.setPrice(newPrice);
            return true;
        }
        return false;
    }

    public boolean deleteProduct(int id) {
        int index = findIndexById(id);
        if (index != -1) {
            productList.remove(index);
            return true;
        }
        return false;
    }

    public void displayProducts() {
        if (productList.isEmpty()) {
            System.out.println("Danh sach san pham rong.");
            return;
        }
        for (Product product : productList) {
            System.out.println(product);
        }
    }

    public void searchProductByName(String name) {
        List<Product> foundProducts = new ArrayList<>();
        for (Product product : productList) {
            if (product.getName().toLowerCase().contains(name.toLowerCase())) {
                foundProducts.add(product);
            }
        }

        if (foundProducts.isEmpty()) {
            System.out.println("Khong tim thay san pham voi ten: " + name);
        } else {
            System.out.println("Ket qua tim kiem:");
            for (Product product : foundProducts) {
                System.out.println(product);
            }
        }
    }

    public void sortProductsByPriceAsc() {
        this.productList.sort(Comparator.comparingDouble(Product::getPrice));
    }

    public void sortProductsByPriceDesc() {
        this.productList.sort(Comparator.comparingDouble(Product::getPrice).reversed());
    }
}