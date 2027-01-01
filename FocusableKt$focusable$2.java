package androidx.compose.foundation;

import androidx.compose.runtime.e;
import androidx.compose.runtime.f;
import androidx.compose.ui.focus.g;
import androidx.compose.ui.platform.i;
import defpackage.al1;
import defpackage.ax2;
import defpackage.bm6;
import defpackage.bu3;
import defpackage.bx2;
import defpackage.ck6;
import defpackage.e91;
import defpackage.eq7;
import defpackage.eu3;
import defpackage.fq7;
import defpackage.gs0;
import defpackage.hya;
import defpackage.j2b;
import defpackage.ju3;
import defpackage.ki1;
import defpackage.kr6;
import defpackage.ku3;
import defpackage.lr6;
import defpackage.lu3;
import defpackage.m55;
import defpackage.o3;
import defpackage.ot3;
import defpackage.pt3;
import defpackage.sa9;
import defpackage.ta9;
import defpackage.u44;
import defpackage.uq1;
import defpackage.ws1;
import defpackage.ya9;
import defpackage.za9;
import defpackage.zk1;
import defpackage.zl6;
import defpackage.zr6;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import kotlin.reflect.KProperty;
import kotlinx.coroutines.CoroutineStart;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000*\u00020\u0000H\u000b¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lbm6;", "invoke", "(Lbm6;Lal1;I)Lbm6;", "<anonymous>"}, k = 3, mv = {1, 6, 0})
final class FocusableKt$focusable$2 extends Lambda implements u44 {
    final /* synthetic */ boolean $enabled;
    final /* synthetic */ kr6 $interactionSource;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FocusableKt$focusable$2(kr6 kr6Var, boolean z) {
        super(3);
        this.$interactionSource = kr6Var;
        this.$enabled = z;
    }

    /* JADX INFO: renamed from: access$invoke$lambda-2, reason: not valid java name */
    public static final eq7 m35access$invoke$lambda2(zr6 zr6Var) {
        if (zr6Var.getValue() == null) {
            return null;
        }
        j2b.c();
        return null;
    }

    /* JADX INFO: renamed from: access$invoke$lambda-5, reason: not valid java name */
    public static final boolean m37access$invoke$lambda5(zr6 zr6Var) {
        return ((Boolean) zr6Var.getValue()).booleanValue();
    }

    /* JADX INFO: renamed from: access$invoke$lambda-6, reason: not valid java name */
    public static final void m38access$invoke$lambda6(zr6 zr6Var, boolean z) {
        zr6Var.setValue(Boolean.valueOf(z));
    }

