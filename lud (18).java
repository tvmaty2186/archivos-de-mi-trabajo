package com.bytedance.sdk.openadsdk.component.reward.ycx;

import android.app.Activity;
import android.content.Context;
import android.util.SparseArray;
import android.view.View;
import com.bytedance.sdk.openadsdk.core.model.tn;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public class lud {
    private final Context dj;
    private boolean lt;
    private final Activity lud;
    private final String sya;
    com.bytedance.sdk.openadsdk.thx.ycx.ycx.sya ycx;
    private final tn zb;

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public interface ycx {
        void ycx(View view, float f, float f2, float f3, float f4, SparseArray<com.bytedance.sdk.openadsdk.core.sya.sya.ycx> sparseArray, int i2, int i3, int i4);

        void ycx(String str, JSONObject jSONObject);
    }

    public lud(tn tnVar, String str, Context context, Activity activity) {
        this.zb = tnVar;
        this.sya = str;
        this.dj = context;
        this.lud = activity;
    }

    private void dj() {
        if (this.zb.liq() == 4) {
            this.ycx = com.bytedance.sdk.openadsdk.thx.ycx.ycx.dj.ycx(this.dj, this.sya);
        }
        if (this.ycx == null) {
            this.ycx = com.bytedance.sdk.openadsdk.thx.ycx.ycx.dj.ycx(this.lud, this.sya);
        }
    }

    public com.bytedance.sdk.openadsdk.thx.ycx.ycx.sya sya() {
        return this.ycx;
    }

    public void ycx(View view, float f, float f2, float f3, float f4, SparseArray<com.bytedance.sdk.openadsdk.core.sya.sya.ycx> sparseArray, int i2, int i3, int i4, ycx ycxVar) {
        if (this.ycx == null) {
            ycxVar.ycx(view, f, f2, f3, f4, sparseArray, i2, i3, i4);
            return;
        }
        int id = view.getId();
        if (id == com.bytedance.sdk.openadsdk.utils.wie.ul) {
            ycxVar.ycx("click_play_star_level", null);
            return;
        }
        if (id == com.bytedance.sdk.openadsdk.utils.wie.lt) {
            ycxVar.ycx("click_play_star_nums", null);
        } else if (id == com.bytedance.sdk.openadsdk.utils.wie.lud) {
            ycxVar.ycx("click_play_source", null);
        } else if (id == com.bytedance.sdk.openadsdk.utils.wie.dj) {
            ycxVar.ycx("click_play_logo", null);
        }
    }

    public void zb() {
        com.bytedance.sdk.openadsdk.thx.ycx.ycx.sya syaVar = this.ycx;
        if (syaVar != null) {
            syaVar.ycx(this.zb);
        }
    }

    public void ycx() {
        if (this.lt) {
            return;
        }
        this.lt = true;
        dj();
    }
}
