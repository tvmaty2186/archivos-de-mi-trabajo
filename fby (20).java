package com.bytedance.sdk.openadsdk.core;

import android.content.Context;
import android.os.Handler;
import android.os.Message;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import androidx.annotation.Nullable;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public class fby extends View implements com.bytedance.sdk.component.utils.tru.ycx {
    private View dj;
    private ViewTreeObserver.OnGlobalLayoutListener ea;
    private int fby;
    private final AtomicBoolean jc;
    private final Handler jw;

    @Nullable
    private List<View> lt;
    private List<View> lud;
    private boolean ok;
    private boolean ry;
    private ycx sya;
    private boolean ul;
    private final Runnable xkz;
    private boolean ycx;
    private boolean zb;

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public interface ycx {
        void ycx();

        void ycx(View view);

        void ycx(boolean z);

        void zb();
    }

    public fby(Context context, View view, boolean z) {
        super(pmi.ycx());
        this.jw = new com.bytedance.sdk.component.utils.tru(syc.zb().getLooper(), this);
        this.jc = new AtomicBoolean(true);
        this.ry = false;
        this.xkz = new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.fby.3
            @Override // java.lang.Runnable
            public void run() {
                if (fby.this.sya != null) {
                    fby.this.sya.ycx(fby.this.dj);
                }
            }
        };
        this.ok = z;
        this.dj = view;
        setLayoutParams(new ViewGroup.LayoutParams(0, 0));
        this.ea = new ViewTreeObserver.OnGlobalLayoutListener() { // from class: com.bytedance.sdk.openadsdk.core.fby.1
            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public void onGlobalLayout() {
                if (fby.this.ry) {
                    return;
                }
                fby.this.lud();
                fby.this.dj();
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void dj() {
        if (!this.zb || this.ycx) {
            return;
        }
        this.ycx = true;
        this.jw.sendEmptyMessage(1);
    }

    private boolean lt() {
        View view = this.dj;
        if (view instanceof com.bytedance.sdk.openadsdk.core.jc.thx) {
            return ((com.bytedance.sdk.openadsdk.core.jc.thx) view).oty();
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void lud() {
        if (this.ycx) {
            this.jw.removeCallbacksAndMessages(null);
            this.ycx = false;
        }
    }

    private void sya() {
        ycx ycxVar;
        if (this.jc.getAndSet(true) || (ycxVar = this.sya) == null) {
            return;
        }
        ycxVar.zb();
    }

    private void zb() {
        ycx ycxVar;
        if (!this.jc.getAndSet(false) || (ycxVar = this.sya) == null) {
            return;
        }
        ycxVar.ycx();
    }

    @Override // android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.ul = false;
        zb();
        if (this.ea != null) {
            getViewTreeObserver().addOnGlobalLayoutListener(this.ea);
        }
    }

    @Override // android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        lud();
        this.ul = true;
        sya();
        ycx(false);
    }

    @Override // android.view.View
    public void onFinishTemporaryDetach() {
        super.onFinishTemporaryDetach();
        zb();
    }

    @Override // android.view.View
    public void onStartTemporaryDetach() {
        super.onStartTemporaryDetach();
        sya();
    }

    @Override // android.view.View
    public void onWindowFocusChanged(boolean z) {
        super.onWindowFocusChanged(z);
        ycx ycxVar = this.sya;
        if (ycxVar != null) {
            ycxVar.ycx(z);
        }
    }

    public void setAdType(int i2) {
        this.fby = i2;
    }

    public void setCallback(ycx ycxVar) {
        this.sya = ycxVar;
    }

    public void setNeedCheckingShow(boolean z) {
        this.zb = z;
        if (!z && this.ycx) {
            lud();
        } else {
            if (!z || this.ycx) {
                return;
            }
            dj();
        }
    }

    public void setRefClickViews(List<View> list) {
        this.lud = list;
    }

    public void setRefCreativeViews(@Nullable List<View> list) {
        this.lt = list;
    }

    @Override // com.bytedance.sdk.component.utils.tru.ycx
    public void ycx(Message message) {
        if (message.what == 1 && this.ycx) {
            if (!lt() || !ifb.ycx(this.dj, 20, this.fby, this.ok)) {
                this.jw.sendEmptyMessageDelayed(1, 1000L);
                return;
            }
            lud();
            this.ry = true;
            syc.sya().post(this.xkz);
            ycx(true);
        }
    }

    public void ycx() {
        ycx(this.lud, (com.bytedance.sdk.openadsdk.core.sya.sya) null);
        ycx(this.lt, (com.bytedance.sdk.openadsdk.core.sya.sya) null);
    }

    public void ycx(List<View> list, com.bytedance.sdk.openadsdk.core.sya.sya syaVar) {
        if (com.bytedance.sdk.component.utils.ry.zb(list)) {
            for (View view : list) {
                if (view != null) {
                    view.setOnClickListener(syaVar);
                    view.setOnTouchListener(syaVar);
                }
            }
        }
    }

    private void ycx(final boolean z) {
        final ViewTreeObserver viewTreeObserver = getViewTreeObserver();
        com.bytedance.sdk.component.utils.jw.zb().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.fby.2
            @Override // java.lang.Runnable
            public void run() {
                ViewTreeObserver viewTreeObserver2;
                if (fby.this.ea != null && (viewTreeObserver2 = viewTreeObserver) != null) {
                    try {
                        viewTreeObserver2.removeOnGlobalLayoutListener(fby.this.ea);
                    } catch (Exception e) {
                        com.bytedance.sdk.openadsdk.oty.sya.ycx(e, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48esi0=", "fuM9gRqKYMKXDoU=", "Sfsj", 224);
                    }
                }
                if (z) {
                    fby.this.ea = null;
                }
            }
        });
    }
}
