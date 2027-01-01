package defpackage;

import java.util.concurrent.atomic.AtomicInteger;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class va9 implements am6 {
    public static final AtomicInteger c = new AtomicInteger(0);
    public final int a;
    public final ta9 b;

    public va9(int i2, boolean z, Function1 function1) {
        function1.getClass();
        this.a = i2;
        ta9 ta9Var = new ta9();
        ta9Var.b = z;
        ta9Var.c = false;
        function1.invoke(ta9Var);
        this.b = ta9Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof va9)) {
            return false;
        }
        va9 va9Var = (va9) obj;
        return this.a == va9Var.a && Intrinsics.b(this.b, va9Var.b);
    }

    public final int hashCode() {
        return Integer.hashCode(this.a) + (this.b.hashCode() * 31);
    }
}
