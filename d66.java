package defpackage;

import com.explorestack.protobuf.a4;
import com.explorestack.protobuf.b4;
import com.explorestack.protobuf.d4;
import com.explorestack.protobuf.l2;
import com.explorestack.protobuf.n;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public class d66 implements c66 {
    @Override // defpackage.c66
    public final Object a(Object obj, Object obj2) {
        d4 d4Var = (d4) obj;
        d4 d4Var2 = (d4) obj2;
        if (!d4Var.a) {
            d4Var.d();
        }
        d4Var.k(d4Var2);
        return d4Var;
    }

    @Override // defpackage.c66
    public final v56 b(Object obj) {
        return ((b4) obj).c;
    }

    @Override // defpackage.c66
    public final Object c(Object obj) {
        ((d4) obj).a = false;
        return obj;
    }

    @Override // defpackage.c66
    public final int d(int i2, Object obj, Object obj2) {
        int iV = 0;
        if (obj != null) {
            Map mapH = ((d4) obj).h();
            b4 b4Var = (b4) obj2;
            if (!mapH.isEmpty()) {
                for (Map.Entry entry : mapH.entrySet()) {
                    int iT = n.t(i2);
                    a4 a4Var = b4Var.c;
                    Object key = entry.getKey();
                    Object value = entry.getValue();
                    int iG = l2.g(a4Var.c, 2, value) + l2.g(a4Var.a, 1, key);
                    iV += n.v(iG) + iG + iT;
                }
                return iV;
            }
        }
        return 0;
    }

    @Override // defpackage.c66
    public final Map e(Object obj) {
        return ((d4) obj).j();
    }

    @Override // defpackage.c66
    public final Object f(Object obj) {
        return d4.l((b4) obj);
    }

    @Override // defpackage.c66
    public final boolean g(Object obj) {
        return !((d4) obj).a;
    }
}
