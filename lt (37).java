package com.bytedance.sdk.openadsdk.core.syc.zb;

import android.annotation.SuppressLint;
import android.content.Context;
import android.os.Build;
import android.os.Handler;
import android.os.Message;
import android.os.SystemClock;
import android.util.Pair;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import androidx.annotation.NonNull;
import com.bytedance.sdk.component.utils.tru;
import com.bytedance.sdk.component.utils.wwx;
import com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeAd;
import com.bytedance.sdk.openadsdk.core.ifb;
import com.bytedance.sdk.openadsdk.core.jc;
import com.bytedance.sdk.openadsdk.core.model.tn;
import com.bytedance.sdk.openadsdk.core.pmi;
import com.bytedance.sdk.openadsdk.core.syc;
import com.bytedance.sdk.openadsdk.dj.ul;
import com.bytedance.sdk.openadsdk.utils.dc;
import com.bytedance.sdk.openadsdk.utils.oby;
import com.bytedance.sdk.openadsdk.utils.yzp;
import com.iab.omid.library.bytedance2.adsession.FriendlyObstructionPurpose;
import java.lang.ref.WeakReference;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
@SuppressLint({"ViewConstructor"})
public class lt extends com.bytedance.sdk.openadsdk.core.lt.sya implements com.bykv.vk.openvk.ycx.ycx.ycx.dj.sya.ycx, tru.ycx, sya.ycx {
    private boolean aeu;
    private final boolean av;
    private long bhi;
    private final AtomicBoolean dc;
    protected boolean dj;
    private boolean dv;
    private ViewTreeObserver.OnGlobalLayoutListener dwi;
    public zb dy;
    protected boolean ea;
    protected ImageView fby;
    private boolean hf;
    private boolean htf;
    private View ifb;
    protected ImageView jc;
    protected ImageView jw;
    private final String kgy;
    public ul lt;
    public boolean lud;
    private final Runnable nji;
    private final AtomicBoolean oby;
    protected String ok;
    private boolean oty;
    private ViewGroup pmi;
    private final Handler rmf;
    private boolean rmy;
    protected int ry;
    protected FrameLayout sya;
    protected boolean syc;
    private final ViewTreeObserver.OnScrollChangedListener sz;
    private String thx;
    private boolean tru;
    private boolean uh;
    protected RelativeLayout ul;
    private final Context wie;
    boolean xkz;
    private long xz;
    protected final tn ycx;
    private com.bykv.vk.openvk.ycx.ycx.ycx.dj.sya.InterfaceC0042sya yzp;
    protected sya zb;
    private static final Integer wwx = 0;
    private static final Integer tn = 1;

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public interface ycx {
        void ycx(View view, int i2);
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public interface zb {
        void ycx(boolean z, long j, long j2, long j3, boolean z2);
    }

    public lt(@NonNull Context context, @NonNull tn tnVar, boolean z, String str, boolean z2, boolean z3, ul ulVar) {
        super(context);
        this.uh = true;
        this.dj = true;
        this.htf = false;
        this.lud = false;
        this.dv = true;
        this.oty = false;
        this.hf = true;
        this.ea = true;
        this.ok = "embeded_ad";
        this.ry = 50;
        this.tru = true;
        this.av = false;
        this.rmf = new tru(syc.zb().getLooper(), this);
        this.rmy = false;
        this.kgy = Build.MODEL;
        this.xkz = false;
        this.syc = true;
        this.oby = new AtomicBoolean(false);
        this.nji = new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.syc.zb.lt.4
            @Override // java.lang.Runnable
            public void run() {
                lt ltVar = lt.this;
                ltVar.ycx(ltVar.aeu, lt.wwx.intValue());
            }
        };
        this.dc = new AtomicBoolean(false);
        this.sz = new ViewTreeObserver.OnScrollChangedListener() { // from class: com.bytedance.sdk.openadsdk.core.syc.zb.lt.6
            @Override // android.view.ViewTreeObserver.OnScrollChangedListener
            public void onScrollChanged() {
                lt.this.uh();
            }
        };
        if (ulVar != null) {
            this.lt = ulVar;
        }
        this.ok = str;
        this.wie = context;
        this.ycx = tnVar;
        this.htf = z;
        setContentDescription("NativeVideoTsView");
        this.oty = z2;
        this.hf = z3;
        sya();
        lt();
    }

