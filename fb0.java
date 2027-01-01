package defpackage;

import android.window.BackEvent;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class fb0 {
    public final float a;
    public final float b;
    public final float c;
    public final int d;

    public fb0(BackEvent backEvent) {
        backEvent.getClass();
        float fM = lp.m(backEvent);
        float fN = lp.n(backEvent);
        float fH = lp.h(backEvent);
        int iL = lp.l(backEvent);
        this.a = fM;
        this.b = fN;
        this.c = fH;
        this.d = iL;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("BackEventCompat{touchX=");
        sb.append(this.a);
        sb.append(", touchY=");
        sb.append(this.b);
        sb.append(", progress=");
        sb.append(this.c);
        sb.append(", swipeEdge=");
        return v10.g(sb, this.d, '}');
    }
}
