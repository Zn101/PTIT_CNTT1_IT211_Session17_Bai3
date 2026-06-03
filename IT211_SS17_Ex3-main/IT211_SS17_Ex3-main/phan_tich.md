# Phần 1 - Phân tích logic

## Nên dùng `@Secured` hay `@PreAuthorize`?

Với yêu cầu **“chỉ người tạo ra một tác vụ mới được phép xóa tác vụ đó”**, nên ưu tiên sử dụng:

```java
@PreAuthorize
```

Không nên ưu tiên dùng:

```java
@Secured
```

## Sự khác biệt giữa `@Secured` và `@PreAuthorize`

`@Secured` là annotation dùng để phân quyền đơn giản dựa trên vai trò của người dùng. Ví dụ:

```java
@Secured("ROLE_PO")
```

Annotation này phù hợp với các trường hợp chỉ cần kiểm tra người dùng có một role cụ thể hay không, chẳng hạn như chỉ Product Owner mới được tạo dự án hoặc chỉ Scrum Master mới được quản lý sprint.

Tuy nhiên, `@Secured` có hạn chế là không hỗ trợ tốt các điều kiện phức tạp dựa trên dữ liệu đầu vào của phương thức. Nó không thuận tiện khi cần kiểm tra các thông tin như `taskId`, `username`, người sở hữu task hoặc người tạo task.

Trong khi đó, `@PreAuthorize` mạnh và linh hoạt hơn vì hỗ trợ SpEL (Spring Expression Language). Nhờ đó, ta có thể viết các điều kiện phân quyền phức tạp hơn, ví dụ:

```java
@PreAuthorize("hasRole('PO') or @taskService.getTaskCreator(#taskId) == authentication.name")
```

Điều kiện trên cho phép kiểm tra:

- Người dùng có role `PO` hay không.
- Hoặc người dùng hiện tại có phải là người tạo ra task hay không.

## Vì sao nên dùng `@PreAuthorize` trong bài này?

Trong hệ thống quản lý dự án, một số quyền không chỉ phụ thuộc vào role mà còn phụ thuộc vào dữ liệu cụ thể của từng task.

Ví dụ với chức năng xóa task, yêu cầu nghiệp vụ là:

> Chỉ người tạo task hoặc Product Owner mới được xóa task.

Điều này có nghĩa là hệ thống cần kiểm tra cả hai yếu tố:

1. Người dùng hiện tại có phải Product Owner không.
2. Nếu không phải Product Owner, người dùng hiện tại có phải người tạo ra task đó không.

Đây là logic phân quyền động, phụ thuộc vào `taskId` và thông tin người đang đăng nhập. Vì vậy, `@Secured` không đủ linh hoạt để xử lý tốt yêu cầu này.

`@PreAuthorize` phù hợp hơn vì có thể gọi trực tiếp các phương thức trong service, ví dụ:

```java
@PreAuthorize("hasRole('PO') or @taskService.getTaskCreator(#taskId) == authentication.name")
```

Trong đó:

- `hasRole('PO')` kiểm tra người dùng có vai trò Product Owner hay không.
- `@taskService.getTaskCreator(#taskId)` gọi service để lấy username của người tạo task.
- `authentication.name` lấy username của người đang đăng nhập.
- Nếu người tạo task trùng với người đang đăng nhập, người đó được phép xóa task.

## Kết luận

Trong bài toán này, nên sử dụng `@PreAuthorize` thay vì `@Secured`.

Lý do là `@PreAuthorize` hỗ trợ kiểm tra quyền dựa trên cả role và dữ liệu động của phương thức. Điều này rất cần thiết trong các trường hợp như kiểm tra người tạo task, người sở hữu task hoặc so sánh với người dùng đang đăng nhập.

Vì vậy, với yêu cầu **“chỉ người tạo task hoặc Product Owner mới được xóa task”**, `@PreAuthorize` là lựa chọn phù hợp hơn.
