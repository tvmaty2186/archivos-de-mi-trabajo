package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.linear.freeze;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Bitmap;
import android.widget.ImageView;
import com.facebook.q;
import com.moloco.sdk.internal.MolocoLogger;
import com.moloco.sdk.internal.publisher.a0;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.compose.v;
import defpackage.abc;
import defpackage.b46;
import defpackage.cv9;
import defpackage.j2b;
import defpackage.ki1;
import defpackage.l57;
import defpackage.m55;
import defpackage.ow2;
import defpackage.pa2;
import defpackage.uq1;
import defpackage.ws1;
import defpackage.yg4;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.f;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@SuppressLint({"ViewConstructor"})
public final class b extends ImageView {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final /* synthetic */ int f1872i = 0;
    public final String a;
    public final v b;
    public final cv9 c;
    public final q d;
    public final CoroutineContext e;
    public uq1 f;
    public Bitmap g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f1873h;

    /* JADX INFO: renamed from: com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.linear.freeze.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @DebugMetadata(c = "com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.linear.freeze.FreezeFrameOverlayView$onAttachedToWindow$1", f = "FreezeFrameOverlayView.kt", i = {}, l = {78}, m = "invokeSuspend", n = {}, s = {})
    public final class C0366b extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
        public int a;

        public C0366b(Continuation<? super C0366b> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
            return ((C0366b) create(ws1Var, continuation)).invokeSuspend(Unit.a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return b.this.new C0366b(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
            int i2 = this.a;
            if (i2 == 0) {
                kotlin.b.b(obj);
                b bVar = b.this;
                cv9 cv9Var = bVar.c;
                a0 a0Var = new a0(bVar, 10);
                this.a = 1;
                if (cv9Var.collect(a0Var, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i2 != 1) {
                    j2b.h("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                kotlin.b.b(obj);
            }
            l57.j();
            return null;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @DebugMetadata(c = "com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.linear.freeze.FreezeFrameOverlayView$showFreezeFrame$2", f = "FreezeFrameOverlayView.kt", i = {}, l = {102}, m = "invokeSuspend", n = {}, s = {})
    public final class c extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
        public int a;

        public c(Continuation<? super c> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
            return ((c) create(ws1Var, continuation)).invokeSuspend(Unit.a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return b.this.new c(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
            int i2 = this.a;
            if (i2 == 0) {
                kotlin.b.b(obj);
                b bVar = b.this;
                q qVar = bVar.d;
                String str = bVar.a;
                long jLongValue = ((Number) bVar.b.invoke()).longValue();
                this.a = 1;
                obj = ki1.S((CoroutineContext) qVar.a, new a.b(str, jLongValue, null), this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i2 != 1) {
                    j2b.h("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                kotlin.b.b(obj);
            }
            Bitmap bitmap = (Bitmap) obj;
            b bVar2 = b.this;
            bVar2.f1873h = false;
            if (bitmap == null) {
                MolocoLogger.info$default(MolocoLogger.INSTANCE, "FreezeFrameOverlay", "[freeze] no frame extracted — overlay stays hidden", null, false, 12, null);
                return Unit.a;
            }
            if (!((Boolean) bVar2.c.getValue()).booleanValue()) {
                return Unit.a;
            }
            b bVar3 = b.this;
            bVar3.g = bitmap;
            bVar3.setImageBitmap(bitmap);
            b.this.setVisibility(0);
            return Unit.a;
        }
    }

    public b(Context context, String str, v vVar, cv9 cv9Var) {
        q qVar = new q(10);
        pa2 pa2Var = ow2.a;
        yg4 yg4Var = b46.a.e;
        context.getClass();
        str.getClass();
        cv9Var.getClass();
        yg4Var.getClass();
        super(context);
        this.a = str;
        this.b = vVar;
        this.c = cv9Var;
        this.d = qVar;
        this.e = yg4Var;
        setClickable(false);
        setFocusable(false);
        setImportantForAccessibility(2);
        setScaleType(ImageView.ScaleType.FIT_CENTER);
        setVisibility(4);
    }

    @Nullable
    public final Bitmap getCapturedFrame$moloco_sdk_release() {
        return this.g;
    }

    @Override // android.widget.ImageView, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        uq1 uq1VarB = abc.b(f.plus(kotlinx.coroutines.c.a(), this.e));
        this.f = uq1VarB;
        ki1.C(uq1VarB, null, null, new C0366b(null), 3);
    }

    @Override // android.widget.ImageView, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        uq1 uq1Var = this.f;
        if (uq1Var != null) {
            abc.m(uq1Var, null);
        }
        this.f = null;
        this.f1873h = false;
    }

    public static /* synthetic */ void getCapturedFrame$moloco_sdk_release$annotations() {
    }
}
