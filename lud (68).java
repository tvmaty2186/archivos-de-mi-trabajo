package com.bytedance.sdk.component.lt.ycx.lud;

import java.util.UUID;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class lud implements Comparable<lud>, Runnable {
    private String sya;
    private int ycx = 5;
    private String zb = UUID.randomUUID().toString() + "-" + String.valueOf(System.nanoTime());

    public lud(String str) {
        this.sya = str;
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: ycx, reason: merged with bridge method [inline-methods] */
    public int compareTo(lud ludVar) {
        if (ycx() < ludVar.ycx()) {
            return 1;
        }
        return ycx() >= ludVar.ycx() ? -1 : 0;
    }

    public int ycx() {
        return this.ycx;
    }

    public void ycx(int i2) {
        this.ycx = i2;
    }
}
