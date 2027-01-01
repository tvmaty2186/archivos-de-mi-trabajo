package defpackage;

import android.content.ContentResolver;
import android.os.CancellationSignal;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public final class nx5 implements a88 {
    public final /* synthetic */ int a;
    public final Executor b;
    public final ContentResolver c;

    public /* synthetic */ nx5(ExecutorService executorService, ContentResolver contentResolver, int i2) {
        this.a = i2;
        this.b = executorService;
        this.c = contentResolver;
    }

    @Override // defpackage.a88
    public final void b(jd0 jd0Var, og0 og0Var) {
        int i2 = this.a;
        Executor executor = this.b;
        switch (i2) {
            case 0:
                d88 d88Var = og0Var.c;
                ut4 ut4Var = og0Var.a;
                og0Var.j("local", "thumbnail_bitmap");
                mx5 mx5Var = new mx5(this, jd0Var, d88Var, og0Var, d88Var, og0Var, ut4Var, new CancellationSignal());
                og0Var.a(new a42(mx5Var, 4));
                executor.execute(mx5Var);
                break;
            default:
                d88 d88Var2 = og0Var.c;
                ut4 ut4Var2 = og0Var.a;
                og0Var.j("local", "video");
                hx5 hx5Var = new hx5(this, jd0Var, d88Var2, og0Var, d88Var2, og0Var, ut4Var2);
                og0Var.a(new a42(hx5Var, 5));
                executor.execute(hx5Var);
                break;
        }
    }
}
