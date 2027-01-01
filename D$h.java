package com.moloco.sdk.internal.services;

import com.moloco.sdk.internal.MolocoLogger;
import defpackage.j2b;
import defpackage.m55;
import defpackage.ws1;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@DebugMetadata(c = "com.moloco.sdk.internal.services.PreferencesDataStoreServiceImpl$set$2", f = "DataStoreService.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
public final class D$h extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    public int a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ d c;
    public final /* synthetic */ String d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public D$h(Object obj, d dVar, String str, Continuation<? super D$h> continuation) {
        super(2, continuation);
        this.b = obj;
        this.c = dVar;
        this.d = str;
    }

    @Override // kotlin.jvm.functions.Function2
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((D$h) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new D$h(this.b, this.c, this.d, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        m55.getCOROUTINE_SUSPENDED();
        if (this.a != 0) {
            j2b.h("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        kotlin.b.b(obj);
        Object obj2 = this.b;
        if (obj2 instanceof Integer) {
            this.c.a.edit().putInt(this.d, ((Number) this.b).intValue()).apply();
        } else if (obj2 instanceof String) {
            this.c.a.edit().putString(this.d, (String) this.b).apply();
        } else if (obj2 instanceof Float) {
            this.c.a.edit().putFloat(this.d, ((Number) this.b).floatValue()).apply();
        } else if (obj2 instanceof Boolean) {
            this.c.a.edit().putBoolean(this.d, ((Boolean) this.b).booleanValue()).apply();
        } else if (obj2 instanceof Double) {
            this.c.a.edit().putString(this.d, String.valueOf(((Number) this.b).doubleValue())).apply();
        } else if (obj2 instanceof Long) {
            this.c.a.edit().putString(this.d, String.valueOf(((Number) this.b).longValue())).apply();
        } else {
            MolocoLogger.warn$default(MolocoLogger.INSTANCE, "ContentValues", "Unexpected value type: " + this.b + " for key: " + this.d, null, false, 12, null);
        }
        return Unit.a;
    }
}
