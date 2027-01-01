package com.crazymaple.reelshort.novel.read.fragment;

import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle$State;
import androidx.lifecycle.LifecycleDestroyedException;
import defpackage.b46;
import defpackage.ds5;
import defpackage.j2b;
import defpackage.lb0;
import defpackage.m55;
import defpackage.ow2;
import defpackage.pa2;
import defpackage.qr5;
import defpackage.ws1;
import defpackage.xw5;
import defpackage.yg4;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.b;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V", "com/newleaf/app/android/victor/common/ActivityExtKt$withOnResumedTryCatch$1"}, k = 3, mv = {2, 3, 0})
@DebugMetadata(c = "com.crazymaple.reelshort.novel.read.fragment.NovelControlPanelFragment$showLoadingDialog$$inlined$withOnResumedTryCatch$1", f = "NovelControlPanelFragment.kt", i = {0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0}, l = {464}, m = "invokeSuspend", n = {"$this$launch", "$this$tryCatch_u24default$iv", "it", "$this$withResumed$iv", "$completion$iv", "$this$withStateAtLeastUnchecked$iv$iv", "state$iv$iv", "lifecycleDispatcher$iv$iv", "showErrMsg$iv", "$i$f$tryCatch", "$i$a$-tryCatch$default-ActivityExtKt$withOnResumedTryCatch$1$1", "$i$f$withResumed", "$i$f$withStateAtLeastUnchecked", "dispatchNeeded$iv$iv"}, nl = {465}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "I$0", "I$1", "I$2", "I$3", "I$4", "Z$0"}, v = 2)
public final class NovelControlPanelFragment$showLoadingDialog$$inlined$withOnResumedTryCatch$1 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    final /* synthetic */ boolean $show$inlined;
    final /* synthetic */ ds5 $this_withOnResumedTryCatch;
    int I$0;
    int I$1;
    int I$2;
    int I$3;
    int I$4;
    private /* synthetic */ Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    Object L$5;
    Object L$6;
    Object L$7;
    boolean Z$0;
    int label;
    final /* synthetic */ NovelControlPanelFragment this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NovelControlPanelFragment$showLoadingDialog$$inlined$withOnResumedTryCatch$1(ds5 ds5Var, Continuation continuation, boolean z, NovelControlPanelFragment novelControlPanelFragment) {
        super(2, continuation);
        this.$this_withOnResumedTryCatch = ds5Var;
        this.$show$inlined = z;
        this.this$0 = novelControlPanelFragment;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        NovelControlPanelFragment$showLoadingDialog$$inlined$withOnResumedTryCatch$1 novelControlPanelFragment$showLoadingDialog$$inlined$withOnResumedTryCatch$1 = new NovelControlPanelFragment$showLoadingDialog$$inlined$withOnResumedTryCatch$1(this.$this_withOnResumedTryCatch, continuation, this.$show$inlined, this.this$0);
        novelControlPanelFragment$showLoadingDialog$$inlined$withOnResumedTryCatch$1.L$0 = obj;
        return novelControlPanelFragment$showLoadingDialog$$inlined$withOnResumedTryCatch$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((NovelControlPanelFragment$showLoadingDialog$$inlined$withOnResumedTryCatch$1) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code duplicated, block: B:34:0x00ac A[Catch: Exception -> 0x0032, TRY_LEAVE, TryCatch #0 {Exception -> 0x0032, blocks: (B:6:0x002d, B:13:0x0042, B:15:0x0058, B:17:0x0060, B:19:0x006a, B:22:0x0070, B:24:0x0074, B:25:0x0084, B:27:0x0091, B:31:0x00a3, B:28:0x009c, B:30:0x00a0, B:32:0x00a6, B:33:0x00ab, B:34:0x00ac), top: B:41:0x000b }] */
    /* JADX WARN: Code duplicated, block: B:36:0x00fb A[RETURN] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Function0<Unit> function0;
        ws1 ws1Var = (ws1) this.L$0;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i2 = this.label;
        try {
            if (i2 == 0) {
                b.b(obj);
                qr5 lifecycle = this.$this_withOnResumedTryCatch.getLifecycle();
                Lifecycle$State lifecycle$State = Lifecycle$State.RESUMED;
                pa2 pa2Var = ow2.a;
                yg4 yg4Var = b46.a.e;
                boolean zS = yg4Var.s(getContext());
                if (zS) {
                    final boolean z = this.$show$inlined;
                    final NovelControlPanelFragment novelControlPanelFragment = this.this$0;
                    function0 = new Function0<Unit>() { // from class: com.crazymaple.reelshort.novel.read.fragment.NovelControlPanelFragment$showLoadingDialog$$inlined$withOnResumedTryCatch$1.1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(0);
                        }

                        @Override // kotlin.jvm.functions.Function0
                        public final Unit invoke() {
                            boolean z2 = z;
                            NovelControlPanelFragment novelControlPanelFragment2 = novelControlPanelFragment;
                            if (z2) {
                                if (novelControlPanelFragment2.n == null) {
                                    FragmentActivity fragmentActivityRequireActivity = novelControlPanelFragment.requireActivity();
                                    fragmentActivityRequireActivity.getClass();
                                    novelControlPanelFragment2.n = new xw5(fragmentActivityRequireActivity);
                                }
                                xw5 xw5Var = novelControlPanelFragment.n;
                                xw5Var.getClass();
                                if (!xw5Var.isShowing()) {
                                    xw5 xw5Var2 = novelControlPanelFragment.n;
                                    xw5Var2.getClass();
                                    xw5Var2.show();
                                }
                            } else {
                                xw5 xw5Var3 = novelControlPanelFragment2.n;
                                if (xw5Var3 != null) {
                                    xw5Var3.dismiss();
                                }
                            }
                            return Unit.a;
                        }
                    };
                    this.L$0 = SpillingKt.nullOutSpilledVariable(ws1Var);
                    this.L$1 = SpillingKt.nullOutSpilledVariable(ws1Var);
                    this.L$2 = SpillingKt.nullOutSpilledVariable(ws1Var);
                    this.L$3 = SpillingKt.nullOutSpilledVariable(lifecycle);
                    this.L$4 = SpillingKt.nullOutSpilledVariable(this);
                    this.L$5 = SpillingKt.nullOutSpilledVariable(lifecycle);
                    this.L$6 = SpillingKt.nullOutSpilledVariable(lifecycle$State);
                    this.L$7 = SpillingKt.nullOutSpilledVariable(yg4Var);
                    this.I$0 = 1;
                    this.I$1 = 0;
                    this.I$2 = 0;
                    this.I$3 = 0;
                    this.I$4 = 0;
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
                        boolean z2 = this.$show$inlined;
                        NovelControlPanelFragment novelControlPanelFragment2 = this.this$0;
                        if (z2) {
                            if (novelControlPanelFragment2.n == null) {
                                FragmentActivity fragmentActivityRequireActivity = this.this$0.requireActivity();
                                fragmentActivityRequireActivity.getClass();
                                novelControlPanelFragment2.n = new xw5(fragmentActivityRequireActivity);
                            }
                            xw5 xw5Var = this.this$0.n;
                            xw5Var.getClass();
                            if (!xw5Var.isShowing()) {
                                xw5 xw5Var2 = this.this$0.n;
                                xw5Var2.getClass();
                                xw5Var2.show();
                            }
                        } else {
                            xw5 xw5Var3 = novelControlPanelFragment2.n;
                            if (xw5Var3 != null) {
                                xw5Var3.dismiss();
                            }
                        }
                        Unit unit = Unit.a;
                    } else {
                        final boolean z3 = this.$show$inlined;
                        final NovelControlPanelFragment novelControlPanelFragment3 = this.this$0;
                        function0 = new Function0<Unit>() { // from class: com.crazymaple.reelshort.novel.read.fragment.NovelControlPanelFragment$showLoadingDialog$$inlined$withOnResumedTryCatch$1.1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(0);
                            }

                            @Override // kotlin.jvm.functions.Function0
                            public final Unit invoke() {
                                boolean z4 = z3;
                                NovelControlPanelFragment novelControlPanelFragment4 = novelControlPanelFragment3;
                                if (z4) {
                                    if (novelControlPanelFragment4.n == null) {
                                        FragmentActivity fragmentActivityRequireActivity2 = novelControlPanelFragment3.requireActivity();
                                        fragmentActivityRequireActivity2.getClass();
                                        novelControlPanelFragment4.n = new xw5(fragmentActivityRequireActivity2);
                                    }
                                    xw5 xw5Var4 = novelControlPanelFragment3.n;
                                    xw5Var4.getClass();
                                    if (!xw5Var4.isShowing()) {
                                        xw5 xw5Var5 = novelControlPanelFragment3.n;
                                        xw5Var5.getClass();
                                        xw5Var5.show();
                                    }
                                } else {
                                    xw5 xw5Var6 = novelControlPanelFragment4.n;
                                    if (xw5Var6 != null) {
                                        xw5Var6.dismiss();
                                    }
                                }
                                return Unit.a;
                            }
                        };
                        this.L$0 = SpillingKt.nullOutSpilledVariable(ws1Var);
                        this.L$1 = SpillingKt.nullOutSpilledVariable(ws1Var);
                        this.L$2 = SpillingKt.nullOutSpilledVariable(ws1Var);
                        this.L$3 = SpillingKt.nullOutSpilledVariable(lifecycle);
                        this.L$4 = SpillingKt.nullOutSpilledVariable(this);
                        this.L$5 = SpillingKt.nullOutSpilledVariable(lifecycle);
                        this.L$6 = SpillingKt.nullOutSpilledVariable(lifecycle$State);
                        this.L$7 = SpillingKt.nullOutSpilledVariable(yg4Var);
                        this.I$0 = 1;
                        this.I$1 = 0;
                        this.I$2 = 0;
                        this.I$3 = 0;
                        this.I$4 = 0;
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
                int i3 = this.I$0;
                b.b(obj);
            }
        } catch (Exception e) {
            if (1 != 0) {
                e.printStackTrace();
            }
        }
        return Unit.a;
    }
}
