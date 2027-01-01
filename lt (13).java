package com.bytedance.sdk.openadsdk.component.reward;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.bytedance.sdk.component.utils.hf;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.TTAdConstant;
import com.bytedance.sdk.openadsdk.api.interstitial.PAGInterstitialAd;
import com.bytedance.sdk.openadsdk.api.interstitial.PAGInterstitialAdLoadListener;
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
public class lt {

    @SuppressLint({"StaticFieldLeak"})
    private static volatile lt ycx;
    private com.bytedance.sdk.component.fby.zb.sya lud;
    private final Context zb;
    private final AtomicBoolean sya = new AtomicBoolean(false);
    private final List<sya> dj = Collections.synchronizedList(new ArrayList());
    private final hf.ycx lt = new hf.ycx() { // from class: com.bytedance.sdk.openadsdk.component.reward.lt.6
        @Override // com.bytedance.sdk.component.utils.hf.ycx
        public void ycx(Context context, Intent intent, boolean z, int i2) {
            if (z) {
                if (lt.this.lud == null) {
                    lt ltVar = lt.this;
                    ltVar.lud = new com.bytedance.sdk.openadsdk.component.reward.sya("fsv net connect task", ltVar.dj);
                }
                com.bytedance.sdk.component.utils.jw.ycx().post(lt.this.lud);
            }
        }
    };

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static class sya extends com.bytedance.sdk.component.fby.zb.sya {
        final com.bytedance.sdk.openadsdk.core.model.ycx sya;
        final tn ycx;
        final AdSlot zb;

        public sya(tn tnVar, AdSlot adSlot, com.bytedance.sdk.openadsdk.core.model.ycx ycxVar) {
            super("Fullscreen Task");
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
            com.bytedance.sdk.openadsdk.core.syc.lud.ycx.ycx(zbVarLt, new com.bykv.vk.openvk.ycx.ycx.ycx.lud.zb() { // from class: com.bytedance.sdk.openadsdk.component.reward.lt.sya.1
                @Override // com.bykv.vk.openvk.ycx.ycx.ycx.lud.ycx.InterfaceC0043ycx
                public void ycx(com.bykv.vk.openvk.ycx.ycx.ycx.sya.sya syaVar, int i2) {
                    lud ludVarYcx = lud.ycx(com.bytedance.sdk.openadsdk.core.pmi.ycx());
                    sya syaVar2 = sya.this;
                    ludVarYcx.ycx(syaVar2.zb, syaVar2.sya);
                }

                @Override // com.bykv.vk.openvk.ycx.ycx.ycx.lud.ycx.InterfaceC0043ycx
                public void ycx(com.bykv.vk.openvk.ycx.ycx.ycx.sya.sya syaVar, int i2, String str) {
                }
            });
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static class ycx implements PAGInterstitialAdLoadListener {
        private final PAGInterstitialAdLoadListener dj;
        private final boolean lud;
        private final com.bytedance.sdk.openadsdk.core.model.ycx sya;
        private final Context ycx;
        private final AdSlot zb;

        public ycx(Context context, AdSlot adSlot, com.bytedance.sdk.openadsdk.core.model.ycx ycxVar, PAGInterstitialAdLoadListener pAGInterstitialAdLoadListener, boolean z) {
            this.ycx = context;
            this.zb = adSlot;
            this.sya = ycxVar;
            this.dj = pAGInterstitialAdLoadListener;
            this.lud = z;
        }

        @Override // com.bytedance.sdk.openadsdk.api.PAGLoadListener, com.bytedance.sdk.openadsdk.common.ul
        public void onError(int i2, String str) {
            PAGInterstitialAdLoadListener pAGInterstitialAdLoadListener = this.dj;
            if (pAGInterstitialAdLoadListener != null) {
                pAGInterstitialAdLoadListener.onError(i2, str);
            }
        }

        @Override // com.bytedance.sdk.openadsdk.api.PAGLoadListener
        /* JADX INFO: renamed from: ycx, reason: merged with bridge method [inline-methods] */
        public void onAdLoaded(PAGInterstitialAd pAGInterstitialAd) {
            lt.ycx(this.ycx).ycx(this.zb, this.sya, this.dj, pAGInterstitialAd, this.lud);
        }
    }

    private lt(Context context) {
        this.zb = context == null ? com.bytedance.sdk.openadsdk.core.pmi.ycx() : context.getApplicationContext();
        zb();
    }

    private void sya() {
        if (this.sya.get()) {
            this.sya.set(false);
            try {
                hf.ycx(this.lt);
            } catch (Exception e) {
                com.bytedance.sdk.openadsdk.oty.sya.ycx(e, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48erThU4CibF/J7wpdLxVk=", "ffshmTC/e8KFROFUiBSvBFTvKbgCsmjAhVg=", "TuA/kAS1etOFWPlYmCOlK17nO5AR", TTAdConstant.PACKAGE_NAME_CODE);
            }
        }
    }

    private void ycx(final com.bytedance.sdk.openadsdk.core.model.ycx ycxVar, tn tnVar, uh uhVar, final AdSlot adSlot, final boolean z, zb zbVar) {
        final uh uhVar2;
        final zb zbVar2;
        if (z && !av.sya(tnVar) && tn.lud(tnVar) && com.bytedance.sdk.openadsdk.core.pmi.dj().tru(adSlot.getCodeId()).dj == 1 && !com.bytedance.sdk.component.utils.pmi.dj(this.zb)) {
            ycx(new sya(tnVar, adSlot, ycxVar));
            return;
        }
        boolean z2 = false;
        boolean z3 = zbVar != null && com.bytedance.sdk.openadsdk.core.pmi.dj().tru() == 1;
        if (av.sya(tnVar)) {
            uhVar2 = uhVar;
            zbVar2 = zbVar;
            if (z) {
                lud.ycx(this.zb).ycx(adSlot, ycxVar);
            }
        } else if (tn.lud(tnVar)) {
            if (tnVar.ci() != null) {
                com.bytedance.sdk.openadsdk.core.syc.ycx.zb zbVarLt = tn.lt(tnVar);
                zbVarLt.ycx("material_meta", tnVar);
                zbVarLt.ycx("ad_slot", adSlot);
                uhVar2 = uhVar;
                zbVar2 = zbVar;
                com.bytedance.sdk.openadsdk.core.syc.lud.ycx.ycx(zbVarLt, new com.bykv.vk.openvk.ycx.ycx.ycx.lud.zb() { // from class: com.bytedance.sdk.openadsdk.component.reward.lt.5
                    @Override // com.bykv.vk.openvk.ycx.ycx.ycx.lud.ycx.InterfaceC0043ycx
                    public void ycx(com.bykv.vk.openvk.ycx.ycx.ycx.sya.sya syaVar, int i2) {
                        uhVar2.zb();
                        if (z) {
                            lud.ycx(lt.this.zb).ycx(adSlot, ycxVar);
                        } else {
                            if (zbVar2 == null || com.bytedance.sdk.openadsdk.core.pmi.dj().tru() != 1) {
                                return;
                            }
                            zbVar2.onAdLoaded(uhVar2.ycx());
                        }
                    }

                    @Override // com.bykv.vk.openvk.ycx.ycx.ycx.lud.ycx.InterfaceC0043ycx
                    public void ycx(com.bykv.vk.openvk.ycx.ycx.ycx.sya.sya syaVar, int i2, String str) {
                        if (zbVar2 == null || com.bytedance.sdk.openadsdk.core.pmi.dj().tru() != 1) {
                            return;
                        }
                        zbVar2.onError(i2, str);
                    }
                });
            } else {
                uhVar2 = uhVar;
                zbVar2 = zbVar;
                z2 = z3;
            }
            z3 = z2;
        } else {
            uhVar2 = uhVar;
            zbVar2 = zbVar;
            if (z) {
                lud.ycx(this.zb).ycx(adSlot, ycxVar);
            }
        }
        if (z3) {
            zbVar2.onAdLoaded(uhVar2.ycx());
        }
    }

    private void zb(final AdSlot adSlot, final PAGInterstitialAdLoadListener pAGInterstitialAdLoadListener) {
        final long jCurrentTimeMillis = System.currentTimeMillis();
        tru truVar = new tru();
        truVar.sya = 1;
        if (com.bytedance.sdk.openadsdk.core.pmi.dj().ry(adSlot.getCodeId()) || adSlot.getExpressViewAcceptedWidth() > 0.0f || adSlot.isExpressAd()) {
            truVar.jw = 2;
        }
        com.bytedance.sdk.openadsdk.core.pmi.sya().ycx(adSlot, truVar, 8, new wwx() { // from class: com.bytedance.sdk.openadsdk.component.reward.lt.2
            boolean ycx = false;

            @Override // com.bytedance.sdk.openadsdk.core.wwx, com.bytedance.sdk.openadsdk.core.tn.ycx
            public void ycx(com.bytedance.sdk.openadsdk.core.model.ycx ycxVar, com.bytedance.sdk.openadsdk.core.model.sya syaVar) {
                com.bytedance.sdk.openadsdk.core.model.ycx ycxVar2;
                if (ycxVar.lud() == null || ycxVar.lud().isEmpty()) {
                    PAGInterstitialAdLoadListener pAGInterstitialAdLoadListener2 = pAGInterstitialAdLoadListener;
                    if (pAGInterstitialAdLoadListener2 != null) {
                        pAGInterstitialAdLoadListener2.onError(-3, com.bytedance.sdk.openadsdk.core.jw.ycx(-3));
                        syaVar.ycx(-3);
                        syaVar.sya(5);
                        com.bytedance.sdk.openadsdk.core.model.sya.ycx(syaVar);
                        return;
                    }
                    return;
                }
                uh uhVar = new uh(lt.this.zb, ycxVar);
                if (!TextUtils.isEmpty(adSlot.getBidAdm())) {
                    com.bytedance.sdk.openadsdk.wwx.ycx.dj.ycx().ycx(ycxVar.lud().isEmpty() ? null : ycxVar.lud().get(0));
                    com.bytedance.sdk.openadsdk.dy.dj.ycx(ycxVar.ul(), System.currentTimeMillis() - jCurrentTimeMillis);
                }
                if (pAGInterstitialAdLoadListener == null || com.bytedance.sdk.openadsdk.core.pmi.dj().tru() != 0) {
                    ycxVar2 = ycxVar;
                } else {
                    lt.this.ycx(adSlot, ycxVar, pAGInterstitialAdLoadListener, uhVar.ycx(), this.ycx);
                    ycxVar2 = ycxVar;
                }
                lt.this.ycx(ycxVar2, uhVar, adSlot, false, pAGInterstitialAdLoadListener);
            }

            @Override // com.bytedance.sdk.openadsdk.core.wwx, com.bytedance.sdk.openadsdk.core.tn.ycx
            public void ycx(int i2, String str) {
                PAGInterstitialAdLoadListener pAGInterstitialAdLoadListener2 = pAGInterstitialAdLoadListener;
                if (pAGInterstitialAdLoadListener2 != null) {
                    pAGInterstitialAdLoadListener2.onError(i2, str);
                }
            }

            @Override // com.bytedance.sdk.openadsdk.core.wwx, com.bytedance.sdk.openadsdk.core.thx
            public String ycx() {
                if (!TextUtils.isEmpty(adSlot.getBidAdm())) {
                    return null;
                }
                String strYcx = lud.ycx(lt.this.zb).ycx(adSlot.getCodeId(), true);
                if (TextUtils.isEmpty(strYcx)) {
                    return null;
                }
                return strYcx;
            }

            @Override // com.bytedance.sdk.openadsdk.core.wwx, com.bytedance.sdk.openadsdk.core.thx
            public boolean ycx(com.bytedance.sdk.openadsdk.core.model.ycx ycxVar) {
                boolean zYcx = lud.ycx(lt.this.zb).ycx(ycxVar);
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
                com.bytedance.sdk.openadsdk.oty.sya.ycx(e, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48erThU4CibF/J7wpdLxVk=", "ffshmTC/e8KFROFUiBSvBFTvKbgCsmjAhVg=", "XecjlA+1c8I=", 439);
            }
            this.lud = null;
        }
        sya();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void sya(AdSlot adSlot) {
        lud.ycx(this.zb).ycx(adSlot.getCodeId());
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static class zb implements PAGInterstitialAdLoadListener {
        private final com.bytedance.sdk.openadsdk.core.model.ycx dj;
        private final AtomicInteger sya;
        private final PAGInterstitialAdLoadListener ycx;
        private final AtomicBoolean zb;

        private zb(PAGInterstitialAdLoadListener pAGInterstitialAdLoadListener, com.bytedance.sdk.openadsdk.core.model.ycx ycxVar) {
            this.zb = new AtomicBoolean(false);
            this.ycx = pAGInterstitialAdLoadListener;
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
            if (this.sya.decrementAndGet() > 0 || !this.zb.compareAndSet(false, true)) {
                return;
            }
            this.ycx.onError(i2, str);
            com.bytedance.sdk.openadsdk.dy.dj.ycx("choose_ad_load_error", false, new com.bytedance.sdk.openadsdk.dy.zb() { // from class: com.bytedance.sdk.openadsdk.component.reward.lt.zb.1
                @Override // com.bytedance.sdk.openadsdk.dy.zb
                @Nullable
                public com.bytedance.sdk.openadsdk.dy.ycx.sya ycx() throws Exception {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("req_id", zb.this.dj.sya());
                    return com.bytedance.sdk.openadsdk.dy.ycx.dj.zb().ycx("choose_ad_load_error").zb(jSONObject.toString());
                }
            });
        }

        @Override // com.bytedance.sdk.openadsdk.api.PAGLoadListener
        /* JADX INFO: renamed from: ycx, reason: merged with bridge method [inline-methods] */
        public void onAdLoaded(PAGInterstitialAd pAGInterstitialAd) {
            this.sya.decrementAndGet();
            if (this.ycx == null || !this.zb.compareAndSet(false, true)) {
                return;
            }
            this.ycx.onAdLoaded(pAGInterstitialAd);
        }
    }

    private void zb(final AdSlot adSlot) {
        tru truVar = new tru();
        truVar.sya = 2;
        if (com.bytedance.sdk.openadsdk.core.pmi.dj().ry(adSlot.getCodeId()) || adSlot.getExpressViewAcceptedWidth() > 0.0f || adSlot.isExpressAd()) {
            truVar.jw = 2;
        }
        com.bytedance.sdk.openadsdk.core.pmi.sya().ycx(adSlot, truVar, 8, new wwx() { // from class: com.bytedance.sdk.openadsdk.component.reward.lt.1
            boolean ycx = false;

            @Override // com.bytedance.sdk.openadsdk.core.wwx, com.bytedance.sdk.openadsdk.core.tn.ycx
            public void ycx(com.bytedance.sdk.openadsdk.core.model.ycx ycxVar, com.bytedance.sdk.openadsdk.core.model.sya syaVar) {
                if (this.ycx || ycxVar.lud() == null || ycxVar.lud().isEmpty()) {
                    return;
                }
                lt.this.ycx(ycxVar, new uh(lt.this.zb, ycxVar), adSlot, true, (PAGInterstitialAdLoadListener) null);
            }

            @Override // com.bytedance.sdk.openadsdk.core.wwx, com.bytedance.sdk.openadsdk.core.thx
            public String ycx() {
                return lud.ycx(lt.this.zb).ycx(adSlot.getCodeId(), false);
            }

            @Override // com.bytedance.sdk.openadsdk.core.wwx, com.bytedance.sdk.openadsdk.core.thx
            public boolean ycx(com.bytedance.sdk.openadsdk.core.model.ycx ycxVar) {
                boolean zYcx = lud.ycx(lt.this.zb).ycx(ycxVar);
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

    public static lt ycx(Context context) {
        if (ycx == null) {
            synchronized (lt.class) {
                try {
                    if (ycx == null) {
                        ycx = new lt(context);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return ycx;
    }

    public void ycx() {
        try {
            lud.ycx(this.zb).ycx();
        } catch (Throwable th) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48erThU4CibF/J7wpdLxVk=", "ffshmTC/e8KFROFUiBSvBFTvKbgCsmjAhVg=", "WOIolBGdZcujS9RViQ==", 98);
        }
    }

    public void ycx(AdSlot adSlot) {
        if (adSlot == null || TextUtils.isEmpty(adSlot.getCodeId()) || !TextUtils.isEmpty(adSlot.getBidAdm())) {
            return;
        }
        zb(adSlot);
    }

    public void ycx(AdSlot adSlot, PAGInterstitialAdLoadListener pAGInterstitialAdLoadListener) {
        zb(adSlot, pAGInterstitialAdLoadListener);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ycx(final AdSlot adSlot, final com.bytedance.sdk.openadsdk.core.model.ycx ycxVar, PAGInterstitialAdLoadListener pAGInterstitialAdLoadListener, PAGInterstitialAd pAGInterstitialAd, final boolean z) {
        com.bytedance.sdk.openadsdk.core.syc.zb().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.component.reward.lt.3
            @Override // java.lang.Runnable
            public void run() {
                boolean z2 = z;
                lt ltVar = lt.this;
                if (z2) {
                    ltVar.sya(adSlot);
                } else {
                    lud.ycx(ltVar.zb).ycx(adSlot, ycxVar);
                    lt.this.sya(adSlot);
                }
            }
        });
        if (pAGInterstitialAdLoadListener != null) {
            pAGInterstitialAdLoadListener.onAdLoaded(pAGInterstitialAd);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ycx(com.bytedance.sdk.openadsdk.core.model.ycx ycxVar, uh uhVar, AdSlot adSlot, boolean z, PAGInterstitialAdLoadListener pAGInterstitialAdLoadListener) {
        uh uhVar2;
        boolean z2;
        AdSlot adSlot2;
        lt ltVar;
        if (!z) {
            com.bytedance.sdk.openadsdk.xkz.sya.ycx().ycx(ycxVar.ul());
        }
        AdSlot adSlot3 = adSlot;
        zb zbVar = new zb(new ycx(this.zb, adSlot3, ycxVar, pAGInterstitialAdLoadListener, false), ycxVar);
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
                    uhVar2 = uhVar;
                    z2 = z;
                    adSlot2 = adSlot3;
                    ltVar = this;
                    ltVar.ycx(ycxVar, tnVar, uhVar2, adSlot2, z2, zbVar);
                } else {
                    uhVar2 = uhVar;
                    z2 = z;
                    adSlot2 = adSlot3;
                    ltVar = this;
                }
            } else {
                uhVar2 = uhVar;
                z2 = z;
                adSlot2 = adSlot3;
                ltVar = this;
                ltVar.ycx(ycxVar, tnVar, uhVar2, adSlot2, z2, zbVar);
            }
            if (ycxVar.jw() && tnVar.iq() != 43) {
                return;
            }
            i2++;
            this = ltVar;
            uhVar = uhVar2;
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
        for (final int i2 = 0; i2 < ycxVar.lud().size() && i2 < iDy; i2++) {
            com.bytedance.sdk.openadsdk.core.syc.sya.ycx.ycx().ycx(ycxVar.lud().get(i2), new com.bytedance.sdk.openadsdk.core.syc.sya.ycx.InterfaceC0120ycx() { // from class: com.bytedance.sdk.openadsdk.component.reward.lt.4
                @Override // com.bytedance.sdk.openadsdk.core.syc.sya.ycx.InterfaceC0120ycx
                public void ycx(boolean z) {
                    com.bytedance.sdk.component.utils.htf.ycx("ScreenVideoLoadM", "onCachedResponse: i=" + i2 + ", isSuccess=" + z);
                }
            });
        }
    }

    private void ycx(sya syaVar) {
        if (syaVar == null) {
            return;
        }
        if (this.dj.size() > 0) {
            this.dj.remove(0);
        }
        this.dj.add(syaVar);
    }

    public void ycx(String str, tn tnVar) {
        lud.ycx(this.zb).ycx(str, tnVar);
    }
}
