package com.bytedance.sdk.openadsdk.core.model;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public class fby {
    private int dj;
    private int lt;
    private List<String> lud;
    private List<Integer> sya;
    private int ul;
    private int ycx;
    private int zb;

    public int dj() {
        return this.ycx;
    }

    public List<Integer> lt() {
        return this.sya;
    }

    public int lud() {
        return this.zb;
    }

    public List<String> sya() {
        return this.lud;
    }

    public int ul() {
        return this.dj;
    }

    public boolean ycx() {
        return this.lt == 1;
    }

    public int zb() {
        int i2 = this.ul;
        if (i2 >= 2) {
            return i2;
        }
        return 0;
    }

    public void dj(int i2) {
        this.zb = i2;
    }

    public void lud(int i2) {
        this.dj = i2;
    }

    public void sya(int i2) {
        this.ycx = i2;
    }

    public void ycx(int i2) {
        this.lt = i2;
    }

    public void zb(int i2) {
        this.ul = i2;
    }

    public void ycx(List<String> list) {
        this.lud = list;
    }

    public void zb(List<Integer> list) {
        this.sya = list;
    }
}
