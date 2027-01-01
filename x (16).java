package com.tapjoy;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class x implements Runnable {
    public final /* synthetic */ TJCloseButton a;

    public x(TJCloseButton tJCloseButton) {
        this.a = tJCloseButton;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.a.animate().alpha(1.0f).setDuration(500L).setListener(new w(this));
    }
}
