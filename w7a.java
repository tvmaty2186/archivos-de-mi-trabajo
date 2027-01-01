package defpackage;

import com.facebook.react.runtime.ReactHostImpl;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class w7a implements ar1 {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ w7a(Object obj, int i2) {
        this.a = i2;
        this.b = obj;
    }

    @Override // defpackage.ar1
    public final Object a(b8a b8aVar) {
        int i2 = this.a;
        Object obj = this.b;
        switch (i2) {
            case 0:
                ar1 ar1Var = (ar1) obj;
                b8a b8aVar2 = b8a.g;
                if (!b8aVar.e()) {
                    return b8aVar.f() ? ds8.i(b8aVar.c()) : b8aVar.a(ar1Var, jr0.f3418h);
                }
                b8a b8aVar3 = b8a.j;
                b8aVar3.getClass();
                return b8aVar3;
            case 1:
                ar1 ar1Var2 = (ar1) obj;
                b8a b8aVar4 = b8a.g;
                if (!b8aVar.e()) {
                    return b8aVar.f() ? ds8.i(b8aVar.c()) : b8aVar.b(ar1Var2, jr0.f3418h);
                }
                b8a b8aVar5 = b8a.j;
                b8aVar5.getClass();
                return b8aVar5;
            default:
                AtomicInteger atomicInteger = ReactHostImpl.z;
                b8a b8aVar6 = b8a.g;
                return ds8.i((Exception) obj);
        }
    }
}
