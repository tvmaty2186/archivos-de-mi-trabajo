package defpackage;

import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class k94 implements ThreadFactory {
    public final v29 a;
    public final String b;
    public final t57 c;
    public final boolean d;
    public final AtomicInteger e;

    public k94(v29 v29Var, String str, boolean z) {
        t57 t57Var = t57.c;
        this.e = new AtomicInteger();
        this.a = v29Var;
        this.b = str;
        this.c = t57Var;
        this.d = z;
    }

    @Override // java.util.concurrent.ThreadFactory
    public final Thread newThread(Runnable runnable) {
        s5 s5Var = new s5(18, this, runnable);
        this.a.getClass();
        j94 j94Var = new j94(s5Var);
        j94Var.setName("glide-" + this.b + "-thread-" + this.e.getAndIncrement());
        return j94Var;
    }
}
