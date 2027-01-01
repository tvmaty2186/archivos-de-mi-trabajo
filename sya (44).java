package com.bytedance.sdk.openadsdk.ok;

import com.bytedance.sdk.component.adexpress.lud.lud;
import com.bytedance.sdk.component.ycx.htf;
import com.bytedance.sdk.openadsdk.core.jc.tru;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public class sya extends htf {
    @Override // com.bytedance.sdk.component.ycx.htf
    public void dj() {
        if (tru.tru()) {
            lud.ycx().zb(this.jw, ((htf) this).fby);
        } else {
            lud.ycx().ycx(this.jw, ((htf) this).fby);
        }
    }

    @Override // com.bytedance.sdk.component.ycx.htf
    public void sya() {
        if (this.jw != null) {
            if (tru.tru()) {
                lud.ycx().zb(this.jw, this, ((htf) this).fby);
            } else {
                lud.ycx().ycx(this.jw, this, ((htf) this).fby);
            }
        }
    }
}
