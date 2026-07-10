package cholog;

import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.client.RestTemplate;

public class TodoClientWithRestTemplate {
    private final RestTemplate restTemplate;

    public TodoClientWithRestTemplate(RestTemplate restTemplate) {
        this.restTemplate = restTemplate;
    }

    public Todo getTodoById(Long id) {
        String resourceUrl = "http://jsonplaceholder.typicode.com/todos/" + id;
        try {
            return restTemplate
                    .getForObject(resourceUrl, Todo.class);
        } catch (HttpClientErrorException.NotFound e) {
            throw new TodoException.NotFound(id);
        }
    }
}
