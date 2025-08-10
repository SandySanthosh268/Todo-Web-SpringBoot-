package Dev.Sandy.DemoHelloWorld.repository;

import Dev.Sandy.DemoHelloWorld.Models.Todo;
import org.springframework.data.jpa.repository.JpaRepository;

// CRUD
public interface TodoRepository extends JpaRepository<Todo, Long> {


}
