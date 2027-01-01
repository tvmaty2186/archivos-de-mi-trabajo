package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal;

import android.view.View;
import defpackage.e88;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@DebugMetadata(c = "com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ViewVisibilityTrackerKt$isAttachedToWindowFlow$1", f = "ViewVisibilityTracker.kt", i = {0}, l = {114, 130}, m = "invokeSuspend", n = {"$this$callbackFlow"}, s = {"L$0"})
public final class U$a extends SuspendLambda implements Function2<e88, Continuation<? super Unit>, Object> {
    public int a;
    public /* synthetic */ Object b;
    public final /* synthetic */ View c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public U$a(View view, Continuation<? super U$a> continuation) {
        super(2, continuation);
        this.c = view;
    }

    @Override // kotlin.jvm.functions.Function2
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final Object invoke(e88 e88Var, Continuation<? super Unit> continuation) {
        return ((U$a) create(e88Var, continuation)).invokeSuspend(Unit.a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        U$a u$a = new U$a(this.c, continuation);
        u$a.b = obj;
        return u$a;
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x005e, code lost:
    
        if (kotlinx.coroutines.channels.c.a(r1, r5, r7) == r0) goto L15;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r8) {
        /*
            r7 = this;
            java.lang.Object r0 = defpackage.m55.getCOROUTINE_SUSPENDED()
            int r1 = r7.a
            r2 = 0
            r3 = 2
            r4 = 1
            if (r1 == 0) goto L21
            if (r1 == r4) goto L19
            if (r1 != r3) goto L13
            kotlin.b.b(r8)
            goto L61
        L13:
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.j2b.h(r7)
            return r2
        L19:
            java.lang.Object r1 = r7.b
            e88 r1 = (defpackage.e88) r1
            kotlin.b.b(r8)
            goto L43
        L21:
            kotlin.b.b(r8)
            java.lang.Object r8 = r7.b
            r1 = r8
            e88 r1 = (defpackage.e88) r1
            android.view.View r8 = r7.c
            boolean r8 = r8.isAttachedToWindow()
            java.lang.Boolean r8 = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r8)
            r7.b = r1
            r7.a = r4
            r4 = r1
            b88 r4 = (defpackage.b88) r4
            kotlinx.coroutines.channels.a r4 = r4.f
            java.lang.Object r8 = r4.x(r8, r7)
            if (r8 != r0) goto L43
            goto L60
        L43:
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.s r8 = new com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.s
            r8.<init>(r1)
            android.view.View r4 = r7.c
            r4.addOnAttachStateChangeListener(r8)
            android.view.View r4 = r7.c
            vr9 r5 = new vr9
            r6 = 27
            r5.<init>(r6, r4, r8)
            r7.b = r2
            r7.a = r3
            java.lang.Object r7 = kotlinx.coroutines.channels.c.a(r1, r5, r7)
            if (r7 != r0) goto L61
        L60:
            return r0
        L61:
            kotlin.Unit r7 = kotlin.Unit.a
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.U$a.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    public static final Unit a(View view, s sVar) {
        view.removeOnAttachStateChangeListener(sVar);
        return Unit.a;
    }
}
