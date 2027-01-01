package defpackage;

import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.Internal;
import com.google.protobuf.f1;
import com.google.protobuf.m1;
import com.google.protobuf.n1;
import com.google.protobuf.z1;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public final class hb8 {
    public static final hb8 c = new hb8();
    public final ConcurrentHashMap b = new ConcurrentHashMap();
    public final aa4 a = new aa4(1);

    public final o69 a(Class cls) {
        o69 o69VarB;
        Class cls2;
        Internal.checkNotNull(cls, "messageType");
        ConcurrentHashMap concurrentHashMap = this.b;
        o69 o69Var = (o69) concurrentHashMap.get(cls);
        if (o69Var != null) {
            return o69Var;
        }
        aa4 aa4Var = this.a;
        aa4Var.getClass();
        Class cls3 = z1.a;
        if (!GeneratedMessageLite.class.isAssignableFrom(cls) && (cls2 = z1.a) != null && !cls2.isAssignableFrom(cls)) {
            zg0.p("Message classes must extend GeneratedMessageV3 or GeneratedMessageLite");
            return null;
        }
        cj6 cj6VarA = ((ej6) aa4Var.b).a(cls);
        if (cj6VarA.a()) {
            o69VarB = GeneratedMessageLite.class.isAssignableFrom(cls) ? n1.k(z1.c, qh3.a, cj6VarA.b()) : n1.k(z1.b, qh3.a(), cj6VarA.b());
        } else if (GeneratedMessageLite.class.isAssignableFrom(cls)) {
            o69VarB = b56.a[cj6VarA.getSyntax().ordinal()] != 1 ? m1.B(cj6VarA, t27.b, f1.b, z1.c, qh3.a, i66.b) : m1.B(cj6VarA, t27.b, f1.b, z1.c, null, i66.b);
        } else {
            o69VarB = b56.a[cj6VarA.getSyntax().ordinal()] != 1 ? m1.B(cj6VarA, t27.a, f1.a, z1.b, qh3.a(), i66.a) : m1.B(cj6VarA, t27.a, f1.a, z1.b, null, i66.a);
        }
        Internal.checkNotNull(cls, "messageType");
        Internal.checkNotNull(o69VarB, "schema");
        o69 o69Var2 = (o69) concurrentHashMap.putIfAbsent(cls, o69VarB);
        return o69Var2 != null ? o69Var2 : o69VarB;
    }
}
