package defpackage;

import com.facebook.react.runtime.ReactHostImpl;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class pi8 implements ar1 {
    public final /* synthetic */ int a;

    public /* synthetic */ pi8(int i2) {
        this.a = i2;
    }

    @Override // defpackage.ar1
    public final Object a(b8a b8aVar) {
        switch (this.a) {
            case 0:
                AtomicInteger atomicInteger = ReactHostImpl.z;
                Object objD = b8aVar.d();
                if (objD != null) {
                    return ((vi8) objD).a;
                }
                j2b.h("Required value was null.");
                return null;
            default:
                b8a b8aVar2 = b8a.g;
                if (!b8aVar.e()) {
                    return b8aVar.f() ? ds8.i(b8aVar.c()) : b8a.g;
                }
                b8a b8aVar3 = b8a.j;
                b8aVar3.getClass();
                return b8aVar3;
        }
    }
}
