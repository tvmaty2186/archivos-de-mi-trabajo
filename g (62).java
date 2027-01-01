package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui.rewardedcountdowntimer;

import androidx.lifecycle.LifecycleEventObserver;
import defpackage.ax2;
import defpackage.ds5;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class g implements ax2 {
    public final /* synthetic */ int a;
    public final /* synthetic */ ds5 b;
    public final /* synthetic */ LifecycleEventObserver c;

    public /* synthetic */ g(ds5 ds5Var, LifecycleEventObserver lifecycleEventObserver, int i2) {
        this.a = i2;
        this.b = ds5Var;
        this.c = lifecycleEventObserver;
    }

    @Override // defpackage.ax2
    public final void dispose() {
        int i2 = this.a;
        LifecycleEventObserver lifecycleEventObserver = this.c;
        ds5 ds5Var = this.b;
        switch (i2) {
            case 0:
                ds5Var.getLifecycle().c((f) lifecycleEventObserver);
                break;
            default:
                ds5Var.getLifecycle().c((f) lifecycleEventObserver);
                break;
        }
    }
}
