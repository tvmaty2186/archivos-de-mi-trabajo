package com.newleaf.app.android.victor.hall.discover.viewmodel;

import com.newleaf.app.android.victor.hall.bean.BookMarkInfo;
import com.newleaf.app.android.victor.hall.bean.HallBookBean;
import com.newleaf.app.android.victor.hall.bean.RankTag;
import com.newleaf.app.android.victor.hall.discover.PvPage;
import defpackage.cd1;
import defpackage.ds5;
import defpackage.j2b;
import defpackage.m55;
import defpackage.od8;
import defpackage.ws1;
import defpackage.yd0;
import java.util.ArrayList;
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
@DebugMetadata(c = "com.newleaf.app.android.victor.hall.discover.viewmodel.HallStaggeredGridRecommendViewModel$postPv$1", f = "HallStaggeredGridRecommendViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
final class HallStaggeredGridRecommendViewModel$postPv$1 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    final /* synthetic */ int $channelId;
    final /* synthetic */ String $sonChannelId;
    final /* synthetic */ ds5 $source;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ e this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HallStaggeredGridRecommendViewModel$postPv$1(e eVar, int i2, String str, ds5 ds5Var, Continuation<? super HallStaggeredGridRecommendViewModel$postPv$1> continuation) {
        super(2, continuation);
        this.this$0 = eVar;
        this.$channelId = i2;
        this.$sonChannelId = str;
        this.$source = ds5Var;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        HallStaggeredGridRecommendViewModel$postPv$1 hallStaggeredGridRecommendViewModel$postPv$1 = new HallStaggeredGridRecommendViewModel$postPv$1(this.this$0, this.$channelId, this.$sonChannelId, this.$source, continuation);
        hallStaggeredGridRecommendViewModel$postPv$1.L$0 = obj;
        return hallStaggeredGridRecommendViewModel$postPv$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((HallStaggeredGridRecommendViewModel$postPv$1) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        ArrayList arrayList;
        String name;
        m55.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            j2b.h("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        kotlin.b.b(obj);
        e eVar = this.this$0;
        int i2 = this.$channelId;
        String str = this.$sonChannelId;
        ds5 ds5Var = this.$source;
        try {
            HallBookBean hallBookBean = eVar.b;
            BookMarkInfo book_mark = hallBookBean.getBook_mark();
            int type = book_mark != null ? book_mark.getType() : 0;
            int i3 = eVar.d + 1;
            RankTag rank_tag = hallBookBean.getRank_tag();
            String name2 = rank_tag != null ? rank_tag.getName() : null;
            if (name2 == null || name2.length() == 0) {
                arrayList = new ArrayList();
            } else {
                RankTag rank_tag2 = hallBookBean.getRank_tag();
                if (rank_tag2 == null || (name = rank_tag2.getName()) == null) {
                    name = "";
                }
                arrayList = cd1.k(name);
            }
            List theme = hallBookBean.getTheme();
            arrayList.addAll(theme != null ? theme : EmptyList.INSTANCE);
            ExecutorService executorService = od8.a;
            od8.b(PvPage.Discover, i2, str, ds5Var, new yd0(eVar, type, i3, i2, str, 1), 16);
        } catch (Exception e) {
            e.printStackTrace();
        }
        return Unit.a;
    }
}
