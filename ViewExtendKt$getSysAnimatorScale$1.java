package com.newleaf.app.android.victor.extend;

import android.provider.Settings;
import android.view.View;
import com.vungle.ads.internal.protos.Sdk;
import defpackage.b46;
import defpackage.j2b;
import defpackage.ki1;
import defpackage.m55;
import defpackage.ow2;
import defpackage.pa2;
import defpackage.rv;
import defpackage.ws1;
import defpackage.yg4;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.b;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.c;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V"}, k = 3, mv = {2, 3, 0})
@DebugMetadata(c = "com.newleaf.app.android.victor.extend.ViewExtendKt$getSysAnimatorScale$1", f = "ViewExtend.kt", i = {1}, l = {217, 228}, m = "invokeSuspend", n = {"e"}, nl = {Sdk.SDKError.Reason.PRIVACY_ICON_FALLBACK_ERROR_VALUE, 230}, s = {"L$0"}, v = 2)
public final class ViewExtendKt$getSysAnimatorScale$1 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    final /* synthetic */ Function1<Float, Unit> $callback;
    final /* synthetic */ View $this_getSysAnimatorScale;
    Object L$0;
    int label;

    /* JADX INFO: renamed from: com.newleaf.app.android.victor.extend.ViewExtendKt$getSysAnimatorScale$1$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V"}, k = 3, mv = {2, 3, 0})
    @DebugMetadata(c = "com.newleaf.app.android.victor.extend.ViewExtendKt$getSysAnimatorScale$1$1", f = "ViewExtend.kt", i = {0}, l = {224}, m = "invokeSuspend", n = {"scale"}, nl = {225}, s = {"F$0"}, v = 2)
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
        final /* synthetic */ Function1<Float, Unit> $callback;
        final /* synthetic */ View $this_getSysAnimatorScale;
        float F$0;
        int label;

        /* JADX INFO: renamed from: com.newleaf.app.android.victor.extend.ViewExtendKt$getSysAnimatorScale$1$1$1, reason: invalid class name and collision with other inner class name */
        /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V"}, k = 3, mv = {2, 3, 0})
        @DebugMetadata(c = "com.newleaf.app.android.victor.extend.ViewExtendKt$getSysAnimatorScale$1$1$1", f = "ViewExtend.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
        public static final class C03881 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
            final /* synthetic */ Function1<Float, Unit> $callback;
            final /* synthetic */ float $scale;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public C03881(Function1<? super Float, Unit> function1, float f, Continuation<? super C03881> continuation) {
                super(2, continuation);
                this.$callback = function1;
                this.$scale = f;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C03881(this.$callback, this.$scale, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
                return ((C03881) create(ws1Var, continuation)).invokeSuspend(Unit.a);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                m55.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    j2b.h("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                b.b(obj);
                this.$callback.invoke(Boxing.boxFloat(this.$scale));
                return Unit.a;
            }

            public final Object invokeSuspend$$forInline(Object obj) {
                this.$callback.invoke(Float.valueOf(this.$scale));
                return Unit.a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public AnonymousClass1(View view, Function1<? super Float, Unit> function1, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$this_getSysAnimatorScale = view;
            this.$callback = function1;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$this_getSysAnimatorScale, this.$callback, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(ws1Var, continuation)).invokeSuspend(Unit.a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
            int i2 = this.label;
            if (i2 == 0) {
                b.b(obj);
                float f = Settings.Global.getFloat(this.$this_getSysAnimatorScale.getContext().getContentResolver(), "animator_duration_scale", 1.0f);
                rv.S("ViewExtend", "getAnimatorScale scale==>" + f);
                pa2 pa2Var = ow2.a;
                yg4 yg4Var = b46.a;
                C03881 c03881 = new C03881(this.$callback, f, null);
                this.F$0 = f;
                this.label = 1;
                if (ki1.S(yg4Var, c03881, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i2 != 1) {
                    j2b.h("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                b.b(obj);
            }
            return Unit.a;
        }

        public final Object invokeSuspend$$forInline(Object obj) throws Throwable {
            float f = Settings.Global.getFloat(this.$this_getSysAnimatorScale.getContext().getContentResolver(), "animator_duration_scale", 1.0f);
            rv.S("ViewExtend", "getAnimatorScale scale==>" + f);
            pa2 pa2Var = ow2.a;
            ki1.S(b46.a, new C03881(this.$callback, f, null), this);
            return Unit.a;
        }
    }

    /* JADX INFO: renamed from: com.newleaf.app.android.victor.extend.ViewExtendKt$getSysAnimatorScale$1$2, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V"}, k = 3, mv = {2, 3, 0})
    @DebugMetadata(c = "com.newleaf.app.android.victor.extend.ViewExtendKt$getSysAnimatorScale$1$2", f = "ViewExtend.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
    public static final class AnonymousClass2 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
        final /* synthetic */ Function1<Float, Unit> $callback;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public AnonymousClass2(Function1<? super Float, Unit> function1, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$callback = function1;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass2(this.$callback, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
            return ((AnonymousClass2) create(ws1Var, continuation)).invokeSuspend(Unit.a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            m55.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            b.b(obj);
            this.$callback.invoke(Boxing.boxFloat(0.0f));
            return Unit.a;
        }

        public final Object invokeSuspend$$forInline(Object obj) {
            this.$callback.invoke(Float.valueOf(0.0f));
            return Unit.a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ViewExtendKt$getSysAnimatorScale$1(View view, Function1<? super Float, Unit> function1, Continuation<? super ViewExtendKt$getSysAnimatorScale$1> continuation) {
        super(2, continuation);
        this.$this_getSysAnimatorScale = view;
        this.$callback = function1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ViewExtendKt$getSysAnimatorScale$1(this.$this_getSysAnimatorScale, this.$callback, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((ViewExtendKt$getSysAnimatorScale$1) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x0037, code lost:
    
        if (r6 == r0) goto L19;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0064, code lost:
    
        if (defpackage.ki1.S(r1, r4, r6) == r0) goto L19;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0066, code lost:
    
        return r0;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v10 */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r7) {
        /*
            r6 = this;
            java.lang.Object r0 = defpackage.m55.getCOROUTINE_SUSPENDED()
            int r1 = r6.label
            r2 = 0
            r3 = 2
            r4 = 1
            if (r1 == 0) goto L23
            if (r1 == r4) goto L1d
            if (r1 != r3) goto L17
            java.lang.Object r6 = r6.L$0
            java.lang.Exception r6 = (java.lang.Exception) r6
            kotlin.b.b(r7)
            goto L67
        L17:
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.j2b.h(r6)
            return r2
        L1d:
            kotlin.b.b(r7)     // Catch: java.lang.Exception -> L21
            goto L67
        L21:
            r7 = move-exception
            goto L3a
        L23:
            kotlin.b.b(r7)
            com.newleaf.app.android.victor.extend.ViewExtendKt$getSysAnimatorScale$1$1 r7 = new com.newleaf.app.android.victor.extend.ViewExtendKt$getSysAnimatorScale$1$1     // Catch: java.lang.Exception -> L21
            android.view.View r1 = r6.$this_getSysAnimatorScale     // Catch: java.lang.Exception -> L21
            kotlin.jvm.functions.Function1<java.lang.Float, kotlin.Unit> r5 = r6.$callback     // Catch: java.lang.Exception -> L21
            r7.<init>(r1, r5, r2)     // Catch: java.lang.Exception -> L21
            r6.label = r4     // Catch: java.lang.Exception -> L21
            r4 = 300(0x12c, double:1.48E-321)
            java.lang.Object r6 = kotlinx.coroutines.c.j(r4, r7, r6)     // Catch: java.lang.Exception -> L21
            if (r6 != r0) goto L67
            goto L66
        L3a:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r4 = "getAnimatorScale Exception "
            r1.<init>(r4)
            r1.append(r7)
            java.lang.String r1 = r1.toString()
            java.lang.String r4 = "ViewExtend"
            defpackage.rv.S(r4, r1)
            pa2 r1 = defpackage.ow2.a
            yg4 r1 = defpackage.b46.a
            com.newleaf.app.android.victor.extend.ViewExtendKt$getSysAnimatorScale$1$2 r4 = new com.newleaf.app.android.victor.extend.ViewExtendKt$getSysAnimatorScale$1$2
            kotlin.jvm.functions.Function1<java.lang.Float, kotlin.Unit> r5 = r6.$callback
            r4.<init>(r5, r2)
            java.lang.Object r7 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r7)
            r6.L$0 = r7
            r6.label = r3
            java.lang.Object r6 = defpackage.ki1.S(r1, r4, r6)
            if (r6 != r0) goto L67
        L66:
            return r0
        L67:
            kotlin.Unit r6 = kotlin.Unit.a
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.newleaf.app.android.victor.extend.ViewExtendKt$getSysAnimatorScale$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    public final Object invokeSuspend$$forInline(Object obj) throws Throwable {
        try {
            c.j(300L, new AnonymousClass1(this.$this_getSysAnimatorScale, this.$callback, null), this);
        } catch (Exception e) {
            rv.S("ViewExtend", "getAnimatorScale Exception " + e);
            pa2 pa2Var = ow2.a;
            ki1.S(b46.a, new AnonymousClass2(this.$callback, null), this);
        }
        return Unit.a;
    }
}
