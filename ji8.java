package defpackage;

import com.facebook.react.runtime.ReactHostImpl;
import com.facebook.react.runtime.ReactInstance;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class ji8 implements Function1 {
    public final /* synthetic */ int a;
    public final /* synthetic */ ReactHostImpl b;
    public final /* synthetic */ String c;
    public final /* synthetic */ cl8 d;

    public /* synthetic */ ji8(ReactHostImpl reactHostImpl, String str, cl8 cl8Var, int i2) {
        this.a = i2;
        this.b = reactHostImpl;
        this.c = str;
        this.d = cl8Var;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i2 = this.a;
        cl8 cl8Var = this.d;
        String str = this.c;
        ReactHostImpl reactHostImpl = this.b;
        ReactInstance reactInstance = (ReactInstance) obj;
        switch (i2) {
            case 0:
                AtomicInteger atomicInteger = ReactHostImpl.z;
                reactInstance.getClass();
                reactHostImpl.n.e(str, "Execute");
                reactInstance.g(cl8Var);
                break;
            default:
                AtomicInteger atomicInteger2 = ReactHostImpl.z;
                reactInstance.getClass();
                reactHostImpl.n.e(str, "Execute");
                reactInstance.h(cl8Var);
                break;
        }
        return Unit.a;
    }
}
