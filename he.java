package defpackage;

import io.bidmachine.AdResponse;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class he implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ AdResponse b;

    public /* synthetic */ he(int i2, AdResponse adResponse) {
        this.a = i2;
        this.b = adResponse;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i2 = this.a;
        AdResponse adResponse = this.b;
        switch (i2) {
            case 0:
                adResponse.lambda$destroy$4();
                break;
            default:
                adResponse.lambda$release$7();
                break;
        }
    }
}
