package com.bytedance.sdk.openadsdk.core.sya;

import android.content.Context;
import android.util.SparseArray;
import android.view.View;
import androidx.annotation.NonNull;
import com.bytedance.sdk.openadsdk.core.model.tn;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public abstract class lud extends ycx {
    public lud(@NonNull Context context, @NonNull tn tnVar, @NonNull String str, int i2) {
        super(context, tnVar, str, i2);
    }

    public abstract void ycx(View view, float f, float f2, float f3, float f4, SparseArray<sya.ycx> sparseArray, int i2, int i3, int i4, boolean z);

    @Override // com.bytedance.sdk.openadsdk.core.sya.ycx, com.bytedance.sdk.openadsdk.core.sya.zb, com.bytedance.sdk.openadsdk.core.sya.sya
    public void ycx(View view, float f, float f2, float f3, float f4, SparseArray<sya.ycx> sparseArray, boolean z) {
        if (ycx(view, z)) {
            ycx(view, f, f2, f3, f4, sparseArray, this.bhi, this.hf, this.tru, z);
        }
        super.ycx(view, f, f2, f3, f4, sparseArray, z);
    }
}
