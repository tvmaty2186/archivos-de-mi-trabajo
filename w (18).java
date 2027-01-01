package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal;

import android.graphics.Rect;
import android.view.View;
import android.view.ViewTreeObserver;
import defpackage.b88;
import defpackage.e88;
import defpackage.j2b;
import defpackage.m55;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.channels.c;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public abstract /* synthetic */ class w {
    public static final /* synthetic */ int[] a;

    static {
        int[] iArr = new int[com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.j.values().length];
        try {
            iArr[com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.j.VAST.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.j.MRAID.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.j.STATIC.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            iArr[com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.j.TEMPLATE_VAST.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
        try {
            iArr[com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.j.TEMPLATE_MRAID.ordinal()] = 5;
        } catch (NoSuchFieldError unused5) {
        }
        try {
            iArr[com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.j.TEMPLATE_STATIC.ordinal()] = 6;
        } catch (NoSuchFieldError unused6) {
        }
        try {
            iArr[com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.j.UNKNOWN.ordinal()] = 7;
        } catch (NoSuchFieldError unused7) {
        }
        a = iArr;
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @DebugMetadata(c = "com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ImpressionViewVisibilityTracker$isEnoughAreaVisibleFlow$1", f = "ViewVisibilityTracker.kt", i = {}, l = {103}, m = "invokeSuspend", n = {}, s = {})
    public final class a extends SuspendLambda implements Function2<e88, Continuation<? super Unit>, Object> {
        public int a;
        public /* synthetic */ Object b;
        public final /* synthetic */ View c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(View view, Continuation<? super a> continuation) {
            super(2, continuation);
            this.c = view;
        }

        public static final boolean a(e88 e88Var, View view, Rect rect) {
            ((b88) e88Var).f(Boolean.valueOf(view.isShown() && view.getGlobalVisibleRect(rect)));
            return true;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            a aVar = new a(this.c, continuation);
            aVar.b = obj;
            return aVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
            int i2 = this.a;
            if (i2 == 0) {
                kotlin.b.b(obj);
                final e88 e88Var = (e88) this.b;
                boolean z = false;
                final Rect rect = new Rect(0, 0, 0, 0);
                final View view = this.c;
                ViewTreeObserver.OnPreDrawListener onPreDrawListener = new ViewTreeObserver.OnPreDrawListener() { // from class: com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.r0
                    @Override // android.view.ViewTreeObserver.OnPreDrawListener
                    public final boolean onPreDraw() {
                        return w.a.a(e88Var, view, rect);
                    }
                };
                view.getViewTreeObserver().addOnPreDrawListener(onPreDrawListener);
                if (this.c.isShown() && this.c.getGlobalVisibleRect(rect)) {
                    z = true;
                }
                b88 b88Var = (b88) e88Var;
                b88Var.f(Boxing.boxBoolean(z));
                com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.d dVar = new com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.d(2, this.c, onPreDrawListener);
                this.a = 1;
                if (c.a(b88Var, dVar, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i2 != 1) {
                    j2b.h("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                kotlin.b.b(obj);
            }
            return Unit.a;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(e88 e88Var, Continuation<? super Unit> continuation) {
            return ((a) create(e88Var, continuation)).invokeSuspend(Unit.a);
        }

        public static final Unit a(View view, ViewTreeObserver.OnPreDrawListener onPreDrawListener) {
            if (view.getViewTreeObserver().isAlive()) {
                view.getViewTreeObserver().removeOnPreDrawListener(onPreDrawListener);
            }
            return Unit.a;
        }
    }
}
