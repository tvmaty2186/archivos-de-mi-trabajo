package androidx.lifecycle;

import android.app.Service;
import android.content.Intent;
import android.os.IBinder;
import defpackage.ds5;
import defpackage.fs5;
import defpackage.qr5;
import defpackage.rl7;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0016\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Landroidx/lifecycle/LifecycleService;", "Landroid/app/Service;", "Lds5;", "<init>", "()V", "lifecycle-service_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public class LifecycleService extends Service implements ds5 {
    public final rl7 a = new rl7(this);

    @Override // defpackage.ds5
    public final qr5 getLifecycle() {
        return (fs5) this.a.b;
    }

    @Override // android.app.Service
    public final IBinder onBind(Intent intent) {
        intent.getClass();
        rl7 rl7Var = this.a;
        rl7Var.getClass();
        rl7Var.d0(Lifecycle$Event.ON_START);
        return null;
    }

    @Override // android.app.Service
    public void onCreate() {
        rl7 rl7Var = this.a;
        rl7Var.getClass();
        rl7Var.d0(Lifecycle$Event.ON_CREATE);
        super.onCreate();
    }

    @Override // android.app.Service
    public void onDestroy() {
        rl7 rl7Var = this.a;
        rl7Var.getClass();
        rl7Var.d0(Lifecycle$Event.ON_STOP);
        rl7Var.d0(Lifecycle$Event.ON_DESTROY);
        super.onDestroy();
    }

    @Override // android.app.Service
    public final void onStart(Intent intent, int i2) {
        rl7 rl7Var = this.a;
        rl7Var.getClass();
        rl7Var.d0(Lifecycle$Event.ON_START);
        super.onStart(intent, i2);
    }
}
