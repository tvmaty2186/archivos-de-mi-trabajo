package com.bytedance.sdk.openadsdk.component.ycx;

import android.content.Context;
import android.util.SparseArray;
import android.view.View;
import androidx.annotation.NonNull;
import com.bytedance.sdk.openadsdk.core.model.tn;
import com.bytedance.sdk.openadsdk.core.sya.sya;
import com.bytedance.sdk.openadsdk.oty.zb.lud;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public class ycx extends com.bytedance.sdk.openadsdk.core.sya.ycx {
    private final com.bytedance.sdk.openadsdk.component.fby.ycx ycx;

    public ycx(@NonNull Context context, @NonNull tn tnVar, @NonNull String str, int i2, com.bytedance.sdk.openadsdk.component.fby.ycx ycxVar) {
        super(context, tnVar, str, i2);
        this.ycx = ycxVar;
    }

    @Override // com.bytedance.sdk.openadsdk.core.sya.ycx, com.bytedance.sdk.openadsdk.core.sya.zb, com.bytedance.sdk.openadsdk.core.sya.sya
    public void ycx(View view, float f, float f2, float f3, float f4, SparseArray<sya.ycx> sparseArray, boolean z) {
        if (view.getTag() == "open_ad_click_button_tag") {
            ycx("click_bar");
        } else {
            ycx("click_material");
        }
        HashMap map = new HashMap();
        map.put("duration", Long.valueOf(this.ycx.sya()));
        ycx(map);
        super.ycx(view, f, f2, f3, f4, sparseArray, z);
        lud.ycx(((com.bytedance.sdk.openadsdk.core.sya.zb) this).lt, 9);
    }
}
