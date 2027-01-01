package defpackage;

import com.facebook.react.bridge.ReactMarker;
import com.facebook.react.bridge.ReactMarkerConstants;
import com.facebook.react.bridge.queue.QueueThreadExceptionHandler;
import com.facebook.react.runtime.ReactHostImpl;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class li8 implements QueueThreadExceptionHandler {
    public final /* synthetic */ int a;
    public final /* synthetic */ ReactHostImpl b;

    public /* synthetic */ li8(ReactHostImpl reactHostImpl, int i2) {
        this.a = i2;
        this.b = reactHostImpl;
    }

    public Object a() {
        b8a b8aVarI;
        int i2 = this.a;
        ReactHostImpl reactHostImpl = this.b;
        switch (i2) {
            case 0:
                reactHostImpl.n.e("getOrCreateReactInstanceTask()", "Start");
                yzb.e(!reactHostImpl.v, "Cannot start a new ReactInstance on an invalidated ReactHost");
                ReactMarker.logMarker(ReactMarkerConstants.REACT_BRIDGELESS_LOADING_START, 1);
                reactHostImpl.n.e("getJSBundleLoader()", null);
                reactHostImpl.f.getClass();
                try {
                    b8a b8aVar = b8a.g;
                    b8aVarI = ds8.j(reactHostImpl.b.a);
                    break;
                } catch (Exception e) {
                    b8a b8aVar2 = b8a.g;
                    b8aVarI = ds8.i(e);
                }
                b8a b8aVarG = b8aVarI.g(new ki8(reactHostImpl, 2), reactHostImpl.d);
                b8aVarG.a(new xi8(new rz7(reactHostImpl, 7)), reactHostImpl.e);
                return b8aVarG.g(new pi8(0), jr0.f3418h);
            default:
                reactHostImpl.n.e("getOrCreateReactInstanceTask()", "Creating BridgelessReactContext");
                return new es0(reactHostImpl.a, reactHostImpl);
        }
    }

    @Override // com.facebook.react.bridge.queue.QueueThreadExceptionHandler
    public void handleException(Exception exc) {
        AtomicInteger atomicInteger = ReactHostImpl.z;
        exc.getClass();
        this.b.g(exc);
    }
}
