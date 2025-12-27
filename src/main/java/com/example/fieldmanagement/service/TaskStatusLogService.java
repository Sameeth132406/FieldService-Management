package com.example.fieldmanagement.service;


import java.util.List;
import com.example.fieldmanagement.model.TaskStatusLog;

public interface TaskStatusLogService {

    TaskStatusLog addStatusLog(TaskStatusLog log);

    List<TaskStatusLog> getAllStatusLogs();

    TaskStatusLog getStatusLogById(Long id);

    List<TaskStatusLog> getLogsByTask(Long taskId);
    List<TaskStatusLog> getLogsByOldStatus(String status);

}