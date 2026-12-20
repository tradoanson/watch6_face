# TRA SON Watch Faces — Hybrid White

Dự án mặt đồng hồ tiếng Việt cho Galaxy Watch6 / One UI Watch 8.0, Wear OS 6.

## Phạm vi đã duyệt
- Kim kết hợp điện tử, trắng trên nền đen AMOLED, 450 × 450.
- Dương lịch tiếng Việt, âm lịch Việt Nam UTC+7.
- Pin điện thoại S24 và đồng hồ, thời tiết, nhịp tim, bước chân, lịch làm việc, phím tắt Google Maps.
- AOD tối giản; không hiển thị dữ liệu giả khi thiếu nguồn.

## Kiến trúc
Gói WFF độc lập, không mã thực thi; ứng dụng cung cấp complication riêng cho âm lịch và pin điện thoại. Ưu tiên WFF 2 nếu đủ tính năng, nâng phiên bản chỉ khi cần. Wear OS 6 hỗ trợ WFF 4.

## Roadmap
- v0.1: nhập nguyên mẫu, kiểm tra schema và build APK bằng CI.
- v0.2: bố cục, dữ liệu hệ thống.
- v0.3: âm lịch và kiểm thử ngày nhuận.
- v0.4: pin S24 qua Wear OS Data Layer.
- v0.5: thời tiết, lịch, Maps.
- v0.6: AOD, tối ưu pin.
- v0.9: kiểm thử thiết bị thật.
- v1.0: phát hành sau nghiệm thu.

## Cổng nghiệm thu
Build APK thành công, WFF validator, kiểm thử dữ liệu thiếu, bố cục 450 × 450, AOD, cài đặt ADB và kiểm thử Watch6 thật. Không tuyên bố PASS nếu chưa có bằng chứng.

## Trạng thái
v0.1.0 CI #7 PASS (WFF2, APK signature v3, resource-only). v0.2.0 candidate: bố cục và kiểm thử hình học; chờ CI. Chưa kiểm thử thiết bị. Hệ tọa độ WFF 450 × 450 được hệ thống co giãn theo màn hình.

Tài liệu: https://developer.android.com/training/wearables/wff
