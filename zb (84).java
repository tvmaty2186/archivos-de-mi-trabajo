package com.bytedance.sdk.openadsdk.core.ry.sya;

import android.content.Context;
import android.view.View;
import com.bytedance.sdk.openadsdk.core.jc.dy;
import com.bytedance.sdk.openadsdk.core.kgy;
import com.bytedance.sdk.openadsdk.core.model.tn;
import com.bytedance.sdk.openadsdk.core.model.wie;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public class zb {
    private com.bytedance.sdk.openadsdk.core.ry.sya.ycx dj;
    private final boolean lud;
    private tn sya;
    private sya ycx;
    private Context zb;

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static class ycx {
        public static sya ycx(Context context, tn tnVar, boolean z) {
            if (wie.ycx(tnVar, z)) {
                return new dj(context, tnVar, z);
            }
            return null;
        }
    }

    public zb(Context context, tn tnVar, boolean z) {
        this.zb = context;
        this.sya = tnVar;
        this.lud = z;
    }

    public void dj() {
        sya syaVar = this.ycx;
        if (syaVar != null) {
            syaVar.sya();
        }
    }

    public View sya() {
        sya syaVar = this.ycx;
        if (syaVar != null) {
            return syaVar.dj();
        }
        return null;
    }

    public void ycx(int i2) {
        kgy kgyVarLud;
        sya syaVar = this.ycx;
        if (!(syaVar instanceof dj) || (kgyVarLud = ((dj) syaVar).lud()) == null || kgyVarLud.zb() == null) {
            return;
        }
        kgyVarLud.zb().ycx(i2);
    }

    public void zb() {
        sya syaVar = this.ycx;
        if (syaVar != null) {
            syaVar.zb();
        }
    }

    public zb(Context context, tn tnVar) {
        this(context, tnVar, false);
    }

    public void ycx(com.bytedance.sdk.openadsdk.core.ry.sya.ycx ycxVar) {
        this.dj = ycxVar;
        sya syaVar = this.ycx;
        if (syaVar != null) {
            syaVar.ycx(ycxVar);
        }
    }

    public void ycx(dy dyVar) {
        sya syaVarYcx = ycx.ycx(this.zb, this.sya, this.lud);
        this.ycx = syaVarYcx;
        if (syaVarYcx != null) {
            syaVarYcx.ycx();
            this.ycx.ycx(dyVar);
        }
    }

    public sya ycx() {
        return this.ycx;
    }
}
