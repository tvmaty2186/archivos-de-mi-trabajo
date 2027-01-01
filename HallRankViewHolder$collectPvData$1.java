package com.newleaf.app.android.victor.hall.discover.rank;

import com.newleaf.app.android.victor.hall.bean.BookMarkInfo;
import com.newleaf.app.android.victor.hall.bean.HallBookBean;
import com.newleaf.app.android.victor.hall.bean.HallRankDetail;
import com.newleaf.app.android.victor.hall.discover.PvPage;
import defpackage.j2b;
import defpackage.m55;
import defpackage.od8;
import defpackage.ws1;
import java.util.concurrent.ExecutorService;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.b;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V"}, k = 3, mv = {2, 3, 0})
@DebugMetadata(c = "com.newleaf.app.android.victor.hall.discover.rank.HallRankViewHolder$collectPvData$1", f = "HallRankViewHolder.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
final class HallRankViewHolder$collectPvData$1 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    final /* synthetic */ HallRankDetail $curTab;
    final /* synthetic */ int $firstChannelId;
    final /* synthetic */ HallBookBean $item;
    final /* synthetic */ int $mHallId;
    final /* synthetic */ int $mShelfId;
    final /* synthetic */ int $mShelfPosition;
    final /* synthetic */ int $position;
    final /* synthetic */ String $secondChannelId;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ a this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HallRankViewHolder$collectPvData$1(int i2, String str, a aVar, int i3, HallBookBean hallBookBean, int i4, int i5, int i6, HallRankDetail hallRankDetail, Continuation<? super HallRankViewHolder$collectPvData$1> continuation) {
        super(2, continuation);
        this.$firstChannelId = i2;
        this.$secondChannelId = str;
        this.this$0 = aVar;
        this.$position = i3;
        this.$item = hallBookBean;
        this.$mShelfId = i4;
        this.$mShelfPosition = i5;
        this.$mHallId = i6;
        this.$curTab = hallRankDetail;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        HallRankViewHolder$collectPvData$1 hallRankViewHolder$collectPvData$1 = new HallRankViewHolder$collectPvData$1(this.$firstChannelId, this.$secondChannelId, this.this$0, this.$position, this.$item, this.$mShelfId, this.$mShelfPosition, this.$mHallId, this.$curTab, continuation);
        hallRankViewHolder$collectPvData$1.L$0 = obj;
        return hallRankViewHolder$collectPvData$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((HallRankViewHolder$collectPvData$1) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        m55.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            j2b.h("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        b.b(obj);
        final int i2 = this.$firstChannelId;
        final String str = this.$secondChannelId;
        a aVar = this.this$0;
        final int i3 = this.$position;
        final HallBookBean hallBookBean = this.$item;
        final int i4 = this.$mShelfId;
        final int i5 = this.$mShelfPosition;
        final int i6 = this.$mHallId;
        final HallRankDetail hallRankDetail = this.$curTab;
        try {
            ExecutorService executorService = od8.a;
            od8.a(i2, aVar.getMLifecycleOwner(), PvPage.Discover, str, new Function1() { // from class: tf4
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    String title;
                    pd8 pd8Var = (pd8) obj2;
                    pd8Var.a = Integer.valueOf(i3 + 1);
                    HallBookBean hallBookBean2 = hallBookBean;
                    pd8Var.b = hallBookBean2.getBook_id();
                    BookMarkInfo book_mark = hallBookBean2.getBook_mark();
                    pd8Var.c = book_mark != null ? Integer.valueOf(book_mark.getType()) : 0;
                    pd8Var.d = Integer.valueOf(i4);
                    pd8Var.e = Integer.valueOf(i5);
                    pd8Var.f = Integer.valueOf(i2);
                    pd8Var.g = Integer.valueOf(i6);
                    pd8Var.f3873h = str;
                    HallRankDetail hallRankDetail2 = hallRankDetail;
                    if (hallRankDetail2 == null || (title = hallRankDetail2.getTitle()) == null) {
                        title = "";
                    }
                    pd8Var.f3874i = title;
                    pd8Var.j = hallRankDetail2 != null ? Integer.valueOf(hallRankDetail2.getTimeFilter()) : 0;
                    pd8Var.l = hallBookBean2.getReport();
                    return Unit.a;
                }
            }, false);
        } catch (Exception e) {
            e.printStackTrace();
        }
        return Unit.a;
    }
}
