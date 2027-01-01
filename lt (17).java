package com.bytedance.sdk.openadsdk.component.reward.ycx;

import android.os.Message;
import android.text.TextUtils;
import com.bytedance.sdk.openadsdk.TTAdConstant;
import com.bytedance.sdk.openadsdk.core.kgy;
import com.bytedance.sdk.openadsdk.core.model.av;
import com.bytedance.sdk.openadsdk.core.model.tn;
import com.bytedance.sdk.openadsdk.utils.dv;
import com.vungle.ads.internal.protos.Sdk;
import java.util.HashMap;
import java.util.Objects;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public class lt {
    private ycx sya;
    private final zb ycx;
    private final com.bytedance.sdk.openadsdk.component.reward.view.ul zb;

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public interface ycx {
        void ycx(boolean z, boolean z2, boolean z3, com.bytedance.sdk.openadsdk.component.reward.zb.zb zbVar, int i2);
    }

    public lt(zb zbVar) {
        this.ycx = zbVar;
        this.zb = new com.bytedance.sdk.openadsdk.component.reward.view.ul(zbVar);
    }

    private int lt() {
        tn tnVar;
        zb zbVar = this.ycx;
        if (zbVar != null && (tnVar = zbVar.zb) != null) {
            int iEh = tnVar.eh();
            if (com.bytedance.sdk.openadsdk.core.pmi.dj() == null) {
                return -1;
            }
            int iYcx = com.bytedance.sdk.openadsdk.core.pmi.dj().ycx(this.ycx.zb.ksy());
            if (!ycx(iEh) && !ycx(iYcx)) {
                return Math.min(zb(iEh), zb(iYcx));
            }
        }
        return -1;
    }

    public void dj() {
        ycx(true);
    }

    public boolean lud() {
        return this.zb.lud();
    }

    public void sya() {
        this.zb.dj();
    }

    /* JADX WARN: Code duplicated, block: B:82:0x0163  */
    public void ycx(boolean z, boolean z2, boolean z3, com.bytedance.sdk.openadsdk.component.reward.zb.zb zbVar, int i2) {
        boolean zDj;
        if (this.ycx != null) {
            com.bytedance.sdk.openadsdk.lt.zb.ycx().ycx("videoForceBreak", this.ycx.zb);
            com.bytedance.sdk.openadsdk.oty.ycx.sya.zb(this.ycx.zb);
        }
        Objects.toString(zbVar);
        if (this.ycx.yzp.isFinishing() || zbVar == null) {
            return;
        }
        this.ycx.kgy.ry();
        if (z2) {
            this.ycx.ok.set(true);
        }
        zb zbVar2 = this.ycx;
        if (zbVar2.wr && !zbVar2.ry.get() && !com.bytedance.sdk.openadsdk.core.model.htf.xkz(this.ycx.zb) && !com.bytedance.sdk.openadsdk.core.model.htf.ok(this.ycx.zb) && (!com.bytedance.sdk.openadsdk.core.model.htf.zb(this.ycx.zb) || !this.ycx.ok.get() || !this.ycx.xkz.get())) {
            boolean zZb = com.bytedance.sdk.openadsdk.core.model.htf.zb(this.ycx.zb);
            if (com.bytedance.sdk.openadsdk.dv.lud.ycx("lp_fail_backup", 0) == 1) {
                zZb = zZb && !this.ycx.xkz.get();
            }
            if ((zZb && z3) || !zb(z2)) {
                return;
            }
            int iYcx = com.bytedance.sdk.openadsdk.dv.lud.ycx("lp_fail_backup", 0);
            zb zbVar3 = this.ycx;
            if (iYcx == 1) {
                zDj = com.bytedance.sdk.openadsdk.core.model.htf.dj(zbVar3.zb) && !this.ycx.xkz.get();
            } else {
                zDj = com.bytedance.sdk.openadsdk.core.model.htf.dj(zbVar3.zb);
            }
            if (zZb || zDj || com.bytedance.sdk.openadsdk.core.model.htf.fby(this.ycx.zb)) {
                this.ycx.xz.sya(false);
                zbVar.ry();
                return;
            }
        }
        if (this.ycx.yzp.isDestroyed() || this.ycx.yzp.isFinishing()) {
            return;
        }
        if (this.ycx.zb.uhs()) {
            com.bytedance.sdk.openadsdk.component.reward.view.jw jwVar = this.ycx.dv;
            com.bytedance.sdk.openadsdk.core.jc.sya brandBannerController = (jwVar == null || jwVar.ycx() == null) ? null : jwVar.ycx().getBrandBannerController();
            if (brandBannerController != null) {
                brandBannerController.zb();
            }
            this.ycx.yzp.finish();
            return;
        }
        ycx ycxVar = this.sya;
        if (ycxVar != null) {
            ycxVar.ycx(z, z2, z3, zbVar, i2);
            return;
        }
        this.ycx.thx.htf();
        this.ycx.rmf.wwx();
        this.ycx.jc.set(false);
        zb zbVar4 = this.ycx;
        if (zbVar4.bh) {
            com.bytedance.sdk.openadsdk.activity.single.fby fbyVar = zbVar4.uu;
            if (!(fbyVar instanceof com.bytedance.sdk.openadsdk.activity.single.lud) || fbyVar.yzp()) {
                this.ycx.ea.set(false);
            }
        } else {
            this.ycx.ea.set(false);
        }
        this.ycx.bhi.ycx();
        zb zbVar5 = this.ycx;
        zbVar5.xz.ycx(zbVar5.zb.kfb());
        if (this.ycx.jw.getAndSet(true)) {
            return;
        }
        if (!av.zb(this.ycx.zb) || !this.ycx.tx) {
            ycx(z, zbVar);
            return;
        }
        ycx(z, z2, z3, i2);
        this.ycx.kgy.lud(8);
        this.ycx.xz.sya(true);
        this.ycx.tn.jc();
        com.bytedance.sdk.openadsdk.core.syc.sya().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.component.reward.ycx.lt.1
            @Override // java.lang.Runnable
            public void run() {
                lt.this.ycx.kgy.sya();
                if (lt.this.ycx.dv != null) {
                    lt.this.ycx.dv.lt();
                }
            }
        });
    }

    public boolean zb(com.bytedance.sdk.openadsdk.component.reward.zb.zb zbVar) {
        boolean z;
        this.ycx.ul = lt();
        zb zbVar2 = this.ycx;
        int i2 = zbVar2.ul;
        if (zbVar2.zb.thx()) {
            return false;
        }
        zb zbVar3 = this.ycx;
        int i3 = zbVar3.ul;
        if (i3 != -1) {
            if (i3 >= 0) {
                zbVar3.pmi.set(false);
                Message messageObtain = Message.obtain();
                messageObtain.what = Sdk.SDKError.Reason.DNS_OVER_HTTP_FAILED_VALUE;
                zb zbVar4 = this.ycx;
                messageObtain.arg1 = zbVar4.ul;
                zbVar4.nji.sendMessage(messageObtain);
                if (!av.ul(this.ycx.zb)) {
                    z = true;
                }
            }
            z = false;
        } else if (zbVar3.uu == null && av.fby(zbVar3.zb) && this.ycx.rmf.ry()) {
            zbVar.thx();
            z = false;
        } else {
            zbVar.ry();
            z = true;
        }
        if (this.ycx.rmf.htf() ? false : z) {
            zb zbVar5 = this.ycx;
            if (zbVar5.giw == null || !zbVar5.ul()) {
                return true;
            }
            zb zbVar6 = this.ycx;
            zbVar6.giw.ycx(zbVar6, zbVar6.ul);
        }
        return true;
    }

    public void zb() {
        this.zb.sya();
    }

    private int zb(int i2) {
        if (i2 <= 1000) {
            return 1000;
        }
        return (i2 / 1000) * 1000;
    }

    private boolean zb(boolean z) {
        com.bytedance.sdk.openadsdk.component.reward.view.sya syaVarYcx;
        if (!com.bytedance.sdk.openadsdk.core.model.htf.sya(this.ycx.zb) || (syaVarYcx = this.ycx.dv.ycx()) == null || syaVarYcx.dj != 0 || z) {
            return true;
        }
        this.ycx.xz.sya(false);
        return false;
    }

    public void ycx() {
        this.zb.ycx();
    }

    public void ycx(com.bytedance.sdk.openadsdk.core.sya.lud ludVar) {
        this.zb.ycx(ludVar);
    }

    private boolean ycx(int i2) {
        return i2 < 0 || i2 > 20000;
    }

    private void ycx(boolean z, boolean z2, boolean z3, int i2) {
        int i3;
        HashMap map = new HashMap();
        if (this.ycx.rmf.tru()) {
            i3 = 1;
        } else {
            i3 = !this.ycx.rmf.xkz() ? -1 : 2;
        }
        map.put("webview_state", Integer.valueOf(i3));
        zb zbVar = this.ycx;
        com.bytedance.sdk.openadsdk.dj.sya.ycx(zbVar.zb, zbVar.lud, z, z2, z3, zbVar.yzp.isFinishing(), i2, map);
    }

    public void ycx(boolean z, com.bytedance.sdk.openadsdk.component.reward.zb.zb zbVar) {
        xkz xkzVar;
        this.ycx.syc.set(z);
        zbVar.ok();
        this.ycx.zb.wnd();
        this.ycx.xz.dj(false);
        this.ycx.xz.sya(false);
        this.ycx.rmf.tn();
        com.bytedance.sdk.openadsdk.core.model.htf htfVar = this.ycx.kgy.dy;
        if (htfVar != null) {
            htfVar.lud();
        }
        this.ycx.kgy.sya();
        com.bytedance.sdk.openadsdk.component.reward.view.jw jwVar = this.ycx.dv;
        if (jwVar != null) {
            jwVar.lt();
        }
        jw jwVar2 = this.ycx.tn;
        if (jwVar2 != null) {
            jwVar2.sya(jw.zb);
        }
        zb zbVar2 = this.ycx;
        boolean zIsEmpty = TextUtils.isEmpty(tn.ycx(zbVar2.oby, zbVar2.zb));
        zb zbVar3 = this.ycx;
        if (!zIsEmpty) {
            dv.ycx(zbVar3.yzp, av.ok(zbVar3.zb), this.ycx.zb, com.bytedance.sdk.openadsdk.dj.zb.ycx.sya, true);
            return;
        }
        if (tn.sya(zbVar3.zb) && (xkzVar = this.ycx.aeu) != null) {
            xkzVar.lt();
        }
        if (!tn.ycx(this.ycx.zb) && (tn.sya(this.ycx.zb) || !this.ycx.rmf.av())) {
            zb zbVar4 = this.ycx;
            if (tn.ycx(zbVar4.zb, zbVar4.rmf.tru(), this.ycx.rmf.xz(), this.ycx.aeu.ok(), this.ycx.rmf.dv())) {
                if (!tn.dj(this.ycx.zb) && !tn.sya(this.ycx.zb)) {
                    this.ycx.rmf.ycx(true, 0, (String) null);
                }
                zb(zbVar);
                ycx(zbVar);
                return;
            }
        }
        dj();
    }

    public void ycx(com.bytedance.sdk.openadsdk.component.reward.zb.zb zbVar) {
        boolean zSya = tn.sya(this.ycx.zb);
        zb zbVar2 = this.ycx;
        if (!zSya) {
            zbVar2.aeu.ycx(8);
            this.ycx.rmf.ycx(0);
            this.ycx.rmf.rmf();
        } else {
            zbVar2.rmf.ycx(8);
            this.ycx.aeu.ycx(0);
            this.ycx.aeu.ul();
        }
        boolean zOk = this.ycx.rmf.ok();
        zb zbVar3 = this.ycx;
        if (zOk) {
            zbVar3.kgy.lud(0);
            this.ycx.kgy.ycx(0);
        } else {
            zbVar3.kgy.lud(8);
        }
        this.ycx.kgy.ul();
        boolean zSya2 = tn.sya(this.ycx.zb);
        zb zbVar4 = this.ycx;
        if (zSya2) {
            zbVar4.nji.sendEmptyMessageDelayed(800, 100L);
            return;
        }
        zbVar4.rmf.ycx(zbVar4.yi, true);
        this.ycx.rmf.sya(true);
        this.ycx.rmf.zb(true);
        kgy kgyVarJw = this.ycx.rmf.jw();
        if (kgyVarJw != null) {
            kgyVarJw.ycx("prerender_page_show", (JSONObject) null);
        }
        if (!av.zb(this.ycx.zb)) {
            this.ycx.xz.sya(false);
        }
        com.bytedance.sdk.component.jw.fby fbyVarFby = this.ycx.rmf.fby();
        if (fbyVarFby == null || fbyVarFby.getWebView() == null) {
            return;
        }
        fbyVarFby.ry();
        fbyVarFby.getWebView().resumeTimers();
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public void ycx(boolean z) {
        if (!tn.dj(this.ycx.zb)) {
            this.ycx.rmf.ycx(false, TTAdConstant.DOWNLOAD_URL_CODE, "end_card_timeout");
        }
        this.ycx.rmf.zb(com.bytedance.sdk.openadsdk.core.ry.lt.ycx.sya.ycx() ? 1 : 0);
        this.ycx.rmf.ycx(8);
        this.ycx.aeu.ycx(8);
        this.ycx.kgy.lud(8);
        if (this.ycx.zb.wnd()) {
            if (!this.zb.ycx(this.ycx.thx)) {
                this.ycx.yzp.finish();
            }
        } else {
            com.bytedance.sdk.openadsdk.activity.single.fby fbyVar = this.ycx.uu;
            if (fbyVar != null) {
                this.zb.ycx(fbyVar.nji().jw());
            }
            this.zb.zb();
        }
        this.ycx.kgy.ul();
        if (z) {
            zb(this.ycx.ur);
        }
        this.ycx.xz.sya(false);
        zb zbVar = this.ycx;
        zbVar.hf.ycx(zbVar.zb.um());
    }

    public void ycx(ycx ycxVar) {
        this.sya = ycxVar;
    }
}
