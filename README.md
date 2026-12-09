# Lab 07 · Tích hợp liên tục với Jenkins

Ứng dụng mẫu Java 17 là máy tính với sáu bài kiểm thử JUnit. Jenkins lấy mã từ GitHub, biên dịch, lưu báo cáo JUnit, tạo JAR, lưu artifact và phát hành bản SNAPSHOT lên Nexus. SonarQube phân tích mã khi bật tham số `RUN_SONAR`.

## Kiểm tra Maven trên máy

Cài Java 17 trở lên và Maven 3.9. Chạy từ thư mục gốc:

```powershell
mvn -B -ntp -f sample-java-app/pom.xml clean verify
java -jar sample-java-app/target/ci-demo-1.0.0-SNAPSHOT.jar
```

Xem sáu kết quả JUnit trong `sample-java-app/target/surefire-reports/`.

Lượt kiểm thử local đã qua 6/6 test và JAR chạy thành công. [Kết quả JUnit và JAR](evidence/maven-junit.txt)

## Chạy pipeline Jenkins

1. Dùng Docker Compose v2 với tài nguyên đủ cho Jenkins, Nexus và SonarQube. Chạy `docker compose up -d` rồi `docker compose ps`. Đợi các giao diện ở `localhost:8080`, `localhost:8081` và `localhost:9000` sẵn sàng.
2. Lần đầu, đọc mật khẩu khởi tạo bằng `docker compose exec jenkins cat /var/jenkins_home/secrets/initialAdminPassword` và `docker compose exec nexus cat /nexus-data/admin.password`. Nhập trực tiếp trên UI, tạo mật khẩu mới. Cài bộ plugin Jenkins đề xuất có Git, Pipeline, Credentials Binding và JUnit. Cài Pipeline: Stage View nếu cần giao diện các stage. Trong Manage Jenkins → Tools, cấu hình Maven 3.9 với tên chính xác `Maven 3`.
3. Trong Nexus, dùng Maven hosted `maven-snapshots` với version policy Snapshot. Thêm Jenkins credential **Username with password** ID `lab07-nexus` cho tài khoản có quyền phát hành vào repo này. Maven lấy cặp giá trị từ Jenkins qua file `sample-java-app/nexus-settings.xml`.
4. Nếu thực hành phân tích tĩnh, tạo project SonarQube khóa `devops-lab07` và thêm credential **Secret text** ID `lab07-sonar`. Bật `RUN_SONAR` ở lượt chạy tương ứng.
5. Tạo Pipeline job với **Pipeline script from SCM**, SCM Git, URL repo này, nhánh `*/main`, đường dẫn `Jenkinsfile`. Nếu repo private, cấu hình quyền đọc riêng trong Jenkins Credentials. Chạy Build Now hoặc Build with Parameters. Kiểm tra Stage View, Console, Test Result, Artifacts và JAR trong Browse của Nexus.
6. Chạy `docker compose down` và kiểm tra `docker compose ps -a`. Các volume dùng để thực hành tiếp giữ dữ liệu giữa các lần chạy.

Ảnh nộp bài lấy từ lượt chạy thật theo rubric. Kiểm tra Maven standalone xác thực mã và JAR. Jenkins và Nexus chỉ được xác thực sau khi có lượt Pipeline và artifact thực tế.
