package defpackage;

import com.alibaba.sdk.android.oss.common.RequestParameters;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.base.BaseBean;
import com.newleaf.app.android.victor.base.multitype.ObservableArrayList;
import com.newleaf.app.android.victor.bean.PlayInfo;
import com.newleaf.app.android.victor.hall.bean.BookMarkInfo;
import com.newleaf.app.android.victor.hall.bean.HallBookBean;
import com.newleaf.app.android.victor.hall.bean.TagBean;
import com.newleaf.app.android.victor.hall.foryou.viewmodel.g;
import com.newleaf.app.android.victor.hall.plantgrass.PlantGrassSeriesDetailActivity;
import com.newleaf.app.android.victor.hall.plantgrass.b;
import com.newleaf.app.android.victor.hall.serieslist.SeriesSecondaryListFragment;
import com.newleaf.app.android.victor.player.bean.Cast;
import com.newleaf.app.android.victor.player.bean.PlayletEntity;
import com.newleaf.app.android.victor.player.bean.PreLoadBean;
import com.newleaf.app.android.victor.player.bean.RecommendBook;
import com.newleaf.app.android.victor.player.bean.RecommendRequestInfo;
import com.newleaf.app.android.victor.player.view.SerialBeforeCompleteView;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.ranges.IntRange;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class lr7 implements Function1 {
    public final /* synthetic */ int a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ lr7(int i2, String str, HallBookBean hallBookBean, SeriesSecondaryListFragment seriesSecondaryListFragment) {
        this.a = 4;
        this.b = i2;
        this.d = str;
        this.c = hallBookBean;
        this.e = seriesSecondaryListFragment;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        ArrayList arrayList;
        String str;
        RecommendRequestInfo recommendRequestInfo;
        int i2 = this.a;
        Object obj2 = this.e;
        Object obj3 = this.c;
        Object obj4 = this.d;
        int i3 = this.b;
        switch (i2) {
            case 0:
                HallBookBean hallBookBean = (HallBookBean) obj3;
                PlantGrassSeriesDetailActivity plantGrassSeriesDetailActivity = (PlantGrassSeriesDetailActivity) obj4;
                ArrayList arrayList2 = (ArrayList) obj2;
                pd8 pd8Var = (pd8) obj;
                int i4 = PlantGrassSeriesDetailActivity.G;
                pd8Var.getClass();
                pd8Var.a = Integer.valueOf(i3);
                pd8Var.b = hallBookBean.getBook_id();
                BookMarkInfo book_mark = hallBookBean.getBook_mark();
                pd8Var.c = book_mark != null ? Integer.valueOf(book_mark.getType()) : 0;
                pd8Var.d = 50020;
                pd8Var.l = hallBookBean.getReport();
                pd8Var.m = xxa.a.m0() ? y02.i(hallBookBean.getScore(), "1:") : y02.i(hallBookBean.getRead_count(), "2:");
                pd8Var.u = ((b) plantGrassSeriesDetailActivity.D()).m;
                pd8Var.q = arrayList2;
                break;
            case 1:
                HallBookBean hallBookBean2 = (HallBookBean) obj3;
                p08 p08Var = (p08) obj4;
                Cast cast = (Cast) obj2;
                pd8 pd8Var2 = (pd8) obj;
                pd8Var2.a = js1.f(pd8Var2, i3, 1);
                pd8Var2.b = hallBookBean2.getBook_id();
                BookMarkInfo book_mark2 = hallBookBean2.getBook_mark();
                pd8Var2.c = book_mark2 != null ? Integer.valueOf(book_mark2.getType()) : 0;
                g gVar = p08Var.b;
                pd8Var2.d = Integer.valueOf(gVar.f2056i);
                pd8Var2.e = 1;
                pd8Var2.f = Integer.valueOf(gVar.m);
                pd8Var2.k = Integer.valueOf(gVar.j);
                pd8Var2.l = hallBookBean2.getReport();
                pd8Var2.m = xxa.a.m0() ? y02.i(hallBookBean2.getScore(), "1:") : y02.i(hallBookBean2.getRead_count(), "2:");
                List<TagBean> tag_list = hallBookBean2.getTag_list();
                if (tag_list != null) {
                    List<TagBean> list = tag_list;
                    ArrayList arrayList3 = new ArrayList(dd1.o(list, 10));
                    Iterator<T> it = list.iterator();
                    while (it.hasNext()) {
                        String tagId = ((TagBean) it.next()).getTagId();
                        if (tagId == null) {
                            tagId = "";
                        }
                        arrayList3.add(tagId);
                    }
                    arrayList = new ArrayList(arrayList3);
                } else {
                    arrayList = new ArrayList();
                }
                pd8Var2.q = arrayList;
                if (cast != null) {
                    pd8Var2.r = cast.getActor_id();
                    pd8Var2.s = cast.getActor_name();
                }
                break;
            case 2:
                RecommendBook recommendBook = (RecommendBook) obj3;
                lo8 lo8Var = (lo8) obj4;
                PlayInfo playInfo = (PlayInfo) obj2;
                LinkedHashMap linkedHashMap = (LinkedHashMap) obj;
                linkedHashMap.getClass();
                PreLoadBean preLoad = recommendBook != null ? recommendBook.getPreLoad() : null;
                no8 no8Var = lo8Var.l;
                ObservableArrayList observableArrayList = no8Var != null ? no8Var.k : null;
                int size = observableArrayList != null ? observableArrayList.size() : 0;
                int i5 = lo8Var.e;
                no8 no8Var2 = lo8Var.l;
                int iA = no8Var2 != null ? no8Var2.a(i5) : 0;
                String book_id = recommendBook != null ? recommendBook.getBook_id() : null;
                if (book_id == null) {
                    book_id = "";
                }
                linkedHashMap.put("book_id", book_id);
                String chapter_id = preLoad != null ? preLoad.getChapter_id() : null;
                if (chapter_id == null) {
                    chapter_id = "";
                }
                linkedHashMap.put("chapter_id", chapter_id);
                String video_id = preLoad != null ? preLoad.getVideo_id() : null;
                if (video_id == null) {
                    video_id = "";
                }
                linkedHashMap.put("video_id", video_id);
                String play_info = preLoad != null ? preLoad.getPlay_info() : null;
                yz0.t(linkedHashMap, "play_info", play_info != null ? play_info : "", i3, RequestParameters.POSITION);
                linkedHashMap.put("adapter_position", Integer.valueOf(lo8Var.e));
                linkedHashMap.put("mapped_position", Integer.valueOf(iA));
                linkedHashMap.put("item_count", Integer.valueOf(size));
                linkedHashMap.put("position_in_range", Boolean.valueOf(i3 >= 0 && i3 < size));
                linkedHashMap.put("position_matches_mapping", Boolean.valueOf(i3 == iA));
                linkedHashMap.put("preload_position_present", Boolean.valueOf(playInfo != null));
                IntRange intRangeJ = jg8.j(0, size);
                ArrayList arrayList4 = new ArrayList();
                e05 it2 = intRangeJ.iterator();
                while (it2.c) {
                    Object next = it2.next();
                    if (lo8Var.f3583i.g(((Number) next).intValue()) != null) {
                        arrayList4.add(next);
                    }
                }
                linkedHashMap.put("cached_item_positions", CollectionsKt.U(arrayList4, ",", null, null, null, 62));
                if (observableArrayList == null) {
                    str = "recommend_adapter_null";
                } else if (i3 < 0 || i3 >= size) {
                    str = "position_out_of_range";
                } else if (recommendBook == null) {
                    str = "recommend_book_null";
                } else if (playInfo == null) {
                    str = "preload_position_missing";
                } else {
                    str = playInfo.getPlayURL() == null ? "play_url_null" : "play_url_empty";
                }
                linkedHashMap.put("reason", str);
                linkedHashMap.put("request_context_present", Boolean.valueOf((preLoad != null ? preLoad.getRecommendRequestInfo() : null) != null));
                if (preLoad != null && (recommendRequestInfo = preLoad.getRecommendRequestInfo()) != null) {
                    linkedHashMap.put("server_time", Integer.valueOf(recommendRequestInfo.getServerTime()));
                    linkedHashMap.put("clientTraceId", recommendRequestInfo.getClientTraceId());
                    linkedHashMap.put("local_request_id", recommendRequestInfo.getLocalRequestId());
                    linkedHashMap.put("request_time_ms", Long.valueOf(recommendRequestInfo.getRequestTimeMs()));
                    linkedHashMap.put("response_time_ms", Long.valueOf(recommendRequestInfo.getResponseTimeMs()));
                    linkedHashMap.put("request_uid", Long.valueOf(recommendRequestInfo.getRequestUid()));
                    linkedHashMap.put("request_book_id", recommendRequestInfo.getRequestBookId());
                    linkedHashMap.put("request_type", Integer.valueOf(recommendRequestInfo.getRequestType()));
                    linkedHashMap.put("request_api", recommendRequestInfo.getApi());
                }
                break;
            case 3:
                SerialBeforeCompleteView serialBeforeCompleteView = (SerialBeforeCompleteView) obj3;
                PlayletEntity playletEntity = (PlayletEntity) obj2;
                boolean zBooleanValue = ((Boolean) obj).booleanValue();
                serialBeforeCompleteView.f2251h.remove((String) obj4);
                if (i3 == serialBeforeCompleteView.f2252i && serialBeforeCompleteView.isShown()) {
                    if (zBooleanValue) {
                        if (playletEntity.is_collect() != 1) {
                            playletEntity.setCollect_count(playletEntity.getCollect_count() + 1);
                        }
                        playletEntity.set_collect(1);
                        serialBeforeCompleteView.d = true;
                        if (!serialBeforeCompleteView.c()) {
                            rea.l(R.string.added_to_library);
                        } else if (!serialBeforeCompleteView.j) {
                            serialBeforeCompleteView.j = true;
                            rea.g(R.string.serial_reminder_enabled_toast);
                        }
                    }
                    serialBeforeCompleteView.h();
                }
                break;
            default:
                HallBookBean hallBookBean3 = (HallBookBean) obj3;
                SeriesSecondaryListFragment seriesSecondaryListFragment = (SeriesSecondaryListFragment) obj2;
                pd8 pd8Var3 = (pd8) obj;
                pd8Var3.a = js1.f(pd8Var3, i3, 1);
                pd8Var3.b = (String) obj4;
                BookMarkInfo book_mark3 = hallBookBean3.getBook_mark();
                pd8Var3.c = book_mark3 != null ? Integer.valueOf(book_mark3.getType()) : 0;
                pd8Var3.d = 50016;
                pd8Var3.e = 1;
                pd8Var3.f3874i = seriesSecondaryListFragment.v().f4722h;
                pd8Var3.j = Integer.valueOf(((com.newleaf.app.android.victor.hall.serieslist.b) seriesSecondaryListFragment.l()).k);
                pd8Var3.l = hallBookBean3.getReport();
                pd8Var3.m = y02.i(hallBookBean3.getScore(), "1:");
                break;
        }
        return Unit.a;
    }

    public /* synthetic */ lr7(int i2, HallBookBean hallBookBean, Object obj, Serializable serializable, int i3) {
        this.a = i3;
        this.b = i2;
        this.c = hallBookBean;
        this.d = obj;
        this.e = serializable;
    }

    public /* synthetic */ lr7(Object obj, Object obj2, int i2, BaseBean baseBean, int i3) {
        this.a = i3;
        this.c = obj;
        this.d = obj2;
        this.b = i2;
        this.e = baseBean;
    }
}
