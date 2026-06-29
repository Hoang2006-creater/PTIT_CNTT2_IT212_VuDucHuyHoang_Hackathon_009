//Dưới đây là phần giải thích viết theo dạng đoạn văn và phiên bản code đã sửa.
//
//        Trước hết, nguyên nhân của lỗi là do cơ chế Default Rollback Policy của Spring. Mặc dù phương thức placeOrder() đã được đánh dấu bằng @Transactional, nhưng khi phương thức generateInvoicePdf() phát sinh IOException, Spring vẫn không thực hiện rollback giao dịch. Lý do là vì IOException thuộc nhóm Checked Exception, trong khi theo mặc định Spring chỉ tự động rollback đối với Unchecked Exception (các ngoại lệ kế thừa từ RuntimeException) và Error. Vì vậy, thao tác orderRepository.save(newOrder) vẫn được commit vào cơ sở dữ liệu, còn quá trình sinh file hóa đơn bị thất bại. Điều này dẫn đến dữ liệu không nhất quán: đơn hàng đã tồn tại trong database nhưng không có hóa đơn điện tử tương ứng, gây ra dữ liệu rác và ảnh hưởng đến quá trình đối soát kế toán.
//
//Để khắc phục vấn đề này, cần cấu hình lại annotation @Transactional bằng thuộc tính rollbackFor. Khi khai báo @Transactional(rollbackFor = IOException.class) hoặc @Transactional(rollbackFor = Exception.class), Spring sẽ coi IOException là điều kiện phải rollback transaction. Khi đó, nếu việc sinh hóa đơn PDF thất bại, toàn bộ giao dịch sẽ bị hủy, bao gồm cả thao tác lưu đơn hàng vào cơ sở dữ liệu, giúp đảm bảo tính toàn vẹn dữ liệu.
//
//Sự khác biệt giữa Checked Exception và Unchecked Exception là Checked Exception được trình biên dịch Java yêu cầu phải xử lý bằng try-catch hoặc khai báo throws, ví dụ như IOException, SQLException và ParseException. Ngược lại, Unchecked Exception là các ngoại lệ kế thừa từ RuntimeException, chẳng hạn như NullPointerException, ArithmeticException hoặc IndexOutOfBoundsException, và không bắt buộc phải xử lý khi biên dịch. Spring Boot mặc định chỉ rollback với Unchecked Exception vì các lỗi này thường là lỗi nghiêm trọng của chương trình, khiến giao dịch không thể tiếp tục an toàn. Đối với Checked Exception, Spring giả định đây có thể là những lỗi nghiệp vụ hoặc lỗi có khả năng phục hồi, nên để lập trình viên chủ động quyết định có rollback hay không thông qua thuộc tính rollbackFor.

package com.re.it212_vuduchuyhoang_hackathon.modding;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.io.IOException;

@Service
public class KeyboardOrderService {

    private final OrderRepository orderRepository;

    public KeyboardOrderService(OrderRepository orderRepository) {
        this.orderRepository = orderRepository;
    }

    // Rollback cả khi xảy ra IOException
    @Transactional(rollbackFor = IOException.class)
    public OrderConfirmation placeOrder(OrderRequest request) throws IOException {

        System.out.println("Bắt đầu xử lý đơn hàng phím cơ cho user: "
                + request.getUserId());

        Order newOrder = new Order(
                request.getUserId(),
                request.getTotalAmount(),
                "PENDING"
        );

        // Bước 1: Lưu đơn hàng vào Database
        orderRepository.save(newOrder);

        // Bước 2: Sinh hóa đơn PDF
        generateInvoicePdf(newOrder);

        return new OrderConfirmation(
                newOrder.getId(),
                "SUCCESS"
        );
    }

    private void generateInvoicePdf(Order newOrder) throws IOException {
        throw new IOException("Không thể ghi file hóa đơn PDF vào hệ thống lưu trữ");
    }
}