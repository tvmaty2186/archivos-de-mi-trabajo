package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.compose.touch;

import android.view.GestureDetector;
import android.view.MotionEvent;
import androidx.compose.foundation.gestures.d;
import androidx.compose.ui.input.pointer.PointerEventPass;
import defpackage.abc;
import defpackage.c28;
import defpackage.i28;
import defpackage.j2b;
import defpackage.m55;
import defpackage.u44;
import defpackage.vc7;
import defpackage.ws1;
import defpackage.za0;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.RestrictedSuspendLambda;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class b extends GestureDetector.SimpleOnGestureListener {
    public float a;
    public float b;
    public final /* synthetic */ Function2 c;

    /* JADX INFO: renamed from: com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.compose.touch.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @DebugMetadata(c = "com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.compose.touch.TapKt$detectTapUnconsumed$2", f = "Tap.kt", i = {}, l = {47}, m = "invokeSuspend", n = {}, s = {})
    public final class C0363b extends SuspendLambda implements Function2<i28, Continuation<? super Unit>, Object> {
        public int a;
        public /* synthetic */ Object b;
        public final /* synthetic */ com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.compose.touch.a c;
        public final /* synthetic */ Function2<vc7, vc7, Unit> d;

        /* JADX INFO: renamed from: com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.compose.touch.b$b$a */
        /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
        @DebugMetadata(c = "com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.compose.touch.TapKt$detectTapUnconsumed$2$1", f = "Tap.kt", i = {}, l = {49}, m = "invokeSuspend", n = {}, s = {})
        public static final class a extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
            public int a;
            public final /* synthetic */ com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.compose.touch.a b;
            public final /* synthetic */ i28 c;
            public final /* synthetic */ Function2<vc7, vc7, Unit> d;

            /* JADX INFO: renamed from: com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.compose.touch.b$b$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
            /* JADX INFO: loaded from: classes3.dex */
            @DebugMetadata(c = "com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.compose.touch.TapKt$detectTapUnconsumed$2$1$1", f = "Tap.kt", i = {0, 1}, l = {50, 53}, m = "invokeSuspend", n = {"$this$awaitPointerEventScope", "down"}, s = {"L$0", "L$0"})
            public static final class C0364a extends RestrictedSuspendLambda implements Function2<za0, Continuation<? super Unit>, Object> {
                public int a;
                public /* synthetic */ Object b;
                public final /* synthetic */ com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.compose.touch.a c;
                public final /* synthetic */ Function2<vc7, vc7, Unit> d;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                public C0364a(com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.compose.touch.a aVar, Function2<? super vc7, ? super vc7, Unit> function2, Continuation<? super C0364a> continuation) {
                    super(2, continuation);
                    this.c = aVar;
                    this.d = function2;
                }

                @Override // kotlin.jvm.functions.Function2
                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public final Object invoke(za0 za0Var, Continuation<? super Unit> continuation) {
                    return ((C0364a) create(za0Var, continuation)).invokeSuspend(Unit.a);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    C0364a c0364a = new C0364a(this.c, this.d, continuation);
                    c0364a.b = obj;
                    return c0364a;
                }

                /* JADX WARN: Code duplicated, block: B:22:0x005b  */
                /* JADX WARN: Code duplicated, block: B:23:0x0063  */
                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    za0 za0Var;
                    c28 c28Var;
                    c28 c28Var2;
                    com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.compose.touch.a aVar;
                    Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
                    int i2 = this.a;
                    if (i2 == 0) {
                        kotlin.b.b(obj);
                        za0Var = (za0) this.b;
                        this.b = za0Var;
                        this.a = 1;
                        u44 u44Var = d.a;
                        obj = d.a(za0Var, PointerEventPass.Main, false, this);
                        if (obj != coroutine_suspended) {
                        }
                        return coroutine_suspended;
                    }
                    if (i2 == 1) {
                        za0Var = (za0) this.b;
                        kotlin.b.b(obj);
                    } else {
                        if (i2 != 2) {
                            j2b.h("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        c28Var = (c28) this.b;
                        kotlin.b.b(obj);
                    }
                    c28Var2 = (c28) obj;
                    aVar = this.c;
                    if (c28Var2 == null) {
                        aVar.c = true;
                        aVar.d.b(null);
                    } else {
                        aVar.b = true;
                        aVar.d.b(null);
                        this.d.invoke(new vc7(c28Var.c), new vc7(c28Var2.c));
                    }
                    return Unit.a;
                    c28 c28Var3 = (c28) obj;
                    if (c28Var3.d != c28Var3.g) {
                        c28Var3.a();
                    }
                    this.b = c28Var3;
                    this.a = 2;
                    Object objE = com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.linear.freeze.a.e(za0Var, this);
                    if (objE != coroutine_suspended) {
                        c28Var = c28Var3;
                        obj = objE;
                        c28Var2 = (c28) obj;
                        aVar = this.c;
                        if (c28Var2 == null) {
                            aVar.c = true;
                            aVar.d.b(null);
                        } else {
                            aVar.b = true;
                            aVar.d.b(null);
                            this.d.invoke(new vc7(c28Var.c), new vc7(c28Var2.c));
                        }
                        return Unit.a;
                    }
                    return coroutine_suspended;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public a(com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.compose.touch.a aVar, i28 i28Var, Function2<? super vc7, ? super vc7, Unit> function2, Continuation<? super a> continuation) {
                super(2, continuation);
                this.b = aVar;
                this.c = i28Var;
                this.d = function2;
            }

            @Override // kotlin.jvm.functions.Function2
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
                return ((a) create(ws1Var, continuation)).invokeSuspend(Unit.a);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new a(this.b, this.c, this.d, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
                int i2 = this.a;
                if (i2 == 0) {
                    kotlin.b.b(obj);
                    com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.compose.touch.a aVar = this.b;
                    aVar.d.h();
                    aVar.b = false;
                    aVar.c = false;
                    i28 i28Var = this.c;
                    C0364a c0364a = new C0364a(this.b, this.d, null);
                    this.a = 1;
                    if (((androidx.compose.ui.input.pointer.c) i28Var).J(c0364a, this) == coroutine_suspended) {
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
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public C0363b(com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.compose.touch.a aVar, Function2<? super vc7, ? super vc7, Unit> function2, Continuation<? super C0363b> continuation) {
            super(2, continuation);
            this.c = aVar;
            this.d = function2;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(i28 i28Var, Continuation<? super Unit> continuation) {
            return ((C0363b) create(i28Var, continuation)).invokeSuspend(Unit.a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C0363b c0363b = new C0363b(this.c, this.d, continuation);
            c0363b.b = obj;
            return c0363b;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
            int i2 = this.a;
            if (i2 == 0) {
                kotlin.b.b(obj);
                a aVar = new a(this.c, (i28) this.b, this.d, null);
                this.a = 1;
                if (abc.v(aVar, this) == coroutine_suspended) {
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
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @DebugMetadata(c = "com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.compose.touch.TapKt", f = "Tap.kt", i = {0, 1}, l = {67, 82}, m = "waitForUpOrCancellationInitial", n = {"$this$waitForUpOrCancellationInitial", "$this$waitForUpOrCancellationInitial"}, s = {"L$0", "L$0"})
    public final class c extends ContinuationImpl {
        public Object a;
        public /* synthetic */ Object b;
        public int c;

        public c(Continuation<? super c> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.b = obj;
            this.c |= Integer.MIN_VALUE;
            return com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.linear.freeze.a.e(null, this);
        }
    }

    public b(Function2 function2) {
        this.c = function2;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public final boolean onDown(MotionEvent motionEvent) {
        motionEvent.getClass();
        this.a = motionEvent.getX();
        this.b = motionEvent.getY();
        return true;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public final boolean onSingleTapUp(MotionEvent motionEvent) {
        motionEvent.getClass();
        this.c.invoke(com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.linear.freeze.a.d(this.a, this.b), com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.linear.freeze.a.d(motionEvent.getX(), motionEvent.getY()));
        return false;
    }
}
