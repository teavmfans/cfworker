package hello.cf;

import org.teavm.jso.*;
import org.teavm.jso.core.*;

public interface CountRow extends JSObject {
    @JSProperty int getN();
}
