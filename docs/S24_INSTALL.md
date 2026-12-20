# Cài đặt TRA SON từ Galaxy S24 (không cần PC)
Trạng thái: quy trình dự kiến, chưa kiểm thử thiết bị thật. Galaxy Wearable vẫn là trình chọn/chỉnh sửa chính; không phải công cụ sideload APK.
## Chuẩn bị
- S24 và Watch6 kết nối cùng Wi-Fi tin cậy; giữ kết nối Galaxy Wearable.
- Tải artifact TRA-SON-v0.9.0-device-candidate từ GitHub Actions của commit đã PASS; giải nén trên S24. Kiểm tra SHA256SUMS.txt bằng công cụ băm cục bộ nếu có; không dùng dịch vụ tải APK lên mạng.
- Cài một ADB client Android có hỗ trợ Wireless debugging pairing và install APK (ví dụ Bugjaeger; khả năng tương thích phiên bản hiện tại chưa xác minh). Không cấp root.
## Cài đặt
1. Trên Watch6 bật Developer options bằng cách chạm nhiều lần vào Software version trong About watch > Software information. Bật ADB debugging và Wireless debugging. Tên mục có thể khác theo phiên bản.
2. Chọn Pair new device; nhập địa chỉ, cổng ghép đôi và mã ghép đôi vào ADB client trên S24. Sau đó kết nối bằng địa chỉ/cổng kết nối chính, không dùng lại cổng ghép đôi.
3. Xác nhận thiết bị đích là Watch6. Cài TRA-SON-Watch-Provider.apk rồi TRA-SON-Face.apk lên đồng hồ. Không cài Phone APK lên đồng hồ.
4. Cài TRA-SON-Phone.apk trên S24 bằng trình cài APK Android, chỉ cấp quyền cài từ nguồn này tạm thời. Mở ứng dụng và gửi pin lần đầu. Hai APK provider và phone phải cùng chữ ký.
5. Mở trình chọn mặt đồng hồ trên Watch6; chọn TRÀ SƠN. Mở Galaxy Wearable > Watch faces, kiểm tra mục đã tải xuống và Customize nếu có. Chọn nguồn âm lịch, pin S24 và Maps thủ công. Kiểm tra các nguồn hệ thống còn lại.
6. Tắt ADB/Wireless debugging và thu hồi quyền cài APK ngoài sau khi hoàn thành.
## Xử lý lỗi
- Nếu pairing không được: kiểm tra cùng Wi-Fi, cổng pairing khác cổng connect; không mở cổng ra Internet.
- INSTALL_FAILED_UPDATE_INCOMPATIBLE: dừng, kiểm tra SIGNING.txt; debug key có thể đổi giữa các build. Không tự gỡ ứng dụng, vì có thể mất cấu hình. Chỉ gỡ sau khi người dùng đồng ý.
- Nếu Galaxy Wearable không liệt kê mặt: kiểm tra trên Watch6 trước. Không sửa APK Samsung hoặc tuyên bố tương thích khi chưa kiểm tra.
- Nếu ADB client không hỗ trợ pairing hoặc install: dùng phương án PC đã có trong bundle, không phát triển manager mới.
## Nghiệm thu
Ghi model, phiên bản OS, commit, kết quả cài từng APK, ảnh picker trên đồng hồ và Wearable, sáu tổ hợp kiểu/màu, tám slot, AOD, reboot, pin S24. Không thu thập mã pairing, địa chỉ mạng hoặc dữ liệu sức khỏe cá nhân vào log bàn giao.