    private boolean aeu() {
        return 2 == pmi.dj().zb(this.ycx.ksy());
    }

    private void av() {
        this.rmf.removeMessages(1);
        syc.sya().removeCallbacks(this.nji);
    }

    private void bhi() {
        if (rmy() || !hf()) {
            return;
        }
        Boolean bool = Boolean.FALSE;
        com.bytedance.sdk.openadsdk.uh.dj.ycx.ycx("sp_multi_native_video_data", "key_video_isfromvideodetailpage", bool);
        com.bytedance.sdk.openadsdk.uh.dj.ycx.ycx("sp_multi_native_video_data", "key_video_is_from_detail_page", bool);
    }

    private void dv() {
        if (!this.oby.get()) {
            this.oby.set(true);
            sya syaVar = this.zb;
            if (syaVar != null) {
                syaVar.ycx(true, 3);
            }
        }
        this.dc.set(false);
    }

    private boolean hf() {
        tn tnVar = this.ycx;
        if (tnVar == null) {
            return false;
        }
        return tnVar.qh();
    }

    private void htf() {
        this.zb = new sya(this.wie, this.sya, this.ycx, this.ok, !rmy(), this.oty, this.hf, this.lt);
        thx();
        if (this.dwi == null) {
            this.dwi = new ViewTreeObserver.OnGlobalLayoutListener() { // from class: com.bytedance.sdk.openadsdk.core.syc.zb.lt.3
                @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
                public void onGlobalLayout() {
                    lt ltVar;
                    sya syaVar;
                    if (lt.this.pmi == null || lt.this.pmi.getViewTreeObserver() == null || (syaVar = (ltVar = lt.this).zb) == null) {
                        return;
                    }
                    syaVar.ycx(ltVar.pmi.getWidth(), lt.this.pmi.getHeight());
                    lt.this.pmi.getViewTreeObserver().removeOnGlobalLayoutListener(this);
                    lt.this.dwi = null;
                }
            };
            this.pmi.getViewTreeObserver().addOnGlobalLayoutListener(this.dwi);
        }
    }

    private void kgy() {
        dc.lud(this.jw);
        dc.lud(this.ul);
    }

    private void lt() {
        addView(ycx(this.wie));
        htf();
        addOnAttachStateChangeListener(new View.OnAttachStateChangeListener() { // from class: com.bytedance.sdk.openadsdk.core.syc.zb.lt.1
            @Override // android.view.View.OnAttachStateChangeListener
            public void onViewAttachedToWindow(View view) {
                lt.this.uh();
            }

            @Override // android.view.View.OnAttachStateChangeListener
            public void onViewDetachedFromWindow(View view) {
                lt.this.uh();
            }
        });
    }

    private void lud() {
        ycx(0L, 0);
        this.yzp = null;
    }

    private void oty() {
        this.aeu = ry();
        yzp.ycx(this.nji);
    }

    private void rmf() {
        if (this.zb == null || rmy()) {
            return;
        }
        if ((!hf() || com.bytedance.sdk.openadsdk.uh.dj.ycx.ycx("sp_multi_native_video_data", "key_video_is_update_flag", false)) && hf()) {
            long jJw = this.zb.jw();
            long jUl = this.zb.ul() + jJw;
            boolean zYcx = com.bytedance.sdk.openadsdk.uh.dj.ycx.ycx("sp_multi_native_video_data", "key_native_video_complete", false);
            long jYcx = com.bytedance.sdk.openadsdk.uh.dj.ycx.ycx("sp_multi_native_video_data", "key_video_current_play_position", 0L);
            long jYcx2 = com.bytedance.sdk.openadsdk.uh.dj.ycx.ycx("sp_multi_native_video_data", "key_video_total_play_duration", jUl);
            long jYcx3 = com.bytedance.sdk.openadsdk.uh.dj.ycx.ycx("sp_multi_native_video_data", "key_video_duration", jJw);
            com.bytedance.sdk.openadsdk.uh.dj.ycx.ycx("sp_multi_native_video_data", "key_video_is_update_flag", Boolean.FALSE);
            this.zb.zb(zYcx);
            this.zb.zb(jYcx);
            this.zb.sya(jYcx2);
            this.zb.dj(jYcx3);
        }
    }

    private boolean rmy() {
        return this.htf;
    }

