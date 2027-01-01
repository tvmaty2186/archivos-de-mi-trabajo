package com.newleaf.app.android.victor.hall.discover;

import com.newleaf.app.android.victor.hall.bean.BookMarkInfo;
import com.newleaf.app.android.victor.hall.bean.HallBookBean;
import com.newleaf.app.android.victor.player.bean.BookDetailSeriesItem;
import defpackage.ds5;
import defpackage.id9;
import defpackage.j2b;
import defpackage.ke0;
import defpackage.m55;
import defpackage.od8;
import defpackage.ws1;
import defpackage.xd0;
import defpackage.yd0;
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
@DebugMetadata(c = "com.newleaf.app.android.victor.hall.discover.BaseDiscoverGridItemViewHolder$onBindViewHolder$3", f = "BaseDiscoverGridItemViewHolder.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
final class BaseDiscoverGridItemViewHolder$onBindViewHolder$3 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    final /* synthetic */ int $channelId;
    final /* synthetic */ ke0 $item;
    final /* synthetic */ String $sonChannelId;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ a this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BaseDiscoverGridItemViewHolder$onBindViewHolder$3(ke0 ke0Var, int i2, String str, a aVar, Continuation<? super BaseDiscoverGridItemViewHolder$onBindViewHolder$3> continuation) {
        super(2, continuation);
        this.$item = ke0Var;
        this.$channelId = i2;
        this.$sonChannelId = str;
        this.this$0 = aVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        BaseDiscoverGridItemViewHolder$onBindViewHolder$3 baseDiscoverGridItemViewHolder$onBindViewHolder$3 = new BaseDiscoverGridItemViewHolder$onBindViewHolder$3(this.$item, this.$channelId, this.$sonChannelId, this.this$0, continuation);
        baseDiscoverGridItemViewHolder$onBindViewHolder$3.L$0 = obj;
        return baseDiscoverGridItemViewHolder$onBindViewHolder$3;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((BaseDiscoverGridItemViewHolder$onBindViewHolder$3) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0054 A[Catch: Exception -> 0x00a9, TryCatch #0 {Exception -> 0x00a9, blocks: (B:5:0x0017, B:7:0x0024, B:8:0x002e, B:10:0x0034, B:12:0x0045, B:23:0x005c, B:26:0x0064, B:20:0x0054, B:27:0x007f, B:29:0x0085, B:32:0x008d), top: B:40:0x0017 }] */
    /* JADX WARN: Code duplicated, block: B:21:0x0059  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        String str;
        m55.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            j2b.h("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        kotlin.b.b(obj);
        ke0 ke0Var = this.$item;
        int i2 = this.$channelId;
        String str2 = this.$sonChannelId;
        a aVar = this.this$0;
        try {
            int i3 = ke0Var.d;
            HallBookBean hallBookBean = ke0Var.b;
            int i4 = i3 + 1;
            if (hallBookBean.getItem_type() == 5) {
                for (BookDetailSeriesItem bookDetailSeriesItem : id9.d(hallBookBean)) {
                    int i5 = i2;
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
                    if (str == null || str.length() == 0) {
                        i2 = i5;
                    } else {
                        ExecutorService executorService = od8.a;
                        PvPage pvPage = PvPage.Discover;
                        ds5 mLifecycleOwner = aVar.getMLifecycleOwner();
                        String str3 = str2;
                        int i6 = i4;
                        xd0 xd0Var = new xd0(ke0Var, str, book_info, i6, i5, str3);
                        i4 = i6;
                        i2 = i5;
                        str2 = str3;
                        od8.b(pvPage, i2, str2, mLifecycleOwner, xd0Var, 16);
                    }
                }
            } else {
                BookMarkInfo book_mark = hallBookBean.getBook_mark();
                int type = book_mark != null ? book_mark.getType() : 0;
                ExecutorService executorService2 = od8.a;
                od8.b(PvPage.Discover, i2, str2, aVar.getMLifecycleOwner(), new yd0(ke0Var, type, i4, i2, str2, 0), 16);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return Unit.a;
    }
}
