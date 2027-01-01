package com.bytedance.sdk.openadsdk.core.jc;

import android.content.Context;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Log;
import androidx.annotation.Nullable;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.api.banner.PAGBannerAd;
import com.bytedance.sdk.openadsdk.api.banner.PAGBannerAdLoadListener;
import com.bytedance.sdk.openadsdk.api.banner.PAGBannerSize;
import com.bytedance.sdk.openadsdk.utils.dwi;
import com.bytedance.sdk.openadsdk.utils.yzp;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public class fby {
    private PAGBannerAdLoadListener dj;
    private com.bytedance.sdk.openadsdk.core.model.tn fby;
    private final Context sya;
    private AdSlot ycx;
    private final AtomicBoolean lud = new AtomicBoolean(false);
    private int lt = 5;
    private final dwi ul = dwi.sya();
    private final com.bytedance.sdk.openadsdk.core.tn zb = com.bytedance.sdk.openadsdk.core.pmi.sya();

    private fby(Context context) {
        if (context != null) {
            this.sya = context.getApplicationContext();
        } else {
            this.sya = com.bytedance.sdk.openadsdk.core.pmi.ycx();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ycx(com.bytedance.sdk.openadsdk.core.model.ycx ycxVar, com.bytedance.sdk.openadsdk.core.model.sya syaVar, AdSlot adSlot) {
        if (ycxVar.lud() == null || ycxVar.lud().isEmpty()) {
            ycx(-3, com.bytedance.sdk.openadsdk.core.jw.ycx(-3));
            syaVar.ycx(-3);
            syaVar.sya(8);
            com.bytedance.sdk.openadsdk.core.model.sya.ycx(syaVar);
            return;
        }
        com.bytedance.sdk.openadsdk.core.model.tn tnVarJc = ycxVar.jc();
        this.fby = tnVarJc;
        if (tnVarJc.pj()) {
            com.bytedance.sdk.openadsdk.xkz.sya.ycx().ycx(this.fby);
        }
        ycx(this.fby, adSlot);
        if (com.bytedance.sdk.component.utils.syc.sya()) {
            Log.e("ExpressAdLoadManager", "onAdLoad: net work response duration = " + this.ul.dj() + "run in  " + Thread.currentThread().getName());
        }
        if (this.lud.getAndSet(false)) {
            yzp.ycx(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.jc.fby.2
                @Override // java.lang.Runnable
                public void run() {
                    long jElapsedRealtime = SystemClock.elapsedRealtime();
                    if (fby.this.fby != null) {
                        fby fbyVar = fby.this;
                        fbyVar.ycx(fbyVar.fby, jElapsedRealtime);
                    }
                }
            });
        }
    }

    public static fby ycx(Context context) {
        return new fby(context);
    }

    public void ycx(AdSlot adSlot, int i2, @Nullable com.bytedance.sdk.openadsdk.common.ul ulVar) {
        this.ul.lud();
        if (this.lud.get()) {
            return;
        }
        this.lt = i2;
        this.lud.set(true);
        this.ycx = adSlot;
        if (ulVar instanceof PAGBannerAdLoadListener) {
            this.dj = (PAGBannerAdLoadListener) ulVar;
        }
        ycx(adSlot);
    }

    private void ycx(final AdSlot adSlot) {
        if (adSlot == null) {
            return;
        }
        com.bytedance.sdk.openadsdk.core.model.tru truVar = new com.bytedance.sdk.openadsdk.core.model.tru();
        truVar.jw = 2;
        this.zb.ycx(adSlot, truVar, this.lt, new com.bytedance.sdk.openadsdk.core.wwx() { // from class: com.bytedance.sdk.openadsdk.core.jc.fby.1
            @Override // com.bytedance.sdk.openadsdk.core.wwx, com.bytedance.sdk.openadsdk.core.tn.ycx
            public void ycx(com.bytedance.sdk.openadsdk.core.model.ycx ycxVar, com.bytedance.sdk.openadsdk.core.model.sya syaVar) {
                fby.this.ycx(ycxVar, syaVar, adSlot);
            }

            @Override // com.bytedance.sdk.openadsdk.core.wwx, com.bytedance.sdk.openadsdk.core.tn.ycx
            public void ycx(int i2, String str) {
                fby.this.ycx(i2, str);
            }
        });
    }

    private void ycx(com.bytedance.sdk.openadsdk.core.model.tn tnVar, AdSlot adSlot) {
        for (com.bytedance.sdk.openadsdk.core.model.tn tnVar2 : tnVar.szb()) {
            if (com.bytedance.sdk.openadsdk.core.model.tn.lud(tnVar2) && tnVar2.ci() != null && tnVar2.ci().ea() != null) {
                int iKsy = tnVar2.ksy();
                if (!com.bykv.vk.openvk.ycx.ycx.zb.ycx.fby() || (com.bytedance.sdk.openadsdk.core.pmi.dj().lud(String.valueOf(iKsy)) && com.bytedance.sdk.openadsdk.core.pmi.dj().iq())) {
                    com.bytedance.sdk.openadsdk.core.syc.ycx.zb zbVarLt = com.bytedance.sdk.openadsdk.core.model.tn.lt(tnVar2);
                    zbVarLt.ycx("material_meta", tnVar2);
                    zbVarLt.ycx("ad_slot", adSlot);
                    com.bytedance.sdk.openadsdk.core.syc.lud.ycx.ycx(zbVarLt, null);
                }
            }
        }
    }

    private PAGBannerAd ycx(com.bytedance.sdk.openadsdk.core.model.tn tnVar) {
        int width;
        int height;
        PAGBannerSize pAGBannerSizeVzs = tnVar.vzs();
        float fMin = Math.min(this.ycx.getExpressViewAcceptedHeight(), 250.0f);
        if (pAGBannerSizeVzs != null) {
            width = pAGBannerSizeVzs.getWidth();
            height = pAGBannerSizeVzs.getHeight();
        } else {
            width = 0;
            height = 0;
        }
        float expressViewAcceptedWidth = width > 0 ? width : this.ycx.getExpressViewAcceptedWidth();
        if (height > 0) {
            fMin = height;
        }
        this.ycx.setExpressViewAccepted(expressViewAcceptedWidth, fMin);
        return new com.bytedance.sdk.openadsdk.core.dj.ul(this.sya, tnVar, this.ycx);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ycx(com.bytedance.sdk.openadsdk.core.model.tn tnVar, long j) {
        if (this.dj != null) {
            PAGBannerAd pAGBannerAdYcx = ycx(tnVar);
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            long jDj = this.ul.dj();
            if (!TextUtils.isEmpty(this.ycx.getBidAdm())) {
                com.bytedance.sdk.openadsdk.dy.dj.ycx(tnVar, jDj);
            }
            this.dj.onAdLoaded(pAGBannerAdYcx);
            ycx(tnVar, jDj, j, jElapsedRealtime);
        }
    }

    private void ycx(com.bytedance.sdk.openadsdk.core.model.tn tnVar, final long j, final long j2, final long j3) {
        try {
            if (!com.bytedance.sdk.openadsdk.core.pmi.dj().hpv() || !com.bytedance.sdk.openadsdk.dv.lud.lud() || this.lt != 1 || tnVar == null || tnVar.szb() == null || tnVar.szb().isEmpty() || tnVar.dj().ycx() == null) {
                return;
            }
            final JSONObject jSONObjectYcx = tnVar.dj().ycx();
            com.bytedance.sdk.openadsdk.dj.sya.ycx(System.currentTimeMillis(), tnVar, jSONObjectYcx.optString("tag", ""), "load_ad_time", new com.bytedance.sdk.openadsdk.dy.zb.ycx() { // from class: com.bytedance.sdk.openadsdk.core.jc.fby.3
                @Override // com.bytedance.sdk.openadsdk.dy.zb.ycx, com.bytedance.sdk.openadsdk.dy.zb.zb
                public JSONObject sya() {
                    try {
                        long jOptLong = jSONObjectYcx.optLong("callback_start", 0L);
                        long j4 = j2;
                        long j5 = j4 - jOptLong;
                        long j6 = j3 - j4;
                        JSONObject jSONObjectOptJSONObject = jSONObjectYcx.optJSONObject("extra_data");
                        if (jSONObjectOptJSONObject == null) {
                            jSONObjectOptJSONObject = new JSONObject();
                        }
                        jSONObjectOptJSONObject.put("thread_dispatch_duration", j5);
                        jSONObjectOptJSONObject.put("build_banner_ad_duration", j6);
                        jSONObjectOptJSONObject.put("ad_load_duration_full", j);
                        return jSONObjectOptJSONObject;
                    } catch (Throwable th) {
                        com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48esi0V4CyBCqpswphaxVifAg==", "fvY9hwaveuaEZthciDyhJlrpKIdH7w==", "XOs5tAeZcdOSS/NcmBA=", 236);
                        return null;
                    }
                }

                @Override // com.bytedance.sdk.openadsdk.dy.zb.ycx, com.bytedance.sdk.openadsdk.dy.zb.zb
                public JSONObject zb() {
                    JSONObject jSONObject = new JSONObject();
                    try {
                        jSONObject.put("duration", jSONObjectYcx.optLong("duration", 0L));
                        return jSONObject;
                    } catch (Throwable th) {
                        com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48esi0V4CyBCqpswphaxVifAg==", "fvY9hwaveuaEZthciDyhJlrpKIdH7w==", "XOs5sBuoQ9SPRA==", 215);
                        return jSONObject;
                    }
                }
            });
        } catch (Throwable th) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48esi0V4CyBCqpswphaxVifAg==", "fvY9hwaveuaEZthciDyhJlrpKIc=", "Ses9mhGoSMOsRdZZuBitLQ==", 244);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ycx(int i2, String str) {
        PAGBannerAdLoadListener pAGBannerAdLoadListener;
        if (!this.lud.getAndSet(false) || (pAGBannerAdLoadListener = this.dj) == null) {
            return;
        }
        pAGBannerAdLoadListener.onError(i2, str);
    }
}
