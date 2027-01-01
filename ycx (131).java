package com.bytedance.sdk.openadsdk.core.jc.ycx;

import android.app.Activity;
import android.content.Context;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.api.PAGExpressAdWrapperListener;
import com.bytedance.sdk.openadsdk.core.jc.dv;
import com.bytedance.sdk.openadsdk.core.jc.jc;
import com.bytedance.sdk.openadsdk.core.jc.jw;
import com.bytedance.sdk.openadsdk.core.jc.lud;
import com.bytedance.sdk.openadsdk.core.model.tn;
import com.bytedance.sdk.openadsdk.utils.dc;
import com.bytedance.sdk.openadsdk.utils.oby;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public class ycx {
    protected String dj;
    private PAGExpressAdWrapperListener ea;
    protected Context fby;
    private com.bytedance.sdk.openadsdk.thx.ycx.ycx.sya jc;
    protected AdSlot jw;
    protected float lt;
    protected float lud;
    private com.bytedance.sdk.openadsdk.component.reward.sya.zb ok;
    protected ViewGroup sya;
    protected Activity ul;
    protected dv ycx;
    protected tn zb;

    public ycx(ViewGroup viewGroup, tn tnVar, String str, Activity activity, Context context, com.bytedance.sdk.openadsdk.component.reward.sya.zb zbVar) {
        this.sya = viewGroup;
        this.zb = tnVar;
        this.dj = str;
        this.ul = activity;
        this.fby = context;
        this.ok = zbVar;
    }

    public void dj() {
        dv dvVar = this.ycx;
        if (dvVar != null) {
            dvVar.ok();
        }
    }

    public void lt() {
        dv dvVar = this.ycx;
        if (dvVar != null) {
            dvVar.ry();
        }
    }

    public void lud() {
        dv dvVar = this.ycx;
        if (dvVar != null) {
            dvVar.ea();
        }
    }

    public void sya() {
        Activity activity = this.ul;
        tn tnVar = this.zb;
        String str = this.dj;
        jc jcVar = new jc(activity, tnVar, str, oby.ycx(str));
        jcVar.ycx(new com.bytedance.sdk.openadsdk.core.sya.zb.ycx() { // from class: com.bytedance.sdk.openadsdk.core.jc.ycx.ycx.1
            @Override // com.bytedance.sdk.openadsdk.core.sya.zb.ycx
            public void ycx(View view, int i2) {
                ycx.this.ok.jc();
            }
        });
        HashMap map = new HashMap();
        map.put("click_scence", 1);
        jcVar.ycx(map);
        Activity activity2 = this.ul;
        tn tnVar2 = this.zb;
        String str2 = this.dj;
        jw jwVar = new jw(activity2, tnVar2, str2, oby.ycx(str2)) { // from class: com.bytedance.sdk.openadsdk.core.jc.ycx.ycx.2
            @Override // com.bytedance.sdk.openadsdk.core.sya.ycx, com.bytedance.sdk.openadsdk.core.sya.zb, com.bytedance.sdk.openadsdk.core.sya.sya
            public void ycx(View view, float f, float f2, float f3, float f4, SparseArray<com.bytedance.sdk.openadsdk.core.sya.sya.ycx> sparseArray, boolean z) {
                super.ycx(view, f, f2, f3, f4, sparseArray, z);
            }
        };
        jwVar.ycx(new com.bytedance.sdk.openadsdk.core.sya.zb.ycx() { // from class: com.bytedance.sdk.openadsdk.core.jc.ycx.ycx.3
            @Override // com.bytedance.sdk.openadsdk.core.sya.zb.ycx
            public void ycx(View view, int i2) {
                ycx.this.ok.jc();
            }
        });
        HashMap map2 = new HashMap();
        map2.put("click_scence", 1);
        jwVar.ycx(map2);
        ycx(jcVar, jwVar);
    }

    public boolean ul() {
        dv dvVar = this.ycx;
        if (dvVar != null) {
            return dvVar.syc();
        }
        return false;
    }

    public void ycx(float[] fArr, boolean z) {
        int iZb;
        int iZb2;
        dv dvVar = this.ycx;
        if (dvVar == null) {
            return;
        }
        dvVar.setExpressInteractionListener(this.ea);
        sya();
        if (!z || fArr == null || fArr.length < 2 || fArr[0] <= 0.0f || fArr[1] <= 0.0f) {
            iZb = -1;
            iZb2 = -1;
        } else {
            iZb = dc.zb(this.sya.getContext(), fArr[0]);
            iZb2 = dc.zb(this.sya.getContext(), fArr[1]);
        }
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(iZb, iZb2);
        layoutParams.gravity = 17;
        this.sya.addView(this.ycx, layoutParams);
        this.ycx.thx();
        this.ycx.ea();
    }

    public dv zb() {
        return this.ycx;
    }

    public void ycx(float[] fArr) {
        if (fArr == null || fArr.length != 2) {
            return;
        }
        ycx(fArr[0], fArr[1]);
    }

    public void ycx(float f, float f2) {
        this.lud = f;
        this.lt = f2;
        this.jw = new AdSlot.Builder().setCodeId(String.valueOf(this.zb.ksy())).setExpressViewAcceptedSize(this.lud, this.lt).build();
        this.ycx = new dv(this.ul, this.fby, this.zb, this.jw, this.dj);
    }

    public void ycx(PAGExpressAdWrapperListener pAGExpressAdWrapperListener) {
        this.ea = pAGExpressAdWrapperListener;
    }

    public void ycx(lud ludVar) {
        this.ycx.setDislikeClickListener(ludVar);
    }

    public void ycx(jc jcVar, jw jwVar) {
        tn tnVar;
        if (this.ycx == null || (tnVar = this.zb) == null) {
            return;
        }
        this.jc = ycx(tnVar);
        jcVar.zb(this.ycx);
        jcVar.ycx(this.jc);
        this.ycx.setClickListener(jcVar);
        jwVar.zb(this.ycx);
        jwVar.ycx(this.jc);
        this.ycx.setClickCreativeListener(jwVar);
    }

    private com.bytedance.sdk.openadsdk.thx.ycx.ycx.sya ycx(tn tnVar) {
        if (tnVar.liq() == 4) {
            return com.bytedance.sdk.openadsdk.thx.ycx.ycx.dj.ycx(this.ul, this.dj);
        }
        return null;
    }
}
