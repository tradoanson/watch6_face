# TRA SON v0.9.0 — bản thử nghiệm thiết bị
Galaxy Watch6 SM-R940 44mm, 450x450; S24 đã ghép nối Wear OS. Chỉ dùng ba APK cùng bộ CI. Debug signing thay đổi giữa các lần build; nếu lỗi chữ ký, sao lưu thiết lập rồi gỡ bản cũ (mất cấu hình).
## Cài đặt
Bật tùy chọn nhà phát triển và wireless debugging trên Watch6. Dùng adb pair IP:PORT_PAIR rồi adb connect IP:PORT_DEBUG theo màn hình đồng hồ. adb devices để xác định serial. Cài TRA-SON-Face.apk và TRA-SON-Watch-Provider.apk bằng adb -s WATCH_SERIAL install -r FILE.apk. Cài TRA-SON-Phone.apk trên S24 (không cài nhầm provider). Mở ứng dụng pin trên S24 một lần. Chọn mặt TRA SON và cấu hình các ô âm lịch, pin điện thoại, Google Maps; chọn nguồn thời tiết và lịch nếu có.
## Biên bản thiết bị (chưa chạy)
- [ ] Cài đặt và chọn mặt; ảnh toàn màn hình 450x450, không cắt chữ.
- [ ] Kim/giờ số khớp, 12/24h, ngày tiếng Việt.
- [ ] Nhịp tim, bước, pin đồng hồ đối chiếu hệ thống.
- [ ] Âm lịch đối chiếu lịch Việt Nam, tháng nhuận, qua 00:00 UTC+7.
- [ ] Pin S24 đồng bộ thủ công và nền, ngắt/kết nối lại, dữ liệu cũ biến mất.
- [ ] Thời tiết, lịch sự kiện, Maps mở đúng ứng dụng.
- [ ] AOD chỉ giờ phút; kiểm tra tiêu thụ pin 24h so với mặt mặc định cùng điều kiện.
- [ ] Khởi động lại hai thiết bị, kiểm tra phục hồi.
- [ ] Ghi phiên bản, ảnh, logcat, thời gian và kết quả từng mục.
## Khôi phục
Chọn mặt mặc định; adb -s WATCH_SERIAL uninstall vn.trason.hybrid và vn.trason.provider nếu cần. Gỡ app pin trên S24. Tắt wireless debugging sau thử nghiệm.
Không coi CI PASS là nghiệm thu thiết bị. Chưa có khóa phát hành ổn định; không phát hành v1.0 trước khi nghiệm thu.

## Windows helper scripts
After extracting the bundle and connecting both devices, run `adb devices`, then `powershell -File .\install-device.ps1 -WatchSerial WATCH_SERIAL -PhoneSerial PHONE_SERIAL`. The helper checks APK hashes and device type, never uninstalls automatically. Installation is not atomic; if a later APK fails, earlier APKs may remain installed. Run `powershell -File .\collect-device.ps1 -WatchSerial WATCH_SERIAL -PhoneSerial PHONE_SERIAL` for local model and version evidence. Review before sharing. No automatic upload or full logcat collection.
