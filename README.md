Prompt phần 1:
Prompt phần 1:
package com.re.it212_vuduchuyhoang_hackathon.checkout; public class KeyboardModdingService { public Quotation caluculateModdingCost(KeyboardOrder order){ double total = 0; System.out.print("Bat dau tinh toan chi phi custom cho kit:"+order.getKitName()); for (ModService mod: order.getService()){ String type = mod.getType(); if (type.equals("LUBE_SWITCH")) { total += 3000 * mod.getQuantity(); System.out.println("Đang apply mỡ bôi trơn Krytox 205g0 cho switch..."); } else if (type.equals("TAPE_MOD")) { total+=50000; System.out.println("Đang dán 3 lớp Tempest Tape Mod vào PCB..."); } else if (type.equals("CASE_FOAM")) { total+=100000; System.out.println("Đang cắt và lót Poron foam vào đáy case..."); } else if (type.equals("SOLDERING")) { total+=5000*mod.getQuantity(); System.out.println("Đang hàn switch trực tiếp lên mạch mạch hàn (Solder PCB)..."); }else { throw new RuntimeException("Dịch vụ mod này chưa được xưởng hỗ trợ"); } } return new Quotation(order.getId(),total,"DRAFT"); } } **Vai trò:** Bạn là một Kiến trúc sư Phần mềm (Software Architect) và lập trình viên Java Senior, có nhiều kinh nghiệm áp dụng các nguyên lý SOLID và Design Pattern trong các dự án Java Enterprise.

**Bối cảnh:** Tôi đang phát triển hệ thống **KeebMaster Platform**. Trong module tính chi phí dịch vụ custom bàn phím cơ (`KeyboardModdingService`), phương thức `calculateModdingCost()` đang sử dụng chuỗi câu lệnh `if-else` để xử lý từng loại dịch vụ mod như `LUBE_SWITCH`, `TAPE_MOD`, `CASE_FOAM` và `SOLDERING`. Thiết kế này vi phạm nghiêm trọng nguyên lý **Open/Closed Principle (OCP)** vì mỗi khi bổ sung một dịch vụ mod mới, lập trình viên phải chỉnh sửa trực tiếp phương thức `calculateModdingCost()`, làm tăng rủi ro phát sinh lỗi và giảm khả năng bảo trì.

**Nhiệm vụ:**

1. Phân tích nguyên nhân vì sao đoạn mã hiện tại vi phạm nguyên lý **Open/Closed Principle** trong SOLID.
2. Refactor toàn bộ thiết kế bằng **Strategy Pattern** (hoặc một Design Pattern phù hợp hơn nếu có lý do hợp lý).
3. Mỗi dịch vụ mod (LUBE_SWITCH, TAPE_MOD, CASE_FOAM, SOLDERING...) phải được cài đặt thành một **Strategy Class** độc lập.
4. Thiết kế một **Factory** hoặc **Strategy Registry** để quản lý và cung cấp Strategy tương ứng theo từng loại dịch vụ.
5. Chỉnh sửa `KeyboardModdingService` để chỉ còn nhiệm vụ lấy Strategy và gọi thực thi, **không còn bất kỳ câu lệnh `if-else` hoặc `switch-case` nào** trong vòng lặp xử lý.
6. Chứng minh rằng khi bổ sung một dịch vụ mới (ví dụ: `FORCE_BREAK_MOD`, `PE_FOAM`, `FILM_SWITCH`), chỉ cần tạo thêm một Strategy Class mới và đăng ký vào Factory/Registry mà **không cần sửa đổi mã nguồn của `KeyboardModdingService`**.

**Yêu cầu kỹ thuật:**

* Sử dụng Java hướng đối tượng.
* Áp dụng đúng nguyên lý **SOLID**, đặc biệt là **Open/Closed Principle**.
* Tuân thủ các nguyên tắc Clean Code (đặt tên rõ ràng, trách nhiệm đơn nhất, dễ bảo trì).
* Nếu sử dụng Spring Boot, có thể tận dụng Dependency Injection để tự động quản lý các Strategy.
* Thiết kế phải dễ mở rộng khi số lượng dịch vụ mod tăng trong tương lai.

**Định dạng đầu ra:**

1. Phân tích vấn đề của đoạn mã hiện tại.
2. Giải thích lý do lựa chọn Strategy Pattern.
3. Minh họa sơ đồ lớp (Class Diagram) bằng PlantUML hoặc ASCII (nếu cần).
4. Cung cấp đầy đủ mã nguồn của:

  * Interface Strategy.
  * Các lớp Strategy cụ thể.
  * Factory hoặc Strategy Registry.
  * KeyboardModdingService sau khi refactor.
