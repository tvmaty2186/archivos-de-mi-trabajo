package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.mraid;

import android.graphics.Rect;
import android.net.Uri;
import defpackage.g90;
import defpackage.j2b;
import defpackage.l8c;
import defpackage.m55;
import defpackage.ws1;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.flow.f0;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class u extends x {
    public final Uri b;

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @DebugMetadata(c = "com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.mraid.MraidViewVisualMetricsTracker$layoutChangeListener$1$1", f = "MraidViewVisualMetricsTracker.kt", i = {}, l = {41}, m = "invokeSuspend", n = {}, s = {})
    public final class b extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
        public int a;
        public final /* synthetic */ c0 b;
        public final /* synthetic */ int c;
        public final /* synthetic */ int d;
        public final /* synthetic */ int e;
        public final /* synthetic */ int f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(c0 c0Var, int i2, int i3, int i4, int i5, Continuation<? super b> continuation) {
            super(2, continuation);
            this.b = c0Var;
            this.c = i2;
            this.d = i3;
            this.e = i4;
            this.f = i5;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
            return ((b) create(ws1Var, continuation)).invokeSuspend(Unit.a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new b(this.b, this.c, this.d, this.e, this.f, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
            int i2 = this.a;
            if (i2 == 0) {
                kotlin.b.b(obj);
                this.a = 1;
                if (l8c.e(200L, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i2 != 1) {
                    j2b.h("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                kotlin.b.b(obj);
            }
            c0 c0Var = this.b;
            f0 f0Var = c0Var.e;
            Boolean boolValueOf = Boolean.valueOf(c0Var.a.isShown());
            f0Var.getClass();
            f0Var.k(null, boolValueOf);
            c0 c0Var2 = this.b;
            int i3 = this.c;
            int i4 = this.d;
            int i5 = this.e;
            int i6 = this.f;
            c0Var2.getClass();
            Rect rect = new Rect(i3, i4, i5, i6);
            int iWidth = rect.width();
            int iHeight = rect.height();
            g90 g90Var = c0Var2.g;
            Rect rect2 = (Rect) g90Var.f;
            int i7 = i3 + iWidth;
            int i8 = i4 + iHeight;
            rect2.set(i3, i4, i7, i8);
            g90Var.a(rect2, (Rect) g90Var.g);
            Rect rect3 = (Rect) g90Var.f2840h;
            rect3.set(i3, i4, i7, i8);
            g90Var.a(rect3, (Rect) g90Var.f2841i);
            Rect rect4 = (Rect) g90Var.d;
            rect4.set(i3, i4, i7, i8);
            g90Var.a(rect4, (Rect) g90Var.e);
            Rect rect5 = (Rect) g90Var.b;
            rect5.set(0, 0, iWidth, iHeight);
            g90Var.a(rect5, (Rect) g90Var.c);
            f0 f0Var2 = c0Var2.f1736h;
            b0 b0Var = new b0(g90Var);
            f0Var2.getClass();
            f0Var2.k(null, b0Var);
            return Unit.a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u(Uri uri) {
        super("open");
        uri.getClass();
        this.b = uri;
    }
}
