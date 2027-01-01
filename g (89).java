package com.google.firebase.sessions;

import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import defpackage.abc;
import defpackage.ki1;
import kotlin.coroutines.CoroutineContext;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public final class g extends Handler {
    public final CoroutineContext a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(CoroutineContext coroutineContext) {
        super(Looper.getMainLooper());
        coroutineContext.getClass();
        this.a = coroutineContext;
    }

    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        String string;
        message.getClass();
        if (message.what != 3) {
            message.toString();
            super.handleMessage(message);
            return;
        }
        Bundle data = message.getData();
        if (data == null || (string = data.getString("SessionUpdateExtra")) == null) {
            string = "";
        }
        ki1.C(abc.b(this.a), null, null, new SessionLifecycleClient$ClientUpdateHandler$handleSessionUpdate$1(string, null), 3);
    }
}