    @NotNull
    public final bm6 invoke(@NotNull bm6 bm6Var, @Nullable al1 al1Var, int i2) {
        bm6 bm6Var2;
        ck6 ck6Var = ck6.e;
        bm6Var.getClass();
        androidx.compose.runtime.d dVar = (androidx.compose.runtime.d) al1Var;
        dVar.O(1871352361);
        dVar.O(773894976);
        dVar.O(-492369756);
        Object objF = dVar.F();
        ck6 ck6Var2 = zk1.a;
        if (objF == ck6Var2) {
            f fVar = new f(hya.x(EmptyCoroutineContext.INSTANCE, dVar));
            dVar.V(fVar);
            objF = fVar;
        }
        dVar.p(false);
        final uq1 uq1Var = ((f) objF).a;
        dVar.p(false);
        dVar.O(-492369756);
        Object objF2 = dVar.F();
        if (objF2 == ck6Var2) {
            objF2 = e.f(null, ck6Var);
            dVar.V(objF2);
        }
        dVar.p(false);
        final zr6 zr6Var = (zr6) objF2;
        dVar.O(-492369756);
        Object objF3 = dVar.F();
        if (objF3 == ck6Var2) {
            objF3 = e.f(null, ck6Var);
            dVar.V(objF3);
        }
        dVar.p(false);
        final zr6 zr6Var2 = (zr6) objF3;
        dVar.O(-492369756);
        Object objF4 = dVar.F();
        if (objF4 == ck6Var2) {
            objF4 = e.f(Boolean.FALSE, ck6Var);
            dVar.V(objF4);
        }
        dVar.p(false);
        final zr6 zr6Var3 = (zr6) objF4;
        dVar.O(-492369756);
        Object objF5 = dVar.F();
        if (objF5 == ck6Var2) {
            objF5 = new bu3();
            dVar.V(objF5);
        }
        dVar.p(false);
        final bu3 bu3Var = (bu3) objF5;
        dVar.O(-492369756);
        Object objF6 = dVar.F();
        if (objF6 == ck6Var2) {
            objF6 = new androidx.compose.foundation.relocation.b();
            dVar.V(objF6);
        }
        dVar.p(false);
        final gs0 gs0Var = (gs0) objF6;
        final kr6 kr6Var = this.$interactionSource;
        hya.b(kr6Var, new Function1<bx2, ax2>() { // from class: androidx.compose.foundation.FocusableKt$focusable$2.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            @NotNull
            public final ax2 invoke(@NotNull bx2 bx2Var) {
                bx2Var.getClass();
                return new e91(kr6Var, zr6Var, 1);
            }
        }, dVar);
        Boolean boolValueOf = Boolean.valueOf(this.$enabled);
        final boolean z = this.$enabled;
        final kr6 kr6Var2 = this.$interactionSource;
        hya.b(boolValueOf, new Function1<bx2, ax2>() { // from class: androidx.compose.foundation.FocusableKt$focusable$2.2

            /* JADX INFO: renamed from: androidx.compose.foundation.FocusableKt$focusable$2$2$1, reason: invalid class name */
            /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
            @Metadata(k = 3, mv = {1, 6, 0}, xi = 48)
            @DebugMetadata(c = "androidx.compose.foundation.FocusableKt$focusable$2$2$1", f = "Focusable.kt", i = {}, l = {105}, m = "invokeSuspend", n = {}, s = {})
            public static final class AnonymousClass1 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
                final /* synthetic */ zr6 $focusedInteraction;
                final /* synthetic */ kr6 $interactionSource;
                Object L$0;
                int label;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public AnonymousClass1(zr6 zr6Var, kr6 kr6Var, Continuation<? super AnonymousClass1> continuation) {
                    super(2, continuation);
                    this.$focusedInteraction = zr6Var;
                    this.$interactionSource = kr6Var;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                @NotNull
                public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
                    return new AnonymousClass1(this.$focusedInteraction, this.$interactionSource, continuation);
                }

                @Override // kotlin.jvm.functions.Function2
                @Nullable
                public final Object invoke(@NotNull ws1 ws1Var, @Nullable Continuation<? super Unit> continuation) {
                    return ((AnonymousClass1) create(ws1Var, continuation)).invokeSuspend(Unit.a);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                @Nullable
                public final Object invokeSuspend(@NotNull Object obj) {
                    zr6 zr6Var;
                    zr6 zr6Var2;
                    Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
                    int i2 = this.label;
                    if (i2 == 0) {
                        kotlin.b.b(obj);
                        ot3 ot3Var = (ot3) this.$focusedInteraction.getValue();
                        if (ot3Var != null) {
                            kr6 kr6Var = this.$interactionSource;
                            zr6Var = this.$focusedInteraction;
                            pt3 pt3Var = new pt3(ot3Var);
                            if (kr6Var != null) {
                                this.L$0 = zr6Var;
                                this.label = 1;
                                if (((lr6) kr6Var).a(pt3Var, this) == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                                zr6Var2 = zr6Var;
                            }
                            zr6Var.setValue(null);
                        }
                        return Unit.a;
                    }
                    if (i2 != 1) {
                        j2b.h("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    zr6Var2 = (zr6) this.L$0;
                    kotlin.b.b(obj);
                    zr6Var = zr6Var2;
                    zr6Var.setValue(null);
                    return Unit.a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            @NotNull
            public final ax2 invoke(@NotNull bx2 bx2Var) {
                bx2Var.getClass();
                if (!z) {
                    ki1.C(uq1Var, null, null, new AnonymousClass1(zr6Var, kr6Var2, null), 3);
                }
                return new ju3(0);
            }
        }, dVar);
        boolean z2 = this.$enabled;
        bm6 bm6VarA = zl6.a;
        if (z2) {
            if (((Boolean) zr6Var3.getValue()).booleanValue()) {
                dVar.O(-492369756);
                Object objF7 = dVar.F();
                if (objF7 == ck6Var2) {
                    objF7 = new lu3();
                    dVar.V(objF7);
                }
                dVar.p(false);
                bm6Var2 = (bm6) objF7;
            } else {
                bm6Var2 = bm6VarA;
            }
            bm6 bm6VarB = androidx.compose.ui.semantics.b.b(bm6VarA, false, new Function1<za9, Unit>() { // from class: androidx.compose.foundation.FocusableKt$focusable$2.3
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                public final void invoke(@NotNull za9 za9Var) {
                    za9Var.getClass();
                    boolean zM37access$invoke$lambda5 = FocusableKt$focusable$2.m37access$invoke$lambda5(zr6Var3);
                    KProperty[] kPropertyArr = ya9.a;
                    za9Var.getClass();
                    ya9.b.a(za9Var, ya9.a[4], Boolean.valueOf(zM37access$invoke$lambda5));
                    final bu3 bu3Var2 = bu3Var;
                    final zr6 zr6Var4 = zr6Var3;
                    ta9 ta9Var = (ta9) za9Var;
                    ta9Var.e(sa9.n, new o3(null, new Function0<Boolean>() { // from class: androidx.compose.foundation.FocusableKt.focusable.2.3.1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(0);
                        }

                        @Override // kotlin.jvm.functions.Function0
                        @NotNull
                        public final Boolean invoke() {
                            bu3Var2.a();
                            return Boolean.valueOf(FocusableKt$focusable$2.m37access$invoke$lambda5(zr6Var4));
                        }
                    }));
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    invoke((za9) obj);
                    return Unit.a;
                }
            });
            Function1<eq7, Unit> function1 = new Function1<eq7, Unit>() { // from class: androidx.compose.foundation.FocusableKt$focusable$2.4
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* synthetic */ Object invoke(Object obj) {
                    if (obj == null) {
                        invoke((eq7) null);
                        return Unit.a;
                    }
                    j2b.c();
                    return null;
                }

                public final void invoke(@Nullable eq7 eq7Var) {
                    zr6Var2.setValue(eq7Var);
                }
            };
            int i3 = ku3.a;
            bm6 bm6VarW = g.a(androidx.compose.foundation.relocation.c.a(i.a(bm6VarB, i.a, new fq7(function1)), gs0Var), bu3Var).w(bm6Var2);
            final kr6 kr6Var3 = this.$interactionSource;
            bm6VarA = androidx.compose.ui.focus.e.a(androidx.compose.ui.focus.a.j(bm6VarW, new Function1<eu3, Unit>() { // from class: androidx.compose.foundation.FocusableKt$focusable$2.5

                /* JADX INFO: renamed from: androidx.compose.foundation.FocusableKt$focusable$2$5$1, reason: invalid class name */
                /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
                @Metadata(k = 3, mv = {1, 6, 0}, xi = 48)
                @DebugMetadata(c = "androidx.compose.foundation.FocusableKt$focusable$2$5$1", f = "Focusable.kt", i = {0}, l = {144}, m = "invokeSuspend", n = {"pinnedItemsHandle"}, s = {"L$0"})
                public static final class AnonymousClass1 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
                    final /* synthetic */ gs0 $bringIntoViewRequester;
                    final /* synthetic */ zr6 $pinnableParent$delegate;
                    Object L$0;
                    int label;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    public AnonymousClass1(gs0 gs0Var, zr6 zr6Var, Continuation<? super AnonymousClass1> continuation) {
                        super(2, continuation);
                        this.$bringIntoViewRequester = gs0Var;
                        this.$pinnableParent$delegate = zr6Var;
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    @NotNull
                    public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
                        return new AnonymousClass1(this.$bringIntoViewRequester, this.$pinnableParent$delegate, continuation);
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
                            FocusableKt$focusable$2.m35access$invoke$lambda2(this.$pinnableParent$delegate);
                            gs0 gs0Var = this.$bringIntoViewRequester;
                            this.L$0 = null;
                            this.label = 1;
                            if (((androidx.compose.foundation.relocation.b) gs0Var).a(this) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                        } else {
                            if (i2 != 1) {
                                j2b.h("call to 'resume' before 'invoke' with coroutine");
                                return null;
                            }
                            if (this.L$0 != null) {
                                j2b.c();
                                return null;
                            }
                            kotlin.b.b(obj);
                        }
                        return Unit.a;
                    }
                }

                /* JADX INFO: renamed from: androidx.compose.foundation.FocusableKt$focusable$2$5$2, reason: invalid class name */
                /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
                @Metadata(k = 3, mv = {1, 6, 0}, xi = 48)
                @DebugMetadata(c = "androidx.compose.foundation.FocusableKt$focusable$2$5$2", f = "Focusable.kt", i = {1}, l = {152, 156}, m = "invokeSuspend", n = {"interaction"}, s = {"L$0"})
                public static final class AnonymousClass2 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
                    final /* synthetic */ zr6 $focusedInteraction;
                    final /* synthetic */ kr6 $interactionSource;
                    Object L$0;
                    int label;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    public AnonymousClass2(zr6 zr6Var, kr6 kr6Var, Continuation<? super AnonymousClass2> continuation) {
                        super(2, continuation);
                        this.$focusedInteraction = zr6Var;
                        this.$interactionSource = kr6Var;
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    @NotNull
                    public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
                        return new AnonymousClass2(this.$focusedInteraction, this.$interactionSource, continuation);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    @Nullable
                    public final Object invoke(@NotNull ws1 ws1Var, @Nullable Continuation<? super Unit> continuation) {
                        return ((AnonymousClass2) create(ws1Var, continuation)).invokeSuspend(Unit.a);
                    }

                    /* JADX WARN: Code duplicated, block: B:22:0x0058  */
                    /* JADX WARN: Code duplicated, block: B:25:0x0065  */
                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    @Nullable
                    public final Object invokeSuspend(@NotNull Object obj) {
                        zr6 zr6Var;
                        zr6 zr6Var2;
                        ot3 ot3Var;
                        kr6 kr6Var;
                        ot3 ot3Var2;
                        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
                        int i2 = this.label;
                        if (i2 != 0) {
                            if (i2 == 1) {
                                zr6Var2 = (zr6) this.L$0;
                                kotlin.b.b(obj);
                            } else {
                                if (i2 != 2) {
                                    j2b.h("call to 'resume' before 'invoke' with coroutine");
                                    return null;
                                }
                                ot3Var2 = (ot3) this.L$0;
                                kotlin.b.b(obj);
                            }
                            ot3Var = ot3Var2;
                            this.$focusedInteraction.setValue(ot3Var);
                            return Unit.a;
                        }
                        kotlin.b.b(obj);
                        ot3 ot3Var3 = (ot3) this.$focusedInteraction.getValue();
                        if (ot3Var3 == null) {
                            ot3Var = new ot3();
                            kr6Var = this.$interactionSource;
                            if (kr6Var != null) {
                                this.L$0 = ot3Var;
                                this.label = 2;
                                if (((lr6) kr6Var).a(ot3Var, this) != coroutine_suspended) {
                                    ot3Var2 = ot3Var;
                                    ot3Var = ot3Var2;
                                }
                            }
                            this.$focusedInteraction.setValue(ot3Var);
                            return Unit.a;
                        }
                        kr6 kr6Var2 = this.$interactionSource;
                        zr6Var = this.$focusedInteraction;
                        pt3 pt3Var = new pt3(ot3Var3);
                        if (kr6Var2 == null) {
                            zr6Var.setValue(null);
                            ot3Var = new ot3();
                            kr6Var = this.$interactionSource;
                            if (kr6Var != null) {
                                this.L$0 = ot3Var;
                                this.label = 2;
                                if (((lr6) kr6Var).a(ot3Var, this) != coroutine_suspended) {
                                    ot3Var2 = ot3Var;
                                    ot3Var = ot3Var2;
                                }
                            }
                            this.$focusedInteraction.setValue(ot3Var);
                            return Unit.a;
                        }
                        this.L$0 = zr6Var;
                        this.label = 1;
                        if (((lr6) kr6Var2).a(pt3Var, this) != coroutine_suspended) {
                            zr6Var2 = zr6Var;
                        }
                        return coroutine_suspended;
                        zr6Var = zr6Var2;
                        zr6Var.setValue(null);
                        ot3Var = new ot3();
                        kr6Var = this.$interactionSource;
                        if (kr6Var != null) {
                            this.L$0 = ot3Var;
                            this.label = 2;
                            if (((lr6) kr6Var).a(ot3Var, this) != coroutine_suspended) {
                                ot3Var2 = ot3Var;
                                ot3Var = ot3Var2;
                            }
                            return coroutine_suspended;
                        }
                        this.$focusedInteraction.setValue(ot3Var);
                        return Unit.a;
                    }
                }

                /* JADX INFO: renamed from: androidx.compose.foundation.FocusableKt$focusable$2$5$3, reason: invalid class name */
                /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
                @Metadata(k = 3, mv = {1, 6, 0}, xi = 48)
                @DebugMetadata(c = "androidx.compose.foundation.FocusableKt$focusable$2$5$3", f = "Focusable.kt", i = {}, l = {163}, m = "invokeSuspend", n = {}, s = {})
                public static final class AnonymousClass3 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
                    final /* synthetic */ zr6 $focusedInteraction;
                    final /* synthetic */ kr6 $interactionSource;
                    Object L$0;
                    int label;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    public AnonymousClass3(zr6 zr6Var, kr6 kr6Var, Continuation<? super AnonymousClass3> continuation) {
                        super(2, continuation);
                        this.$focusedInteraction = zr6Var;
                        this.$interactionSource = kr6Var;
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    @NotNull
                    public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
                        return new AnonymousClass3(this.$focusedInteraction, this.$interactionSource, continuation);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    @Nullable
                    public final Object invoke(@NotNull ws1 ws1Var, @Nullable Continuation<? super Unit> continuation) {
                        return ((AnonymousClass3) create(ws1Var, continuation)).invokeSuspend(Unit.a);
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    @Nullable
                    public final Object invokeSuspend(@NotNull Object obj) {
                        zr6 zr6Var;
                        zr6 zr6Var2;
                        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
                        int i2 = this.label;
                        if (i2 == 0) {
                            kotlin.b.b(obj);
                            ot3 ot3Var = (ot3) this.$focusedInteraction.getValue();
                            if (ot3Var != null) {
                                kr6 kr6Var = this.$interactionSource;
                                zr6Var = this.$focusedInteraction;
                                pt3 pt3Var = new pt3(ot3Var);
                                if (kr6Var != null) {
                                    this.L$0 = zr6Var;
                                    this.label = 1;
                                    if (((lr6) kr6Var).a(pt3Var, this) == coroutine_suspended) {
                                        return coroutine_suspended;
                                    }
                                    zr6Var2 = zr6Var;
                                }
                                zr6Var.setValue(null);
                            }
                            return Unit.a;
                        }
                        if (i2 != 1) {
                            j2b.h("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        zr6Var2 = (zr6) this.L$0;
                        kotlin.b.b(obj);
                        zr6Var = zr6Var2;
                        zr6Var.setValue(null);
                        return Unit.a;
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                public final void invoke(@NotNull eu3 eu3Var) {
                    eu3Var.getClass();
                    FocusableKt$focusable$2.m38access$invoke$lambda6(zr6Var3, eu3Var.isFocused());
                    boolean zM37access$invoke$lambda5 = FocusableKt$focusable$2.m37access$invoke$lambda5(zr6Var3);
                    ws1 ws1Var = uq1Var;
                    if (!zM37access$invoke$lambda5) {
                        ki1.C(ws1Var, null, null, new AnonymousClass3(zr6Var, kr6Var3, null), 3);
                    } else {
                        ki1.C(ws1Var, null, CoroutineStart.UNDISPATCHED, new AnonymousClass1(gs0Var, zr6Var2, null), 1);
                        ki1.C(uq1Var, null, null, new AnonymousClass2(zr6Var, kr6Var3, null), 3);
                    }
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    invoke((eu3) obj);
                    return Unit.a;
                }
            }));
        }
        dVar.p(false);
        return bm6VarA;
    }

    @Override // defpackage.u44
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
        return invoke((bm6) obj, (al1) obj2, ((Number) obj3).intValue());
    }
}
