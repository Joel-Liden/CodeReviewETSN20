package fileParser;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.List;

public interface FileParser {
    public boolean load(File input);
    public List<String> parse() throws FileNotFoundException;
}
