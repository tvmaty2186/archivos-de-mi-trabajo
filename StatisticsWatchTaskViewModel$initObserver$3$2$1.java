package com.newleaf.app.android.victor.view.floatview;

import android.animation.ValueAnimator;
import defpackage.bt3;
import defpackage.j2b;
import defpackage.m55;
import defpackage.ws1;
import defpackage.zy5;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V"}, k = 3, mv = {2, 3, 0})
@DebugMetadata(c = "com.newleaf.app.android.victor.view.floatview.StatisticsWatchTaskViewModel$initObserver$3$2$1", f = "StatisticsWatchTaskViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
final class StatisticsWatchTaskViewModel$initObserver$3$2$1 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    int label;
    final /* synthetic */ c this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StatisticsWatchTaskViewModel$initObserver$3$2$1(c cVar, Continuation<? super StatisticsWatchTaskViewModel$initObserver$3$2$1> continuation) {
        super(2, continuation);
        this.this$0 = cVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new StatisticsWatchTaskViewModel$initObserver$3$2$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((StatisticsWatchTaskViewModel$initObserver$3$2$1) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        m55.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            j2b.h("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        kotlin.b.b(obj);
        c cVar = this.this$0;
        if (!cVar.c) {
            ValueAnimator valueAnimator = cVar.p;
            StatisticsWatchTaskViewModel$AnimatorStatus statisticsWatchTaskViewModel$AnimatorStatus = StatisticsWatchTaskViewModel$AnimatorStatus.None;
            if (!cVar.o) {
                if (cVar.n == null) {
                    Lazy lazy = com.newleaf.app.android.victor.util.c.a;
                    cVar.n = com.newleaf.app.android.victor.util.c.c(null, null, null, new StatisticsWatchTaskViewModel$startTiming$1(cVar, null));
                }
                bt3 bt3Var = cVar.q;
                boolean z = bt3Var.c;
                if (z) {
                    kotlinx.coroutines.sync.a aVar = bt3Var.d;
                    if (z) {
                        zy5 zy5Var = zy5.a;
                        zy5.a.f("reelshort", "flow progress resume==>" + z + ", pauseLock==>" + aVar.g());
                        bt3Var.c = false;
                        if (aVar.g()) {
                            aVar.b(null);
                        }
                    }
                }
            } else if (valueAnimator.isPaused()) {
                zy5.a.f("StatisticsTask", "ValueAnimator resume");
                valueAnimator.resume();
            } else if (!valueAnimator.isStarted()) {
                zy5.a.f("StatisticsTask", "ValueAnimator start");
                valueAnimator.start();
            }
            cVar.f2419i = StatisticsWatchTaskViewModel$AnimatorStatus.Start;
        }
        return Unit.a;
    }
}
