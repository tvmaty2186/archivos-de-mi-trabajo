package com.bytedance.sdk.openadsdk.core.dj;

import android.content.Context;
import android.os.Handler;
import android.os.Message;
import android.os.SystemClock;
import android.view.View;
import android.view.ViewTreeObserver;
import com.bytedance.sdk.component.utils.tru;
import com.bytedance.sdk.openadsdk.core.ifb;
import com.bytedance.sdk.openadsdk.core.syc;
import com.bytedance.sdk.openadsdk.utils.yzp;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public class lt extends com.bytedance.adsdk.ugeno.ul.ycx<View> implements tru.ycx {
    private final Handler dj;
    private final ViewTreeObserver.OnScrollChangedListener ea;
    private zb fby;
    private final Runnable jc;
    private ycx jw;
    private boolean lt;
    private long lud;
    private boolean ul;

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public interface ycx {
        void ycx(boolean z);
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public interface zb {
        void ycx(boolean z);
    }

    public lt(Context context) {
        super(context);
        this.dj = new tru(syc.zb().getLooper(), this);
        this.lt = true;
        this.ul = true;
        this.jc = new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.dj.lt.1
            @Override // java.lang.Runnable
            public void run() {
                if (lt.this.jw != null) {
                    lt.this.jw.ycx(lt.this.ul);
                }
            }
        };
        this.ea = new ViewTreeObserver.OnScrollChangedListener() { // from class: com.bytedance.sdk.openadsdk.core.dj.lt.2
            @Override // android.view.ViewTreeObserver.OnScrollChangedListener
            public void onScrollChanged() {
                long jElapsedRealtime = SystemClock.elapsedRealtime();
                if (jElapsedRealtime - lt.this.lud > 500) {
                    lt.this.lud = jElapsedRealtime;
                    lt.this.dj.sendEmptyMessageDelayed(1, 500L);
                }
            }
        };
    }

    private void ul() {
        boolean zYcx = ifb.ycx(this, 50, -1, false);
        this.ul = zYcx;
        if (zYcx == this.lt) {
            return;
        }
        this.lt = zYcx;
        yzp.ycx(this.jc);
    }

    @Override // com.bytedance.adsdk.ugeno.ul.ycx
    public View ea(int i2) {
        return (View) this.ycx.get(i2);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        getViewTreeObserver().addOnScrollChangedListener(this.ea);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ViewTreeObserver viewTreeObserver = getViewTreeObserver();
        if (viewTreeObserver.isAlive()) {
            viewTreeObserver.removeOnScrollChangedListener(this.ea);
        }
    }

    @Override // android.view.View
    public void onWindowFocusChanged(boolean z) {
        super.onWindowFocusChanged(z);
        zb zbVar = this.fby;
        if (zbVar != null) {
            zbVar.ycx(z);
        }
    }

    public void setSwiperVisibleChangeListener(ycx ycxVar) {
        this.jw = ycxVar;
    }

    public void setSwiperWindowFocusChangedListener(zb zbVar) {
        this.fby = zbVar;
    }

    @Override // com.bytedance.sdk.component.utils.tru.ycx
    public void ycx(Message message) {
        if (message.what == 1) {
            ul();
        }
    }
}
