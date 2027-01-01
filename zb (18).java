package com.bytedance.sdk.openadsdk.oty.zb;

import android.view.View;
import com.bytedance.sdk.openadsdk.core.model.tn;
import java.lang.ref.WeakReference;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public abstract class zb {
    private final AtomicLong dj;
    private final Integer fby;
    private volatile boolean jw = false;
    private final lud.ycx lt;
    private final AtomicBoolean lud;
    protected final AtomicBoolean sya;
    private final int ul;
    protected WeakReference<View> ycx;
    protected tn zb;

    public zb(Integer num, View view, tn tnVar, int i2, lud.ycx ycxVar) {
        this.fby = num;
        this.ul = i2;
        this.zb = tnVar;
        this.lt = ycxVar;
        ycx(view);
        this.sya = new AtomicBoolean(false);
        this.dj = new AtomicLong(-1L);
        this.lud = new AtomicBoolean(false);
    }

    public void dj() {
        if (this.lud.compareAndSet(false, true)) {
            dj.ycx(this.zb, lud(), this.lt);
        }
    }

    public Integer ea() {
        return this.fby;
    }

    public void fby() {
        this.dj.set(-1L);
    }

    public void jc() {
        this.jw = true;
        ul.zb(this);
    }

    public boolean jw() {
        return this.lud.get();
    }

    public abstract int lt();

    public ycx lud() {
        WeakReference<View> weakReference = this.ycx;
        if (weakReference == null) {
            return new ycx(-1, -1, -1.0f);
        }
        View view = weakReference.get();
        return view == null ? new ycx(0, 0, 0.0f) : new ycx(view.getWidth(), view.getHeight(), view.getAlpha());
    }

    public boolean ok() {
        return this.sya.get();
    }

    public void ry() {
        this.sya.set(false);
        fby();
    }

    public abstract boolean sya();

    public void ul() {
        if (jw()) {
            return;
        }
        if (!this.sya.get()) {
            fby();
        } else if (!this.dj.compareAndSet(-1L, System.currentTimeMillis()) && System.currentTimeMillis() - this.dj.get() >= this.ul) {
            dj();
        }
    }

    public void ycx(int i2) {
        if (i2 == 4) {
            ycx();
            return;
        }
        if (i2 == 8) {
            ry();
        } else if (i2 == 9) {
            dj();
        } else {
            zb(i2);
        }
    }

    public int zb() {
        if (jw()) {
            return 1;
        }
        WeakReference<View> weakReference = this.ycx;
        View view = weakReference != null ? weakReference.get() : null;
        if (view == null || this.jw) {
            return 3;
        }
        if (ea().equals(view.getTag(33554433))) {
            return (ea().equals(view.getTag(33554433)) && sya()) ? 1 : 2;
        }
        jc();
        lud.zb(ea());
        return 3;
    }

    public abstract void zb(int i2);

    public void ycx() {
        if (this.sya.compareAndSet(false, true)) {
            ul.ycx(this);
        }
    }

    public static zb ycx(boolean z, Integer num, View view, tn tnVar, lud.ycx ycxVar) {
        return z ? new fby(num, view, tnVar, ycxVar) : new sya(num, view, tnVar, ycxVar);
    }

    public void ycx(View view) {
        if (view != null) {
            view.setTag(33554433, ea());
        }
        this.ycx = new WeakReference<>(view);
    }
}
