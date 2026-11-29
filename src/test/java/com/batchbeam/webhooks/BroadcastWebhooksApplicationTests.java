package com.batchbeam.webhooks;

import com.batchbeam.TestContainersConfiguration;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.context.annotation.Import;

@SpringBootTest
@Import(TestContainersConfiguration.class)
class BroadcastWebhooksApplicationTests {

	@Test
	void contextLoads() {
	}

}
