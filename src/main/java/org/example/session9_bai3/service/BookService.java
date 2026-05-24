package org.example.session9_bai3.service;


import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Slf4j
@Service
public class BookService {
    public void updateBook(Long bookId, String title) {
        log.info("Bắt đầu cập nhật sách: id = {}, title = {}", bookId, title);
        log.info("Cập nhật sách thành công: id = {}", bookId);
    }

    public void findBookById(Long id) {
        log.debug("Đang tìm sách với id = {}", id);
        // ...
    }
}
