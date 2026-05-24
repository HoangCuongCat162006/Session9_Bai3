package org.example.session9_bai3.service;


import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Slf4j
@Service
public class InventoryService {


    public void updateStock(String productId, int qty) {
        log.info("Bắt đầu cập nhật kho cho SP: {}, SL: {}", productId, qty);

        // Giả lập logic
        if (qty < 0) {
            log.warn("Số lượng không hợp lệ: {}", qty);
        } else {
            log.info("Cập nhật kho thành công cho SP: {}", productId);
        }
    }
}
