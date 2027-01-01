package com.bytedance.sdk.component.jw;

import android.content.Context;
import android.view.View;
import android.view.ViewConfiguration;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class sya implements View.OnTouchListener {
    private ViewConfiguration ycx;
    private int zb = -1;

    public abstract void ycx(View.OnTouchListener onTouchListener);

    public boolean ycx(float f, float f2, float f3, float f4, Context context) {
        if (this.ycx == null) {
            this.ycx = ViewConfiguration.get(context);
        }
        if (this.zb == -1) {
            this.zb = this.ycx.getScaledTouchSlop();
        }
        return Math.abs(f - f3) <= ((float) this.zb) && Math.abs(f2 - f4) <= ((float) this.zb);
    }
}
