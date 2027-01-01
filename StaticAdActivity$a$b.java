package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.staticrenderer;

import defpackage.j2b;
import defpackage.m55;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@DebugMetadata(c = "com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.staticrenderer.StaticAdActivity$Companion$show$3", f = "StaticAdActivity.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
public final class StaticAdActivity$a$b extends SuspendLambda implements Function2<Boolean, Continuation<? super Boolean>, Object> {
    public int a;
    public /* synthetic */ boolean b;

    public StaticAdActivity$a$b(Continuation<? super StaticAdActivity$a$b> continuation) {
        super(2, continuation);
    }

    public final Object a(boolean z, Continuation<? super Boolean> continuation) {
        return ((StaticAdActivity$a$b) create(Boolean.valueOf(z), continuation)).invokeSuspend(Unit.a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        StaticAdActivity$a$b staticAdActivity$a$b = new StaticAdActivity$a$b(continuation);
        staticAdActivity$a$b.b = ((Boolean) obj).booleanValue();
        return staticAdActivity$a$b;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return a(((Boolean) obj).booleanValue(), (Continuation) obj2);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        m55.getCOROUTINE_SUSPENDED();
        if (this.a == 0) {
            kotlin.b.b(obj);
            return Boxing.boxBoolean(this.b);
        }
        j2b.h("call to 'resume' before 'invoke' with coroutine");
        return null;
    }
}
