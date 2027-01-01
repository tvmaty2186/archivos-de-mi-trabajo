package defpackage;

import io.bidmachine.iab.mraid.MraidAdView;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public final /* synthetic */ class pxb implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ syb b;
    public final /* synthetic */ String c;

    public /* synthetic */ pxb(syb sybVar, String str, int i2) {
        this.a = i2;
        this.b = sybVar;
        this.c = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i2 = this.a;
        String str = this.c;
        syb sybVar = this.b;
        switch (i2) {
            case 0:
                q3c q3cVar = sybVar.g;
                str.getClass();
                try {
                    MraidAdView mraidAdView = sybVar.z;
                    if (mraidAdView == null) {
                        q3cVar.b(sybVar, new eb3("MraidAdView is null"));
                    } else {
                        mraidAdView.i(str);
                    }
                } catch (Throwable th) {
                    mq5.h(th);
                    q3cVar.b(sybVar, new eb3(th));
                    return;
                }
                break;
            default:
                q3c q3cVar2 = sybVar.g;
                try {
                    sybVar.E();
                    if (sybVar.f.l) {
                        gra.a(new pxb(sybVar, str, 0));
                    } else {
                        sybVar.A = str;
                        q3cVar2.c(sybVar);
                    }
                } catch (Throwable th2) {
                    mq5.h(th2);
                    q3cVar2.b(sybVar, new eb3(th2));
                    return;
                }
                break;
        }
    }
}
