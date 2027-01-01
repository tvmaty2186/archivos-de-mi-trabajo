package com.bytedance.sdk.component.zb.ycx.ycx.ycx;

import android.text.TextUtils;
import com.bytedance.sdk.component.zb.ycx.ea;
import com.bytedance.sdk.component.zb.ycx.ok;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public class dj extends ea {
    public ycx jc;
    public lt jw;

    public dj(ea.ycx ycxVar) {
        super(ycxVar);
        lt ltVar = new lt();
        this.jw = ltVar;
        this.jc = new ycx(ltVar.zb());
    }

    @Override // com.bytedance.sdk.component.zb.ycx.ea
    public com.bytedance.sdk.component.zb.ycx.zb ycx(ok okVar) {
        okVar.ycx(this);
        if (okVar.dj() == null || okVar.dj().ycx() == null || TextUtils.isEmpty(okVar.dj().ycx().toString())) {
            return null;
        }
        if (ycx.ycx == null || !ycx.ycx.zb() || !this.jc.lud() || "setting".equals(okVar.fby())) {
            zb zbVar = new zb(okVar, this.jw);
            this.jw.sya().add(zbVar);
            return zbVar;
        }
        zb zbVar2 = new zb(okVar, this.jc);
        this.jc.sya().add(zbVar2);
        return zbVar2;
    }

    @Override // com.bytedance.sdk.component.zb.ycx.ea
    public com.bytedance.sdk.component.zb.ycx.dj zb() {
        return this.jw;
    }
}
