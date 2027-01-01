package defpackage;

import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.ExecutorService;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public final class vub implements e8a {
    public final zb9 a;
    public final ns1 b;
    public final Handler c = new Handler(Looper.getMainLooper());
    public final f49 d = new f49(this, 1);

    public vub(ExecutorService executorService) {
        zb9 zb9Var = new zb9(executorService, 0);
        this.a = zb9Var;
        this.b = xz8.B(zb9Var);
    }
}
