package defpackage;

import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class cza {
    public Function0 a;

    public abstract void a(h03 h03Var);

    public Function0 b() {
        return this.a;
    }

    public final void c() {
        Function0 function0B = b();
        if (function0B != null) {
            function0B.invoke();
        }
    }

    public void d(Function0 function0) {
        this.a = function0;
    }
}
