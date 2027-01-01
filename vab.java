package defpackage;

import android.content.Context;
import java.lang.reflect.Method;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public abstract class vab {
    public static final pab e;
    public static final pab f;
    public static final pab g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final pab f4367h;
    public final String a;
    public final String b;
    public final Method c;
    public final Integer d;

    static {
        HashMap map = wab.a;
        e = new pab(2);
        f = new pab(3);
        g = new pab(1);
        f4367h = new pab(2);
    }

    public vab(ek8 ek8Var, String str, Method method, int i2) {
        this.a = ek8Var.names()[i2];
        this.b = "__default_type__".equals(ek8Var.customType()) ? str : ek8Var.customType();
        this.c = method;
        this.d = Integer.valueOf(i2);
    }

    public abstract Object a(Context context, Object obj);

    public vab(dk8 dk8Var, String str, Method method) {
        this.a = dk8Var.name();
        this.b = "__default_type__".equals(dk8Var.customType()) ? str : dk8Var.customType();
        this.c = method;
        this.d = null;
    }
}
