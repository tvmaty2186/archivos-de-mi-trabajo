package io.bidmachine.iab.vast.activity;

import defpackage.uza;
import defpackage.vq4;
import io.bidmachine.iab.vast.VideoType;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class c {
    public final /* synthetic */ VastView a;

    public c(VastView vastView) {
        this.a = vastView;
    }

    public final void a(float f, int i2, int i3) {
        vq4 vq4Var;
        VastView vastView = this.a;
        VastView.C c = vastView.u;
        if (c.f3176i) {
            return;
        }
        float f2 = c.b;
        if (f2 != 0.0f) {
            VideoType videoType = vastView.t.e;
            VideoType videoType2 = VideoType.NonRewarded;
            float f3 = f2 * 1000.0f;
            float f4 = i3;
            float f5 = f3 - f4;
            int i4 = (int) ((f4 * 100.0f) / f3);
            uza.a(vastView.a, "Skip percent: %s", Integer.valueOf(i4));
            if (i4 < 100 && (vq4Var = vastView.f3173h) != null) {
                vq4Var.i(i4, (int) Math.ceil(((double) f5) / 1000.0d));
            }
            if (f5 <= 0.0f) {
                VastView.C c2 = vastView.u;
                c2.b = 0.0f;
                c2.f3176i = true;
                vastView.setCloseControlsVisible(true);
            }
        }
    }
}
