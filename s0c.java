package defpackage;

import com.google.android.gms.ads.AdError;
import com.google.android.gms.ads.FullScreenContentCallback;
import io.bidmachine.AdProcessCallback;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class s0c extends FullScreenContentCallback {
    public final /* synthetic */ int a;
    public final u54 b;

    public /* synthetic */ s0c(u54 u54Var, int i2) {
        this.a = i2;
        this.b = u54Var;
    }

    @Override // com.google.android.gms.ads.FullScreenContentCallback
    public final void onAdClicked() {
        switch (this.a) {
            case 0:
                this.b.a();
                break;
            case 1:
                this.b.a();
                break;
            default:
                this.b.a();
                break;
        }
    }

    @Override // com.google.android.gms.ads.FullScreenContentCallback
    public final void onAdDismissedFullScreenContent() {
        int i2 = this.a;
        u54 u54Var = this.b;
        switch (i2) {
            case 0:
                ((AdProcessCallback) ((d44) ((tra) u54Var.a)).b).processFinished();
                ((AdProcessCallback) ((d44) ((tra) u54Var.a)).b).processClosed();
                break;
            case 1:
                ((AdProcessCallback) ((d44) ((tra) u54Var.a)).b).processFinished();
                ((AdProcessCallback) ((d44) ((tra) u54Var.a)).b).processClosed();
                break;
            default:
                ((AdProcessCallback) ((d44) ((tra) u54Var.a)).b).processFinished();
                ((AdProcessCallback) ((d44) ((tra) u54Var.a)).b).processClosed();
                break;
        }
    }

    @Override // com.google.android.gms.ads.FullScreenContentCallback
    public final void onAdFailedToShowFullScreenContent(AdError adError) {
        int i2 = this.a;
        u54 u54Var = this.b;
        switch (i2) {
            case 0:
                ((AdProcessCallback) ((ve) u54Var.a).b).processShowFail(new eb0(eb0.q, adError.getCode(), adError.getMessage()));
                break;
            case 1:
                ((AdProcessCallback) ((ve) u54Var.a).b).processShowFail(new eb0(eb0.q, adError.getCode(), adError.getMessage()));
                break;
            default:
                ((AdProcessCallback) ((ve) u54Var.a).b).processShowFail(new eb0(eb0.q, adError.getCode(), adError.getMessage()));
                break;
        }
    }

    @Override // com.google.android.gms.ads.FullScreenContentCallback
    public final void onAdImpression() {
        switch (this.a) {
            case 0:
                this.b.b();
                break;
            case 1:
                this.b.b();
                break;
            default:
                this.b.b();
                break;
        }
    }
}
