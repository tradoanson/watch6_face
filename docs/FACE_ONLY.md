# Cài mặt đồng hồ TRA SON
Chỉ cài TRA-SON-Face.apk lên Watch6 bằng phương thức sideload hỗ trợ Wear OS. APK là mặt đồng hồ WFF, không phải ứng dụng quản lý.
Sau khi cài, chọn TRÀ SƠN trên đồng hồ, kiểm tra Galaxy Wearable > Watch faces và Customize. Không cần cài APK nào lên S24 để sử dụng mặt đồng hồ cơ bản.
Các ô nguồn hệ thống phụ thuộc thiết bị. Pin S24 và Maps có thể trống nếu không có nguồn tương thích. Âm lịch mặc định được sinh khi biên dịch cho 2026–2030. Nếu cần đủ các nguồn này, dùng gói TRA-SON-Optional-Full-Data từ cùng commit; xem S24_INSTALL.md trong gói đó. Không coi dữ liệu thiếu là lỗi cài mặt đồng hồ.
Bản cơ sở đã được người dùng xác nhận trên Watch6 và Galaxy Wearable; các thay đổi mới cần nghiệm thu lại. Debug APK có thể xung đột chữ ký khi nâng cấp; không tự gỡ ứng dụng. Không sửa Galaxy Wearable.

## Thời tiết và bản đồ
Ô thời tiết và bản đồ hỗ trợ thêm nguồn biểu tượng đơn sắc, bên cạnh nguồn chữ. Trong Wearable > Tùy chỉnh, chọn nguồn thời tiết có nhiệt độ dạng chữ nếu có; chọn App shortcut/Google Maps cho ô bản đồ. Biểu tượng thời tiết không nhất thiết chứa nhiệt độ. Chưa xác nhận nguồn Samsung thực tế. Không cần cài thêm ứng dụng quản lý.

Mặc định ô thời tiết dùng nguồn WFF trực tiếp khi complication để trống (EMPTY). Nhiệt độ theo đơn vị hệ thống, dấu * báo lỗi làm mới nhưng còn dữ liệu, dấu — khi không có dữ liệu. Có thể chọn nguồn chữ hoặc biểu tượng khác trong Wearable. Bản nâng cấp có thể giữ nguồn cũ; chọn Không/None để thử nguồn WFF. Cần bật vị trí và kiểm tra trên Watch6. Tham chiếu: https://developer.android.com/training/wearables/wff/weather

## Âm lịch độc lập
CI sinh bảng âm lịch Việt Nam từ thuật toán UTC+7 hiện có cho 01/01/2026–31/12/2030, nhúng vào WFF, không chạy mã Java trên đồng hồ. Chọn nguồn Không/None ở ô âm lịch để dùng mặc định. N là tháng nhuận; ngoài khoảng hỗ trợ hiện —. Ngày dựa trên ngày địa phương của đồng hồ, nên cần múi giờ Việt Nam để đúng ranh giới UTC+7. Cần kiểm tra validator, bộ nhớ và thiết bị thật; không tuyên bố hỗ trợ vô hạn.

## Pin S24
WFF không có nguồn pin điện thoại trực tiếp đã được xác minh. Trước tiên kiểm tra nguồn Pin điện thoại trong Wearable; nếu có, chọn nguồn đó. Nếu không, mặt đồng hồ vẫn hoạt động độc lập và hiển thị —. Provider tùy chọn hiện có được khai báo làm nguồn ưu tiên nếu đã cài, không tự cài bất kỳ APK nào. Dữ liệu thực tế cần nguồn từ S24; không thay bằng pin đồng hồ hoặc giá trị giả. Khi cần, dùng hai APK bổ trợ đã có trong gói tùy chọn, không phải ứng dụng quản lý mặt đồng hồ. Nguồn đã chọn trước đó có thể được giữ khi nâng cấp.

Khi dùng nguồn bổ trợ, Watch6 yêu cầu cập nhật complication ngay khi Data Layer nhận thay đổi pin, ngoài chu kỳ dự phòng 900 giây. Cần chọn đúng nguồn Pin điện thoại (không chọn Pin đồng hồ). Chưa đo độ trễ thực tế; hệ thống có thể trì hoãn cập nhật.

## Thông báo (ứng viên build 42)
Ô 4 thay pin S24 bằng thông báo. Cài hai module cùng build, mở ứng dụng S24, chọn từng ứng dụng (mặc định tắt), cấp quyền truy cập thông báo. Chọn Thông báo TRA SON trong Wearable, không giữ nguồn pin cũ. Chỉ gửi bản mới nhất, tối đa 240 ký tự, bỏ thông báo SECRET và group summary; xóa khi thông báo mới nhất bị gỡ, đổi bộ lọc hoặc mất listener; hết hạn 15 phút. Nội dung rút gọn trên mặt, chạm xem chi tiết; AOD ẩn. Data Layer có thể lưu dữ liệu mới nhất và truyền qua mạng Google khi Bluetooth không khả dụng; không có máy chủ riêng. Không dùng cho nội dung mật. Chưa nghiệm thu quyền, xóa dữ liệu khi offline, độ trễ hoặc hiển thị thực tế. Module pin cũ còn trong mã để tương thích, lịch gửi pin được hủy khi mở ứng dụng mới.
