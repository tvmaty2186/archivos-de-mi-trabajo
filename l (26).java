package com.tapjoy;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class l implements Runnable {
    public final /* synthetic */ TJAdUnitActivity a;

    public l(TJAdUnitActivity tJAdUnitActivity) {
        this.a = tJAdUnitActivity;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.a.f.getCloseRequested()) {
            TapjoyLog.d("Did not receive callback from content. Closing ad.");
            this.a.finish();
        }
    }
}
