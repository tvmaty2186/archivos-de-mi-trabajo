package androidx.compose.foundation;

import androidx.compose.runtime.e;
import androidx.compose.runtime.f;
import defpackage.al1;
import defpackage.ax2;
import defpackage.bl4;
import defpackage.bm6;
import defpackage.bx2;
import defpackage.ck6;
import defpackage.cl4;
import defpackage.hya;
import defpackage.i28;
import defpackage.j2b;
import defpackage.kr6;
import defpackage.lr6;
import defpackage.m55;
import defpackage.u44;
import defpackage.uq1;
import defpackage.ws1;
import defpackage.za0;
import defpackage.zk1;
import defpackage.zl6;
import defpackage.zr6;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.RestrictedSuspendLambda;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import net.premiumads.sdk.PremiumAdConstants;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000*\u00020\u0000H\u000b¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lbm6;", "invoke", "(Lbm6;Lal1;I)Lbm6;", "<anonymous>"}, k = 3, mv = {1, 6, 0})
final class HoverableKt$hoverable$2 extends Lambda implements u44 {
    final /* synthetic */ boolean $enabled;
    final /* synthetic */ kr6 $interactionSource;

    /* JADX INFO: renamed from: androidx.compose.foundation.HoverableKt$hoverable$2$2, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(k = 3, mv = {1, 6, 0}, xi = 48)
    @DebugMetadata(c = "androidx.compose.foundation.HoverableKt$hoverable$2$2", f = "Hoverable.kt", i = {}, l = {PremiumAdConstants.ERROR_PREMIUMADS_NOT_INITIALIZED}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass2 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
        final /* synthetic */ boolean $enabled;
        final /* synthetic */ zr6 $hoverInteraction$delegate;
        final /* synthetic */ kr6 $interactionSource;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(boolean z, zr6 zr6Var, kr6 kr6Var, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$enabled = z;
            this.$hoverInteraction$delegate = zr6Var;
            this.$interactionSource = kr6Var;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return new AnonymousClass2(this.$enabled, this.$hoverInteraction$delegate, this.$interactionSource, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        public final Object invoke(@NotNull ws1 ws1Var, @Nullable Continuation<? super Unit> continuation) {
            return ((AnonymousClass2) create(ws1Var, continuation)).invokeSuspend(Unit.a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
            int i2 = this.label;
            if (i2 == 0) {
                kotlin.b.b(obj);
                if (!this.$enabled) {
                    zr6 zr6Var = this.$hoverInteraction$delegate;
                    kr6 kr6Var = this.$interactionSource;
                    this.label = 1;
                    if (HoverableKt$hoverable$2.access$invoke$emitExit(zr6Var, kr6Var, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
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

    /* JADX INFO: renamed from: androidx.compose.foundation.HoverableKt$hoverable$2$3, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(k = 3, mv = {1, 6, 0}, xi = 48)
    @DebugMetadata(c = "androidx.compose.foundation.HoverableKt$hoverable$2$3", f = "Hoverable.kt", i = {}, l = {102}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass3 extends SuspendLambda implements Function2<i28, Continuation<? super Unit>, Object> {
        final /* synthetic */ zr6 $hoverInteraction$delegate;
        final /* synthetic */ kr6 $interactionSource;
        final /* synthetic */ ws1 $scope;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX INFO: renamed from: androidx.compose.foundation.HoverableKt$hoverable$2$3$1, reason: invalid class name */
        /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
        @Metadata(k = 3, mv = {1, 6, 0}, xi = 48)
        @DebugMetadata(c = "androidx.compose.foundation.HoverableKt$hoverable$2$3$1", f = "Hoverable.kt", i = {0}, l = {104}, m = "invokeSuspend", n = {"$this$awaitPointerEventScope"}, s = {"L$0"})
        public static final class AnonymousClass1 extends RestrictedSuspendLambda implements Function2<za0, Continuation<? super Unit>, Object> {
            final /* synthetic */ CoroutineContext $currentContext;
            final /* synthetic */ zr6 $hoverInteraction$delegate;
            final /* synthetic */ kr6 $interactionSource;
            final /* synthetic */ ws1 $scope;
            private /* synthetic */ Object L$0;
            int label;

            /* JADX INFO: renamed from: androidx.compose.foundation.HoverableKt$hoverable$2$3$1$1, reason: invalid class name and collision with other inner class name */
            /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
            @Metadata(k = 3, mv = {1, 6, 0}, xi = 48)
            @DebugMetadata(c = "androidx.compose.foundation.HoverableKt$hoverable$2$3$1$1", f = "Hoverable.kt", i = {}, l = {106}, m = "invokeSuspend", n = {}, s = {})
            public static final class C00001 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
                final /* synthetic */ zr6 $hoverInteraction$delegate;
                final /* synthetic */ kr6 $interactionSource;
                int label;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C00001(kr6 kr6Var, zr6 zr6Var, Continuation<? super C00001> continuation) {
                    super(2, continuation);
                    this.$interactionSource = kr6Var;
                    this.$hoverInteraction$delegate = zr6Var;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                @NotNull
                public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
                    return new C00001(this.$interactionSource, this.$hoverInteraction$delegate, continuation);
                }

                @Override // kotlin.jvm.functions.Function2
                @Nullable
                public final Object invoke(@NotNull ws1 ws1Var, @Nullable Continuation<? super Unit> continuation) {
                    return ((C00001) create(ws1Var, continuation)).invokeSuspend(Unit.a);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                @Nullable
                public final Object invokeSuspend(@NotNull Object obj) {
                    Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
                    int i2 = this.label;
                    if (i2 == 0) {
                        kotlin.b.b(obj);
                        kr6 kr6Var = this.$interactionSource;
                        zr6 zr6Var = this.$hoverInteraction$delegate;
                        this.label = 1;
                        if (HoverableKt$hoverable$2.access$invoke$emitEnter(kr6Var, zr6Var, this) == coroutine_suspended) {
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

            /* JADX INFO: renamed from: androidx.compose.foundation.HoverableKt$hoverable$2$3$1$2, reason: invalid class name */
            /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
            @Metadata(k = 3, mv = {1, 6, 0}, xi = 48)
            @DebugMetadata(c = "androidx.compose.foundation.HoverableKt$hoverable$2$3$1$2", f = "Hoverable.kt", i = {}, l = {107}, m = "invokeSuspend", n = {}, s = {})
            public static final class AnonymousClass2 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
                final /* synthetic */ zr6 $hoverInteraction$delegate;
                final /* synthetic */ kr6 $interactionSource;
                int label;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public AnonymousClass2(zr6 zr6Var, kr6 kr6Var, Continuation<? super AnonymousClass2> continuation) {
                    super(2, continuation);
                    this.$hoverInteraction$delegate = zr6Var;
                    this.$interactionSource = kr6Var;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                @NotNull
                public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
                    return new AnonymousClass2(this.$hoverInteraction$delegate, this.$interactionSource, continuation);
                }

                @Override // kotlin.jvm.functions.Function2
                @Nullable
                public final Object invoke(@NotNull ws1 ws1Var, @Nullable Continuation<? super Unit> continuation) {
                    return ((AnonymousClass2) create(ws1Var, continuation)).invokeSuspend(Unit.a);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                @Nullable
                public final Object invokeSuspend(@NotNull Object obj) {
                    Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
                    int i2 = this.label;
                    if (i2 == 0) {
                        kotlin.b.b(obj);
                        zr6 zr6Var = this.$hoverInteraction$delegate;
                        kr6 kr6Var = this.$interactionSource;
                        this.label = 1;
                        if (HoverableKt$hoverable$2.access$invoke$emitExit(zr6Var, kr6Var, this) == coroutine_suspended) {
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
            public AnonymousClass1(CoroutineContext coroutineContext, ws1 ws1Var, kr6 kr6Var, zr6 zr6Var, Continuation<? super AnonymousClass1> continuation) {
                super(2, continuation);
                this.$currentContext = coroutineContext;
                this.$scope = ws1Var;
                this.$interactionSource = kr6Var;
                this.$hoverInteraction$delegate = zr6Var;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            @NotNull
            public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$currentContext, this.$scope, this.$interactionSource, this.$hoverInteraction$delegate, continuation);
                anonymousClass1.L$0 = obj;
                return anonymousClass1;
            }

            @Override // kotlin.jvm.functions.Function2
            @Nullable
            public final Object invoke(@NotNull za0 za0Var, @Nullable Continuation<? super Unit> continuation) {
                return ((AnonymousClass1) create(za0Var, continuation)).invokeSuspend(Unit.a);
            }

            /* JADX WARN: Code duplicated, block: B:11:0x002a  */
            /* JADX WARN: Code duplicated, block: B:13:0x0039 A[RETURN] */
            /* JADX WARN: Code duplicated, block: B:16:0x0043  */
            /* JADX WARN: Code duplicated, block: B:17:0x0052  */
            /* JADX WARN: Code duplicated, block: B:19:0x0055  */
            /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:12:0x0037 -> B:14:0x003a). Please report as a decompilation issue!!! */
            /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
                jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:16:0x0043
                	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
                	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
                	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
                */
            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            @org.jetbrains.annotations.Nullable
            public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r9) {
                /*
                    r8 = this;
                    java.lang.Object r0 = defpackage.m55.getCOROUTINE_SUSPENDED()
                    int r1 = r8.label
                    r2 = 1
                    if (r1 == 0) goto L1a
                    if (r1 != r2) goto L13
                    java.lang.Object r1 = r8.L$0
                    za0 r1 = (defpackage.za0) r1
                    kotlin.b.b(r9)
                    goto L3a
                L13:
                    java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
                    defpackage.j2b.h(r8)
                    r8 = 0
                    return r8
                L1a:
                    kotlin.b.b(r9)
                    java.lang.Object r9 = r8.L$0
                    za0 r9 = (defpackage.za0) r9
                    r1 = r9
                L22:
                    kotlin.coroutines.CoroutineContext r9 = r8.$currentContext
                    boolean r9 = kotlinx.coroutines.c.h(r9)
                    if (r9 == 0) goto L64
                    r8.L$0 = r1
                    r8.label = r2
                    androidx.compose.ui.input.pointer.PointerEventPass r9 = androidx.compose.ui.input.pointer.PointerEventPass.Main
                    r3 = r1
                    i3a r3 = (defpackage.i3a) r3
                    java.lang.Object r9 = r3.b(r9, r8)
                    if (r9 != r0) goto L3a
                    return r0
                L3a:
                    v18 r9 = (defpackage.v18) r9
                    int r9 = r9.c
                    r3 = 4
                    r4 = 3
                    r5 = 0
                    if (r9 != r3) goto L52
                    ws1 r9 = r8.$scope
                    androidx.compose.foundation.HoverableKt$hoverable$2$3$1$1 r3 = new androidx.compose.foundation.HoverableKt$hoverable$2$3$1$1
                    kr6 r6 = r8.$interactionSource
                    zr6 r7 = r8.$hoverInteraction$delegate
                    r3.<init>(r6, r7, r5)
                    defpackage.ki1.C(r9, r5, r5, r3, r4)
                    goto L22
                L52:
                    r3 = 5
                    if (r9 != r3) goto L22
                    ws1 r9 = r8.$scope
                    androidx.compose.foundation.HoverableKt$hoverable$2$3$1$2 r3 = new androidx.compose.foundation.HoverableKt$hoverable$2$3$1$2
                    zr6 r6 = r8.$hoverInteraction$delegate
                    kr6 r7 = r8.$interactionSource
                    r3.<init>(r6, r7, r5)
                    defpackage.ki1.C(r9, r5, r5, r3, r4)
                    goto L22
                L64:
                    kotlin.Unit r8 = kotlin.Unit.a
                    return r8
                */
                throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.HoverableKt$hoverable$2.AnonymousClass3.AnonymousClass1.invokeSuspend(java.lang.Object):java.lang.Object");
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass3(ws1 ws1Var, kr6 kr6Var, zr6 zr6Var, Continuation<? super AnonymousClass3> continuation) {
            super(2, continuation);
            this.$scope = ws1Var;
            this.$interactionSource = kr6Var;
            this.$hoverInteraction$delegate = zr6Var;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            AnonymousClass3 anonymousClass3 = new AnonymousClass3(this.$scope, this.$interactionSource, this.$hoverInteraction$delegate, continuation);
            anonymousClass3.L$0 = obj;
            return anonymousClass3;
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        public final Object invoke(@NotNull i28 i28Var, @Nullable Continuation<? super Unit> continuation) {
            return ((AnonymousClass3) create(i28Var, continuation)).invokeSuspend(Unit.a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
            int i2 = this.label;
            if (i2 == 0) {
                kotlin.b.b(obj);
                i28 i28Var = (i28) this.L$0;
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(getContext(), this.$scope, this.$interactionSource, this.$hoverInteraction$delegate, null);
                this.label = 1;
                if (((androidx.compose.ui.input.pointer.c) i28Var).J(anonymousClass1, this) == coroutine_suspended) {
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
    public HoverableKt$hoverable$2(kr6 kr6Var, boolean z) {
        super(3);
        this.$interactionSource = kr6Var;
        this.$enabled = z;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object access$invoke$emitEnter(kr6 kr6Var, zr6 zr6Var, Continuation continuation) {
        HoverableKt$hoverable$2$invoke$emitEnter$1 hoverableKt$hoverable$2$invoke$emitEnter$1;
        bl4 bl4Var;
        if (continuation instanceof HoverableKt$hoverable$2$invoke$emitEnter$1) {
            hoverableKt$hoverable$2$invoke$emitEnter$1 = (HoverableKt$hoverable$2$invoke$emitEnter$1) continuation;
            int i2 = hoverableKt$hoverable$2$invoke$emitEnter$1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                hoverableKt$hoverable$2$invoke$emitEnter$1.label = i2 - Integer.MIN_VALUE;
            } else {
                hoverableKt$hoverable$2$invoke$emitEnter$1 = new HoverableKt$hoverable$2$invoke$emitEnter$1(continuation);
            }
        } else {
            hoverableKt$hoverable$2$invoke$emitEnter$1 = new HoverableKt$hoverable$2$invoke$emitEnter$1(continuation);
        }
        Object obj = hoverableKt$hoverable$2$invoke$emitEnter$1.result;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i3 = hoverableKt$hoverable$2$invoke$emitEnter$1.label;
        if (i3 == 0) {
            kotlin.b.b(obj);
            if (((bl4) zr6Var.getValue()) == null) {
                bl4 bl4Var2 = new bl4();
                hoverableKt$hoverable$2$invoke$emitEnter$1.L$0 = zr6Var;
                hoverableKt$hoverable$2$invoke$emitEnter$1.L$1 = bl4Var2;
                hoverableKt$hoverable$2$invoke$emitEnter$1.label = 1;
                if (((lr6) kr6Var).a(bl4Var2, hoverableKt$hoverable$2$invoke$emitEnter$1) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                bl4Var = bl4Var2;
            }
            return Unit.a;
        }
        if (i3 != 1) {
            j2b.h("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        bl4Var = (bl4) hoverableKt$hoverable$2$invoke$emitEnter$1.L$1;
        zr6Var = (zr6) hoverableKt$hoverable$2$invoke$emitEnter$1.L$0;
        kotlin.b.b(obj);
        zr6Var.setValue(bl4Var);
        return Unit.a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object access$invoke$emitExit(zr6 zr6Var, kr6 kr6Var, Continuation continuation) {
        HoverableKt$hoverable$2$invoke$emitExit$1 hoverableKt$hoverable$2$invoke$emitExit$1;
        if (continuation instanceof HoverableKt$hoverable$2$invoke$emitExit$1) {
            hoverableKt$hoverable$2$invoke$emitExit$1 = (HoverableKt$hoverable$2$invoke$emitExit$1) continuation;
            int i2 = hoverableKt$hoverable$2$invoke$emitExit$1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                hoverableKt$hoverable$2$invoke$emitExit$1.label = i2 - Integer.MIN_VALUE;
            } else {
                hoverableKt$hoverable$2$invoke$emitExit$1 = new HoverableKt$hoverable$2$invoke$emitExit$1(continuation);
            }
        } else {
            hoverableKt$hoverable$2$invoke$emitExit$1 = new HoverableKt$hoverable$2$invoke$emitExit$1(continuation);
        }
        Object obj = hoverableKt$hoverable$2$invoke$emitExit$1.result;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i3 = hoverableKt$hoverable$2$invoke$emitExit$1.label;
        if (i3 == 0) {
            kotlin.b.b(obj);
            bl4 bl4Var = (bl4) zr6Var.getValue();
            if (bl4Var != null) {
                cl4 cl4Var = new cl4(bl4Var);
                hoverableKt$hoverable$2$invoke$emitExit$1.L$0 = zr6Var;
                hoverableKt$hoverable$2$invoke$emitExit$1.label = 1;
                if (((lr6) kr6Var).a(cl4Var, hoverableKt$hoverable$2$invoke$emitExit$1) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return Unit.a;
        }
        if (i3 != 1) {
            j2b.h("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        zr6Var = (zr6) hoverableKt$hoverable$2$invoke$emitExit$1.L$0;
        kotlin.b.b(obj);
        zr6Var.setValue(null);
        return Unit.a;
    }

    public static final void access$invoke$tryEmitExit(zr6 zr6Var, kr6 kr6Var) {
        bl4 bl4Var = (bl4) zr6Var.getValue();
        if (bl4Var != null) {
            ((lr6) kr6Var).a.e(new cl4(bl4Var));
            zr6Var.setValue(null);
        }
    }

    @NotNull
    public final bm6 invoke(@NotNull bm6 bm6Var, @Nullable al1 al1Var, int i2) {
        bm6Var.getClass();
        androidx.compose.runtime.d dVar = (androidx.compose.runtime.d) al1Var;
        dVar.O(1294013553);
        dVar.O(773894976);
        dVar.O(-492369756);
        Object objF = dVar.F();
        ck6 ck6Var = zk1.a;
        if (objF == ck6Var) {
            f fVar = new f(hya.x(EmptyCoroutineContext.INSTANCE, dVar));
            dVar.V(fVar);
            objF = fVar;
        }
        dVar.p(false);
        uq1 uq1Var = ((f) objF).a;
        dVar.p(false);
        dVar.O(-492369756);
        Object objF2 = dVar.F();
        if (objF2 == ck6Var) {
            objF2 = e.f(null, ck6.e);
            dVar.V(objF2);
        }
        dVar.p(false);
        final zr6 zr6Var = (zr6) objF2;
        final kr6 kr6Var = this.$interactionSource;
        hya.b(kr6Var, new Function1<bx2, ax2>() { // from class: androidx.compose.foundation.HoverableKt$hoverable$2.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            @NotNull
            public final ax2 invoke(@NotNull bx2 bx2Var) {
                bx2Var.getClass();
                return new c(zr6Var, kr6Var);
            }
        }, dVar);
        hya.c(dVar, Boolean.valueOf(this.$enabled), new AnonymousClass2(this.$enabled, zr6Var, this.$interactionSource, null));
        boolean z = this.$enabled;
        bm6 bm6VarB = zl6.a;
        if (z) {
            kr6 kr6Var2 = this.$interactionSource;
            bm6VarB = androidx.compose.ui.input.pointer.d.b(bm6VarB, kr6Var2, new AnonymousClass3(uq1Var, kr6Var2, zr6Var, null));
        }
        dVar.p(false);
        return bm6VarB;
    }

    @Override // defpackage.u44
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
        return invoke((bm6) obj, (al1) obj2, ((Number) obj3).intValue());
    }
}
