package ra.edu.bai3_session9.service;

import lombok.extern.slf4j.Slf4j;

@Slf4j
public class InventoryService {
    public void updateStock(String productId, int qty) {
        // Parameterized logging thay vì toán tử +
        log.info("Bắt đầu cập nhật kho cho SP: {}, SL: {}", productId, qty);
    }
}
