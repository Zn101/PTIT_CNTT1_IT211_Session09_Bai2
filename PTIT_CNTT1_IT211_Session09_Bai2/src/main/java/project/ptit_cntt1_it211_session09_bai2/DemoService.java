package project.ptit_cntt1_it211_session09_bai2;

import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Slf4j
@Service
public class DemoService {

    public void applyDiscount(
            String userId,
            String code
    ) {

        if (code.equals("VIP")) {

            log.info(
                    "Áp dụng thành công cho user: {}",
                    userId
            );

        } else if (code.equals("EXPIRED")) {

            log.warn(
                    "Mã giảm giá đã hết hạn: {}",
                    code
            );

        } else {

            log.error(
                    "Lỗi mất kết nối DB khi check mã: {}",
                    code
            );
        }
    }
}