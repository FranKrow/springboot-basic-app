package dev.dafc.basic_app.config;

import java.io.FileWriter;
import java.io.IOException;

import org.springframework.batch.core.job.Job;
import org.springframework.batch.core.job.builder.JobBuilder;
import org.springframework.batch.core.repository.JobRepository;
import org.springframework.batch.core.step.Step;
import org.springframework.batch.core.step.builder.StepBuilder;
import org.springframework.batch.core.step.tasklet.Tasklet;
import org.springframework.batch.infrastructure.item.ItemProcessor;
import org.springframework.batch.infrastructure.item.data.RepositoryItemWriter;
import org.springframework.batch.infrastructure.item.file.FlatFileItemReader;
import org.springframework.batch.infrastructure.item.file.builder.FlatFileItemReaderBuilder;
import org.springframework.batch.infrastructure.item.file.mapping.BeanWrapperFieldSetMapper;
import org.springframework.batch.infrastructure.repeat.RepeatStatus;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.io.FileSystemResource;
import org.springframework.transaction.PlatformTransactionManager;

import dev.dafc.basic_app.dto.UserDTO;
import dev.dafc.basic_app.model.User;
import dev.dafc.basic_app.repository.UserRepository;

@Configuration
public class BatchConfig {

    private static final String CSV_FILE = "users.csv";
    private static final int RECORD_COUNT = 1000;
    private static final int CHUNK_SIZE = 100;

    // Job configuration
    @Bean
    public Job importUserJob(JobRepository jobRepository,
            Step generateCsvStep,
            Step importUserStep) {

        return new JobBuilder("importUserJob", jobRepository)
                .start(generateCsvStep)
                .next(importUserStep)
                .build();
    }

    // Step 1
    @Bean
    public Step generateCsvStep(JobRepository jobRepository,
            PlatformTransactionManager transactionManager) {
        Tasklet generateCsvTasklet = (contribution, chunkContext) -> {
            try (FileWriter writer = new FileWriter(CSV_FILE)) {
                writer.write("UserName,UserEmail\n");

                for (int i = 1; i <= RECORD_COUNT; i++) {
                    writer.write(String.format("User%d,user%d@example.com \n", i, i));
                }
            } catch (IOException e) {
                throw new RuntimeException("Failed to create the CSV", e);
            }

            return RepeatStatus.FINISHED;
        };

        return new StepBuilder("generateCsvStep", jobRepository)
                .tasklet(generateCsvTasklet, transactionManager)
                .build();

    }

    // Step 2
    @Bean
    public Step importUserStep(JobRepository jobRepository,
            PlatformTransactionManager transactionManager, UserRepository userRepository) {

        return new StepBuilder("importUserStep", jobRepository)
                .<UserDTO, User>chunk(CHUNK_SIZE)
                .reader(reader())
                .processor(processor())
                .writer(writer(userRepository))
                .build();

    }

    @Bean
    public FlatFileItemReader<UserDTO> reader() {
        return new FlatFileItemReaderBuilder<UserDTO>()
                .name("userCsvReader")
                .resource(new FileSystemResource(CSV_FILE))
                .delimited()
                .names("UserName", "UserEmail")
                .linesToSkip(1)
                .fieldSetMapper(new BeanWrapperFieldSetMapper<>() {
                    {
                        setTargetType(UserDTO.class);
                    }
                })
                .build();
    }

    @Bean
    public ItemProcessor<UserDTO, User> processor() {
        return dto -> User.builder()
                .name(dto.getUserName())
                .email(dto.getUserEmail())
                .build();
    }

    @Bean
    public RepositoryItemWriter<User> writer(UserRepository userRepository) {
        RepositoryItemWriter<User> writer = new RepositoryItemWriter<>(userRepository);
        writer.setMethodName("save");
        return writer;
    }

}
