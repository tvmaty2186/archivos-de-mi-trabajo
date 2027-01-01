package com.bytedance.sdk.openadsdk.ycx.zb;

import android.content.Context;
import android.util.Pair;
import android.view.View;
import androidx.annotation.NonNull;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.core.model.tn;
import com.bytedance.sdk.openadsdk.core.pmi;
import com.bytedance.sdk.openadsdk.core.wie;
import com.bytedance.sdk.openadsdk.utils.oby;
import com.iab.omid.library.bytedance2.adsession.FriendlyObstructionPurpose;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public class zb extends fby implements com.bykv.vk.openvk.ycx.ycx.ycx.dj.sya.dj, com.bykv.vk.openvk.ycx.ycx.ycx.dj.sya.InterfaceC0042sya, com.bytedance.sdk.openadsdk.uh.sya.ycx.InterfaceC0143ycx {
    private boolean ea;
    private sya fby;
    private boolean jc;
    private final com.bytedance.sdk.openadsdk.uh.sya.ycx jw;
    private AdSlot ok;
    private long ry;

    public zb(@NonNull Context context, @NonNull tn tnVar, int i2, AdSlot adSlot, ycx ycxVar, wie wieVar) {
        super(context, tnVar, i2, false);
        this.jc = false;
        this.ea = true;
        this.dj = ycxVar;
        this.ycx = wieVar;
        this.lud = i2;
        this.ok = adSlot;
        this.jw = new com.bytedance.sdk.openadsdk.uh.sya.ycx();
        ycx(this.lt);
        ycx("embeded_ad");
        ycxVar.ycx(this);
    }

    private void ycx(int i2) {
        int iZb = pmi.dj().zb(i2);
        int iSya = com.bytedance.sdk.component.utils.pmi.sya(pmi.ycx());
        if (3 == iZb) {
            this.jc = false;
            this.ea = false;
        } else {
            if (1 == iZb && oby.dj(iSya)) {
                this.jc = false;
            } else if (2 == iZb) {
                if (oby.lud(iSya) || oby.dj(iSya) || oby.lt(iSya)) {
                    this.jc = false;
                }
            } else if (4 == iZb) {
                this.jc = true;
            } else if (5 == iZb && (oby.dj(iSya) || oby.lt(iSya))) {
            }
            this.ea = true;
        }
        ycx ycxVar = this.dj;
        if (ycxVar != null) {
            ycxVar.ycx(this.jc);
        }
    }

    @Override // com.bykv.vk.openvk.ycx.ycx.ycx.dj.sya.InterfaceC0042sya
    public void i_() {
        sya syaVar = this.fby;
        if (syaVar != null) {
            syaVar.ycx(this);
        }
    }

    @Override // com.bykv.vk.openvk.ycx.ycx.ycx.dj.sya.InterfaceC0042sya
    public void j_() {
        sya syaVar = this.fby;
        if (syaVar != null) {
            syaVar.zb(this);
        }
    }

    @Override // com.bykv.vk.openvk.ycx.ycx.ycx.dj.sya.InterfaceC0042sya
    public void l_() {
        sya syaVar = this.fby;
        if (syaVar != null) {
            syaVar.sya(this);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.uh.sya.ycx.InterfaceC0143ycx
    public com.bytedance.sdk.openadsdk.uh.sya.ycx lt() {
        return this.jw;
    }

    public View lud() {
        com.bytedance.sdk.openadsdk.core.syc.zb.lt ltVar;
        tn tnVar = this.zb;
        if (tnVar != null && this.sya != null) {
            if (tn.lud(tnVar)) {
                try {
                    ltVar = new com.bytedance.sdk.openadsdk.core.syc.zb.lt(this.sya, this.zb, this.ycx.ycx());
                    tn tnVar2 = this.zb;
                    if (tnVar2 != null && tnVar2.wnd()) {
                        com.bytedance.sdk.openadsdk.core.xkz.lt ltVarYcx = ltVar.ycx((List<Pair<View, FriendlyObstructionPurpose>>) null);
                        ycx ycxVar = this.dj;
                        if (ycxVar != null) {
                            ycxVar.ycx(ltVarYcx);
                        }
                    }
                    this.ycx.ycx(ltVar.getNativeVideoController());
                    ycx ycxVar2 = this.dj;
                    if (ycxVar2 != null) {
                        ycxVar2.ycx(ltVar);
                    }
                    ltVar.setVideoAdClickListenerTTNativeAd(this);
                    ltVar.setAdCreativeClickListener(new com.bytedance.sdk.openadsdk.core.syc.zb.lt.ycx() { // from class: com.bytedance.sdk.openadsdk.ycx.zb.zb.1
                        @Override // com.bytedance.sdk.openadsdk.core.syc.zb.lt.ycx
                        public void ycx(View view, int i2) {
                            wie wieVar = zb.this.ycx;
                            if (wieVar != null) {
                                wieVar.ycx(view, i2);
                            }
                        }
                    });
                    ltVar.setControllerStatusCallBack(new com.bytedance.sdk.openadsdk.core.syc.zb.lt.zb() { // from class: com.bytedance.sdk.openadsdk.ycx.zb.zb.2
                        @Override // com.bytedance.sdk.openadsdk.core.syc.zb.lt.zb
                        public void ycx(boolean z, long j, long j2, long j3, boolean z2) {
                            zb.this.jw.ycx = z;
                            zb.this.jw.lud = j;
                            zb.this.jw.lt = j2;
                            zb.this.jw.ul = j3;
                            zb.this.jw.dj = z2;
                        }
                    });
                    ltVar.setVideoAdLoadListener(this);
                    ltVar.setVideoAdInteractionListener(this);
                    if (5 == this.lud) {
                        ltVar.setIsAutoPlay(this.jc ? this.ok.isAutoPlay() : this.ea);
                    } else {
                        ltVar.setIsAutoPlay(this.ea);
                    }
                    ltVar.ycx(pmi.dj().sya(String.valueOf(this.lt)), "feedGetAdView");
                } catch (Exception e) {
                    com.bytedance.sdk.openadsdk.oty.sya.ycx(e, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE40BqQFW/iHbBblsww==", "a88Kswa5bemBXt5LiSepLF7hDJEqsXnL", "XOs5tAeKYMKX", 103);
                    ltVar = null;
                }
            } else {
                ltVar = null;
            }
            if (tn.lud(this.zb) && ltVar != null && ltVar.ycx(0L, true, false)) {
                return ltVar;
            }
        }
        return null;
    }

    @Override // com.bytedance.sdk.openadsdk.ycx.zb.fby, com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeAd
    public void showPrivacyActivity() {
        ycx ycxVar = this.dj;
        if (ycxVar != null) {
            ycxVar.ok();
        }
    }

    @Override // com.bykv.vk.openvk.ycx.ycx.ycx.dj.sya.InterfaceC0042sya
    public void k_() {
    }

    public zb(@NonNull Context context, @NonNull tn tnVar, int i2, AdSlot adSlot) {
        super(context, tnVar, i2, true);
        this.jc = false;
        this.ea = true;
        this.lud = i2;
        this.ok = adSlot;
        this.jw = new com.bytedance.sdk.openadsdk.uh.sya.ycx();
        ycx(this.lt);
        ycx("embeded_ad");
        this.dj.ycx(this);
    }

    public void ycx(sya syaVar) {
        this.fby = syaVar;
    }

    @Override // com.bykv.vk.openvk.ycx.ycx.ycx.dj.sya.dj
    public void ycx(int i2, int i3) {
        sya syaVar = this.fby;
        if (syaVar != null) {
            syaVar.ycx(i2, i3);
        }
    }

    @Override // com.bykv.vk.openvk.ycx.ycx.ycx.dj.sya.InterfaceC0042sya
    public void ycx(long j, long j2) {
        this.ry = j;
    }

    @Override // com.bytedance.sdk.openadsdk.ycx.zb.fby
    public void ycx(String str) {
        super.ycx(str);
    }
}
