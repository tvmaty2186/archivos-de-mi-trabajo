package com.newleaf.app.android.victor.hall.discover;

import androidx.lifecycle.Lifecycle$State;
import androidx.lifecycle.LifecycleDestroyedException;
import com.newleaf.app.android.victor.hall.bean.ContinueBook;
import defpackage.b46;
import defpackage.ds5;
import defpackage.goa;
import defpackage.j2b;
import defpackage.lb0;
import defpackage.m55;
import defpackage.ow2;
import defpackage.pa2;
import defpackage.qr5;
import defpackage.ws1;
import defpackage.yg4;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V"}, k = 3, mv = {2, 3, 0})
@DebugMetadata(c = "com.newleaf.app.android.victor.hall.discover.ContinuousWatchView2$showView$1", f = "ContinuousWatchView2.kt", i = {0, 0, 0, 0, 0, 0, 0}, l = {688}, m = "invokeSuspend", n = {"$this$withResumed$iv", "$this$withStateAtLeastUnchecked$iv$iv", "state$iv$iv", "lifecycleDispatcher$iv$iv", "$i$f$withResumed", "$i$f$withStateAtLeastUnchecked", "dispatchNeeded$iv$iv"}, nl = {689}, s = {"L$0", "L$1", "L$2", "L$3", "I$0", "I$1", "Z$0"}, v = 2)
final class ContinuousWatchView2$showView$1 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    final /* synthetic */ ContinueBook $continueBook;
    final /* synthetic */ ds5 $lifecycleOwner;
    int I$0;
    int I$1;
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    boolean Z$0;
    int label;
    final /* synthetic */ ContinuousWatchView2 this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ContinuousWatchView2$showView$1(ds5 ds5Var, ContinuousWatchView2 continuousWatchView2, ContinueBook continueBook, Continuation<? super ContinuousWatchView2$showView$1> continuation) {
        super(2, continuation);
        this.$lifecycleOwner = ds5Var;
        this.this$0 = continuousWatchView2;
        this.$continueBook = continueBook;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ContinuousWatchView2$showView$1(this.$lifecycleOwner, this.this$0, this.$continueBook, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((ContinuousWatchView2$showView$1) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code duplicated, block: B:26:0x006d A[Catch: Exception -> 0x009b, TRY_LEAVE, TryCatch #1 {Exception -> 0x009b, blocks: (B:6:0x001b, B:11:0x002a, B:13:0x0046, B:15:0x004e, B:17:0x0058, B:23:0x0064, B:22:0x0061, B:24:0x0067, B:25:0x006c, B:26:0x006d, B:18:0x005b), top: B:34:0x0007, inners: #0 }] */
    /* JADX WARN: Code duplicated, block: B:28:0x009a A[RETURN] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Function0<Unit> function0;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i2 = this.label;
        try {
            if (i2 == 0) {
                kotlin.b.b(obj);
                ds5 ds5Var = this.$lifecycleOwner;
                final ContinuousWatchView2 continuousWatchView2 = this.this$0;
                final ContinueBook continueBook = this.$continueBook;
                qr5 lifecycle = ds5Var.getLifecycle();
                Lifecycle$State lifecycle$State = Lifecycle$State.RESUMED;
                pa2 pa2Var = ow2.a;
                yg4 yg4Var = b46.a.e;
                boolean zS = yg4Var.s(getContext());
                if (zS) {
                    function0 = new Function0<Unit>() { // from class: com.newleaf.app.android.victor.hall.discover.ContinuousWatchView2$showView$1$invokeSuspend$$inlined$withResumed$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(0);
                        }

                        @Override // kotlin.jvm.functions.Function0
                        public final Unit invoke() {
                            goa.s(continuousWatchView2);
                            try {
                                continuousWatchView2.setData(continueBook);
                            } catch (Exception e) {
                                e.printStackTrace();
                            }
                            return Unit.a;
                        }
                    };
                    this.L$0 = SpillingKt.nullOutSpilledVariable(ds5Var);
                    this.L$1 = SpillingKt.nullOutSpilledVariable(lifecycle);
                    this.L$2 = SpillingKt.nullOutSpilledVariable(lifecycle$State);
                    this.L$3 = SpillingKt.nullOutSpilledVariable(yg4Var);
                    this.I$0 = 0;
                    this.I$1 = 0;
                    this.Z$0 = zS;
                    this.label = 1;
                    if (lb0.d0(lifecycle, lifecycle$State, zS, yg4Var, function0, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (lifecycle.b() == Lifecycle$State.DESTROYED) {
                        throw new LifecycleDestroyedException();
                    }
                    if (lifecycle.b().compareTo(lifecycle$State) >= 0) {
                        goa.s(continuousWatchView2);
                        try {
                            continuousWatchView2.setData(continueBook);
                        } catch (Exception e) {
                            e.printStackTrace();
                        }
                        Unit unit = Unit.a;
                    } else {
                        function0 = new Function0<Unit>() { // from class: com.newleaf.app.android.victor.hall.discover.ContinuousWatchView2$showView$1$invokeSuspend$$inlined$withResumed$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(0);
                            }

                            @Override // kotlin.jvm.functions.Function0
                            public final Unit invoke() {
                                goa.s(continuousWatchView2);
                                try {
                                    continuousWatchView2.setData(continueBook);
                                } catch (Exception e2) {
                                    e2.printStackTrace();
                                }
                                return Unit.a;
                            }
                        };
                        this.L$0 = SpillingKt.nullOutSpilledVariable(ds5Var);
                        this.L$1 = SpillingKt.nullOutSpilledVariable(lifecycle);
                        this.L$2 = SpillingKt.nullOutSpilledVariable(lifecycle$State);
                        this.L$3 = SpillingKt.nullOutSpilledVariable(yg4Var);
                        this.I$0 = 0;
                        this.I$1 = 0;
                        this.Z$0 = zS;
                        this.label = 1;
                        if (lb0.d0(lifecycle, lifecycle$State, zS, yg4Var, function0, this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    }
                }
            } else {
                if (i2 != 1) {
                    j2b.h("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                kotlin.b.b(obj);
            }
        } catch (Exception unused) {
        }
        return Unit.a;
    }
}
