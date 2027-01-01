package com.bytedance.sdk.openadsdk.component.reward;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.bytedance.sdk.component.utils.hf;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.TTAdConstant;
import com.bytedance.sdk.openadsdk.api.reward.PAGRewardedAd;
import com.bytedance.sdk.openadsdk.api.reward.PAGRewardedAdLoadListener;
import com.bytedance.sdk.openadsdk.core.model.av;
import com.bytedance.sdk.openadsdk.core.model.oty;
import com.bytedance.sdk.openadsdk.core.model.tn;
import com.bytedance.sdk.openadsdk.core.model.tru;
import com.bytedance.sdk.openadsdk.core.wwx;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public class wie {

    @SuppressLint({"StaticFieldLeak"})
    private static volatile wie ycx;
    private com.bytedance.sdk.component.fby.zb.sya lud;
    private final Context zb;
    private final AtomicBoolean sya = new AtomicBoolean(false);
    private final List<zb> dj = Collections.synchronizedList(new ArrayList());
    private final hf.ycx lt = new hf.ycx() { // from class: com.bytedance.sdk.openadsdk.component.reward.wie.6
        @Override // com.bytedance.sdk.component.utils.hf.ycx
        public void ycx(Context context, Intent intent, boolean z, int i2) {
            if (z) {
                if (wie.this.lud == null) {
                    wie wieVar = wie.this;
                    wieVar.lud = new com.bytedance.sdk.openadsdk.component.reward.sya("net connect task", wieVar.dj);
                }
                com.bytedance.sdk.component.utils.jw.ycx().post(wie.this.lud);
            }
        }
    };

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static class ycx implements PAGRewardedAdLoadListener {
        private final PAGRewardedAdLoadListener dj;
        private final boolean lud;
        private final com.bytedance.sdk.openadsdk.core.model.ycx sya;
        private final Context ycx;
        private final AdSlot zb;

        public ycx(Context context, AdSlot adSlot, com.bytedance.sdk.openadsdk.core.model.ycx ycxVar, PAGRewardedAdLoadListener pAGRewardedAdLoadListener, boolean z) {
            this.ycx = context;
            this.zb = adSlot;
            this.sya = ycxVar;
            this.dj = pAGRewardedAdLoadListener;
            this.lud = z;
        }

        @Override // com.bytedance.sdk.openadsdk.api.PAGLoadListener, com.bytedance.sdk.openadsdk.common.ul
        public void onError(int i2, String str) {
            PAGRewardedAdLoadListener pAGRewardedAdLoadListener = this.dj;
            if (pAGRewardedAdLoadListener != null) {
                pAGRewardedAdLoadListener.onError(i2, str);
            }
        }

        @Override // com.bytedance.sdk.openadsdk.api.PAGLoadListener
        /* JADX INFO: renamed from: ycx, reason: merged with bridge method [inline-methods] */
        public void onAdLoaded(PAGRewardedAd pAGRewardedAd) {
            wie.ycx(this.ycx).ycx(this.zb, this.sya, this.dj, pAGRewardedAd, this.lud);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static class zb extends com.bytedance.sdk.component.fby.zb.sya {
        final com.bytedance.sdk.openadsdk.core.model.ycx sya;
        final tn ycx;
        final AdSlot zb;

        public zb(tn tnVar, AdSlot adSlot, com.bytedance.sdk.openadsdk.core.model.ycx ycxVar) {
            super("Reward Task");
            this.ycx = tnVar;
            this.zb = adSlot;
            this.sya = ycxVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            tn tnVar = this.ycx;
            if (tnVar == null || tnVar.ci() == null) {
                return;
            }
            com.bytedance.sdk.openadsdk.core.syc.ycx.zb zbVarLt = tn.lt(this.ycx);
            zbVarLt.ycx("material_meta", this.ycx);
            zbVarLt.ycx("ad_slot", this.zb);
            com.bytedance.sdk.openadsdk.core.syc.lud.ycx.ycx(zbVarLt, new com.bykv.vk.openvk.ycx.ycx.ycx.lud.zb() { // from class: com.bytedance.sdk.openadsdk.component.reward.wie.zb.1
                @Override // com.bykv.vk.openvk.ycx.ycx.ycx.lud.ycx.InterfaceC0043ycx
                public void ycx(com.bykv.vk.openvk.ycx.ycx.ycx.sya.sya syaVar, int i2) {
                    dy dyVarYcx = dy.ycx(com.bytedance.sdk.openadsdk.core.pmi.ycx());
                    zb zbVar = zb.this;
                    dyVarYcx.ycx(zbVar.zb, zbVar.sya);
                }

                @Override // com.bykv.vk.openvk.ycx.ycx.ycx.lud.ycx.InterfaceC0043ycx
                public void ycx(com.bykv.vk.openvk.ycx.ycx.ycx.sya.sya syaVar, int i2, String str) {
                }
            });
        }
    }

    private wie(Context context) {
        this.zb = context == null ? com.bytedance.sdk.openadsdk.core.pmi.ycx() : context.getApplicationContext();
        zb();
    }

    private void sya() {
        if (this.sya.get()) {
            this.sya.set(false);
            try {
                hf.ycx(this.lt);
            } catch (Exception e) {
                com.bytedance.sdk.openadsdk.oty.sya.ycx(e, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48erThU4CibF/J7wpdLxVk=", "aes6lBG4X86ET9hxgxCkBVrgLJIGrg==", "TuA/kAS1etOFWPlYmCOlK17nO5AR", TTAdConstant.VIDEO_COVER_URL_CODE);
            }
        }
    }

    private void ycx(final com.bytedance.sdk.openadsdk.core.model.ycx ycxVar, tn tnVar, htf htfVar, final AdSlot adSlot, final boolean z, sya syaVar) {
        final htf htfVar2;
        final sya syaVar2;
        if (z && !av.sya(tnVar) && com.bytedance.sdk.openadsdk.core.pmi.dj().tru(adSlot.getCodeId()).dj == 1 && !com.bytedance.sdk.component.utils.pmi.dj(this.zb)) {
            ycx(new zb(tnVar, adSlot, ycxVar));
            return;
        }
        boolean z2 = false;
        boolean z3 = syaVar != null && com.bytedance.sdk.openadsdk.core.pmi.dj().tru() == 1;
        if (av.sya(tnVar)) {
            htfVar2 = htfVar;
            syaVar2 = syaVar;
            if (z) {
                dy.ycx(this.zb).ycx(adSlot, ycxVar);
            }
        } else {
            if (tnVar.ci() != null) {
                com.bytedance.sdk.openadsdk.core.syc.ycx.zb zbVarLt = tn.lt(tnVar);
                zbVarLt.ycx("material_meta", tnVar);
                zbVarLt.ycx("ad_slot", adSlot);
                htfVar2 = htfVar;
                syaVar2 = syaVar;
                com.bytedance.sdk.openadsdk.core.syc.lud.ycx.ycx(zbVarLt, new com.bykv.vk.openvk.ycx.ycx.ycx.lud.zb() { // from class: com.bytedance.sdk.openadsdk.component.reward.wie.4
                    @Override // com.bykv.vk.openvk.ycx.ycx.ycx.lud.ycx.InterfaceC0043ycx
                    public void ycx(com.bykv.vk.openvk.ycx.ycx.ycx.sya.sya syaVar3, int i2) {
                        htfVar2.zb();
                        if (z) {
                            dy.ycx(wie.this.zb).ycx(adSlot, ycxVar);
                        } else {
                            if (syaVar2 == null || com.bytedance.sdk.openadsdk.core.pmi.dj().tru() != 1) {
                                return;
                            }
                            syaVar2.onAdLoaded(htfVar2.ycx());
                        }
                    }

                    @Override // com.bykv.vk.openvk.ycx.ycx.ycx.lud.ycx.InterfaceC0043ycx
                    public void ycx(com.bykv.vk.openvk.ycx.ycx.ycx.sya.sya syaVar3, int i2, String str) {
                        if (syaVar2 == null || com.bytedance.sdk.openadsdk.core.pmi.dj().tru() != 1) {
                            return;
                        }
                        syaVar2.onError(i2, str);
                    }
                });
            } else {
                htfVar2 = htfVar;
                syaVar2 = syaVar;
                z2 = z3;
            }
            z3 = z2;
        }
        if (z3) {
            syaVar2.onAdLoaded(htfVar2.ycx());
        }
    }

    private void zb(final AdSlot adSlot, final PAGRewardedAdLoadListener pAGRewardedAdLoadListener) {
        if (com.bytedance.sdk.component.utils.syc.sya()) {
            com.bykv.vk.openvk.ycx.ycx.ycx.ul.zb.ycx(adSlot.getBidAdm());
        }
        final long jCurrentTimeMillis = System.currentTimeMillis();
        tru truVar = new tru();
        truVar.zb = 1;
        if (com.bytedance.sdk.openadsdk.core.pmi.dj().ry(adSlot.getCodeId()) || adSlot.getExpressViewAcceptedWidth() > 0.0f || adSlot.isExpressAd()) {
            truVar.jw = 2;
        }
        com.bytedance.sdk.openadsdk.core.pmi.sya().ycx(adSlot, truVar, 7, new wwx() { // from class: com.bytedance.sdk.openadsdk.component.reward.wie.2
            boolean ycx = false;

            @Override // com.bytedance.sdk.openadsdk.core.wwx, com.bytedance.sdk.openadsdk.core.tn.ycx
            public void ycx(com.bytedance.sdk.openadsdk.core.model.ycx ycxVar, com.bytedance.sdk.openadsdk.core.model.sya syaVar) {
                com.bytedance.sdk.openadsdk.core.model.ycx ycxVar2;
                if (ycxVar.lud() == null || ycxVar.lud().isEmpty()) {
                    PAGRewardedAdLoadListener pAGRewardedAdLoadListener2 = pAGRewardedAdLoadListener;
                    if (pAGRewardedAdLoadListener2 != null) {
                        pAGRewardedAdLoadListener2.onError(-3, com.bytedance.sdk.openadsdk.core.jw.ycx(-3));
                        syaVar.ycx(-3);
                        syaVar.sya(6);
                        com.bytedance.sdk.openadsdk.core.model.sya.ycx(syaVar);
                        return;
                    }
                    return;
                }
                htf htfVar = new htf(wie.this.zb, ycxVar, adSlot);
                if (!TextUtils.isEmpty(adSlot.getBidAdm())) {
                    com.bytedance.sdk.openadsdk.wwx.ycx.dj.ycx().ycx(ycxVar.lud().isEmpty() ? null : ycxVar.lud().get(0));
                    com.bytedance.sdk.openadsdk.dy.dj.ycx(ycxVar.ul(), System.currentTimeMillis() - jCurrentTimeMillis);
                }
                if (pAGRewardedAdLoadListener == null || com.bytedance.sdk.openadsdk.core.pmi.dj().tru() != 0) {
                    ycxVar2 = ycxVar;
                } else {
                    wie.this.ycx(adSlot, ycxVar, pAGRewardedAdLoadListener, htfVar.ycx(), this.ycx);
                    ycxVar2 = ycxVar;
                }
                wie.this.ycx(ycxVar2, htfVar, adSlot, false, pAGRewardedAdLoadListener);
            }

            @Override // com.bytedance.sdk.openadsdk.core.wwx, com.bytedance.sdk.openadsdk.core.tn.ycx
            public void ycx(int i2, String str) {
                PAGRewardedAdLoadListener pAGRewardedAdLoadListener2 = pAGRewardedAdLoadListener;
                if (pAGRewardedAdLoadListener2 != null) {
                    pAGRewardedAdLoadListener2.onError(i2, str);
                }
            }

            @Override // com.bytedance.sdk.openadsdk.core.wwx, com.bytedance.sdk.openadsdk.core.thx
            public String ycx() {
                if (!TextUtils.isEmpty(adSlot.getBidAdm())) {
                    return null;
                }
                String strYcx = dy.ycx(wie.this.zb).ycx(adSlot.getCodeId(), true);
                if (TextUtils.isEmpty(strYcx)) {
                    return null;
                }
                return strYcx;
            }

            @Override // com.bytedance.sdk.openadsdk.core.wwx, com.bytedance.sdk.openadsdk.core.thx
            public boolean ycx(com.bytedance.sdk.openadsdk.core.model.ycx ycxVar) {
                boolean zYcx = dy.ycx(wie.this.zb).ycx(ycxVar);
                this.ycx = zYcx;
                return zYcx;
            }
        });
    }

    public void finalize() throws Throwable {
        super.finalize();
        if (this.lud != null) {
            try {
                com.bytedance.sdk.component.utils.jw.ycx().removeCallbacks(this.lud);
            } catch (Exception e) {
                com.bytedance.sdk.openadsdk.oty.sya.ycx(e, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48erThU4CibF/J7wpdLxVk=", "aes6lBG4X86ET9hxgxCkBVrgLJIGrg==", "XecjlA+1c8I=", 438);
            }
            this.lud = null;
        }
        sya();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void sya(AdSlot adSlot) {
        dy.ycx(this.zb).ycx(adSlot.getCodeId());
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static class sya implements PAGRewardedAdLoadListener {
        private final com.bytedance.sdk.openadsdk.core.model.ycx dj;
        private final AtomicInteger sya;
        private final PAGRewardedAdLoadListener ycx;
        private final AtomicBoolean zb;

        private sya(PAGRewardedAdLoadListener pAGRewardedAdLoadListener, com.bytedance.sdk.openadsdk.core.model.ycx ycxVar) {
            this.zb = new AtomicBoolean(false);
            this.ycx = pAGRewardedAdLoadListener;
            this.dj = ycxVar;
            this.sya = new AtomicInteger(ycx());
        }

        private int ycx() {
            if (!this.dj.lt()) {
                return 0;
            }
            int i2 = 0;
            for (int i3 = 0; i3 < this.dj.lud().size(); i3++) {
                tn tnVar = this.dj.lud().get(i3);
                if (tnVar != null && !av.sya(tnVar) && tnVar.ci() != null) {
                    i2++;
                }
            }
            return i2;
        }

        @Override // com.bytedance.sdk.openadsdk.api.PAGLoadListener, com.bytedance.sdk.openadsdk.common.ul
        public void onError(int i2, String str) {
            if (this.sya.decrementAndGet() > 0 || this.ycx == null || !this.zb.compareAndSet(false, true)) {
                return;
            }
            this.ycx.onError(i2, str);
            com.bytedance.sdk.openadsdk.dy.dj.ycx("choose_ad_load_error", false, new com.bytedance.sdk.openadsdk.dy.zb() { // from class: com.bytedance.sdk.openadsdk.component.reward.wie.sya.1
                @Override // com.bytedance.sdk.openadsdk.dy.zb
                @Nullable
                public com.bytedance.sdk.openadsdk.dy.ycx.sya ycx() throws Exception {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("req_id", sya.this.dj.sya());
                    return com.bytedance.sdk.openadsdk.dy.ycx.dj.zb().ycx("choose_ad_load_error").zb(jSONObject.toString());
                }
            });
        }

        @Override // com.bytedance.sdk.openadsdk.api.PAGLoadListener
        /* JADX INFO: renamed from: ycx, reason: merged with bridge method [inline-methods] */
        public void onAdLoaded(PAGRewardedAd pAGRewardedAd) {
            this.sya.decrementAndGet();
            if (this.ycx == null || !this.zb.compareAndSet(false, true)) {
                return;
            }
            this.ycx.onAdLoaded(pAGRewardedAd);
        }
    }

    private void zb(final AdSlot adSlot) {
        tru truVar = new tru();
        truVar.zb = 2;
        if (com.bytedance.sdk.openadsdk.core.pmi.dj().ry(adSlot.getCodeId()) || adSlot.getExpressViewAcceptedWidth() > 0.0f || adSlot.isExpressAd()) {
            truVar.jw = 2;
        }
        com.bytedance.sdk.openadsdk.core.pmi.sya().ycx(adSlot, truVar, 7, new wwx() { // from class: com.bytedance.sdk.openadsdk.component.reward.wie.1
            boolean ycx = false;

            @Override // com.bytedance.sdk.openadsdk.core.wwx, com.bytedance.sdk.openadsdk.core.tn.ycx
            public void ycx(com.bytedance.sdk.openadsdk.core.model.ycx ycxVar, com.bytedance.sdk.openadsdk.core.model.sya syaVar) {
                if (this.ycx || ycxVar.lud() == null || ycxVar.lud().isEmpty()) {
                    return;
                }
                wie.this.ycx(ycxVar, new htf(wie.this.zb, ycxVar, adSlot), adSlot, true, (PAGRewardedAdLoadListener) null);
            }

            @Override // com.bytedance.sdk.openadsdk.core.wwx, com.bytedance.sdk.openadsdk.core.thx
            public String ycx() {
                return dy.ycx(wie.this.zb).ycx(adSlot.getCodeId(), false);
            }

            @Override // com.bytedance.sdk.openadsdk.core.wwx, com.bytedance.sdk.openadsdk.core.thx
            public boolean ycx(com.bytedance.sdk.openadsdk.core.model.ycx ycxVar) {
                boolean zYcx = dy.ycx(wie.this.zb).ycx(ycxVar);
                this.ycx = zYcx;
                return zYcx;
            }

            @Override // com.bytedance.sdk.openadsdk.core.wwx, com.bytedance.sdk.openadsdk.core.tn.ycx
            public void ycx(int i2, String str) {
            }
        });
    }

    private void zb() {
        if (this.sya.get()) {
            return;
        }
        this.sya.set(true);
        hf.ycx(this.lt, this.zb);
    }

    public static wie ycx(Context context) {
        if (ycx == null) {
            synchronized (wie.class) {
                try {
                    if (ycx == null) {
                        ycx = new wie(context);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return ycx;
    }

    public void ycx(AdSlot adSlot) {
        if (adSlot == null || TextUtils.isEmpty(adSlot.getCodeId()) || !TextUtils.isEmpty(adSlot.getBidAdm())) {
            return;
        }
        zb(adSlot);
    }

    public void ycx(String str, tn tnVar) {
        dy.ycx(this.zb).ycx(str, tnVar);
    }

    public void ycx() {
        try {
            dy.ycx(this.zb).ycx();
        } catch (Throwable th) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48erThU4CibF/J7wpdLxVk=", "aes6lBG4X86ET9hxgxCkBVrgLJIGrg==", "WOIolBGdZcujS9RViQ==", 158);
        }
    }

    public void ycx(AdSlot adSlot, PAGRewardedAdLoadListener pAGRewardedAdLoadListener) {
        zb(adSlot, pAGRewardedAdLoadListener);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ycx(com.bytedance.sdk.openadsdk.core.model.ycx ycxVar, htf htfVar, AdSlot adSlot, boolean z, PAGRewardedAdLoadListener pAGRewardedAdLoadListener) {
        htf htfVar2;
        boolean z2;
        AdSlot adSlot2;
        wie wieVar;
        if (!z) {
            com.bytedance.sdk.openadsdk.xkz.sya.ycx().ycx(ycxVar.ul());
        }
        AdSlot adSlot3 = adSlot;
        sya syaVar = new sya(new ycx(this.zb, adSlot3, ycxVar, pAGRewardedAdLoadListener, false), ycxVar);
        ycx(ycxVar);
        int i2 = 0;
        while (i2 < ycxVar.lud().size()) {
            tn tnVar = ycxVar.lud().get(i2);
            int iIq = tnVar.iq();
            if (i2 == 0 && iIq == 43) {
                tnVar.ci().lt(0);
            }
            if (com.bytedance.sdk.openadsdk.component.reward.sya.fby.ycx(tnVar)) {
                if (com.bytedance.sdk.openadsdk.component.reward.sya.fby.lud()) {
                    tnVar.ci().lt(0);
                    htfVar2 = htfVar;
                    z2 = z;
                    adSlot2 = adSlot3;
                    wieVar = this;
                    wieVar.ycx(ycxVar, tnVar, htfVar2, adSlot2, z2, syaVar);
                } else {
                    htfVar2 = htfVar;
                    z2 = z;
                    adSlot2 = adSlot3;
                    wieVar = this;
                }
            } else {
                htfVar2 = htfVar;
                z2 = z;
                adSlot2 = adSlot3;
                wieVar = this;
                wieVar.ycx(ycxVar, tnVar, htfVar2, adSlot2, z2, syaVar);
            }
            if (ycxVar.jw() && iIq != 43) {
                return;
            }
            i2++;
            this = wieVar;
            htfVar = htfVar2;
            adSlot3 = adSlot2;
            z = z2;
        }
    }

    private void ycx(com.bytedance.sdk.openadsdk.core.model.ycx ycxVar) {
        oty otyVarEa = ycxVar.ea();
        int iDy = ycxVar.jw() ? 10 : 1;
        if (otyVarEa != null) {
            iDy = otyVarEa.dy();
        }
        for (final int i2 = 0; i2 < ycxVar.lud().size(); i2++) {
            tn tnVar = ycxVar.lud().get(i2);
            if (i2 >= iDy) {
                return;
            }
            com.bytedance.sdk.openadsdk.core.syc.sya.ycx.ycx().ycx(tnVar, new com.bytedance.sdk.openadsdk.core.syc.sya.ycx.InterfaceC0120ycx() { // from class: com.bytedance.sdk.openadsdk.component.reward.wie.3
                @Override // com.bytedance.sdk.openadsdk.core.syc.sya.ycx.InterfaceC0120ycx
                public void ycx(boolean z) {
                    com.bytedance.sdk.component.utils.htf.ycx("RewardVideoLoadManager", "onCachedResponse: i=" + i2 + ", isSuccess=" + z);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ycx(final AdSlot adSlot, final com.bytedance.sdk.openadsdk.core.model.ycx ycxVar, PAGRewardedAdLoadListener pAGRewardedAdLoadListener, PAGRewardedAd pAGRewardedAd, final boolean z) {
        com.bytedance.sdk.openadsdk.core.syc.zb().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.component.reward.wie.5
            @Override // java.lang.Runnable
            public void run() {
                boolean z2 = z;
                wie wieVar = wie.this;
                if (z2) {
                    wieVar.sya(adSlot);
                } else {
                    dy.ycx(wieVar.zb).ycx(adSlot, ycxVar);
                    wie.this.sya(adSlot);
                }
            }
        });
        if (pAGRewardedAdLoadListener != null) {
            pAGRewardedAdLoadListener.onAdLoaded(pAGRewardedAd);
        }
    }

    private void ycx(zb zbVar) {
        if (zbVar == null) {
            return;
        }
        if (this.dj.size() > 0) {
            this.dj.remove(0);
        }
        this.dj.add(zbVar);
    }
}