5. Giải thích cách thêm một dịch vụ mod mới mà không phải chỉnh sửa `KeyboardModdingService`.
6. Kết luận, chứng minh rằng thiết kế mới đã tuân thủ nguyên lý **Open/Closed Principle** và có khả năng mở rộng, bảo trì tốt hơn so với thiết kế ban đầu.


Prompt phần 2 :
package com.re.it212_vuduchuyhoang_hackathon.modding; import org.hibernate.query.Order; import org.springframework.stereotype.Service; import org.springframework.transaction.annotation.Transactional; import java.io.IOException; @Service public class KeyboardOrderService { private final OrderRepository orderRepository; public KeyboardOrderService(OrderRepository orderRepository) { this.orderRepository = orderRepository; } //Annotation quản lý giao dịch của Spring @Transactional public OrderConfirmation placeOrder(OrderRequest request) throws IOException{ System.out.println("Bắt đầu xử lý đơn hàng phím cơ cho user:"+request.getUserId()); Order newOrder = new Order(request.getUserId(),request.getTotalAmount(),"PEDING"); // Bước 1 : Lưu đơn hàng vào Database Mysql orderRepository.save(newOrder); // Bước 2: Giả lập tiến trình sinh file hóa đơn PDF và lưu xuống ổ đĩa generateInvoicePdf(newOrder); return new OrderConfirmation(newOrder.getId(),"SUCCESS"); } private void generateInvoicePdf(Order newOrder) throws IOException { throw new IOException("Không thể ghi file hóa đơn PDF vào hệ thống lưu trữ") } } **Vai trò:** Bạn là một Kiến trúc sư Phần mềm (Software Architect) và chuyên gia Java Spring Boot, có nhiều kinh nghiệm về Transaction Management, Spring Data JPA và xử lý giao dịch trong các hệ thống thương mại điện tử.

**Bối cảnh:** Tôi đang phát triển module **chốt đơn hàng** cho dự án **KeebMaster Platform** bằng Spring Boot. Trong phương thức `placeOrder()`, hệ thống thực hiện hai tác vụ trong cùng một giao dịch:

* Bước 1: Lưu thông tin đơn hàng vào cơ sở dữ liệu MySQL thông qua `orderRepository.save(newOrder)`.
* Bước 2: Sinh file hóa đơn điện tử PDF bằng phương thức `generateInvoicePdf(newOrder)`.

Tuy nhiên, khi `generateInvoicePdf()` phát sinh `IOException`, hệ thống báo lỗi nhưng đơn hàng vẫn được lưu thành công vào cơ sở dữ liệu. Điều này làm dữ liệu trở nên không nhất quán vì tồn tại đơn hàng nhưng không có hóa đơn điện tử tương ứng, gây ảnh hưởng đến quy trình đối soát kế toán.

**Nhiệm vụ:**

1. Phân tích nguyên nhân gốc rễ của lỗi dựa trên cơ chế **Default Rollback Policy** của Spring Transaction.
2. Giải thích vì sao `@Transactional` không thực hiện rollback khi phát sinh `IOException`.
3. Phân tích sự khác biệt giữa **Checked Exception** và **Unchecked Exception** trong Java, đồng thời giải thích cách Spring Boot xử lý từng loại Exception trong Transaction.
4. Giải thích vì sao Spring Boot mặc định chỉ rollback đối với `RuntimeException` và `Error`, nhưng không rollback đối với các Checked Exception như `IOException`.
5. Đề xuất giải pháp cấu hình lại `@Transactional` để bắt buộc rollback khi xảy ra `IOException`, đồng thời giải thích ý nghĩa của thuộc tính `rollbackFor`.
6. Refactor lại đoạn mã nguồn để khi `generateInvoicePdf()` ném ra `IOException`, toàn bộ giao dịch sẽ bị rollback và dữ liệu trong cơ sở dữ liệu được khôi phục về trạng thái ban đầu.
7. Minh họa luồng thực thi **trước khi sửa** và **sau khi sửa** để chứng minh rằng dữ liệu luôn nhất quán sau khi áp dụng giải pháp.

**Yêu cầu kỹ thuật:**

* Sử dụng Spring Boot và Spring Transaction Management.
* Không thay đổi logic nghiệp vụ của phương thức `placeOrder()`, chỉ điều chỉnh cơ chế quản lý Transaction.
* Giải pháp phải đảm bảo tính **Atomicity (ACID)** của giao dịch.
* Phân tích theo góc nhìn của một Software Architect, không chỉ đưa ra đáp án mà phải giải thích nguyên nhân và cơ chế hoạt động bên trong Spring.

**Định dạng đầu ra:**

1. Phân tích nguyên nhân của lỗi.
2. Giải thích Default Rollback Policy của Spring.
3. So sánh Checked Exception và Unchecked Exception trong Java.
4. Giải thích lý do Spring Boot có cơ chế rollback mặc định như hiện nay.
5. Mã nguồn trước và sau khi chỉnh sửa.
6. Giải thích ý nghĩa của `@Transactional(rollbackFor = IOException.class)` hoặc `@Transactional(rollbackFor = Exception.class)`.
7. Minh họa luồng Transaction trước và sau khi sửa bằng sơ đồ hoặc mô tả từng bước.
8. Kết luận, chứng minh rằng sau khi áp dụng giải pháp, hệ thống đảm bảo tính toàn vẹn dữ liệu và tuân thủ nguyên tắc ACID của giao dịch.

Prompt phần 3:
Giờ một Startup vửa tìm đến công ty bạn để xây dựng"KeebMaster Platform"- Nền tảng thương mại điện tử và cộng đồng chuyên dụng cho dân chơi phím cơ.Nền tảng này cần là một ứng dụng web nguyên khối(Monolithic Java Web).Khách hàng đưa ra các nghiệp vụ cốt lõi sau: 1. Quản lý Người dùng: Hệ thống có 3 role chính như khách hàng(Builder), Thợ mod(Modder),và Quản trị viên admin 2. Quản lý linh kiện: Quản lý chi tiết các dòng switch (VD:MMD Holy PandaV3... , key cap Chất liệu PBT,ABS và kít bàn phím.Lưu ý Không dùng mảng để lưu trữ danh sách tính năng tương thích như(Kit này hỗ trợ Switch 3 pin và 5-pin,layout 65% hay 75%).Bắt buộc phải thiết kế chuẩn hóa quan hệ (1-N hoặc N-N) trong database 3. Thống kê doanh thu: Admin cần xem báo cáo doanh thu bán linh kiện, được nhóm theo từng loại Switch.Quá trình lấy dữ liệu và tính toán tổng tiền trên tầng Service bắt buộc phải sử dụng Data Stream Processing để gom nhóm và tính toán,tuyệt đối không dùng mảng cơ bản và các vong lặp cũ như for/while 4. Giao tiếp dịch vụ vận chuyển:Hệ thống cần tích hợp gọi API nội thành một đối tác Logistic để tra cứu phí ship hỏa tốc bằng xe máy dựa trên khoảng cách. Với vai trò Chuyên viên phân tích hay đề xuất cho tôi một bộ Tech Stack phù hợp cho các yêu cầu của khách nêu trên và đưa lí do thuyết phục cho khách hàng

- Prompt Nhiệm vụ 1:
  Lý do lựa chọn Tech Stack và nhận xét phản biện

Tôi đồng ý với đề xuất sử dụng Spring Boot + Thymeleaf + Spring Data JPA + MySQL + Spring Security để xây dựng KeebMaster Platform. Lý do là khách hàng đã yêu cầu hệ thống được phát triển theo kiến trúc Monolithic Java Web, vì vậy Spring Boot là framework phù hợp nhất khi tích hợp đầy đủ các thành phần cần thiết như Spring MVC, Spring Data JPA, Spring Security và Transaction Management trong cùng một ứng dụng. Điều này giúp giảm thời gian phát triển, dễ triển khai và thuận tiện cho việc bảo trì.

Việc sử dụng MySQL kết hợp với Spring Data JPA (Hibernate) cũng là lựa chọn hợp lý vì dữ liệu của hệ thống có nhiều mối quan hệ như Người dùng, Đơn hàng, Switch, Keycap, Kit và các thuộc tính tương thích. Thiết kế theo mô hình quan hệ One-to-Many và Many-to-Many giúp dữ liệu được chuẩn hóa, tránh trùng lặp, dễ mở rộng và đáp ứng đúng yêu cầu không sử dụng mảng để lưu danh sách tương thích.

Đối với yêu cầu phân quyền giữa Builder, Modder và Admin, Spring Security là giải pháp phù hợp vì hỗ trợ cơ chế xác thực và phân quyền theo Role-Based Access Control (RBAC), giúp bảo vệ các chức năng quan trọng của hệ thống và giảm thiểu rủi ro truy cập trái phép.

Yêu cầu thống kê doanh thu theo từng loại Switch cũng hoàn toàn phù hợp với Java Stream API. Stream API hỗ trợ các thao tác như groupingBy() và summingDouble() để gom nhóm và tính toán dữ liệu theo phong cách lập trình hàm, giúp mã nguồn ngắn gọn, dễ bảo trì và đáp ứng đúng yêu cầu không sử dụng các vòng lặp for hoặc while.

Đối với việc tích hợp API của đối tác Logistic, sử dụng Spring Web (RestTemplate hoặc WebClient) là lựa chọn phù hợp vì có thể dễ dàng gửi yêu cầu HTTP, nhận dữ liệu JSON và xử lý phản hồi từ hệ thống vận chuyển. Điều này giúp nền tảng dễ dàng tích hợp với các dịch vụ bên ngoài.

Tuy nhiên, tôi cũng có một số ý kiến phản biện. Nếu KeebMaster Platform phát triển với quy mô rất lớn, có lượng người dùng và đơn hàng tăng mạnh, thì kiến trúc Monolithic sẽ gặp hạn chế về khả năng mở rộng, triển khai độc lập từng chức năng và chịu tải. Khi đó có thể cân nhắc chuyển dần sang Microservices để tách riêng các dịch vụ như Quản lý đơn hàng, Thanh toán, Kho hàng và Vận chuyển. Ngoài ra, nếu hệ thống thường xuyên phải gọi API vận chuyển với số lượng lớn, nên ưu tiên sử dụng Spring WebClient thay vì RestTemplate, vì WebClient hỗ trợ lập trình bất đồng bộ (Non-blocking), hiệu năng tốt hơn và là hướng phát triển được Spring khuyến nghị trong các phiên bản mới.

Tóm lại, với yêu cầu hiện tại của khách hàng là xây dựng một Monolithic Java Web Application, tôi đồng ý với bộ Tech Stack đã đề xuất vì đáp ứng đầy đủ yêu cầu nghiệp vụ, chi phí phát triển hợp lý, dễ triển khai và dễ bảo trì. Những hạn chế của kiến trúc Monolithic chỉ thực sự đáng quan tâm khi hệ thống mở rộng lên quy mô lớn trong tương lai.

- Prompt nhiệm vụ 2:
  **Vai trò:** Bạn là một Chuyên gia Phân tích Hệ thống (System Analyst) và Thiết kế Cơ sở dữ liệu (Database Designer) có nhiều năm kinh nghiệm trong việc phân tích nghiệp vụ và thiết kế cơ sở dữ liệu chuẩn hóa cho các hệ thống thương mại điện tử.

**Bối cảnh:** Tôi đang xây dựng dự án **KeebMaster Platform** – một nền tảng thương mại điện tử và cộng đồng dành cho người chơi bàn phím cơ theo kiến trúc **Monolithic Java Web**. Hệ thống có các nghiệp vụ chính gồm quản lý người dùng (Builder, Modder, Admin), quản lý linh kiện (Switch, Keycap, Keyboard Kit), quản lý đơn hàng và thống kê doanh thu.

**Nhiệm vụ:**

1. Phân tích các yêu cầu nghiệp vụ để xác định các **Entity (thực thể)** cốt lõi của cơ sở dữ liệu.
2. Liệt kê đầy đủ các Entity cần thiết và mô tả ngắn gọn vai trò của từng Entity.
3. Đề xuất các thuộc tính (Attributes) quan trọng của mỗi Entity, đồng thời chỉ rõ **Primary Key (PK)** và các **Foreign Key (FK)** nếu có.
4. Xác định các mối quan hệ giữa các Entity (One-to-One, One-to-Many, Many-to-Many).
5. Đối với yêu cầu **"tính năng tương thích"** của Keyboard Kit (ví dụ: hỗ trợ Switch 3 Pin, 5 Pin hoặc nhiều Layout như 65%, 75%), **tuyệt đối không sử dụng mảng hoặc danh sách để lưu trữ trong một cột của bảng**. Hãy thiết kế theo mô hình cơ sở dữ liệu chuẩn hóa bằng các bảng trung gian (Junction Tables) để biểu diễn quan hệ Many-to-Many.
6. Thiết kế phải tuân thủ tối thiểu **Third Normal Form (3NF)** nhằm tránh dư thừa dữ liệu, đảm bảo tính toàn vẹn và khả năng mở rộng khi bổ sung thêm loại Switch, Layout hoặc PinType mới.

**Ràng buộc:**

* Không sử dụng cấu trúc mảng, JSON hoặc chuỗi phân tách bằng dấu phẩy để lưu danh sách tương thích.
* Ưu tiên mô hình dữ liệu phù hợp để triển khai bằng **Spring Data JPA/Hibernate**.
* Thiết kế hướng đến khả năng mở rộng và dễ bảo trì trong tương lai.

**Định dạng đầu ra:**

* Trình bày dưới dạng bảng gồm các cột: **Tên Entity | Vai trò | Thuộc tính chính | Quan hệ với Entity khác**.
* Sau bảng, giải thích riêng phần thiết kế chuẩn hóa cho **"Tính năng tương thích"**, nêu rõ vì sao phải sử dụng các bảng trung gian thay vì mảng và lợi ích của cách thiết kế này.

1. User

Quản lý thông tin người dùng của hệ thống.

Thuộc tính:

userId
fullName
email
password
phone
address
status

Quan hệ:

N-N với Role
1-N với Order
1-N với ModdingServiceBooking (nếu khách đặt dịch vụ mod)
2. Role

Quản lý quyền của người dùng.

Thuộc tính:

roleId
roleName

Ví dụ:

Builder
Modder
Admin

Quan hệ:

N-N với User
3. Switch

Quản lý các loại switch.

Thuộc tính:

switchId
switchName
brand
switchType (Linear/Tactile/Clicky)
price
stock
4. Keycap

Quản lý keycap.

Thuộc tính:

keycapId
keycapName
material (PBT/ABS)
profile
color
price
5. KeyboardKit

Quản lý Kit bàn phím.

Thuộc tính:

kitId
kitName
layout
pcbType
caseMaterial
price
6. Layout

Quản lý các chuẩn layout.

Thuộc tính:

layoutId
layoutName

Ví dụ:

60%
65%
75%
TKL
Fullsize
7. PinType

Quản lý chuẩn chân switch.

Thuộc tính:

pinTypeId
pinName

Ví dụ:

3 Pin
5 Pin
Thiết kế chuẩn hóa cho tính năng tương thích (Không dùng mảng)

Theo yêu cầu đề bài, không được lưu danh sách tương thích bằng mảng, ví dụ:

Kit{
supportPins = ["3 Pin","5 Pin"]
}

hoặc

Kit{
layouts = ["65%","75%"]
}

Cách làm này vi phạm chuẩn hóa dữ liệu vì khó mở rộng và gây dư thừa dữ liệu.

Thay vào đó, cần thiết kế theo quan hệ nhiều-nhiều (Many-to-Many).

8. Kit_PinType (Bảng trung gian)

Thuộc tính:

kitId (FK)
pinTypeId (FK)

Quan hệ:

Một Kit hỗ trợ nhiều PinType.
Một PinType có thể được nhiều Kit hỗ trợ.

Ví dụ:

Kit	PinType
Zoom75	3 Pin
Zoom75	5 Pin
Neo80	5 Pin
9. Kit_Layout (Bảng trung gian)

Thuộc tính:

kitId (FK)
layoutId (FK)

Quan hệ:

Một Kit có thể hỗ trợ nhiều Layout.
Một Layout có thể áp dụng cho nhiều Kit.

Ví dụ:

Kit	Layout
Zoom75	75%
QK65	65%
10. Kit_Switch (Bảng trung gian)

Thuộc tính:

kitId (FK)
switchId (FK)

Quan hệ:

Một Kit tương thích với nhiều loại Switch.
Một Switch có thể dùng cho nhiều Kit.

Ví dụ:

Kit	Switch
Zoom75	MMD Holy Panda V3
Zoom75	Gateron Oil King
Neo80	Cherry MX Red
11. Order

Quản lý đơn hàng.

Thuộc tính:

orderId
orderDate
totalAmount
status
userId (FK)
12. OrderDetail

Quản lý chi tiết đơn hàng.

Thuộc tính:

orderDetailId
orderId (FK)
productType
productId
quantity
unitPrice

Quan hệ:

Order 1-N OrderDetail.

- Prompt nhiệm vụ 3:
  **Vai trò:** Bạn là một Chuyên gia Phân tích Hệ thống (System Analyst) và Thiết kế Cơ sở dữ liệu (Database Designer) có nhiều kinh nghiệm trong việc xây dựng các hệ thống thương mại điện tử bằng Java Spring Boot.

**Bối cảnh:** Tôi đang phát triển dự án **KeebMaster Platform** – một nền tảng thương mại điện tử và cộng đồng dành cho người chơi bàn phím cơ theo kiến trúc **Monolithic Java Web**. Sau khi phân tích nghiệp vụ, hệ thống đã xác định các thực thể cốt lõi gồm: **User, Role, User_Role, KeyboardKit, Switch, Keycap, Layout, PinType, Kit_Layout, Kit_PinType, Kit_Switch, Orders và Order_Detail**.

**Yêu cầu:**

1. Sinh một sơ đồ **ERD (Entity Relationship Diagram)** hoàn chỉnh bằng **PlantUML**.
2. Khai báo đầy đủ các Entity và các thuộc tính chính.
3. Đánh dấu rõ **Primary Key (PK)** và **Foreign Key (FK)**.
4. Thể hiện chính xác các quan hệ **One-to-One (nếu có), One-to-Many và Many-to-Many**.
5. Đối với các quan hệ Many-to-Many phải sử dụng **bảng trung gian** (User_Role, Kit_Layout, Kit_PinType, Kit_Switch), tuyệt đối không sử dụng mảng hoặc danh sách để lưu dữ liệu tương thích.
6. Thể hiện đúng bội số (Cardinality) của từng quan hệ.
7. Thiết kế phải tuân thủ chuẩn hóa cơ sở dữ liệu (ít nhất đến **Third Normal Form – 3NF**), tránh dư thừa dữ liệu và đảm bảo khả năng mở rộng.
8. Sơ đồ phải tương thích với **PlantUML**, có thể sao chép trực tiếp vào PlantUML Editor để render mà không cần chỉnh sửa.

**Định dạng đầu ra:**

* Chỉ trả về **mã nguồn PlantUML**.
* Không giải thích lý thuyết.
* Mã phải đầy đủ từ `@startuml` đến `@enduml`.
* Sử dụng `entity` để mô tả các bảng và các ký hiệu quan hệ chuẩn của ERD.
* Mã nguồn phải rõ ràng, có chú thích (comment) phân chia các nhóm Entity nếu cần.


-Phản hồi về mã code PlantUml :
@startuml
hide circle
skinparam linetype ortho

entity User {
* user_id : BIGINT
--
full_name : VARCHAR
email : VARCHAR
password : VARCHAR
phone : VARCHAR
address : VARCHAR
status : VARCHAR
}

entity Role {
* role_id : BIGINT
--
role_name : VARCHAR
}

entity User_Role {
* user_id : BIGINT
* role_id : BIGINT
}

entity KeyboardKit {
* kit_id : BIGINT
--
kit_name : VARCHAR
pcb_type : VARCHAR
case_material : VARCHAR
price : DECIMAL
stock : INT
}

entity Switch {
* switch_id : BIGINT
--
switch_name : VARCHAR
brand : VARCHAR
switch_type : VARCHAR
price : DECIMAL
stock : INT
}

entity Keycap {
* keycap_id : BIGINT
--
keycap_name : VARCHAR
material : VARCHAR
profile : VARCHAR
color : VARCHAR
price : DECIMAL
stock : INT
}

entity Layout {
* layout_id : BIGINT
--
layout_name : VARCHAR
}

entity PinType {
* pin_type_id : BIGINT
--
pin_name : VARCHAR
}

entity Kit_Layout {
* kit_id : BIGINT
* layout_id : BIGINT
}

entity Kit_PinType {
* kit_id : BIGINT
* pin_type_id : BIGINT
}

entity Kit_Switch {
* kit_id : BIGINT
* switch_id : BIGINT
}

entity Orders {
* order_id : BIGINT
--
order_date : DATETIME
total_amount : DECIMAL
status : VARCHAR
user_id : BIGINT
}

entity Order_Detail {
* order_detail_id : BIGINT
--
quantity : INT
unit_price : DECIMAL
product_type : VARCHAR
product_id : BIGINT
order_id : BIGINT
}

'=========================
' Relationships
'=========================

User ||--o{ Orders

Orders ||--o{ Order_Detail

User ||--o{ User_Role
Role ||--o{ User_Role

KeyboardKit ||--o{ Kit_Layout
Layout ||--o{ Kit_Layout

KeyboardKit ||--o{ Kit_PinType
PinType ||--o{ Kit_PinType

KeyboardKit ||--o{ Kit_Switch
Switch ||--o{ Kit_Switch

@enduml

