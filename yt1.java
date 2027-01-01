package defpackage;

import com.google.firebase.crashlytics.internal.common.a;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class yt1 implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ au1 b;
    public final /* synthetic */ long c;
    public final /* synthetic */ String d;

    public /* synthetic */ yt1(au1 au1Var, long j, String str, int i2) {
        this.a = i2;
        this.b = au1Var;
        this.c = j;
        this.d = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                au1 au1Var = this.b;
                au1Var.p.b.a(new yt1(au1Var, this.c, this.d, 1));
                break;
            default:
                a aVar = this.b.f294h;
                hv1 hv1Var = aVar.n;
                if (hv1Var == null || !hv1Var.e.get()) {
                    ((xl3) aVar.f1093i.c).j(this.c, this.d);
                }
                break;
        }
    }
}
