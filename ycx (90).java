package com.bytedance.sdk.openadsdk.core.zb;

import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.core.tn;
import com.bytedance.sdk.openadsdk.dv.lud;
import com.bytedance.sdk.openadsdk.pmi.dj;
import com.bytedance.sdk.openadsdk.pmi.sya;
import com.bytedance.sdk.openadsdk.utils.oby;
import com.bytedance.sdk.openadsdk.utils.yzp;
import defpackage.do3;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public class ycx implements tn.ycx {
    private final boolean sya;
    private final tn.ycx ycx;
    private final AdSlot zb;

    public ycx(tn.ycx ycxVar, AdSlot adSlot, boolean z) {
        this.ycx = ycxVar;
        this.zb = adSlot;
        this.sya = z;
    }

    @Override // com.bytedance.sdk.openadsdk.core.tn.ycx
    public void ycx(final int i2, final String str) {
        AdSlot adSlot;
        if (this.ycx != null) {
            if (yzp.lt() || !((adSlot = this.zb) == null || adSlot.getDurationSlotType() == 5 || lud.ycx("getads_callback_async", 0) != 1)) {
                this.ycx.ycx(i2, str);
            } else {
                yzp.ycx(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.zb.ycx.1
                    @Override // java.lang.Runnable
                    public void run() {
                        ycx.this.ycx.ycx(i2, str);
                    }
                });
            }
            if (!this.sya || this.zb == null) {
                return;
            }
            sya.sya(new dj() { // from class: com.bytedance.sdk.openadsdk.core.zb.ycx.2
                @Override // com.bytedance.sdk.openadsdk.pmi.dj
                public com.bytedance.sdk.openadsdk.pmi.zb.ycx ycx() {
                    com.bytedance.sdk.openadsdk.pmi.zb.ycx ycxVarB = do3.b("load_ad");
                    ycxVarB.sya(ycx.this.zb.getCodeId());
                    ycxVarB.dj(oby.sya(ycx.this.zb.getDurationSlotType()));
                    ycxVarB.ul(oby.ycx(ycx.this.zb).toString());
                    return ycxVarB;
                }
            });
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.tn.ycx
    public void ycx(final com.bytedance.sdk.openadsdk.core.model.ycx ycxVar, final com.bytedance.sdk.openadsdk.core.model.sya syaVar) {
        AdSlot adSlot;
        if (this.ycx != null) {
            if (!yzp.lt() && ((adSlot = this.zb) == null || adSlot.getDurationSlotType() == 5 || lud.ycx("getads_callback_async", 0) != 1)) {
                yzp.ycx(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.zb.ycx.3
                    @Override // java.lang.Runnable
                    public void run() {
                        ycx.this.ycx.ycx(ycxVar, syaVar);
                    }
                });
            } else {
                this.ycx.ycx(ycxVar, syaVar);
            }
            if (!this.sya || this.zb == null) {
                return;
            }
            sya.zb(new dj() { // from class: com.bytedance.sdk.openadsdk.core.zb.ycx.4
                @Override // com.bytedance.sdk.openadsdk.pmi.dj
                public com.bytedance.sdk.openadsdk.pmi.zb.ycx ycx() {
                    com.bytedance.sdk.openadsdk.pmi.zb.ycx ycxVarB = do3.b("load_ad");
                    ycxVarB.sya(ycx.this.zb.getCodeId());
                    ycxVarB.dj(oby.sya(ycx.this.zb.getDurationSlotType()));
                    ycxVarB.ul(oby.ycx(ycx.this.zb).toString());
                    return ycxVarB;
                }
            });
        }
    }
}
