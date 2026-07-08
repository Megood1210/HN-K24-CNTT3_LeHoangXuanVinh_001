# Prompt 1 - Phân tích yêu cầu
Đóng vai Senior Business Analyst có 10 năm kinh nghiệm thiết kế hệ thống LMS.

Dựa trên yêu cầu sau:
"Học viên nộp Assignment. Hệ thống tự động chọn ngẫu nhiên 2 học viên khác trong cùng khóa học làm 
Reviewer. Hai Reviewer chấm điểm độc lập. Điểm cuối cùng là trung bình cộng của 2 bài chấm. Không 
được phép tự chấm bài của mình."

Hãy phân tích nghiệp vụ và tạo tài liệu SRS.md gồm:

- Actors
- Functional Requirements
- Non Functional Requirements
- Business Rules
- Entity Analysis
- Quan hệ giữa Assignment, Submission, PeerReview, User và Course.

# Prompt 2 - Thiết kế Database
Dựa trên SRS vừa tạo.

Thiết kế Database cho hệ thống Peer Review.

Yêu cầu:

- Sinh ER Diagram bằng Mermaid
- Thiết kế các Entity:
    - User
    - Course
    - Assignment
    - Submission
    - PeerReview
- Thể hiện đầy đủ Primary Key
- Foreign Key
- Cardinality
- Quan hệ OneToMany và ManyToOne.
# Prompt 3 - Sinh Entity
Đóng vai Senior Java Spring Boot Developer.

Sinh toàn bộ Entity JPA cho:
- Assignment
- Submission
- PeerReview

Yêu cầu:
- Java 17
- Spring Boot 3
- Hibernate
- Lombok
- Mapping chuẩn JPA
- Cascade hợp lý
- FetchType.LAZY
- Có JavaDoc.
# Prompt 4 - Sinh Repository
Sinh Repository cho:
- AssignmentRepository
- SubmissionRepository
- PeerReviewRepository
- UserRepository

Yêu cầu:
- extends JpaRepository
- Query Method
- @Query nếu cần
- @EntityGraph chống N+1 Query.

# Prompt 5 - Sinh PeerReviewService
Đóng vai Senior Backend Developer.

Viết PeerReviewService gồm hai chức năng:

submitAssignment(userId, assignmentId, content)

gradePeerReview(reviewerId, reviewId, score)

Business Rules:
- Reviewer phải thuộc cùng Course
- Reviewer không được là Owner
- Chọn ngẫu nhiên đúng 2 Reviewer
- Không đủ Reviewer -> NotEnoughReviewerException
- Reviewer sai -> InvalidReviewerException
- Submission mới có trạng thái PENDING
- Sau khi đủ 2 điểm:
    - tính điểm trung bình
    - cập nhật COMPLETED.

Sinh đầy đủ:
- Interface
- ServiceImpl
- Comment tiếng Việt
- JavaDoc.

# Prompt 6 - Sinh REST Controller
Viết PeerReviewController.

API:
- POST /submissions
- POST /reviews/{id}/grade
- GET /submissions/{id}

Yêu cầu:
- RESTful
- Validation
- ResponseEntity
- JavaDoc.
# Prompt 7 - Code Review
Review toàn bộ source code.

Chỉ ra:
- Code Smell
- Technical Debt
- SOLID violations
- Performance Issue
- Security Issue

Sau đó đề xuất Refactor.

# Prompt 8 - Refactor
Refactor toàn bộ project.

Yêu cầu:
- Clean Code
- SOLID
- Logging bằng SLF4J
- Validation tách riêng
- Không duplicate code
- Repository tối ưu.
# Prompt 9 - Exception Handling
Viết GlobalExceptionHandler.
Tạo các Exception:
- InvalidReviewerException
- NotEnoughReviewerException
- SubmissionNotFoundException

Trả về JSON:

{
"status":400,
"error":"BAD_REQUEST",
"message":"...",
"timestamp":"..."
}

# Prompt 10 - Logging
Thêm Logging.
Sử dụng Lombok @Slf4j.

Log các bước:
- Submit Assignment
- Random Reviewer
- Grade Review
- Calculate Average Score
- Finish Submission

Không log dữ liệu nhạy cảm.

# Prompt 11 - Final Review
Kiểm tra toàn bộ project.

Đảm bảo:
- Build thành công
- Không còn lỗi compile
- Không còn lỗi mapping
- Quan hệ Entity đúng
- Business Rules đúng
- Có JavaDoc 
- Có Logging
- Có Global Exception Handler
- Sẵn sàng Production.