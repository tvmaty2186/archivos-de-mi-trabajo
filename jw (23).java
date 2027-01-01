package com.bytedance.sdk.openadsdk.core.jc;

import android.content.Context;
import android.util.SparseArray;
import android.view.View;
import androidx.annotation.NonNull;
import com.bytedance.sdk.openadsdk.utils.dc;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public class jw extends com.bytedance.sdk.openadsdk.core.sya.ycx {
    public jw(@NonNull Context context, @NonNull com.bytedance.sdk.openadsdk.core.model.tn tnVar, @NonNull String str, int i2) {
        super(context, tnVar, str, i2);
    }

    /* JADX WARN: Code duplicated, block: B:9:0x003d  */
    @Override // com.bytedance.sdk.openadsdk.core.sya.zb
    public com.bytedance.sdk.openadsdk.core.model.ok ycx(float f, float f2, float f3, float f4, SparseArray<com.bytedance.sdk.openadsdk.core.sya.sya.ycx> sparseArray, long j, long j2, View view, String str, float f5, int i2, float f6, int i3, JSONObject jSONObject, JSONObject jSONObject2) {
        float fZb;
        float fZb2;
        float fZb3;
        long j3;
        long j4;
        int[] iArrYcx = dc.ycx(view);
        if (iArrYcx == null || iArrYcx.length != 2) {
            fZb = f2;
            fZb2 = f3;
            fZb3 = f4;
        } else {
            int i4 = iArrYcx[0];
            int i5 = iArrYcx[1];
            if (this.uh == 0) {
                f = (dc.zb(((com.bytedance.sdk.openadsdk.core.sya.zb) this).dj, f) + i4) - 0.5f;
                fZb = (dc.zb(((com.bytedance.sdk.openadsdk.core.sya.zb) this).dj, f2) + i5) - 0.5f;
                fZb2 = (dc.zb(((com.bytedance.sdk.openadsdk.core.sya.zb) this).dj, f3) + i4) - 0.5f;
                fZb3 = (dc.zb(((com.bytedance.sdk.openadsdk.core.sya.zb) this).dj, f4) + i5) - 0.5f;
            } else {
                fZb = f2;
                fZb2 = f3;
                fZb3 = f4;
            }
        }
        com.bytedance.sdk.openadsdk.core.model.dy dyVar = ((com.bytedance.sdk.openadsdk.core.sya.zb) this).lud;
        if (dyVar != null) {
            j3 = dyVar.lud;
            j4 = dyVar.lt;
        } else {
            j3 = j;
            j4 = j2;
        }
        this.uh = 0;
        return new com.bytedance.sdk.openadsdk.core.model.ok.ycx().lt(f).lud(fZb).dj(fZb2).sya(fZb3).zb(j3).ycx(j4).ycx(iArrYcx).zb(dc.sya(view)).dj(this.hf).lud(this.tru).lt(this.bhi).zb(com.bytedance.sdk.openadsdk.core.jc.zb().ycx() ? 1 : 2).ycx(sparseArray).ycx(str).ycx(f5).sya(i2).zb(f6).ycx(i3).ycx(jSONObject).zb(jSONObject2).ycx();
    }

    public void ycx(com.bytedance.sdk.openadsdk.core.model.dy dyVar) {
        ((com.bytedance.sdk.openadsdk.core.sya.zb) this).lud = dyVar;
    }
}
