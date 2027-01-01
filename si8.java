package defpackage;

import com.facebook.react.runtime.ReactHostImpl;
import com.facebook.react.runtime.ReactInstance;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class si8 implements ar1 {
    public final /* synthetic */ int a;
    public final /* synthetic */ ReactHostImpl b;
    public final /* synthetic */ String c;
    public final /* synthetic */ Function1 d;

    public /* synthetic */ si8(ReactHostImpl reactHostImpl, String str, Function1 function1, int i2) {
        this.a = i2;
        this.b = reactHostImpl;
        this.c = str;
        this.d = function1;
    }

    @Override // defpackage.ar1
    public final Object a(b8a b8aVar) {
        boolean z;
        int i2 = this.a;
        Function1 function1 = this.d;
        String str = this.c;
        ReactHostImpl reactHostImpl = this.b;
        switch (i2) {
            case 0:
                ji8 ji8Var = (ji8) function1;
                AtomicInteger atomicInteger = ReactHostImpl.z;
                ReactInstance reactInstance = (ReactInstance) b8aVar.d();
                if (reactInstance == null) {
                    reactHostImpl.i(null, yz0.h("callAfterGetOrCreateReactInstance(", str, ")"), "Execute: reactInstance is null. Dropping work.");
                } else {
                    ji8Var.invoke(reactInstance);
                }
                return null;
            default:
                AtomicInteger atomicInteger2 = ReactHostImpl.z;
                ReactInstance reactInstance2 = (ReactInstance) b8aVar.d();
                if (reactInstance2 == null) {
                    reactHostImpl.i(null, yz0.h("callWithExistingReactInstance(", str, ")"), "Execute: reactInstance is null. Dropping work.");
                    z = false;
                } else {
                    function1.invoke(reactInstance2);
                    z = true;
                }
                return Boolean.valueOf(z);
        }
    }
}
