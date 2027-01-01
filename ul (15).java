package com.bytedance.sdk.openadsdk.component.reward.sya;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.Nullable;
import com.bytedance.sdk.component.utils.htf;
import com.bytedance.sdk.openadsdk.activity.TTRewardWebActivity;
import com.bytedance.sdk.openadsdk.activity.single.TTRewardExpressVideoActivity;
import com.bytedance.sdk.openadsdk.component.reward.ok;
import com.bytedance.sdk.openadsdk.core.av;
import com.bytedance.sdk.openadsdk.core.model.tn;
import com.bytedance.sdk.openadsdk.core.pmi;
import com.bytedance.sdk.openadsdk.core.syc;
import com.bytedance.sdk.openadsdk.dj.jc;
import com.bytedance.sdk.openadsdk.oem.IPBroadcastReceiver;
import com.bytedance.sdk.openadsdk.utils.yzp;
import com.facebook.AccessToken;
import defpackage.yz0;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public class ul extends zb implements lt {
    private static com.bytedance.sdk.openadsdk.ycx.lud.ycx htf;
    public com.bytedance.sdk.openadsdk.component.reward.sya.zb.lt pmi;
    private long thx;
    private String tn;
    private com.bytedance.sdk.openadsdk.ycx.lud.ycx uh;
    private String wwx;

    public ul(Activity activity, Context context, tn tnVar, String str, ViewGroup viewGroup, String str2, boolean z) {
        super(activity, context, tnVar, str, viewGroup, str2, z);
        this.thx = System.currentTimeMillis();
    }

    private void sya(final boolean z, final int i2, final String str, final int i3, final String str2, final int i4, final tn tnVar) {
        StringBuilder sb = new StringBuilder("invoke callback onRewardVerify: ");
        sb.append(z);
        sb.append(", ");
        sb.append(i2);
        sb.append(", ");
        yz0.l(i3, str, ", ", ", ", sb);
        sb.append(str2);
        sb.append("; ");
        sb.append(this);
        htf.ycx("UnifyRewardBundle", sb.toString());
        yzp.ycx(new Runnable() { // from class: com.bytedance.sdk.openadsdk.component.reward.sya.ul.4
            @Override // java.lang.Runnable
            public void run() {
                ul.this.ycx(z, i2, str, i3, str2, i4, tnVar);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void uh() {
        com.bytedance.sdk.openadsdk.core.model.ycx ycxVarDj;
        tn tnVar = this.lud;
        if (tnVar == null || (ycxVarDj = tnVar.dj()) == null || !ycxVarDj.lt()) {
            return;
        }
        final tn tnVarUl = ycxVarDj.ul();
        List<tn> listLud = ycxVarDj.lud();
        if (listLud != null) {
            Iterator<tn> it = listLud.iterator();
            while (it.hasNext()) {
                IPBroadcastReceiver.zb(this.ry, it.next());
            }
        }
        tnVarUl.htf(1);
        Context contextYcx = this.dj;
        if (contextYcx == null) {
            contextYcx = this.ry;
        }
        if (contextYcx == null) {
            contextYcx = pmi.ycx();
        }
        Intent intent = new Intent(contextYcx, (Class<?>) TTRewardExpressVideoActivity.class);
        if (com.bytedance.sdk.openadsdk.core.model.htf.lud(this.lud)) {
            this.lud.ycx(7, 8);
            if (this.lud.ci() != null) {
                this.lud.ci().dj("");
            }
            intent.putExtra("extra_conversion_link", 5);
        }
        com.bytedance.sdk.openadsdk.component.reward.ycx.sya.ycx(intent, this.dj, this.sya, ycxVarDj, this.ycx);
        intent.putExtra("media_extra", this.wwx);
        intent.putExtra(AccessToken.USER_ID_KEY, this.tn);
        intent.putExtra("start_show_time", SystemClock.elapsedRealtime());
        intent.putExtra("enable_new_arch", this.dy);
        if (this.dy) {
            av.ycx().ycx(this.ycx, this.uh);
        } else {
            av.ycx().ycx(this.uh);
        }
        this.uh = null;
        intent.putExtra("back_up", true);
        if (com.bytedance.sdk.openadsdk.dv.lud.ycx("start_activity_async", 0) == 1) {
            com.bytedance.sdk.openadsdk.pmi.sya.ycx(new com.bytedance.sdk.openadsdk.pmi.dj() { // from class: com.bytedance.sdk.openadsdk.component.reward.sya.ul.2
                @Override // com.bytedance.sdk.openadsdk.pmi.dj
                public com.bytedance.sdk.openadsdk.pmi.zb.ycx ycx() {
                    com.bytedance.sdk.openadsdk.pmi.zb.ycx ycxVar = new com.bytedance.sdk.openadsdk.pmi.zb.ycx();
                    ycxVar.zb("start_activity");
                    ycxVar.dj("rewarded_video");
                    return ycxVar;
                }
            });
        }
        com.bytedance.sdk.component.utils.zb.ycx(contextYcx, intent, new com.bytedance.sdk.component.utils.zb.InterfaceC0077zb() { // from class: com.bytedance.sdk.openadsdk.component.reward.sya.ul.3
            @Override // com.bytedance.sdk.component.utils.zb.InterfaceC0077zb
            public void ycx(Throwable th) {
                jc.ycx(tnVarUl, "show_ad_fail", ul.this.lt, "activity_start_fail");
            }

            @Override // com.bytedance.sdk.component.utils.zb.InterfaceC0077zb
            public void ycx() {
            }
        }, true);
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.sya.zb
    public void dy() {
        com.bytedance.sdk.openadsdk.ycx.lud.ycx ycxVar = this.uh;
        if (ycxVar != null) {
            ycxVar.zb();
        } else {
            jc.ycx(this.lud, "close", 0);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.sya.zb
    public void fby() {
        super.fby();
        if (this.xkz.get()) {
            wie();
        }
        ycx(this.dj.isFinishing(), this.dj.isChangingConfigurations());
        if (this.dy) {
            return;
        }
        this.uh = null;
    }

    public void finalize() throws Throwable {
        super.finalize();
        if (this.dy) {
            return;
        }
        htf = null;
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.sya.zb
    public void lt() {
        super.lt();
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.sya.zb
    public void lud() {
        this.ul.ycx((lt) this);
        super.lud();
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.sya.zb
    public void ok() {
        com.bytedance.sdk.openadsdk.ycx.lud.ycx ycxVar = this.uh;
        if (ycxVar != null) {
            ycxVar.ycx();
        } else {
            jc.ycx(this.lud, "show", 0);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.sya.zb, com.bytedance.sdk.openadsdk.api.PAGExpressAdWrapperListener
    public void onRenderFail(View view, String str, int i2) {
        super.onRenderFail(view, str, i2);
        syc.sya().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.component.reward.sya.ul.1
            @Override // java.lang.Runnable
            public void run() {
                com.bytedance.sdk.openadsdk.component.reward.ycx.ycx ycxVar = ul.this.jc;
                if (ycxVar != null) {
                    ycxVar.lud();
                }
                ul.this.uh();
                Activity activity = ul.this.dj;
                if (activity == null || activity.isFinishing()) {
                    return;
                }
                Activity activity2 = ul.this.dj;
                if (activity2 instanceof TTRewardWebActivity) {
                    ((TTRewardWebActivity) activity2).zb();
                }
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.sya.zb
    public void ry() {
        com.bytedance.sdk.openadsdk.ycx.lud.ycx ycxVar = this.uh;
        if (ycxVar != null) {
            ycxVar.onAdClicked();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.sya.zb
    public void xkz() {
        super.xkz();
        com.bytedance.sdk.openadsdk.component.reward.sya.zb.lt ltVar = this.pmi;
        if (ltVar != null) {
            ltVar.ycx(this.syc, (int) (System.currentTimeMillis() - this.syc), this.lud, 14);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.sya.zb
    public void ycx(@Nullable Bundle bundle) {
        super.ycx(bundle);
        Intent intent = this.dj.getIntent();
        if (intent != null) {
            this.wwx = intent.getStringExtra("media_extra");
            this.tn = intent.getStringExtra(AccessToken.USER_ID_KEY);
        }
        com.bytedance.sdk.openadsdk.component.reward.sya.zb.lt ltVar = new com.bytedance.sdk.openadsdk.component.reward.sya.zb.lt(this.lud, this.dj, this.tn, this.wwx);
        this.pmi = ltVar;
        ltVar.ycx(this);
        if (bundle != null) {
            this.pmi.zb();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.sya.zb
    public void zb(Bundle bundle) {
        if (!this.dy) {
            htf = this.uh;
        }
        super.zb(bundle);
        com.bytedance.sdk.openadsdk.component.reward.sya.zb.lt ltVar = this.pmi;
        if (ltVar != null) {
            ltVar.ycx();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.sya.lt
    public void zb(boolean z, int i2, String str, int i3, String str2, int i4, tn tnVar) {
        sya(z, i2, str, i3, str2, i4, tnVar);
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.sya.zb
    public void ycx(boolean z, int i2, String str, int i3, String str2, int i4, tn tnVar) {
        com.bytedance.sdk.openadsdk.ycx.lud.ycx ycxVar = this.uh;
        if (ycxVar != null) {
            ycxVar.ycx(z, i2, str, i3, str2);
            ok.ycx(this.lud, z, i4);
        }
    }

    public void ycx(boolean z, boolean z2) {
        if (!this.dy || TextUtils.isEmpty(this.ycx)) {
            return;
        }
        av.ycx().ycx(this.ycx, z, z2);
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.sya.lt
    public void ycx(long j, int i2, tn tnVar) {
        com.bytedance.sdk.openadsdk.component.reward.sya.zb.lt ltVar = this.pmi;
        if (ltVar != null) {
            ltVar.ycx(j, i2, tnVar, 13);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.sya.zb
    public void sya(Bundle bundle) {
        super.sya(bundle);
        if (this.dy) {
            this.uh = (com.bytedance.sdk.openadsdk.ycx.lud.ycx) av.ycx().ycx(this.ycx, com.bytedance.sdk.openadsdk.ycx.lud.ycx.class);
            return;
        }
        com.bytedance.sdk.openadsdk.ycx.lud.ycx ycxVarZb = av.ycx().zb();
        this.uh = ycxVarZb;
        if (ycxVarZb != null || bundle == null) {
            return;
        }
        this.uh = htf;
        htf = null;
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.sya.zb
    public void sya() {
        super.sya();
    }
}
