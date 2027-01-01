package com.newleaf.app.android.victor.view.floatview;

import androidx.lifecycle.Lifecycle$Event;
import androidx.lifecycle.LifecycleEventObserver;
import defpackage.ds5;
import defpackage.plb;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class f implements LifecycleEventObserver {
    public final /* synthetic */ WatchTaskFloatContainer a;

    public f(WatchTaskFloatContainer watchTaskFloatContainer) {
        this.a = watchTaskFloatContainer;
    }

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(ds5 ds5Var, Lifecycle$Event lifecycle$Event) {
        ds5Var.getClass();
        lifecycle$Event.getClass();
        int i2 = plb.$EnumSwitchMapping$0[lifecycle$Event.ordinal()];
        WatchTaskFloatContainer watchTaskFloatContainer = this.a;
        if (i2 == 1) {
            if (watchTaskFloatContainer.isAttachedToWindow()) {
                watchTaskFloatContainer.s();
            }
        } else if (i2 == 2) {
            WatchTaskFloatContainer.RetractGuideState retractGuideState = WatchTaskFloatContainer.RetractGuideState.HIDDEN;
            int i3 = WatchTaskFloatContainer.F;
            watchTaskFloatContainer.u(retractGuideState);
        } else {
            if (i2 != 3) {
                return;
            }
            ds5Var.getLifecycle().c(this);
            watchTaskFloatContainer.z = null;
            watchTaskFloatContainer.v.removeCallbacks(watchTaskFloatContainer.D);
            watchTaskFloatContainer.u.d();
            watchTaskFloatContainer.y = WatchTaskFloatContainer.RetractGuideState.HIDDEN;
        }
    }
}
