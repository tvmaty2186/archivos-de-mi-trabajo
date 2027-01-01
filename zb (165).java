package com.bytedance.adsdk.zb.sya;

import android.graphics.PointF;
import defpackage.y02;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public class zb {
    public ycx dj;
    public boolean ea;
    public int fby;
    public float jc;
    public int jw;
    public float lt;
    public int lud;
    public PointF ok;
    public PointF ry;
    public float sya;
    public float ul;
    public String ycx;
    public String zb;

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public enum ycx {
        LEFT_ALIGN,
        RIGHT_ALIGN,
        CENTER
    }

    public zb(String str, String str2, float f, ycx ycxVar, int i2, float f2, float f3, int i3, int i4, float f4, boolean z, PointF pointF, PointF pointF2) {
        ycx(str, str2, f, ycxVar, i2, f2, f3, i3, i4, f4, z, pointF, pointF2);
    }

    public int hashCode() {
        int iOrdinal = ((this.dj.ordinal() + (((int) (y02.d(this.ycx.hashCode() * 31, 31, this.zb) + this.sya)) * 31)) * 31) + this.lud;
        long jFloatToRawIntBits = Float.floatToRawIntBits(this.lt);
        return (((iOrdinal * 31) + ((int) (jFloatToRawIntBits ^ (jFloatToRawIntBits >>> 32)))) * 31) + this.fby;
    }

    public void ycx(String str, String str2, float f, ycx ycxVar, int i2, float f2, float f3, int i3, int i4, float f4, boolean z, PointF pointF, PointF pointF2) {
        this.ycx = str;
        this.zb = str2;
        this.sya = f;
        this.dj = ycxVar;
        this.lud = i2;
        this.lt = f2;
        this.ul = f3;
        this.fby = i3;
        this.jw = i4;
        this.jc = f4;
        this.ea = z;
        this.ok = pointF;
        this.ry = pointF2;
    }

    public zb() {
    }
}
