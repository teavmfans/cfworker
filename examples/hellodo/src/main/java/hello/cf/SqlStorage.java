package hello.cf;

import org.teavm.jso.*;
import org.teavm.jso.core.*;

public interface SqlStorage extends JSObject {
    SqlCursor exec(String query);
}
