package defpackage;

import io.bidmachine.iab.mraid.MraidWebView;
import io.bidmachine.iab.mraid.f;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class op6 implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ MraidWebView b;

    public /* synthetic */ op6(MraidWebView mraidWebView, int i2) {
        this.a = i2;
        this.b = mraidWebView;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i2 = this.a;
        MraidWebView mraidWebView = this.b;
        switch (i2) {
            case 0:
                f fVar = MraidWebView.g;
                mraidWebView.c();
                break;
            default:
                f fVar2 = MraidWebView.g;
                mraidWebView.c();
                break;
        }
    }
}
