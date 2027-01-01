package com.bytedance.sdk.openadsdk.core.fby.ycx;

import android.util.SparseArray;
import android.view.View;
import com.bytedance.sdk.component.adexpress.zb.ea;
import com.bytedance.sdk.openadsdk.core.model.dy;
import com.bytedance.sdk.openadsdk.core.sya.sya;
import java.lang.ref.WeakReference;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public class ycx extends sya implements com.bytedance.sdk.component.adexpress.dynamic.lt.ycx {
    protected WeakReference<View> ycx;
    private ea zb;

    private void ycx(View view, int i2, float f, float f2, float f3, float f4, SparseArray<sya.ycx> sparseArray) {
        if (this.zb != null) {
            String strValueOf = "";
            try {
                int i3 = com.bytedance.sdk.component.adexpress.dynamic.ycx.thx;
                if (view.getTag(i3) != null) {
                    strValueOf = String.valueOf(view.getTag(i3));
                }
            } catch (Exception e) {
                com.bytedance.sdk.openadsdk.oty.sya.ycx(e, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48esi0V6jSbArFgxM5axVKYHqMnVw==", "f/cjlA61auSMQ9RWoBizPF7gKIc=", "c+8jkQ+5Td6OS9pUjzKsIVjlCIMGsn0=", 69);
            }
            this.zb.ycx(view, i2, new dy.ycx().dj(f).sya(f2).zb(f3).ycx(f4).zb(this.dv).ycx(this.oty).ycx(sparseArray).ycx(this.rmf).ycx(strValueOf).ycx());
        }
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.lt.ycx
    public void ycx(View view) {
        this.ycx = new WeakReference<>(view);
    }

    @Override // com.bytedance.sdk.openadsdk.core.sya.sya
    public void ycx(View view, float f, float f2, float f3, float f4, SparseArray<sya.ycx> sparseArray, boolean z) {
        ycx(view, ((Integer) view.getTag()).intValue(), f, f2, f3, f4, sparseArray);
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.lt.ycx
    public void ycx(ea eaVar) {
        this.zb = eaVar;
    }
}
