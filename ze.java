package defpackage;

import io.bidmachine.rendering.ad.view.AdView;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public final /* synthetic */ class ze implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ AdView b;
    public final /* synthetic */ eb3 c;

    public /* synthetic */ ze(AdView adView, eb3 eb3Var, int i2) {
        this.a = i2;
        this.b = adView;
        this.c = eb3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i2 = this.a;
        eb3 eb3Var = this.c;
        AdView adView = this.b;
        switch (i2) {
            case 0:
                int i3 = AdView.q;
                eb3Var.getClass();
                hf hfVar = adView.adViewListener;
                if (hfVar != null) {
                    hfVar.J(adView, eb3Var);
                }
                break;
            default:
                int i4 = AdView.q;
                eb3Var.getClass();
                hf hfVar2 = adView.adViewListener;
                if (hfVar2 != null) {
                    hfVar2.h(adView, eb3Var);
                }
                break;
        }
    }
}
