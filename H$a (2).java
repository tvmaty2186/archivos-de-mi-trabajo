package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal;

import defpackage.j2b;
import defpackage.m55;
import defpackage.u44;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@DebugMetadata(c = "com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.StaticFullscreenAdImpl$isAdDisplaying$2$1", f = "StaticFullscreenAd.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
public final class H$a extends SuspendLambda implements u44 {
    public int a;
    public /* synthetic */ boolean b;
    public /* synthetic */ boolean c;

    public H$a(Continuation<? super H$a> continuation) {
        super(3, continuation);
    }

    public final Object a(boolean z, boolean z2, Continuation<? super Boolean> continuation) {
        H$a h$a = new H$a(continuation);
        h$a.b = z;
        h$a.c = z2;
        return h$a.invokeSuspend(Unit.a);
    }

    @Override // defpackage.u44
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
        return a(((Boolean) obj).booleanValue(), ((Boolean) obj2).booleanValue(), (Continuation) obj3);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        m55.getCOROUTINE_SUSPENDED();
        if (this.a == 0) {
            kotlin.b.b(obj);
            return Boxing.boxBoolean(this.b && this.c);
        }
        j2b.h("call to 'resume' before 'invoke' with coroutine");
        return null;
    }
}
