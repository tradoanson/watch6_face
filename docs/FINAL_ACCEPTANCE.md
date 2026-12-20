# Nghiệm thu ứng viên TRA SON — Watch6
Baseline CI #38 (50583289109), commit 18a01c1: Android và Windows PASS. Không phải chứng nhận thiết bị thật cho bản mới.
## Kiểm tra trên Watch6 và S24
- [ ] Đối chiếu SHA256 và CERTIFICATE.txt với APK đang cài trước khi nâng cấp; nếu khác chữ ký, dừng, không tự gỡ.
- [ ] Mặt đồng hồ xuất hiện trong Wearable, áp dụng được, đổi màu và kiểu kim.
- [ ] Ngày dương lịch đúng dd/mm/yyyy; kiểm tra chuyển ngày.
- [ ] Âm lịch đúng lịch Việt Nam, chọn nguồn Không/None, kiểm tra ngày nhuận và múi giờ UTC+7.
- [ ] Nhịp tim, bước chân, pin Watch6 đối chiếu nguồn hệ thống.
- [ ] Thời tiết: chọn Không/None, kiểm tra nhiệt độ, dấu * và trạng thái không dữ liệu.
- [ ] Lịch làm việc: tạo sự kiện thử, đối chiếu giờ.
- [ ] Maps: chọn shortcut Google Maps, chạm mở đúng ứng dụng.
- [ ] Pin S24: kiểm tra danh sách nguồn; nếu không có, ghi nhận thiếu, không coi — là PASS.
- [ ] Khởi động lại, kiểm tra giữ cấu hình.
- [ ] AOD chỉ hiện giờ; so sánh pin 24 giờ trong điều kiện tương đương.
## Quyết định phát hành
Chỉ nâng v1.0.0 sau nghiệm thu bản mới và chữ ký ổn định. Gói mặc định đúng một APK; nguồn pin điện thoại bổ trợ là tùy chọn. Không sửa Galaxy Wearable. Không tự gỡ mặt đồng hồ cũ.
