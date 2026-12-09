# Kết quả GitHub Actions

## Maven và cấu hình

Runner Ubuntu chạy Maven, 6 test JUnit, JAR và kiểm tra Compose/Jenkinsfile. Maven báo `BUILD SUCCESS`, 0 lỗi và 0 test bị bỏ qua. [Lượt CI thành công tại commit a022d05](https://github.com/Hieeeeeeee/DevOps-Lab07/actions/runs/48345776883)

## Readiness trên runner

Lượt thủ công với `run_stack=true` đã khởi động ba container. Endpoint Jenkins và Nexus trả phản hồi thành công. SonarQube báo `UP`. Runner đã dọn ba container và volume. [Lượt readiness thành công](https://github.com/Hieeeeeeee/DevOps-Lab07/actions/runs/48345972723)

Readiness xác nhận dịch vụ phản hồi. Chưa có Jenkins Job chạy toàn bộ pipeline và tạo báo cáo phân tích SonarQube.

## Phát hành vào Nexus

Hai lượt thử đã đóng gói JAR, khởi động đủ ba dịch vụ và xác nhận repository `maven-snapshots` có chính sách SNAPSHOT qua API đã xác thực. Maven bị HTTP 403 khi lấy metadata từ kho Nexus. Lượt thử bằng HTTP PUT đã xác thực cũng bị HTTP 403 khi tải artifact lên, sau khi tạo SNAPSHOT trong thư mục tạm thành công. [Lượt Maven](https://github.com/Hieeeeeeee/DevOps-Lab07/actions/runs/48347164120) · [Lượt HTTP PUT](https://github.com/Hieeeeeeee/DevOps-Lab07/actions/runs/48348369423)

Chưa có JAR tải lại từ Nexus để đối chiếu checksum. Workflow hiện tại giữ bài kiểm tra readiness đã qua.
