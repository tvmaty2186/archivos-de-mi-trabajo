package com.bytedance.adsdk.ugeno.lt;

import android.view.View;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public class sya {
    int dy;
    float ea;
    int fby;
    float jc;
    int jw;
    int lt;
    int lud;
    int ok;
    boolean pmi;
    int ry;
    int syc;
    int ul;
    boolean wie;
    int ycx = Integer.MAX_VALUE;
    int zb = Integer.MAX_VALUE;
    int sya = Integer.MIN_VALUE;
    int dj = Integer.MIN_VALUE;
    List<Integer> xkz = new ArrayList();

    public void ycx(View view, int i2, int i3, int i4, int i5) {
        zb zbVar = (zb) view.getLayoutParams();
        this.ycx = Math.min(this.ycx, (view.getLeft() - zbVar.ry()) - i2);
        this.zb = Math.min(this.zb, (view.getTop() - zbVar.xkz()) - i3);
        this.sya = Math.max(this.sya, zbVar.syc() + view.getRight() + i4);
        this.dj = Math.max(this.dj, zbVar.dy() + view.getBottom() + i5);
    }

    public int zb() {
        return this.fby - this.jw;
    }

    public int ycx() {
        return this.ul;
    }
}
