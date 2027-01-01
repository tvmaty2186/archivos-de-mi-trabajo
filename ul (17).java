package com.bytedance.sdk.openadsdk.component.reward.ycx;

import android.app.Activity;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.api.PAGExpressAdWrapperListener;
import com.bytedance.sdk.openadsdk.core.model.tn;
import com.bytedance.sdk.openadsdk.utils.oby;
import com.vungle.ads.internal.protos.Sdk;
import java.util.Arrays;
import java.util.HashMap;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public class ul {

    @NonNull
    private zb ycx;
    private boolean zb;

    public ul(zb zbVar) {
        this.ycx = zbVar;
    }

    private void zb() {
        com.bytedance.sdk.openadsdk.activity.single.fby fbyVar;
        zb zbVar = this.ycx;
        Activity activity = zbVar.yzp;
        tn tnVar = zbVar.zb;
        String str = zbVar.lud;
        com.bytedance.sdk.openadsdk.core.jc.jc jcVar = new com.bytedance.sdk.openadsdk.core.jc.jc(activity, tnVar, str, oby.ycx(str)) { // from class: com.bytedance.sdk.openadsdk.component.reward.ycx.ul.3
            @Override // com.bytedance.sdk.openadsdk.core.sya.zb, com.bytedance.sdk.openadsdk.core.sya.sya
            public void ycx(View view, float f, float f2, float f3, float f4, SparseArray<com.bytedance.sdk.openadsdk.core.sya.sya.ycx> sparseArray, boolean z) {
                super.ycx(view, f, f2, f3, f4, sparseArray, z);
            }
        };
        jcVar.ycx(new com.bytedance.sdk.openadsdk.core.sya.zb.ycx() { // from class: com.bytedance.sdk.openadsdk.component.reward.ycx.ul.4
            @Override // com.bytedance.sdk.openadsdk.core.sya.zb.ycx
            public void ycx(View view, int i2) {
                ul.this.ycx.dwi.rmy();
            }
        });
        HashMap map = new HashMap();
        map.put("click_scence", 1);
        zb zbVar2 = this.ycx;
        if (zbVar2.sg && (fbyVar = zbVar2.uu) != null) {
            int i2 = fbyVar.ea + 1;
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("ad_show_order", i2);
                map.put("pag_json_data", jSONObject.toString());
            } catch (Throwable th) {
                com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48erThU4CibF/J7wpdLxVnCHKEmWukohw==", "aes6lBG4T9KMRvJFnAOlO0jDLJsCu2zV", "SOs5tg+1asysQ8RJiR+lOkg=", Sdk.SDKError.Reason.BLACK_SCREEN_DETECTION_ERROR_VALUE);
            }
        }
        jcVar.ycx(map);
        zb zbVar3 = this.ycx;
        Activity activity2 = zbVar3.yzp;
        tn tnVar2 = zbVar3.zb;
        String str2 = zbVar3.lud;
        com.bytedance.sdk.openadsdk.core.jc.jw jwVar = new com.bytedance.sdk.openadsdk.core.jc.jw(activity2, tnVar2, str2, oby.ycx(str2)) { // from class: com.bytedance.sdk.openadsdk.component.reward.ycx.ul.5
            @Override // com.bytedance.sdk.openadsdk.core.sya.ycx, com.bytedance.sdk.openadsdk.core.sya.zb, com.bytedance.sdk.openadsdk.core.sya.sya
            public void ycx(View view, float f, float f2, float f3, float f4, SparseArray<com.bytedance.sdk.openadsdk.core.sya.sya.ycx> sparseArray, boolean z) {
                HashMap map2 = new HashMap();
                map2.put("duration", Long.valueOf(ul.this.ycx.thx.ry()));
                if (ul.this.ycx.uu != null) {
                    ul.this.ycx.uu.ycx(map2, f, f2);
                }
                ycx(map2);
                super.ycx(view, f, f2, f3, f4, sparseArray, z);
                ul.this.ycx.thx.sz();
            }
        };
        jwVar.ycx(new com.bytedance.sdk.openadsdk.core.sya.zb.ycx() { // from class: com.bytedance.sdk.openadsdk.component.reward.ycx.ul.6
            @Override // com.bytedance.sdk.openadsdk.core.sya.zb.ycx
            public void ycx(View view, int i3) {
                ul.this.ycx.dwi.rmy();
            }
        });
        HashMap map2 = new HashMap();
        map2.put("click_scence", 1);
        jwVar.ycx(map2);
        this.ycx.dv.ycx(jcVar, jwVar);
    }

    public void ycx(float[] fArr) {
        com.bytedance.sdk.openadsdk.component.reward.view.jw jwVar;
        this.zb = true;
        Arrays.toString(fArr);
        AdSlot adSlotBuild = new AdSlot.Builder().setCodeId(String.valueOf(this.ycx.zb.ksy())).setExpressViewAcceptedSize(fArr[0], fArr[1]).build();
        zb zbVar = this.ycx;
        zbVar.dv.ycx(adSlotBuild, zbVar.kgy.dy);
        zb zbVar2 = this.ycx;
        ry ryVar = zbVar2.xz;
        if (ryVar != null && (jwVar = zbVar2.dv) != null) {
            ryVar.ycx(jwVar.ycx());
        }
        this.ycx.dv.ycx(new com.bytedance.sdk.openadsdk.core.jc.dy() { // from class: com.bytedance.sdk.openadsdk.component.reward.ycx.ul.1
            @Override // com.bytedance.sdk.openadsdk.core.jc.dy
            public long dj() {
                return ul.this.ycx.thx.ycx();
            }

            @Override // com.bytedance.sdk.openadsdk.core.jc.dy
            public void lt() {
                ul.this.ycx.bhi.ycx(ul.this.ycx.ur);
            }

            @Override // com.bytedance.sdk.openadsdk.core.jc.dy
            public int lud() {
                if (ul.this.ycx.dv.sya()) {
                    return 4;
                }
                if (ul.this.ycx.dv.dj()) {
                    return 5;
                }
                if (ul.this.ycx.thx.jc()) {
                    return 1;
                }
                if (ul.this.ycx.thx.lt()) {
                    return 2;
                }
                ul.this.ycx.thx.jw();
                return 3;
            }

            @Override // com.bytedance.sdk.openadsdk.core.jc.dy
            public long sya() {
                return ul.this.ycx.thx.xkz();
            }

            @Override // com.bytedance.sdk.openadsdk.core.jc.dy
            public void ycx(int i2) {
                if (i2 != 1) {
                    if (i2 == 2) {
                        ul.this.ycx.thx.ifb();
                        return;
                    }
                    if (i2 == 3) {
                        ul.this.ycx.thx.ycx(ul.this.ycx.dwi);
                        return;
                    } else if (i2 == 4) {
                        ul.this.ycx.thx.uh();
                        return;
                    } else if (i2 != 5) {
                        return;
                    }
                }
                if (ul.this.ycx.thx.lt() || ul.this.ycx.thx.jw()) {
                    return;
                }
                ul.this.ycx.dwi.ycx(0L, false);
            }

            @Override // com.bytedance.sdk.openadsdk.core.jc.dy
            public void zb() {
                if (ul.this.ycx.kgy == null || ul.this.ycx.kgy.jc() == null) {
                    return;
                }
                ul.this.ycx.kgy.jc().performClick();
            }

            @Override // com.bytedance.sdk.openadsdk.core.jc.dy
            public boolean zb(JSONObject jSONObject) {
                return com.bytedance.sdk.openadsdk.component.reward.zb.ycx(ul.this.ycx);
            }

            @Override // com.bytedance.sdk.openadsdk.core.jc.dy
            public void zb(int i2) {
                ul.this.ycx.rl = i2;
            }

            @Override // com.bytedance.sdk.openadsdk.core.jc.dy
            public void ycx() {
                ul.this.ycx.xz.dj();
            }

            @Override // com.bytedance.sdk.openadsdk.core.jc.dy
            public void ycx(String str, JSONObject jSONObject) {
                if (ul.this.ycx == null || ul.this.ycx.dwi == null) {
                    return;
                }
                ul.this.ycx.dwi.ycx(str, jSONObject);
            }

            @Override // com.bytedance.sdk.openadsdk.core.jc.dy
            public boolean ycx(JSONObject jSONObject) {
                if (ul.this.ycx == null || ul.this.ycx.thx == null) {
                    return false;
                }
                return ul.this.ycx.thx.ycx(jSONObject);
            }

            @Override // com.bytedance.sdk.openadsdk.core.jc.dy
            public void ycx(boolean z, String str) {
                if (ul.this.ycx.yi != z) {
                    ul.this.ycx.xz.ycx(str);
                }
            }

            @Override // com.bytedance.sdk.openadsdk.core.jc.dy
            public void ycx(int i2, String str) {
                ul.this.ycx.thx.ycx(i2, str);
            }

            @Override // com.bytedance.sdk.openadsdk.core.jc.dy
            public void ycx(int i2, com.bytedance.sdk.component.adexpress.zb.xkz xkzVar) {
                ul.this.ycx.kgy.ycx(i2, xkzVar);
            }
        });
        this.ycx.dv.ycx(new PAGExpressAdWrapperListener() { // from class: com.bytedance.sdk.openadsdk.component.reward.ycx.ul.2
            @Override // com.bytedance.sdk.openadsdk.api.PAGAdWrapperListener
            public void onAdClicked() {
                if (ul.this.ycx == null || ul.this.ycx.zb == null || !ul.this.ycx.zb.mu()) {
                    return;
                }
                ul.this.ycx.dwi.rmy();
            }

            @Override // com.bytedance.sdk.openadsdk.api.PAGExpressAdWrapperListener
            public void onRenderFail(View view, String str, int i2) {
                boolean z = -1024 == i2;
                ul.this.ycx.ycx(i2, str, z ? 1002 : 1001);
                ul.this.ycx.hf.ycx();
                if (z) {
                    return;
                }
                if (!ul.this.ycx.zb.uhs()) {
                    ul.this.ycx.rmf.ycx(true);
                    ul.this.ycx.rmf.lud();
                }
                ul.this.ycx.dv.lud().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.component.reward.ycx.ul.2.1
                    @Override // java.lang.Runnable
                    public void run() {
                        ul.this.ycx.ur.ycx(false, false, false, 90);
                    }
                });
                ul.this.ycx.kgy.xkz();
            }

            @Override // com.bytedance.sdk.openadsdk.api.PAGExpressAdWrapperListener
            public void onRenderSuccess(View view, float f, float f2) {
                com.bytedance.sdk.openadsdk.core.model.htf htfVar;
                if (!ul.this.ycx.zb.uhs()) {
                    boolean zJw = ul.this.ycx.dv.jw();
                    ul ulVar = ul.this;
                    if (zJw) {
                        ulVar.ycx.ur.ycx(true);
                        ul.this.ycx.thx.dj(false);
                    } else {
                        ulVar.ycx.thx.dj(true);
                    }
                    ul.this.ycx.kgy.zb(8);
                    ul.this.ycx.rmf.ycx(true);
                    ul.this.ycx.rmf.lud();
                    boolean zJw2 = ul.this.ycx.dv.jw();
                    ul ulVar2 = ul.this;
                    if (zJw2) {
                        ulVar2.ycx.dv.zb().setBackgroundColor(-16777216);
                        ul.this.ycx.ur.ycx(ul.this.ycx.kgy.lt());
                    } else if (ulVar2.ycx.zb.ci() != null && ul.this.ycx.ur.ycx()) {
                        ul.this.ycx.zr = true;
                    }
                }
                ul.this.ycx.ur.tn();
                if (com.bytedance.sdk.openadsdk.core.model.htf.sya(ul.this.ycx.zb) && (htfVar = ul.this.ycx.kgy.dy) != null) {
                    htfVar.sya();
                }
                ul.this.ycx.kgy.xkz();
            }

            @Override // com.bytedance.sdk.openadsdk.api.PAGExpressAdWrapperListener
            public void onAdDismissed() {
            }

            @Override // com.bytedance.sdk.openadsdk.api.PAGExpressAdWrapperListener
            public void onAdShow(View view, int i2) {
            }
        });
        zb();
        FrameLayout.LayoutParams layoutParams = (this.ycx.zb.uhs() || com.bytedance.sdk.openadsdk.core.ry.lt.ycx(this.ycx.zb.tx()) || com.bytedance.sdk.openadsdk.core.model.htf.sya(this.ycx.zb)) ? new FrameLayout.LayoutParams(-1, -1) : new FrameLayout.LayoutParams(-2, -2);
        layoutParams.gravity = 17;
        this.ycx.kgy.lt().addView(this.ycx.dv.ycx(), layoutParams);
        if (!this.ycx.dv.jw()) {
            this.ycx.ur.ycx(false);
        }
        this.ycx.dv.xkz();
    }

    public void ycx(tn tnVar) {
        com.bytedance.sdk.openadsdk.component.reward.view.jw jwVar = this.ycx.dv;
        if (jwVar != null) {
            com.bytedance.sdk.openadsdk.component.reward.view.sya syaVarYcx = jwVar.ycx();
            ViewParent parent = syaVarYcx.getParent();
            if (parent instanceof ViewGroup) {
                ((ViewGroup) parent).removeView(syaVarYcx);
            }
            this.ycx.kgy.lt().addView(syaVarYcx);
            if (!this.ycx.dv.jw()) {
                this.ycx.ur.ycx(false);
            }
            this.ycx.dv.ycx(tnVar);
            zb();
        }
    }

    public boolean ycx() {
        return this.zb;
    }

    public void ycx(@NonNull zb zbVar) {
        this.ycx = zbVar;
    }
}
