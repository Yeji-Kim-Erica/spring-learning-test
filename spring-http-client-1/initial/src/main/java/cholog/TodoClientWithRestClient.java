package cholog;

import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.client.RestClient;

import java.util.Collections;
import java.util.List;

public class TodoClientWithRestClient {
    private final RestClient restClient;

    public TodoClientWithRestClient(RestClient restClient) {
        this.restClient = restClient;
    }

    public List<Todo> getTodos() {
        return restClient.get()
                .uri("http://jsonplaceholder.typicode.com/todos")
                .retrieve()
                .body(List.class);
    }

    public Todo getTodoById(Long id) {
        return restClient.get()
                .uri("http://jsonplaceholder.typicode.com/todos/" + id)
                .retrieve()
                .onStatus(HttpStatusCode::is4xxClientError, (request, response) -> {
                    throw new TodoException.NotFound(id);
                })
                .body(Todo.class);
    }
}
