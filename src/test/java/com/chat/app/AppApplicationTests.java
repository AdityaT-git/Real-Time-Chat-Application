/*
 * package com.chat.app;
 * 
 * import org.junit.jupiter.api.Test; import
 * org.springframework.boot.test.context.SpringBootTest;
 * 
 * @SpringBootTest class AppApplicationTests {
 * 
 * @Test void contextLoads() { }
 * 
 * }
 */
package com.chat.app;

import com.chat.app.repository.ChatMessageRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest
class AppApplicationTests {

    @Autowired
    private ChatMessageRepository repository;

    @Test
    void contextLoads() {
        assertThat(repository).isNotNull();
    }
}
