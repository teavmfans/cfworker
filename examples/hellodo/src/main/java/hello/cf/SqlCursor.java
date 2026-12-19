package hello.cf;

import org.teavm.jso.*;
import org.teavm.jso.core.*;

public interface SqlCursor extends JSObject {
    CountRow one();
}
