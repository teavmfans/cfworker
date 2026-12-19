package teavmfans.cfworker;

import org.teavm.backend.javascript.TeaVMJavaScriptHost;
import org.teavm.vm.spi.TeaVMHost;
import org.teavm.vm.spi.TeaVMPlugin;

public class WorkerPlugin implements TeaVMPlugin {
    @Override
    public void install(TeaVMHost host) {
        var js = host.getExtension(TeaVMJavaScriptHost.class);
        if (js == null) return;
        js.add(new DefaultExportRenderer());
        js.add(MicrotaskThreadStart.START, new MicrotaskThreadStart());
    }
}
