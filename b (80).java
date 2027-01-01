package io.bidmachine.iab.mraid;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class b implements Runnable {
    public final /* synthetic */ MraidAdView a;

    public /* synthetic */ b(MraidAdView mraidAdView) {
        this.a = mraidAdView;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i2 = MraidAdView.z;
        MraidAdView mraidAdView = this.a;
        String str = mraidAdView.c;
        if (str == null || str.length() == 0) {
            return;
        }
        mraidAdView.b(str, new MraidAdView$handleOpenUrl$1(mraidAdView, null));
    }
}
