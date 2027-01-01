package com.bytedance.sdk.openadsdk.core.widget;

import android.annotation.SuppressLint;
import android.view.MotionEvent;
import android.view.View;
import com.bytedance.sdk.openadsdk.utils.dc;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public class htf {
    private float dj;
    private boolean ea;
    private int lt;
    private float lud;
    private int ul;
    private final ycx ycx;
    private final boolean zb = false;
    private boolean sya = false;
    private boolean fby = true;
    private boolean jw = false;
    private final View.OnTouchListener jc = new View.OnTouchListener() { // from class: com.bytedance.sdk.openadsdk.core.widget.htf.1
        @Override // android.view.View.OnTouchListener
        @SuppressLint({"ClickableViewAccessibility"})
        public boolean onTouch(View view, MotionEvent motionEvent) {
            if (htf.this.ycx.tn()) {
                return !htf.this.sya;
            }
            float x = motionEvent.getX();
            float y = motionEvent.getY();
            int action = motionEvent.getAction();
            if (action == 0) {
                htf htfVar = htf.this;
                htfVar.ea = htfVar.ycx(motionEvent);
                htf.this.dj = x;
                htf.this.lud = y;
                htf.this.lt = (int) x;
                htf.this.ul = (int) y;
                htf.this.fby = true;
                if (htf.this.ycx != null && htf.this.sya) {
                    htf.this.ycx.ycx(view, true);
                }
            } else if (action == 1) {
                if (Math.abs(x - htf.this.lt) > 20.0f || Math.abs(y - htf.this.ul) > 20.0f) {
                    htf.this.fby = false;
                }
                htf.this.fby = true;
                htf.this.jw = false;
                htf.this.dj = 0.0f;
                htf.this.lud = 0.0f;
                htf.this.lt = 0;
                if (htf.this.ycx != null) {
                    htf.this.ycx.ycx(view, htf.this.fby);
                }
                htf.this.ea = false;
            } else if (action == 3) {
                htf.this.ea = false;
            }
            return !htf.this.sya;
        }
    };

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public interface ycx {
        boolean tn();

        void ycx(View view, boolean z);
    }

    public htf(ycx ycxVar) {
        this.ycx = ycxVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean ycx(MotionEvent motionEvent) {
        if (motionEvent.getActionMasked() != 0) {
            return false;
        }
        int iDj = dc.dj(com.bytedance.sdk.openadsdk.core.pmi.ycx().getApplicationContext());
        int iLt = dc.lt(com.bytedance.sdk.openadsdk.core.pmi.ycx().getApplicationContext());
        float rawX = motionEvent.getRawX();
        float rawY = motionEvent.getRawY();
        float f = iDj;
        if (rawX <= f * 0.01f || rawX >= f * 0.99f) {
            return true;
        }
        float f2 = iLt;
        return rawY <= 0.01f * f2 || rawY >= f2 * 0.99f;
    }

    public void ycx(View view) {
        if (view != null) {
            view.setOnTouchListener(this.jc);
        }
    }

    public void ycx(boolean z) {
        this.sya = z;
    }
}
