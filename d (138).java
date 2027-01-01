package com.google.firebase.sessions;

import android.content.Context;
import androidx.datastore.core.CorruptionException;
import defpackage.a58;
import defpackage.aa4;
import defpackage.abc;
import defpackage.af9;
import defpackage.bf9;
import defpackage.bs3;
import defpackage.h22;
import defpackage.ji1;
import defpackage.ki1;
import defpackage.ze9;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function1;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public final class d implements af9 {
    public static final bf9 e = new bf9();
    public static final androidx.datastore.preferences.b f = androidx.datastore.preferences.a.a(ze9.a, new aa4(new Function1<CorruptionException, a58>() { // from class: com.google.firebase.sessions.SessionDatastoreImpl$Companion$dataStore$2
        @Override // kotlin.jvm.functions.Function1
        @NotNull
        public final a58 invoke(@NotNull CorruptionException corruptionException) {
            corruptionException.getClass();
            ji1.m();
            return new androidx.datastore.preferences.core.a(true);
        }
    }), 12);
    public final Context a;
    public final CoroutineContext b;
    public final AtomicReference c;
    public final bs3 d;

    public d(Context context, CoroutineContext coroutineContext) {
        context.getClass();
        coroutineContext.getClass();
        this.a = context;
        this.b = coroutineContext;
        this.c = new AtomicReference();
        e.getClass();
        this.d = new bs3(new kotlinx.coroutines.flow.j(((h22) f.h(context, bf9.a[0])).getData(), new SessionDatastoreImpl$firebaseSessionDataFlow$1(null)), this, 2);
        ki1.C(abc.b(coroutineContext), null, null, new SessionDatastoreImpl$1(this, null), 3);
    }
}
