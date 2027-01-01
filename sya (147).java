package com.bytedance.adsdk.ugeno.sya;

import defpackage.v10;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public class sya {
    private int dj;
    private int sya;
    private String ycx;
    private String zb;

    public sya(String str, String str2, int i2, int i3) {
        this.ycx = str;
        this.zb = str2;
        this.sya = i2;
        this.dj = i3;
    }

    public int dj() {
        return this.dj;
    }

    public int sya() {
        return this.sya;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("FormattedPart{type='");
        sb.append(this.ycx);
        sb.append("', value='");
        sb.append(this.zb);
        sb.append("', start=");
        sb.append(this.sya);
        sb.append(", end=");
        return v10.g(sb, this.dj, '}');
    }

    public String ycx() {
        return this.ycx;
    }

    public String zb() {
        return this.zb;
    }

    public void ycx(String str) {
        this.ycx = str;
    }

    public void zb(String str) {
        this.zb = str;
    }

    public void ycx(int i2) {
        this.dj = i2;
    }
}
