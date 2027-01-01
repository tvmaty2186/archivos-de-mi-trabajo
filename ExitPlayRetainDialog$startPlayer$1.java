package com.newleaf.app.android.victor.player.exitRecommend;

import com.newleaf.app.android.victor.player.bean.PreLoadBean;
import com.newleaf.app.android.victor.player.bean.RecommendBook;
import defpackage.j2b;
import defpackage.m55;
import defpackage.nq8;
import defpackage.wi;
import defpackage.ws1;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.b;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V"}, k = 3, mv = {2, 3, 0})
@DebugMetadata(c = "com.newleaf.app.android.victor.player.exitRecommend.ExitPlayRetainDialog$startPlayer$1", f = "ExitPlayRetainDialog.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
final class ExitPlayRetainDialog$startPlayer$1 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    int label;
    final /* synthetic */ ExitPlayRetainDialog this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ExitPlayRetainDialog$startPlayer$1(ExitPlayRetainDialog exitPlayRetainDialog, Continuation<? super ExitPlayRetainDialog$startPlayer$1> continuation) {
        super(2, continuation);
        this.this$0 = exitPlayRetainDialog;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ExitPlayRetainDialog$startPlayer$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((ExitPlayRetainDialog$startPlayer$1) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        PreLoadBean preLoad;
        wi wiVarB;
        m55.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            j2b.h("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        b.b(obj);
        RecommendBook recommendBook = this.this$0.m;
        if (recommendBook != null && (preLoad = recommendBook.getPreLoad()) != null) {
            ExitPlayRetainDialog exitPlayRetainDialog = this.this$0;
            String play_info = preLoad.getPlay_info();
            if (play_info != null) {
                if (play_info.length() <= 0) {
                    play_info = null;
                }
                if (play_info != null && (wiVarB = exitPlayRetainDialog.B()) != null) {
                    wiVarB.u(preLoad.getPlay_info());
                    Boxing.boxInt(0);
                }
            }
            wi wiVarB2 = exitPlayRetainDialog.B();
            if (wiVarB2 != null) {
                Boxing.boxInt(nq8.f(wiVarB2, 0, null, 6));
            }
        }
        return Unit.a;
    }
}
