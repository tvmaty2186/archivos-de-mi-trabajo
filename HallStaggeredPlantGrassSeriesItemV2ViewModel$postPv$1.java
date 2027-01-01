package com.newleaf.app.android.victor.hall.discover.viewmodel;

import com.newleaf.app.android.victor.hall.bean.HallBookBean;
import com.newleaf.app.android.victor.hall.bean.SeriesCombineBookInfo;
import com.newleaf.app.android.victor.hall.bean.SeriesCombineInfo;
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
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V"}, k = 3, mv = {2, 3, 0})
@DebugMetadata(c = "com.newleaf.app.android.victor.hall.discover.viewmodel.HallStaggeredPlantGrassSeriesItemV2ViewModel$postPv$1", f = "HallStaggeredPlantGrassSeriesItemV2ViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
final class HallStaggeredPlantGrassSeriesItemV2ViewModel$postPv$1 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    final /* synthetic */ int $channelId;
    final /* synthetic */ String $sonChannelId;
    final /* synthetic */ ds5 $source;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ i this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HallStaggeredPlantGrassSeriesItemV2ViewModel$postPv$1(i iVar, int i2, String str, ds5 ds5Var, Continuation<? super HallStaggeredPlantGrassSeriesItemV2ViewModel$postPv$1> continuation) {
        super(2, continuation);
        this.this$0 = iVar;
        this.$channelId = i2;
        this.$sonChannelId = str;
        this.$source = ds5Var;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        HallStaggeredPlantGrassSeriesItemV2ViewModel$postPv$1 hallStaggeredPlantGrassSeriesItemV2ViewModel$postPv$1 = new HallStaggeredPlantGrassSeriesItemV2ViewModel$postPv$1(this.this$0, this.$channelId, this.$sonChannelId, this.$source, continuation);
        hallStaggeredPlantGrassSeriesItemV2ViewModel$postPv$1.L$0 = obj;
        return hallStaggeredPlantGrassSeriesItemV2ViewModel$postPv$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((HallStaggeredPlantGrassSeriesItemV2ViewModel$postPv$1) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code duplicated, block: B:30:0x006e  */
    /* JADX WARN: Code duplicated, block: B:31:0x006f  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        String str;
        m55.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            j2b.h("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        kotlin.b.b(obj);
        i iVar = this.this$0;
        int i2 = this.$channelId;
        String str2 = this.$sonChannelId;
        ds5 ds5Var = this.$source;
        try {
            SeriesCombineInfo playList = iVar.b.getPlayList();
            List<SeriesCombineBookInfo> list = playList != null ? playList.getList() : null;
            if (list == null) {
                list = EmptyList.INSTANCE;
            }
            int i3 = 0;
            for (Object obj2 : CollectionsKt.l0(list, 3)) {
                int i4 = i3 + 1;
                if (i3 < 0) {
                    cd1.n();
                    throw null;
                }
                SeriesCombineBookInfo seriesCombineBookInfo = (SeriesCombineBookInfo) obj2;
                String str3 = str2;
                int i5 = i2;
                HallBookBean bookInfo = seriesCombineBookInfo.getBookInfo();
                if (bookInfo != null) {
                    String bookId = seriesCombineBookInfo.getBookId();
                    if (bookId == null) {
                        bookId = bookInfo.getBook_id();
                        if (bookId.length() > 0) {
                            str = bookId;
                        } else {
                            str = null;
                        }
                    } else {
                        if (bookId.length() <= 0) {
                            bookId = null;
                        }
                        if (bookId == null) {
                            bookId = bookInfo.getBook_id();
                            if (bookId.length() > 0) {
                                str = bookId;
                            } else {
                                str = null;
                            }
                        } else {
                            str = bookId;
                        }
                    }
                    if (str != null && str.length() != 0) {
                        ExecutorService executorService = od8.a;
                        od8.b(PvPage.Discover, i5, str3, ds5Var, new xd0(iVar, str, bookInfo, i5, str3, i3, 3), 16);
                        str3 = str3;
                        i5 = i5;
                    }
                }
                i2 = i5;
                str2 = str3;
                i3 = i4;
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return Unit.a;
    }
}
