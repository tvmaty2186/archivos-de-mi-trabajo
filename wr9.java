package defpackage;

import com.newleaf.app.android.victor.SplashFragment;
import com.newleaf.app.android.victor.splash.a;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class wr9 implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ SplashFragment c;
    public final /* synthetic */ qv7 d;
    public final /* synthetic */ rz7 e;

    public /* synthetic */ wr9(a aVar, boolean z, SplashFragment splashFragment, qv7 qv7Var, rz7 rz7Var, int i2) {
        this.a = i2;
        this.b = z;
        this.c = splashFragment;
        this.d = qv7Var;
        this.e = rz7Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i2 = this.a;
        rz7 rz7Var = this.e;
        qv7 qv7Var = this.d;
        SplashFragment splashFragment = this.c;
        boolean z = this.b;
        switch (i2) {
            case 0:
                a.d(z, splashFragment, qv7Var, rz7Var);
                break;
            default:
                a.d(z, splashFragment, qv7Var, rz7Var);
                break;
        }
    }
}
