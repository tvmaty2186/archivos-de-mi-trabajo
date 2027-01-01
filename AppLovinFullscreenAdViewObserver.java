package com.applovin.adview;

import androidx.lifecycle.Lifecycle$Event;
import androidx.lifecycle.LifecycleObserver;
import com.applovin.impl.r2;
import com.applovin.impl.y1;
import defpackage.me7;
import defpackage.qr5;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public class AppLovinFullscreenAdViewObserver implements LifecycleObserver {
    private final qr5 a;
    private r2 b;
    private final AtomicBoolean c = new AtomicBoolean(true);
    private y1 d;

    public AppLovinFullscreenAdViewObserver(qr5 qr5Var, r2 r2Var) {
        this.a = qr5Var;
        this.b = r2Var;
        qr5Var.a(this);
    }

    @me7(Lifecycle$Event.ON_DESTROY)
    public void onDestroy() {
        this.a.c(this);
        r2 r2Var = this.b;
        if (r2Var != null) {
            r2Var.a();
            this.b = null;
        }
        y1 y1Var = this.d;
        if (y1Var != null) {
            y1Var.a("lifecycle_on_destroy");
            this.d.r();
            this.d = null;
        }
    }

    @me7(Lifecycle$Event.ON_PAUSE)
    public void onPause() {
        y1 y1Var = this.d;
        if (y1Var != null) {
            y1Var.s();
            this.d.v();
        }
    }

    @me7(Lifecycle$Event.ON_RESUME)
    public void onResume() {
        y1 y1Var;
        if (this.c.getAndSet(false) || (y1Var = this.d) == null) {
            return;
        }
        y1Var.t();
        this.d.b(0L);
    }

    @me7(Lifecycle$Event.ON_STOP)
    public void onStop() {
        y1 y1Var = this.d;
        if (y1Var != null) {
            y1Var.u();
        }
    }

    public void setPresenter(y1 y1Var) {
        this.d = y1Var;
    }
}
