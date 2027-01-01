package com.bytedance.sdk.openadsdk.core.syc.dj;

import android.content.Context;
import android.text.TextUtils;
import android.view.SurfaceView;
import android.view.TextureView;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import androidx.annotation.NonNull;
import com.bytedance.sdk.component.utils.htf;
import com.bytedance.sdk.component.utils.jw;
import com.bytedance.sdk.openadsdk.component.reward.view.fby;
import com.bytedance.sdk.openadsdk.core.jc;
import com.bytedance.sdk.openadsdk.core.model.tn;
import com.bytedance.sdk.openadsdk.core.pmi;
import com.bytedance.sdk.openadsdk.core.syc.zb.lud;
import com.bytedance.sdk.openadsdk.core.xkz.lt;
import com.bytedance.sdk.openadsdk.dj.ul;
import com.bytedance.sdk.openadsdk.syc.dj;
import com.bytedance.sdk.openadsdk.utils.dc;
import com.bytedance.sdk.openadsdk.utils.sz;
import com.bytedance.sdk.openadsdk.utils.wie;
import com.iab.omid.library.bytedance2.adsession.FriendlyObstructionPurpose;
import java.util.ArrayList;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicBoolean;
import org.apache.http.HttpHost;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public class ycx extends com.bytedance.sdk.openadsdk.core.syc.ycx.ycx {
    private InterfaceC0119ycx bba;
    private long dc;
    final sya.zb dwi;
    protected long ifb;
    private long nji;
    private final ul oby;
    private boolean rl;
    private boolean sz;
    private final AtomicBoolean xym;
    private final int yi;
    protected boolean yzp;
    private final Runnable zr;

    /* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.core.syc.dj.ycx$ycx, reason: collision with other inner class name */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public interface InterfaceC0119ycx {
        void ycx(int i2);
    }

    public ycx(Context context, ViewGroup viewGroup, tn tnVar, ul ulVar) {
        super(context, tnVar, viewGroup);
        this.nji = 0L;
        this.dc = 0L;
        this.sz = false;
        this.ifb = 0L;
        this.yzp = false;
        this.xym = new AtomicBoolean(false);
        this.dwi = new AnonymousClass1();
        this.zr = new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.syc.dj.ycx.3
            @Override // java.lang.Runnable
            public void run() {
                if (((com.bytedance.sdk.openadsdk.core.syc.ycx.ycx) ycx.this).tru != null) {
                    ycx.this.dy();
                    ((com.bytedance.sdk.openadsdk.core.syc.ycx.ycx) ycx.this).tru.ycx();
                }
            }
        };
        this.oby = ulVar;
        this.yi = tnVar.ksy();
        if (tnVar.cd() && this.oty != null) {
            if (this.bhi == null) {
                this.bhi = lt.ycx();
            }
            this.bhi.ycx(this.oty, tnVar);
        }
        lud ludVar = new lud(context.getApplicationContext(), new dj(context), true, 17, this.fby, this);
        this.ul = ludVar;
        ludVar.ycx(this);
    }

    private void dc() {
        this.lt.sya(aeu());
        this.lt.ycx(this.tn);
        this.nji = System.currentTimeMillis();
        this.ul.sya(8);
        this.ul.sya(0);
        ycx(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.syc.dj.ycx.2
            @Override // java.lang.Runnable
            public void run() {
                if (((com.bytedance.sdk.openadsdk.core.syc.ycx.ycx) ycx.this).lt == null) {
                    return;
                }
                ycx.this.nji = System.currentTimeMillis();
                ((com.bytedance.sdk.openadsdk.core.syc.ycx.ycx) ycx.this).ul.dj(0);
                ((com.bytedance.sdk.openadsdk.core.syc.ycx.ycx) ycx.this).lt.ycx(true, ((com.bytedance.sdk.openadsdk.core.syc.ycx.ycx) ycx.this).jw, ((com.bytedance.sdk.openadsdk.core.syc.ycx.ycx) ycx.this).dy);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void nji() {
        zb(this.oby);
        this.tn.lud = this.lt.thx();
        rmf();
        this.htf.set(false);
        this.xym.set(false);
        ycx(this.oby);
    }

    private boolean rl() {
        boolean zYcx = com.bytedance.sdk.openadsdk.core.ry.lt.ycx(this.fby.tx());
        tn tnVar = this.fby;
        return yzp() == null || this.lt == null || (!zYcx ? tnVar.jp() != null : tnVar.nc() != null) || this.fby.zk() == 1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void sz() {
        int iZr;
        int i2 = this.tn.lt;
        if (i2 == 2 || i2 == 1) {
            iZr = pmi.dj().zr() * 1000;
        } else {
            iZr = i2 == 4 ? pmi.dj().jc(String.valueOf(this.yi)) : 5000;
        }
        this.sya.removeCallbacks(this.zr);
        this.sya.postDelayed(this.zr, iZr);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean xym() {
        return this.fby.oq() == 100.0f;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void yi() {
        if (this.ul == null) {
            return;
        }
        this.sya.removeCallbacks(this.zr);
        this.ul.zb();
        this.dc = System.currentTimeMillis() - this.nji;
        if (!this.sz) {
            this.sz = true;
            long j = this.rmy;
            zb(j, j);
            long j2 = this.rmy;
            this.jw = j2;
            this.jc = j2;
            zb(this.oby);
        }
        com.bykv.vk.openvk.ycx.ycx.ycx.dj.sya.ycx ycxVar = this.tru;
        if (ycxVar != null) {
            ycxVar.ycx(this.dc, com.bykv.vk.openvk.ycx.ycx.zb.dj.ycx.ycx(this.jw, this.rmy));
        }
        this.xkz = true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:36:0x007b  */
    public void zb(float f, float f2) {
        ycx ycxVar;
        float f3;
        float f4;
        float f5;
        float f6;
        try {
            Objects.toString(this.fby.qn());
            if (rl()) {
                return;
            }
            int[] iArrSya = dc.sya(pmi.ycx());
            boolean z = false;
            boolean z2 = this.fby.pvm() == 1;
            float f7 = iArrSya[0];
            float f8 = iArrSya[1];
            try {
                if (!z2) {
                    ycxVar = this;
                    f3 = f;
                    f4 = f2;
                    if (f3 < f4) {
                        ycxVar.ycx(f7, f8, f3, f4, false);
                        return;
                    }
                } else if (f > f2) {
                    ycx(f7, f8, f, f2, true);
                    return;
                } else {
                    ycxVar = this;
                    f3 = f;
                    f4 = f2;
                }
                float f9 = f3 / f4;
                float f10 = f7 / f8;
                if (z2) {
                    if (f10 >= 0.5625f || f9 != 0.5625f) {
                        f6 = f3;
                        f5 = f4;
                    } else {
                        f6 = (f8 * 9.0f) / 16.0f;
                        z = true;
                        f5 = f8;
                    }
                } else if (f10 <= 1.7777778f || f9 != 1.7777778f) {
                    f6 = f3;
                    f5 = f4;
                } else {
                    f5 = (f7 * 9.0f) / 16.0f;
                    z = true;
                    f6 = f7;
                }
                if (z) {
                    f7 = f6;
                    f8 = f5;
                }
                int i2 = (int) f7;
                int i3 = (int) f8;
                RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(i2, i3);
                layoutParams.addRule(13);
                if (ycxVar.yzp() != null) {
                    if (ycxVar.yzp() instanceof TextureView) {
                        ((TextureView) ycxVar.yzp()).setLayoutParams(layoutParams);
                    } else if (ycxVar.yzp() instanceof SurfaceView) {
                        ((SurfaceView) ycxVar.yzp()).setLayoutParams(layoutParams);
                    }
                    ViewGroup.LayoutParams layoutParams2 = ycxVar.oty.getLayoutParams();
                    if (layoutParams2 != null) {
                        layoutParams2.height = i3;
                        layoutParams2.width = i2;
                        ycxVar.oty.setLayoutParams(layoutParams2);
                        return;
                    }
                    return;
                }
                return;
            } catch (Throwable th) {
                th = th;
            }
        } catch (Throwable th2) {
            th = th2;
        }
        Throwable th3 = th;
        com.bytedance.sdk.openadsdk.oty.sya.ycx(th3, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48esi0V+CSRBrMn1YVd1k+IB6ksXuE=", "ee8+kDW1bcKPadhTmAOvJFfrPw==", "Ves6tgu9Z8CFfN5ZiR6TIUHr", 877);
        htf.ycx(this.ycx, "changeSize error", th3);
    }

    @Override // com.bykv.vk.openvk.ycx.ycx.ycx.dj.sya
    public void dj() {
        sya syaVar = this.lt;
        if (syaVar == null) {
            return;
        }
        syaVar.ok();
        this.lt = null;
        lud ludVar = this.ul;
        if (ludVar != null) {
            ludVar.jw();
        }
        this.sya.removeCallbacks(this.zr);
        this.sya.removeCallbacksAndMessages(null);
        lt ltVar = this.bhi;
        if (ltVar != null) {
            ltVar.dj();
        }
        com.bytedance.sdk.openadsdk.dj.lud.ycx.ycx.ycx(this.fby, this.rmf.get(), this.nji);
    }

    public void dwi() {
        lt ltVar = this.bhi;
        if (ltVar != null) {
            ltVar.ycx(2);
        }
    }

    public void ifb() {
        com.bytedance.sdk.openadsdk.core.xkz.dj djVarYcx;
        if (this.sz || !this.htf.get()) {
            return;
        }
        bhi();
        com.bytedance.sdk.openadsdk.core.model.dj djVarQye = this.fby.qye();
        if (djVarQye == null || (djVarYcx = djVarQye.ycx()) == null) {
            return;
        }
        djVarYcx.sya(lt());
    }

    public void kgy() {
        this.dwi.ycx((com.bykv.vk.openvk.ycx.ycx.ycx.ycx) null, 0, 0);
    }

    public void oby() {
        lt ltVar = this.bhi;
        if (ltVar != null) {
            ltVar.ycx(13);
        }
    }

    @Override // com.bykv.vk.openvk.ycx.ycx.ycx.dj.sya
    public void sya() {
        com.bytedance.sdk.openadsdk.core.xkz.dj djVarYcx;
        lud ludVar = this.ul;
        if (ludVar != null) {
            ludVar.ycx();
            this.ul.syc();
            this.ul.pmi();
        }
        sya syaVar = this.lt;
        if (syaVar != null) {
            if (!syaVar.ul()) {
                this.lt.ycx(false, this.jw, this.dy);
            } else if (!this.ry) {
                zb(this.kgy);
            } else if (jc.wwx()) {
                this.lt.zb(3);
                sya syaVar2 = this.lt;
                syaVar2.ycx(false, syaVar2.pmi(), this.dy);
            } else {
                htf();
            }
        }
        if (this.sz || !this.htf.get()) {
            return;
        }
        bhi();
        com.bytedance.sdk.openadsdk.core.model.dj djVarQye = this.fby.qye();
        if (djVarQye == null || (djVarYcx = djVarQye.ycx()) == null) {
            return;
        }
        djVarYcx.sya(lt());
    }

    @Override // com.bytedance.sdk.openadsdk.core.syc.ycx.ycx, com.bykv.vk.openvk.ycx.ycx.ycx.dj.sya
    public boolean ycx(@NonNull com.bykv.vk.openvk.ycx.ycx.ycx.sya.sya syaVar) {
        super.ycx(syaVar);
        if (this.lt != null) {
            return false;
        }
        syaVar.dy();
        if (TextUtils.isEmpty(syaVar.dy())) {
            return false;
        }
        syaVar.zb(com.bytedance.sdk.openadsdk.dv.lud.ycx("player_force_raw_url", 0) == 1);
        zb(syaVar);
        syaVar.dj(1);
        this.yzp = !syaVar.dy().startsWith(HttpHost.DEFAULT_SCHEME_NAME);
        if (this.bhi != null) {
            int i2 = this.tn.lt;
            tn tnVar = this.fby;
            int iJxj = i2 == 1 ? tnVar.jxj() : tnVar.jvd();
            if (this.oty != null) {
                try {
                    int iTz = this.fby.tz();
                    if (iTz == 7 || iTz == 8) {
                        View viewYcx = sz.ycx(this.oty, (Class<? extends View>) fby.class);
                        if (viewYcx != null) {
                            View viewFindViewById = viewYcx.findViewById(wie.xkz);
                            View viewFindViewById2 = viewYcx.findViewById(wie.msc);
                            View viewFindViewById3 = viewYcx.findViewById(wie.qu);
                            lt ltVar = this.bhi;
                            FriendlyObstructionPurpose friendlyObstructionPurpose = FriendlyObstructionPurpose.OTHER;
                            ltVar.ycx(viewFindViewById2, friendlyObstructionPurpose);
                            this.bhi.ycx(viewFindViewById, friendlyObstructionPurpose);
                            this.bhi.ycx(viewFindViewById3, friendlyObstructionPurpose);
                            if (this.rl) {
                                View viewYcx2 = sz.ycx(this.oty, (Class<? extends View>) com.bytedance.sdk.openadsdk.core.ry.zb.ul.ycx.class);
                                if (viewYcx2 instanceof com.bytedance.sdk.openadsdk.core.ry.zb.ul.ycx) {
                                    this.bhi.ycx(((com.bytedance.sdk.openadsdk.core.ry.zb.ul.ycx) viewYcx2).getMarkView(), friendlyObstructionPurpose);
                                }
                            }
                        }
                        ArrayList<View> arrayListYcx = sz.ycx(this.oty, 1);
                        int size = arrayListYcx.size();
                        int i3 = 0;
                        while (i3 < size) {
                            View view = arrayListYcx.get(i3);
                            i3++;
                            this.bhi.ycx(view, FriendlyObstructionPurpose.OTHER);
                        }
                    } else if (iTz == 3) {
                        ArrayList<View> arrayListYcx2 = sz.ycx(this.oty, 2);
                        int size2 = arrayListYcx2.size();
                        int i4 = 0;
                        while (i4 < size2) {
                            View view2 = arrayListYcx2.get(i4);
                            i4++;
                            this.bhi.ycx(view2, FriendlyObstructionPurpose.OTHER);
                        }
                    }
                } catch (Throwable th) {
                    com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48esi0V+CSRBrMn1YVd1k+IB6ksXuE=", "ee8+kDW1bcKPadhTmAOvJFfrPw==", "S+IsjDW1bcKPf8VR", 539);
                }
            }
            this.bhi.ycx(iJxj > 0, iJxj / 1000.0f);
        }
        rmf();
        if (syaVar.jc() > 0) {
            long jJc = syaVar.jc();
            this.jw = jJc;
            this.jc = Math.max(this.jc, jJc);
        }
        if (this.jw == this.rmy) {
            this.jw = 0L;
        }
        lud ludVar = this.ul;
        if (ludVar != null) {
            ludVar.ycx();
            this.ul.ul();
            this.ul.sya(syaVar.fby(), syaVar.jw());
            this.ul.sya(this.oty);
        }
        sya syaVar2 = new sya();
        this.lt = syaVar2;
        syaVar2.ycx(this.dwi);
        pmi();
        this.dc = 0L;
        dc();
        return true;
    }

    public com.bykv.vk.openvk.ycx.ycx.ycx.lt.zb yzp() {
        lud ludVar = this.ul;
        if (ludVar != null) {
            return ludVar.ry();
        }
        return null;
    }

    public void dy() {
    }

    public void lt(boolean z) {
        this.rl = z;
    }

    @Override // com.bytedance.sdk.openadsdk.core.syc.ycx.ycx
    public boolean oty() {
        return true;
    }

    @Override // com.bykv.vk.openvk.ycx.ycx.ycx.dj.sya
    public void lud() {
        dj();
    }

    /* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.core.syc.dj.ycx$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public class AnonymousClass1 implements sya.zb {
        private boolean zb = true;

        public AnonymousClass1() {
        }

        @Override // com.bykv.vk.openvk.ycx.ycx.ycx.ycx.InterfaceC0044ycx
        public void dj(com.bykv.vk.openvk.ycx.ycx.ycx.ycx ycxVar) {
            com.bytedance.sdk.openadsdk.core.xkz.dj djVarYcx;
            com.bytedance.sdk.openadsdk.core.model.dj djVarQye = ((com.bytedance.sdk.openadsdk.core.syc.ycx.ycx) ycx.this).fby.qye();
            if (djVarQye != null && (djVarYcx = djVarQye.ycx()) != null) {
                djVarYcx.zb(((com.bytedance.sdk.openadsdk.core.syc.ycx.ycx) ycx.this).jw);
            }
            com.bytedance.sdk.openadsdk.oty.zb.lud.ycx(((com.bytedance.sdk.openadsdk.core.syc.ycx.ycx) ycx.this).fby, 3);
            if (((com.bytedance.sdk.openadsdk.core.syc.ycx.ycx) ycx.this).bhi != null) {
                ((com.bytedance.sdk.openadsdk.core.syc.ycx.ycx) ycx.this).bhi.ycx(0);
            }
            if (ycx.this.bba != null) {
                ycx.this.bba.ycx(2);
            }
        }

        @Override // com.bykv.vk.openvk.ycx.ycx.ycx.ycx.InterfaceC0044ycx
        public void lud(com.bykv.vk.openvk.ycx.ycx.ycx.ycx ycxVar) {
            com.bytedance.sdk.openadsdk.oty.zb.lud.ycx(((com.bytedance.sdk.openadsdk.core.syc.ycx.ycx) ycx.this).fby, 0);
            if (((com.bytedance.sdk.openadsdk.core.syc.ycx.ycx) ycx.this).bhi != null) {
                ((com.bytedance.sdk.openadsdk.core.syc.ycx.ycx) ycx.this).bhi.ycx(1);
            }
            if (ycx.this.bba != null) {
                ycx.this.bba.ycx(1);
            }
        }

        @Override // com.bykv.vk.openvk.ycx.ycx.ycx.ycx.InterfaceC0044ycx
        public void sya(com.bykv.vk.openvk.ycx.ycx.ycx.ycx ycxVar) {
            String unused = ((com.bytedance.sdk.openadsdk.core.syc.ycx.ycx) ycx.this).ycx;
        }

        @Override // com.bykv.vk.openvk.ycx.ycx.ycx.ycx.InterfaceC0044ycx
        public void ycx(com.bykv.vk.openvk.ycx.ycx.ycx.ycx ycxVar, long j) {
            String unused = ((com.bytedance.sdk.openadsdk.core.syc.ycx.ycx) ycx.this).ycx;
            ((com.bytedance.sdk.openadsdk.core.syc.ycx.ycx) ycx.this).dv = false;
            ((com.bytedance.sdk.openadsdk.core.syc.ycx.ycx) ycx.this).sya.removeCallbacks(ycx.this.zr);
            ((com.bytedance.sdk.openadsdk.core.syc.ycx.ycx) ycx.this).sya.post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.syc.dj.ycx.1.2
                @Override // java.lang.Runnable
                public void run() {
                    if (((com.bytedance.sdk.openadsdk.core.syc.ycx.ycx) ycx.this).ul != null) {
                        ((com.bytedance.sdk.openadsdk.core.syc.ycx.ycx) ycx.this).ul.zb();
                    }
                }
            });
            if (!((com.bytedance.sdk.openadsdk.core.syc.ycx.ycx) ycx.this).htf.get()) {
                ycx ycxVar2 = ycx.this;
                ycxVar2.ifb = j;
                ycxVar2.ycx(ycxVar2.oby);
                ycx.this.rmy();
            }
            if (((com.bytedance.sdk.openadsdk.core.syc.ycx.ycx) ycx.this).bhi != null) {
                ((com.bytedance.sdk.openadsdk.core.syc.ycx.ycx) ycx.this).bhi.sya();
            }
            com.bytedance.sdk.openadsdk.oty.zb.lud.ycx(((com.bytedance.sdk.openadsdk.core.syc.ycx.ycx) ycx.this).fby, 0);
            if (ycx.this.bba != null) {
                ycx.this.bba.ycx(1);
            }
            if (((com.bytedance.sdk.openadsdk.core.syc.ycx.ycx) ycx.this).tru != null) {
                ((com.bytedance.sdk.openadsdk.core.syc.ycx.ycx) ycx.this).tru.zb();
            }
        }

        @Override // com.bykv.vk.openvk.ycx.ycx.ycx.ycx.InterfaceC0044ycx
        public void zb(com.bykv.vk.openvk.ycx.ycx.ycx.ycx ycxVar) {
            String unused = ((com.bytedance.sdk.openadsdk.core.syc.ycx.ycx) ycx.this).ycx;
            ((com.bytedance.sdk.openadsdk.core.syc.ycx.ycx) ycx.this).sya.removeCallbacks(ycx.this.zr);
            ((com.bytedance.sdk.openadsdk.core.syc.ycx.ycx) ycx.this).sya.post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.syc.dj.ycx.1.3
                @Override // java.lang.Runnable
                public void run() {
                    if (((com.bytedance.sdk.openadsdk.core.syc.ycx.ycx) ycx.this).ul != null) {
                        ((com.bytedance.sdk.openadsdk.core.syc.ycx.ycx) ycx.this).ul.zb();
                    }
                }
            });
        }

        @Override // com.bykv.vk.openvk.ycx.ycx.ycx.ycx.InterfaceC0044ycx
        public void zb(com.bykv.vk.openvk.ycx.ycx.ycx.ycx ycxVar, int i2) {
        }

        @Override // com.bykv.vk.openvk.ycx.ycx.ycx.ycx.InterfaceC0044ycx
        public void ycx(com.bykv.vk.openvk.ycx.ycx.ycx.ycx ycxVar) {
            com.bytedance.sdk.openadsdk.core.xkz.dj djVarYcx;
            if (ycx.this.xym.compareAndSet(false, true)) {
                String unused = ((com.bytedance.sdk.openadsdk.core.syc.ycx.ycx) ycx.this).ycx;
                ((com.bytedance.sdk.openadsdk.core.syc.ycx.ycx) ycx.this).sya.post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.syc.dj.ycx.1.1
                    @Override // java.lang.Runnable
                    public void run() {
                        if (((com.bytedance.sdk.openadsdk.core.syc.ycx.ycx) ycx.this).bhi != null) {
                            try {
                                ((com.bytedance.sdk.openadsdk.core.syc.ycx.ycx) ycx.this).bhi.ycx(9);
                            } catch (Exception e) {
                                com.bytedance.sdk.openadsdk.oty.sya.ycx(e, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48esi0V+CSRBrMn1YVd1k+IB6ksXuE=", "ee8+kDW1bcKPadhTmAOvJFfrP9FS+Dg=", "Sfsj", 96);
                            }
                        }
                        ycx.this.yi();
                    }
                });
                com.bytedance.sdk.openadsdk.core.model.dj djVarQye = ((com.bytedance.sdk.openadsdk.core.syc.ycx.ycx) ycx.this).fby.qye();
                if (djVarQye != null && (djVarYcx = djVarQye.ycx()) != null) {
                    long jLt = ycx.this.lt();
                    djVarYcx.dj(jLt);
                    djVarYcx.lud(jLt);
                }
                com.bytedance.sdk.openadsdk.oty.zb.lud.ycx(((com.bytedance.sdk.openadsdk.core.syc.ycx.ycx) ycx.this).fby, 5);
                com.bytedance.sdk.openadsdk.oty.ycx.sya.ycx(((com.bytedance.sdk.openadsdk.core.syc.ycx.ycx) ycx.this).fby, 5);
                if (ycx.this.bba != null) {
                    ycx.this.bba.ycx(3);
                }
            }
        }

        @Override // com.bykv.vk.openvk.ycx.ycx.ycx.ycx.InterfaceC0044ycx
        public void ycx(com.bykv.vk.openvk.ycx.ycx.ycx.ycx ycxVar, com.bykv.vk.openvk.ycx.ycx.ycx.sya.ycx ycxVar2) {
            com.bytedance.sdk.openadsdk.core.xkz.dj djVarYcx;
            String unused = ((com.bytedance.sdk.openadsdk.core.syc.ycx.ycx) ycx.this).ycx;
            ycxVar2.ycx();
            ycxVar2.zb();
            ycxVar2.sya();
            ((com.bytedance.sdk.openadsdk.core.syc.ycx.ycx) ycx.this).sya.removeCallbacks(ycx.this.zr);
            ((com.bytedance.sdk.openadsdk.core.syc.ycx.ycx) ycx.this).sya.post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.syc.dj.ycx.1.4
                @Override // java.lang.Runnable
                public void run() {
                    if (((com.bytedance.sdk.openadsdk.core.syc.ycx.ycx) ycx.this).ul != null) {
                        ((com.bytedance.sdk.openadsdk.core.syc.ycx.ycx) ycx.this).ul.zb();
                    }
                    if (((com.bytedance.sdk.openadsdk.core.syc.ycx.ycx) ycx.this).tru != null) {
                        ((com.bytedance.sdk.openadsdk.core.syc.ycx.ycx) ycx.this).tru.zb(ycx.this.dc, com.bykv.vk.openvk.ycx.ycx.zb.dj.ycx.ycx(((com.bytedance.sdk.openadsdk.core.syc.ycx.ycx) ycx.this).jw, ((com.bytedance.sdk.openadsdk.core.syc.ycx.ycx) ycx.this).rmy));
                    }
                }
            });
            ycx.this.ycx(ycxVar2);
            com.bytedance.sdk.openadsdk.oty.zb.lud.ycx(((com.bytedance.sdk.openadsdk.core.syc.ycx.ycx) ycx.this).fby, 6);
            com.bytedance.sdk.openadsdk.oty.ycx.sya.zb(((com.bytedance.sdk.openadsdk.core.syc.ycx.ycx) ycx.this).fby);
            if (((com.bytedance.sdk.openadsdk.core.syc.ycx.ycx) ycx.this).bhi != null) {
                ((com.bytedance.sdk.openadsdk.core.syc.ycx.ycx) ycx.this).bhi.ycx(14);
            }
            if (ycx.this.bba != null) {
                ycx.this.bba.ycx(4);
            }
            com.bytedance.sdk.openadsdk.core.model.dj djVarQye = ((com.bytedance.sdk.openadsdk.core.syc.ycx.ycx) ycx.this).fby.qye();
            if (djVarQye == null || (djVarYcx = djVarQye.ycx()) == null) {
                return;
            }
            djVarYcx.ycx(com.bytedance.sdk.openadsdk.core.xkz.ycx.ycx.GENERAL_LINEAR_AD_ERROR);
        }

        @Override // com.bykv.vk.openvk.ycx.ycx.ycx.ycx.InterfaceC0044ycx
        public void ycx(com.bykv.vk.openvk.ycx.ycx.ycx.ycx ycxVar, boolean z) {
            String unused = ((com.bytedance.sdk.openadsdk.core.syc.ycx.ycx) ycx.this).ycx;
            ((com.bytedance.sdk.openadsdk.core.syc.ycx.ycx) ycx.this).sya.removeCallbacks(ycx.this.zr);
            ((com.bytedance.sdk.openadsdk.core.syc.ycx.ycx) ycx.this).sya.post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.syc.dj.ycx.1.5
                @Override // java.lang.Runnable
                public void run() {
                    if (((com.bytedance.sdk.openadsdk.core.syc.ycx.ycx) ycx.this).ul != null) {
                        ((com.bytedance.sdk.openadsdk.core.syc.ycx.ycx) ycx.this).ul.zb();
                    }
                }
            });
        }

        @Override // com.bykv.vk.openvk.ycx.ycx.ycx.ycx.InterfaceC0044ycx
        public void ycx(com.bykv.vk.openvk.ycx.ycx.ycx.ycx ycxVar, int i2, int i3) {
            String unused = ((com.bytedance.sdk.openadsdk.core.syc.ycx.ycx) ycx.this).ycx;
            jw.ycx().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.syc.dj.ycx.1.6
                @Override // java.lang.Runnable
                public void run() {
                    if (((com.bytedance.sdk.openadsdk.core.syc.ycx.ycx) ycx.this).lt == null) {
                        return;
                    }
                    try {
                        final float fDj = ((com.bytedance.sdk.openadsdk.core.syc.ycx.ycx) ycx.this).lt.dj();
                        final float fLud = ((com.bytedance.sdk.openadsdk.core.syc.ycx.ycx) ycx.this).lt.lud();
                        if (fDj == 0.0f || fLud == 0.0f) {
                            return;
                        }
                        ((com.bytedance.sdk.openadsdk.core.syc.ycx.ycx) ycx.this).sya.post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.syc.dj.ycx.1.6.1
                            @Override // java.lang.Runnable
                            public void run() {
                                boolean zXym = ycx.this.xym();
                                AnonymousClass6 anonymousClass6 = AnonymousClass6.this;
                                if (!zXym) {
                                    ycx.this.ycx(fDj, fLud);
                                    return;
                                }
                                if (com.bytedance.sdk.openadsdk.core.model.htf.zb(((com.bytedance.sdk.openadsdk.core.syc.ycx.ycx) ycx.this).fby) || ((com.bytedance.sdk.openadsdk.core.syc.ycx.ycx) ycx.this).tn.lt == 4) {
                                    ycx.this.ycx(true, fDj, fLud);
                                    return;
                                }
                                boolean zSya = com.bytedance.sdk.openadsdk.core.model.htf.sya(((com.bytedance.sdk.openadsdk.core.syc.ycx.ycx) ycx.this).fby);
                                AnonymousClass6 anonymousClass7 = AnonymousClass6.this;
                                if (zSya) {
                                    ycx.this.ycx(true, fDj, fLud);
                                    return;
                                }
                                int iWk = ((com.bytedance.sdk.openadsdk.core.syc.ycx.ycx) ycx.this).fby.wk();
                                AnonymousClass6 anonymousClass8 = AnonymousClass6.this;
                                if (iWk == 3) {
                                    ycx.this.ycx(true, fDj, fLud);
                                    return;
                                }
                                int iWk2 = ((com.bytedance.sdk.openadsdk.core.syc.ycx.ycx) ycx.this).fby.wk();
                                AnonymousClass6 anonymousClass9 = AnonymousClass6.this;
                                if (iWk2 == 0) {
                                    ycx.this.sya(fDj, fLud);
                                } else {
                                    ycx.this.zb(fDj, fLud);
                                }
                            }
                        });
                    } catch (Throwable th) {
                        com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48esi0V+CSRBrMn1YVd1k+IB6ksXuE=", "ee8+kDW1bcKPadhTmAOvJFfrP9FS+D8=", "Sfsj", 236);
                        htf.sya(((com.bytedance.sdk.openadsdk.core.syc.ycx.ycx) ycx.this).ycx, th.getMessage());
                    }
                }
            });
        }

        @Override // com.bykv.vk.openvk.ycx.ycx.ycx.ycx.InterfaceC0044ycx
        public void ycx(com.bykv.vk.openvk.ycx.ycx.ycx.ycx ycxVar, int i2, int i3, int i4) {
            String unused = ((com.bytedance.sdk.openadsdk.core.syc.ycx.ycx) ycx.this).ycx;
            ((com.bytedance.sdk.openadsdk.core.syc.ycx.ycx) ycx.this).dv = true;
            ycx.this.sz();
            ((com.bytedance.sdk.openadsdk.core.syc.ycx.ycx) ycx.this).sya.post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.syc.dj.ycx.1.7
                @Override // java.lang.Runnable
                public void run() {
                    if (((com.bytedance.sdk.openadsdk.core.syc.ycx.ycx) ycx.this).ul != null) {
                        ((com.bytedance.sdk.openadsdk.core.syc.ycx.ycx) ycx.this).ul.wie();
                    }
                }
            });
            com.bytedance.sdk.openadsdk.oty.zb.lud.ycx(((com.bytedance.sdk.openadsdk.core.syc.ycx.ycx) ycx.this).fby, 3);
            if (((com.bytedance.sdk.openadsdk.core.syc.ycx.ycx) ycx.this).bhi != null) {
                ((com.bytedance.sdk.openadsdk.core.syc.ycx.ycx) ycx.this).bhi.ycx(4);
            }
        }

        @Override // com.bykv.vk.openvk.ycx.ycx.ycx.ycx.InterfaceC0044ycx
        public void ycx(com.bykv.vk.openvk.ycx.ycx.ycx.ycx ycxVar, int i2) {
            String unused = ((com.bytedance.sdk.openadsdk.core.syc.ycx.ycx) ycx.this).ycx;
            ((com.bytedance.sdk.openadsdk.core.syc.ycx.ycx) ycx.this).dv = false;
            ((com.bytedance.sdk.openadsdk.core.syc.ycx.ycx) ycx.this).sya.removeCallbacks(ycx.this.zr);
            ((com.bytedance.sdk.openadsdk.core.syc.ycx.ycx) ycx.this).sya.post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.syc.dj.ycx.1.8
                @Override // java.lang.Runnable
                public void run() {
                    if (((com.bytedance.sdk.openadsdk.core.syc.ycx.ycx) ycx.this).ul != null) {
                        ((com.bytedance.sdk.openadsdk.core.syc.ycx.ycx) ycx.this).ul.zb();
                    }
                }
            });
            com.bytedance.sdk.openadsdk.oty.zb.lud.ycx(((com.bytedance.sdk.openadsdk.core.syc.ycx.ycx) ycx.this).fby, 0);
            if (((com.bytedance.sdk.openadsdk.core.syc.ycx.ycx) ycx.this).bhi != null) {
                ((com.bytedance.sdk.openadsdk.core.syc.ycx.ycx) ycx.this).bhi.ycx(5);
            }
        }

        @Override // com.bykv.vk.openvk.ycx.ycx.ycx.ycx.InterfaceC0044ycx
        public void ycx(final com.bykv.vk.openvk.ycx.ycx.ycx.ycx ycxVar, long j, long j2) {
            long j3;
            long j4;
            com.bytedance.sdk.openadsdk.core.xkz.dj djVarYcx;
            if (Math.abs(j - ((com.bytedance.sdk.openadsdk.core.syc.ycx.ycx) ycx.this).jw) < 50) {
                return;
            }
            ycx ycxVar2 = ycx.this;
            ycxVar2.ycx(ycxVar2.oby);
            ycx.this.ycx(j, j2);
            ycx.this.zb(j, j2);
            com.bytedance.sdk.openadsdk.core.model.dj djVarQye = ((com.bytedance.sdk.openadsdk.core.syc.ycx.ycx) ycx.this).fby.qye();
            if (djVarQye == null || (djVarYcx = djVarQye.ycx()) == null) {
                j3 = j;
                j4 = j2;
            } else {
                j3 = j;
                j4 = j2;
                djVarYcx.ycx(j3, j4, ((com.bytedance.sdk.openadsdk.core.syc.ycx.ycx) ycx.this).bhi);
            }
            if (!this.zb || j4 - j3 >= 500) {
                return;
            }
            this.zb = false;
            ((com.bytedance.sdk.openadsdk.core.syc.ycx.ycx) ycx.this).sya.postDelayed(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.syc.dj.ycx.1.9
                @Override // java.lang.Runnable
                public void run() {
                    AnonymousClass1.this.ycx(ycxVar);
                }
            }, 1000L);
        }

        @Override // com.bytedance.sdk.openadsdk.core.syc.dj.sya.zb
        public void ycx(int i2, int i3) {
            ycx.this.nji();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void sya(float f, float f2) {
        try {
            if (yzp() != null && this.lt != null) {
                boolean z = this.fby.pvm() == 1;
                int[] iArrSya = dc.sya(pmi.ycx());
                ycx(iArrSya[0], iArrSya[1], f, f2, z);
            }
        } catch (Throwable th) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48esi0V+CSRBrMn1YVd1k+IB6ksXuE=", "ee8+kDW1bcKPadhTmAOvJFfrPw==", "VOIptgu9Z8CFfN5ZiR6TIUHr", 897);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void zb(final long j, final long j2) {
        this.fby.dj(j);
        this.jw = j;
        this.rmy = j2;
        final int iYcx = com.bykv.vk.openvk.ycx.ycx.zb.dj.ycx.ycx(j, j2);
        this.sya.post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.syc.dj.ycx.4
            @Override // java.lang.Runnable
            public void run() {
                ((com.bytedance.sdk.openadsdk.core.syc.ycx.ycx) ycx.this).ul.ycx(j, j2);
                ((com.bytedance.sdk.openadsdk.core.syc.ycx.ycx) ycx.this).ul.ycx(iYcx);
                try {
                    if (((com.bytedance.sdk.openadsdk.core.syc.ycx.ycx) ycx.this).tru != null) {
                        ((com.bytedance.sdk.openadsdk.core.syc.ycx.ycx) ycx.this).tru.ycx(j, j2);
                    }
                } catch (Throwable th) {
                    com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48esi0V+CSRBrMn1YVd1k+IB6ksXuE=", "ee8+kDW1bcKPadhTmAOvJFfrP9FX", "Sfsj", 1008);
                    htf.ycx(((com.bytedance.sdk.openadsdk.core.syc.ycx.ycx) ycx.this).ycx, "onProgressUpdate error: ", th);
                }
            }
        });
    }

    public void ycx(boolean z, float f, float f2) {
        try {
            Objects.toString(this.fby.qn());
            if (!rl() || z) {
                RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams((int) f, (int) f2);
                layoutParams.addRule(13);
                if (yzp() != null) {
                    if (yzp() instanceof TextureView) {
                        ((TextureView) yzp()).setLayoutParams(layoutParams);
                    } else if (yzp() instanceof SurfaceView) {
                        ((SurfaceView) yzp()).setLayoutParams(layoutParams);
                    }
                    ViewGroup.LayoutParams layoutParams2 = this.oty.getLayoutParams();
                    if (this.oty.getHeight() > 0) {
                        float fMin = Math.min(this.oty.getWidth() / f, this.oty.getHeight() / f2);
                        if (layoutParams2 != null) {
                            layoutParams.width = (int) (f * fMin);
                            layoutParams.height = (int) (f2 * fMin);
                            if (yzp() instanceof TextureView) {
                                ((TextureView) yzp()).setLayoutParams(layoutParams);
                            } else if (yzp() instanceof SurfaceView) {
                                ((SurfaceView) yzp()).setLayoutParams(layoutParams);
                            }
                            if (this.tn.lt == 4) {
                                layoutParams2.width = layoutParams.width;
                                layoutParams2.height = layoutParams.height;
                                this.oty.setLayoutParams(layoutParams2);
                            }
                        }
                    }
                }
            }
        } catch (Throwable th) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48esi0V+CSRBrMn1YVd1k+IB6ksXuE=", "ee8+kDW1bcKPadhTmAOvJFfrPw==", "V+8jkQqybveBTdJ+hBCuL17YJJEGs1rOmk8=", 453);
            htf.ycx(this.ycx, "changeSize error", th);
        }
    }

    @Override // com.bykv.vk.openvk.ycx.ycx.ycx.dj.sya
    public void ycx(boolean z, int i2) {
        dj();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ycx(float f, float f2) {
        ViewGroup viewGroup;
        try {
            if (yzp() != null && this.lt != null && (viewGroup = this.oty) != null) {
                float width = viewGroup.getWidth();
                float f3 = f / (width * 1.0f);
                float height = this.oty.getHeight();
                if (f3 <= f2 / (1.0f * height)) {
                    width = (height / f2) * f;
                } else {
                    height = (width / f) * f2;
                }
                RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams((int) width, (int) height);
                layoutParams.addRule(13);
                if (yzp() instanceof TextureView) {
                    ((TextureView) yzp()).setLayoutParams(layoutParams);
                } else if (yzp() instanceof SurfaceView) {
                    ((SurfaceView) yzp()).setLayoutParams(layoutParams);
                }
            }
        } catch (Throwable th) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48esi0V+CSRBrMn1YVd1k+IB6ksXuE=", "ee8+kDW1bcKPadhTmAOvJFfrPw==", "WOYsmwS5X86ET9huhQulG07+PZoRqEDJlE/FXI8FqSdV", 771);
            htf.ycx(this.ycx, "changeVideoSizeSupportInteraction error", th);
        }
    }

    private void ycx(float f, float f2, float f3, float f4, boolean z) {
        RelativeLayout.LayoutParams layoutParams;
        if (f3 <= 0.0f || f4 <= 0.0f) {
            try {
                f3 = this.fby.ci().sya();
                f4 = this.fby.ci().zb();
            } catch (Throwable th) {
                com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48esi0V+CSRBrMn1YVd1k+IB6ksXuE=", "ee8+kDW1bcKPadhTmAOvJFfrPw==", "U+EjhwqmaNOJRdlynielK0/nLpQPimDDhUXkVJYUgSxa/jmQEQ==", 961);
                return;
            }
        }
        if (f4 > 0.0f && f3 > 0.0f) {
            if (z) {
                if (f3 < f4) {
                    return;
                }
                layoutParams = new RelativeLayout.LayoutParams((int) f, (int) ((f4 * f) / f3));
            } else if (f3 > f4) {
                return;
            } else {
                layoutParams = new RelativeLayout.LayoutParams((int) ((f3 * f2) / f4), (int) f2);
            }
            layoutParams.addRule(13);
            if (yzp() != null) {
                if (yzp() instanceof TextureView) {
                    ((TextureView) yzp()).setLayoutParams(layoutParams);
                } else if (yzp() instanceof SurfaceView) {
                    ((SurfaceView) yzp()).setLayoutParams(layoutParams);
                }
                ViewGroup.LayoutParams layoutParams2 = this.oty.getLayoutParams();
                if (!com.bytedance.sdk.component.adexpress.dj.zb.ycx(pmi.ycx()) || this.oty.getHeight() <= 0 || layoutParams2 == null) {
                    return;
                }
                layoutParams2.width = layoutParams.width;
                layoutParams2.height = layoutParams.height;
                this.oty.setLayoutParams(layoutParams2);
            }
        }
    }

    @Override // com.bykv.vk.openvk.ycx.ycx.ycx.dj.ycx
    public void ycx(com.bykv.vk.openvk.ycx.ycx.ycx.dj.zb zbVar, View view) {
        sya syaVar = this.lt;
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
        sya();
        lud ludVar3 = this.ul;
        if (ludVar3 != null) {
            ludVar3.zb(false, false);
        }
    }

    public void ycx(InterfaceC0119ycx interfaceC0119ycx) {
        this.bba = interfaceC0119ycx;
    }

    @Override // com.bykv.vk.openvk.ycx.ycx.ycx.dj.sya
    public void ycx() {
        if (this.lt != null) {
            nji();
            this.lt.jw();
        }
    }
}
