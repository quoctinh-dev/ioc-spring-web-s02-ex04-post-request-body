package com.rikkei.taskmanagement.repositories;

import com.rikkei.taskmanagement.enums.Priority;
import com.rikkei.taskmanagement.models.Task;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;

@Repository
public class TaskRepository {
    private final List<Task> tasks = new ArrayList<>(
            List.of(
                    new Task(1L, "Học tập", "Môn java core", Priority.HIGH, null),
                    new Task(2L, "Học tập 2", "Môn java core 2", Priority.MEDIUM, null),
                    new Task(3L, "Làm bài tập", "Bài tập về nhà tuần 1", Priority.HIGH, null),
                    new Task(4L, "Đọc sách", "Đọc chương 3 sách Clean Code", Priority.LOW, null),
                    new Task(5L, "Chạy bộ", "Chạy 5km công viên", Priority.MEDIUM, null),
                    new Task(6L, "Họp nhóm", "Thảo luận bài tập lớn", Priority.HIGH, null),
                    new Task(7L, "Xem video", "Video hướng dẫn Spring Boot", Priority.LOW, null),
                    new Task(8L, "Fix bug", "Sửa lỗi kết nối Database", Priority.HIGH, null),
                    new Task(9L, "Viết báo cáo", "Báo cáo tiến độ công việc", Priority.MEDIUM, null),
                    new Task(10L, "Dọn dẹp", "Dọn dẹp bàn làm việc", Priority.LOW, null)
            )
    );

    public List<Task> getTasks() {
        return new ArrayList<>(tasks);
    }

    public Task save(Task task) {
        task.setId((long) (tasks.size() + 1));
        tasks.add(task);
        return task;
    }
}
