package com.bytedance.sdk.openadsdk.core.syc.zb;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import android.util.Pair;
import android.view.SurfaceView;
import android.view.TextureView;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import com.bytedance.sdk.component.utils.hf;
import com.bytedance.sdk.component.utils.htf;
import com.bytedance.sdk.component.utils.jw;
import com.bytedance.sdk.component.utils.pmi;
import com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeAd;
import com.bytedance.sdk.openadsdk.core.jc.tru;
import com.bytedance.sdk.openadsdk.core.model.tn;
import com.bytedance.sdk.openadsdk.dj.lud.zb.syc;
import com.bytedance.sdk.openadsdk.dj.ul;
import com.bytedance.sdk.openadsdk.utils.yzp;
import com.iab.omid.library.bytedance2.adsession.FriendlyObstructionPurpose;
import java.lang.ref.WeakReference;
import java.util.List;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public class sya extends com.bytedance.sdk.openadsdk.core.syc.ycx.ycx {
    private ul bba;
    private final boolean dc;
    private final com.bykv.vk.openvk.ycx.ycx.ycx.ycx.InterfaceC0044ycx duz;
    private final boolean dwi;
    private int hpv;
    private long ifb;
    private boolean iq;
    private final Runnable lv;
    private zb mp;
    private final boolean nji;
    private final String oby;
    private int rl;
    private boolean sz;
    private int uf;
    private final hf.ycx ui;
    private int uz;
    private WeakReference<ycx> xym;
    private WeakReference<com.bykv.vk.openvk.ycx.ycx.ycx.dj.sya.dj> yi;
    private long yzp;
    private int zr;

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public interface ycx {
        void ul();

        void ycx(int i2);
    }

    public sya(Context context, ViewGroup viewGroup, tn tnVar, String str, boolean z, boolean z2, boolean z3, ul ulVar) {
        super(context, tnVar, viewGroup);
        this.ifb = 0L;
        this.yzp = 0L;
        this.sz = true;
        this.rl = 0;
        this.zr = 0;
        this.duz = new com.bykv.vk.openvk.ycx.ycx.ycx.ycx.InterfaceC0044ycx() { // from class: com.bytedance.sdk.openadsdk.core.syc.zb.sya.1
            @Override // com.bykv.vk.openvk.ycx.ycx.ycx.ycx.InterfaceC0044ycx
            public void dj(com.bykv.vk.openvk.ycx.ycx.ycx.ycx ycxVar) {
                com.bytedance.sdk.openadsdk.core.xkz.dj djVarYcx;
                com.bytedance.sdk.openadsdk.core.model.dj djVarQye = ((com.bytedance.sdk.openadsdk.core.syc.ycx.ycx) sya.this).fby.qye();
                if (djVarQye != null && (djVarYcx = djVarQye.ycx()) != null) {
                    djVarYcx.zb(((com.bytedance.sdk.openadsdk.core.syc.ycx.ycx) sya.this).jw);
                }
                com.bytedance.sdk.openadsdk.oty.zb.lud.ycx(((com.bytedance.sdk.openadsdk.core.syc.ycx.ycx) sya.this).fby, 3);
                if (((com.bytedance.sdk.openadsdk.core.syc.ycx.ycx) sya.this).bhi != null) {
                    ((com.bytedance.sdk.openadsdk.core.syc.ycx.ycx) sya.this).bhi.ycx(0);
                }
            }

            @Override // com.bykv.vk.openvk.ycx.ycx.ycx.ycx.InterfaceC0044ycx
            public void lud(com.bykv.vk.openvk.ycx.ycx.ycx.ycx ycxVar) {
                com.bytedance.sdk.openadsdk.core.xkz.dj djVarYcx;
                com.bytedance.sdk.openadsdk.core.model.dj djVarQye = ((com.bytedance.sdk.openadsdk.core.syc.ycx.ycx) sya.this).fby.qye();
                if (djVarQye != null && (djVarYcx = djVarQye.ycx()) != null) {
                    djVarYcx.sya(((com.bytedance.sdk.openadsdk.core.syc.ycx.ycx) sya.this).jw);
                }
                if (((com.bytedance.sdk.openadsdk.core.syc.ycx.ycx) sya.this).bhi != null) {
                    ((com.bytedance.sdk.openadsdk.core.syc.ycx.ycx) sya.this).bhi.ycx(1);
                }
            }

            @Override // com.bykv.vk.openvk.ycx.ycx.ycx.ycx.InterfaceC0044ycx
            public void ycx(com.bykv.vk.openvk.ycx.ycx.ycx.ycx ycxVar, final com.bykv.vk.openvk.ycx.ycx.ycx.sya.ycx ycxVar2) {
                com.bytedance.sdk.openadsdk.core.xkz.dj djVarYcx;
                String unused = ((com.bytedance.sdk.openadsdk.core.syc.ycx.ycx) sya.this).ycx;
                ycxVar2.ycx();
                ycxVar2.zb();
                ycxVar2.sya();
                ((com.bytedance.sdk.openadsdk.core.syc.ycx.ycx) sya.this).sya.post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.syc.zb.sya.1.4
                    @Override // java.lang.Runnable
                    public void run() {
                        int iYcx = ycxVar2.ycx();
                        int iZb = ycxVar2.zb();
                        if (!sya.this.tru() || iZb == -1004) {
                            if (sya.this.dj(iYcx, iZb)) {
                                String unused2 = ((com.bytedance.sdk.openadsdk.core.syc.ycx.ycx) sya.this).ycx;
                                ((com.bytedance.sdk.openadsdk.core.syc.ycx.ycx) sya.this).ul.ycx(((com.bytedance.sdk.openadsdk.core.syc.ycx.ycx) sya.this).fby, (WeakReference<Context>) null, false);
                                sya.this.zb(true);
                                sya.this.lud();
                            }
                            if (((com.bytedance.sdk.openadsdk.core.syc.ycx.ycx) sya.this).ul != null) {
                                ((com.bytedance.sdk.openadsdk.core.syc.ycx.ycx) sya.this).ul.zb();
                            }
                            if (((com.bytedance.sdk.openadsdk.core.syc.ycx.ycx) sya.this).tru != null) {
                                ((com.bytedance.sdk.openadsdk.core.syc.ycx.ycx) sya.this).tru.zb(sya.this.yzp, com.bykv.vk.openvk.ycx.ycx.zb.dj.ycx.ycx(((com.bytedance.sdk.openadsdk.core.syc.ycx.ycx) sya.this).jw, ((com.bytedance.sdk.openadsdk.core.syc.ycx.ycx) sya.this).rmy));
                            }
                            if (sya.this.yi == null || sya.this.yi.get() == null || sya.this.tru()) {
                                return;
                            }
                            ((com.bykv.vk.openvk.ycx.ycx.ycx.dj.sya.dj) sya.this.yi.get()).ycx(iYcx, iZb);
                        }
                    }
                });
                sya.this.ycx(ycxVar2);
                com.bytedance.sdk.openadsdk.core.model.dj djVarQye = ((com.bytedance.sdk.openadsdk.core.syc.ycx.ycx) sya.this).fby.qye();
                if (djVarQye != null && (djVarYcx = djVarQye.ycx()) != null) {
                    djVarYcx.ycx(com.bytedance.sdk.openadsdk.core.xkz.ycx.ycx.GENERAL_LINEAR_AD_ERROR);
                }
                com.bytedance.sdk.openadsdk.oty.zb.lud.ycx(((com.bytedance.sdk.openadsdk.core.syc.ycx.ycx) sya.this).fby, 6);
                com.bytedance.sdk.openadsdk.oty.ycx.sya.zb(((com.bytedance.sdk.openadsdk.core.syc.ycx.ycx) sya.this).fby);
                if (((com.bytedance.sdk.openadsdk.core.syc.ycx.ycx) sya.this).bhi != null) {
                    ((com.bytedance.sdk.openadsdk.core.syc.ycx.ycx) sya.this).bhi.ycx(14);
                }
            }

            @Override // com.bykv.vk.openvk.ycx.ycx.ycx.ycx.InterfaceC0044ycx
            public void zb(com.bykv.vk.openvk.ycx.ycx.ycx.ycx ycxVar) {
                ((com.bytedance.sdk.openadsdk.core.syc.ycx.ycx) sya.this).sya.removeCallbacks(sya.this.lv);
                ((com.bytedance.sdk.openadsdk.core.syc.ycx.ycx) sya.this).sya.post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.syc.zb.sya.1.3
                    @Override // java.lang.Runnable
                    public void run() {
                        if (sya.this.yi != null && sya.this.yi.get() != null) {
                            sya.this.yi.get();
                        }
                        if (((com.bytedance.sdk.openadsdk.core.syc.ycx.ycx) sya.this).ul != null) {
                            ((com.bytedance.sdk.openadsdk.core.syc.ycx.ycx) sya.this).ul.zb();
                        }
                    }
                });
                if (sya.this.dwi) {
                    return;
                }
                sya syaVar = sya.this;
                syaVar.ycx(syaVar.bba);
            }

            @Override // com.bykv.vk.openvk.ycx.ycx.ycx.ycx.InterfaceC0044ycx
            public void sya(com.bykv.vk.openvk.ycx.ycx.ycx.ycx ycxVar) {
            }

            @Override // com.bykv.vk.openvk.ycx.ycx.ycx.ycx.InterfaceC0044ycx
            public void zb(com.bykv.vk.openvk.ycx.ycx.ycx.ycx ycxVar, int i2) {
            }

            @Override // com.bykv.vk.openvk.ycx.ycx.ycx.ycx.InterfaceC0044ycx
            public void ycx(com.bykv.vk.openvk.ycx.ycx.ycx.ycx ycxVar, long j) {
                ((com.bytedance.sdk.openadsdk.core.syc.ycx.ycx) sya.this).dv = false;
                ((com.bytedance.sdk.openadsdk.core.syc.ycx.ycx) sya.this).sya.removeCallbacks(sya.this.lv);
                ((com.bytedance.sdk.openadsdk.core.syc.ycx.ycx) sya.this).sya.post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.syc.zb.sya.1.2
                    @Override // java.lang.Runnable
                    public void run() {
                        if (((com.bytedance.sdk.openadsdk.core.syc.ycx.ycx) sya.this).ul != null) {
                            ((com.bytedance.sdk.openadsdk.core.syc.ycx.ycx) sya.this).ul.zb();
                        }
                        if (!((com.bytedance.sdk.openadsdk.core.syc.ycx.ycx) sya.this).syc || sya.this.xym == null || sya.this.xym.get() == null) {
                            return;
                        }
                        ((ycx) sya.this.xym.get()).ul();
                    }
                });
                sya.this.rmy();
                com.bytedance.sdk.openadsdk.oty.zb.lud.ycx(((com.bytedance.sdk.openadsdk.core.syc.ycx.ycx) sya.this).fby, 0);
                if (((com.bytedance.sdk.openadsdk.core.syc.ycx.ycx) sya.this).bhi != null) {
                    ((com.bytedance.sdk.openadsdk.core.syc.ycx.ycx) sya.this).bhi.sya();
                }
                sya syaVar = sya.this;
                syaVar.ycx(syaVar.bba);
            }

            @Override // com.bykv.vk.openvk.ycx.ycx.ycx.ycx.InterfaceC0044ycx
            public void ycx(com.bykv.vk.openvk.ycx.ycx.ycx.ycx ycxVar) {
                com.bytedance.sdk.openadsdk.core.xkz.dj djVarYcx;
                ((com.bytedance.sdk.openadsdk.core.syc.ycx.ycx) sya.this).sya.post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.syc.zb.sya.1.1
                    @Override // java.lang.Runnable
                    public void run() {
                        try {
                            com.bytedance.sdk.openadsdk.oty.zb.lud.ycx(((com.bytedance.sdk.openadsdk.core.syc.ycx.ycx) sya.this).fby, 5);
                            com.bytedance.sdk.openadsdk.oty.ycx.sya.ycx(((com.bytedance.sdk.openadsdk.core.syc.ycx.ycx) sya.this).fby, 5);
                            if (((com.bytedance.sdk.openadsdk.core.syc.ycx.ycx) sya.this).bhi != null) {
                                ((com.bytedance.sdk.openadsdk.core.syc.ycx.ycx) sya.this).bhi.ycx(9);
                            }
                        } catch (Exception e) {
                            com.bytedance.sdk.openadsdk.oty.sya.ycx(e, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48esi0V+CSRBrMnyYFe3kuJB6ksXuE=", "de85nBW5X86ET9h+gx+0OlTiIZAR+DiD0Q==", "Sfsj", 115);
                        }
                        sya.this.oby();
                    }
                });
                com.bytedance.sdk.openadsdk.core.model.dj djVarQye = ((com.bytedance.sdk.openadsdk.core.syc.ycx.ycx) sya.this).fby.qye();
                if (djVarQye == null || (djVarYcx = djVarQye.ycx()) == null) {
                    return;
                }
                djVarYcx.dj(((com.bytedance.sdk.openadsdk.core.syc.ycx.ycx) sya.this).jw);
            }

            @Override // com.bykv.vk.openvk.ycx.ycx.ycx.ycx.InterfaceC0044ycx
            public void ycx(com.bykv.vk.openvk.ycx.ycx.ycx.ycx ycxVar, boolean z4) {
                ((com.bytedance.sdk.openadsdk.core.syc.ycx.ycx) sya.this).sya.post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.syc.zb.sya.1.5
                    @Override // java.lang.Runnable
                    public void run() {
                        if (((com.bytedance.sdk.openadsdk.core.syc.ycx.ycx) sya.this).ul != null) {
                            ((com.bytedance.sdk.openadsdk.core.syc.ycx.ycx) sya.this).ul.zb();
                        }
                    }
                });
            }

            @Override // com.bykv.vk.openvk.ycx.ycx.ycx.ycx.InterfaceC0044ycx
            public void ycx(com.bykv.vk.openvk.ycx.ycx.ycx.ycx ycxVar, int i2, int i3) {
                jw.ycx().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.syc.zb.sya.1.6
                    @Override // java.lang.Runnable
                    public void run() {
                        sya.this.dc();
                    }
                });
            }

            @Override // com.bykv.vk.openvk.ycx.ycx.ycx.ycx.InterfaceC0044ycx
            public void ycx(com.bykv.vk.openvk.ycx.ycx.ycx.ycx ycxVar, int i2, int i3, int i4) {
                ((com.bytedance.sdk.openadsdk.core.syc.ycx.ycx) sya.this).dv = true;
                ((com.bytedance.sdk.openadsdk.core.syc.ycx.ycx) sya.this).sya.post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.syc.zb.sya.1.7
                    @Override // java.lang.Runnable
                    public void run() {
                        if (((com.bytedance.sdk.openadsdk.core.syc.ycx.ycx) sya.this).ul != null) {
                            ((com.bytedance.sdk.openadsdk.core.syc.ycx.ycx) sya.this).ul.wie();
                            ((com.bytedance.sdk.openadsdk.core.syc.ycx.ycx) sya.this).sya.postDelayed(sya.this.lv, 8000L);
                        }
                    }
                });
                com.bytedance.sdk.openadsdk.oty.zb.lud.ycx(((com.bytedance.sdk.openadsdk.core.syc.ycx.ycx) sya.this).fby, 2);
                if (((com.bytedance.sdk.openadsdk.core.syc.ycx.ycx) sya.this).bhi != null) {
                    ((com.bytedance.sdk.openadsdk.core.syc.ycx.ycx) sya.this).bhi.ycx(4);
                }
            }

            @Override // com.bykv.vk.openvk.ycx.ycx.ycx.ycx.InterfaceC0044ycx
            public void ycx(com.bykv.vk.openvk.ycx.ycx.ycx.ycx ycxVar, int i2) {
                ((com.bytedance.sdk.openadsdk.core.syc.ycx.ycx) sya.this).dv = false;
                ((com.bytedance.sdk.openadsdk.core.syc.ycx.ycx) sya.this).sya.removeCallbacks(sya.this.lv);
                ((com.bytedance.sdk.openadsdk.core.syc.ycx.ycx) sya.this).sya.post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.syc.zb.sya.1.8
                    @Override // java.lang.Runnable
                    public void run() {
                        ((com.bytedance.sdk.openadsdk.core.syc.ycx.ycx) sya.this).ul.zb();
                    }
                });
                com.bytedance.sdk.openadsdk.oty.zb.lud.ycx(((com.bytedance.sdk.openadsdk.core.syc.ycx.ycx) sya.this).fby, 0);
                if (((com.bytedance.sdk.openadsdk.core.syc.ycx.ycx) sya.this).bhi != null) {
                    ((com.bytedance.sdk.openadsdk.core.syc.ycx.ycx) sya.this).bhi.ycx(5);
                }
            }

            @Override // com.bykv.vk.openvk.ycx.ycx.ycx.ycx.InterfaceC0044ycx
            public void ycx(com.bykv.vk.openvk.ycx.ycx.ycx.ycx ycxVar, final long j, final long j2) {
                if (Math.abs(j - ((com.bytedance.sdk.openadsdk.core.syc.ycx.ycx) sya.this).jw) < 50) {
                    return;
                }
                sya syaVar = sya.this;
                syaVar.ycx(syaVar.bba);
                ((com.bytedance.sdk.openadsdk.core.syc.ycx.ycx) sya.this).sya.post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.syc.zb.sya.1.9
                    @Override // java.lang.Runnable
                    public void run() {
                        sya.this.ycx(j, j2);
                        sya.this.zb(j, j2);
                    }
                });
            }
        };
        this.uz = 0;
        this.lv = new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.syc.zb.sya.4
            @Override // java.lang.Runnable
            public void run() {
                if (((com.bytedance.sdk.openadsdk.core.syc.ycx.ycx) sya.this).ul != null) {
                    ((com.bytedance.sdk.openadsdk.core.syc.ycx.ycx) sya.this).ul.ycx(((com.bytedance.sdk.openadsdk.core.syc.ycx.ycx) sya.this).fby, (WeakReference<Context>) null, false);
                    ((com.bytedance.sdk.openadsdk.core.syc.ycx.ycx) sya.this).ul.zb();
                    sya.this.zb(true);
                    String unused = ((com.bytedance.sdk.openadsdk.core.syc.ycx.ycx) sya.this).ycx;
                }
            }
        };
        this.ui = new hf.ycx() { // from class: com.bytedance.sdk.openadsdk.core.syc.zb.sya.6
            @Override // com.bytedance.sdk.component.utils.hf.ycx
            public void ycx(Context context2, Intent intent, boolean z4, final int i2) {
                yzp.ycx(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.syc.zb.sya.6.1
                    @Override // java.lang.Runnable
                    public void run() {
                        sya.this.lt(i2);
                    }
                });
            }
        };
        this.iq = false;
        this.hpv = pmi.sya(context);
        ycx(z);
        this.oby = str;
        try {
            this.rl = viewGroup.getWidth();
            this.zr = viewGroup.getHeight();
        } catch (Throwable th) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48esi0V+CSRBrMnyYFe3kuJB6ksXuE=", "de85nBW5X86ET9h+gx+0OlTiIZAR", "B+cjnBfi", 454);
        }
        ycx(context);
        this.dwi = true;
        this.nji = z2;
        this.dc = z3;
        if (ulVar != null) {
            this.bba = ulVar;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void dc() {
        com.bytedance.sdk.openadsdk.core.syc.dj.sya syaVar;
        int i2;
        int i3;
        try {
            if (sz() != null && (syaVar = this.lt) != null && this.oty != null) {
                int iDj = syaVar.dj();
                int iLud = this.lt.lud();
                final int width = this.oty.getWidth();
                final int height = this.oty.getHeight();
                if (width > 0 && height > 0 && iLud > 0 && iDj > 0) {
                    if (iDj == iLud) {
                        i3 = width > height ? height : width;
                        i2 = i3;
                    } else if (iDj > iLud) {
                        i3 = (int) ((((double) width) * 1.0d) / ((double) ((iDj * 1.0f) / iLud)));
                        i2 = width;
                    } else {
                        i2 = (int) ((((double) height) * 1.0d) / ((double) ((iLud * 1.0f) / iDj)));
                        i3 = height;
                    }
                    if (i3 <= height && i3 > 0) {
                        height = i3;
                    }
                    if (i2 <= width && i2 > 0) {
                        width = i2;
                    }
                    this.sya.post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.syc.zb.sya.5
                        @Override // java.lang.Runnable
                        public void run() {
                            try {
                                RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(width, height);
                                layoutParams.addRule(13);
                                boolean z = sya.this.sz() instanceof TextureView;
                                sya syaVar2 = sya.this;
                                if (z) {
                                    ((TextureView) syaVar2.sz()).setLayoutParams(layoutParams);
                                    String unused = ((com.bytedance.sdk.openadsdk.core.syc.ycx.ycx) sya.this).ycx;
                                } else if (syaVar2.sz() instanceof SurfaceView) {
                                    ((SurfaceView) sya.this.sz()).setLayoutParams(layoutParams);
                                    String unused2 = ((com.bytedance.sdk.openadsdk.core.syc.ycx.ycx) sya.this).ycx;
                                }
                            } catch (Throwable th) {
                                com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48esi0V+CSRBrMnyYFe3kuJB6ksXuE=", "de85nBW5X86ET9h+gx+0OlTiIZAR+Dw=", "Sfsj", 830);
                                String unused3 = ((com.bytedance.sdk.openadsdk.core.syc.ycx.ycx) sya.this).ycx;
                            }
                        }
                    });
                    return;
                }
                return;
            }
            Objects.toString(this.ea);
            Objects.toString(sz());
        } catch (Throwable th) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48esi0V+CSRBrMnyYFe3kuJB6ksXuE=", "de85nBW5X86ET9h+gx+0OlTiIZAR", "WOYsmwS5X86ET9huhQul", 835);
            th.toString();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean dj(int i2, int i3) {
        boolean z = i2 == -1010 || i2 == -1007 || i2 == -1004 || i2 == -110 || i2 == 100 || i2 == 200;
        if (i3 == 1 || i3 == 700 || i3 == 800) {
            return true;
        }
        return z;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void lt(int i2) {
        lud(i2);
        if (i2 == 4) {
            this.wie = false;
        }
    }

    private void lud(int i2) {
        if (this.hpv == i2) {
            return;
        }
        this.hpv = i2;
        if (i2 != 4 && i2 != 0) {
            this.pmi = false;
        }
        if (!this.pmi && !ry() && this.nji) {
            sya(2, i2);
        }
        WeakReference<ycx> weakReference = this.xym;
        if (weakReference == null || weakReference.get() == null) {
            return;
        }
        this.xym.get().ycx(this.hpv);
    }

    private void nji() {
        com.bytedance.sdk.openadsdk.core.syc.dj.sya syaVar = this.lt;
        if (syaVar != null) {
            if (!syaVar.ul()) {
                this.lt.ycx(false, this.jw, this.dy);
            } else if (this.ry) {
                htf();
            } else {
                zb(this.kgy);
            }
        }
        if (this.htf.get()) {
            bhi();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void oby() {
        this.uz++;
        lud ludVar = this.ul;
        if (ludVar == null) {
            return;
        }
        ludVar.zb();
        com.bykv.vk.openvk.ycx.ycx.ycx.dj.sya.ycx ycxVar = this.tru;
        if (ycxVar != null) {
            ycxVar.ycx(this.yzp, com.bykv.vk.openvk.ycx.ycx.zb.dj.ycx.ycx(this.jw, this.rmy));
        }
        this.yzp = System.currentTimeMillis() - this.ifb;
        if (this.sz) {
            this.ul.ycx(this.fby, (WeakReference<Context>) null, true);
        }
        if (!this.thx) {
            this.thx = true;
            long j = this.rmy;
            zb(j, j);
            long j2 = this.rmy;
            this.jw = j2;
            this.jc = j2;
            zb(this.bba);
        }
        if (!this.syc && this.uh) {
            lud(this.ul, null);
        }
        this.xkz = true;
    }

    private boolean sya(int i2, int i3) {
        if (i3 == 0) {
            zb();
            this.wie = true;
            lud ludVar = this.ul;
            if (ludVar != null) {
                ludVar.ycx(this.fby, (WeakReference<Context>) null, false);
            }
        }
        if (i3 != 4 && i3 != 0) {
            lud ludVar2 = this.ul;
            if (ludVar2 != null) {
                ludVar2.ycx();
            }
            zb();
            this.wie = true;
            this.pmi = false;
            lud ludVar3 = this.ul;
            if (ludVar3 != null) {
                return ludVar3.ycx(i2, this.fby.ci(), this.dc);
            }
        } else if (i3 == 4) {
            this.wie = false;
            lud ludVar4 = this.ul;
            if (ludVar4 != null) {
                ludVar4.syc();
            }
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public com.bykv.vk.openvk.ycx.ycx.ycx.lt.zb sz() {
        lud ludVar;
        if (this.ea.getResources().getConfiguration().orientation != 1 || (ludVar = this.ul) == null) {
            return null;
        }
        return ludVar.ry();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void zb(long j, long j2) {
        com.bytedance.sdk.openadsdk.core.xkz.dj djVarYcx;
        this.fby.dj(j);
        this.jw = j;
        this.rmy = j2;
        this.ul.ycx(j, j2);
        this.ul.ycx(com.bykv.vk.openvk.ycx.ycx.zb.dj.ycx.ycx(j, j2));
        try {
            com.bykv.vk.openvk.ycx.ycx.ycx.dj.sya.ycx ycxVar = this.tru;
            if (ycxVar != null) {
                ycxVar.ycx(j, j2);
            }
        } catch (Throwable th) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48esi0V+CSRBrMnyYFe3kuJB6ksXuE=", "de85nBW5X86ET9h+gx+0OlTiIZAR", "VOAdhwy7e8KTWeJNiBC0LQ==", 887);
            htf.ycx(this.ycx, "onProgressUpdate error: ", th);
        }
        com.bytedance.sdk.openadsdk.core.model.dj djVarQye = this.fby.qye();
        if (djVarQye == null || (djVarYcx = djVarQye.ycx()) == null) {
            return;
        }
        djVarYcx.ycx(j, j2, this.bhi);
    }

    public void dy() {
        if (this.iq || !this.wwx) {
            return;
        }
        Context applicationContext = com.bytedance.sdk.openadsdk.core.pmi.ycx().getApplicationContext();
        this.iq = true;
        hf.ycx(this.ui, applicationContext);
    }

    public void ifb() {
        com.bytedance.sdk.openadsdk.core.xkz.lt ltVar = this.bhi;
        if (ltVar != null) {
            ltVar.ycx(13);
        }
    }

    public void kgy() {
        if (this.iq && this.wwx) {
            this.iq = false;
            hf.ycx(this.ui);
        }
    }

    public void ul(boolean z) {
        lud ludVar = this.ul;
        if (ludVar != null) {
            ludVar.ycx();
        }
        lud ludVar2 = this.ul;
        if (ludVar2 != null && z) {
            ludVar2.pmi();
        }
        nji();
    }

    @Override // com.bytedance.sdk.openadsdk.core.syc.ycx.ycx, com.bykv.vk.openvk.ycx.ycx.ycx.dj.sya
    public boolean ycx(com.bykv.vk.openvk.ycx.ycx.ycx.sya.sya syaVar) {
        super.ycx(syaVar);
        if (this.lt != null) {
            return true;
        }
        if (TextUtils.isEmpty(syaVar.dy())) {
            return false;
        }
        zb(false);
        syaVar.dy();
        syaVar.zb(com.bytedance.sdk.openadsdk.dv.lud.ycx("player_force_raw_url", 0) == 1);
        int i2 = this.uf + 1;
        this.uf = i2;
        syaVar.lud = i2;
        zb(syaVar);
        rmf();
        com.bytedance.sdk.openadsdk.core.xkz.lt ltVar = this.bhi;
        if (ltVar != null) {
            ltVar.ycx(false, 0.0f);
        }
        if (!tru.zb(this.oby) || this.jw <= 0) {
            this.jw = syaVar.jc();
        }
        if (tru.zb(this.oby) && this.jw == this.rmy) {
            this.jw = 0L;
        }
        if (syaVar.jc() <= 0) {
            this.thx = false;
            this.htf.set(false);
        } else {
            long jJc = syaVar.jc();
            this.jw = jJc;
            this.jc = Math.max(this.jc, jJc);
        }
        lud ludVar = this.ul;
        if (ludVar != null) {
            ludVar.ycx();
            if (this.uz == 0) {
                this.ul.ul();
            }
            this.ul.sya(syaVar.fby(), syaVar.jw());
            this.ul.sya(this.oty);
            this.ul.ycx(syaVar.fby(), syaVar.jw());
        }
        if (this.lt == null) {
            com.bytedance.sdk.openadsdk.core.syc.dj.sya syaVar2 = new com.bytedance.sdk.openadsdk.core.syc.dj.sya();
            this.lt = syaVar2;
            syaVar2.ycx(this.duz);
        }
        pmi();
        this.yzp = 0L;
        try {
            sya(syaVar);
            return true;
        } catch (Exception e) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(e, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48esi0V+CSRBrMnyYFe3kuJB6ksXuE=", "de85nBW5X86ET9h+gx+0OlTiIZAR", "S+IsjDW1bcKPf8VR", 564);
            ycx(new com.bykv.vk.openvk.ycx.ycx.ycx.sya.ycx(-10, 0, e.getMessage()));
            htf.sya(this.ycx, "[video] invoke NativeVideoController#playVideo cause exception :".concat(String.valueOf(e)));
            return false;
        }
    }

    public void yzp() {
        if (this.lt != null) {
            zb(false);
            rmf();
            this.htf.set(false);
            this.thx = false;
            ycx(this.bba);
            this.lt.jw();
        }
    }

    public int dwi() {
        return this.uf;
    }

    public void lt(boolean z) {
        this.sz = z;
    }

    @Override // com.bykv.vk.openvk.ycx.ycx.ycx.dj.sya
    public void dj() {
        ycx(true, 3);
    }

    public void dj(int i2) {
        this.uf = i2;
    }

    @Override // com.bykv.vk.openvk.ycx.ycx.ycx.dj.sya
    public void lud() {
        com.bytedance.sdk.openadsdk.core.syc.dj.sya syaVar = this.lt;
        if (syaVar != null) {
            syaVar.ok();
            this.lt = null;
        }
        if (this.sz) {
            boolean zEquals = "embeded_ad".equals(this.oby);
            lud ludVar = this.ul;
            if (!zEquals) {
                ludVar.ycx(this.fby, (WeakReference<Context>) null, true);
            } else {
                ludVar.htf();
            }
            this.sya.removeCallbacksAndMessages(null);
            this.ok.clear();
            if (this.syc) {
                kgy();
            }
        }
    }

    private void sya(com.bykv.vk.openvk.ycx.ycx.ycx.sya.sya syaVar) {
        syaVar.dj(0);
        this.lt.ycx(syaVar);
        this.ifb = System.currentTimeMillis();
        this.ul.sya(8);
        this.ul.sya(0);
        ycx(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.syc.zb.sya.3
            @Override // java.lang.Runnable
            public void run() {
                if (((com.bytedance.sdk.openadsdk.core.syc.ycx.ycx) sya.this).lt == null) {
                    return;
                }
                sya.this.ifb = System.currentTimeMillis();
                ((com.bytedance.sdk.openadsdk.core.syc.ycx.ycx) sya.this).ul.dj(0);
                ((com.bytedance.sdk.openadsdk.core.syc.ycx.ycx) sya.this).lt.ycx(true, ((com.bytedance.sdk.openadsdk.core.syc.ycx.ycx) sya.this).jw, ((com.bytedance.sdk.openadsdk.core.syc.ycx.ycx) sya.this).dy);
            }
        });
        if (this.syc) {
            dy();
        }
    }

    public void zb(int i2, int i3) {
        ycx(i2, i3);
        lud ludVar = this.ul;
        if (ludVar == null || i2 <= 0 || i3 <= 0) {
            return;
        }
        ludVar.sya(i2, i3);
        this.ul.ycx(i2, i3);
        dc();
    }

    @Override // com.bykv.vk.openvk.ycx.ycx.ycx.dj.sya
    public void sya() {
        lud ludVar = this.ul;
        if (ludVar != null) {
            ludVar.ycx();
        }
        lud ludVar2 = this.ul;
        if (ludVar2 != null) {
            ludVar2.pmi();
        }
        nji();
    }

    public void sya(int i2) {
        lud(i2);
        if (i2 == 4) {
            this.wie = false;
            sya();
        }
    }

    public void ycx(final lt.ycx ycxVar) {
        lud ludVar;
        if (!this.syc || (ludVar = this.ul) == null) {
            return;
        }
        ludVar.ycx(new lt.ycx() { // from class: com.bytedance.sdk.openadsdk.core.syc.zb.sya.2
            @Override // com.bytedance.sdk.openadsdk.core.syc.zb.lt.ycx
            public void ycx(View view, int i2) {
                lt.ycx ycxVar2 = ycxVar;
                if (ycxVar2 != null) {
                    ycxVar2.ycx(view, i2);
                }
            }
        });
    }

    public void ycx(PAGNativeAd pAGNativeAd) {
        lud ludVar;
        if (!this.syc || (ludVar = this.ul) == null) {
            return;
        }
        ludVar.ycx(pAGNativeAd);
    }

    public void ycx(int i2, int i3) {
        if (i2 == 0 || i3 == 0) {
            return;
        }
        this.rl = i2;
        this.zr = i3;
    }

    public void ycx(zb zbVar) {
        this.mp = zbVar;
    }

    private void ycx(Context context) {
        ViewGroup syaVar;
        sya syaVar2;
        if (this.syc) {
            syaVar = new com.bytedance.sdk.openadsdk.syc.dj(context);
        } else {
            syaVar = new com.bytedance.sdk.openadsdk.syc.sya(context);
        }
        ViewGroup viewGroup = syaVar;
        boolean z = this.syc;
        tn tnVar = this.fby;
        if (z) {
            syaVar2 = this;
            syaVar2.ul = new lud(context, viewGroup, true, 17, tnVar, syaVar2, wwx());
        } else {
            syaVar2 = this;
            syaVar2.ul = new dj(context, viewGroup, true, 17, tnVar, syaVar2, false);
        }
        syaVar2.ul.ycx(syaVar2);
    }

    public com.bytedance.sdk.openadsdk.core.xkz.lt ycx(View view, List<Pair<View, FriendlyObstructionPurpose>> list) {
        if (!this.fby.cd()) {
            return null;
        }
        if (this.bhi == null) {
            this.bhi = com.bytedance.sdk.openadsdk.core.xkz.lt.ycx();
        }
        this.bhi.ycx(view, this.fby);
        if (list != null && list.size() > 0) {
            for (Pair<View, FriendlyObstructionPurpose> pair : list) {
                if (pair != null) {
                    Object obj = pair.second;
                    this.bhi.ycx((View) pair.first, obj == null ? FriendlyObstructionPurpose.OTHER : (FriendlyObstructionPurpose) obj);
                }
            }
        }
        return this.bhi;
    }

    @Override // com.bytedance.sdk.openadsdk.core.syc.ycx.ycx
    public void ycx(com.bykv.vk.openvk.ycx.ycx.ycx.dj.sya.dj djVar) {
        this.yi = new WeakReference<>(djVar);
    }

    @Override // com.bykv.vk.openvk.ycx.ycx.ycx.dj.sya
    public void ycx() {
        com.bytedance.sdk.openadsdk.core.syc.dj.sya syaVar = this.lt;
        if (syaVar != null) {
            syaVar.jw();
        }
    }

    @Override // com.bykv.vk.openvk.ycx.ycx.ycx.dj.sya
    public void ycx(boolean z, int i2) {
        if (!this.thx && this.htf.get()) {
            if (z) {
                ycx(i2, false);
                this.thx = false;
            } else {
                av();
            }
        }
        lud();
        com.bytedance.sdk.openadsdk.core.xkz.lt ltVar = this.bhi;
        if (ltVar != null) {
            ltVar.dj();
        }
    }

    public final void ycx(int i2, boolean z) {
        if (z || this.xz) {
            if (z) {
                this.xz = false;
            }
            if (this.thx || !this.htf.get()) {
                return;
            }
            syc.ycx ycxVar = new syc.ycx();
            ycxVar.zb(lt());
            ycxVar.dj(jw());
            ycxVar.sya(ul());
            ycxVar.sya(i2);
            ycxVar.dj(fby());
            com.bytedance.sdk.openadsdk.dj.lud.ycx.ycx.ycx(this.ul, ycxVar, this.bba);
        }
    }

    @Override // com.bykv.vk.openvk.ycx.ycx.ycx.dj.ycx
    public void ycx(com.bykv.vk.openvk.ycx.ycx.ycx.dj.zb zbVar, View view) {
        com.bytedance.sdk.openadsdk.core.syc.dj.sya syaVar = this.lt;
        if (syaVar == null) {
            return;
        }
        if (syaVar.lt()) {
            zb();
            this.ul.zb(true, false);
            this.ul.lt();
            return;
        }
        if (!this.lt.ul()) {
            lud ludVar = this.ul;
            if (ludVar != null) {
                ludVar.sya(this.oty);
            }
            lud(this.jw);
            lud ludVar2 = this.ul;
            if (ludVar2 != null) {
                ludVar2.zb(false, false);
                return;
            }
            return;
        }
        ul(false);
        lud ludVar3 = this.ul;
        if (ludVar3 != null) {
            ludVar3.zb(false, false);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.syc.ycx.ycx
    public void ycx(com.bykv.vk.openvk.ycx.ycx.ycx.dj.zb zbVar, View view, boolean z) {
        sya(!this.uh);
        if (this.ea instanceof Activity) {
            lud ludVar = this.ul;
            if (ludVar != null) {
                ludVar.zb(this.oty);
                this.ul.sya(false);
            }
            ycx(1);
            WeakReference<com.bykv.vk.openvk.ycx.ycx.ycx.dj.sya.zb> weakReference = this.hf;
            com.bykv.vk.openvk.ycx.ycx.ycx.dj.sya.zb zbVar2 = weakReference != null ? weakReference.get() : null;
            if (zbVar2 != null) {
                zbVar2.ycx(this.uh);
            }
        }
    }

    public void ycx(ycx ycxVar) {
        this.xym = new WeakReference<>(ycxVar);
    }
}
