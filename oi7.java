package defpackage;

import io.bidmachine.iab.vast.processor.VastAd;
import io.bidmachine.internal.P;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class oi7 implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ yza b;
    public final /* synthetic */ P c;

    public /* synthetic */ oi7(P p, yza yzaVar, int i2) {
        this.a = i2;
        this.c = p;
        this.b = yzaVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i2 = this.a;
        yza yzaVar = this.b;
        P p = this.c;
        switch (i2) {
            case 0:
                try {
                    p.a(yzaVar);
                    p.b(p.f3191h);
                } catch (Throwable th) {
                    az5.i(th);
                }
                break;
            default:
                try {
                    VastAd vastAd = yzaVar.d;
                    p.a(vastAd != null ? vastAd.getAdVerificationsExtensionList() : null);
                    p.a(Float.valueOf(yzaVar.s));
                } catch (Throwable th2) {
                    az5.i(th2);
                    return;
                }
                break;
        }
    }
}
