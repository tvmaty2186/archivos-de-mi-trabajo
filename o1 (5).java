package com.tapjoy.internal;

import android.app.Activity;
import com.tapjoy.TJSession;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class o1 implements Runnable {
    public final /* synthetic */ Activity a;

    public o1(Activity activity) {
        this.a = activity;
    }

    @Override // java.lang.Runnable
    public final void run() {
        u1 u1Var = q1.a;
        Activity activity = this.a;
        u1Var.getClass();
        c.a();
        TJSession tJSession = TJSession.INSTANCE;
        tJSession.setSemiAutoSessionTrackingStarted(true);
        tJSession.onActivityStart(activity);
    }
}
