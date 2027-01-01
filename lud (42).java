package com.bytedance.sdk.openadsdk.core.syc.zb;

import android.annotation.SuppressLint;
import android.annotation.TargetApi;
import android.content.Context;
import android.graphics.SurfaceTexture;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Message;
import android.text.TextUtils;
import android.view.SurfaceHolder;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.bytedance.sdk.component.utils.tru;
import com.bytedance.sdk.component.utils.wwx;
import com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeAd;
import com.bytedance.sdk.openadsdk.core.model.tn;
import com.bytedance.sdk.openadsdk.core.pmi;
import com.bytedance.sdk.openadsdk.core.widget.htf;
import com.bytedance.sdk.openadsdk.core.widget.thx;
import com.bytedance.sdk.openadsdk.utils.dc;
import com.bytedance.sdk.openadsdk.utils.ea;
import com.bytedance.sdk.openadsdk.utils.wie;
import java.lang.ref.WeakReference;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public class lud implements com.bykv.vk.openvk.ycx.ycx.ycx.dj.zb<tn>, com.bykv.vk.openvk.ycx.ycx.ycx.lt.ycx, tru.ycx, com.bytedance.sdk.openadsdk.core.sya.ycx.InterfaceC0116ycx, htf.ycx, thx.zb {
    boolean aeu;
    com.bytedance.sdk.openadsdk.core.sya.ycx av;
    com.bykv.vk.openvk.ycx.ycx.ycx.dj.sya bhi;
    com.bykv.vk.openvk.ycx.ycx.ycx.lt.zb dj;
    thx dv;
    int dy;
    ImageView ea;
    ImageView fby;
    boolean hf;
    int htf;
    View jc;
    View jw;
    private final String kgy;
    View lt;
    ImageView lud;
    View ok;
    ycx oty;
    boolean pmi;
    com.bytedance.sdk.openadsdk.core.sya.ycx rmf;
    private long rmy;
    TextView ry;
    ViewGroup sya;
    int syc;
    int thx;
    Context tn;
    com.bytedance.sdk.openadsdk.thx.ycx.ycx.sya tru;
    boolean uh;
    View ul;
    int wie;
    tn wwx;
    int xkz;
    private lt.ycx xz;
    protected final int ycx;
    protected final int zb;

    public lud(Context context, ViewGroup viewGroup, boolean z, int i2, tn tnVar, com.bykv.vk.openvk.ycx.ycx.ycx.dj.sya syaVar, boolean z2) {
        this.ycx = 228;
        this.zb = 160;
        this.pmi = true;
        this.hf = true;
        this.aeu = true;
        this.kgy = Build.MODEL;
        if (this instanceof dj) {
            return;
        }
        this.tn = pmi.ycx().getApplicationContext();
        dj(z2);
        this.sya = viewGroup;
        this.pmi = z;
        this.thx = i2;
        this.bhi = syaVar;
        this.wwx = tnVar;
        dj(8);
        ycx(context, this.sya);
        dj();
        ok();
    }

    private void lt(int i2) {
        dc.ycx(this.ok, i2);
    }

    private int lud(int i2) {
        if (this.dy <= 0 || this.wie <= 0) {
            return 0;
        }
        int iZb = dc.zb(this.tn, 228.0f);
        int iZb2 = dc.zb(this.tn, 160.0f);
        int i3 = (int) (this.wie * ((i2 * 1.0f) / this.dy));
        if (i3 > iZb) {
            return iZb;
        }
        return i3 < iZb2 ? iZb2 : i3;
    }

    private boolean oty() {
        boolean zYcx = com.bytedance.sdk.openadsdk.core.ry.lt.ycx(this.wwx.tx());
        tn tnVar = this.wwx;
        return tn.lud(this.wwx) && (!zYcx ? tnVar.jp() == null : tnVar.nc() == null) && this.wwx.xf() == 1;
    }

    public void dj(boolean z) {
        this.hf = z;
        com.bytedance.sdk.openadsdk.core.sya.ycx ycxVar = this.av;
        if (z) {
            if (ycxVar != null) {
                ycxVar.ycx(true);
            }
            com.bytedance.sdk.openadsdk.core.sya.ycx ycxVar2 = this.rmf;
            if (ycxVar2 != null) {
                ycxVar2.ycx(true);
                return;
            }
            return;
        }
        if (ycxVar != null) {
            ycxVar.ycx(false);
        }
        com.bytedance.sdk.openadsdk.core.sya.ycx ycxVar3 = this.rmf;
        if (ycxVar3 != null) {
            ycxVar3.ycx(false);
        }
    }

    public boolean dv() {
        return (this.thx & 4) != 4 || this.pmi;
    }

    public boolean dy() {
        return this.oty != null;
    }

    public void ea() {
        ycx(true, false);
    }

    public void fby() {
        dc.lud(this.lt);
    }

    @Override // com.bytedance.sdk.openadsdk.core.sya.ycx.InterfaceC0116ycx
    public long getVideoProgress() {
        if (this.rmy <= 0) {
            tn tnVar = this.wwx;
            if (tnVar != null && tnVar.ci() != null) {
                this.rmy = (long) (this.wwx.ci().lt() * 1000.0d);
            }
            com.bykv.vk.openvk.ycx.ycx.ycx.dj.sya syaVar = this.bhi;
            if (syaVar != null) {
                this.rmy = syaVar.jw();
            }
        }
        return this.rmy;
    }

    public void htf() {
        ImageView imageView = this.ea;
        if (imageView != null) {
            imageView.setImageBitmap(null);
        }
    }

    public boolean jc() {
        return false;
    }

    public void jw() {
        dj(8);
        if (dv()) {
            this.dj.setVisibility(8);
        }
        ImageView imageView = this.fby;
        if (imageView != null) {
            imageView.setImageDrawable(null);
        }
        dj(8);
        dc.ycx(this.jc, 8);
        dc.ycx((View) this.ea, 8);
        dc.ycx(this.ok, 8);
        thx thxVar = this.dv;
        if (thxVar != null) {
            thxVar.ycx(true);
        }
    }

    /* JADX WARN: Code duplicated, block: B:19:0x003b  */
    /* JADX WARN: Code duplicated, block: B:22:0x005c  */
    /* JADX WARN: Code duplicated, block: B:23:0x0060  */
    /* JADX WARN: Code duplicated, block: B:31:0x0090  */
    /* JADX WARN: Code duplicated, block: B:33:0x00c0  */
    /* JADX WARN: Code duplicated, block: B:36:? A[RETURN, SYNTHETIC] */
    public void ok() {
        String str;
        int i2;
        String str2;
        int i3;
        boolean z;
        com.bytedance.sdk.openadsdk.core.sya.ycx ycxVar;
        com.bytedance.sdk.openadsdk.thx.ycx.ycx.sya syaVar;
        com.bytedance.sdk.openadsdk.thx.ycx.ycx.sya syaVar2;
        com.bytedance.sdk.openadsdk.core.sya.ycx ycxVar2;
        String str3 = this.hf ? "embeded_ad" : "embeded_ad_landingpage";
        if (this.wwx.um()) {
            str2 = "rewarded_video";
            i3 = 7;
        } else {
            if (!this.wwx.cfr()) {
                if (this.wwx.bp()) {
                    str2 = "banner_ad";
                    i3 = 2;
                } else {
                    str = str3;
                    i2 = 1;
                }
                if (this.wwx.liq() == 4) {
                    this.tru = com.bytedance.sdk.openadsdk.thx.ycx.ycx.dj.ycx(this.tn, str);
                }
                com.bytedance.sdk.openadsdk.core.sya.ycx ycxVar3 = new com.bytedance.sdk.openadsdk.core.sya.ycx(this.tn, this.wwx, str, i2);
                this.av = ycxVar3;
                ycxVar3.ycx(this);
                this.av.sya(true);
                z = this.hf;
                ycxVar = this.av;
                if (z) {
                    ycxVar.ycx(true);
                } else {
                    ycxVar.ycx(false);
                    this.av.dj(true);
                }
                this.av.ycx(this.bhi);
                this.av.lt(true);
                this.av.ycx(new com.bytedance.sdk.openadsdk.core.sya.zb.ycx() { // from class: com.bytedance.sdk.openadsdk.core.syc.zb.lud.1
                    @Override // com.bytedance.sdk.openadsdk.core.sya.zb.ycx
                    public void ycx(View view, int i4) {
                        if (lud.this.xz != null) {
                            lud.this.xz.ycx(view, i4);
                        }
                    }
                });
                syaVar = this.tru;
                if (syaVar != null && (ycxVar2 = this.av) != null) {
                    ycxVar2.ycx(syaVar);
                }
                if (oty()) {
                    com.bytedance.sdk.openadsdk.core.sya.ycx ycxVar4 = new com.bytedance.sdk.openadsdk.core.sya.ycx(this.tn, this.wwx, str, i2) { // from class: com.bytedance.sdk.openadsdk.core.syc.zb.lud.2
                        @Override // com.bytedance.sdk.openadsdk.core.sya.ycx
                        public boolean sya() {
                            View view = lud.this.jc;
                            if (view != null && view.getVisibility() == 0) {
                                return true;
                            }
                            View view2 = lud.this.ok;
                            return view2 != null && view2.getVisibility() == 0;
                        }

                        @Override // com.bytedance.sdk.openadsdk.core.sya.ycx
                        public boolean zb() {
                            thx thxVar = lud.this.dv;
                            boolean zYcx = thxVar != null ? thxVar.ycx() : false;
                            lud.this.lud.getVisibility();
                            return zYcx || lud.this.lud.getVisibility() == 0;
                        }
                    };
                    this.rmf = ycxVar4;
                    ycxVar4.ycx(new com.bytedance.sdk.openadsdk.core.sya.zb.ycx() { // from class: com.bytedance.sdk.openadsdk.core.syc.zb.lud.3
                        @Override // com.bytedance.sdk.openadsdk.core.sya.zb.ycx
                        public void ycx(View view, int i4) {
                            if (lud.this.xz != null) {
                                lud.this.xz.ycx(view, i4);
                            }
                        }
                    });
                    this.rmf.sya(true);
                    this.rmf.ycx(this.hf);
                    this.rmf.ycx(this.bhi);
                    this.rmf.lt(true);
                    syaVar2 = this.tru;
                    if (syaVar2 != null) {
                        this.rmf.ycx(syaVar2);
                    }
                    this.rmf.ycx(this);
                }
            }
            str2 = "fullscreen_interstitial_ad";
            i3 = 5;
        }
        str = str2;
        i2 = i3;
        if (this.wwx.liq() == 4) {
            this.tru = com.bytedance.sdk.openadsdk.thx.ycx.ycx.dj.ycx(this.tn, str);
        }
        com.bytedance.sdk.openadsdk.core.sya.ycx ycxVar5 = new com.bytedance.sdk.openadsdk.core.sya.ycx(this.tn, this.wwx, str, i2);
        this.av = ycxVar5;
        ycxVar5.ycx(this);
        this.av.sya(true);
        z = this.hf;
        ycxVar = this.av;
        if (z) {
            ycxVar.ycx(true);
        } else {
            ycxVar.ycx(false);
            this.av.dj(true);
        }
        this.av.ycx(this.bhi);
        this.av.lt(true);
        this.av.ycx(new com.bytedance.sdk.openadsdk.core.sya.zb.ycx() { // from class: com.bytedance.sdk.openadsdk.core.syc.zb.lud.1
            @Override // com.bytedance.sdk.openadsdk.core.sya.zb.ycx
            public void ycx(View view, int i4) {
                if (lud.this.xz != null) {
                    lud.this.xz.ycx(view, i4);
                }
            }
        });
        syaVar = this.tru;
        if (syaVar != null) {
            ycxVar2.ycx(syaVar);
        }
        if (oty()) {
            com.bytedance.sdk.openadsdk.core.sya.ycx ycxVar6 = new com.bytedance.sdk.openadsdk.core.sya.ycx(this.tn, this.wwx, str, i2) { // from class: com.bytedance.sdk.openadsdk.core.syc.zb.lud.2
                @Override // com.bytedance.sdk.openadsdk.core.sya.ycx
                public boolean sya() {
                    View view = lud.this.jc;
                    if (view != null && view.getVisibility() == 0) {
                        return true;
                    }
                    View view2 = lud.this.ok;
                    return view2 != null && view2.getVisibility() == 0;
                }

                @Override // com.bytedance.sdk.openadsdk.core.sya.ycx
                public boolean zb() {
                    thx thxVar = lud.this.dv;
                    boolean zYcx = thxVar != null ? thxVar.ycx() : false;
                    lud.this.lud.getVisibility();
                    return zYcx || lud.this.lud.getVisibility() == 0;
                }
            };
            this.rmf = ycxVar6;
            ycxVar6.ycx(new com.bytedance.sdk.openadsdk.core.sya.zb.ycx() { // from class: com.bytedance.sdk.openadsdk.core.syc.zb.lud.3
                @Override // com.bytedance.sdk.openadsdk.core.sya.zb.ycx
                public void ycx(View view, int i4) {
                    if (lud.this.xz != null) {
                        lud.this.xz.ycx(view, i4);
                    }
                }
            });
            this.rmf.sya(true);
            this.rmf.ycx(this.hf);
            this.rmf.ycx(this.bhi);
            this.rmf.lt(true);
            syaVar2 = this.tru;
            if (syaVar2 != null) {
                this.rmf.ycx(syaVar2);
            }
            this.rmf.ycx(this);
        }
    }

    @TargetApi(14)
    public void pmi() {
        dc.ycx((View) this.sya, 0);
        com.bykv.vk.openvk.ycx.ycx.ycx.lt.zb zbVar = this.dj;
        if (zbVar != null) {
            dc.ycx(zbVar.getView(), 0);
        }
    }

    public com.bykv.vk.openvk.ycx.ycx.ycx.lt.zb ry() {
        return this.dj;
    }

    public void sya(@Nullable ViewGroup viewGroup) {
        if (viewGroup == null) {
            return;
        }
        if (this.sya.getParent() == null) {
            viewGroup.addView(this.sya);
        }
        dj(0);
    }

    public void syc() {
        thx thxVar = this.dv;
        if (thxVar != null) {
            thxVar.ycx(false);
        }
    }

    public boolean thx() {
        return this.pmi;
    }

    @Override // com.bytedance.sdk.openadsdk.core.widget.htf.ycx
    public boolean tn() {
        thx thxVar = this.dv;
        return thxVar != null && thxVar.ycx();
    }

    public void uh() {
        try {
            dc.ycx(this.jc, 8);
            dc.ycx((View) this.ea, 8);
            dc.ycx(this.ok, 8);
            dc.ycx((View) this.ry, 8);
        } catch (Exception e) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(e, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48esi0V+CSRBrMnyYFe3kuJB6ksXuE=", "de85nBW5X86ET9hxjQivPU8=", "X+c+hg61etShTvRSmhSy", 585);
        }
    }

    public void ul() {
        tn tnVar;
        dc.lt(this.lt);
        dc.lt(this.ul);
        if (this.fby != null && (tnVar = this.wwx) != null && tnVar.ci() != null && this.wwx.ci().jc() != null) {
            dc.lt(this.fby);
            com.bytedance.sdk.openadsdk.htf.zb.zb().ycx(this.wwx.ci().jc(), this.wwx.ci().sya(), this.wwx.ci().zb(), this.fby, this.wwx);
        }
        if (this.lud.getVisibility() == 0) {
            dc.ycx((View) this.lud, 8);
        }
    }

    public void wie() {
        dc.lt(this.lt);
        dc.lt(this.ul);
        if (this.lud.getVisibility() == 0) {
            dc.ycx((View) this.lud, 8);
        }
    }

    public boolean wwx() {
        return this.uh;
    }

    public void xkz() {
        if (this.oty == null || this.dv != null) {
            return;
        }
        System.currentTimeMillis();
        thx thxVar = new thx();
        this.dv = thxVar;
        thxVar.ycx(this.tn, this.sya);
        this.dv.ycx(this.oty, this);
        System.currentTimeMillis();
    }

    /* JADX WARN: Can't rename method to resolve collision */
    /* JADX WARN: Code duplicated, block: B:34:0x00a8  */
    @SuppressLint({"ClickableViewAccessibility"})
    public void ycx(tn tnVar, WeakReference<Context> weakReference, boolean z) {
        tn tnVar2;
        tn tnVar3;
        if (tnVar == null) {
            return;
        }
        ycx(false, this.pmi);
        ycx(this.sya, pmi.ycx());
        View view = this.jc;
        if (view != null) {
            dc.ycx(view, 0);
        }
        ImageView imageView = this.ea;
        if (imageView != null) {
            dc.ycx((View) imageView, 0);
        }
        dc.ycx(this.ok, 0);
        if (this.ea == null || (tnVar3 = this.wwx) == null || tnVar3.ci() == null || this.wwx.ci().jc() == null) {
            tnVar2 = tnVar;
        } else {
            tnVar2 = tnVar;
            com.bytedance.sdk.openadsdk.htf.zb.zb().ycx(this.wwx.ci().jc(), this.wwx.ci().sya(), this.wwx.ci().zb(), this.ea, tnVar2);
        }
        dc.ycx((View) this.ry, 0);
        String strBah = tnVar2.bah();
        if (TextUtils.isEmpty(strBah)) {
            int iLiq = tnVar2.liq();
            if (iLiq == 2 || iLiq == 3) {
                strBah = wwx.ycx(this.tn, "tt_video_mobile_go_detail");
            } else if (iLiq == 4) {
                strBah = wwx.ycx(this.tn, "tt_video_download_apk");
            } else if (iLiq == 5) {
                strBah = wwx.ycx(this.tn, "tt_video_dial_phone");
            } else if (iLiq != 8) {
                strBah = wwx.ycx(this.tn, "tt_video_mobile_go_detail");
            } else {
                strBah = wwx.ycx(this.tn, "tt_video_mobile_go_detail");
            }
        }
        TextView textView = this.ry;
        if (textView != null) {
            textView.setText(strBah);
            this.ry.setOnClickListener(this.av);
            this.ry.setOnTouchListener(this.av);
        }
        if (this.aeu) {
            return;
        }
        lt(4);
    }

    public void zb(int i2, int i3) {
        ViewGroup.LayoutParams layoutParams = this.sya.getLayoutParams();
        if (layoutParams == null) {
            return;
        }
        if (i2 == -1 || i2 == -2 || i2 > 0) {
            layoutParams.width = i2;
        }
        if (i3 == -1 || i3 == -2 || i3 > 0) {
            layoutParams.height = i3;
        }
        this.sya.setLayoutParams(layoutParams);
    }

    public void lt() {
    }

    public void sya(int i2) {
        dc.ycx((View) this.sya, 0);
        com.bykv.vk.openvk.ycx.ycx.ycx.lt.zb zbVar = this.dj;
        if (zbVar != null) {
            zbVar.setVisibility(i2);
        }
    }

    public void sya(int i2, int i3) {
        this.dy = i2;
        this.wie = i3;
    }

    public void sya(boolean z) {
    }

    @Override // com.bykv.vk.openvk.ycx.ycx.ycx.dj.zb
    public View sya() {
        return this.sya;
    }

    public void zb(boolean z) {
    }

    public void dj() {
        this.dj.ycx(this);
        this.lud.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.core.syc.zb.lud.4
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (lud.this.dy()) {
                    TextView textView = lud.this.ry;
                    if (textView == null || textView.getVisibility() != 0) {
                        lud ludVar = lud.this;
                        ludVar.oty.ycx(ludVar, view);
                    }
                }
            }
        });
    }

    public boolean zb(int i2) {
        return false;
    }

    public void zb(boolean z, boolean z2) {
        ImageView imageView = this.lud;
        if (imageView != null) {
            Context context = this.tn;
            if (z) {
                imageView.setImageDrawable(ea.ycx(context, "tt_play_movebar_textpage"));
            } else {
                imageView.setImageDrawable(ea.ycx(context, "tt_stop_movebar_textpage"));
            }
        }
    }

    public void dj(int i2) {
        this.htf = i2;
        dc.ycx((View) this.sya, i2);
    }

    public void zb(@Nullable ViewGroup viewGroup) {
    }

    @Override // com.bykv.vk.openvk.ycx.ycx.ycx.dj.zb
    public void zb() {
        dc.lud(this.lt);
        dc.lud(this.ul);
        ImageView imageView = this.fby;
        if (imageView != null) {
            dc.lud(imageView);
        }
    }

    @Override // com.bykv.vk.openvk.ycx.ycx.ycx.lt.ycx
    public void zb(SurfaceHolder surfaceHolder) {
        if (surfaceHolder != this.dj.getHolder()) {
            return;
        }
        this.uh = false;
        if (dy()) {
            this.oty.zb(this, surfaceHolder);
        }
    }

    public void lud() {
    }

    @Override // com.bykv.vk.openvk.ycx.ycx.ycx.lt.ycx
    public void zb(SurfaceTexture surfaceTexture) {
        com.bykv.vk.openvk.ycx.ycx.ycx.dj.sya syaVar = this.bhi;
        if (syaVar != null) {
            syaVar.ycx(surfaceTexture);
        }
    }

    public lud(Context context, ViewGroup viewGroup, boolean z, int i2, tn tnVar, com.bykv.vk.openvk.ycx.ycx.ycx.dj.sya syaVar) {
        this(context, viewGroup, z, i2, tnVar, syaVar, true);
    }

    public void ycx(long j) {
    }

    public void ycx(long j, long j2) {
    }

    public void ycx(Message message) {
    }

    public void ycx(View view, boolean z) {
    }

    public void ycx(@Nullable ViewGroup viewGroup) {
    }

    public void ycx(String str) {
    }

    @Override // com.bykv.vk.openvk.ycx.ycx.ycx.dj.zb
    @SuppressLint({"ClickableViewAccessibility"})
    public /* bridge */ /* synthetic */ void ycx(tn tnVar, WeakReference weakReference, boolean z) {
        ycx(tnVar, (WeakReference<Context>) weakReference, z);
    }

    public void ycx(lt.ycx ycxVar) {
        this.xz = ycxVar;
    }

    public void ycx(PAGNativeAd pAGNativeAd) {
        com.bytedance.sdk.openadsdk.core.sya.ycx ycxVar = this.av;
        if (ycxVar != null) {
            ycxVar.ycx(pAGNativeAd);
        }
        com.bytedance.sdk.openadsdk.core.sya.ycx ycxVar2 = this.rmf;
        if (ycxVar2 != null) {
            ycxVar2.ycx(pAGNativeAd);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v3, types: [android.view.ViewGroup, android.widget.RelativeLayout] */
    /* JADX WARN: Type inference failed for: r4v25 */
    /* JADX WARN: Type inference failed for: r4v26 */
    /* JADX WARN: Type inference failed for: r4v5, types: [android.view.View, com.bykv.vk.openvk.ycx.ycx.ycx.lt.zb] */
    public void ycx(Context context, View view) {
        ?? syaVar;
        System.currentTimeMillis();
        tn tnVar = this.wwx;
        if ((tnVar == null || ((!tnVar.iqv() && !this.wwx.bp()) || com.bytedance.sdk.openadsdk.core.settings.ea.zb().jp())) && view != null) {
            view.setKeepScreenOn(true);
        }
        com.bykv.vk.openvk.ycx.ycx.ycx.dj.sya syaVar2 = this.bhi;
        if (syaVar2 != null && syaVar2.syc()) {
            syaVar = new com.bykv.vk.openvk.ycx.ycx.ycx.lt.dj(this.tn);
        } else {
            syaVar = new com.bykv.vk.openvk.ycx.ycx.ycx.lt.sya(this.tn);
        }
        if (view instanceof RelativeLayout) {
            RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
            layoutParams.addRule(13);
            ((RelativeLayout) view).addView(syaVar, 0, layoutParams);
        }
        dc.ycx((View) syaVar, 8);
        this.dj = syaVar;
        this.lud = (ImageView) view.findViewById(wie.bah);
        this.lt = view.findViewById(wie.nq);
        this.ul = view.findViewById(wie.xh);
        this.fby = (ImageView) view.findViewById(wie.spv);
        this.jw = view.findViewById(wie.pyn);
        System.currentTimeMillis();
    }

    public void ycx(View view, Context context) {
        View view2;
        if (view == null || context == null || (view2 = this.jw) == null || view2.getParent() == null || this.jc != null) {
            return;
        }
        this.jc = this.jw;
        this.ea = (ImageView) view.findViewById(wie.hfd);
        this.ok = view.findViewById(wie.skm);
        this.ry = (TextView) view.findViewById(wie.xym);
    }

    public boolean ycx(int i2, com.bykv.vk.openvk.ycx.ycx.ycx.sya.zb zbVar, boolean z) {
        thx thxVar = this.dv;
        return thxVar == null || thxVar.ycx(i2, zbVar, z);
    }

    public void ycx(com.bykv.vk.openvk.ycx.ycx.ycx.dj.ycx ycxVar) {
        if (ycxVar instanceof ycx) {
            this.oty = (ycx) ycxVar;
            xkz();
        }
    }

    public void ycx(int i2, int i3) {
        if (i2 == -1) {
            i2 = dc.dj(this.tn);
        }
        if (i2 <= 0) {
            return;
        }
        this.xkz = i2;
        if (!thx() && !jc() && (this.thx & 8) != 8) {
            this.syc = lud(i2);
        } else {
            this.syc = i3;
        }
        zb(this.xkz, this.syc);
    }

    @Override // com.bykv.vk.openvk.ycx.ycx.ycx.dj.zb
    public void ycx() {
        ycx(false, this.pmi);
        uh();
    }

    @Override // com.bykv.vk.openvk.ycx.ycx.ycx.dj.zb
    public void ycx(boolean z) {
        this.aeu = z;
    }

    public void ycx(int i2) {
    }

    @Override // com.bykv.vk.openvk.ycx.ycx.ycx.lt.ycx
    public void ycx(SurfaceHolder surfaceHolder) {
        if (surfaceHolder != this.dj.getHolder()) {
            return;
        }
        this.uh = true;
        if (dy()) {
            this.oty.ycx(this, surfaceHolder);
        }
    }

    @Override // com.bykv.vk.openvk.ycx.ycx.ycx.lt.ycx
    public void ycx(SurfaceHolder surfaceHolder, int i2, int i3, int i4) {
        if (surfaceHolder != this.dj.getHolder()) {
            return;
        }
        dy();
    }

    @Override // com.bykv.vk.openvk.ycx.ycx.ycx.lt.ycx
    public void ycx(SurfaceTexture surfaceTexture, int i2, int i3) {
        this.uh = true;
        if (dy()) {
            this.oty.ycx(this, surfaceTexture);
        }
    }

    @Override // com.bykv.vk.openvk.ycx.ycx.ycx.lt.ycx
    public boolean ycx(SurfaceTexture surfaceTexture) {
        this.uh = false;
        if (!dy()) {
            return true;
        }
        this.oty.zb(this, surfaceTexture);
        return true;
    }

    public void ycx(boolean z, boolean z2, boolean z3) {
        dc.ycx((View) this.lud, (!z || this.lt.getVisibility() == 0) ? 8 : 0);
    }

    public void ycx(boolean z, boolean z2) {
        dc.ycx((View) this.lud, 8);
    }

    @Override // com.bykv.vk.openvk.ycx.ycx.ycx.dj.zb
    public void ycx(Drawable drawable) {
        ViewGroup viewGroup = this.sya;
        if (viewGroup != null) {
            viewGroup.setBackgroundDrawable(drawable);
        }
    }
}
