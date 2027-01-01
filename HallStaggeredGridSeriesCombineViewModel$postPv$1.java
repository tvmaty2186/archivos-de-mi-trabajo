package com.newleaf.app.android.victor.hall.discover.viewmodel;

import com.newleaf.app.android.victor.hall.bean.HallBookBean;
import com.newleaf.app.android.victor.hall.discover.PvPage;
import com.newleaf.app.android.victor.player.bean.BookDetailSeriesItem;
import defpackage.ds5;
import defpackage.eg4;
import defpackage.id9;
import defpackage.j2b;
import defpackage.m55;
import defpackage.od8;
import defpackage.ws1;
import java.util.concurrent.ExecutorService;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V"}, k = 3, mv = {2, 3, 0})
@DebugMetadata(c = "com.newleaf.app.android.victor.hall.discover.viewmodel.HallStaggeredGridSeriesCombineViewModel$postPv$1", f = "HallStaggeredGridSeriesCombineViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
final class HallStaggeredGridSeriesCombineViewModel$postPv$1 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    final /* synthetic */ int $channelId;
    final /* synthetic */ String $sonChannelId;
    final /* synthetic */ ds5 $source;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ g this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HallStaggeredGridSeriesCombineViewModel$postPv$1(g gVar, int i2, String str, ds5 ds5Var, Continuation<? super HallStaggeredGridSeriesCombineViewModel$postPv$1> continuation) {
        super(2, continuation);
        this.this$0 = gVar;
        this.$channelId = i2;
        this.$sonChannelId = str;
        this.$source = ds5Var;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        HallStaggeredGridSeriesCombineViewModel$postPv$1 hallStaggeredGridSeriesCombineViewModel$postPv$1 = new HallStaggeredGridSeriesCombineViewModel$postPv$1(this.this$0, this.$channelId, this.$sonChannelId, this.$source, continuation);
        hallStaggeredGridSeriesCombineViewModel$postPv$1.L$0 = obj;
        return hallStaggeredGridSeriesCombineViewModel$postPv$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((HallStaggeredGridSeriesCombineViewModel$postPv$1) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code duplicated, block: B:18:0x004a A[Catch: Exception -> 0x0072, TryCatch #0 {Exception -> 0x0072, blocks: (B:5:0x0017, B:6:0x0023, B:8:0x0029, B:10:0x003b, B:21:0x0052, B:24:0x0059, B:18:0x004a), top: B:33:0x0017 }] */
    /* JADX WARN: Code duplicated, block: B:19:0x004f  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        String str;
        m55.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            j2b.h("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        kotlin.b.b(obj);
        g gVar = this.this$0;
        int i2 = this.$channelId;
        String str2 = this.$sonChannelId;
        ds5 ds5Var = this.$source;
        try {
            for (BookDetailSeriesItem bookDetailSeriesItem : id9.d(gVar.b)) {
                String str3 = str2;
                int i3 = i2;
                HallBookBean book_info = bookDetailSeriesItem.getBook_info();
                String book_id = bookDetailSeriesItem.getBook_id();
                if (book_id != null) {
                    if (book_id.length() <= 0) {
                        book_id = null;
                    }
                    if (book_id != null) {
                        str = book_id;
                    } else if (book_info != null) {
                        book_id = book_info.getBook_id();
                        str = book_id;
                    } else {
                        str = null;
                    }
                } else if (book_info != null) {
                    book_id = book_info.getBook_id();
                    str = book_id;
                } else {
                    str = null;
                }
                if (str != null && str.length() != 0) {
                    ExecutorService executorService = od8.a;
                    od8.b(PvPage.Discover, i3, str3, ds5Var, new eg4(gVar, str, book_info, i3, str3, 1), 16);
                    str3 = str3;
                    i3 = i3;
                }
                i2 = i3;
                str2 = str3;
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return Unit.a;
    }
}
