package com.moloco.sdk.acm.eventprocessing;

import defpackage.ws1;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@DebugMetadata(c = "com.moloco.sdk.acm.eventprocessing.EventProcessorImpl$processEvent$2", f = "EventProcessor.kt", i = {}, l = {79, 80}, m = "invokeSuspend", n = {}, s = {})
public final class i$c extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    public int a;
    public final /* synthetic */ String b;
    public final /* synthetic */ b c;
    public final /* synthetic */ com.moloco.sdk.acm.db.c d;
    public final /* synthetic */ long e;
    public final /* synthetic */ List<String> f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i$c(String str, b bVar, com.moloco.sdk.acm.db.c cVar, long j, List<String> list, Continuation<? super i$c> continuation) {
        super(2, continuation);
        this.b = str;
        this.c = bVar;
        this.d = cVar;
        this.e = j;
        this.f = list;
    }

    @Override // kotlin.jvm.functions.Function2
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((i$c) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new i$c(this.b, this.c, this.d, this.e, this.f, continuation);
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x0062, code lost:
    
        if (r15.a(r14) == r0) goto L22;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r15) {
        /*
            r14 = this;
            java.lang.Object r0 = defpackage.m55.getCOROUTINE_SUSPENDED()
            int r1 = r14.a
            java.lang.String r2 = "EventProcessor"
            r3 = 2
            r4 = 1
            if (r1 == 0) goto L26
            if (r1 == r4) goto L22
            if (r1 != r3) goto L1b
            kotlin.b.b(r15)     // Catch: java.lang.Exception -> L15 android.database.sqlite.SQLiteException -> L18
            goto L94
        L15:
            r0 = move-exception
            r14 = r0
            goto L65
        L18:
            r0 = move-exception
            r14 = r0
            goto L7d
        L1b:
            java.lang.String r14 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.j2b.h(r14)
            r14 = 0
            return r14
        L22:
            kotlin.b.b(r15)     // Catch: java.lang.Exception -> L15 android.database.sqlite.SQLiteException -> L18
            goto L58
        L26:
            kotlin.b.b(r15)
            com.moloco.sdk.acm.db.a r5 = new com.moloco.sdk.acm.db.a     // Catch: java.lang.Exception -> L15 android.database.sqlite.SQLiteException -> L18
            java.lang.String r8 = r14.b     // Catch: java.lang.Exception -> L15 android.database.sqlite.SQLiteException -> L18
            com.moloco.sdk.acm.eventprocessing.b r15 = r14.c     // Catch: java.lang.Exception -> L15 android.database.sqlite.SQLiteException -> L18
            com.facebook.l r15 = r15.b     // Catch: java.lang.Exception -> L15 android.database.sqlite.SQLiteException -> L18
            long r9 = java.lang.System.currentTimeMillis()     // Catch: java.lang.Exception -> L15 android.database.sqlite.SQLiteException -> L18
            com.moloco.sdk.acm.db.c r11 = r14.d     // Catch: java.lang.Exception -> L15 android.database.sqlite.SQLiteException -> L18
            long r6 = r14.e     // Catch: java.lang.Exception -> L15 android.database.sqlite.SQLiteException -> L18
            java.lang.Long r12 = kotlin.coroutines.jvm.internal.Boxing.boxLong(r6)     // Catch: java.lang.Exception -> L15 android.database.sqlite.SQLiteException -> L18
            java.util.List<java.lang.String> r13 = r14.f     // Catch: java.lang.Exception -> L15 android.database.sqlite.SQLiteException -> L18
            r6 = 0
            r5.<init>(r6, r8, r9, r11, r12, r13)     // Catch: java.lang.Exception -> L15 android.database.sqlite.SQLiteException -> L18
            com.moloco.sdk.acm.eventprocessing.b r15 = r14.c     // Catch: java.lang.Exception -> L15 android.database.sqlite.SQLiteException -> L18
            com.moloco.sdk.acm.db.f r15 = r15.a     // Catch: java.lang.Exception -> L15 android.database.sqlite.SQLiteException -> L18
            r15.a(r5)     // Catch: java.lang.Exception -> L15 android.database.sqlite.SQLiteException -> L18
            com.moloco.sdk.acm.eventprocessing.b r15 = r14.c     // Catch: java.lang.Exception -> L15 android.database.sqlite.SQLiteException -> L18
            com.moloco.sdk.acm.eventprocessing.d r15 = r15.c     // Catch: java.lang.Exception -> L15 android.database.sqlite.SQLiteException -> L18
            r14.a = r4     // Catch: java.lang.Exception -> L15 android.database.sqlite.SQLiteException -> L18
            java.lang.Object r15 = r15.c(r14)     // Catch: java.lang.Exception -> L15 android.database.sqlite.SQLiteException -> L18
            if (r15 != r0) goto L58
            goto L64
        L58:
            com.moloco.sdk.acm.eventprocessing.b r15 = r14.c     // Catch: java.lang.Exception -> L15 android.database.sqlite.SQLiteException -> L18
            com.moloco.sdk.acm.services.b r15 = r15.d     // Catch: java.lang.Exception -> L15 android.database.sqlite.SQLiteException -> L18
            r14.a = r3     // Catch: java.lang.Exception -> L15 android.database.sqlite.SQLiteException -> L18
            java.lang.Object r14 = r15.a(r14)     // Catch: java.lang.Exception -> L15 android.database.sqlite.SQLiteException -> L18
            if (r14 != r0) goto L94
        L64:
            return r0
        L65:
            kotlin.Lazy r15 = com.moloco.sdk.acm.services.c.a
            java.lang.StringBuilder r15 = new java.lang.StringBuilder
            java.lang.String r0 = "Unexpected error while processing event: "
            r15.<init>(r0)
            java.lang.String r14 = r14.getMessage()
            r15.append(r14)
            java.lang.String r14 = r15.toString()
            com.moloco.sdk.acm.services.c.b(r2, r14)
            goto L94
        L7d:
            kotlin.Lazy r15 = com.moloco.sdk.acm.services.c.a
            java.lang.StringBuilder r15 = new java.lang.StringBuilder
            java.lang.String r0 = "Database error: "
            r15.<init>(r0)
            java.lang.String r14 = r14.getMessage()
            r15.append(r14)
            java.lang.String r14 = r15.toString()
            com.moloco.sdk.acm.services.c.b(r2, r14)
        L94:
            kotlin.Unit r14 = kotlin.Unit.a
            return r14
        */
        throw new UnsupportedOperationException("Method not decompiled: com.moloco.sdk.acm.eventprocessing.i$c.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
