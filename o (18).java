package androidx.compose.ui.platform;

import android.view.View;
import androidx.lifecycle.Lifecycle$Event;
import androidx.lifecycle.Lifecycle$State;
import androidx.lifecycle.LifecycleEventObserver;
import com.newleaf.app.android.victor.R;
import defpackage.al1;
import defpackage.am1;
import defpackage.bl5;
import defpackage.ds5;
import defpackage.gl5;
import defpackage.hw6;
import defpackage.hya;
import defpackage.j2b;
import defpackage.m55;
import defpackage.mn9;
import defpackage.on9;
import defpackage.qr5;
import defpackage.rb8;
import defpackage.ws1;
import defpackage.xk;
import defpackage.xl1;
import io.adjoe.utils.widget.bottomsheet.AdjoeBottomSheetConstant;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class o implements xl1, LifecycleEventObserver {
    public final AndroidComposeView a;
    public final am1 b;
    public boolean c;
    public qr5 d;
    public Function2 e = g.a;

    public o(AndroidComposeView androidComposeView, am1 am1Var) {
        this.a = androidComposeView;
        this.b = am1Var;
    }

    @Override // defpackage.xl1
    public final boolean a() {
        return this.b.r;
    }

    @Override // defpackage.xl1
    public final void b(final Function2 function2) {
        function2.getClass();
        this.a.setOnViewTreeOwnersAvailable(new Function1<xk, Unit>() { // from class: androidx.compose.ui.platform.WrappedComposition$setContent$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(1);
            }

            public final void invoke(@NotNull xk xkVar) {
                xkVar.getClass();
                if (this.this$0.c) {
                    return;
                }
                qr5 lifecycle = xkVar.a.getLifecycle();
                lifecycle.getClass();
                o oVar = this.this$0;
                oVar.e = function2;
                if (oVar.d == null) {
                    oVar.d = lifecycle;
                    lifecycle.a(oVar);
                } else if (lifecycle.b().isAtLeast(Lifecycle$State.CREATED)) {
                    final o oVar2 = this.this$0;
                    am1 am1Var = oVar2.b;
                    final Function2<al1, Integer, Unit> function3 = function2;
                    am1Var.b(new androidx.compose.runtime.internal.a(-2000640158, true, new Function2<al1, Integer, Unit>() { // from class: androidx.compose.ui.platform.WrappedComposition$setContent$1.1

                        /* JADX INFO: renamed from: androidx.compose.ui.platform.WrappedComposition$setContent$1$1$1, reason: invalid class name and collision with other inner class name */
                        /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
                        @Metadata(k = 3, mv = {1, 6, 0}, xi = 48)
                        @DebugMetadata(c = "androidx.compose.ui.platform.WrappedComposition$setContent$1$1$1", f = "Wrapper.android.kt", i = {}, l = {AdjoeBottomSheetConstant.WINDOW_BACKGROUND_ALPHA}, m = "invokeSuspend", n = {}, s = {})
                        public static final class C00041 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
                            int label;
                            final /* synthetic */ o this$0;

                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            public C00041(o oVar, Continuation<? super C00041> continuation) {
                                super(2, continuation);
                                this.this$0 = oVar;
                            }

                            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                            @NotNull
                            public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
                                return new C00041(this.this$0, continuation);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            @Nullable
                            public final Object invoke(@NotNull ws1 ws1Var, @Nullable Continuation<? super Unit> continuation) {
                                return ((C00041) create(ws1Var, continuation)).invokeSuspend(Unit.a);
                            }

                            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                            @Nullable
                            public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
                                Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
                                int i2 = this.label;
                                if (i2 == 0) {
                                    kotlin.b.b(obj);
                                    AndroidComposeView androidComposeView = this.this$0.a;
                                    this.label = 1;
                                    Object objA = androidComposeView.S.a(this);
                                    if (objA != m55.getCOROUTINE_SUSPENDED()) {
                                        objA = Unit.a;
                                    }
                                    if (objA == coroutine_suspended) {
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

                        /* JADX INFO: renamed from: androidx.compose.ui.platform.WrappedComposition$setContent$1$1$2, reason: invalid class name */
                        /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
                        @Metadata(k = 3, mv = {1, 6, 0}, xi = 48)
                        @DebugMetadata(c = "androidx.compose.ui.platform.WrappedComposition$setContent$1$1$2", f = "Wrapper.android.kt", i = {}, l = {154}, m = "invokeSuspend", n = {}, s = {})
                        public static final class AnonymousClass2 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
                            int label;
                            final /* synthetic */ o this$0;

                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            public AnonymousClass2(o oVar, Continuation<? super AnonymousClass2> continuation) {
                                super(2, continuation);
                                this.this$0 = oVar;
                            }

                            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                            @NotNull
                            public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
                                return new AnonymousClass2(this.this$0, continuation);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            @Nullable
                            public final Object invoke(@NotNull ws1 ws1Var, @Nullable Continuation<? super Unit> continuation) {
                                return ((AnonymousClass2) create(ws1Var, continuation)).invokeSuspend(Unit.a);
                            }

                            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                            @Nullable
                            public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
                                Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
                                int i2 = this.label;
                                if (i2 == 0) {
                                    kotlin.b.b(obj);
                                    AndroidComposeView androidComposeView = this.this$0.a;
                                    this.label = 1;
                                    Object objK = androidComposeView.l.k(this);
                                    if (objK != m55.getCOROUTINE_SUSPENDED()) {
                                        objK = Unit.a;
                                    }
                                    if (objK == coroutine_suspended) {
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
                        {
                            super(2);
                        }

                        public final void invoke(@Nullable al1 al1Var, int i2) {
                            if ((i2 & 11) == 2) {
                                androidx.compose.runtime.d dVar = (androidx.compose.runtime.d) al1Var;
                                if (dVar.x()) {
                                    dVar.J();
                                    return;
                                }
                            }
                            Object tag = oVar2.a.getTag(R.id.inspection_slot_table_set);
                            Set set = (!(tag instanceof Set) || ((tag instanceof bl5) && !(tag instanceof gl5))) ? null : (Set) tag;
                            if (set == null) {
                                Object parent = oVar2.a.getParent();
                                View view = parent instanceof View ? (View) parent : null;
                                Object tag2 = view != null ? view.getTag(R.id.inspection_slot_table_set) : null;
                                set = (!(tag2 instanceof Set) || ((tag2 instanceof bl5) && !(tag2 instanceof gl5))) ? null : (Set) tag2;
                            }
                            if (set != null) {
                                set.add(((androidx.compose.runtime.d) al1Var).c);
                                androidx.compose.runtime.d dVar2 = (androidx.compose.runtime.d) al1Var;
                                dVar2.p = true;
                                dVar2.B = true;
                                dVar2.c.c();
                                dVar2.G.c();
                                on9 on9Var = dVar2.H;
                                mn9 mn9Var = on9Var.a;
                                on9Var.e = mn9Var.f3658i;
                                on9Var.f = mn9Var.j;
                            }
                            o oVar3 = oVar2;
                            hya.c(al1Var, oVar3.a, new C00041(oVar3, null));
                            o oVar4 = oVar2;
                            hya.c(al1Var, oVar4.a, new AnonymousClass2(oVar4, null));
                            rb8[] rb8VarArr = {androidx.compose.runtime.tooling.a.a.a(set)};
                            final o oVar5 = oVar2;
                            final Function2<al1, Integer, Unit> function4 = function3;
                            androidx.compose.runtime.e.a(rb8VarArr, hw6.S(al1Var, -1193460702, new Function2<al1, Integer, Unit>() { // from class: androidx.compose.ui.platform.WrappedComposition.setContent.1.1.3
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                /* JADX WARN: Multi-variable type inference failed */
                                {
                                    super(2);
                                }

                                public final void invoke(@Nullable al1 al1Var2, int i3) {
                                    if ((i3 & 11) == 2) {
                                        androidx.compose.runtime.d dVar3 = (androidx.compose.runtime.d) al1Var2;
                                        if (dVar3.x()) {
                                            dVar3.J();
                                            return;
                                        }
                                    }
                                    AndroidCompositionLocals_androidKt.a(oVar5.a, function4, al1Var2, 8);
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    invoke((al1) obj, ((Number) obj2).intValue());
                                    return Unit.a;
                                }
                            }), al1Var, 56);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            invoke((al1) obj, ((Number) obj2).intValue());
                            return Unit.a;
                        }
                    }));
                }
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((xk) obj);
                return Unit.a;
            }
        });
    }

    @Override // defpackage.xl1
    public final void dispose() {
        if (!this.c) {
            this.c = true;
            this.a.getView().setTag(R.id.wrapped_composition_tag, null);
            qr5 qr5Var = this.d;
            if (qr5Var != null) {
                qr5Var.c(this);
            }
        }
        this.b.dispose();
    }

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(ds5 ds5Var, Lifecycle$Event lifecycle$Event) {
        ds5Var.getClass();
        lifecycle$Event.getClass();
        if (lifecycle$Event == Lifecycle$Event.ON_DESTROY) {
            dispose();
        } else {
            if (lifecycle$Event != Lifecycle$Event.ON_CREATE || this.c) {
                return;
            }
            b(this.e);
        }
    }
}
