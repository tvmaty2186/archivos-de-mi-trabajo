package com.tapjoy;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class a implements Runnable {
    public final /* synthetic */ boolean a;
    public final /* synthetic */ TJActivity b;

    public a(TJActivity tJActivity, boolean z) {
        this.b = tJActivity;
        this.a = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean z = this.a;
        TJActivity tJActivity = this.b;
        if (z) {
            tJActivity.d.setVisibility(0);
        } else {
            tJActivity.d.setVisibility(4);
        }
    }
}
