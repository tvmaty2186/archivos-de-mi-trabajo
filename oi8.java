package defpackage;

import com.facebook.react.runtime.ReactHostImpl;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class oi8 implements ar1 {
    public final /* synthetic */ int a;
    public final /* synthetic */ ReactHostImpl b;
    public final /* synthetic */ String c;

    public /* synthetic */ oi8(ReactHostImpl reactHostImpl, String str, int i2) {
        this.a = i2;
        this.b = reactHostImpl;
        this.c = str;
    }

    /* JADX WARN: Code duplicated, block: B:25:0x0083  */
    @Override // defpackage.ar1
    public final Object a(b8a b8aVar) {
        int i2 = this.a;
        String str = this.c;
        ReactHostImpl reactHostImpl = this.b;
        switch (i2) {
            case 0:
                AtomicInteger atomicInteger = ReactHostImpl.z;
                if (b8aVar.f()) {
                    Exception excC = b8aVar.c();
                    if (excC != null) {
                        reactHostImpl.i(b8aVar.c(), "getOrCreateDestroyTask()", do3.j("React destruction failed. ReactInstance task faulted. Fault reason: ", excC.getMessage(), ". Destroy reason: ", str));
                        if (b8aVar.e()) {
                            reactHostImpl.i(null, "getOrCreateDestroyTask()", "React destruction failed. ReactInstance task cancelled. Destroy reason: ".concat(str));
                        }
                    } else {
                        j2b.h("Required value was null.");
                    }
                } else if (b8aVar.e()) {
                    reactHostImpl.i(null, "getOrCreateDestroyTask()", "React destruction failed. ReactInstance task cancelled. Destroy reason: ".concat(str));
                }
                return null;
            case 1:
                AtomicInteger atomicInteger2 = ReactHostImpl.z;
                return reactHostImpl.f(str);
            default:
                AtomicInteger atomicInteger3 = ReactHostImpl.z;
                if (b8aVar.f()) {
                    Exception excC2 = b8aVar.c();
                    if (excC2 == null) {
                        j2b.h("Required value was null.");
                        return null;
                    }
                    reactHostImpl.i(b8aVar.c(), "getOrCreateReloadTask()", do3.j("Error during reload. ReactInstance task faulted. Fault reason: ", excC2.getMessage(), ". Reload reason: ", str));
                }
                if (b8aVar.e()) {
                    reactHostImpl.i(null, "getOrCreateReloadTask()", "Error during reload. ReactInstance task cancelled. Reload reason: ".concat(str));
                }
                reactHostImpl.n.e("getOrCreateReloadTask()", "Resetting reload task ref");
                reactHostImpl.x = null;
                return b8aVar;
        }
    }
}
