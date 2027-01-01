package com.bytedance.sdk.openadsdk.activity.single;

import android.app.Activity;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import com.bytedance.sdk.component.utils.htf;
import com.bytedance.sdk.component.utils.wwx;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.component.reward.ycx.ok;
import com.bytedance.sdk.openadsdk.core.model.av;
import com.bytedance.sdk.openadsdk.core.model.dv;
import com.bytedance.sdk.openadsdk.core.model.tn;
import com.bytedance.sdk.openadsdk.core.pmi;
import com.bytedance.sdk.openadsdk.core.settings.ea;
import com.bytedance.sdk.openadsdk.utils.dc;
import com.bytedance.sdk.openadsdk.utils.syc;
import com.bytedance.sdk.openadsdk.utils.xkz;
import com.unity3d.services.UnityAdsConstants;
import defpackage.v10;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public class jw extends sya {
    private fby dy;
    private com.bytedance.sdk.openadsdk.core.lt.sya ea;
    private com.bytedance.sdk.openadsdk.component.reward.top.sya fby;
    private com.bytedance.sdk.openadsdk.core.lt.sya jc;
    private com.bytedance.sdk.openadsdk.syc.ycx jw;
    public xkz lt;
    private com.bytedance.sdk.openadsdk.core.lt.fby ok;
    private boolean pmi;
    private zb.AbstractC0086zb ry;
    private lud syc;
    private final List<fby> ul;
    private int wie;
    private int xkz;

    public jw(Activity activity, tn tnVar, zb zbVar) {
        super(activity, tnVar, zbVar);
        this.ul = new ArrayList();
        this.pmi = false;
        com.bytedance.sdk.openadsdk.core.lt.sya syaVar = new com.bytedance.sdk.openadsdk.core.lt.sya(activity);
        this.jc = syaVar;
        if (Build.VERSION.SDK_INT >= 35) {
            syaVar.setFitsSystemWindows(true);
        }
        activity.setContentView(this.jc);
        this.jc.post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.activity.single.jw.1
            @Override // java.lang.Runnable
            public void run() {
                jw.this.tn();
            }
        });
    }

    private void dj(fby fbyVar) {
        com.bytedance.sdk.openadsdk.syc.ycx ycxVar = this.jw;
        if (ycxVar != null) {
            dc.ul(ycxVar);
            this.jw = null;
        }
        com.bytedance.sdk.openadsdk.component.reward.top.sya syaVar = this.fby;
        if (syaVar != null) {
            dc.ul(syaVar);
            dc.ul(this.fby.getITopLayout());
            this.fby = null;
        }
        zb.AbstractC0086zb abstractC0086zb = this.ry;
        if (abstractC0086zb != null) {
            abstractC0086zb.sya();
        }
        if (fbyVar instanceof ul) {
            ((ul) fbyVar).bba();
        }
        xkz xkzVar = this.lt;
        if (xkzVar != null) {
            xkzVar.sya();
        }
    }

    private void sya(fby fbyVar) {
        try {
            this.ok.setText(this.ycx.getString(wwx.zb(pmi.ycx(), "tt_multiple_ad_indicator"), Integer.valueOf(fbyVar.ea + 1), Integer.valueOf(this.xkz)));
            this.ok.setVisibility(0);
        } catch (Throwable th) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE40StCFN5zmMTa9gyYdG0g==", "aOs8phS1fcSIZtZEgwS0BVrgLJIGrg==", "Tv4plBe5StKSWNJTmDCkAVXqKI0=", 556);
            htf.ycx("SeqSwitchLayoutManager", "updateCurrentAdIndex: ", th);
        }
    }

    private void thx() {
        boolean zSyc = ea.zb().syc(String.valueOf(this.zb.ksy()));
        int iZb = this.dj.lud() ? zb(0, zSyc) : 0;
        if (this.ul.isEmpty() && !av.sya(this.zb)) {
            int i2 = iZb + 1;
            this.ul.add(ycx(this.dj, this.zb, iZb, i2, true));
            iZb = i2;
        }
        ycx(iZb, zSyc);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void tn() {
        FrameLayout.LayoutParams layoutParams;
        if (com.bytedance.sdk.openadsdk.core.jc.zb.ycx.zb(this.ycx)) {
            tn tnVar = this.zb;
            boolean z = true;
            float[] fArrYcx = ok.ycx(this.ycx, tnVar != null ? ok.ycx(this.ycx, tnVar) : 1, false);
            int i2 = (int) fArrYcx[0];
            int i3 = (int) fArrYcx[1];
            ViewGroup.LayoutParams layoutParams2 = this.jc.getLayoutParams();
            if (layoutParams2 instanceof FrameLayout.LayoutParams) {
                layoutParams = (FrameLayout.LayoutParams) layoutParams2;
            } else {
                layoutParams = layoutParams2 != null ? new FrameLayout.LayoutParams(layoutParams2) : new FrameLayout.LayoutParams(i2, i3);
            }
            if (layoutParams.width == i2 && layoutParams.height == i3 && layoutParams.gravity == 17) {
                z = false;
            }
            layoutParams.width = i2;
            layoutParams.height = i3;
            layoutParams.gravity = 17;
            if (z) {
                this.jc.setLayoutParams(layoutParams);
            }
        }
    }

    private void wwx() {
        xkz xkzVarYcx = com.bytedance.sdk.openadsdk.utils.jw.ycx(this.ycx, new com.bytedance.sdk.openadsdk.utils.jw.ycx() { // from class: com.bytedance.sdk.openadsdk.activity.single.jw.2
            @Override // com.bytedance.sdk.openadsdk.utils.jw.ycx
            public View ycx() {
                if (jw.this.fby != null) {
                    return jw.this.fby.getCloseBackupButton();
                }
                return null;
            }

            @Override // com.bytedance.sdk.openadsdk.utils.jw.ycx
            public void zb() {
                if (jw.this.fby != null) {
                    jw.this.fby.setSkipInvisiable();
                }
            }
        });
        this.lt = xkzVarYcx;
        xkzVarYcx.ycx(new syc() { // from class: com.bytedance.sdk.openadsdk.activity.single.jw.3
            @Override // com.bytedance.sdk.openadsdk.utils.syc
            public void ycx() {
                com.bytedance.sdk.openadsdk.component.dj.zb.ycx("force_button_tracker", "show", jw.this.zb);
            }
        });
    }

    private void zb(fby fbyVar, fby fbyVar2, zb.lud ludVar) {
        xkz xkzVar;
        tn tnVar;
        if (this.ry == null) {
            if (fbyVar2 == null || !fbyVar2.d_()) {
                this.ry = new zb.ycx(this.dj, this.zb, this.fby);
            } else {
                this.ry = new zb.dj(this.dj, this.zb, this.fby);
            }
        }
        this.ry.zb();
        int iZb = zb(fbyVar2);
        boolean z = fbyVar2 instanceof lud;
        if (!z || ((lud) fbyVar2).ycx || fbyVar2.dy || (tnVar = fbyVar2.lt) == null || !tnVar.mmq()) {
            this.ry.ycx(iZb, fbyVar2.lt);
            boolean z2 = fbyVar2 instanceof lud;
            if (z2 && ((lud) fbyVar2).ycx) {
                dj(fbyVar);
            } else if (fbyVar2.lt.qlw()) {
                boolean z3 = false;
                boolean z4 = (fbyVar2 instanceof ycx) && com.bytedance.sdk.openadsdk.core.model.htf.lt(fbyVar2.lt);
                if (z2 && (fbyVar2.dy || com.bytedance.sdk.openadsdk.core.model.htf.ul(fbyVar2.lt))) {
                    z3 = true;
                }
                if (z4 || z3) {
                    this.ry.ycx(fbyVar2);
                }
            } else if (fbyVar2.dy) {
                this.ry.ycx(fbyVar2.lt, fbyVar2.wie);
            } else if (z2) {
                this.ry.sya(fbyVar2.lt.ln().dj());
            }
        } else {
            this.ry.dj();
        }
        if (z && (xkzVar = this.lt) != null && fbyVar == null) {
            xkzVar.ycx(fbyVar2.jw, iZb * 1000);
        }
        if (fbyVar2 instanceof ycx) {
            this.wie++;
            ycx(0.0f);
            if (com.bytedance.sdk.openadsdk.core.model.htf.lt(fbyVar2.lt)) {
                this.ok.setVisibility(8);
                return;
            } else {
                sya(fbyVar2);
                return;
            }
        }
        if (z) {
            if (((lud) fbyVar2).ycx) {
                this.ok.setVisibility(8);
                return;
            }
            if (fbyVar2.dy && av.sya(fbyVar2.lt)) {
                this.wie++;
            }
            if (fbyVar2.dy || com.bytedance.sdk.openadsdk.core.model.htf.ul(fbyVar2.lt)) {
                this.ok.setVisibility(8);
            } else {
                sya(fbyVar2);
            }
        }
    }

    @Override // com.bytedance.sdk.openadsdk.activity.single.sya
    public fby ea() {
        return this.dy;
    }

    @Override // com.bytedance.sdk.openadsdk.activity.single.sya
    public int fby() {
        zb.AbstractC0086zb abstractC0086zb = this.ry;
        if (abstractC0086zb != null) {
            return abstractC0086zb.ycx();
        }
        return 0;
    }

    public int htf() {
        fby fbyVar = this.dy;
        if (fbyVar != null) {
            return fbyVar.jc;
        }
        return -1;
    }

    @Override // com.bytedance.sdk.openadsdk.activity.single.sya
    public int jc() {
        return this.wie;
    }

    @Override // com.bytedance.sdk.openadsdk.activity.single.sya
    public void jw() {
        super.jw();
        fby fbyVar = this.dy;
        if (fbyVar != null) {
            fbyVar.htf();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.activity.single.sya
    public void lt() {
        super.lt();
        fby fbyVar = this.dy;
        if (fbyVar != null) {
            fbyVar.ry();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.activity.single.sya
    public com.bytedance.sdk.openadsdk.component.reward.top.sya ok() {
        return this.fby;
    }

    @Override // com.bytedance.sdk.openadsdk.activity.single.sya
    public void pmi() {
        zb.AbstractC0086zb abstractC0086zb = this.ry;
        if (abstractC0086zb != null) {
            abstractC0086zb.fby();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.activity.single.sya
    public fby ry() {
        fby fbyVar = this.dy;
        if (fbyVar == null) {
            return null;
        }
        int i2 = fbyVar.jc;
        while (true) {
            i2++;
            if (i2 >= this.ul.size()) {
                return null;
            }
            fby fbyVar2 = this.ul.get(i2);
            if (fbyVar2 instanceof ycx) {
                return fbyVar2;
            }
            if ((fbyVar2 instanceof lud) && av.sya(fbyVar2.lt) && fbyVar2.dy) {
                return fbyVar2;
            }
        }
    }

    @Override // com.bytedance.sdk.openadsdk.activity.single.sya
    public List<tn> syc() {
        return this.zb.szb();
    }

    @Override // com.bytedance.sdk.openadsdk.activity.single.sya
    public void uh() {
        zb.AbstractC0086zb abstractC0086zb = this.ry;
        if (abstractC0086zb != null) {
            abstractC0086zb.jw();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.activity.single.sya
    public void ul() {
        super.ul();
        fby fbyVar = this.dy;
        if (fbyVar != null) {
            fbyVar.dj();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.activity.single.sya
    public lud xkz() {
        lud ludVar = this.syc;
        if (ludVar != null) {
            return ludVar;
        }
        fby fbyVar = this.dy;
        int i2 = fbyVar != null ? fbyVar.jc : -1;
        for (int size = this.ul.size() - 1; size > i2; size--) {
            fby fbyVar2 = this.ul.get(size);
            if (fbyVar2 instanceof lud) {
                lud ludVar2 = (lud) fbyVar2;
                if (ludVar2.ycx) {
                    this.syc = ludVar2;
                    break;
                }
            }
        }
        return this.syc;
    }

    @Override // com.bytedance.sdk.openadsdk.activity.single.sya
    public void ycx(fby fbyVar, fby fbyVar2, zb.lud ludVar) {
        fby fbyVar3 = this.dy;
        if ((fbyVar3 == null || fbyVar3 == fbyVar) && !com.bytedance.sdk.component.utils.zb.ycx(this.ycx)) {
            htf();
            if (fbyVar2 == null) {
                fby fbyVar4 = this.dy;
                int i2 = fbyVar4 != null ? fbyVar4.jc + 1 : 0;
                if (i2 < this.ul.size()) {
                    fbyVar2 = this.ul.get(i2);
                }
                if (fbyVar2 == null) {
                    this.dj.lt();
                    return;
                }
            }
            fby fbyVar5 = this.dy;
            if (fbyVar5 != null) {
                if (fbyVar5 == fbyVar2) {
                    return;
                }
                fbyVar5.xkz();
                this.dy.dj();
                com.bytedance.sdk.openadsdk.component.reward.view.fby fbyVarYcx = this.dy.ycx();
                if (fbyVarYcx != null) {
                    this.ea.removeView(fbyVarYcx);
                }
                this.dy.uh();
                this.dy.ok = false;
                if (this.dj.dj()) {
                    fby fbyVar6 = this.dy;
                    if (fbyVar6 instanceof ycx) {
                        int i3 = fbyVar6.jc + 1;
                        fby fbyVar7 = i3 < this.ul.size() ? this.ul.get(i3) : null;
                        if ((fbyVar7 instanceof lud) && fbyVar7 != fbyVar2) {
                            com.bytedance.sdk.openadsdk.component.reward.view.fby fbyVarYcx2 = fbyVar7.ycx();
                            if (fbyVarYcx2 != null && fbyVarYcx2.getParent() != null && (fbyVarYcx2.getParent() instanceof ViewGroup)) {
                                ((ViewGroup) fbyVarYcx2.getParent()).removeView(fbyVarYcx2);
                            }
                            fbyVar7.uh();
                        }
                    }
                }
            }
            if (com.bytedance.sdk.component.utils.zb.ycx(this.ycx)) {
                return;
            }
            fbyVar2.ok = true;
            fby fbyVar8 = this.dy;
            this.dy = fbyVar2;
            zb(fbyVar8, fbyVar2, ludVar);
            fbyVar2.zb(this.ycx, ludVar);
            com.bytedance.sdk.openadsdk.component.reward.view.fby fbyVarYcx3 = fbyVar2.ycx();
            if (fbyVarYcx3 != null) {
                ViewParent parent = fbyVarYcx3.getParent();
                if (parent != null) {
                    if (parent == this.ea) {
                        fbyVarYcx3.setVisibility(0);
                    } else if (parent instanceof ViewGroup) {
                        ((ViewGroup) parent).removeView(fbyVarYcx3);
                    }
                }
                if (fbyVarYcx3.getParent() == null) {
                    this.ea.addView(fbyVarYcx3, new ViewGroup.LayoutParams(-1, -1));
                }
            }
            for (int i4 = fbyVar8 != null ? fbyVar8.jc : 0; i4 < this.ul.size(); i4++) {
                this.ul.get(i4).ycx(fbyVar8, this.dy, ludVar);
            }
            this.dj.zb(this.dy);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.activity.single.sya
    public boolean dj() {
        if (this.ul.isEmpty()) {
            return false;
        }
        fby fbyVar = (fby) v10.c(1, this.ul);
        return (fbyVar instanceof lud) && ((lud) fbyVar).ycx;
    }

    @Override // com.bytedance.sdk.openadsdk.activity.single.sya
    public void sya() {
        super.sya();
        fby fbyVar = this.dy;
        if (fbyVar != null) {
            fbyVar.xkz();
        }
        zb.AbstractC0086zb abstractC0086zb = this.ry;
        if (abstractC0086zb != null) {
            abstractC0086zb.ycx(-1);
        }
        xkz xkzVar = this.lt;
        if (xkzVar != null) {
            xkzVar.zb();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.activity.single.sya
    public void ycx() {
        super.ycx();
        thx();
    }

    private static fby ycx(zb zbVar, tn tnVar, int i2, int i3, boolean z) {
        boolean zUm = tnVar.um();
        AdSlot adSlotQn = tnVar.qn();
        if (adSlotQn != null) {
            zUm = adSlotQn.getDurationSlotType() == 7;
        }
        if (zUm) {
            return new ul(zbVar, tnVar, i2, i3, z);
        }
        return new lt(zbVar, tnVar, i2, i3, z);
    }

    private void ycx(int i2, boolean z) {
        if (xkz() == null && this.dj.lud()) {
            wwx();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.activity.single.sya
    public void ycx(Bundle bundle) {
        super.ycx(bundle);
        this.ea = new com.bytedance.sdk.openadsdk.core.lt.sya(this.ycx);
        this.jc.addView(this.ea, new FrameLayout.LayoutParams(-1, -1));
        this.jw = new com.bytedance.sdk.openadsdk.syc.ycx(this.ycx);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, dc.zb(this.ycx, 2.0f));
        layoutParams.gravity = 80;
        this.jc.addView(this.jw, layoutParams);
        com.bytedance.sdk.openadsdk.core.lt.fby fbyVar = new com.bytedance.sdk.openadsdk.core.lt.fby(this.ycx);
        this.ok = fbyVar;
        fbyVar.setTextColor(-1);
        this.ok.setTextSize(15.0f);
        this.ok.setShadowLayer(1.0f, 0.0f, 1.0f, -16777216);
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-2, -2);
        layoutParams2.topMargin = dc.zb(this.ycx, 60.0f);
        layoutParams2.rightMargin = dc.zb(this.ycx, 16.0f);
        layoutParams2.gravity = 8388661;
        this.jc.addView(this.ok, layoutParams2);
        com.bytedance.sdk.openadsdk.component.reward.top.sya syaVar = new com.bytedance.sdk.openadsdk.component.reward.top.sya(this.ycx);
        this.fby = syaVar;
        this.jc.addView(syaVar, new FrameLayout.LayoutParams(-1, -2));
        this.fby.ycx(this.zb);
        this.fby.setShowDislike(true);
        ycx(null, null, new zb.lud(1, null));
        com.bytedance.sdk.openadsdk.tn.ycx.ycx.ycx(this.ycx, this.jc, com.bytedance.sdk.openadsdk.tn.ycx.ycx.ycx(this.zb.ac()));
    }

    /* JADX WARN: Code duplicated, block: B:44:0x0116 A[PHI: r11
      0x0116: PHI (r11v3 int) = (r11v2 int), (r11v4 int), (r11v2 int), (r11v2 int) binds: [B:28:0x00b3, B:42:0x0100, B:32:0x00c3, B:33:0x00c5] A[DONT_GENERATE, DONT_INLINE]] */
    private int zb(int i2, boolean z) {
        int i3;
        int i4;
        int i5;
        List<tn> listSzb = this.zb.szb();
        if (listSzb.isEmpty()) {
            return i2;
        }
        int size = listSzb.size();
        this.xkz = size;
        int i6 = i2;
        int i7 = 0;
        while (i7 < size) {
            boolean z2 = i7 == size + (-1);
            tn tnVar = listSzb.get(i7);
            if (tnVar != null) {
                tnVar.dwi(this.lud);
            }
            if (av.zb(tnVar)) {
                boolean zSya = av.sya(tnVar);
                List<fby> list = this.ul;
                if (zSya) {
                    i3 = i6 + 1;
                    lud ludVar = new lud(this.dj, tnVar, i6, i7, true, z2, false);
                    tnVar = tnVar;
                    list.add(ludVar);
                    i5 = i3;
                } else {
                    list.add(ycx(this.dj, tnVar, i6, i7, z2));
                    i4 = i6 + 2;
                    this.ul.add(new lud(this.dj, tnVar, i6 + 1, i7, true, z2, false));
                    i5 = i4;
                }
            } else {
                if (com.bytedance.sdk.openadsdk.core.model.htf.lt(tnVar)) {
                    i3 = i6 + 1;
                    this.ul.add(ycx(this.dj, tnVar, i6, i7, z2));
                } else {
                    boolean zUl = com.bytedance.sdk.openadsdk.core.model.htf.ul(tnVar);
                    List<fby> list2 = this.ul;
                    if (zUl) {
                        list2.add(ycx(this.dj, tnVar, i6, i7, z2));
                        i4 = i6 + 2;
                        this.ul.add(new lud(this.dj, tnVar, i6 + 1, i7, false, z2, false));
                        i5 = i4;
                    } else {
                        i3 = i6 + 1;
                        list2.add(ycx(this.dj, tnVar, i6, i7, z2));
                    }
                }
                i5 = i3;
            }
            if (z) {
                boolean zYcx = this.dj.ycx(tnVar);
                zb zbVar = this.dj;
                if (!z2) {
                    if (zbVar.dj() && zYcx) {
                        this.ul.add(new lud(this.dj, tnVar, i5, i7, false, z2, false));
                        i6 = i5 + 1;
                    } else {
                        i6 = i5;
                    }
                } else {
                    if (zbVar.sya() && zYcx && !av.zb(tnVar)) {
                        this.ul.add(new lud(this.dj, tnVar, i5, i7, false, z2, false));
                        i5++;
                    }
                    if (TextUtils.isEmpty(tnVar.fby())) {
                        i6 = i5;
                    } else {
                        lud ludVar2 = new lud(this.dj, tnVar, i5, i7, false, z2, true);
                        this.syc = ludVar2;
                        this.ul.add(ludVar2);
                        i6 = i5 + 1;
                    }
                }
            } else {
                i6 = i5;
            }
            i7++;
        }
        return i6;
    }

    @Override // com.bytedance.sdk.openadsdk.activity.single.sya
    public void ycx(int i2, int i3) {
        super.ycx(i2, i3);
        if (i2 >= 0) {
            if (TextUtils.isEmpty(this.sya)) {
                this.ok.setText(this.ycx.getString(wwx.zb(pmi.ycx(), "tt_multiple_playable_wait_tips"), Integer.valueOf(i2)));
            } else {
                this.ok.setText(String.format(this.sya, Integer.valueOf(i2)));
            }
            this.ok.setVisibility(0);
            return;
        }
        this.ok.setVisibility(8);
    }

    @Override // com.bytedance.sdk.openadsdk.activity.single.sya
    public void ycx(Activity activity) {
        super.ycx(activity);
        fby fbyVar = this.dy;
        if (fbyVar != null) {
            fbyVar.zb(activity);
        }
        int iHtf = htf();
        for (fby fbyVar2 : this.ul) {
            if (fbyVar2.jc >= iHtf) {
                fbyVar2.uh();
            }
        }
        zb.AbstractC0086zb abstractC0086zb = this.ry;
        if (abstractC0086zb != null) {
            abstractC0086zb.sya();
        }
        xkz xkzVar = this.lt;
        if (xkzVar != null) {
            xkzVar.sya();
        }
        fby fbyVar3 = this.dy;
        if (fbyVar3 != null && !fbyVar3.wwx() && !this.zb.oiz()) {
            com.bytedance.sdk.openadsdk.core.syc.zb().post(new zb.sya(this.zb));
        }
        this.dy = null;
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0041  */
    private int zb(fby fbyVar) {
        tn tnVar;
        int iDj;
        int iLt = 0;
        for (int i2 = fbyVar.jc; i2 < this.ul.size(); i2++) {
            fby fbyVar2 = this.ul.get(i2);
            if ((fbyVar2 instanceof lud) && ((lud) fbyVar2).ycx) {
                break;
            }
            boolean z = fbyVar2.dy;
            boolean zUl = com.bytedance.sdk.openadsdk.core.model.htf.ul(fbyVar2.lt);
            boolean zLt = com.bytedance.sdk.openadsdk.core.model.htf.lt(fbyVar2.lt);
            dv dvVarYcx = fbyVar2.lt.ycx();
            int iSya = dvVarYcx != null ? dvVarYcx.sya() : 10;
            if (fbyVar2 instanceof ycx) {
                if (zLt) {
                    iLt += iSya;
                } else {
                    com.bykv.vk.openvk.ycx.ycx.ycx.sya.zb zbVarCi = fbyVar2.lt.ci();
                    iLt = zbVarCi != null ? (int) (zbVarCi.lt() + ((double) iLt)) : (int) (((long) iLt) + 10);
                }
            } else if (fbyVar2 instanceof lud) {
                if (zUl) {
                    iLt += iSya;
                } else {
                    if (z) {
                        if (fbyVar2.lt.qlw()) {
                            iLt += iSya;
                        } else {
                            iDj = av.oty(fbyVar2.lt) + av.thx(fbyVar2.lt);
                        }
                    } else if (this.dj.dj() && (tnVar = fbyVar2.lt) != null && !tnVar.mmq()) {
                        iDj = fbyVar2.lt.ln().dj();
                    }
                    iLt = iDj + iLt;
                }
            }
        }
        return iLt;
    }

    @Override // com.bytedance.sdk.openadsdk.activity.single.sya
    public void ycx(float f) {
        com.bytedance.sdk.openadsdk.syc.ycx ycxVar = this.jw;
        if (ycxVar == null) {
            return;
        }
        ycxVar.setProgress(f);
        if (f == 0.0f && this.jw.getVisibility() == 0) {
            this.jw.setVisibility(4);
        } else {
            if (f <= 0.0f || this.jw.getVisibility() == 0) {
                return;
            }
            this.jw.setVisibility(0);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.activity.single.sya
    public void zb() {
        super.zb();
        fby fbyVar = this.dy;
        if (fbyVar != null) {
            fbyVar.sya();
        }
        zb.AbstractC0086zb abstractC0086zb = this.ry;
        if (abstractC0086zb != null) {
            abstractC0086zb.zb(-1);
        }
        xkz xkzVar = this.lt;
        if (xkzVar != null) {
            xkzVar.ycx();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.activity.single.sya
    public void ycx(int i2) {
        zb.AbstractC0086zb abstractC0086zb = this.ry;
        if (abstractC0086zb != null) {
            if (i2 == 2) {
                abstractC0086zb.ycx(2);
            } else if (i2 == 1) {
                abstractC0086zb.zb(1);
            }
        }
    }

    @Override // com.bytedance.sdk.openadsdk.activity.single.sya
    public void ycx(fby fbyVar, zb.lud ludVar) {
        fby fbyVar2 = this.dy;
        if (fbyVar2 == null || fbyVar2 == fbyVar) {
            if (fbyVar2 != null && (fbyVar2 instanceof ycx)) {
                final long jXkz = (fbyVar2.dv() == null || this.dy.dv().thx == null) ? 0L : this.dy.dv().thx.xkz();
                final int i2 = this.dy.ea + 1;
                long jCurrentTimeMillis = System.currentTimeMillis();
                fby fbyVar3 = this.dy;
                com.bytedance.sdk.openadsdk.dj.sya.ycx(jCurrentTimeMillis, fbyVar3.lt, fbyVar3.e_(), "dislike_skip", new com.bytedance.sdk.openadsdk.dy.zb.ycx() { // from class: com.bytedance.sdk.openadsdk.activity.single.jw.4
                    @Override // com.bytedance.sdk.openadsdk.dy.zb.ycx, com.bytedance.sdk.openadsdk.dy.zb.zb
                    public JSONObject ycx() {
                        return com.bytedance.sdk.openadsdk.dj.sya.ycx(i2);
                    }

                    @Override // com.bytedance.sdk.openadsdk.dy.zb.ycx, com.bytedance.sdk.openadsdk.dy.zb.zb
                    public JSONObject zb() {
                        JSONObject jSONObject = new JSONObject();
                        try {
                            jSONObject.put("duration", jXkz);
                            return jSONObject;
                        } catch (Throwable th) {
                            com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE40StCFN5zmMTa9gyYdG0g==", "aOs8phS1fcSIZtZEgwS0BVrgLJIGri2T", "XOs5sBuoQ9SPRA==", 779);
                            return jSONObject;
                        }
                    }
                });
            }
            fby fbyVarRy = ry();
            if (fbyVarRy == null) {
                fbyVarRy = xkz();
            }
            ycx(this.dy, fbyVarRy, ludVar);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.activity.single.sya
    public void zb(fby fbyVar, int i2) {
        zb.AbstractC0086zb abstractC0086zb = this.ry;
        if (abstractC0086zb == null) {
            return;
        }
        if (i2 == 2) {
            abstractC0086zb.ycx(i2);
            xkz xkzVar = this.lt;
            if (xkzVar != null) {
                xkzVar.zb();
                return;
            }
            return;
        }
        if (i2 == 1) {
            abstractC0086zb.zb(i2);
            xkz xkzVar2 = this.lt;
            if (xkzVar2 != null) {
                xkzVar2.ycx();
                return;
            }
            return;
        }
        if (i2 == 3 || i2 == 4) {
            try {
                this.dy.dv().thx.xz();
            } catch (Throwable th) {
                com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE40StCFN5zmMTa9gyYdG0g==", "aOs8phS1fcSIZtZEgwS0BVrgLJIGrg==", "VeE5nAWlWcuBU9JPvwWhPF7NJZQNu2zD", UnityAdsConstants.AdOperations.GET_TOKEN_TIMEOUT_MS);
                htf.sya("SeqSwitchLayoutManager", th);
            }
        }
    }

    @Override // com.bytedance.sdk.openadsdk.activity.single.sya
    public void ycx(fby fbyVar, boolean z, boolean z2, boolean z3, int i2) {
        lud ludVarXkz;
        fby fbyVar2 = this.dy;
        if ((fbyVar2 == null || fbyVar2 == fbyVar) && (ludVarXkz = xkz()) != null) {
            zb.lud ludVar = new zb.lud(i2, fbyVar != null ? fbyVar.dv() : null);
            ludVar.ycx.putBoolean("isSkip", z);
            ludVar.ycx.putBoolean("force", z2);
            ludVar.ycx.putBoolean("isFromLandingPage", z3);
            ycx(this.dy, ludVarXkz, ludVar);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.activity.single.sya
    public void zb(Activity activity) {
        super.zb(activity);
        fby fbyVar = this.dy;
        if (fbyVar != null) {
            fbyVar.ycx(activity);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.activity.single.sya
    public void ycx(ycx ycxVar, boolean z) {
        zb.AbstractC0086zb abstractC0086zb;
        super.ycx(ycxVar, z);
        if (ycxVar == null || ycxVar != this.dy || (abstractC0086zb = this.ry) == null) {
            return;
        }
        abstractC0086zb.zb(z);
    }

    @Override // com.bytedance.sdk.openadsdk.activity.single.sya
    public void ycx(fby fbyVar) {
        zb.AbstractC0086zb abstractC0086zb;
        super.ycx(fbyVar);
        if (fbyVar == null) {
            return;
        }
        fbyVar.toString();
        if (fbyVar.ok && (abstractC0086zb = this.ry) != null) {
            abstractC0086zb.lt();
        }
        fby fbyVarRy = ry();
        if (fbyVarRy instanceof ycx) {
            com.bytedance.sdk.openadsdk.component.reward.ycx.zb zbVarDv = fbyVarRy.dv();
            if (zbVarDv == null || !com.bytedance.sdk.openadsdk.core.model.htf.lt(zbVarDv.zb)) {
                ((ycx) fbyVarRy).thx();
            }
        }
    }

    @Override // com.bytedance.sdk.openadsdk.activity.single.sya
    public void ycx(fby fbyVar, boolean z) {
        zb.AbstractC0086zb abstractC0086zb;
        super.ycx(fbyVar, z);
        if (fbyVar == null) {
            return;
        }
        fbyVar.toString();
        if (!fbyVar.ok || (abstractC0086zb = this.ry) == null) {
            return;
        }
        abstractC0086zb.ycx(z);
    }

    @Override // com.bytedance.sdk.openadsdk.activity.single.sya
    public void ycx(View view) {
        super.ycx(view);
        if (view.getParent() != null) {
            return;
        }
        view.setVisibility(4);
        this.ea.addView(view, 0);
    }

    @Override // com.bytedance.sdk.openadsdk.activity.single.sya
    public void ycx(View view, boolean z) {
        super.ycx(view, z);
        if (view.getParent() == null && this.ea != null) {
            view.setVisibility(4);
            int childCount = this.ea.getChildCount();
            com.bytedance.sdk.openadsdk.core.lt.sya syaVar = this.ea;
            if (z) {
                syaVar.addView(view, 0);
            } else {
                syaVar.addView(view, childCount - 1);
            }
        }
    }

    @Override // com.bytedance.sdk.openadsdk.activity.single.sya
    public boolean ycx(fby fbyVar, int i2) {
        return i2 == this.ul.size() - 1 && this.ul.get(i2) != null && (this.ul.get(i2) instanceof lud);
    }

    @Override // com.bytedance.sdk.openadsdk.activity.single.sya
    public void ycx(boolean z) {
        super.ycx(z);
        fby fbyVar = this.dy;
        if (fbyVar != null) {
            fbyVar.sya(z);
        }
    }
}