    private void thx() {
        sya syaVar = this.zb;
        if (syaVar == null) {
            return;
        }
        syaVar.dj(this.uh);
        this.zb.ycx((sya.ycx) this);
        this.zb.ycx((com.bykv.vk.openvk.ycx.ycx.ycx.dj.sya.ycx) this);
    }

    private void tn() {
        this.dy = null;
        if (this.zb != null && !rmy()) {
            this.zb.kgy();
        }
        ok();
        ycx(false);
        dv();
    }

    private boolean tru() {
        if (rmy() || !hf()) {
            return false;
        }
        return com.bytedance.sdk.openadsdk.uh.dj.ycx.ycx("sp_multi_native_video_data", "key_video_is_from_detail_page", false) || com.bytedance.sdk.openadsdk.uh.dj.ycx.ycx("sp_multi_native_video_data", "key_video_isfromvideodetailpage", false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void uh() {
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        Handler handler = this.rmf;
        if (handler == null || jElapsedRealtime - this.xz <= 500) {
            return;
        }
        this.xz = jElapsedRealtime;
        handler.sendEmptyMessageDelayed(1, 500L);
    }

    private void wwx() {
        sya syaVar = this.zb;
        if (syaVar == null) {
            htf();
        } else if (syaVar != null && !rmy()) {
            this.zb.dy();
        }
        if (this.zb == null || !this.oby.get()) {
            return;
        }
        this.oby.set(false);
        sya();
        if (!jw()) {
            if (this.zb.ry()) {
                this.zb.ry();
                zb(true);
                return;
            } else {
                fby();
                dc.ycx((View) this.ul, 0);
                return;
            }
        }
        dc.ycx((View) this.ul, 8);
        ImageView imageView = this.jw;
        if (imageView != null) {
            dc.ycx((View) imageView, 8);
        }
        tn tnVar = this.ycx;
        if (tnVar == null || tnVar.ci() == null) {
            return;
        }
        com.bytedance.sdk.openadsdk.core.syc.ycx.zb zbVarLt = tn.lt(this.ycx);
        zbVarLt.zb(this.ycx.m336if());
        zbVarLt.zb(this.pmi.getWidth());
        zbVarLt.sya(this.pmi.getHeight());
        zbVarLt.sya(this.ycx.pks());
        zbVarLt.ycx(0L);
        zbVarLt.ycx(jc());
        this.zb.ycx(zbVarLt);
        this.zb.zb(false);
    }

    private boolean xz() {
        return 5 == pmi.dj().zb(this.ycx.ksy());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ycx(boolean z, int i2) {
        if (this.ycx == null || this.zb == null) {
            return;
        }
        boolean zTru = tru();
        bhi();
        if (zTru && this.zb.ry()) {
            this.zb.ry();
            zb(true);
            lud();
            return;
        }
        if (!z || !this.dv || this.zb.ry() || this.zb.tn()) {
            if (this.zb.ea() == null || !this.zb.ea().lt()) {
                return;
            }
            this.zb.zb();
            ycx(true);
            com.bykv.vk.openvk.ycx.ycx.ycx.dj.sya.InterfaceC0042sya interfaceC0042sya = this.yzp;
            if (interfaceC0042sya != null) {
                interfaceC0042sya.j_();
                return;
            }
            return;
        }
        if (this.zb.ea() == null || !this.zb.ea().ul()) {
            if (this.uh && this.zb.ea() == null) {
                if (!this.oby.get()) {
                    this.oby.set(true);
                }
                this.dc.set(false);
                wwx();
                return;
            }
            return;
        }
        if (this.uh || i2 == 1) {
            sya syaVar = this.zb;
            if (syaVar != null) {
                ycx(syaVar.dv(), "changeVideoStatus");
            }
            if ("ALP-AL00".equals(this.kgy)) {
                this.zb.sya();
            } else {
                if (!jc.zb().dy()) {
                    zTru = true;
                }
                this.zb.ul(zTru);
            }
            ycx(false);
            com.bykv.vk.openvk.ycx.ycx.ycx.dj.sya.InterfaceC0042sya interfaceC0042sya2 = this.yzp;
            if (interfaceC0042sya2 != null) {
                interfaceC0042sya2.k_();
            }
        }
    }

    private RelativeLayout zb(Context context) {
        com.bytedance.sdk.openadsdk.core.lt.ul ulVar = new com.bytedance.sdk.openadsdk.core.lt.ul(context);
        ulVar.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        ulVar.setVisibility(8);
        com.bytedance.sdk.openadsdk.core.lt.dj djVar = new com.bytedance.sdk.openadsdk.core.lt.dj(context);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -1);
        layoutParams.addRule(13);
        djVar.setLayoutParams(layoutParams);
        djVar.setScaleType(ImageView.ScaleType.CENTER_CROP);
        this.fby = djVar;
        com.bytedance.sdk.openadsdk.core.lt.dj djVar2 = new com.bytedance.sdk.openadsdk.core.lt.dj(context);
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams2.addRule(13);
        djVar2.setLayoutParams(layoutParams2);
        djVar2.setVisibility(8);
        djVar2.setBackground(wwx.sya(context, "tt_new_play_video"));
        this.jc = djVar2;
        ulVar.addView(djVar);
        ulVar.addView(djVar2);
        return ulVar;
    }

    public void dj() {
        if (xkz()) {
            return;
        }
        dy();
    }

    public void dy() {
        if (com.bytedance.sdk.component.utils.pmi.sya(pmi.ycx()) != 0 && ry()) {
            if (this.zb.ea() != null) {
                if (this.zb.ea().ul()) {
                    ycx(true, tn.intValue());
                    sya();
                    Handler handler = this.rmf;
                    if (handler != null) {
                        handler.sendEmptyMessageDelayed(1, 500L);
                        return;
                    }
                    return;
                }
                if (this.zb.ea().zb() && !this.syc) {
                    ea();
                    if (this.zb != null) {
                        this.zb.yzp();
                        return;
                    }
                    return;
                }
            }
            if (jw() || this.dc.get()) {
                return;
            }
            this.dc.set(true);
            kgy();
            tn tnVar = this.ycx;
            if (tnVar != null && tnVar.ci() != null) {
                kgy();
                com.bytedance.sdk.openadsdk.core.syc.ycx.zb zbVarLt = tn.lt(this.ycx);
                zbVarLt.zb(this.ycx.m336if());
                zbVarLt.zb(this.pmi.getWidth());
                zbVarLt.sya(this.pmi.getHeight());
                zbVarLt.sya(this.ycx.pks());
                zbVarLt.ycx(this.bhi);
                zbVarLt.ycx(jc());
                this.zb.ycx(zbVarLt);
            }
            Handler handler2 = this.rmf;
            if (handler2 != null) {
                handler2.sendEmptyMessageDelayed(1, 500L);
            }
            ycx(false);
        }
    }

    public void ea() {
        sya syaVar = this.zb;
        if (syaVar != null) {
            lud ludVarOk = syaVar.ok();
            if (ludVarOk != null) {
                ludVarOk.ycx();
            }
            kgy();
        }
    }

    public void fby() {
        View view;
        if (this.wie == null || (view = this.ifb) == null || view.getParent() == null || this.ycx == null || this.ul != null) {
            return;
        }
        ViewParent parent = this.ifb.getParent();
        RelativeLayout relativeLayoutZb = zb(this.wie);
        if (parent != null && (parent instanceof ViewGroup)) {
            ycx(relativeLayoutZb, (ViewGroup) parent, this.ifb);
        }
        this.ul = relativeLayoutZb;
        if (this.ea) {
            dc.ycx((View) this.jc, 0);
        }
        if (this.ycx.ci() != null && this.ycx.ci().jc() != null) {
            com.bytedance.sdk.openadsdk.htf.zb.zb().ycx(this.ycx.ci().jc(), this.ycx.ci().sya(), this.ycx.ci().zb(), this.fby, this.ycx);
        }
        ImageView imageView = this.jc;
        if (imageView != null) {
            imageView.setClickable(true);
            this.jc.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.core.syc.zb.lt.2
                @Override // android.view.View.OnClickListener
                public void onClick(View view2) {
                    lt.this.dj();
                }
            });
        }
    }

