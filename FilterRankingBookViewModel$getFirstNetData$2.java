package com.newleaf.app.android.victor.hall.ranking;

import com.newleaf.app.android.victor.base.BaseResp;
import com.newleaf.app.android.victor.base.UIStatus;
import com.newleaf.app.android.victor.hall.bean.RankingPageFilterTag;
import com.newleaf.app.android.victor.hall.bean.RankingPageResponse;
import com.newleaf.app.android.victor.net.exception.ErrException;
import defpackage.gx8;
import defpackage.j2b;
import defpackage.m55;
import defpackage.n3b;
import defpackage.qp;
import defpackage.ws1;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V"}, k = 3, mv = {2, 3, 0})
@DebugMetadata(c = "com.newleaf.app.android.victor.hall.ranking.FilterRankingBookViewModel$getFirstNetData$2", f = "FilterRankingBookViewModel.kt", i = {0, 0, 0}, l = {149}, m = "invokeSuspend", n = {"bsId", "rankRule", "rankPeriod"}, nl = {160}, s = {"I$0", "I$1", "I$2"}, v = 2)
final class FilterRankingBookViewModel$getFirstNetData$2 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    int I$0;
    int I$1;
    int I$2;
    int label;
    final /* synthetic */ b this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FilterRankingBookViewModel$getFirstNetData$2(b bVar, Continuation<? super FilterRankingBookViewModel$getFirstNetData$2> continuation) {
        super(2, continuation);
        this.this$0 = bVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new FilterRankingBookViewModel$getFirstNetData$2(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((FilterRankingBookViewModel$getFirstNetData$2) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws ErrException {
        Object objL;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i2 = this.label;
        if (i2 == 0) {
            kotlin.b.b(obj);
            b bVar = this.this$0;
            int i3 = bVar.p;
            int i4 = i3 == 3 ? -1 : bVar.n;
            int i5 = (i3 == 3 || i3 == 5) ? 0 : bVar.u;
            int i6 = bVar.s;
            int i7 = i6 == -1 ? 0 : i6;
            n3b n3bVarC = qp.c();
            b bVar2 = this.this$0;
            int i8 = bVar2.m;
            int i9 = 0;
            String str = bVar2.v;
            int i10 = bVar2.w;
            if (bVar2.p == 4) {
                i9 = 1;
            }
            this.I$0 = i4;
            this.I$1 = i5;
            this.I$2 = i7;
            this.label = 1;
            objL = n3bVarC.l(1, i8, i4, i7, i5, str, i10, i9, this);
            if (objL == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            kotlin.b.b(obj);
            objL = obj;
        }
        BaseResp baseResp = (BaseResp) objL;
        if (baseResp.isSuccess()) {
            T t = baseResp.data;
            t.getClass();
            List<RankingPageFilterTag> time_filter = ((RankingPageResponse) t).getTime_filter();
            if (time_filter != null && !time_filter.isEmpty()) {
                b bVar3 = this.this$0;
                RankingPageResponse rankingPageResponse = (RankingPageResponse) baseResp.data;
                bVar3.v = rankingPageResponse != null ? rankingPageResponse.getShow_session_id() : null;
                this.this$0.l.postValue(baseResp.data);
                this.this$0.j.postValue(UIStatus.STATE_HIDE_LOADING);
                return Unit.a;
            }
        }
        gx8.f(4, "-5", "data is empty");
        return null;
    }
}
