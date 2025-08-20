import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public class MapInventory {
    public static int getProductPrice(Map<String, Integer> inventory, String productId) {
        return inventory.getOrDefault(productId, -1);
    }

    public static List<String> getProductIdsByPrice(Map<String, Integer> inventory, int price) {
        // your code here
    List<String> result = new ArrayList<>();
    inventory.forEach((productId, productPrice) -> {
        if (productPrice == price) {
            result.add(productId);
        }
    });
    return result;
    }
}