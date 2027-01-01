package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal;

import com.moloco.sdk.internal.MolocoLogger;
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
@DebugMetadata(c = "com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.TemplateFullscreenAdImpl$isAdDisplaying$2$1", f = "TemplateFullscreenAd.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
public final class K$b extends SuspendLambda implements u44 {
    public int a;
    public /* synthetic */ boolean b;
    public /* synthetic */ boolean c;

    public K$b(Continuation<? super K$b> continuation) {
        super(3, continuation);
    }

    public final Object a(boolean z, boolean z2, Continuation<? super Boolean> continuation) {
        K$b k$b = new K$b(continuation);
        k$b.b = z;
        k$b.c = z2;
        return k$b.invokeSuspend(Unit.a);
    }

    @Override // defpackage.u44
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
        return a(((Boolean) obj).booleanValue(), ((Boolean) obj2).booleanValue(), (Continuation) obj3);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        m55.getCOROUTINE_SUSPENDED();
        if (this.a != 0) {
            j2b.h("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        kotlin.b.b(obj);
        boolean z = this.b;
        boolean z2 = this.c;
        MolocoLogger molocoLogger = MolocoLogger.INSTANCE;
        StringBuilder sb = new StringBuilder("isAdDisplaying final: ");
        boolean z3 = false;
        sb.append(z && z2);
        sb.append(", _isAdDisplaying: ");
        sb.append(z);
        sb.append(", webViewIsDisplaying: ");
        sb.append(z2);
        MolocoLogger.info$default(molocoLogger, "TemplateFullscreenAd", sb.toString(), null, false, 12, null);
        if (z && z2) {
            z3 = true;
        }
        return Boxing.boxBoolean(z3);
    }
}
