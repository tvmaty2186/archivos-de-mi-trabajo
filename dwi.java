package com.bytedance.sdk.openadsdk.utils;

import android.os.SystemClock;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public class dwi {
    public long ycx;
    private long zb;

    private dwi(boolean z) {
        if (z) {
            lud();
        }
    }

    public static dwi sya() {
        return new dwi(false);
    }

    public static dwi zb() {
        return new dwi(true);
    }

    public long dj() {
        return SystemClock.elapsedRealtime() - this.zb;
    }

    public boolean lt() {
        return this.zb > 0;
    }

    public void lud() {
        this.ycx = System.currentTimeMillis();
        this.zb = SystemClock.elapsedRealtime();
    }

    public String toString() {
        return String.valueOf(this.ycx);
    }

    public long ycx(dwi dwiVar) {
        return Math.abs(dwiVar.zb - this.zb);
    }

    public long ycx() {
        return this.zb;
    }
}
