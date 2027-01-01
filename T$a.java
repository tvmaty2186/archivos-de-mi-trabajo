package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal;

import android.view.View;
import defpackage.ir3;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@DebugMetadata(c = "com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ViewVisibilityTrackerImpl$isEnoughAreaVisibleFlow$1", f = "ViewVisibilityTracker.kt", i = {0, 0, 1, 1}, l = {71, 72}, m = "invokeSuspend", n = {"$this$flow", "rect", "$this$flow", "rect"}, s = {"L$0", "L$1", "L$0", "L$1"})
public final class T$a extends SuspendLambda implements Function2<ir3, Continuation<? super Unit>, Object> {
    public Object a;
    public int b;
    public /* synthetic */ Object c;
    public final /* synthetic */ View d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public T$a(View view, Continuation<? super T$a> continuation) {
        super(2, continuation);
        this.d = view;
    }

    @Override // kotlin.jvm.functions.Function2
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final Object invoke(ir3 ir3Var, Continuation<? super Unit> continuation) {
        return ((T$a) create(ir3Var, continuation)).invokeSuspend(Unit.a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        T$a t$a = new T$a(this.d, continuation);
        t$a.c = obj;
        return t$a;
    }

    /* JADX WARN: Code duplicated, block: B:11:0x003b A[PHI: r1 r5
      0x003b: PHI (r1v3 android.graphics.Rect) = (r1v1 android.graphics.Rect), (r1v2 android.graphics.Rect), (r1v7 android.graphics.Rect) binds: [B:10:0x002e, B:21:0x006b, B:6:0x000f] A[DONT_GENERATE, DONT_INLINE]
      0x003b: PHI (r5v3 ir3) = (r5v1 ir3), (r5v2 ir3), (r5v7 ir3) binds: [B:10:0x002e, B:21:0x006b, B:6:0x000f] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:13:0x0043  */
    /* JADX WARN: Code duplicated, block: B:16:0x004d  */
    /* JADX WARN: Code duplicated, block: B:20:0x005f A[PHI: r1 r5
      0x005f: PHI (r1v2 android.graphics.Rect) = (r1v3 android.graphics.Rect), (r1v5 android.graphics.Rect) binds: [B:18:0x005c, B:9:0x0022] A[DONT_GENERATE, DONT_INLINE]
      0x005f: PHI (r5v2 ir3) = (r5v3 ir3), (r5v5 ir3) binds: [B:18:0x005c, B:9:0x0022] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:21:0x006b -> B:11:0x003b). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final java.lang.Object invokeSuspend(java.lang.Object r9) {
        /*
            r8 = this;
            java.lang.Object r0 = defpackage.m55.getCOROUTINE_SUSPENDED()
            int r1 = r8.b
            r2 = 2
            r3 = 1
            r4 = 0
            if (r1 == 0) goto L2e
            if (r1 == r3) goto L22
            if (r1 != r2) goto L1b
            java.lang.Object r1 = r8.a
            android.graphics.Rect r1 = (android.graphics.Rect) r1
            java.lang.Object r5 = r8.c
            ir3 r5 = (defpackage.ir3) r5
            kotlin.b.b(r9)
            goto L3b
        L1b:
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.j2b.h(r8)
            r8 = 0
            return r8
        L22:
            java.lang.Object r1 = r8.a
            android.graphics.Rect r1 = (android.graphics.Rect) r1
            java.lang.Object r5 = r8.c
            ir3 r5 = (defpackage.ir3) r5
            kotlin.b.b(r9)
            goto L5f
        L2e:
            kotlin.b.b(r9)
            java.lang.Object r9 = r8.c
            r5 = r9
            ir3 r5 = (defpackage.ir3) r5
            android.graphics.Rect r1 = new android.graphics.Rect
            r1.<init>(r4, r4, r4, r4)
        L3b:
            android.view.View r9 = r8.d
            boolean r9 = r9.isShown()
            if (r9 == 0) goto L4d
            android.view.View r9 = r8.d
            boolean r9 = r9.getGlobalVisibleRect(r1)
            if (r9 == 0) goto L4d
            r9 = r3
            goto L4e
        L4d:
            r9 = r4
        L4e:
            java.lang.Boolean r9 = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r9)
            r8.c = r5
            r8.a = r1
            r8.b = r3
            java.lang.Object r9 = r5.emit(r9, r8)
            if (r9 != r0) goto L5f
            goto L6d
        L5f:
            r8.c = r5
            r8.a = r1
            r8.b = r2
            r6 = 500(0x1f4, double:2.47E-321)
            java.lang.Object r9 = defpackage.l8c.e(r6, r8)
            if (r9 != r0) goto L3b
        L6d:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.T$a.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
