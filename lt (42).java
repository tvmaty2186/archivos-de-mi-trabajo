package com.bytedance.sdk.component.adexpress.zb;

import android.content.Context;
import android.view.View;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public class lt implements jc {
    private ry sya;
    private Context ycx;
    private ycx zb;

    public lt(Context context, ry ryVar, ycx ycxVar) {
        this.ycx = context;
        this.zb = ycxVar;
        this.sya = ryVar;
    }

    @Override // com.bytedance.sdk.component.adexpress.zb.jc
    public boolean ycx(final jc.ycx ycxVar) {
        this.sya.lud().ul(0);
        this.zb.ycx(new ul() { // from class: com.bytedance.sdk.component.adexpress.zb.lt.1
            @Override // com.bytedance.sdk.component.adexpress.zb.ul
            public void ycx(View view, xkz xkzVar) {
                if (ycxVar.sya()) {
                    return;
                }
                syc sycVarZb = ycxVar.zb();
                if (sycVarZb != null) {
                    sycVarZb.ycx(lt.this.zb, xkzVar);
                }
                ycxVar.ycx(true);
            }

            @Override // com.bytedance.sdk.component.adexpress.zb.ul
            public void ycx(int i2, String str) {
                syc sycVarZb = ycxVar.zb();
                if (sycVarZb != null) {
                    sycVarZb.a_(i2);
                }
            }
        });
        return true;
    }

    @Override // com.bytedance.sdk.component.adexpress.zb.jc
    public void ycx() {
    }

    public void ycx(sya syaVar) {
        this.zb.ycx(syaVar);
    }
}
