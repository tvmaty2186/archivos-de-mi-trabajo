package com.bytedance.adsdk.zb.sya;

import com.bytedance.adsdk.zb.sya.zb.dy;
import defpackage.y02;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public class dj {
    private final double dj;
    private final String lt;
    private final String lud;
    private final double sya;
    private final List<dy> ycx;
    private final char zb;

    public dj(List<dy> list, char c, double d, double d2, String str, String str2) {
        this.ycx = list;
        this.zb = c;
        this.sya = d;
        this.dj = d2;
        this.lud = str;
        this.lt = str2;
    }

    public static int ycx(char c, String str, String str2) {
        return str2.hashCode() + y02.d(c * 31, 31, str);
    }

    public int hashCode() {
        return ycx(this.zb, this.lt, this.lud);
    }

    public double zb() {
        return this.dj;
    }

    public List<dy> ycx() {
        return this.ycx;
    }
}
