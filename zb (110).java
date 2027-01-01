package com.bytedance.sdk.component.adexpress.zb;

import android.content.Context;
import android.view.View;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public class zb implements jc {
    private ry dj;
    private int lud;
    private fby sya;
    private Context ycx;
    private com.bytedance.sdk.component.adexpress.dynamic.ycx.ycx zb;

    public zb(Context context, ry ryVar, boolean z, com.bytedance.sdk.component.adexpress.dynamic.lud.fby fbyVar, fby fbyVar2, com.bytedance.sdk.component.adexpress.dynamic.lt.ycx ycxVar, com.bytedance.sdk.component.adexpress.dynamic.ycx.ycx ycxVar2) {
        this.ycx = context;
        this.dj = ryVar;
        this.sya = fbyVar2;
        if (ycxVar2 != null) {
            this.zb = ycxVar2;
        } else {
            this.zb = new com.bytedance.sdk.component.adexpress.dynamic.ycx.ycx(context, z, fbyVar, ryVar, ycxVar);
        }
        this.zb.ycx(this.sya);
        if (fbyVar instanceof com.bytedance.sdk.component.adexpress.dynamic.lud.ul) {
            this.lud = 3;
        } else {
            this.lud = 2;
        }
    }

    @Override // com.bytedance.sdk.component.adexpress.zb.jc
    public boolean ycx(final jc.ycx ycxVar) {
        this.dj.lud().ycx(this.lud);
        this.zb.ycx(new ul() { // from class: com.bytedance.sdk.component.adexpress.zb.zb.1
            @Override // com.bytedance.sdk.component.adexpress.zb.ul
            public void ycx(View view, xkz xkzVar) {
                if (ycxVar.sya()) {
                    return;
                }
                zb.this.dj.lud().lud(zb.this.lud);
                zb.this.dj.lud().lt(zb.this.lud);
                zb.this.dj.lud().jw();
                syc sycVarZb = ycxVar.zb();
                if (sycVarZb == null) {
                    return;
                }
                sycVarZb.ycx(zb.this.zb, xkzVar);
                ycxVar.ycx(true);
            }

            @Override // com.bytedance.sdk.component.adexpress.zb.ul
            public void ycx(int i2, String str) {
                zb.this.dj.lud().ycx(zb.this.lud, i2, str, ycxVar.zb(zb.this));
                boolean zZb = ycxVar.zb(zb.this);
                jc.ycx ycxVar2 = ycxVar;
                if (zZb) {
                    ycxVar2.ycx(zb.this);
                    return;
                }
                syc sycVarZb = ycxVar2.zb();
                if (sycVarZb == null) {
                    return;
                }
                sycVarZb.a_(i2);
            }
        });
        return true;
    }

    public com.bytedance.sdk.component.adexpress.dynamic.dj zb() {
        com.bytedance.sdk.component.adexpress.dynamic.ycx.ycx ycxVar = this.zb;
        if (ycxVar != null) {
            return ycxVar.dj();
        }
        return null;
    }

    @Override // com.bytedance.sdk.component.adexpress.zb.jc
    public void ycx() {
        com.bytedance.sdk.component.adexpress.dynamic.ycx.ycx ycxVar = this.zb;
        if (ycxVar != null) {
            ycxVar.zb();
        }
    }
}
