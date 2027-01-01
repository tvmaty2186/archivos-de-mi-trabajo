package com.bytedance.sdk.openadsdk.component.reward.sya.ycx;

import android.view.MotionEvent;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public class ycx implements com.bytedance.sdk.component.jw.lud {
    private dj ycx;
    private boolean zb;

    public ycx(dj djVar) {
        this.zb = false;
        this.ycx = djVar;
        if (djVar == null) {
            this.zb = false;
        } else {
            this.zb = djVar.dj();
        }
    }

    @Override // com.bytedance.sdk.component.jw.lud
    public boolean ycx(MotionEvent motionEvent) {
        if (ycx(this.ycx, motionEvent.getX(), motionEvent.getY()) && this.zb) {
            return false;
        }
        this.zb = false;
        return false;
    }

    @Override // com.bytedance.sdk.component.jw.lud
    public boolean zb(MotionEvent motionEvent) {
        return this.zb && ycx(this.ycx, motionEvent.getX(), motionEvent.getY());
    }

    public void ycx(boolean z) {
        this.zb = z;
    }

    public boolean ycx(dj djVar, float f, float f2) {
        if (djVar == null) {
            return false;
        }
        return djVar.ycx(f, f2);
    }
}
