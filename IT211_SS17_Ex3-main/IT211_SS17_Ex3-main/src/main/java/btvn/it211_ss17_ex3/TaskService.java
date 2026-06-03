package btvn.it211_ss17_ex3;

import org.springframework.stereotype.Service;

import java.util.UUID;

@Service("taskService")
public class TaskService {

    public boolean isTaskOwner(UUID taskId, String username) {
        // Giả lập: user đang đăng nhập là owner của task
        return true;
    }

    public String getTaskCreator(UUID taskId) {
        // Giả lập người tạo task
        return "dev";
    }
}