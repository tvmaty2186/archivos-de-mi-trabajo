package com.bytedance.sdk.component.jw;

import android.annotation.SuppressLint;
import android.content.Context;
import android.os.SystemClock;
import android.view.MotionEvent;
import android.view.View;
import com.bytedance.sdk.component.utils.htf;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public class dj extends sya {
    private final Context dj;
    private float fby;
    private String jc;
    private float jw;
    private View.OnTouchListener lt;
    private final fby lud;
    private final long sya;
    private long ul = -1;
    private final View.OnTouchListener ycx;
    private final int zb;

    public dj(Context context, View.OnTouchListener onTouchListener, int i2, long j, fby fbyVar) {
        this.dj = context;
        this.ycx = onTouchListener;
        this.zb = i2;
        this.sya = j;
        this.lud = fbyVar;
    }

    private void ycx(int i2, float f, float f2) {
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        try {
            jSONObject2.put("is_interceptor", i2);
            jSONObject2.put("click_x", f);
            jSONObject2.put("click_y", f2);
            jSONObject.put("lp_click_type", this.zb);
            jSONObject.put("lp_click_interval", this.sya);
        } catch (Throwable th) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgLpoOrGbJhUTDE5sYpC9e+g==", "d/4OmQq/Yu6OXtJPmhCsHFT7Lp0vtXrThUTSTw==", "SOsjkS+sSsuJSdx0ggWlOljrPYEmqmzJlA==", 109);
            htf.ycx("LpClickIntervalTouchListener", "sendLpClickInterceptEvent", th);
        }
        if (com.bytedance.sdk.component.jw.ycx.ycx.ycx().zb() != null) {
            com.bytedance.sdk.component.jw.ycx.zb zbVarZb = com.bytedance.sdk.component.jw.ycx.ycx.ycx().zb();
            fby fbyVar = this.lud;
            zbVarZb.ycx(fbyVar != null ? fbyVar.getMaterialMeta() : null, this.jc, "click_interval_intercept", jSONObject, jSONObject2);
        }
    }

    @Override // android.view.View.OnTouchListener
    @SuppressLint({"ClickableViewAccessibility"})
    public boolean onTouch(View view, MotionEvent motionEvent) {
        dj djVar;
        int action = motionEvent.getAction();
        motionEvent.getX();
        motionEvent.getY();
        float x = motionEvent.getX();
        float y = motionEvent.getY();
        if (action == 0) {
            djVar = this;
            djVar.fby = x;
            djVar.jw = y;
        } else if (action != 1) {
            djVar = this;
        } else {
            djVar = this;
            if (djVar.ycx(x, y, this.fby, this.jw, this.dj)) {
                if (djVar.ycx(SystemClock.elapsedRealtime())) {
                    motionEvent.setAction(3);
                    djVar.ycx(1, x, y);
                } else {
                    djVar.ycx(0, x, y);
                }
            }
        }
        View.OnTouchListener onTouchListener = djVar.ycx;
        if (onTouchListener != null) {
            onTouchListener.onTouch(view, motionEvent);
        }
        View.OnTouchListener onTouchListener2 = djVar.lt;
        if (onTouchListener2 != null) {
            onTouchListener2.onTouch(view, motionEvent);
        }
        return false;
    }

    private boolean ycx(long j) {
        long j2 = this.ul;
        if (j2 == -1) {
            this.ul = j;
            return false;
        }
        int i2 = this.zb;
        if (i2 == 1) {
            if (j - j2 <= this.sya) {
                return true;
            }
            this.ul = j;
            return false;
        }
        if (i2 == 2) {
            if (j - j2 <= this.sya) {
                this.ul = j;
                return true;
            }
            this.ul = j;
        }
        return false;
    }

    public void ycx(String str) {
        this.jc = str;
    }

    @Override // com.bytedance.sdk.component.jw.sya
    public void ycx(View.OnTouchListener onTouchListener) {
        this.lt = onTouchListener;
    }
}
