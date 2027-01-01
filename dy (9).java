package com.bytedance.sdk.openadsdk.core;

import android.app.Application;
import android.content.Context;
import com.bytedance.sdk.openadsdk.ApmHelper;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public class dy {
    private final com.bytedance.sdk.openadsdk.utils.ycx ycx = new com.bytedance.sdk.openadsdk.utils.ycx();
    private boolean zb;

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static class ycx {
        private static final dy ycx = new dy();
    }

    public boolean dj() {
        return this.ycx.ycx();
    }

    public com.bytedance.sdk.openadsdk.utils.ycx lud() {
        return this.ycx;
    }

    public boolean sya() {
        return this.zb;
    }

    public boolean ycx(boolean z) {
        return this.ycx.ycx(z);
    }

    public void zb() {
        try {
            Context contextYcx = pmi.ycx();
            if (contextYcx instanceof Application) {
                ((Application) contextYcx).registerActivityLifecycleCallbacks(this.ycx);
                this.zb = true;
            } else {
                if (contextYcx == null || contextYcx.getApplicationContext() == null) {
                    return;
                }
                ((Application) contextYcx.getApplicationContext()).registerActivityLifecycleCallbacks(this.ycx);
                this.zb = true;
            }
        } catch (Throwable th) {
            ApmHelper.reportCustomError("registerActivityLifecycleError", "registerActivityLifecycle", th);
        }
    }

    public static dy ycx() {
        return ycx.ycx;
    }
}
