package com.bytedance.sdk.component.jw;

import android.annotation.SuppressLint;
import android.content.Context;
import android.os.Handler;
import android.os.Message;
import android.os.SystemClock;
import android.view.MotionEvent;
import android.view.View;
import android.webkit.WebView;
import com.bytedance.sdk.component.utils.av;
import com.bytedance.sdk.component.utils.tru;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public class ycx extends sya implements tru.ycx {
    private final List<Integer> dj;
    private boolean dy;
    private long ea;
    private volatile float fby;
    private View.OnTouchListener htf;
    private final Context lt;
    private final int lud;
    private long ok;
    private float pmi;
    private int ry;
    private final int sya;
    private String uh;
    private volatile float ul;
    private float wie;
    private final int zb;
    private float jw = -1.0f;
    private float jc = -1.0f;
    private final Handler syc = new tru(com.bytedance.sdk.component.utils.jw.ycx().getLooper(), this);
    InterfaceC0071ycx ycx = new InterfaceC0071ycx() { // from class: com.bytedance.sdk.component.jw.ycx.1
        @Override // com.bytedance.sdk.component.jw.ycx.InterfaceC0071ycx
        public void ycx() {
            if (ycx.this.jw == -1.0f && ycx.this.jc == -1.0f && ycx.this.ok == -1) {
                float unused = ycx.this.jw;
                float unused2 = ycx.this.jc;
                ycx ycxVar = ycx.this;
                ycxVar.jw = ycxVar.ul;
                ycx ycxVar2 = ycx.this;
                ycxVar2.jc = ycxVar2.fby;
                ycx ycxVar3 = ycx.this;
                ycxVar3.ok = ycxVar3.ea;
                ycx.this.dy = true;
            }
            float unused3 = ycx.this.jw;
            float unused4 = ycx.this.jc;
        }

        @Override // com.bytedance.sdk.component.jw.ycx.InterfaceC0071ycx
        public void ycx(int i2) {
            ycx.this.ry = i2;
            ycx.this.zb();
        }
    };
    private int thx = -1;
    private final List<Integer> xkz = new ArrayList();

    /* JADX INFO: renamed from: com.bytedance.sdk.component.jw.ycx$ycx, reason: collision with other inner class name */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public interface InterfaceC0071ycx {
        void ycx();

        void ycx(int i2);
    }

    public ycx(Context context, int i2, int i3, List<Integer> list, int i4) {
        this.lt = context;
        if (i2 == -1) {
            this.zb = av.ycx(context);
        } else {
            this.zb = av.ycx(context, i2);
        }
        this.sya = av.ycx(context, i3);
        this.dj = list;
        this.lud = i4;
    }

    private void ycx(View view, MotionEvent motionEvent, int i2, boolean z) {
        String url;
        JSONObject jSONObject = new JSONObject();
        WebView webView = view instanceof WebView ? (WebView) view : null;
        if (webView != null) {
            try {
                url = webView.getUrl();
            } catch (Throwable th) {
                com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgLpoOrGbJhUTDE5sYpC9e+g==", "evwvnBeuaMCFZdlpgwSjIHfnPoEGsmzV", "S/wilgaveuSMQ9RWqQelJk8=", 160);
            }
        } else {
            url = "";
        }
        jSONObject.put("arbi_current_url", url);
        jSONObject.put("click_x", motionEvent.getX());
        jSONObject.put("click_y", motionEvent.getY());
        jSONObject.put("is_interceptor", i2 == 0 ? 1 : 0);
        jSONObject.put("is_first_click", z ? 1 : 0);
        jSONObject.put("click_timestamp", System.currentTimeMillis());
        jSONObject.put("arbi_interceptor_type", i2);
        jSONObject.put("current_url_index", this.ry);
        Message messageObtain = Message.obtain();
        messageObtain.what = 100;
        messageObtain.obj = jSONObject;
        this.syc.sendMessageDelayed(messageObtain, 200L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void zb() {
        this.jw = -1.0f;
        this.jc = -1.0f;
        this.ok = -1L;
    }

    @Override // android.view.View.OnTouchListener
    @SuppressLint({"ClickableViewAccessibility"})
    public boolean onTouch(View view, MotionEvent motionEvent) {
        ycx ycxVar;
        int action = motionEvent.getAction();
        motionEvent.getX();
        motionEvent.getY();
        float x = motionEvent.getX();
        float y = motionEvent.getY();
        this.ea = SystemClock.elapsedRealtime();
        this.ul = x;
        this.fby = y;
        if (action == 0) {
            ycxVar = this;
            ycxVar.wie = x;
            ycxVar.pmi = y;
        } else if (action != 1) {
            ycxVar = this;
        } else {
            ycxVar = this;
            if (ycxVar.ycx(x, y, this.wie, this.pmi, this.lt)) {
                int iYcx = ycxVar.ycx(ycxVar.ul, ycxVar.fby, ycxVar.ea);
                boolean zContains = ycxVar.xkz.contains(Integer.valueOf(ycxVar.ry));
                ycxVar.ycx(view, motionEvent, iYcx, !zContains);
                if (!zContains) {
                    ycxVar.xkz.add(Integer.valueOf(ycxVar.ry));
                }
                if (iYcx == 0) {
                    motionEvent.setAction(3);
                }
            }
        }
        View.OnTouchListener onTouchListener = ycxVar.htf;
        if (onTouchListener != null) {
            return onTouchListener.onTouch(view, motionEvent);
        }
        return false;
    }

    @Override // com.bytedance.sdk.component.jw.sya
    public void ycx(View.OnTouchListener onTouchListener) {
        this.htf = onTouchListener;
    }

    public InterfaceC0071ycx ycx() {
        return this.ycx;
    }

    public void ycx(String str) {
        this.uh = str;
    }

    private int ycx(float f, float f2, long j) {
        if (this.jw == -1.0f && this.jc == -1.0f && this.ok == -1) {
            return 1;
        }
        if (!this.dj.contains(Integer.valueOf(this.ry))) {
            return 2;
        }
        if (j - this.ok > this.lud) {
            zb();
            return 3;
        }
        float fAbs = Math.abs(f - this.jw);
        float fAbs2 = Math.abs(f2 - this.jc);
        if (fAbs <= this.zb / 2.0f && fAbs2 <= this.sya / 2.0f) {
            return 0;
        }
        zb();
        return 4;
    }

    @Override // com.bytedance.sdk.component.utils.tru.ycx
    public void ycx(Message message) {
        int i2 = message.what;
        Object obj = message.obj;
        JSONObject jSONObject = new JSONObject();
        if (i2 == 100) {
            if (obj instanceof JSONObject) {
                jSONObject = (JSONObject) obj;
                try {
                    jSONObject.put("is_trigger_jump", this.dy ? 1 : 0);
                    this.dy = false;
                } catch (Throwable th) {
                    com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgLpoOrGbJhUTDE5sYpC9e+g==", "evwvnBeuaMCFZdlpgwSjIHfnPoEGsmzV", "U+8jkQ+5RNSH", 224);
                }
            }
            if (com.bytedance.sdk.component.jw.ycx.ycx.ycx().zb() != null) {
                com.bytedance.sdk.component.jw.ycx.ycx.ycx().zb().ycx(this.uh, "arbitrage_click_event", jSONObject);
            }
        }
    }
}
