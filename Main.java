
import java.util.ArrayList;
import java.util.Scanner;
public class Main {
    static ArrayList<Drink> menu = new ArrayList<>();
    static Scanner sc = new Scanner(System.in);
    static int cfSeq = 1, ttSeq = 1;

    public static void main(String[] args) {
        // Dữ liệu mẫu
        menu.add(new Coffee  ("CF001", "Espresso",          35_000, "Dark"));
        menu.add(new Coffee  ("CF002", "Cappuccino",        45_000, "Medium"));
        menu.add(new Coffee  ("CF003", "Cold Brew",         50_000, "Light"));
        menu.add(new FruitTea("TT001", "Trà đào cam sả",   40_000, "Đào"));
        menu.add(new FruitTea("TT002", "Trà vải hoa nhài", 42_000, "Vải"));
        cfSeq = 4; ttSeq = 3;

        int choice;
        do {
            printMenu();
            choice = readInt("Nhập lựa chọn: ");
            System.out.println();
            switch (choice) {
                case 1 -> addDrink();
                case 2 -> showMenu();
                case 3 -> applyPromotion();
                case 4 -> deleteDrink();
                case 5 -> statistics();
                case 6 -> System.out.println("Thoát chương trình. Tạm biệt!");
                default -> System.out.println("Lựa chọn không hợp lệ.");
            }
        } while (choice != 6);

        sc.close();
    }

    // ── MENU ──────────────────────────────────
    static void printMenu() {
        System.out.println("\n╔══════════════════════════════════════════╗");
        System.out.println("║         ☕  QUẢN LÝ MENU QUÁN CÀ PHÊ  🍵  ║");
        System.out.println("╠══════════════════════════════════════════╣");
        System.out.println("║  1. Thêm món vào Menu                    ║");
        System.out.println("║  2. Hiển thị Menu                        ║");
        System.out.println("║  3. Áp dụng mã giảm giá                 ║");
        System.out.println("║  4. Xóa món                              ║");
        System.out.println("║  5. Thống kê                             ║");
        System.out.println("║  6. Thoát                                ║");
        System.out.println("╚══════════════════════════════════════════╝");
    }

    // ── 1. THÊM MÓN ───────────────────────────
    static void addDrink() {
        System.out.println("=== THÊM MÓN VÀO MENU ===");
        System.out.println("1. Cà phê");
        System.out.println("2. Trà trái cây");
        int type = readInt("Chọn loại: ");

        if (type != 1 && type != 2) { System.out.println("Loại không hợp lệ."); return; }

        String id = (type == 1)
                ? "CF" + String.format("%03d", cfSeq++)
                : "TT" + String.format("%03d", ttSeq++);

        System.out.print("Tên món: ");
        String name  = sc.nextLine().trim();
        double price = readDouble("Giá (VNĐ): ");

        if (type == 1) {
            System.out.print("Mức rang (Light/Medium/Dark): ");
            String roast = sc.nextLine().trim();
            if (roast.isEmpty()) roast = "Medium";
            menu.add(new Coffee(id, name, price, roast));
        } else {
            System.out.print("Loại trái cây: ");
            String fruit = sc.nextLine().trim();
            menu.add(new FruitTea(id, name, price, fruit));
        }
        System.out.println("✔ Đã thêm món [" + id + "] " + name);
    }

    // ── 2. HIỂN THỊ MENU ──────────────────────
    static void showMenu() {
        System.out.println("=== MENU ĐỒ UỐNG ===");
        if (menu.isEmpty()) { System.out.println("Menu chưa có món nào."); return; }

        // Header
        System.out.println("─".repeat(105));
        System.out.printf("%-4s  %-6s | %-24s | %-32s | %10s | Chi tiết%n",
                "STT", "Mã", "Tên món", "Cách pha chế", "Giá");
        System.out.println("─".repeat(105));

        long cfCount = menu.stream().filter(d -> d instanceof Coffee).count();
        long ttCount = menu.size() - cfCount;

        for (int i = 0; i < menu.size(); i++) {
            System.out.printf("%-4d  %s%n", i + 1, menu.get(i)); // đa hình toString()
        }

        System.out.println("─".repeat(105));
        System.out.printf("Tổng: %d món  (☕ Cà phê: %d | 🍵 Trà trái cây: %d)%n",
                menu.size(), cfCount, ttCount);
    }

