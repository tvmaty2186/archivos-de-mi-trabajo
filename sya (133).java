package com.bytedance.adsdk.zb.ycx.zb;

import android.graphics.Color;
import android.graphics.Paint;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public class sya implements ycx.InterfaceC0061ycx {
    private final ycx<Float, Float> dj;
    private final ycx<Float, Float> lt;
    private final ycx<Float, Float> lud;
    private final ycx<Float, Float> sya;
    private boolean ul = true;
    private final ycx.InterfaceC0061ycx ycx;
    private final ycx<Integer, Integer> zb;

    public sya(ycx.InterfaceC0061ycx interfaceC0061ycx, com.bytedance.adsdk.zb.sya.sya.ycx ycxVar, com.bytedance.adsdk.zb.lud.jc jcVar) {
        this.ycx = interfaceC0061ycx;
        ycx<Integer, Integer> ycxVarYcx = jcVar.ycx().ycx();
        this.zb = ycxVarYcx;
        ycxVarYcx.ycx(this);
        ycxVar.ycx(ycxVarYcx);
        ycx<Float, Float> ycxVarYcx2 = jcVar.zb().ycx();
        this.sya = ycxVarYcx2;
        ycxVarYcx2.ycx(this);
        ycxVar.ycx(ycxVarYcx2);
        ycx<Float, Float> ycxVarYcx3 = jcVar.sya().ycx();
        this.dj = ycxVarYcx3;
        ycxVarYcx3.ycx(this);
        ycxVar.ycx(ycxVarYcx3);
        ycx<Float, Float> ycxVarYcx4 = jcVar.dj().ycx();
        this.lud = ycxVarYcx4;
        ycxVarYcx4.ycx(this);
        ycxVar.ycx(ycxVarYcx4);
        ycx<Float, Float> ycxVarYcx5 = jcVar.lud().ycx();
        this.lt = ycxVarYcx5;
        ycxVarYcx5.ycx(this);
        ycxVar.ycx(ycxVarYcx5);
    }

    public void ycx(Paint paint) {
        if (this.ul) {
            this.ul = false;
            double dFloatValue = ((double) this.dj.ul().floatValue()) * 0.017453292519943295d;
            float fFloatValue = this.lud.ul().floatValue();
            float fSin = ((float) Math.sin(dFloatValue)) * fFloatValue;
            float fCos = ((float) Math.cos(dFloatValue + 3.141592653589793d)) * fFloatValue;
            int iIntValue = this.zb.ul().intValue();
            paint.setShadowLayer(this.lt.ul().floatValue(), fSin, fCos, Color.argb(Math.round(this.sya.ul().floatValue()), Color.red(iIntValue), Color.green(iIntValue), Color.blue(iIntValue)));
        }
    }

    @Override // com.bytedance.adsdk.zb.ycx.zb.ycx.InterfaceC0061ycx
    public void ycx() {
        this.ul = true;
        this.ycx.ycx();
    }
}