    public double getCurrentPlayTime() {
        sya syaVar = this.zb;
        if (syaVar != null) {
            return (syaVar.lt() * 1.0d) / 1000.0d;
        }
        return 0.0d;
    }

    public sya getNativeVideoController() {
        return this.zb;
    }

    public boolean jc() {
        return this.dj;
    }

    public boolean jw() {
        return this.uh;
    }

    public void ok() {
        lud ludVarOk;
        sya syaVar = this.zb;
        if (syaVar == null || (ludVarOk = syaVar.ok()) == null) {
            return;
        }
        ludVarOk.ycx();
        View viewSya = ludVarOk.sya();
        if (viewSya != null) {
            viewSya.setVisibility(8);
            if (viewSya.getParent() != null) {
                ((ViewGroup) viewSya.getParent()).removeView(viewSya);
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        wwx();
        if (this.syc) {
            getViewTreeObserver().addOnScrollChangedListener(this.sz);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        tn();
        if (this.syc) {
            ViewTreeObserver viewTreeObserver = getViewTreeObserver();
            if (viewTreeObserver.isAlive()) {
                viewTreeObserver.removeOnScrollChangedListener(this.sz);
            }
            ViewGroup viewGroup = this.pmi;
            if (viewGroup == null || this.dwi == null) {
                return;
            }
            ViewTreeObserver viewTreeObserver2 = viewGroup.getViewTreeObserver();
            if (viewTreeObserver2.isAlive()) {
                viewTreeObserver2.removeOnGlobalLayoutListener(this.dwi);
                this.dwi = null;
            }
        }
    }

    @Override // android.view.View
    public void onFinishTemporaryDetach() {
        super.onFinishTemporaryDetach();
        wwx();
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        zb zbVar;
        sya syaVar;
        if (!this.htf && (zbVar = this.dy) != null && (syaVar = this.zb) != null) {
            zbVar.ycx(syaVar.ry(), this.zb.jw(), this.zb.xz(), this.zb.lt(), this.uh);
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override // android.view.View
    public void onStartTemporaryDetach() {
        super.onStartTemporaryDetach();
        tn();
    }

    @Override // android.view.View
    public void onWindowFocusChanged(boolean z) {
        sya syaVar;
        sya syaVar2;
        sya syaVar3;
        sya syaVar4;
        if ("open_ad".equals(this.ok)) {
            av();
            return;
        }
        this.dv = z;
        super.onWindowFocusChanged(z);
        com.bytedance.sdk.openadsdk.oty.ycx.sya.ycx(this.ycx, z);
        rmf();
        if (this.syc) {
            if (tru() && (syaVar4 = this.zb) != null && syaVar4.ry()) {
                bhi();
                dc.ycx((View) this.ul, 8);
                zb(true);
                lud();
                return;
            }
            sya();
            if (!rmy() && jw() && (syaVar2 = this.zb) != null && !syaVar2.tn()) {
                if (this.rmf != null) {
                    if (z && (syaVar3 = this.zb) != null && !syaVar3.ry()) {
                        this.rmf.obtainMessage(1).sendToTarget();
                        return;
                    } else {
                        av();
                        ycx(false, wwx.intValue());
                        return;
                    }
                }
                return;
            }
            if (jw()) {
                return;
            }
            if (!z && (syaVar = this.zb) != null && syaVar.ea() != null && this.zb.ea().lt()) {
                av();
                ycx(false, wwx.intValue());
            } else if (z) {
                this.rmf.obtainMessage(1).sendToTarget();
            }
        }
    }

    @Override // android.view.View
    public void onWindowVisibilityChanged(int i2) {
        sya syaVar;
        tn tnVar;
        sya syaVar2;
        sya syaVar3;
        super.onWindowVisibilityChanged(i2);
        rmf();
        if (tru() && (syaVar3 = this.zb) != null && syaVar3.ry()) {
            bhi();
            dc.ycx((View) this.ul, 8);
            zb(true);
            lud();
            return;
        }
        sya();
        if (rmy() || !jw() || (syaVar = this.zb) == null || syaVar.tn() || (tnVar = this.ycx) == null) {
            return;
        }
        if (this.tru && tnVar.ci() != null) {
            com.bytedance.sdk.openadsdk.core.syc.ycx.zb zbVarLt = tn.lt(this.ycx);
            zbVarLt.zb(this.ycx.m336if());
            zbVarLt.zb(this.pmi.getWidth());
            zbVarLt.sya(this.pmi.getHeight());
            zbVarLt.sya(this.ycx.pks());
            zbVarLt.ycx(this.bhi);
            zbVarLt.ycx(jc());
            this.zb.ycx(zbVarLt);
            this.tru = false;
            dc.ycx((View) this.ul, 8);
        }
        if (i2 != 0 || !this.syc || this.rmf == null || (syaVar2 = this.zb) == null || syaVar2.ry()) {
            return;
        }
        this.rmf.obtainMessage(1).sendToTarget();
    }

    public boolean ry() {
        return ifb.ycx(this, 50, com.bytedance.sdk.openadsdk.core.jc.tru.zb(this.ok) ? 1 : 5, false);
    }

    public void setAdCreativeClickListener(ycx ycxVar) {
        sya syaVar = this.zb;
        if (syaVar != null) {
            syaVar.ycx(ycxVar);
        }
    }

    public void setControllerStatusCallBack(zb zbVar) {
        this.dy = zbVar;
    }

    public void setIsAutoPlay(boolean z) {
        if (this.rmy) {
            return;
        }
        int iZb = pmi.dj().zb(this.ycx.ksy());
        if (z && iZb != 4 && (!com.bytedance.sdk.component.utils.pmi.lud(this.wie) ? !(!com.bytedance.sdk.component.utils.pmi.lt(this.wie) ? com.bytedance.sdk.component.utils.pmi.dj(this.wie) : aeu() || xz()) : !aeu())) {
            z = false;
        }
        this.uh = z;
        sya syaVar = this.zb;
        if (syaVar != null) {
            syaVar.dj(z);
        }
        if (this.uh) {
            dc.ycx((View) this.ul, 8);
        } else {
            fby();
            RelativeLayout relativeLayout = this.ul;
            if (relativeLayout != null) {
                dc.ycx((View) relativeLayout, 0);
                tn tnVar = this.ycx;
                if (tnVar != null && tnVar.ci() != null) {
                    com.bytedance.sdk.openadsdk.htf.zb.zb().ycx(this.ycx.ci().jc(), this.ycx.ci().sya(), this.ycx.ci().zb(), this.fby, this.ycx);
                }
            }
        }
        this.rmy = true;
    }

    public void setNeedNativeVideoPlayBtnVisible(boolean z) {
        this.ea = z;
    }

    public void setNeedSelfManagerVideo(boolean z) {
        this.syc = z;
    }

    public void setVideoAdClickListenerTTNativeAd(PAGNativeAd pAGNativeAd) {
        sya syaVar = this.zb;
        if (syaVar != null) {
            syaVar.ycx(pAGNativeAd);
        }
    }

    public void setVideoAdInteractionListener(com.bykv.vk.openvk.ycx.ycx.ycx.dj.sya.InterfaceC0042sya interfaceC0042sya) {
        this.yzp = interfaceC0042sya;
    }

    public void setVideoAdLoadListener(com.bykv.vk.openvk.ycx.ycx.ycx.dj.sya.dj djVar) {
        sya syaVar = this.zb;
        if (syaVar != null) {
            syaVar.ycx(djVar);
        }
    }

    public void setVideoCacheUrl(String str) {
        this.thx = str;
    }

    public void setVideoPlayCallback(com.bytedance.sdk.openadsdk.core.syc.zb.zb zbVar) {
        sya syaVar = this.zb;
        if (syaVar != null) {
            syaVar.ycx(zbVar);
        }
    }

    @Override // android.view.View
    public void setVisibility(int i2) {
        super.setVisibility(i2);
        if (i2 == 4 || i2 == 8) {
            dv();
        }
    }

    public void sya() {
        tn tnVar = this.ycx;
        if (tnVar == null) {
            return;
        }
        int iKsy = tnVar.ksy();
        int iZb = pmi.dj().zb(iKsy);
        int iSya = com.bytedance.sdk.component.utils.pmi.sya(pmi.ycx());
        if (iZb == 1) {
            this.uh = oby.dj(iSya);
        } else if (iZb == 2) {
            this.uh = oby.lud(iSya) || oby.dj(iSya) || oby.lt(iSya);
        } else if (iZb == 3) {
            this.uh = false;
        } else if (iZb == 4) {
            this.xkz = true;
        } else if (iZb == 5) {
            this.uh = oby.dj(iSya) || oby.lt(iSya);
        }
        if (this.htf) {
            this.dj = false;
        } else if (!this.lud || !com.bytedance.sdk.openadsdk.core.jc.tru.zb(this.ok)) {
            this.dj = pmi.dj().sya(String.valueOf(iKsy));
        }
        if ("open_ad".equals(this.ok)) {
            this.uh = true;
            this.dj = true;
        }
        if (com.bytedance.sdk.openadsdk.core.jc.tru.zb(this.ok)) {
            this.dj = true;
        }
        sya syaVar = this.zb;
        if (syaVar != null) {
            syaVar.dj(this.uh);
        }
        this.lud = true;
    }

    public void syc() {
        if (getNativeVideoController() == null || getNativeVideoController() == null) {
            return;
        }
        sya nativeVideoController = getNativeVideoController();
        nativeVideoController.ycx(nativeVideoController.ok(), this);
    }

    @Override // com.bytedance.sdk.openadsdk.core.syc.zb.sya.ycx
    public void ul() {
        com.bykv.vk.openvk.ycx.ycx.ycx.dj.sya.InterfaceC0042sya interfaceC0042sya = this.yzp;
        if (interfaceC0042sya != null) {
            interfaceC0042sya.i_();
        }
    }

    public void wie() {
        com.bytedance.sdk.openadsdk.core.model.dj djVarQye;
        com.bytedance.sdk.openadsdk.core.xkz.dj djVarYcx;
        tn tnVar = this.ycx;
        if (tnVar == null || (djVarQye = tnVar.qye()) == null || (djVarYcx = djVarQye.ycx()) == null) {
            return;
        }
        djVarYcx.lud(this.bhi);
    }

    public boolean xkz() {
        if (com.bytedance.sdk.component.utils.pmi.sya(pmi.ycx()) == 0 || this.zb.ea() == null || !this.zb.ea().lt()) {
            return false;
        }
        ycx(false, wwx.intValue());
        Handler handler = this.rmf;
        if (handler != null) {
            handler.removeMessages(1);
        }
        return true;
    }

    @Override // com.bykv.vk.openvk.ycx.ycx.ycx.dj.sya.ycx
    public void zb(long j, int i2) {
    }

    @Override // com.bykv.vk.openvk.ycx.ycx.ycx.dj.sya.ycx
    public void zb() {
    }

    public void zb(boolean z) {
        sya syaVar = this.zb;
        if (syaVar != null) {
            syaVar.zb(z);
            lud ludVarOk = this.zb.ok();
            if (ludVarOk != null) {
                ludVarOk.zb();
                View viewSya = ludVarOk.sya();
                if (viewSya != null) {
                    if (viewSya.getParent() != null) {
                        ((ViewGroup) viewSya.getParent()).removeView(viewSya);
                    }
                    viewSya.setVisibility(0);
                    addView(viewSya);
                    ludVarOk.ycx(this.ycx, new WeakReference<>(this.wie), false);
                }
            }
        }
    }

    public lt(@NonNull Context context, @NonNull tn tnVar, String str, boolean z, boolean z2, ul ulVar) {
        this(context, tnVar, false, str, z, z2, ulVar);
    }

    public lt(@NonNull Context context, @NonNull tn tnVar, ul ulVar) {
        this(context, tnVar, false, ulVar);
    }

    public lt(@NonNull Context context, @NonNull tn tnVar, boolean z, ul ulVar) {
        this(context, tnVar, z, "embeded_ad", false, false, ulVar);
    }

    @Override // com.bykv.vk.openvk.ycx.ycx.ycx.dj.sya.ycx
    public void ycx(long j, int i2) {
        com.bykv.vk.openvk.ycx.ycx.ycx.dj.sya.InterfaceC0042sya interfaceC0042sya = this.yzp;
        if (interfaceC0042sya != null) {
            interfaceC0042sya.l_();
        }
    }

    @Override // com.bykv.vk.openvk.ycx.ycx.ycx.dj.sya.ycx
    public void ycx(long j, long j2) {
        com.bykv.vk.openvk.ycx.ycx.ycx.dj.sya.InterfaceC0042sya interfaceC0042sya = this.yzp;
        if (interfaceC0042sya != null) {
            interfaceC0042sya.ycx(j, j2);
        }
    }

    private View ycx(Context context) {
        FrameLayout frameLayout = new FrameLayout(context);
        new FrameLayout.LayoutParams(-1, -1).gravity = 17;
        frameLayout.setVisibility(8);
        this.pmi = frameLayout;
        FrameLayout frameLayout2 = new FrameLayout(context);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
        layoutParams.gravity = 17;
        frameLayout2.setLayoutParams(layoutParams);
        frameLayout.addView(frameLayout2);
        this.sya = frameLayout2;
        View view = new View(context);
        view.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        frameLayout.addView(view);
        this.ifb = view;
        return frameLayout;
    }

    private void ycx(View view, ViewGroup viewGroup, View view2) {
        int iIndexOfChild = viewGroup.indexOfChild(view2);
        viewGroup.removeViewInLayout(view2);
        ViewGroup.LayoutParams layoutParams = view2.getLayoutParams();
        if (layoutParams != null) {
            viewGroup.addView(view, iIndexOfChild, layoutParams);
        } else {
            viewGroup.addView(view, iIndexOfChild);
        }
    }

    public boolean ycx(long j, boolean z, boolean z2) {
        boolean zYcx = false;
        this.pmi.setVisibility(0);
        this.bhi = j;
        if (!rmy()) {
            return true;
        }
        this.zb.ycx(false);
        tn tnVar = this.ycx;
        if (tnVar != null && tnVar.ci() != null) {
            com.bytedance.sdk.openadsdk.core.syc.ycx.zb zbVarLt = tn.lt(this.ycx);
            zbVarLt.zb(this.ycx.m336if());
            zbVarLt.zb(this.pmi.getWidth());
            zbVarLt.sya(this.pmi.getHeight());
            zbVarLt.sya(this.ycx.pks());
            zbVarLt.ycx(j);
            zbVarLt.ycx(jc());
            sya syaVar = this.zb;
            if (z2) {
                syaVar.zb(zbVarLt);
                return true;
            }
            zYcx = syaVar.ycx(zbVarLt);
        }
        if (((j > 0 && !z && !z2) || (j > 0 && z)) && this.zb != null) {
            com.bytedance.sdk.openadsdk.dj.lud.zb.syc.ycx ycxVar = new com.bytedance.sdk.openadsdk.dj.lud.zb.syc.ycx();
            ycxVar.zb(this.zb.lt());
            ycxVar.dj(this.zb.jw());
            ycxVar.sya(this.zb.ul());
            com.bytedance.sdk.openadsdk.dj.lud.ycx.ycx.zb(this.zb.ok(), ycxVar);
        }
        return zYcx;
    }

    @Override // com.bytedance.sdk.component.utils.tru.ycx
    public void ycx(Message message) {
        if (message.what == 1) {
            oty();
        }
    }

    @Override // com.bykv.vk.openvk.ycx.ycx.ycx.dj.sya.ycx
    public void ycx() {
    }

    public void ycx(boolean z, String str) {
        if (com.bytedance.sdk.openadsdk.core.jc.tru.zb(this.ok)) {
            z = true;
        }
        this.dj = z;
        sya syaVar = this.zb;
        if (syaVar != null) {
            syaVar.ycx(z, str);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.syc.zb.sya.ycx
    public void ycx(int i2) {
        sya();
    }

    public void ycx(boolean z) {
        if (this.jw == null) {
            ImageView imageView = new ImageView(getContext());
            this.jw = imageView;
            imageView.setImageResource(wwx.dj(pmi.ycx(), "tt_new_play_video"));
            this.jw.setScaleType(ImageView.ScaleType.FIT_XY);
            int iZb = dc.zb(getContext(), this.ry);
            int iZb2 = dc.zb(getContext(), 10.0f);
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(iZb, iZb);
            layoutParams.gravity = 17;
            layoutParams.rightMargin = iZb2;
            layoutParams.bottomMargin = iZb2;
            this.pmi.addView(this.jw, layoutParams);
            this.jw.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.core.syc.zb.lt.5
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    lt.this.dy();
                }
            });
        }
        ImageView imageView2 = this.jw;
        if (z) {
            imageView2.setVisibility(0);
        } else {
            imageView2.setVisibility(8);
        }
    }

    public com.bytedance.sdk.openadsdk.core.xkz.lt ycx(List<Pair<View, FriendlyObstructionPurpose>> list) {
        if (this.zb != null) {
            return this.zb.ycx(this, list);
        }
        return null;
    }
}
