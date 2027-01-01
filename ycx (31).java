package com.bytedance.sdk.openadsdk.component.zb;

import android.content.Context;
import android.text.TextUtils;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeAd;
import com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeAdLoadListener;
import com.bytedance.sdk.openadsdk.common.ul;
import com.bytedance.sdk.openadsdk.core.jw;
import com.bytedance.sdk.openadsdk.core.model.sya;
import com.bytedance.sdk.openadsdk.core.model.tru;
import com.bytedance.sdk.openadsdk.core.pmi;
import com.bytedance.sdk.openadsdk.core.syc.ycx.zb;
import com.bytedance.sdk.openadsdk.core.tn;
import com.bytedance.sdk.openadsdk.core.wwx;
import com.bytedance.sdk.openadsdk.dy.dj;
import com.bytedance.sdk.openadsdk.oem.IPBroadcastReceiver;
import com.bytedance.sdk.openadsdk.utils.dwi;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public class ycx {
    private static volatile ycx ycx;
    private final tn zb = pmi.sya();

    private ycx() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ycx(com.bytedance.sdk.openadsdk.core.model.ycx ycxVar, sya syaVar, Context context, AdSlot adSlot, ul ulVar, dwi dwiVar) {
        if (ycxVar.lud() == null || ycxVar.lud().isEmpty()) {
            ulVar.onError(-3, jw.ycx(-3));
            syaVar.ycx(-3);
            syaVar.sya(4);
            sya.ycx(syaVar);
            return;
        }
        List<com.bytedance.sdk.openadsdk.core.model.tn> listLud = ycxVar.lud();
        ArrayList arrayList = new ArrayList(listLud.size());
        com.bytedance.sdk.openadsdk.xkz.sya syaVarYcx = com.bytedance.sdk.openadsdk.xkz.sya.ycx();
        int iZb = com.bytedance.sdk.openadsdk.xkz.sya.zb();
        int i2 = 0;
        for (com.bytedance.sdk.openadsdk.core.model.tn tnVar : listLud) {
            if (com.bytedance.sdk.openadsdk.core.model.tn.lud(tnVar) || (tnVar != null && tnVar.gjv())) {
                PAGNativeAd pAGNativeAdYcx = ycx(context, tnVar, adSlot);
                if (ulVar instanceof PAGNativeAdLoadListener) {
                    arrayList.add(pAGNativeAdYcx);
                }
                if (i2 < iZb && tnVar.pj()) {
                    syaVarYcx.ycx(tnVar);
                    i2++;
                }
            }
            if (com.bytedance.sdk.openadsdk.core.model.tn.lud(tnVar) && tnVar.ci() != null && tnVar.ci().ea() != null) {
                int iKsy = tnVar.ksy();
                if (!com.bykv.vk.openvk.ycx.ycx.zb.ycx.fby() || (pmi.dj().lud(String.valueOf(iKsy)) && pmi.dj().iq())) {
                    zb zbVarLt = com.bytedance.sdk.openadsdk.core.model.tn.lt(tnVar);
                    zbVarLt.ycx("material_meta", tnVar);
                    zbVarLt.ycx("ad_slot", adSlot);
                    com.bytedance.sdk.openadsdk.core.syc.lud.ycx.ycx(zbVarLt, null);
                }
                IPBroadcastReceiver.zb(context, tnVar);
            }
        }
        boolean z = ulVar instanceof PAGNativeAdLoadListener;
        if (!z || arrayList.isEmpty()) {
            ulVar.onError(-4, jw.ycx(-4));
            syaVar.ycx(-4);
            syaVar.sya(4);
            sya.ycx(syaVar);
            return;
        }
        if (adSlot != null && !TextUtils.isEmpty(adSlot.getBidAdm())) {
            dj.ycx(listLud.get(0), dwiVar.dj());
        }
        if (z) {
            ((PAGNativeAdLoadListener) ulVar).onAdLoaded(arrayList.get(0));
        }
        if (syaVar.lud() == null || syaVar.lud().isEmpty()) {
            return;
        }
        syaVar.sya(4);
        sya.ycx(syaVar);
    }

    public static ycx ycx() {
        if (ycx == null) {
            synchronized (ycx.class) {
                try {
                    if (ycx == null) {
                        ycx = new ycx();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return ycx;
    }

    public void ycx(final Context context, final AdSlot adSlot, final ul ulVar) {
        final dwi dwiVarZb = dwi.zb();
        this.zb.ycx(adSlot, new tru(), 5, new wwx() { // from class: com.bytedance.sdk.openadsdk.component.zb.ycx.1
            @Override // com.bytedance.sdk.openadsdk.core.wwx, com.bytedance.sdk.openadsdk.core.tn.ycx
            public void ycx(com.bytedance.sdk.openadsdk.core.model.ycx ycxVar, sya syaVar) {
                ycx.this.ycx(ycxVar, syaVar, context, adSlot, ulVar, dwiVarZb);
            }

            @Override // com.bytedance.sdk.openadsdk.core.wwx, com.bytedance.sdk.openadsdk.core.tn.ycx
            public void ycx(int i2, String str) {
                ulVar.onError(i2, str);
            }
        });
    }

    private PAGNativeAd ycx(Context context, com.bytedance.sdk.openadsdk.core.model.tn tnVar, AdSlot adSlot) {
        if (tnVar.aq() != 2) {
            return new com.bytedance.sdk.openadsdk.ycx.zb.zb(context, tnVar, 5, adSlot);
        }
        if (tnVar.ci() != null) {
            return new com.bytedance.sdk.openadsdk.ycx.zb.ycx.zb(context, tnVar, adSlot);
        }
        return new com.bytedance.sdk.openadsdk.ycx.zb.ycx.sya(context, tnVar, adSlot);
    }
}
