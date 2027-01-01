package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal;

import android.view.View;
import defpackage.b88;
import defpackage.e88;
import defpackage.gr3;
import defpackage.j2b;
import defpackage.m55;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@DebugMetadata(c = "com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ViewVisibilityTrackerImpl$isVisibleFlow$1", f = "ViewVisibilityTracker.kt", i = {}, l = {44}, m = "invokeSuspend", n = {}, s = {})
public final class T$b extends SuspendLambda implements Function2<e88, Continuation<? super Unit>, Object> {
    public int a;
    public /* synthetic */ Object b;
    public final /* synthetic */ View c;
    public final /* synthetic */ r d;

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @DebugMetadata(c = "com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ViewVisibilityTrackerImpl$isVisibleFlow$1$1", f = "ViewVisibilityTracker.kt", i = {}, l = {47, 56}, m = "invokeSuspend", n = {}, s = {})
    public static final class a extends SuspendLambda implements Function2<Boolean, Continuation<? super Unit>, Object> {
        public int a;
        public /* synthetic */ boolean b;
        public final /* synthetic */ View c;
        public final /* synthetic */ e88 d;
        public final /* synthetic */ r e;

        /* JADX INFO: renamed from: com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.T$b$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
        @DebugMetadata(c = "com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ViewVisibilityTrackerImpl$isVisibleFlow$1$1$1", f = "ViewVisibilityTracker.kt", i = {}, l = {50, 52}, m = "invokeSuspend", n = {}, s = {})
        public static final class C0332a extends SuspendLambda implements Function2<Boolean, Continuation<? super Unit>, Object> {
            public int a;
            public /* synthetic */ Object b;
            public final /* synthetic */ r c;
            public final /* synthetic */ View d;
            public final /* synthetic */ e88 e;

            /* JADX INFO: renamed from: com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.T$b$a$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
            @DebugMetadata(c = "com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ViewVisibilityTrackerImpl$isVisibleFlow$1$1$1$1", f = "ViewVisibilityTracker.kt", i = {}, l = {50}, m = "invokeSuspend", n = {}, s = {})
            public static final class C0333a extends SuspendLambda implements Function2<Boolean, Continuation<? super Unit>, Object> {
                public int a;
                public /* synthetic */ boolean b;
                public final /* synthetic */ e88 c;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C0333a(e88 e88Var, Continuation<? super C0333a> continuation) {
                    super(2, continuation);
                    this.c = e88Var;
                }

