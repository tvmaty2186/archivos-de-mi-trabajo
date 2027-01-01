package com.bytedance.sdk.openadsdk.component.reward.ycx;

import androidx.annotation.Nullable;
import com.bytedance.sdk.openadsdk.core.model.av;
import com.bytedance.sdk.openadsdk.core.model.tn;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public class jw {
    public static int sya = 2;
    public static int ycx = 0;
    public static int zb = 1;
    private final boolean dj;

    @Nullable
    private jc lud;

    public jw(zb zbVar, tn tnVar) {
        this.dj = tnVar.qq();
        this.lud = av.lt(tnVar) ? new fby(zbVar) : new jc(zbVar);
    }

    public boolean dj(int i2) {
        jc jcVar;
        if (i2 != zb || (jcVar = this.lud) == null) {
            return false;
        }
        return jcVar.ry();
    }

    public boolean ea() {
        jc jcVar = this.lud;
        if (jcVar != null) {
            return jcVar.syc();
        }
        return false;
    }

    public void fby() {
        jc jcVar = this.lud;
        if (jcVar != null) {
            jcVar.lud();
        }
    }

    public void jc() {
        jc jcVar = this.lud;
        if (jcVar != null) {
            jcVar.sya();
        }
    }

    public void jw() {
        jc jcVar = this.lud;
        if (jcVar != null) {
            jcVar.xkz();
        }
    }

    public void lt() {
        jc jcVar = this.lud;
        if (jcVar != null) {
            jcVar.jw();
        }
    }

    public void lud() {
        jc jcVar = this.lud;
        if (jcVar != null) {
            jcVar.dj();
        }
    }

    public void sya(int i2) {
        jc jcVar;
        if (i2 == sya || (jcVar = this.lud) == null) {
            return;
        }
        jcVar.lt();
    }

    public void ul() {
        jc jcVar = this.lud;
        if (jcVar != null) {
            jcVar.ycx();
        }
    }

    public void ycx(int i2) {
        jc jcVar = this.lud;
        if (jcVar != null) {
            jcVar.ycx(i2);
        }
    }

    public void zb(int i2) {
        jc jcVar = this.lud;
        if (jcVar != null) {
            jcVar.ycx(i2);
        }
    }

    public boolean zb() {
        return false;
    }

    public com.bytedance.sdk.openadsdk.wwx.fby ycx() {
        return null;
    }

    public void zb(boolean z) {
        jc jcVar = this.lud;
        if (jcVar != null) {
            jcVar.sya(z);
        }
    }

    public void ycx(com.bytedance.sdk.openadsdk.core.sya.lud ludVar) {
        jc jcVar = this.lud;
        if (jcVar != null) {
            jcVar.ycx(ludVar);
        }
    }

    public com.bytedance.sdk.openadsdk.ry.lud sya() {
        return null;
    }

    public void ycx(boolean z) {
        jc jcVar = this.lud;
        if (jcVar != null) {
            jcVar.zb(z);
        }
    }

    public boolean dj() {
        jc jcVar = this.lud;
        if (jcVar != null) {
            return jcVar.jc();
        }
        return false;
    }
}
