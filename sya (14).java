package com.bytedance.sdk.openadsdk.oty.zb;

import android.view.View;
import com.bytedance.sdk.openadsdk.core.model.tn;
import java.lang.ref.WeakReference;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public class sya extends zb {
    private int dj;

    public sya(Integer num, View view, tn tnVar, lud.ycx ycxVar) {
        super(num, view, tnVar, 1000, ycxVar);
        this.dj = -1;
        zb(view);
    }

    private void zb(View view) {
        if (view != null) {
            int width = view.getWidth();
            int height = view.getHeight();
            if (width <= 0 || height <= 0) {
                return;
            }
            this.dj = width * height >= 242500 ? 1 : 0;
        }
    }

    @Override // com.bytedance.sdk.openadsdk.oty.zb.zb
    public void dj() {
        super.dj();
    }

    @Override // com.bytedance.sdk.openadsdk.oty.zb.zb
    public int lt() {
        tn tnVar = this.zb;
        return (tnVar != null && tnVar.xym() && this.zb.an() == 1) ? 1000 : 100;
    }

    @Override // com.bytedance.sdk.openadsdk.oty.zb.zb
    public boolean sya() {
        WeakReference<View> weakReference = this.ycx;
        if (weakReference == null || weakReference.get() == null) {
            return false;
        }
        View view = this.ycx.get();
        if (this.dj == -1) {
            zb(view);
        }
        return lt.ycx(view, this.dj == 1, this.zb.tz());
    }

    @Override // com.bytedance.sdk.openadsdk.oty.zb.zb
    public void zb(int i2) {
    }
}
