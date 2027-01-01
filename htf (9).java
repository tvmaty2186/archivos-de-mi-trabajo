package com.bytedance.sdk.openadsdk.core.jc;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.utils.dc;
import com.bytedance.sdk.openadsdk.utils.oby;
import com.bytedance.sdk.openadsdk.utils.yzp;
import com.vungle.ads.internal.protos.Sdk;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public class htf extends thx implements com.bykv.vk.openvk.ycx.ycx.ycx.dj.sya.dj, com.bykv.vk.openvk.ycx.ycx.ycx.dj.sya.InterfaceC0042sya {
    private com.bytedance.sdk.openadsdk.uh.sya.ycx aeu;
    boolean dj;
    int fby;
    private boolean ifb;
    private com.bytedance.sdk.openadsdk.ycx.zb.sya kgy;
    boolean lt;
    int lud;
    private long rmy;
    boolean sya;
    boolean ul;
    private long xz;
    private wie ycx;
    private com.bytedance.sdk.openadsdk.core.syc.zb.lt yzp;
    int zb;

    public htf(@NonNull Context context, com.bytedance.sdk.openadsdk.core.model.tn tnVar, AdSlot adSlot, String str, boolean z) {
        super(context, tnVar, adSlot, str, false, true);
        this.zb = 1;
        this.sya = false;
        this.dj = true;
        this.lt = true;
        this.ul = true;
        this.fby = -1;
        this.ifb = z;
        syc();
    }

    private void setShowAdInteractionView(boolean z) {
        wie wieVar = this.ycx;
        if (wieVar != null) {
            wieVar.setShowAdInteractionView(z);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void sya(@NonNull com.bytedance.sdk.component.adexpress.zb.xkz xkzVar) {
        com.bytedance.sdk.openadsdk.core.syc.zb.sya videoController;
        if (ycx(xkzVar, false)) {
            this.ry.removeAllViews();
            if (this.ycx != null) {
                if ((this.av instanceof com.bytedance.sdk.openadsdk.core.ry.lt.dj) && (xkzVar instanceof com.bytedance.sdk.openadsdk.core.ry.lt.zb)) {
                    FrameLayout frameLayoutWie = ((com.bytedance.sdk.openadsdk.core.ry.lt.zb) xkzVar).wie();
                    if (frameLayoutWie != null) {
                        frameLayoutWie.removeAllViews();
                        if (this.fby == 10) {
                            this.ycx.setClickable(false);
                        }
                        frameLayoutWie.addView(this.ycx, new FrameLayout.LayoutParams(-1, -1));
                    }
                    if ((this.av instanceof com.bytedance.sdk.openadsdk.core.ry.lt.ycx.lt) && (videoController = getVideoController()) != null) {
                        videoController.lt(false);
                    }
                } else if (xkzVar.zb() == null) {
                    this.ry.addView(this.ycx);
                } else if (this.ul) {
                    xkzVar.zb().setTag(com.bytedance.sdk.component.adexpress.dynamic.ycx.lt, 1);
                    ((FrameLayout) xkzVar.zb()).removeAllViews();
                    ((FrameLayout) xkzVar.zb()).addView(this.ycx, new FrameLayout.LayoutParams(-1, -1));
                    this.ul = false;
                }
                this.ycx.ycx(0L, true, false);
                dj(this.lud);
                if (!com.bytedance.sdk.component.utils.pmi.dj(this.jw) && !this.dj && this.lt) {
                    this.ycx.lt();
                }
                if (TextUtils.equals("embeded_ad", this.jc)) {
                    return;
                }
                setShowAdInteractionView(false);
            }
        }
    }

    private void tru() {
        try {
            this.aeu = new com.bytedance.sdk.openadsdk.uh.sya.ycx();
            wie wieVar = new wie(this.jw, this.ok, this.jc, this.hf, this.ifb);
            this.ycx = wieVar;
            wieVar.setShouldCheckNetChange(false);
            this.ycx.setControllerStatusCallBack(new com.bytedance.sdk.openadsdk.core.syc.zb.lt.zb() { // from class: com.bytedance.sdk.openadsdk.core.jc.htf.2
                @Override // com.bytedance.sdk.openadsdk.core.syc.zb.lt.zb
                public void ycx(boolean z, long j, long j2, long j3, boolean z2) {
                    htf.this.aeu.ycx = z;
                    htf.this.aeu.lud = j;
                    htf.this.aeu.lt = j2;
                    htf.this.aeu.ul = j3;
                    htf.this.aeu.dj = z2;
                }
            });
            this.ycx.setVideoAdLoadListener(this);
            this.ycx.setVideoAdInteractionListener(this);
            if ("embeded_ad".equals(this.jc)) {
                this.ycx.setIsAutoPlay(this.sya ? this.ea.isAutoPlay() : this.dj);
            } else {
                boolean zEquals = "open_ad".equals(this.jc);
                wie wieVar2 = this.ycx;
                if (zEquals) {
                    wieVar2.setIsAutoPlay(true);
                } else {
                    wieVar2.setIsAutoPlay(this.dj);
                }
            }
            if ("open_ad".equals(this.jc)) {
                this.ycx.ycx(true, "initVideo");
            } else {
                boolean zSya = com.bytedance.sdk.openadsdk.core.pmi.dj().sya(String.valueOf(this.lud));
                this.tn = zSya;
                this.ycx.ycx(zSya, "initVideo");
            }
            this.ycx.lud();
        } catch (Exception e) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(e, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48esi0V4CyBCqpswphaxVifAg==", "de85nBW5TN+QWNJOnyepLF7hG5wGqw==", "UuAkgTW1bcKP", Sdk.SDKError.Reason.INVALID_RI_ENDPOINT_VALUE);
            this.ycx = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean ycx(com.bytedance.sdk.component.adexpress.zb.xkz xkzVar, boolean z) {
        int i2;
        double dLt = xkzVar.lt();
        double dUl = xkzVar.ul();
        double dFby = xkzVar.fby();
        double dJw = xkzVar.jw();
        if ((dFby == 0.0d || dJw == 0.0d) && (i2 = this.fby) != 7 && i2 != 10 && i2 != 9 && !(this.av instanceof com.bytedance.sdk.openadsdk.core.ry.lt.dj)) {
            return false;
        }
        int iZb = dc.zb(this.jw, (float) dLt);
        int iZb2 = dc.zb(this.jw, (float) dUl);
        int iZb3 = dc.zb(this.jw, (float) dFby);
        int iZb4 = dc.zb(this.jw, (float) dJw);
        float fMin = Math.min(Math.min(dc.zb(this.jw, xkzVar.ok()), dc.zb(this.jw, xkzVar.ry())), Math.min(dc.zb(this.jw, xkzVar.xkz()), dc.zb(this.jw, xkzVar.syc())));
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.ry.getLayoutParams();
        if (layoutParams == null) {
            layoutParams = new FrameLayout.LayoutParams(iZb3, iZb4);
        }
        layoutParams.width = iZb3;
        layoutParams.height = iZb4;
        layoutParams.topMargin = iZb2;
        layoutParams.leftMargin = iZb;
        layoutParams.setMarginStart(iZb);
        layoutParams.setMarginEnd(layoutParams.rightMargin);
        this.ry.setLayoutParams(layoutParams);
        dc.zb(this.ry, fMin);
        wie wieVar = this.ycx;
        if (wieVar == null || !z) {
            return true;
        }
        wieVar.ycx(iZb3, iZb4);
        return true;
    }

    private void zb(long j, long j2) {
        int iAbs = (int) Math.abs(((long) this.uh) - j);
        int i2 = this.uh;
        if (i2 < 0 || iAbs > 500 || i2 > j2 || iAbs >= 500 || this.thx.contains(this.htf)) {
            return;
        }
        if (this.uh > j) {
            postDelayed(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.jc.htf.4
                @Override // java.lang.Runnable
                public void run() {
                    htf.this.ycx.setCanInterruptVideoPlay(true);
                    htf.this.ycx.performClick();
                    htf htfVar = htf.this;
                    htfVar.zb(htfVar.uh, htfVar.htf);
                }
            }, iAbs);
        } else {
            this.ycx.setCanInterruptVideoPlay(true);
            this.ycx.performClick();
            zb(this.uh, this.htf);
        }
        this.thx.add(this.htf);
    }

    public void dj(int i2) {
        int iZb = com.bytedance.sdk.openadsdk.core.pmi.dj().zb(i2);
        if (3 == iZb) {
            this.sya = false;
            this.dj = false;
        } else if (4 == iZb) {
            this.sya = true;
        } else {
            int iSya = com.bytedance.sdk.component.utils.pmi.sya(com.bytedance.sdk.openadsdk.core.pmi.ycx());
            if (1 == iZb) {
                this.sya = false;
                this.dj = oby.dj(iSya);
            } else if (2 == iZb) {
                if (oby.lud(iSya) || oby.dj(iSya) || oby.lt(iSya)) {
                    this.sya = false;
                    this.dj = true;
                }
            } else if (5 == iZb && (oby.dj(iSya) || oby.lt(iSya))) {
                this.sya = false;
                this.dj = true;
            }
        }
        if (this.dj) {
            return;
        }
        this.zb = 3;
    }

    public void dy() {
        com.bytedance.sdk.openadsdk.core.syc.zb.lt ltVar = this.yzp;
        if (ltVar != null) {
            ltVar.xkz();
            return;
        }
        wie wieVar = this.ycx;
        if (wieVar != null) {
            wieVar.xkz();
        }
    }

    public wie getExpressVideoView() {
        return this.ycx;
    }

    public com.bytedance.sdk.openadsdk.ycx.zb.sya getVideoAdListener() {
        return this.kgy;
    }

    @Nullable
    public com.bytedance.sdk.openadsdk.core.syc.zb.sya getVideoController() {
        wie wieVar = this.ycx;
        if (wieVar != null) {
            return wieVar.getNativeVideoController();
        }
        return null;
    }

    public com.bytedance.sdk.openadsdk.uh.sya.ycx getVideoModel() {
        return this.aeu;
    }

    @Override // com.bykv.vk.openvk.ycx.ycx.ycx.dj.sya.InterfaceC0042sya
    public void i_() {
        this.lt = false;
        this.zb = 2;
        com.bytedance.sdk.openadsdk.ycx.zb.sya syaVar = this.kgy;
        if (syaVar != null) {
            syaVar.ycx(null);
        }
    }

    @Override // com.bykv.vk.openvk.ycx.ycx.ycx.dj.sya.InterfaceC0042sya
    public void j_() {
        this.lt = false;
        this.xkz = true;
        this.zb = 3;
        com.bytedance.sdk.openadsdk.ycx.zb.sya syaVar = this.kgy;
        if (syaVar != null) {
            syaVar.zb(null);
        }
    }

    @Override // com.bykv.vk.openvk.ycx.ycx.ycx.dj.sya.InterfaceC0042sya
    public void k_() {
        this.lt = false;
        this.xkz = false;
        this.zb = 2;
    }

    @Override // com.bykv.vk.openvk.ycx.ycx.ycx.dj.sya.InterfaceC0042sya
    public void l_() {
        this.lt = false;
        this.zb = 5;
        com.bytedance.sdk.component.adexpress.zb.zb zbVar = this.bhi;
        if (zbVar != null && zbVar.zb() != null) {
            this.bhi.zb().onvideoComplate();
        }
        com.bytedance.sdk.openadsdk.ycx.zb.sya syaVar = this.kgy;
        if (syaVar != null) {
            syaVar.sya(null);
        }
        com.bytedance.sdk.component.adexpress.zb.dj<? extends View> djVar = this.av;
        if (djVar instanceof com.bytedance.sdk.openadsdk.core.ry.lt.dj) {
            ((com.bytedance.sdk.openadsdk.core.ry.lt.dj) djVar).onvideoComplate();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.jc.thx, com.bytedance.sdk.openadsdk.core.jc.dy
    public int lud() {
        wie wieVar;
        if (this.zb == 3 && (wieVar = this.ycx) != null) {
            wieVar.lud();
        }
        wie wieVar2 = this.ycx;
        if (wieVar2 != null && wieVar2.getNativeVideoController().xkz()) {
            this.zb = 1;
        }
        ul(this.zb);
        return this.zb;
    }

    public void pmi() {
        com.bytedance.sdk.openadsdk.core.syc.zb.sya videoController = getVideoController();
        if (videoController != null) {
            videoController.ycx(3, true);
        }
    }

    public void setBackupVideoView(com.bytedance.sdk.openadsdk.core.syc.zb.lt ltVar) {
        this.yzp = ltVar;
    }

    public void setVideoAdListener(com.bytedance.sdk.openadsdk.ycx.zb.sya syaVar) {
        this.kgy = syaVar;
    }

    public void syc() {
        this.ry = new FrameLayout(this.jw);
        com.bytedance.sdk.openadsdk.core.model.tn tnVar = this.ok;
        int iKsy = tnVar != null ? tnVar.ksy() : 0;
        this.lud = iKsy;
        dj(iKsy);
        tru();
        addView(this.ry, new FrameLayout.LayoutParams(-1, -1));
        if (getWebView() != null) {
            getWebView().setBackgroundColor(0);
        }
        setVideoFrameChangeListener(new com.bytedance.sdk.openadsdk.ry.fby() { // from class: com.bytedance.sdk.openadsdk.core.jc.htf.1
            @Override // com.bytedance.sdk.openadsdk.ry.fby
            public void ycx(final com.bytedance.sdk.component.adexpress.zb.xkz xkzVar) {
                yzp.ycx(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.jc.htf.1.1
                    @Override // java.lang.Runnable
                    public void run() {
                        htf.this.ycx(xkzVar, true);
                    }
                });
            }
        });
    }

    public void wie() {
        com.bytedance.sdk.openadsdk.core.syc.zb.lt ltVar = this.yzp;
        if (ltVar != null) {
            ltVar.dy();
            return;
        }
        wie wieVar = this.ycx;
        if (wieVar != null) {
            wieVar.dy();
        }
    }

    public boolean xkz() {
        return this.ifb;
    }

    @Override // com.bytedance.sdk.openadsdk.core.jc.thx, com.bytedance.sdk.openadsdk.core.jc.dy
    public void lt() {
    }

    @Override // com.bytedance.sdk.openadsdk.core.jc.thx, com.bytedance.sdk.openadsdk.core.jc.dy
    public void zb() {
    }

    @Override // com.bytedance.sdk.openadsdk.core.jc.thx, com.bytedance.sdk.openadsdk.core.jc.dy
    public long dj() {
        return this.xz;
    }

    @Override // com.bytedance.sdk.openadsdk.core.jc.thx, com.bytedance.sdk.openadsdk.core.jc.dy
    public long sya() {
        return this.xz;
    }

    @Override // com.bytedance.sdk.openadsdk.core.jc.thx, com.bytedance.sdk.component.adexpress.zb.syc
    public void ycx(com.bytedance.sdk.component.adexpress.zb.dj<? extends View> djVar, com.bytedance.sdk.component.adexpress.zb.xkz xkzVar) {
        this.av = djVar;
        this.fby = djVar.sya();
        com.bytedance.sdk.component.adexpress.zb.dj<? extends View> djVar2 = this.av;
        if ((djVar2 instanceof tru) && ((tru) djVar2).oty() != null) {
            ((tru) this.av).oty().ycx((dy) this);
        }
        if (xkzVar != null && xkzVar.sya()) {
            ycx(xkzVar);
        }
        super.ycx(djVar, xkzVar);
    }

    private void ycx(final com.bytedance.sdk.component.adexpress.zb.xkz xkzVar) {
        if (xkzVar == null) {
            return;
        }
        yzp.ycx(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.jc.htf.3
            @Override // java.lang.Runnable
            public void run() {
                htf.this.sya(xkzVar);
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.core.jc.thx, com.bytedance.sdk.openadsdk.core.jc.dy
    public void ycx() {
    }

    @Override // com.bytedance.sdk.openadsdk.core.jc.thx, com.bytedance.sdk.openadsdk.core.jc.dy
    public void ycx(boolean z, String str) {
        wie wieVar;
        if (this.ok.bp() || (wieVar = this.ycx) == null) {
            return;
        }
        wieVar.ycx(z, str);
        setSoundMute(z);
    }

    @Override // com.bytedance.sdk.openadsdk.core.jc.thx, com.bytedance.sdk.openadsdk.core.jc.dy
    public void ycx(int i2) {
        wie wieVar = this.ycx;
        if (wieVar == null) {
            return;
        }
        if (i2 == 1) {
            wieVar.ycx(0L, true, false);
            return;
        }
        if (i2 == 2 || i2 == 3) {
            wieVar.setCanInterruptVideoPlay(true);
            this.ycx.performClick();
        } else if (i2 == 4) {
            wieVar.getNativeVideoController().lud();
        } else {
            if (i2 != 5) {
                return;
            }
            wieVar.ycx(0L, true, false);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.jc.thx, com.bytedance.sdk.component.adexpress.zb.fby
    public void ycx(View view, int i2, com.bytedance.sdk.component.adexpress.sya syaVar) {
        if (i2 == -1 || syaVar == null) {
            return;
        }
        if (i2 == 11) {
            try {
                wie wieVar = this.ycx;
                if (wieVar != null) {
                    wieVar.setCanInterruptVideoPlay(true);
                    this.ycx.performClick();
                    if (this.xkz) {
                        this.ycx.findViewById(com.bytedance.sdk.openadsdk.utils.wie.bah).setVisibility(0);
                        return;
                    }
                    return;
                }
                return;
            } catch (Exception e) {
                com.bytedance.sdk.openadsdk.oty.sya.ycx(e, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48esi0V4CyBCqpswphaxVifAg==", "de85nBW5TN+QWNJOnyepLF7hG5wGqw==", "VOAOmQq/YuKWT9lJ", 356);
                return;
            }
        }
        super.ycx(view, i2, syaVar);
    }

    @Override // com.bykv.vk.openvk.ycx.ycx.ycx.dj.sya.InterfaceC0042sya
    public void ycx(long j, long j2) {
        this.lt = false;
        int i2 = this.zb;
        if (i2 != 5 && i2 != 3 && j > this.xz) {
            this.zb = 2;
        }
        this.xz = j;
        this.rmy = j2;
        com.bytedance.sdk.component.adexpress.zb.zb zbVar = this.bhi;
        if (zbVar != null && zbVar.zb() != null) {
            this.bhi.zb().setTimeUpdate(((int) (j2 - j)) / 1000);
        }
        com.bytedance.sdk.component.adexpress.zb.dj<? extends View> djVar = this.av;
        if (djVar instanceof com.bytedance.sdk.openadsdk.core.ry.lt.dj) {
            ((com.bytedance.sdk.openadsdk.core.ry.lt.dj) djVar).setTimeUpdate(((int) (j2 - j)) / 1000);
            ((com.bytedance.sdk.openadsdk.core.ry.lt.dj) this.av).ycx(j, j2);
        }
        zb(j, j2);
    }

    @Override // com.bykv.vk.openvk.ycx.ycx.ycx.dj.sya.dj
    public void ycx(int i2, int i3) {
        this.xz = this.rmy;
        this.zb = 4;
        com.bytedance.sdk.openadsdk.ycx.zb.sya syaVar = this.kgy;
        if (syaVar != null) {
            syaVar.ycx(i2, i3);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.jc.thx, com.bytedance.sdk.openadsdk.core.jc.dy
    public void ycx(int i2, String str) {
        this.uh = i2;
        this.htf = str;
    }
}
