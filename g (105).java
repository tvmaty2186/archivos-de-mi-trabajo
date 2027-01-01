package com.newleaf.app.android.victor.player.opening;

import com.airbnb.lottie.LottieAnimationView;
import defpackage.rv;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class g implements Runnable {
    public final /* synthetic */ h a;

    public g(h hVar) {
        this.a = hVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        h hVar = this.a;
        LottieAnimationView lottieAnimationView = hVar.m;
        if (lottieAnimationView == null || hVar.g != OpeningAnimInterceptor$State.PLAYING || hVar.q) {
            return;
        }
        float progress = lottieAnimationView.getProgress();
        if (progress == hVar.y && lottieAnimationView.e.j()) {
            int i2 = hVar.z + 1;
            hVar.z = i2;
            if (i2 >= 2) {
                rv.C("OpeningAnim", "watchdog stall detected, terminate");
                hVar.m();
                return;
            }
        } else {
            hVar.z = 0;
        }
        hVar.y = progress;
        hVar.e.postDelayed(this, 500L);
    }
}
