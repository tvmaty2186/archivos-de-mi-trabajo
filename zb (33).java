package com.bytedance.sdk.openadsdk.component.reward;

import android.content.Context;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.core.av;
import com.bytedance.sdk.openadsdk.core.model.tn;
import com.bytedance.sdk.openadsdk.core.yzp;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public class zb {
    public static boolean ycx(final com.bytedance.sdk.openadsdk.component.reward.ycx.zb zbVar) {
        com.bytedance.sdk.openadsdk.activity.single.zb zbVarNji;
        int iAeu = 0;
        if (zbVar == null) {
            return false;
        }
        com.bytedance.sdk.openadsdk.activity.single.fby fbyVar = zbVar.uu;
        if (fbyVar == null || fbyVar.nji() == null) {
            zbVarNji = null;
        } else {
            zbVarNji = zbVar.uu.nji();
            if (zbVarNji != null) {
                iAeu = zbVarNji.aeu();
            }
        }
        boolean zYcx = yzp.ycx(zbVar.yzp, zbVar.zb, zbVar.lud, zbVar.dj ? 7 : 5, iAeu);
        if (zYcx) {
            if (zbVar.zb != null) {
                av.ycx().ycx(zbVar.zb, new av.zb() { // from class: com.bytedance.sdk.openadsdk.component.reward.zb.2
                    @Override // com.bytedance.sdk.openadsdk.core.av.zb
                    public void ycx() {
                        com.bytedance.sdk.openadsdk.core.syc.dj.zb zbVar2;
                        com.bytedance.sdk.openadsdk.component.reward.ycx.zb zbVar3 = zbVar;
                        if (zbVar3 == null || (zbVar2 = zbVar3.dwi) == null) {
                            return;
                        }
                        zbVar2.ui();
                    }
                });
            }
            if (zbVarNji != null && zbVarNji.oty()) {
                zbVarNji.bhi();
            }
        }
        return zYcx;
    }

    public static void ycx(final tn tnVar, final boolean z, final boolean z2) {
        com.bytedance.sdk.openadsdk.core.syc.zb().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.component.reward.zb.1
            @Override // java.lang.Runnable
            public void run() {
                tn tnVar2 = tnVar;
                if (tnVar2 == null || tnVar2.oiz() || tn.ul(tnVar)) {
                    return;
                }
                try {
                    Context contextYcx = com.bytedance.sdk.openadsdk.core.pmi.ycx();
                    AdSlot adSlotQn = tnVar.qn();
                    if (adSlotQn != null) {
                        boolean zSya = com.bytedance.sdk.openadsdk.utils.zb.sya();
                        boolean z3 = z2;
                        if (zSya) {
                            if (z3) {
                                pmi.ycx(contextYcx).ycx(adSlotQn.getCodeId(), tnVar);
                            } else {
                                ul.ycx(contextYcx).ycx(adSlotQn.getCodeId(), tnVar);
                            }
                        } else if (z3) {
                            wie.ycx(contextYcx).ycx(adSlotQn.getCodeId(), tnVar);
                        } else {
                            lt.ycx(contextYcx).ycx(adSlotQn.getCodeId(), tnVar);
                        }
                        if (z) {
                            boolean z4 = z2;
                            if (zSya) {
                                if (z4) {
                                    pmi.ycx(contextYcx).ycx(adSlotQn);
                                    return;
                                } else {
                                    ul.ycx(contextYcx).ycx(adSlotQn);
                                    return;
                                }
                            }
                            if (z4) {
                                wie.ycx(contextYcx).ycx(adSlotQn);
                            } else {
                                lt.ycx(contextYcx).ycx(adSlotQn);
                            }
                        }
                    }
                } catch (Throwable th) {
                    com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48erThU4CibF/J7wpdLxVk=", "eOYimhC5SMOoT9tNiQPkeQ==", "Sfsj", 74);
                }
            }
        });
    }
}
