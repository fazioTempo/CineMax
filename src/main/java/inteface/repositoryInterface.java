package inteface;

import java.io.IOException;
import java.util.LinkedList;

public interface repositoryInterface<T> {
    public LinkedList<T> deserialize(String src) throws IOException;
    private void serialize(String src){};
}