    // ── 3. ÁP DỤNG GIẢM GIÁ (IPromotion) ─────
    static void applyPromotion() {
        System.out.println("=== ÁP DỤNG MÃ GIẢM GIÁ ===");
        if (menu.isEmpty()) { System.out.println("Menu chưa có món nào."); return; }

        System.out.println("Áp dụng giảm giá cho:");
        System.out.println("1. Toàn bộ menu");
        System.out.println("2. Chỉ Cà phê");
        System.out.println("3. Chỉ Trà trái cây");
        int scope = readInt("Chọn: ");
        if (scope < 1 || scope > 3) { System.out.println("Lựa chọn không hợp lệ."); return; }

        double pct = readDouble("Nhập % giảm giá (1–99): ");
        if (pct <= 0 || pct >= 100) { System.out.println("% giảm giá không hợp lệ."); return; }

        int count = 0;
        for (Drink d : menu) {
            boolean apply = switch (scope) {
                case 1 -> true;
                case 2 -> d instanceof Coffee;
                case 3 -> d instanceof FruitTea;
                default -> false;
            };
            if (apply) {
                double before = d.getPrice();
                d.applyDiscount(pct);           // gọi qua IPromotion (đa hình)
                System.out.printf("  %-24s: %,8.0f → %,8.0f VNĐ (−%.0f%%)%n",
                        d.getName(), before, d.getPrice(), pct);
                count++;
            }
        }
        System.out.printf("✔ Đã giảm giá %.0f%% cho %d món.%n", pct, count);
    }

    // ── 4. XÓA MÓN ────────────────────────────
    static void deleteDrink() {
        System.out.println("=== XÓA MÓN ===");
        System.out.print("Nhập mã món cần xóa: ");
        String id = sc.nextLine().trim();

        Drink found = findById(id);
        if (found == null) {
            System.out.println("✘ Không tìm thấy món với mã: " + id);
            return;
        }

        System.out.printf("Xác nhận xóa [%s] %s (%.0f VNĐ)? (y/n): ",
                found.getId(), found.getName(), found.getPrice());
        String confirm = sc.nextLine().trim();
        if (confirm.equalsIgnoreCase("y")) {
            menu.remove(found);
            System.out.println("✔ Đã xóa: " + found.getName());
        } else {
            System.out.println("Hủy thao tác.");
        }
    }

    // ── 5. THỐNG KÊ ───────────────────────────
    static void statistics() {
        System.out.println("=== THỐNG KÊ MENU ===");
        if (menu.isEmpty()) { System.out.println("Menu chưa có món nào."); return; }

        double total = 0, maxPrice = Double.MIN_VALUE, minPrice = Double.MAX_VALUE;
        Drink  maxDrink = null, minDrink = null;
        double cfTotal = 0, ttTotal = 0;
        int    cfCount = 0, ttCount = 0;

        for (Drink d : menu) {
            double p = d.getPrice();
            total += p;
            if (p > maxPrice) { maxPrice = p; maxDrink = d; }
            if (p < minPrice) { minPrice = p; minDrink = d; }
            if (d instanceof Coffee)   { cfTotal += p; cfCount++; }
            else                       { ttTotal += p; ttCount++; }
        }

        double avg   = total / menu.size();
        double cfAvg = cfCount > 0 ? cfTotal / cfCount : 0;
        double ttAvg = ttCount > 0 ? ttTotal / ttCount : 0;

        System.out.println("─".repeat(60));
        System.out.printf("  Tổng số món         : %d%n", menu.size());
        System.out.printf("  Tổng giá tất cả     : %,15.0f VNĐ%n", total);
        System.out.printf("  Giá trung bình       : %,15.0f VNĐ%n", avg);
        System.out.println("─".repeat(60));
        System.out.printf("  ☕ Cà phê (%d món)   : TB %,12.0f VNĐ%n", cfCount, cfAvg);
        System.out.printf("  🍵 Trà trái cây (%d món): TB %,9.0f VNĐ%n", ttCount, ttAvg);
        System.out.println("─".repeat(60));
        if (maxDrink != null)
            System.out.printf("  💰 Đắt nhất  : %-20s %,10.0f VNĐ%n", maxDrink.getName(), maxPrice);
        if (minDrink != null)
            System.out.printf("  🏷  Rẻ nhất   : %-20s %,10.0f VNĐ%n", minDrink.getName(), minPrice);
        System.out.println("─".repeat(60));
    }

    // ── UTILITIES ─────────────────────────────
    static Drink findById(String id) {
        for (Drink d : menu)
            if (d.getId().equalsIgnoreCase(id)) return d;
        return null;
    }

    static int readInt(String prompt) {
        while (true) {
            try {
                if (!prompt.isEmpty()) System.out.print(prompt);
                return Integer.parseInt(sc.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.print("Vui lòng nhập số nguyên. " + prompt);
            }
        }
    }

    static double readDouble(String prompt) {
        while (true) {
            try {
                if (!prompt.isEmpty()) System.out.print(prompt);
                return Double.parseDouble(sc.nextLine().trim().replace(",", ""));
            } catch (NumberFormatException e) {
                System.out.print("Vui lòng nhập số hợp lệ. " + prompt);
            }
        }
    }
}