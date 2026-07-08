Peer Review Feature Specification
1. Overview 
- Purpose 
  - Tài liệu này mô tả yêu cầu nghiệp vụ cho chức năng Peer Review (Chấm bài chéo) của hệ thống 
học trực tuyến.
  - Mục tiêu:
    + giảm tải cho giảng viên
    + học viên chấm bài lẫn nhau
    + hệ thống tự động phân công
    + tính điểm trung bình
2. Existing Entities
Base code đã có:
User
Course

Thiết kế bổ sung:
Assignment
Submission
PeerReview
3. New Entities 
- Assignment 
  - Đại diện cho bài tập của khóa học.
  
    | Field       | Type          |
    | ----------- | ------------- |
    | id          | Long          |
    | title       | String        |
    | description | String        |
    | course      | Course        |
    | deadline    | LocalDateTime |


Relationship
Course
|
|1
|
|N
Assignment
- Submission
  - Đại diện cho bài nộp của học viên.
  
    | Field      | Type             |
    | ---------- | ---------------- |
    | id         | Long             |
    | content    | String           |
    | score      | Double           |
    | status     | SubmissionStatus |
    | owner      | User             |
    | assignment | Assignment       |


Relationship
Assignment
|
|1
|
|N
Submission
- PeerReview
  - Đại diện cho việc chấm bài.

    | Field       | Type          |
    | ----------- | ------------- |
    | id          | Long          |
    | reviewer    | User          |
    | submission  | Submission    |
    | score       | Double        |
    | comment     | String          |
    | status      | ReviewStatus    |

Relationship
Submission
|
|1
|
|2
PeerReview
4. Entity Relationship
   User
   |
   |1
   |
   |N
   Submission
   |
   |1
   |
   |2
   PeerReview
   |
   |N
   |
   |1
   User (Reviewer)

Ngoài ra

Course
|
|1
|
|N
Assignment
|
|1
|
|N
Submission
5. Business Flow
   Student

   |

Create Submission

      |

Random select reviewers

      |

Reviewer 1
Submit Score

Reviewer 2
Submit Score

      |

Calculate Average

      |

Submission Completed
6. Business Rules
# BR-01
Mỗi Submission chỉ được phân công đúng 2 Reviewer.
# BR-02
Reviewer phải thuộc cùng Course.

# BR-03
Reviewer không được là Owner của Submission.
submission.owner != reviewer
# BR-04
Hai Reviewer phải khác nhau.
reviewer1 != reviewer2
# BR-05

Reviewer được chọn ngẫu nhiên.

Không chọn theo:
- ID
- thứ tự tạo
- alphabetical
# BR-06
Nếu Course không đủ 3 học viên
Throw
NotEnoughReviewerException
# BR-07
Submission mới tạo
Status = PENDING
# BR-08
Reviewer chỉ được chấm 1 lần.
Nếu chấm lại
- ReviewAlreadySubmittedException
# BR-09
Điểm hợp lệ
- 0 <= score <= 100
# BR-10
Sau khi đủ 2 bài chấm
average = (review1 + review2)/2
# BR-11
Sau khi tính điểm
- Submission.status = COMPLETED
7. API Design
# Submit Assignment
POST : /api/submissions

- Request
{
"userId":1,
"assignmentId":2,
"content":"..."
}

- Response

{
"submissionId":10,
"status":"PENDING"
}
# Grade Submission
POST : /api/reviews

- Request

{
"reviewId":5,
"reviewerId":2,
"score":90
}

- Response

{
"message":"Review submitted"
}
# Get Submission
GET : /api/submissions/{id}
8. Exception

| Exception                   | Description               |
| --------------------------- | ------------------------- |
| SubmissionNotFoundException | Không tìm thấy bài nộp    |
| AssignmentNotFoundException | Không tìm thấy Assignment |
| InvalidReviewerException    | Reviewer không hợp lệ     |
| NotEnoughReviewerException  | Không đủ Reviewer         |
| DuplicateReviewException    | Reviewer chấm trùng       |
| ScoreOutOfRangeException    | Điểm ngoài khoảng 0-100   |


9. Status

Submission

PENDING

↓

REVIEWING

↓

COMPLETED

PeerReview

WAITING

↓

DONE
10. Sequence
    Student
    |
    Submit Assignment
    |
    Submission Service
    |
    Random Reviewer
    |
    Reviewer1
    Reviewer2
    |
    Submit Score
    |
    Calculate Average
    |
    Update Submission

11. Acceptance Criteria
- Submission tạo thành công
- Chọn đúng 2 Reviewer
- Không chọn chính Owner
- Reviewer cùng Course 
- Reviewer ngẫu nhiên
- Reviewer chỉ chấm 1 lần
- Sau đủ 2 điểm tự tính trung bình
- Submission chuyển COMPLETED 
- Nếu Course không đủ Reviewer trả lỗi phù hợp