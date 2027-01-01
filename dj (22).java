package com.bytedance.sdk.openadsdk.component.reward.sya.zb;

import android.R;
import android.app.Activity;
import android.os.SystemClock;
import android.view.View;
import com.bytedance.sdk.component.utils.htf;
import com.bytedance.sdk.openadsdk.core.model.tn;
import com.tapjoy.TJAdUnitConstants;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public class dj {
    private tn dj;
    private String lud;
    private Activity sya;
    private final com.bytedance.sdk.openadsdk.component.reward.sya.zb ycx;
    private com.bytedance.sdk.openadsdk.component.reward.sya.ycx zb;
    private final AtomicBoolean lt = new AtomicBoolean(false);
    private long ul = 0;

    public dj(com.bytedance.sdk.openadsdk.component.reward.sya.zb zbVar, Activity activity, tn tnVar, String str) {
        this.ycx = zbVar;
        this.sya = activity;
        this.dj = tnVar;
        this.lud = str;
    }

    public void ycx(boolean z, com.bytedance.sdk.openadsdk.dj.ul ulVar) {
        if (this.ycx == null) {
            return;
        }
        if (z || !this.lt.get() || this.ul <= 0) {
            this.ul = SystemClock.elapsedRealtime();
        } else {
            com.bytedance.sdk.openadsdk.dj.sya.ycx(String.valueOf(SystemClock.elapsedRealtime() - this.ul), this.dj, this.lud, ulVar);
            this.ul = 0L;
        }
    }

    public long zb() {
        return this.ul;
    }

    public void ycx(com.bytedance.sdk.openadsdk.component.reward.sya.ycx ycxVar) {
        this.zb = ycxVar;
    }

    public boolean ycx() {
        return this.lt.get();
    }

    public void ycx(final JSONObject jSONObject) {
        if (!this.lt.get() && this.lt.compareAndSet(false, true)) {
            final View viewFindViewById = this.sya.findViewById(R.id.content);
            if (viewFindViewById == null) {
                viewFindViewById = this.sya.getWindow().getDecorView();
            }
            viewFindViewById.post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.component.reward.sya.zb.dj.1
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        JSONObject jSONObject2 = jSONObject;
                        if (jSONObject2 == null) {
                            jSONObject2 = new JSONObject();
                        }
                        JSONObject jSONObject3 = new JSONObject();
                        jSONObject3.put(TJAdUnitConstants.String.WIDTH, viewFindViewById.getWidth());
                        jSONObject3.put(TJAdUnitConstants.String.HEIGHT, viewFindViewById.getHeight());
                        jSONObject3.put("alpha", viewFindViewById.getAlpha());
                        jSONObject2.put("root_view", jSONObject3.toString());
                        jSONObject2.put("dynamic_show_type", dj.this.dj.tx());
                    } catch (Throwable th) {
                        com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48erThU4CibF/J7wpdLxVnCBK4hXfdjmAKyaMCFWA==", "buAkkxqObNePWMNwjR+hL178acQ=", "Sfsj", 86);
                        htf.ycx("UnifyReportManager", "run: ", th);
                    }
                    dj.this.ycx(jSONObject, (JSONObject) null);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ycx(JSONObject jSONObject, JSONObject jSONObject2) {
        com.bytedance.sdk.openadsdk.dj.sya.ycx(this.dj, this.lud, jSONObject, jSONObject2);
        com.bytedance.sdk.openadsdk.component.reward.sya.ycx ycxVar = this.zb;
        if (ycxVar != null) {
            ycxVar.zb();
        }
    }

    public void ycx(boolean z, tn tnVar, String str) {
        if (tnVar != null && z && tnVar.mqm() && !tnVar.bhi()) {
            tnVar.ul(true);
            com.bytedance.sdk.openadsdk.dj.sya.ycx(tnVar, str, tnVar.wqq());
        }
    }
}
