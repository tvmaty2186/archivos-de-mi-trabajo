package com.google.android.material.slider;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class e implements Runnable {
    public int a = -1;
    public final /* synthetic */ BaseSlider b;

    public e(BaseSlider baseSlider) {
        this.b = baseSlider;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.b.f1060h.A(this.a, 4);
    }
}
