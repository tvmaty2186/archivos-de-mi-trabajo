package defpackage;

import com.explorestack.protobuf.ProtoSyntax;
import com.explorestack.protobuf.b3;
import com.explorestack.protobuf.h5;
import com.explorestack.protobuf.j4;
import com.explorestack.protobuf.w3;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public final class fb8 {
    public static final fb8 c = new fb8();
    public final ConcurrentHashMap b = new ConcurrentHashMap();
    public final h9c a = new h9c(1);

    public final n69 a(Class cls) {
        j4 j4VarN;
        Class cls2;
        w3.a(cls, "messageType");
        ConcurrentHashMap concurrentHashMap = this.b;
        n69 n69Var = (n69) concurrentHashMap.get(cls);
        if (n69Var != null) {
            return n69Var;
        }
        h9c h9cVar = this.a;
        h9cVar.getClass();
        Class cls3 = s69.a;
        if (!b3.class.isAssignableFrom(cls) && (cls2 = s69.a) != null && !cls2.isAssignableFrom(cls)) {
            zg0.p("Message classes must extend GeneratedMessage or GeneratedMessageLite");
            return null;
        }
        oz9 oz9VarA = ((d56) h9cVar.b).a(cls);
        oz9VarA.getClass();
        if (b3.class.isAssignableFrom(cls)) {
            j4VarN = ProtoSyntax.PROTO2 == null ? j4.n(oz9VarA, s27.b, iu5.b, s69.d, ph3.a, h66.b) : j4.n(oz9VarA, s27.b, iu5.b, s69.d, null, h66.b);
        } else if (ProtoSyntax.PROTO2 == null) {
            n27 n27Var = s27.a;
            gu5 gu5Var = iu5.a;
            h5 h5Var = s69.b;
            nh3 nh3Var = ph3.b;
            if (nh3Var == null) {
                j2b.h("Protobuf runtime is not correctly loaded.");
                return null;
            }
            j4VarN = j4.n(oz9VarA, n27Var, gu5Var, h5Var, nh3Var, h66.a);
        } else {
            j4VarN = j4.n(oz9VarA, s27.a, iu5.a, s69.c, null, h66.a);
        }
        n69 n69Var2 = (n69) concurrentHashMap.putIfAbsent(cls, j4VarN);
        return n69Var2 != null ? n69Var2 : j4VarN;
    }
}
