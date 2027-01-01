package androidx.compose.foundation.gestures;

import com.vungle.ads.internal.protos.Sdk;
import defpackage.abc;
import defpackage.c28;
import defpackage.i28;
import defpackage.j2b;
import defpackage.m55;
import defpackage.u44;
import defpackage.vc7;
import defpackage.ws1;
import defpackage.za0;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.RestrictedSuspendLambda;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Li28;", "", "<anonymous>", "(Li28;)V"}, k = 3, mv = {1, 6, 0})
@DebugMetadata(c = "androidx.compose.foundation.gestures.TapGestureDetectorKt$detectTapAndPress$2", f = "TapGestureDetector.kt", i = {}, l = {206}, m = "invokeSuspend", n = {}, s = {})
final class TapGestureDetectorKt$detectTapAndPress$2 extends SuspendLambda implements Function2<i28, Continuation<? super Unit>, Object> {
    final /* synthetic */ u44 $onPress;
    final /* synthetic */ Function1<vc7, Unit> $onTap;
    final /* synthetic */ b $pressScope;
    private /* synthetic */ Object L$0;
    int label;

    /* JADX INFO: renamed from: androidx.compose.foundation.gestures.TapGestureDetectorKt$detectTapAndPress$2$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V"}, k = 3, mv = {1, 6, 0})
    @DebugMetadata(c = "androidx.compose.foundation.gestures.TapGestureDetectorKt$detectTapAndPress$2$1", f = "TapGestureDetector.kt", i = {}, l = {208}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
        final /* synthetic */ i28 $$this$forEachGesture;
        final /* synthetic */ u44 $onPress;
        final /* synthetic */ Function1<vc7, Unit> $onTap;
        final /* synthetic */ b $pressScope;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX INFO: renamed from: androidx.compose.foundation.gestures.TapGestureDetectorKt$detectTapAndPress$2$1$1, reason: invalid class name and collision with other inner class name */
        /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lza0;", "", "<anonymous>", "(Lza0;)V"}, k = 3, mv = {1, 6, 0})
        @DebugMetadata(c = "androidx.compose.foundation.gestures.TapGestureDetectorKt$detectTapAndPress$2$1$1", f = "TapGestureDetector.kt", i = {0}, l = {210, 216}, m = "invokeSuspend", n = {"$this$awaitPointerEventScope"}, s = {"L$0"})
        public static final class C00011 extends RestrictedSuspendLambda implements Function2<za0, Continuation<? super Unit>, Object> {
            final /* synthetic */ ws1 $$this$coroutineScope;
            final /* synthetic */ u44 $onPress;
            final /* synthetic */ Function1<vc7, Unit> $onTap;
            final /* synthetic */ b $pressScope;
            private /* synthetic */ Object L$0;
            int label;

            /* JADX INFO: renamed from: androidx.compose.foundation.gestures.TapGestureDetectorKt$detectTapAndPress$2$1$1$1, reason: invalid class name and collision with other inner class name */
            /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
            @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V"}, k = 3, mv = {1, 6, 0})
            @DebugMetadata(c = "androidx.compose.foundation.gestures.TapGestureDetectorKt$detectTapAndPress$2$1$1$1", f = "TapGestureDetector.kt", i = {}, l = {Sdk.SDKError.Reason.INVALID_ADUNIT_BID_PAYLOAD_VALUE}, m = "invokeSuspend", n = {}, s = {})
            public static final class C00021 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
                final /* synthetic */ c28 $down;
                final /* synthetic */ u44 $onPress;
                final /* synthetic */ b $pressScope;
                int label;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C00021(u44 u44Var, b bVar, c28 c28Var, Continuation<? super C00021> continuation) {
                    super(2, continuation);
                    this.$onPress = u44Var;
                    this.$pressScope = bVar;
                    this.$down = c28Var;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                @NotNull
                public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
                    return new C00021(this.$onPress, this.$pressScope, this.$down, continuation);
                }

