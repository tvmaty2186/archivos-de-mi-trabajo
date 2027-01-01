package com.bytedance.adsdk.ugeno.lud.dj;

import android.content.Context;
import android.view.MotionEvent;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public class jw extends sya {
    private float ea;
    private float ok;
    private boolean ry;
    private com.bytedance.adsdk.ugeno.lud.xkz xkz;

    public jw(Context context) {
        super(context);
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0049  */
    /* JADX WARN: Code duplicated, block: B:23:0x004d  */
    /* JADX WARN: Code duplicated, block: B:25:0x0054  */
    public boolean ycx(com.bytedance.adsdk.ugeno.zb.sya syaVar, MotionEvent motionEvent) {
        float rawX;
        int action = motionEvent.getAction();
        if (action == 0) {
            this.ea = motionEvent.getRawX();
            this.ok = motionEvent.getRawY();
        } else if (action == 1) {
            if (this.ry) {
                this.ry = false;
                this.ea = 0.0f;
                this.ok = 0.0f;
                return false;
            }
            rawX = motionEvent.getRawX();
            float rawY = motionEvent.getRawY();
            if (Math.abs(rawX - this.ea) < 15.0f || Math.abs(rawY - this.ok) >= 15.0f) {
                this.ry = false;
                return false;
            }
            com.bytedance.adsdk.ugeno.lud.ea eaVar = this.ycx;
            if (eaVar != null) {
                eaVar.ycx(syaVar, this.lt, this.sya.zb(), this.sya);
                this.ea = 0.0f;
                this.ok = 0.0f;
                return true;
            }
        } else if (action == 2) {
            float rawX2 = motionEvent.getRawX();
            float rawY2 = motionEvent.getRawY();
            if (Math.abs(rawX2 - this.ea) >= 15.0f || Math.abs(rawY2 - this.ok) >= 15.0f) {
                this.ry = true;
            }
        } else if (action == 3) {
            this.ry = false;
            float rawX3 = motionEvent.getRawX();
            if (motionEvent.getRawY() != 0.0f || rawX3 != 0.0f) {
                if (this.ry) {
                    this.ry = false;
                    this.ea = 0.0f;
                    this.ok = 0.0f;
                    return false;
                }
                rawX = motionEvent.getRawX();
                float rawY3 = motionEvent.getRawY();
                if (Math.abs(rawX - this.ea) < 15.0f) {
                }
                this.ry = false;
                return false;
            }
        }
        return true;
    }

    @Override // com.bytedance.adsdk.ugeno.lud.dj.sya
    public boolean ycx(Object... objArr) {
        if (objArr == null || objArr.length <= 0) {
            return false;
        }
        MotionEvent motionEvent = (MotionEvent) objArr[0];
        com.bytedance.adsdk.ugeno.lud.xkz xkzVar = this.xkz;
        com.bytedance.adsdk.ugeno.zb.sya syaVar = this.zb;
        if (xkzVar != null) {
            return xkzVar.ycx(syaVar, motionEvent, this.ycx, this);
        }
        return ycx(syaVar, motionEvent);
    }

    public void ycx(com.bytedance.adsdk.ugeno.lud.xkz xkzVar) {
        this.xkz = xkzVar;
    }
}
