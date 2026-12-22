package inteface;

import java.io.IOException;
import java.util.LinkedList;
import java.util.List;

public interface repositoryInterface<T> {
    public List<T> deserialize() throws IOException;
    public void update() throws IOException;
}
