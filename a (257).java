package com.moloco.sdk.acm.services;

import android.content.Context;
import android.os.PowerManager;
import defpackage.ds5;
import defpackage.e92;
import defpackage.ki1;
import defpackage.ws1;
import kotlin.Lazy;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class a implements e92 {
    public final com.facebook.d a;
    public final ws1 b;
    public final com.facebook.d c;

    public a(com.facebook.d dVar, ws1 ws1Var, com.facebook.d dVar2) {
        ws1Var.getClass();
        this.a = dVar;
        this.b = ws1Var;
        this.c = dVar2;
    }

    @Override // defpackage.e92
    public final void onStop(ds5 ds5Var) {
        ds5Var.getClass();
        com.facebook.d dVar = this.c;
        if (!((PowerManager) ((Lazy) dVar.c).getValue()).isInteractive()) {
            Context context = (Context) dVar.b;
            if (context.getPackageManager().checkPermission("android.permission.USE_FULL_SCREEN_INTENT", context.getPackageName()) == 0) {
                Lazy lazy = c.a;
                c.b("ApplicationLifecycleObserver", "Application onStop - skipping upload (device not interactive)");
                return;
            }
        }
        Lazy lazy2 = c.a;
        c.b("ApplicationLifecycleObserver", "Application onStop");
        ki1.C(this.b, null, null, new ApplicationLifecycleObserver$a(this, null), 3);
    }
}
