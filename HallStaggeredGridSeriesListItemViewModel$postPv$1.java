package com.newleaf.app.android.victor.hall.discover.viewmodel;

import com.newleaf.app.android.victor.hall.bean.HallBookBean;
import com.newleaf.app.android.victor.hall.discover.PvPage;
import defpackage.cd1;
import defpackage.ds5;
import defpackage.j2b;
import defpackage.m55;
import defpackage.od8;
import defpackage.ws1;
import defpackage.xd0;
import java.util.List;
import java.util.concurrent.ExecutorService;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.EmptyList;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V"}, k = 3, mv = {2, 3, 0})
@DebugMetadata(c = "com.newleaf.app.android.victor.hall.discover.viewmodel.HallStaggeredGridSeriesListItemViewModel$postPv$1", f = "HallStaggeredGridSeriesListItemViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
final class HallStaggeredGridSeriesListItemViewModel$postPv$1 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    final /* synthetic */ int $channelId;
    final /* synthetic */ String $sonChannelId;
    final /* synthetic */ ds5 $source;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ h this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HallStaggeredGridSeriesListItemViewModel$postPv$1(h hVar, int i2, String str, ds5 ds5Var, Continuation<? super HallStaggeredGridSeriesListItemViewModel$postPv$1> continuation) {
        super(2, continuation);
        this.this$0 = hVar;
        this.$channelId = i2;
        this.$sonChannelId = str;
        this.$source = ds5Var;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        HallStaggeredGridSeriesListItemViewModel$postPv$1 hallStaggeredGridSeriesListItemViewModel$postPv$1 = new HallStaggeredGridSeriesListItemViewModel$postPv$1(this.this$0, this.$channelId, this.$sonChannelId, this.$source, continuation);
        hallStaggeredGridSeriesListItemViewModel$postPv$1.L$0 = obj;
        return hallStaggeredGridSeriesListItemViewModel$postPv$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((HallStaggeredGridSeriesListItemViewModel$postPv$1) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        ds5 ds5Var;
        m55.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            j2b.h("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        kotlin.b.b(obj);
        h hVar = this.this$0;
        int i2 = this.$channelId;
        String str = this.$sonChannelId;
        ds5 ds5Var2 = this.$source;
        try {
            List<HallBookBean> rank_list = hVar.b.getRank_list();
            if (rank_list == null) {
                rank_list = EmptyList.INSTANCE;
            }
            int i3 = 0;
            for (Object obj2 : rank_list) {
                int i4 = i3 + 1;
                if (i3 < 0) {
                    cd1.n();
                    throw null;
                }
                HallBookBean hallBookBean = (HallBookBean) obj2;
                String book_id = hallBookBean.getBook_id();
                String str2 = book_id.length() > 0 ? book_id : null;
                if (str2 == null || str2.length() == 0) {
                    ds5Var = ds5Var2;
                } else {
                    ExecutorService executorService = od8.a;
                    PvPage pvPage = PvPage.Discover;
                    String str3 = str;
                    int i5 = i2;
                    xd0 xd0Var = new xd0(hVar, str2, hallBookBean, i5, str3, i3, 2);
                    i2 = i5;
                    str = str3;
                    ds5Var = ds5Var2;
                    od8.b(pvPage, i2, str, ds5Var, xd0Var, 16);
                }
                ds5Var2 = ds5Var;
                i3 = i4;
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return Unit.a;
    }
}
