package io.ebpacheco.icompras.faturamento.bucket;

import io.ebpacheco.icompras.faturamento.config.props.MinioProps;
import io.minio.GetPresignedObjectUrlArgs;
import io.minio.Http;
import io.minio.MinioClient;
import io.minio.PutObjectArgs;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.concurrent.TimeUnit;

@Component
@RequiredArgsConstructor
public class BucketService {

    private final MinioClient minioClient;
    private final MinioProps minioProps;

    public void upload(BucketFile file) {
        try {
            var object = PutObjectArgs
                    .builder()
                    .bucket(minioProps.getBucketName())
                    .object(file.name())
                    .stream(file.is(), file.size(), null)
                    .contentType(file.type().toString())
                    .build();
            minioClient.putObject(object);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    public String getUrl(String fileName) {
        try {
            var object = GetPresignedObjectUrlArgs
                    .builder()
                    .method(Http.Method.GET)
                    .bucket(minioProps.getBucketName())
                    .object(fileName)
                    .expiry(1, TimeUnit.HOURS)
                    .build();

            return minioClient.getPresignedObjectUrl(object);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}
