package defpackage;

import android.content.ContentResolver;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public final class gx5 implements kca {
    public final Executor a;
    public final ah6 b;
    public final ContentResolver c;

    public gx5(ExecutorService executorService, ah6 ah6Var, ContentResolver contentResolver) {
        this.a = executorService;
        this.b = ah6Var;
        this.c = contentResolver;
    }

    @Override // defpackage.kca
    public final boolean a(dw8 dw8Var) {
        return d94.C(512, 512, dw8Var);
    }

    @Override // defpackage.a88
    public final void b(jd0 jd0Var, og0 og0Var) {
        d88 d88Var = og0Var.c;
        ut4 ut4Var = og0Var.a;
        og0Var.j("local", "exif");
        fx5 fx5Var = new fx5(this, jd0Var, d88Var, og0Var, ut4Var);
        og0Var.a(new a42(fx5Var, 2));
        this.a.execute(fx5Var);
    }
}
