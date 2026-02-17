package reader;

import java.util.List;
import java.util.Map;

public interface DataReader {

    List<Map<String, String>> read(String filePath, String sheetName);

}