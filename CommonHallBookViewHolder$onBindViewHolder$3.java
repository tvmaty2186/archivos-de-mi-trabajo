package com.newleaf.app.android.victor.hall.discover;

import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.base.multitype.MultiTypeAdapter;
import com.newleaf.app.android.victor.hall.bean.BookMarkInfo;
import com.newleaf.app.android.victor.hall.bean.HallBookBean;
import com.newleaf.app.android.victor.hall.bean.HallBookShelf;
import com.newleaf.app.android.victor.hall.bean.TagBean;
import com.newleaf.app.android.victor.player.bean.BookDetailSeriesItem;
import defpackage.cd1;
import defpackage.ds5;
import defpackage.ho2;
import defpackage.id9;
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
@DebugMetadata(c = "com.newleaf.app.android.victor.hall.discover.CommonHallBookViewHolder$onBindViewHolder$3", f = "CommonHallBookViewHolder.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
final class CommonHallBookViewHolder$onBindViewHolder$3 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    final /* synthetic */ HallBookBean $item;
    final /* synthetic */ int $position;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ b this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CommonHallBookViewHolder$onBindViewHolder$3(b bVar, HallBookBean hallBookBean, int i2, Continuation<? super CommonHallBookViewHolder$onBindViewHolder$3> continuation) {
        super(2, continuation);
        this.this$0 = bVar;
        this.$item = hallBookBean;
        this.$position = i2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        CommonHallBookViewHolder$onBindViewHolder$3 commonHallBookViewHolder$onBindViewHolder$3 = new CommonHallBookViewHolder$onBindViewHolder$3(this.this$0, this.$item, this.$position, continuation);
        commonHallBookViewHolder$onBindViewHolder$3.L$0 = obj;
        return commonHallBookViewHolder$onBindViewHolder$3;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((CommonHallBookViewHolder$onBindViewHolder$3) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code duplicated, block: B:17:0x004a A[Catch: Exception -> 0x0138, TryCatch #0 {Exception -> 0x0138, blocks: (B:5:0x0017, B:8:0x0023, B:10:0x002c, B:37:0x008d, B:39:0x00b7, B:40:0x00c1, B:42:0x00c7, B:44:0x00d8, B:53:0x00ec, B:56:0x00f4, B:50:0x00e4, B:58:0x011c, B:12:0x0035, B:14:0x0042, B:17:0x004a, B:19:0x0050, B:21:0x0059, B:23:0x0065, B:25:0x006b, B:35:0x0082, B:31:0x0077), top: B:66:0x0017 }] */
    /* JADX WARN: Code duplicated, block: B:30:0x0075 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:31:0x0077 A[Catch: Exception -> 0x0138, TryCatch #0 {Exception -> 0x0138, blocks: (B:5:0x0017, B:8:0x0023, B:10:0x002c, B:37:0x008d, B:39:0x00b7, B:40:0x00c1, B:42:0x00c7, B:44:0x00d8, B:53:0x00ec, B:56:0x00f4, B:50:0x00e4, B:58:0x011c, B:12:0x0035, B:14:0x0042, B:17:0x004a, B:19:0x0050, B:21:0x0059, B:23:0x0065, B:25:0x006b, B:35:0x0082, B:31:0x0077), top: B:66:0x0017 }] */
    /* JADX WARN: Code duplicated, block: B:32:0x007d  */
    /* JADX WARN: Code duplicated, block: B:34:0x0080  */
    /* JADX WARN: Code duplicated, block: B:49:0x00e2 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:50:0x00e4 A[Catch: Exception -> 0x0138, TryCatch #0 {Exception -> 0x0138, blocks: (B:5:0x0017, B:8:0x0023, B:10:0x002c, B:37:0x008d, B:39:0x00b7, B:40:0x00c1, B:42:0x00c7, B:44:0x00d8, B:53:0x00ec, B:56:0x00f4, B:50:0x00e4, B:58:0x011c, B:12:0x0035, B:14:0x0042, B:17:0x004a, B:19:0x0050, B:21:0x0059, B:23:0x0065, B:25:0x006b, B:35:0x0082, B:31:0x0077), top: B:66:0x0017 }] */
    /* JADX WARN: Code duplicated, block: B:51:0x00e9  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        List<TagBean> tag_list;
        String tagName;
        final ArrayList arrayListE;
        m55.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            j2b.h("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        kotlin.b.b(obj);
        b bVar = this.this$0;
        final HallBookBean hallBookBean = this.$item;
        final int i2 = this.$position;
        try {
            int layoutId = bVar.getLayoutId();
            com.newleaf.app.android.victor.hall.discover.viewmodel.c cVar = bVar.a;
            if (layoutId == R.layout.item_hall_base_book_v2_layout) {
                tag_list = hallBookBean.getTag_list();
                if (tag_list == null && (!tag_list.isEmpty())) {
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
            } else {
                if (bVar.getLayoutId() == R.layout.item_hall_grid_type_layout_new || bVar.getLayoutId() == R.layout.item_hall_grid_type_layout_v2) {
                    MultiTypeAdapter adapter = bVar.getAdapter();
                    adapter.getClass();
                    HallBookShelf hallBookShelf = ((ho2) adapter).f2944i;
                    if (hallBookShelf != null ? hallBookShelf.getDisplay_theme() : true) {
                        tag_list = hallBookBean.getTag_list();
                        if (tag_list == null) {
                        }
                    }
                }
                arrayListE = null;
            }
            final int i3 = cVar.n;
            final String strS = cVar.s();
            MultiTypeAdapter adapter2 = bVar.getAdapter();
            adapter2.getClass();
            final int iA = ((ho2) adapter2).a();
            MultiTypeAdapter adapter3 = bVar.getAdapter();
            adapter3.getClass();
            final int i4 = 1 + ((ho2) adapter3).j;
            final Integer numQ = cVar.q();
            if (hallBookBean.getItem_type() == 5) {
                for (BookDetailSeriesItem bookDetailSeriesItem : id9.d(hallBookBean)) {
                    final int i5 = i3;
                    final HallBookBean book_info = bookDetailSeriesItem.getBook_info();
                    String book_id = bookDetailSeriesItem.getBook_id();
                    if (book_id != null) {
                        if (book_id.length() <= 0) {
                            book_id = null;
                        }
                        if (book_id == null) {
                            if (book_info != null) {
                                book_id = book_info.getBook_id();
                            } else {
                                book_id = null;
                            }
                        }
                    } else if (book_info != null) {
                        book_id = book_info.getBook_id();
                    } else {
                        book_id = null;
                    }
                    if (book_id != null && book_id.length() != 0) {
                        ExecutorService executorService = od8.a;
                        PvPage pvPage = PvPage.Discover;
                        ds5 mLifecycleOwner = bVar.getMLifecycleOwner();
                        final int i6 = i4;
                        final String str = strS;
                        final int i7 = i2;
                        final int i8 = iA;
                        final String str2 = book_id;
                        Function1 function1 = new Function1() { // from class: zh1
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj2) {
                                BookMarkInfo book_mark;
                                pd8 pd8Var = (pd8) obj2;
                                pd8Var.a = Integer.valueOf(i7 + 1);
                                pd8Var.b = str2;
                                HallBookBean hallBookBean2 = book_info;
                                pd8Var.c = Integer.valueOf((hallBookBean2 == null || (book_mark = hallBookBean2.getBook_mark()) == null) ? 0 : book_mark.getType());
                                pd8Var.d = Integer.valueOf(i8);
                                pd8Var.e = Integer.valueOf(i6);
                                pd8Var.f = Integer.valueOf(i5);
                                pd8Var.g = numQ;
                                pd8Var.f3873h = str;
                                pd8Var.l = hallBookBean2 != null ? hallBookBean2.getReport() : null;
                                String book_pic = hallBookBean2 != null ? hallBookBean2.getBook_pic() : null;
                                if (book_pic == null) {
                                    book_pic = "";
                                }
                                pd8Var.n = book_pic;
                                pd8Var.m = xxa.a.m0() ? y02.i(hallBookBean2 != null ? hallBookBean2.getScore() : 0L, "1:") : y02.i(hallBookBean2 != null ? hallBookBean2.getRead_count() : 0L, "2:");
                                pd8Var.t = 1;
                                ArrayList arrayList = arrayListE;
                                if (arrayList != null && (!arrayList.isEmpty())) {
                                    pd8Var.q = arrayList;
                                }
                                return Unit.a;
                            }
                        };
                        i2 = i7;
                        i4 = i6;
                        iA = i8;
                        strS = str;
                        od8.b(pvPage, i5, strS, mLifecycleOwner, function1, 16);
                        i5 = i5;
                    }
                    numQ = numQ;
                    i3 = i5;
                }
            } else {
                ExecutorService executorService2 = od8.a;
                final ArrayList arrayList = arrayListE;
                od8.b(PvPage.Discover, i3, strS, bVar.getMLifecycleOwner(), new Function1() { // from class: ai1
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        pd8 pd8Var = (pd8) obj2;
                        pd8Var.a = Integer.valueOf(i2 + 1);
                        HallBookBean hallBookBean2 = hallBookBean;
                        pd8Var.b = hallBookBean2.getBook_id();
                        BookMarkInfo book_mark = hallBookBean2.getBook_mark();
                        pd8Var.c = Integer.valueOf(book_mark != null ? book_mark.getType() : 0);
                        pd8Var.d = Integer.valueOf(iA);
                        pd8Var.e = Integer.valueOf(i4);
                        pd8Var.f = Integer.valueOf(i3);
                        pd8Var.g = numQ;
                        pd8Var.f3873h = strS;
                        pd8Var.l = hallBookBean2.getReport();
                        pd8Var.m = xxa.a.m0() ? y02.i(hallBookBean2.getScore(), "1:") : y02.i(hallBookBean2.getRead_count(), "2:");
                        ArrayList arrayList2 = arrayList;
                        if (arrayList2 != null && (!arrayList2.isEmpty())) {
                            pd8Var.q = arrayList2;
                        }
                        return Unit.a;
                    }
                }, 16);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return Unit.a;
    }
}
