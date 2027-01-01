package com.bytedance.adsdk.zb.ycx.ycx;

import android.graphics.Path;
import android.graphics.PointF;
import defpackage.y02;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public class xkz implements ea, ry, com.bytedance.adsdk.zb.ycx.zb.ycx.InterfaceC0061ycx {
    private final com.bytedance.adsdk.zb.sya.zb.jc.ycx dj;
    private final com.bytedance.adsdk.zb.ycx.zb.ycx<?, Float> ea;
    private final com.bytedance.adsdk.zb.ycx.zb.ycx<?, PointF> fby;
    private final com.bytedance.adsdk.zb.ycx.zb.ycx<?, Float> jc;
    private final com.bytedance.adsdk.zb.ycx.zb.ycx<?, Float> jw;
    private final boolean lt;
    private final boolean lud;
    private final com.bytedance.adsdk.zb.ycx.zb.ycx<?, Float> ok;
    private final com.bytedance.adsdk.zb.ycx.zb.ycx<?, Float> ry;
    private final com.bytedance.adsdk.zb.jw sya;
    private boolean syc;
    private final com.bytedance.adsdk.zb.ycx.zb.ycx<?, Float> ul;
    private final String zb;
    private final Path ycx = new Path();
    private final zb xkz = new zb();

    /* JADX INFO: renamed from: com.bytedance.adsdk.zb.ycx.ycx.xkz$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] ycx;

        static {
            int[] iArr = new int[com.bytedance.adsdk.zb.sya.zb.jc.ycx.values().length];
            ycx = iArr;
            try {
                iArr[com.bytedance.adsdk.zb.sya.zb.jc.ycx.STAR.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                ycx[com.bytedance.adsdk.zb.sya.zb.jc.ycx.POLYGON.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    public xkz(com.bytedance.adsdk.zb.jw jwVar, com.bytedance.adsdk.zb.sya.sya.ycx ycxVar, com.bytedance.adsdk.zb.sya.zb.jc jcVar) {
        this.sya = jwVar;
        this.zb = jcVar.ycx();
        com.bytedance.adsdk.zb.sya.zb.jc.ycx ycxVarZb = jcVar.zb();
        this.dj = ycxVarZb;
        this.lud = jcVar.jc();
        this.lt = jcVar.ea();
        com.bytedance.adsdk.zb.ycx.zb.ycx<Float, Float> ycxVarYcx = jcVar.sya().ycx();
        this.ul = ycxVarYcx;
        com.bytedance.adsdk.zb.ycx.zb.ycx<PointF, PointF> ycxVarYcx2 = jcVar.dj().ycx();
        this.fby = ycxVarYcx2;
        com.bytedance.adsdk.zb.ycx.zb.ycx<Float, Float> ycxVarYcx3 = jcVar.lud().ycx();
        this.jw = ycxVarYcx3;
        com.bytedance.adsdk.zb.ycx.zb.ycx<Float, Float> ycxVarYcx4 = jcVar.ul().ycx();
        this.ea = ycxVarYcx4;
        com.bytedance.adsdk.zb.ycx.zb.ycx<Float, Float> ycxVarYcx5 = jcVar.jw().ycx();
        this.ry = ycxVarYcx5;
        com.bytedance.adsdk.zb.sya.zb.jc.ycx ycxVar2 = com.bytedance.adsdk.zb.sya.zb.jc.ycx.STAR;
        if (ycxVarZb == ycxVar2) {
            this.jc = jcVar.lt().ycx();
            this.ok = jcVar.fby().ycx();
        } else {
            this.jc = null;
            this.ok = null;
        }
        ycxVar.ycx(ycxVarYcx);
        ycxVar.ycx(ycxVarYcx2);
        ycxVar.ycx(ycxVarYcx3);
        ycxVar.ycx(ycxVarYcx4);
        ycxVar.ycx(ycxVarYcx5);
        if (ycxVarZb == ycxVar2) {
            ycxVar.ycx(this.jc);
            ycxVar.ycx(this.ok);
        }
        ycxVarYcx.ycx(this);
        ycxVarYcx2.ycx(this);
        ycxVarYcx3.ycx(this);
        ycxVarYcx4.ycx(this);
        ycxVarYcx5.ycx(this);
        if (ycxVarZb == ycxVar2) {
            this.jc.ycx(this);
            this.ok.ycx(this);
        }
    }

    private void lud() {
        int iFloor = (int) Math.floor(this.ul.ul().floatValue());
        com.bytedance.adsdk.zb.ycx.zb.ycx<?, Float> ycxVar = this.jw;
        double radians = Math.toRadians((ycxVar == null ? 0.0d : ycxVar.ul().floatValue()) - 90.0d);
        double d = iFloor;
        float fFloatValue = this.ry.ul().floatValue() / 100.0f;
        float fFloatValue2 = this.ea.ul().floatValue();
        double d2 = fFloatValue2;
        float fCos = (float) (Math.cos(radians) * d2);
        float fSin = (float) (Math.sin(radians) * d2);
        this.ycx.moveTo(fCos, fSin);
        double d3 = (float) (6.283185307179586d / d);
        double d4 = radians + d3;
        int i2 = 0;
        for (double dCeil = Math.ceil(d); i2 < dCeil; dCeil = dCeil) {
            float fCos2 = (float) (Math.cos(d4) * d2);
            int i3 = i2;
            double d5 = d4;
            float fSin2 = (float) (Math.sin(d4) * d2);
            if (fFloatValue != 0.0f) {
                double dAtan2 = (float) (Math.atan2(fSin, fCos) - 1.5707963267948966d);
                float fCos3 = (float) Math.cos(dAtan2);
                float fSin3 = (float) Math.sin(dAtan2);
                double dAtan3 = (float) (Math.atan2(fSin2, fCos2) - 1.5707963267948966d);
                float f = fFloatValue2 * fFloatValue * 0.25f;
                this.ycx.cubicTo(fCos - (f * fCos3), fSin - (f * fSin3), fCos2 + (((float) Math.cos(dAtan3)) * f), fSin2 + (f * ((float) Math.sin(dAtan3))), fCos2, fSin2);
                fCos = fCos2;
                fSin = fSin2;
            } else {
                fSin = fSin2;
                fCos = fCos2;
                this.ycx.lineTo(fCos, fSin);
            }
            d4 = d5 + d3;
            i2 = i3 + 1;
        }
        PointF pointFUl = this.fby.ul();
        this.ycx.offset(pointFUl.x, pointFUl.y);
        this.ycx.close();
    }

    private void sya() {
        float f;
        float f2;
        float fCos;
        float fSin;
        float f3;
        double d;
        float fA;
        float f4;
        float f5;
        float fFloatValue = this.ul.ul().floatValue();
        com.bytedance.adsdk.zb.ycx.zb.ycx<?, Float> ycxVar = this.jw;
        double radians = Math.toRadians((ycxVar == null ? 0.0d : ycxVar.ul().floatValue()) - 90.0d);
        double d2 = fFloatValue;
        float f6 = (float) (6.283185307179586d / d2);
        if (this.lt) {
            f6 *= -1.0f;
        }
        float f7 = f6 / 2.0f;
        float f8 = fFloatValue - ((int) fFloatValue);
        if (f8 != 0.0f) {
            radians += (double) ((1.0f - f8) * f7);
        }
        float fFloatValue2 = this.ea.ul().floatValue();
        float fFloatValue3 = this.jc.ul().floatValue();
        com.bytedance.adsdk.zb.ycx.zb.ycx<?, Float> ycxVar2 = this.ok;
        float fFloatValue4 = ycxVar2 != null ? ycxVar2.ul().floatValue() / 100.0f : 0.0f;
        com.bytedance.adsdk.zb.ycx.zb.ycx<?, Float> ycxVar3 = this.ry;
        float fFloatValue5 = ycxVar3 != null ? ycxVar3.ul().floatValue() / 100.0f : 0.0f;
        if (f8 != 0.0f) {
            fA = y02.a(fFloatValue2, fFloatValue3, f8, fFloatValue3);
            f2 = 0.0f;
            double d3 = fA;
            f = 2.0f;
            float fCos2 = (float) (Math.cos(radians) * d3);
            fSin = (float) (Math.sin(radians) * d3);
            this.ycx.moveTo(fCos2, fSin);
            d = radians + ((double) ((f6 * f8) / 2.0f));
            fCos = fCos2;
            f3 = f7;
        } else {
            f = 2.0f;
            f2 = 0.0f;
            double d4 = fFloatValue2;
            fCos = (float) (Math.cos(radians) * d4);
            fSin = (float) (d4 * Math.sin(radians));
            this.ycx.moveTo(fCos, fSin);
            f3 = f7;
            d = radians + ((double) f3);
            fA = 0.0f;
        }
        double dCeil = Math.ceil(d2) * 2.0d;
        int i2 = 0;
        boolean z = false;
        double d5 = d;
        float f9 = fSin;
        float f10 = fCos;
        double d6 = d5;
        while (true) {
            double d7 = i2;
            if (d7 >= dCeil) {
                PointF pointFUl = this.fby.ul();
                this.ycx.offset(pointFUl.x, pointFUl.y);
                this.ycx.close();
                return;
            }
            float f11 = z ? fFloatValue2 : fFloatValue3;
            float f12 = (fA == f2 || d7 != dCeil - 2.0d) ? f3 : (f6 * f8) / f;
            double d8 = (fA == f2 || d7 != dCeil - 1.0d) ? f11 : fA;
            float fCos3 = (float) (Math.cos(d6) * d8);
            float f13 = f6;
            float fSin2 = (float) (Math.sin(d6) * d8);
            if (fFloatValue4 == f2 && fFloatValue5 == f2) {
                this.ycx.lineTo(fCos3, fSin2);
                f5 = fCos3;
                f4 = fSin2;
            } else {
                double dAtan2 = (float) (Math.atan2(f9, f10) - 1.5707963267948966d);
                float fCos4 = (float) Math.cos(dAtan2);
                float fSin3 = (float) Math.sin(dAtan2);
                float f14 = f10;
                float f15 = f9;
                f4 = fSin2;
                double dAtan3 = (float) (Math.atan2(fSin2, fCos3) - 1.5707963267948966d);
                float fCos5 = (float) Math.cos(dAtan3);
                float fSin4 = (float) Math.sin(dAtan3);
                float f16 = z ? fFloatValue4 : fFloatValue5;
                float f17 = z ? fFloatValue5 : fFloatValue4;
                float f18 = (z ? fFloatValue3 : fFloatValue2) * f16 * 0.47829f;
                float f19 = fCos4 * f18;
                float f20 = f18 * fSin3;
                float f21 = (z ? fFloatValue2 : fFloatValue3) * f17 * 0.47829f;
                float f22 = fCos5 * f21;
                float f23 = f21 * fSin4;
                if (f8 != 0.0f) {
                    if (i2 == 0) {
                        f19 *= f8;
                        f20 *= f8;
                    } else if (d7 == dCeil - 1.0d) {
                        f22 *= f8;
                        f23 *= f8;
                    }
                }
                f5 = fCos3;
                this.ycx.cubicTo(f14 - f19, f15 - f20, fCos3 + f22, f4 + f23, f5, f4);
            }
            d6 += (double) f12;
            z = !z;
            i2++;
            f3 = f3;
            f10 = f5;
            f9 = f4;
            f6 = f13;
        }
    }

    private void zb() {
        this.syc = false;
        this.sya.invalidateSelf();
    }

    @Override // com.bytedance.adsdk.zb.ycx.ycx.ry
    public Path dj() {
        boolean z = this.syc;
        Path path = this.ycx;
        if (z) {
            return path;
        }
        path.reset();
        if (this.lud) {
            this.syc = true;
            return this.ycx;
        }
        int i2 = AnonymousClass1.ycx[this.dj.ordinal()];
        if (i2 == 1) {
            sya();
        } else if (i2 == 2) {
            lud();
        }
        this.ycx.close();
        this.xkz.ycx(this.ycx);
        this.syc = true;
        return this.ycx;
    }

    @Override // com.bytedance.adsdk.zb.ycx.ycx.sya
    public void ycx(List<sya> list, List<sya> list2) {
        for (int i2 = 0; i2 < list.size(); i2++) {
            sya syaVar = list.get(i2);
            if (syaVar instanceof thx) {
                thx thxVar = (thx) syaVar;
                if (thxVar.zb() == com.bytedance.adsdk.zb.sya.zb.uh.ycx.SIMULTANEOUSLY) {
                    this.xkz.ycx(thxVar);
                    thxVar.ycx(this);
                }
            }
        }
    }

    @Override // com.bytedance.adsdk.zb.ycx.zb.ycx.InterfaceC0061ycx
    public void ycx() {
        zb();
    }
}
