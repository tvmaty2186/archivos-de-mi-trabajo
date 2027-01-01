package com.google.firebase.sessions.settings;

import android.content.Context;
import android.os.Bundle;
import androidx.datastore.core.CorruptionException;
import defpackage.a58;
import defpackage.aa4;
import defpackage.es8;
import defpackage.ff9;
import defpackage.go3;
import defpackage.h22;
import defpackage.ji1;
import defpackage.kx;
import defpackage.po3;
import defpackage.tf9;
import defpackage.xe9;
import defpackage.ze9;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public final class b {
    public static final tf9 c = new tf9();
    public static final androidx.datastore.preferences.b d = androidx.datastore.preferences.a.a(ze9.b, new aa4(new Function1<CorruptionException, a58>() { // from class: com.google.firebase.sessions.settings.SessionsSettings$Companion$dataStore$2
        @Override // kotlin.jvm.functions.Function1
        @NotNull
        public final a58 invoke(@NotNull CorruptionException corruptionException) {
            corruptionException.getClass();
            ji1.m();
            return new androidx.datastore.preferences.core.a(true);
        }
    }), 12);
    public final aa4 a;
    public final a b;

    public b(go3 go3Var, CoroutineContext coroutineContext, CoroutineContext coroutineContext2, po3 po3Var) {
        go3Var.getClass();
        coroutineContext.getClass();
        coroutineContext2.getClass();
        po3Var.getClass();
        go3Var.a();
        Context context = go3Var.a;
        context.getClass();
        ff9 ff9Var = ff9.a;
        kx kxVarA = ff9.a(go3Var);
        aa4 aa4Var = new aa4(context);
        es8 es8Var = new es8(kxVarA, coroutineContext);
        c.getClass();
        a aVar = new a(coroutineContext2, po3Var, kxVarA, es8Var, (h22) d.h(context, tf9.a[0]));
        this.a = aa4Var;
        this.b = aVar;
    }

    public final double a() {
        Bundle bundle = (Bundle) this.a.b;
        Double dValueOf = bundle.containsKey("firebase_sessions_sampling_rate") ? Double.valueOf(bundle.getDouble("firebase_sessions_sampling_rate")) : null;
        if (dValueOf != null) {
            double dDoubleValue = dValueOf.doubleValue();
            if (0.0d <= dDoubleValue && dDoubleValue <= 1.0d) {
                return dDoubleValue;
            }
        }
        xe9 xe9Var = this.b.b().b;
        if (xe9Var == null) {
            Intrinsics.h("sessionConfigs");
            throw null;
        }
        Double d2 = xe9Var.b;
        if (d2 != null) {
            double dDoubleValue2 = d2.doubleValue();
            if (0.0d <= dDoubleValue2 && dDoubleValue2 <= 1.0d) {
                return dDoubleValue2;
            }
        }
        return 1.0d;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0056, code lost:
    
        if (r6.c(r0) == r1) goto L21;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object b(kotlin.coroutines.jvm.internal.ContinuationImpl r7) {
        /*
            r6 = this;
            boolean r0 = r7 instanceof com.google.firebase.sessions.settings.SessionsSettings$updateSettings$1
            if (r0 == 0) goto L13
            r0 = r7
            com.google.firebase.sessions.settings.SessionsSettings$updateSettings$1 r0 = (com.google.firebase.sessions.settings.SessionsSettings$updateSettings$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.google.firebase.sessions.settings.SessionsSettings$updateSettings$1 r0 = new com.google.firebase.sessions.settings.SessionsSettings$updateSettings$1
            r0.<init>(r6, r7)
        L18:
            java.lang.Object r7 = r0.result
            java.lang.Object r1 = defpackage.m55.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 0
            r4 = 2
            r5 = 1
            if (r2 == 0) goto L3b
            if (r2 == r5) goto L33
            if (r2 != r4) goto L2d
            kotlin.b.b(r7)
            goto L59
        L2d:
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.j2b.h(r6)
            return r3
        L33:
            java.lang.Object r6 = r0.L$0
            com.google.firebase.sessions.settings.b r6 = (com.google.firebase.sessions.settings.b) r6
            kotlin.b.b(r7)
            goto L4c
        L3b:
            kotlin.b.b(r7)
            r0.L$0 = r6
            r0.label = r5
            aa4 r7 = r6.a
            r7.getClass()
            kotlin.Unit r7 = kotlin.Unit.a
            if (r7 != r1) goto L4c
            goto L58
        L4c:
            com.google.firebase.sessions.settings.a r6 = r6.b
            r0.L$0 = r3
            r0.label = r4
            java.lang.Object r6 = r6.c(r0)
            if (r6 != r1) goto L59
        L58:
            return r1
        L59:
            kotlin.Unit r6 = kotlin.Unit.a
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.sessions.settings.b.b(kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }
}
