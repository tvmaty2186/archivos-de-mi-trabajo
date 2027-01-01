package defpackage;

import com.facebook.react.runtime.ReactHostImpl;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class qi8 implements Callable {
    public final /* synthetic */ int a;
    public final /* synthetic */ ReactHostImpl b;

    public /* synthetic */ qi8(ReactHostImpl reactHostImpl, int i2) {
        this.a = i2;
        this.b = reactHostImpl;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        int i2 = this.a;
        int i3 = 0;
        ReactHostImpl reactHostImpl = this.b;
        switch (i2) {
            case 0:
                b8a b8aVar = reactHostImpl.w;
                if (b8aVar != null) {
                    return b8aVar;
                }
                reactHostImpl.n.e("getOrCreateStartTask()", "Schedule");
                b8a b8aVarB = reactHostImpl.m(0).b(new ki8(reactHostImpl, 3), reactHostImpl.d);
                reactHostImpl.w = b8aVarB;
                return b8aVarB;
            case 1:
                AtomicInteger atomicInteger = ReactHostImpl.z;
                return reactHostImpl.m(0);
            default:
                b8a b8aVar2 = reactHostImpl.x;
                if (b8aVar2 == null) {
                    return reactHostImpl.e("ReactHostImpl.invalidate()", null);
                }
                reactHostImpl.n.e("destroy()", "Reloading React Native. Waiting for reload to finish before destroying React Native.");
                return b8aVar2.b(new ki8(reactHostImpl, i3), reactHostImpl.d);
        }
    }
}
