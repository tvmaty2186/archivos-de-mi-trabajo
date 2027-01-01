package com.newleaf.app.android.victor.hall.series;

import com.newleaf.app.android.victor.base.BaseResp;
import com.newleaf.app.android.victor.base.UIStatus;
import com.newleaf.app.android.victor.base.multitype.ObservableArrayList;
import com.newleaf.app.android.victor.library.bean.VoteNextSeasonBean;
import com.newleaf.app.android.victor.player.bean.BookDetailSeriesItem;
import com.newleaf.app.android.victor.player.bean.BookDetailSeriesPage;
import defpackage.j2b;
import defpackage.m55;
import defpackage.mr6;
import defpackage.o57;
import defpackage.qc9;
import defpackage.ws1;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V", "com/newleaf/app/android/victor/util/ext/CoroutinueExtKt$runOnMain$2"}, k = 3, mv = {2, 3, 0})
@DebugMetadata(c = "com.newleaf.app.android.victor.hall.series.SeriesBookViewModel$getSeriesBookData$2$invokeSuspend$$inlined$runOnMain$1", f = "SeriesBookViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
public final class SeriesBookViewModel$getSeriesBookData$2$invokeSuspend$$inlined$runOnMain$1 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    final /* synthetic */ boolean $isRefresh$inlined;
    final /* synthetic */ int $page$inlined;
    final /* synthetic */ BaseResp $ret$inlined;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ c this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SeriesBookViewModel$getSeriesBookData$2$invokeSuspend$$inlined$runOnMain$1(Continuation continuation, BaseResp baseResp, boolean z, c cVar, int i2) {
        super(2, continuation);
        this.$ret$inlined = baseResp;
        this.$isRefresh$inlined = z;
        this.this$0 = cVar;
        this.$page$inlined = i2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        SeriesBookViewModel$getSeriesBookData$2$invokeSuspend$$inlined$runOnMain$1 seriesBookViewModel$getSeriesBookData$2$invokeSuspend$$inlined$runOnMain$1 = new SeriesBookViewModel$getSeriesBookData$2$invokeSuspend$$inlined$runOnMain$1(continuation, this.$ret$inlined, this.$isRefresh$inlined, this.this$0, this.$page$inlined);
        seriesBookViewModel$getSeriesBookData$2$invokeSuspend$$inlined$runOnMain$1.L$0 = obj;
        return seriesBookViewModel$getSeriesBookData$2$invokeSuspend$$inlined$runOnMain$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((SeriesBookViewModel$getSeriesBookData$2$invokeSuspend$$inlined$runOnMain$1) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        UIStatus uIStatus;
        Object obj2;
        m55.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            j2b.h("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        kotlin.b.b(obj);
        BookDetailSeriesPage bookDetailSeriesPage = (BookDetailSeriesPage) this.$ret$inlined.data;
        List<BookDetailSeriesItem> list = bookDetailSeriesPage != null ? bookDetailSeriesPage.getList() : null;
        if (list == null) {
            list = EmptyList.INSTANCE;
        }
        String id = bookDetailSeriesPage != null ? bookDetailSeriesPage.getId() : null;
        if (id == null) {
            id = "";
        }
        if (this.$isRefresh$inlined) {
            c cVar = this.this$0;
            String series_title = bookDetailSeriesPage != null ? bookDetailSeriesPage.getSeries_title() : null;
            cVar.getClass();
            if (series_title == null) {
                series_title = "";
            }
            String string = StringsKt.x0(series_title).toString();
            if (string.length() > 0) {
                cVar.f2071i.setValue(string);
            }
        }
        if (id.length() > 0) {
            c cVar2 = this.this$0;
            cVar2.getClass();
            cVar2.p = id;
        }
        this.this$0.getClass();
        c.j(list, false);
        boolean z = this.$isRefresh$inlined;
        c cVar3 = this.this$0;
        if (z) {
            cVar3.u = 1;
            ArrayList arrayList = new ArrayList();
            VoteNextSeasonBean voting_for_next_season = bookDetailSeriesPage.getVoting_for_next_season();
            if (voting_for_next_season != null) {
                VoteNextSeasonBean.initCountdownEndTime$default(voting_for_next_season, 0L, 1, null);
                if (this.this$0.s == 2) {
                    arrayList.add(voting_for_next_season);
                }
            }
            arrayList.addAll(list);
            this.this$0.j.setNewData(arrayList);
        } else {
            cVar3.u = this.$page$inlined;
            Boxing.boxBoolean(cVar3.j.addAll(list));
        }
        c cVar4 = this.this$0;
        cVar4.g.setValue((cVar4.j.isEmpty() && this.$isRefresh$inlined) ? UIStatus.STATE_EMPTY_DATA : UIStatus.STATE_HIDE_LOADING);
        boolean z2 = (bookDetailSeriesPage != null && bookDetailSeriesPage.is_finished() == 1) || list.isEmpty();
        c cVar5 = this.this$0;
        mr6 mr6Var = cVar5.f2070h;
        if (z2) {
            ObservableArrayList observableArrayList = cVar5.j;
            if (!observableArrayList.isEmpty() && !(CollectionsKt.V(observableArrayList) instanceof o57)) {
                observableArrayList.add(new o57(null, 3));
            }
            uIStatus = UIStatus.STATE_CLOSE_LOADMORE;
        } else {
            uIStatus = UIStatus.STATE_ENABLE_LOADMORE;
        }
        mr6Var.setValue(uIStatus);
        c cVar6 = this.this$0;
        ObservableArrayList observableArrayList2 = cVar6.j;
        if (cVar6.t) {
            String str = cVar6.p;
            if (str.length() != 0) {
                ArrayList arrayList2 = new ArrayList();
                int size = observableArrayList2.size();
                int i2 = 0;
                while (i2 < size) {
                    T t = observableArrayList2.get(i2);
                    i2++;
                    if (t instanceof BookDetailSeriesItem) {
                        arrayList2.add(t);
                    }
                }
                int size2 = observableArrayList2.size();
                int i3 = 0;
                do {
                    if (i3 >= size2) {
                        obj2 = null;
                        break;
                    }
                    obj2 = observableArrayList2.get(i3);
                    i3++;
                } while (!(obj2 instanceof VoteNextSeasonBean));
                VoteNextSeasonBean voteNextSeasonBean = obj2 instanceof VoteNextSeasonBean ? (VoteNextSeasonBean) obj2 : null;
                qc9 qc9Var = qc9.a;
                String str2 = cVar6.o;
                String str3 = (String) cVar6.f2071i.getValue();
                qc9Var.f(str, str2, str3 == null ? "" : str3, arrayList2, cVar6.u, cVar6.r, z2, voteNextSeasonBean);
            }
        }
        this.this$0.v = false;
        return Unit.a;
    }
}
