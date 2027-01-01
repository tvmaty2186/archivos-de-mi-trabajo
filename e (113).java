package com.google.firebase.sessions;

import defpackage.aa4;
import defpackage.go3;
import defpackage.hf9;
import defpackage.j2b;
import defpackage.m55;
import defpackage.po3;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public final class e implements hf9 {
    public static final double f = Math.random();
    public static final /* synthetic */ int g = 0;
    public final go3 a;
    public final po3 b;
    public final com.google.firebase.sessions.settings.b c;
    public final aa4 d;
    public final CoroutineContext e;

    public e(go3 go3Var, po3 po3Var, com.google.firebase.sessions.settings.b bVar, aa4 aa4Var, CoroutineContext coroutineContext) {
        go3Var.getClass();
        po3Var.getClass();
        bVar.getClass();
        coroutineContext.getClass();
        this.a = go3Var;
        this.b = po3Var;
        this.c = bVar;
        this.d = aa4Var;
        this.e = coroutineContext;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0016  */
    public static final Object a(e eVar, ContinuationImpl continuationImpl) {
        SessionFirelogPublisherImpl$shouldLogSession$1 sessionFirelogPublisherImpl$shouldLogSession$1;
        boolean zBooleanValue;
        eVar.getClass();
        if (continuationImpl instanceof SessionFirelogPublisherImpl$shouldLogSession$1) {
            sessionFirelogPublisherImpl$shouldLogSession$1 = (SessionFirelogPublisherImpl$shouldLogSession$1) continuationImpl;
            int i2 = sessionFirelogPublisherImpl$shouldLogSession$1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                sessionFirelogPublisherImpl$shouldLogSession$1.label = i2 - Integer.MIN_VALUE;
            } else {
                sessionFirelogPublisherImpl$shouldLogSession$1 = new SessionFirelogPublisherImpl$shouldLogSession$1(eVar, continuationImpl);
            }
        } else {
            sessionFirelogPublisherImpl$shouldLogSession$1 = new SessionFirelogPublisherImpl$shouldLogSession$1(eVar, continuationImpl);
        }
        Object obj = sessionFirelogPublisherImpl$shouldLogSession$1.result;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i3 = sessionFirelogPublisherImpl$shouldLogSession$1.label;
        if (i3 == 0) {
            kotlin.b.b(obj);
            com.google.firebase.sessions.settings.b bVar = eVar.c;
            sessionFirelogPublisherImpl$shouldLogSession$1.L$0 = eVar;
            sessionFirelogPublisherImpl$shouldLogSession$1.label = 1;
            if (bVar.b(sessionFirelogPublisherImpl$shouldLogSession$1) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i3 != 1) {
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            eVar = (e) sessionFirelogPublisherImpl$shouldLogSession$1.L$0;
            kotlin.b.b(obj);
        }
        com.google.firebase.sessions.settings.b bVar2 = eVar.c;
        Boolean boolH = bVar2.a.h();
        if (boolH != null) {
            zBooleanValue = boolH.booleanValue();
        } else {
            Boolean boolA = bVar2.b.a();
            zBooleanValue = boolA != null ? boolA.booleanValue() : true;
        }
        if (zBooleanValue) {
            return f <= eVar.c.a() ? Boxing.boxBoolean(true) : Boxing.boxBoolean(false);
        }
        return Boxing.boxBoolean(false);
    }
}
