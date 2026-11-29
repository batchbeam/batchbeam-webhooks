package com.batchbeam.webhooks;

import com.batchbeam.webhooks.config.EncryptionProperties;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.properties.ConfigurationPropertiesScan;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.boot.persistence.autoconfigure.EntityScan;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

@SpringBootApplication(scanBasePackages = {"com.batchbeam.webhooks", "com.batchbeam.common"})
@EnableConfigurationProperties(EncryptionProperties.class)
@EnableJpaRepositories(basePackages = {"com.batchbeam.webhooks", "com.batchbeam.common"})
@ConfigurationPropertiesScan
@EntityScan(basePackages = {"com.batchbeam.webhooks", "com.batchbeam.common"})
public class BroadcastWebhooksApplication {

	public static void main(String[] args) {
		SpringApplication.run(BroadcastWebhooksApplication.class, args);
	}

}
