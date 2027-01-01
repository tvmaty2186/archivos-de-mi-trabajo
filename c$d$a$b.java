package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.renderer;

import defpackage.ws1;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@DebugMetadata(c = "com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.renderer.TemplateWebView$startCollectingPlaylistItemDisplaying$1$1$2", f = "TemplateWebView.kt", i = {}, l = {113, 114}, m = "invokeSuspend", n = {}, s = {})
public final class c$d$a$b extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    public int a;
    public final /* synthetic */ a b;
    public final /* synthetic */ c c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c$d$a$b(a aVar, c cVar, Continuation<? super c$d$a$b> continuation) {
        super(2, continuation);
        this.b = aVar;
        this.c = cVar;
    }

    @Override // kotlin.jvm.functions.Function2
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((c$d$a$b) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new c$d$a$b(this.b, this.c, continuation);
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x0037, code lost:
    
        if (com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.renderer.c.a(r7, r1, r6) == r0) goto L15;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r7) {
        /*
            r6 = this;
            java.lang.Object r0 = defpackage.m55.getCOROUTINE_SUSPENDED()
            int r1 = r6.a
            r2 = 2
            r3 = 1
            if (r1 == 0) goto L1d
            if (r1 == r3) goto L19
            if (r1 != r2) goto L12
            kotlin.b.b(r7)
            goto L3a
        L12:
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.j2b.h(r6)
            r6 = 0
            return r6
        L19:
            kotlin.b.b(r7)
            goto L2d
        L1d:
            kotlin.b.b(r7)
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.renderer.a r7 = r6.b
            long r4 = r7.d
            r6.a = r3
            java.lang.Object r7 = defpackage.l8c.e(r4, r6)
            if (r7 != r0) goto L2d
            goto L39
        L2d:
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.renderer.c r7 = r6.c
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.renderer.a r1 = r6.b
            r6.a = r2
            java.lang.Object r6 = com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.renderer.c.a(r7, r1, r6)
            if (r6 != r0) goto L3a
        L39:
            return r0
        L3a:
            kotlin.Unit r6 = kotlin.Unit.a
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.renderer.c$d$a$b.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