                @Override // kotlin.jvm.functions.Function2
                @Nullable
                public final Object invoke(@NotNull ws1 ws1Var, @Nullable Continuation<? super Unit> continuation) {
                    return ((C00021) create(ws1Var, continuation)).invokeSuspend(Unit.a);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                @Nullable
                public final Object invokeSuspend(@NotNull Object obj) {
                    Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
                    int i2 = this.label;
                    if (i2 == 0) {
                        kotlin.b.b(obj);
                        u44 u44Var = this.$onPress;
                        b bVar = this.$pressScope;
                        vc7 vc7Var = new vc7(this.$down.c);
                        this.label = 1;
                        if (u44Var.invoke(bVar, vc7Var, this) == coroutine_suspended) {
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
            public C00011(u44 u44Var, ws1 ws1Var, b bVar, Function1<? super vc7, Unit> function1, Continuation<? super C00011> continuation) {
                super(2, continuation);
                this.$onPress = u44Var;
                this.$$this$coroutineScope = ws1Var;
                this.$pressScope = bVar;
                this.$onTap = function1;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            @NotNull
            public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
                C00011 c00011 = new C00011(this.$onPress, this.$$this$coroutineScope, this.$pressScope, this.$onTap, continuation);
                c00011.L$0 = obj;
                return c00011;
            }

            @Override // kotlin.jvm.functions.Function2
            @Nullable
            public final Object invoke(@NotNull za0 za0Var, @Nullable Continuation<? super Unit> continuation) {
                return ((C00011) create(za0Var, continuation)).invokeSuspend(Unit.a);
            }

            /* JADX WARN: Code restructure failed: missing block: B:17:0x0058, code lost:
            
                if (r10 == r0) goto L18;
             */
            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            @org.jetbrains.annotations.Nullable
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct code enable 'Show inconsistent code' option in preferences
            */
            public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r10) {
                /*
                    r9 = this;
                    java.lang.Object r0 = defpackage.m55.getCOROUTINE_SUSPENDED()
                    int r1 = r9.label
                    r2 = 2
                    r3 = 0
                    r4 = 1
                    if (r1 == 0) goto L21
                    if (r1 == r4) goto L19
                    if (r1 != r2) goto L13
                    kotlin.b.b(r10)
                    goto L5b
                L13:
                    java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
                    defpackage.j2b.h(r9)
                    return r3
                L19:
                    java.lang.Object r1 = r9.L$0
                    za0 r1 = (defpackage.za0) r1
                    kotlin.b.b(r10)
                    goto L38
                L21:
                    kotlin.b.b(r10)
                    java.lang.Object r10 = r9.L$0
                    r1 = r10
                    za0 r1 = (defpackage.za0) r1
                    r9.L$0 = r1
                    r9.label = r4
                    u44 r10 = androidx.compose.foundation.gestures.d.a
                    androidx.compose.ui.input.pointer.PointerEventPass r10 = androidx.compose.ui.input.pointer.PointerEventPass.Main
                    java.lang.Object r10 = androidx.compose.foundation.gestures.d.a(r1, r10, r4, r9)
                    if (r10 != r0) goto L38
                    goto L5a
                L38:
                    c28 r10 = (defpackage.c28) r10
                    r10.a()
                    u44 r5 = r9.$onPress
                    u44 r6 = androidx.compose.foundation.gestures.d.a
                    if (r5 == r6) goto L50
                    ws1 r6 = r9.$$this$coroutineScope
                    androidx.compose.foundation.gestures.TapGestureDetectorKt$detectTapAndPress$2$1$1$1 r7 = new androidx.compose.foundation.gestures.TapGestureDetectorKt$detectTapAndPress$2$1$1$1
                    androidx.compose.foundation.gestures.b r8 = r9.$pressScope
                    r7.<init>(r5, r8, r10, r3)
                    r10 = 3
                    defpackage.ki1.C(r6, r3, r3, r7, r10)
                L50:
                    r9.L$0 = r3
                    r9.label = r2
                    java.lang.Object r10 = androidx.compose.foundation.gestures.d.c(r1, r9)
                    if (r10 != r0) goto L5b
                L5a:
                    return r0
                L5b:
                    c28 r10 = (defpackage.c28) r10
                    if (r10 != 0) goto L69
                    androidx.compose.foundation.gestures.b r9 = r9.$pressScope
                    r9.c = r4
                    kotlinx.coroutines.sync.a r9 = r9.d
                    r9.b(r3)
                    goto L83
                L69:
                    r10.a()
                    androidx.compose.foundation.gestures.b r0 = r9.$pressScope
                    r0.b = r4
                    kotlinx.coroutines.sync.a r0 = r0.d
                    r0.b(r3)
                    kotlin.jvm.functions.Function1<vc7, kotlin.Unit> r9 = r9.$onTap
                    if (r9 == 0) goto L83
                    long r0 = r10.c
                    vc7 r10 = new vc7
                    r10.<init>(r0)
                    r9.invoke(r10)
                L83:
                    kotlin.Unit r9 = kotlin.Unit.a
                    return r9
                */
                throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.gestures.TapGestureDetectorKt$detectTapAndPress$2.AnonymousClass1.C00011.invokeSuspend(java.lang.Object):java.lang.Object");
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public AnonymousClass1(b bVar, i28 i28Var, u44 u44Var, Function1<? super vc7, Unit> function1, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$pressScope = bVar;
            this.$$this$forEachGesture = i28Var;
            this.$onPress = u44Var;
            this.$onTap = function1;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$pressScope, this.$$this$forEachGesture, this.$onPress, this.$onTap, continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        public final Object invoke(@NotNull ws1 ws1Var, @Nullable Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(ws1Var, continuation)).invokeSuspend(Unit.a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
            int i2 = this.label;
            if (i2 == 0) {
                kotlin.b.b(obj);
                ws1 ws1Var = (ws1) this.L$0;
                b bVar = this.$pressScope;
                bVar.d.h();
                bVar.b = false;
                bVar.c = false;
                i28 i28Var = this.$$this$forEachGesture;
                C00011 c00011 = new C00011(this.$onPress, ws1Var, this.$pressScope, this.$onTap, null);
                this.label = 1;
                if (((androidx.compose.ui.input.pointer.c) i28Var).J(c00011, this) == coroutine_suspended) {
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
    public TapGestureDetectorKt$detectTapAndPress$2(b bVar, u44 u44Var, Function1<? super vc7, Unit> function1, Continuation<? super TapGestureDetectorKt$detectTapAndPress$2> continuation) {
        super(2, continuation);
        this.$pressScope = bVar;
        this.$onPress = u44Var;
        this.$onTap = function1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        TapGestureDetectorKt$detectTapAndPress$2 tapGestureDetectorKt$detectTapAndPress$2 = new TapGestureDetectorKt$detectTapAndPress$2(this.$pressScope, this.$onPress, this.$onTap, continuation);
        tapGestureDetectorKt$detectTapAndPress$2.L$0 = obj;
        return tapGestureDetectorKt$detectTapAndPress$2;
    }

    @Override // kotlin.jvm.functions.Function2
    @Nullable
    public final Object invoke(@NotNull i28 i28Var, @Nullable Continuation<? super Unit> continuation) {
        return ((TapGestureDetectorKt$detectTapAndPress$2) create(i28Var, continuation)).invokeSuspend(Unit.a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i2 = this.label;
        if (i2 == 0) {
            kotlin.b.b(obj);
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$pressScope, (i28) this.L$0, this.$onPress, this.$onTap, null);
            this.label = 1;
            if (abc.v(anonymousClass1, this) == coroutine_suspended) {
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
