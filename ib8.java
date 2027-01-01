package defpackage;

import androidx.datastore.preferences.protobuf.n;
import androidx.datastore.preferences.protobuf.p;
import androidx.datastore.preferences.protobuf.q;
import androidx.datastore.preferences.protobuf.v;
import androidx.datastore.preferences.protobuf.w;
import androidx.datastore.preferences.protobuf.y;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public final class ib8 {
    public static final ib8 c = new ib8();
    public final ConcurrentHashMap b = new ConcurrentHashMap();
    public final aa4 a = new aa4(2);

    public final p69 a(Class cls) {
        oh3 oh3Var;
        p69 p69VarB;
        Class cls2;
        h45.a(cls, "messageType");
        ConcurrentHashMap concurrentHashMap = this.b;
        p69 p69Var = (p69) concurrentHashMap.get(cls);
        if (p69Var != null) {
            return p69Var;
        }
        aa4 aa4Var = this.a;
        aa4Var.getClass();
        Class cls3 = v.a;
        if (!n.class.isAssignableFrom(cls) && (cls2 = v.a) != null && !cls2.isAssignableFrom(cls)) {
            zg0.p("Message classes must extend GeneratedMessage or GeneratedMessageLite");
            return null;
        }
        og8 og8VarA = ((f56) aa4Var.b).a(cls);
        if ((og8VarA.d & 2) == 2) {
            if (n.class.isAssignableFrom(cls)) {
                p69VarB = q.k(v.c, rh3.a, og8VarA.a);
            } else {
                w wVar = v.b;
                oh3 oh3Var2 = rh3.b;
                if (oh3Var2 == null) {
                    j2b.h("Protobuf runtime is not correctly loaded.");
                    return null;
                }
                p69VarB = q.k(wVar, oh3Var2, og8VarA.a);
            }
        } else if (n.class.isAssignableFrom(cls)) {
            r27 r27Var = u27.b;
            ju5 ju5Var = ku5.b;
            y yVar = v.c;
            oh3 oh3Var3 = c56.a[og8VarA.a().ordinal()] != 1 ? rh3.a : null;
            g66 g66Var = j66.b;
            if (!(og8VarA instanceof og8)) {
                int[] iArr = p.n;
                ij6.u(og8VarA);
                throw null;
            }
            p69VarB = p.B(og8VarA, r27Var, ju5Var, yVar, oh3Var3, g66Var);
        } else {
            r27 r27Var2 = u27.a;
            ju5 ju5Var2 = ku5.a;
            w wVar2 = v.b;
            if (c56.a[og8VarA.a().ordinal()] != 1) {
                oh3 oh3Var4 = rh3.b;
                if (oh3Var4 == null) {
                    j2b.h("Protobuf runtime is not correctly loaded.");
                    return null;
                }
                oh3Var = oh3Var4;
            } else {
                oh3Var = null;
            }
            g66 g66Var2 = j66.a;
            if (!(og8VarA instanceof og8)) {
                int[] iArr2 = p.n;
                ij6.u(og8VarA);
                throw null;
            }
            p69VarB = p.B(og8VarA, r27Var2, ju5Var2, wVar2, oh3Var, g66Var2);
        }
        p69 p69Var2 = (p69) concurrentHashMap.putIfAbsent(cls, p69VarB);
        return p69Var2 != null ? p69Var2 : p69VarB;
    }
}
