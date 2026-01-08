package com.goneworlds.core.common.postloadtask;

import com.google.inject.Inject;
import com.google.inject.Singleton;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.Set;

@Singleton
public class PostLoadTaskService {
    private static final Logger LOGGER = LoggerFactory.getLogger(PostLoadTaskService.class);

    private final Set<PostLoadTask> tasks;

    @Inject
    public PostLoadTaskService(Set<PostLoadTask> tasks) {
        this.tasks = tasks;
    }

    public void run() throws IllegalStateException {
        LOGGER.info("Running {} post-load tasks", tasks.size());

        int i = 1;
        try {
            for (PostLoadTask task : this.tasks) {
                LOGGER.info("Running post-load task ({}) {}", i++, task.getClass().getSimpleName());
                task.run();
            }
        } catch (Exception e) {
            LOGGER.error("Error running post-load task", e);
            throw new IllegalStateException(e);
        }

        LOGGER.info("Finished running post-load tasks");
    }
}
