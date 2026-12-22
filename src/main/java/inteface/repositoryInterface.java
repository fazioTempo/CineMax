package inteface;

import java.io.IOException;
import java.util.LinkedList;

public interface repositoryInterface<T> {
    public LinkedList<T> deserialize() throws IOException;
    public void update() throws IOException;
}