                public final Object a(boolean z, Continuation<? super Unit> continuation) {
                    return ((C0333a) create(Boolean.valueOf(z), continuation)).invokeSuspend(Unit.a);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    C0333a c0333a = new C0333a(this.c, continuation);
                    c0333a.b = ((Boolean) obj).booleanValue();
                    return c0333a;
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    return a(((Boolean) obj).booleanValue(), (Continuation) obj2);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
                    int i2 = this.a;
                    if (i2 == 0) {
                        kotlin.b.b(obj);
                        boolean z = this.b;
                        e88 e88Var = this.c;
                        Boolean boolBoxBoolean = Boxing.boxBoolean(z);
                        this.a = 1;
                        if (((b88) e88Var).f.x(boolBoxBoolean, this) == coroutine_suspended) {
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
            public C0332a(r rVar, View view, e88 e88Var, Continuation<? super C0332a> continuation) {
                super(2, continuation);
                this.c = rVar;
                this.d = view;
                this.e = e88Var;
            }

            @Override // kotlin.jvm.functions.Function2
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object invoke(Boolean bool, Continuation<? super Unit> continuation) {
                return ((C0332a) create(bool, continuation)).invokeSuspend(Unit.a);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                C0332a c0332a = new C0332a(this.c, this.d, this.e, continuation);
                c0332a.b = obj;
                return c0332a;
            }

            /* JADX WARN: Code restructure failed: missing block: B:13:0x0042, code lost:
            
                if (kotlinx.coroutines.flow.e.f(r6, r1, r5) == r0) goto L17;
             */
            /* JADX WARN: Code restructure failed: missing block: B:16:0x0055, code lost:
            
                if (((defpackage.b88) r6).f.x(r1, r5) == r0) goto L17;
             */
            /* JADX WARN: Code restructure failed: missing block: B:17:0x0057, code lost:
            
                return r0;
             */
            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct code enable 'Show inconsistent code' option in preferences
            */
            public final java.lang.Object invokeSuspend(java.lang.Object r6) {
                /*
                    r5 = this;
                    java.lang.Object r0 = defpackage.m55.getCOROUTINE_SUSPENDED()
                    int r1 = r5.a
                    r2 = 2
                    r3 = 1
                    if (r1 == 0) goto L1a
                    if (r1 == r3) goto L16
                    if (r1 != r2) goto Lf
                    goto L16
                Lf:
                    java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
                    defpackage.j2b.h(r5)
                    r5 = 0
                    return r5
                L16:
                    kotlin.b.b(r6)
                    goto L58
                L1a:
                    kotlin.b.b(r6)
                    java.lang.Object r6 = r5.b
                    java.lang.Boolean r6 = (java.lang.Boolean) r6
                    r1 = 0
                    java.lang.Boolean r4 = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r1)
                    boolean r6 = kotlin.jvm.internal.Intrinsics.b(r6, r4)
                    if (r6 != 0) goto L45
                    com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.r r6 = r5.c
                    android.view.View r1 = r5.d
                    gr3 r6 = r6.a(r1)
                    com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.T$b$a$a$a r1 = new com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.T$b$a$a$a
                    e88 r2 = r5.e
                    r4 = 0
                    r1.<init>(r2, r4)
                    r5.a = r3
                    java.lang.Object r5 = kotlinx.coroutines.flow.e.f(r6, r1, r5)
                    if (r5 != r0) goto L58
                    goto L57
                L45:
                    e88 r6 = r5.e
                    java.lang.Boolean r1 = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r1)
                    r5.a = r2
                    b88 r6 = (defpackage.b88) r6
                    kotlinx.coroutines.channels.a r6 = r6.f
                    java.lang.Object r5 = r6.x(r1, r5)
                    if (r5 != r0) goto L58
                L57:
                    return r0
                L58:
                    kotlin.Unit r5 = kotlin.Unit.a
                    return r5
                */
                throw new UnsupportedOperationException("Method not decompiled: com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.T$b.a.C0332a.invokeSuspend(java.lang.Object):java.lang.Object");
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(View view, e88 e88Var, r rVar, Continuation<? super a> continuation) {
            super(2, continuation);
            this.c = view;
            this.d = e88Var;
            this.e = rVar;
        }

        public final Object a(boolean z, Continuation<? super Unit> continuation) {
            return ((a) create(Boolean.valueOf(z), continuation)).invokeSuspend(Unit.a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            a aVar = new a(this.c, this.d, this.e, continuation);
            aVar.b = ((Boolean) obj).booleanValue();
            return aVar;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            return a(((Boolean) obj).booleanValue(), (Continuation) obj2);
        }

        /* JADX WARN: Code restructure failed: missing block: B:20:0x005b, code lost:
        
            if (kotlinx.coroutines.flow.e.f(r8, r1, r7) == r0) goto L24;
         */
        /* JADX WARN: Code restructure failed: missing block: B:23:0x006f, code lost:
        
            if (((defpackage.b88) r8).f.x(r1, r7) == r0) goto L24;
         */
        /* JADX WARN: Code restructure failed: missing block: B:24:0x0071, code lost:
        
            return r0;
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
                if (r1 == 0) goto L1a
                if (r1 == r4) goto L16
                if (r1 != r3) goto L10
                goto L16
            L10:
                java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
                defpackage.j2b.h(r7)
                return r2
            L16:
                kotlin.b.b(r8)
                goto L72
            L1a:
                kotlin.b.b(r8)
                boolean r8 = r7.b
                if (r8 == 0) goto L5e
                android.view.View r8 = r7.c
                ds5 r8 = defpackage.xz8.D(r8)
                if (r8 == 0) goto L3f
                qr5 r8 = r8.getLifecycle()
                if (r8 != 0) goto L30
                goto L3f
            L30:
                com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.U$b r1 = new com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.U$b
                r1.<init>(r8, r2)
                kotlinx.coroutines.flow.b r8 = new kotlinx.coroutines.flow.b
                r8.<init>(r1)
                gr3 r8 = com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.d0.d(r8)
                goto L4a
            L3f:
                com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.U$c r8 = new com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.U$c
                r8.<init>(r2)
                x39 r1 = new x39
                r1.<init>(r8)
                r8 = r1
            L4a:
                com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.T$b$a$a r1 = new com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.T$b$a$a
                com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.r r3 = r7.e
                android.view.View r5 = r7.c
                e88 r6 = r7.d
                r1.<init>(r3, r5, r6, r2)
                r7.a = r4
                java.lang.Object r7 = kotlinx.coroutines.flow.e.f(r8, r1, r7)
                if (r7 != r0) goto L72
                goto L71
            L5e:
                e88 r8 = r7.d
                r1 = 0
                java.lang.Boolean r1 = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r1)
                r7.a = r3
                b88 r8 = (defpackage.b88) r8
                kotlinx.coroutines.channels.a r8 = r8.f
                java.lang.Object r7 = r8.x(r1, r7)
                if (r7 != r0) goto L72
            L71:
                return r0
            L72:
                kotlin.Unit r7 = kotlin.Unit.a
                return r7
            */
            throw new UnsupportedOperationException("Method not decompiled: com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.T$b.a.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public T$b(View view, r rVar, Continuation<? super T$b> continuation) {
        super(2, continuation);
        this.c = view;
        this.d = rVar;
    }

    @Override // kotlin.jvm.functions.Function2
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final Object invoke(e88 e88Var, Continuation<? super Unit> continuation) {
        return ((T$b) create(e88Var, continuation)).invokeSuspend(Unit.a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        T$b t$b = new T$b(this.c, this.d, continuation);
        t$b.b = obj;
        return t$b;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i2 = this.a;
        if (i2 == 0) {
            kotlin.b.b(obj);
            e88 e88Var = (e88) this.b;
            gr3 gr3VarD = d0.d(new kotlinx.coroutines.flow.b(new U$a(this.c, null)));
            a aVar = new a(this.c, e88Var, this.d, null);
            this.a = 1;
            if (kotlinx.coroutines.flow.e.f(gr3VarD, aVar, this) == coroutine_suspended) {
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
