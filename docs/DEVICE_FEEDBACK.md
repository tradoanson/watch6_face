# Nghiệm thu thực tế 20/12/2026
Bản ac9ce00: người dùng xác nhận cài thành công Watch6, xuất hiện trong Galaxy Wearable, có nút tùy chỉnh, đổi màu kim và nguồn dữ liệu. Ảnh cho thấy giờ, kim, nhịp tim, bước chân, pin đồng hồ; ngày chỉ hiện 12. Chưa xác minh AOD, kiểu kim, thời tiết, Maps, âm lịch, pin S24, độ bền cấu hình.
Bản sửa: tách tham số ngày/tháng/năm, tăng chữ phụ, tăng vùng Maps, kiểm tra biên tròn. Cần CI và nghiệm thu lại; debug key khác có thể gây xung đột khi cập nhật. Không tự gỡ bản đang hoạt động.

## Build 39 physical feedback
Watch6 showed 00/12/2026, lunar empty, weather 33°, watch battery 47%, phone slot incorrectly configured to watch battery, map icon visible after source selection. Fix documented WFF source DAY in date and generated lunar expressions. Phone battery requires actual compatible source; map launch still unverified. Reference https://developer.android.com/reference/wear-os/wff/common/attributes/source-type
