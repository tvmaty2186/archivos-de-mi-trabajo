package com.newleaf.app.android.victor.hall.discover.viewmodel;

import com.newleaf.app.android.victor.hall.bean.BookMarkInfo;
import com.newleaf.app.android.victor.hall.bean.HallBookBean;
import com.newleaf.app.android.victor.hall.bean.TagBean;
import com.newleaf.app.android.victor.hall.discover.PvPage;
import com.newleaf.app.android.victor.player.bean.BookDetailSeriesItem;
import defpackage.cd1;
import defpackage.ds5;
import defpackage.gf4;
import defpackage.id9;
import defpackage.iq2;
import defpackage.j2b;
import defpackage.m55;
import defpackage.od8;
import defpackage.ws1;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ExecutorService;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V"}, k = 3, mv = {2, 3, 0})
@DebugMetadata(c = "com.newleaf.app.android.victor.hall.discover.viewmodel.DiscoverGridNewItemViewHolder$onBindViewHolder$2", f = "DiscoverGridNewItemViewHolder.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
final class DiscoverGridNewItemViewHolder$onBindViewHolder$2 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    final /* synthetic */ gf4 $item;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ b this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DiscoverGridNewItemViewHolder$onBindViewHolder$2(b bVar, gf4 gf4Var, Continuation<? super DiscoverGridNewItemViewHolder$onBindViewHolder$2> continuation) {
        super(2, continuation);
        this.this$0 = bVar;
        this.$item = gf4Var;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        DiscoverGridNewItemViewHolder$onBindViewHolder$2 discoverGridNewItemViewHolder$onBindViewHolder$2 = new DiscoverGridNewItemViewHolder$onBindViewHolder$2(this.this$0, this.$item, continuation);
        discoverGridNewItemViewHolder$onBindViewHolder$2.L$0 = obj;
        return discoverGridNewItemViewHolder$onBindViewHolder$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((DiscoverGridNewItemViewHolder$onBindViewHolder$2) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code duplicated, block: B:21:0x004d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:22:0x004f A[Catch: Exception -> 0x00fe, TryCatch #0 {Exception -> 0x00fe, blocks: (B:5:0x0013, B:8:0x0022, B:10:0x0028, B:12:0x0031, B:14:0x003d, B:16:0x0043, B:26:0x005a, B:28:0x0065, B:30:0x006b, B:33:0x0073, B:35:0x007d, B:36:0x0087, B:38:0x008d, B:40:0x009e, B:51:0x00b5, B:54:0x00bf, B:48:0x00ad, B:56:0x00df, B:22:0x004f), top: B:64:0x0013 }] */
    /* JADX WARN: Code duplicated, block: B:23:0x0055  */
    /* JADX WARN: Code duplicated, block: B:25:0x0058  */
    /* JADX WARN: Code duplicated, block: B:48:0x00ad A[Catch: Exception -> 0x00fe, TryCatch #0 {Exception -> 0x00fe, blocks: (B:5:0x0013, B:8:0x0022, B:10:0x0028, B:12:0x0031, B:14:0x003d, B:16:0x0043, B:26:0x005a, B:28:0x0065, B:30:0x006b, B:33:0x0073, B:35:0x007d, B:36:0x0087, B:38:0x008d, B:40:0x009e, B:51:0x00b5, B:54:0x00bf, B:48:0x00ad, B:56:0x00df, B:22:0x004f), top: B:64:0x0013 }] */
    /* JADX WARN: Code duplicated, block: B:49:0x00b2  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        ArrayList arrayListE;
        final String str;
        int i2;
        ArrayList arrayList;
        List<TagBean> tag_list;
        String tagName;
        m55.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            j2b.h("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        kotlin.b.b(obj);
        b bVar = this.this$0;
        final gf4 gf4Var = this.$item;
        try {
            c cVar = bVar.a;
            int i3 = cVar.n;
            String strS = cVar.s();
            boolean z = gf4Var.m;
            HallBookBean hallBookBean = gf4Var.b;
            if (z && (tag_list = hallBookBean.getTag_list()) != null && (!tag_list.isEmpty())) {
                TagBean tagBean = (TagBean) CollectionsKt.firstOrNull(hallBookBean.getTag_list());
                if (tagBean == null || (tagName = tagBean.getTagId()) == null) {
                    if (tagBean != null) {
                        tagName = tagBean.getTagName();
                    } else {
                        tagName = null;
                    }
                    if (tagName == null) {
                        tagName = "";
                    }
                } else {
                    if (tagName.length() <= 0) {
                        tagName = null;
                    }
                    if (tagName == null) {
                        if (tagBean != null) {
                            tagName = tagBean.getTagName();
                        } else {
                            tagName = null;
                        }
                        if (tagName == null) {
                            tagName = "";
                        }
                    }
                }
                arrayListE = cd1.e(tagName);
            } else {
                arrayListE = null;
            }
            BookMarkInfo book_mark = hallBookBean.getBook_mark();
            int type = book_mark != null ? book_mark.getType() : 0;
            int i4 = gf4Var.d + 1;
            if (hallBookBean.getItem_type() == 5) {
                for (BookDetailSeriesItem bookDetailSeriesItem : id9.d(hallBookBean)) {
                    final int i5 = i3;
                    final HallBookBean book_info = bookDetailSeriesItem.getBook_info();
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
                        i2 = i4;
                        i3 = i5;
                        arrayList = arrayListE;
                    } else {
                        ExecutorService executorService = od8.a;
                        PvPage pvPage = PvPage.Discover;
                        ds5 mLifecycleOwner = bVar.getMLifecycleOwner();
                        final ArrayList arrayList2 = arrayListE;
                        final String str2 = strS;
                        final int i6 = i4;
                        Function1 function1 = new Function1() { // from class: hq2
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj2) {
                                BookMarkInfo book_mark2;
                                pd8 pd8Var = (pd8) obj2;
                                gf4 gf4Var2 = gf4Var;
                                pd8Var.a = Integer.valueOf(gf4Var2.a + 1);
                                pd8Var.b = str;
                                HallBookBean hallBookBean2 = book_info;
                                pd8Var.c = Integer.valueOf((hallBookBean2 == null || (book_mark2 = hallBookBean2.getBook_mark()) == null) ? 0 : book_mark2.getType());
                                pd8Var.d = Integer.valueOf(gf4Var2.c);
                                pd8Var.e = Integer.valueOf(i6);
                                pd8Var.g = Integer.valueOf(gf4Var2.l);
                                pd8Var.f = Integer.valueOf(i5);
                                pd8Var.f3873h = str2;
                                pd8Var.l = hallBookBean2 != null ? hallBookBean2.getReport() : null;
                                String book_pic = hallBookBean2 != null ? hallBookBean2.getBook_pic() : null;
                                if (book_pic == null) {
                                    book_pic = "";
                                }
                                pd8Var.n = book_pic;
                                pd8Var.m = xxa.a.m0() ? y02.i(hallBookBean2 != null ? hallBookBean2.getScore() : 0L, "1:") : y02.i(hallBookBean2 != null ? hallBookBean2.getRead_count() : 0L, "2:");
                                pd8Var.t = 1;
                                ArrayList arrayList3 = arrayList2;
                                if (arrayList3 != null && (!arrayList3.isEmpty())) {
                                    pd8Var.q = arrayList3;
                                }
                                return Unit.a;
                            }
                        };
                        i2 = i6;
                        strS = str2;
                        i3 = i5;
                        arrayList = arrayList2;
                        od8.b(pvPage, i3, strS, mLifecycleOwner, function1, 16);
                    }
                    arrayListE = arrayList;
                    i4 = i2;
                }
            } else {
                ExecutorService executorService2 = od8.a;
                od8.b(PvPage.Discover, i3, strS, bVar.getMLifecycleOwner(), new iq2(gf4Var, type, i4, i3, strS, arrayListE), 16);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return Unit.a;
    }
}
