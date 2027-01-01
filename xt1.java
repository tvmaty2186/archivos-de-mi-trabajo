package defpackage;

import com.google.firebase.crashlytics.internal.settings.a;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class xt1 implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ au1 b;
    public final /* synthetic */ a c;

    public /* synthetic */ xt1(au1 au1Var, a aVar, int i2) {
        this.a = i2;
        this.b = au1Var;
        this.c = aVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i2 = this.a;
        a aVar = this.c;
        au1 au1Var = this.b;
        switch (i2) {
            case 0:
                au1Var.a(aVar);
                break;
            default:
                au1Var.a(aVar);
                break;
        }
    }
}
