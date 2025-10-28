package fashionista;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class GarmentOperation {
    private List<Garment> inventory = new ArrayList<>();
    private int nextId = 1001;

    public Garment addGarment(String name, String type, int stock, double price) {
        Garment g = new Garment(nextId++, name, type, stock, price);
        inventory.add(g);
        return g;
    }

    public List<Garment> listGarments() {
        return new ArrayList<>(inventory);
    }

    public Optional<Garment> findById(int id) {
        return inventory.stream().filter(g -> g.getId() == id).findFirst();
    }

    public boolean updateStock(int id, int newStock) {
        Optional<Garment> opt = findById(id);
        if (opt.isPresent()) {
            opt.get().setStock(newStock);
            return true;
        }
        return false;
    }

    public boolean processOrder(int id, int quantity) {
        Optional<Garment> opt = findById(id);
        if (opt.isPresent()) {
            Garment g = opt.get();
            if (g.getStock() >= quantity) {
                g.setStock(g.getStock() - quantity);
                return true;
            }
        }
        return false;
    }

    public boolean removeGarment(int id) {
        return inventory.removeIf(g -> g.getId() == id);
    }

    public List<Garment> search(String keyword) {
        String k = keyword.toLowerCase();
        List<Garment> result = new ArrayList<>();
        for (Garment g : inventory) {
            if (g.getName().toLowerCase().contains(k) || g.getType().toLowerCase().contains(k)) {
                result.add(g);
            }
        }
        return result;
    }
}
