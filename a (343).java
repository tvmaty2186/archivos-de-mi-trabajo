package com.google.firebase.sessions;

import android.app.Application;
import android.content.Context;
import android.util.Log;
import defpackage.abc;
import defpackage.go3;
import defpackage.kf9;
import defpackage.ki1;
import defpackage.sf9;
import kotlin.coroutines.CoroutineContext;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public final class a {
    public final go3 a;
    public final com.google.firebase.sessions.settings.b b;

    public a(go3 go3Var, com.google.firebase.sessions.settings.b bVar, CoroutineContext coroutineContext, kf9 kf9Var) {
        go3Var.getClass();
        bVar.getClass();
        coroutineContext.getClass();
        kf9Var.getClass();
        this.a = go3Var;
        this.b = bVar;
        go3Var.a();
        Context applicationContext = go3Var.a.getApplicationContext();
        if (applicationContext instanceof Application) {
            ((Application) applicationContext).registerActivityLifecycleCallbacks(sf9.b);
            ki1.C(abc.b(coroutineContext), null, null, new FirebaseSessions$1(this, coroutineContext, kf9Var, null), 3);
        } else {
            Log.e("FirebaseSessions", "Failed to register lifecycle callbacks, unexpected context " + applicationContext.getClass() + '.');
        }
    }
}
