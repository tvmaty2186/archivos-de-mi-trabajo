package com.bytedance.sdk.openadsdk.core.model;

import android.text.TextUtils;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public class pmi {
    private double dj;
    private String lt;
    private boolean lud;
    private int sya;
    private String ycx;
    private int zb;

    public double dj() {
        return this.dj;
    }

    public boolean lt() {
        return this.lud;
    }

    public boolean lud() {
        return !TextUtils.isEmpty(this.ycx) && this.zb > 0 && this.sya > 0;
    }

    public int sya() {
        return this.sya;
    }

    public String ul() {
        return this.lt;
    }

    public String ycx() {
        return this.ycx;
    }

    public int zb() {
        return this.zb;
    }

    public void ycx(String str) {
        this.ycx = str;
    }

    public void zb(int i2) {
        this.sya = i2;
    }

    public void ycx(int i2) {
        this.zb = i2;
    }

    public void zb(String str) {
        this.lt = str;
    }

    public void ycx(boolean z) {
        this.lud = z;
    }
}
