package com.bytedance.adsdk.zb.ycx.ycx;

import android.graphics.PointF;
import defpackage.y02;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public class wie implements uh, com.bytedance.adsdk.zb.ycx.zb.ycx.InterfaceC0061ycx {
    private com.bytedance.adsdk.zb.sya.zb.xkz dj;
    private final com.bytedance.adsdk.zb.ycx.zb.ycx<Float, Float> sya;
    private final com.bytedance.adsdk.zb.jw ycx;
    private final String zb;

    public wie(com.bytedance.adsdk.zb.jw jwVar, com.bytedance.adsdk.zb.sya.sya.ycx ycxVar, com.bytedance.adsdk.zb.sya.zb.ry ryVar) {
        this.ycx = jwVar;
        this.zb = ryVar.ycx();
        com.bytedance.adsdk.zb.ycx.zb.ycx<Float, Float> ycxVarYcx = ryVar.zb().ycx();
        this.sya = ycxVarYcx;
        ycxVar.ycx(ycxVarYcx);
        ycxVarYcx.ycx(this);
    }

    private com.bytedance.adsdk.zb.sya.zb.xkz zb(com.bytedance.adsdk.zb.sya.zb.xkz xkzVar) {
        List<com.bytedance.adsdk.zb.sya.ycx> listSya = xkzVar.sya();
        boolean zZb = xkzVar.zb();
        int size = listSya.size() - 1;
        int i2 = 0;
        while (size >= 0) {
            com.bytedance.adsdk.zb.sya.ycx ycxVar = listSya.get(size);
            com.bytedance.adsdk.zb.sya.ycx ycxVar2 = listSya.get(ycx(size - 1, listSya.size()));
            PointF pointFSya = (size != 0 || zZb) ? ycxVar2.sya() : xkzVar.ycx();
            i2 = (((size != 0 || zZb) ? ycxVar2.zb() : pointFSya).equals(pointFSya) && ycxVar.ycx().equals(pointFSya) && !(!xkzVar.zb() && size == 0 && size == listSya.size() - 1)) ? i2 + 2 : i2 + 1;
            size--;
        }
        com.bytedance.adsdk.zb.sya.zb.xkz xkzVar2 = this.dj;
        if (xkzVar2 == null || xkzVar2.sya().size() != i2) {
            ArrayList arrayList = new ArrayList(i2);
            for (int i3 = 0; i3 < i2; i3++) {
                arrayList.add(new com.bytedance.adsdk.zb.sya.ycx());
            }
            this.dj = new com.bytedance.adsdk.zb.sya.zb.xkz(new PointF(0.0f, 0.0f), false, arrayList);
        }
        this.dj.ycx(zZb);
        return this.dj;
    }

    /* JADX WARN: Code duplicated, block: B:26:0x009f  */
    @Override // com.bytedance.adsdk.zb.ycx.ycx.uh
    public com.bytedance.adsdk.zb.sya.zb.xkz ycx(com.bytedance.adsdk.zb.sya.zb.xkz xkzVar) {
        boolean z;
        int i2;
        List<com.bytedance.adsdk.zb.sya.ycx> listSya = xkzVar.sya();
        if (listSya.size() > 2) {
            float fFloatValue = this.sya.ul().floatValue();
            if (fFloatValue != 0.0f) {
                com.bytedance.adsdk.zb.sya.zb.xkz xkzVarZb = zb(xkzVar);
                xkzVarZb.ycx(xkzVar.ycx().x, xkzVar.ycx().y);
                List<com.bytedance.adsdk.zb.sya.ycx> listSya2 = xkzVarZb.sya();
                boolean zZb = xkzVar.zb();
                int i3 = 0;
                int i4 = 0;
                while (i3 < listSya.size()) {
                    com.bytedance.adsdk.zb.sya.ycx ycxVar = listSya.get(i3);
                    com.bytedance.adsdk.zb.sya.ycx ycxVar2 = listSya.get(ycx(i3 - 1, listSya.size()));
                    com.bytedance.adsdk.zb.sya.ycx ycxVar3 = listSya.get(ycx(i3 - 2, listSya.size()));
                    PointF pointFSya = (i3 != 0 || zZb) ? ycxVar2.sya() : xkzVar.ycx();
                    PointF pointFZb = (i3 != 0 || zZb) ? ycxVar2.zb() : pointFSya;
                    PointF pointFYcx = ycxVar.ycx();
                    PointF pointFSya2 = ycxVar3.sya();
                    PointF pointFSya3 = ycxVar.sya();
                    if (!xkzVar.zb() && i3 == 0) {
                        z = i3 == listSya.size() + (-1);
                    }
                    if (pointFZb.equals(pointFSya) && pointFYcx.equals(pointFSya) && !z) {
                        float f = pointFSya.x;
                        float f2 = f - pointFSya2.x;
                        float f3 = pointFSya.y;
                        float f4 = f3 - pointFSya2.y;
                        float f5 = pointFSya3.x - f;
                        float f6 = pointFSya3.y - f3;
                        i2 = i3;
                        float fHypot = (float) Math.hypot(f2, f4);
                        float fHypot2 = (float) Math.hypot(f5, f6);
                        float fMin = Math.min(fFloatValue / fHypot, 0.5f);
                        float fMin2 = Math.min(fFloatValue / fHypot2, 0.5f);
                        float f7 = pointFSya.x;
                        float fA = y02.a(pointFSya2.x, f7, fMin, f7);
                        float f8 = pointFSya.y;
                        float fA2 = y02.a(pointFSya2.y, f8, fMin, f8);
                        float fA3 = y02.a(pointFSya3.x, f7, fMin2, f7);
                        float fA4 = y02.a(pointFSya3.y, f8, fMin2, f8);
                        float f9 = fA - ((fA - f7) * 0.5519f);
                        float f10 = fA2 - ((fA2 - f8) * 0.5519f);
                        float f11 = fA3 - ((fA3 - f7) * 0.5519f);
                        float f12 = fA4 - ((fA4 - f8) * 0.5519f);
                        com.bytedance.adsdk.zb.sya.ycx ycxVar4 = listSya2.get(ycx(i4 - 1, listSya2.size()));
                        com.bytedance.adsdk.zb.sya.ycx ycxVar5 = listSya2.get(i4);
                        ycxVar4.zb(fA, fA2);
                        ycxVar4.sya(fA, fA2);
                        if (i2 == 0) {
                            xkzVarZb.ycx(fA, fA2);
                        }
                        ycxVar5.ycx(f9, f10);
                        com.bytedance.adsdk.zb.sya.ycx ycxVar6 = listSya2.get(i4 + 1);
                        ycxVar5.zb(f11, f12);
                        ycxVar5.sya(fA3, fA4);
                        ycxVar6.ycx(fA3, fA4);
                        i4 += 2;
                    } else {
                        i2 = i3;
                        com.bytedance.adsdk.zb.sya.ycx ycxVar7 = listSya2.get(ycx(i4 - 1, listSya2.size()));
                        com.bytedance.adsdk.zb.sya.ycx ycxVar8 = listSya2.get(i4);
                        ycxVar7.zb(ycxVar2.zb().x, ycxVar2.zb().y);
                        ycxVar7.sya(ycxVar2.sya().x, ycxVar2.sya().y);
                        ycxVar8.ycx(ycxVar.ycx().x, ycxVar.ycx().y);
                        i4++;
                    }
                    i3 = i2 + 1;
                }
                return xkzVarZb;
            }
        }
        return xkzVar;
    }

    public com.bytedance.adsdk.zb.ycx.zb.ycx<Float, Float> zb() {
        return this.sya;
    }

    private static int zb(int i2, int i3) {
        int i4 = i2 / i3;
        return ((i2 ^ i3) >= 0 || i3 * i4 == i2) ? i4 : i4 - 1;
    }

    @Override // com.bytedance.adsdk.zb.ycx.zb.ycx.InterfaceC0061ycx
    public void ycx() {
        this.ycx.invalidateSelf();
    }

    @Override // com.bytedance.adsdk.zb.ycx.ycx.sya
    public void ycx(List<sya> list, List<sya> list2) {
    }

    private static int ycx(int i2, int i3) {
        return i2 - (zb(i2, i3) * i3);
    }
}
