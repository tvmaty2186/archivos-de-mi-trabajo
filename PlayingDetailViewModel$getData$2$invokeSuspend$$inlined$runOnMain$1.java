package com.newleaf.app.android.victor.hall.discover.viewmodel;

import com.alibaba.sdk.android.oss.common.RequestParameters;
import com.newleaf.app.android.victor.base.BaseResp;
import com.newleaf.app.android.victor.base.UIStatus;
import com.newleaf.app.android.victor.base.multitype.ObservableArrayList;
import com.newleaf.app.android.victor.hall.bean.RankTag;
import com.newleaf.app.android.victor.hall.bean.TagBean;
import com.newleaf.app.android.victor.interackPlayer.bean.InteractCatalogBean;
import com.newleaf.app.android.victor.interackPlayer.bean.InteractCatalogList;
import com.newleaf.app.android.victor.interackPlayer.bean.InteractEntity;
import com.newleaf.app.android.victor.interackPlayer.bean.InteractPlayletEntity;
import com.newleaf.app.android.victor.player.bean.BaseEpisodeEntity;
import com.newleaf.app.android.victor.player.bean.BookDetailSeries;
import com.newleaf.app.android.victor.player.bean.BookDetailV2Bean;
import com.newleaf.app.android.victor.player.bean.Cast;
import com.newleaf.app.android.victor.player.bean.CatalogBean;
import com.newleaf.app.android.victor.player.bean.CatalogList;
import com.newleaf.app.android.victor.player.bean.EpisodeEntity;
import com.newleaf.app.android.victor.player.bean.InteractBookDetailV2Bean;
import com.newleaf.app.android.victor.player.bean.PlayletEntity;
import com.newleaf.app.android.victor.util.SharedPUtil$SerialBookFollowGuideScene;
import defpackage.c08;
import defpackage.j2b;
import defpackage.kn4;
import defpackage.lt8;
import defpackage.m55;
import defpackage.qz7;
import defpackage.rd8;
import defpackage.sp4;
import defpackage.ws1;
import defpackage.xxa;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V", "com/newleaf/app/android/victor/util/ext/CoroutinueExtKt$runOnMain$2"}, k = 3, mv = {2, 3, 0})
@DebugMetadata(c = "com.newleaf.app.android.victor.hall.discover.viewmodel.PlayingDetailViewModel$getData$2$invokeSuspend$$inlined$runOnMain$1", f = "PlayingDetailViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
public final class PlayingDetailViewModel$getData$2$invokeSuspend$$inlined$runOnMain$1 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    final /* synthetic */ boolean $isRefresh$inlined;
    final /* synthetic */ BaseResp $resp$inlined;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ k this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PlayingDetailViewModel$getData$2$invokeSuspend$$inlined$runOnMain$1(Continuation continuation, k kVar, BaseResp baseResp, boolean z) {
        super(2, continuation);
        this.this$0 = kVar;
        this.$resp$inlined = baseResp;
        this.$isRefresh$inlined = z;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        PlayingDetailViewModel$getData$2$invokeSuspend$$inlined$runOnMain$1 playingDetailViewModel$getData$2$invokeSuspend$$inlined$runOnMain$1 = new PlayingDetailViewModel$getData$2$invokeSuspend$$inlined$runOnMain$1(continuation, this.this$0, this.$resp$inlined, this.$isRefresh$inlined);
        playingDetailViewModel$getData$2$invokeSuspend$$inlined$runOnMain$1.L$0 = obj;
        return playingDetailViewModel$getData$2$invokeSuspend$$inlined$runOnMain$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((PlayingDetailViewModel$getData$2$invokeSuspend$$inlined$runOnMain$1) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code duplicated, block: B:119:0x023c  */
    /* JADX WARN: Code duplicated, block: B:45:0x00d7  */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        List recommendBooks;
        InteractBookDetailV2Bean interactBookDetailV2Bean;
        InteractPlayletEntity retBook;
        List<InteractCatalogBean> chapter_list;
        BookDetailSeries series;
        String sort_name;
        sp4 bookDetail;
        String name;
        int i2;
        int serial_status;
        List<CatalogBean> chapter_lists;
        m55.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            j2b.h("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        kotlin.b.b(obj);
        this.this$0.v = false;
        if (this.$resp$inlined.isResponceOk()) {
            ArrayList arrayList = new ArrayList();
            if (this.$isRefresh$inlined) {
                this.this$0.j.postValue(UIStatus.STATE_HIDE_LOADING);
                T t = this.$resp$inlined.data;
                boolean z = t instanceof BookDetailV2Bean;
                if (z) {
                    BookDetailV2Bean bookDetailV2Bean = (BookDetailV2Bean) t;
                    xxa.a.B0(bookDetailV2Bean.getAd_free_status());
                    PlayletEntity retBook2 = bookDetailV2Bean.getRetBook();
                    if (retBook2 != null) {
                        sp4 sp4Var = this.this$0.l;
                        sp4Var.getClass();
                        BaseEpisodeEntity curEpisodeEntity = sp4Var.getCurEpisodeEntity();
                        if (curEpisodeEntity instanceof EpisodeEntity) {
                            retBook2.setCurEpisodeEntity((EpisodeEntity) curEpisodeEntity);
                        }
                        CatalogList chapterList = bookDetailV2Bean.getChapterList();
                        retBook2.setCatalogList((chapterList == null || (chapter_lists = chapterList.getChapter_lists()) == null) ? null : new ArrayList(chapter_lists));
                        CatalogList chapterList2 = bookDetailV2Bean.getChapterList();
                        retBook2.setEarlyAccessDescBean(chapterList2 != null ? chapterList2.getEarlyAccessDescBean() : null);
                    }
                } else if ((t instanceof InteractBookDetailV2Bean) && (retBook = (interactBookDetailV2Bean = (InteractBookDetailV2Bean) t).getRetBook()) != null) {
                    sp4 sp4Var2 = this.this$0.l;
                    sp4Var2.getClass();
                    BaseEpisodeEntity curEpisodeEntity2 = sp4Var2.getCurEpisodeEntity();
                    if (curEpisodeEntity2 instanceof InteractEntity) {
                        retBook.setCurEpisodeEntity((InteractEntity) curEpisodeEntity2);
                    }
                    InteractCatalogList chapterList3 = interactBookDetailV2Bean.getChapterList();
                    retBook.setCatalogList((chapterList3 == null || (chapter_list = chapterList3.getChapter_list()) == null) ? null : new ArrayList(chapter_list));
                }
                sp4 bookDetail2 = ((kn4) t).getBookDetail();
                if (z) {
                    BookDetailSeries series2 = ((BookDetailV2Bean) t).getSeries();
                    if (series2 != null) {
                        sort_name = series2.getSort_name();
                    } else {
                        sort_name = null;
                    }
                } else if (!(t instanceof InteractBookDetailV2Bean) || (series = ((InteractBookDetailV2Bean) t).getSeries()) == null) {
                    sort_name = null;
                } else {
                    sort_name = series.getSort_name();
                }
                arrayList.add(new qz7(bookDetail2, sort_name));
                if (z) {
                    k kVar = this.this$0;
                    BookDetailV2Bean bookDetailV2Bean2 = (BookDetailV2Bean) t;
                    BookDetailSeries series3 = bookDetailV2Bean2.getSeries();
                    String id = series3 != null ? series3.getId() : null;
                    if (id == null) {
                        id = "";
                    }
                    kVar.getClass();
                    kVar.t = id;
                    k.j(this.this$0, arrayList, bookDetailV2Bean2.getSeries(), bookDetailV2Bean2.getBook_related());
                }
                if (t instanceof InteractBookDetailV2Bean) {
                    k kVar2 = this.this$0;
                    InteractBookDetailV2Bean interactBookDetailV2Bean2 = (InteractBookDetailV2Bean) t;
                    BookDetailSeries series4 = interactBookDetailV2Bean2.getSeries();
                    String id2 = series4 != null ? series4.getId() : null;
                    if (id2 == null) {
                        id2 = "";
                    }
                    kVar2.getClass();
                    kVar2.t = id2;
                    k.j(this.this$0, arrayList, interactBookDetailV2Bean2.getSeries(), interactBookDetailV2Bean2.getBook_related());
                }
                k kVar3 = this.this$0;
                T t2 = this.$resp$inlined.data;
                t2.getClass();
                kn4 kn4Var = (kn4) t2;
                if (!kVar3.w && (bookDetail = kn4Var.getBookDetail()) != null) {
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    linkedHashMap.put("_story_id", bookDetail.getBookId());
                    BaseEpisodeEntity curEpisodeEntity3 = bookDetail.getCurEpisodeEntity();
                    if (curEpisodeEntity3 != null) {
                        linkedHashMap.put("_chap_id", curEpisodeEntity3.getChapter_id());
                        linkedHashMap.put("_chap_order_id", Integer.valueOf(curEpisodeEntity3.getSerial_number()));
                    }
                    linkedHashMap.put("_pre_page_name", kVar3.g);
                    RankTag rank_tag = bookDetail.getRank_tag();
                    if (rank_tag == null || (name = rank_tag.getName()) == null) {
                        name = "";
                    }
                    linkedHashMap.put("rec_reason_name", name);
                    RankTag rank_tag2 = bookDetail.getRank_tag();
                    linkedHashMap.put("rec_reason_period_id", Integer.valueOf(rank_tag2 != null ? rank_tag2.getRankingPeriod() : -1));
                    ArrayList arrayList2 = new ArrayList();
                    List tagList = bookDetail.getTagList();
                    if (tagList != null) {
                        Iterator it = tagList.iterator();
                        while (it.hasNext()) {
                            String tagId = ((TagBean) it.next()).getTagId();
                            if (tagId == null) {
                                tagId = "";
                            }
                            arrayList2.add(tagId);
                        }
                    }
                    linkedHashMap.put("tag_list", arrayList2);
                    ArrayList arrayList3 = new ArrayList();
                    List iCast = bookDetail.getICast();
                    if (iCast != null) {
                        Iterator it2 = iCast.iterator();
                        while (it2.hasNext()) {
                            String actor_id = ((Cast) it2.next()).getActor_id();
                            if (actor_id == null) {
                                actor_id = "";
                            }
                            arrayList3.add(actor_id);
                        }
                    }
                    linkedHashMap.put("actor_list", arrayList3);
                    linkedHashMap.put(RequestParameters.POSITION, kVar3.f2037i);
                    PlayletEntity playletEntity = bookDetail instanceof PlayletEntity ? (PlayletEntity) bookDetail : null;
                    if (playletEntity == null || !xxa.a.i0() || 1 > (serial_status = playletEntity.getSerial_status()) || serial_status >= 3) {
                        i2 = 0;
                    } else {
                        com.newleaf.app.android.victor.util.g gVar = com.newleaf.app.android.victor.util.g.a;
                        if (com.newleaf.app.android.victor.util.g.U(SharedPUtil$SerialBookFollowGuideScene.DETAIL)) {
                            i2 = 0;
                        } else {
                            i2 = 1;
                        }
                    }
                    linkedHashMap.put("ongoing_status", Integer.valueOf(playletEntity != null ? playletEntity.getSerial_status() : 0));
                    Type type = rd8.a;
                    LinkedHashMap linkedHashMapA = rd8.a(playletEntity != null ? playletEntity.getUpdate_schedule() : null);
                    if (linkedHashMapA == null) {
                        linkedHashMapA = new LinkedHashMap();
                    }
                    linkedHashMap.put("update_info", linkedHashMapA);
                    linkedHashMap.put("has_guide_bubble", Integer.valueOf(i2));
                    linkedHashMap.put("_action", "show");
                    lt8.a.I("m_custom_event", "detail_page_show", linkedHashMap);
                    kVar3.w = true;
                }
            }
            T t3 = this.$resp$inlined.data;
            if (t3 != 0 && ((kn4) t3).getRecommendBooks() != null) {
                ObservableArrayList observableArrayList = new ObservableArrayList();
                ArrayList arrayList4 = new ArrayList();
                T t4 = this.$resp$inlined.data;
                arrayList4.addAll((t4 == 0 || (recommendBooks = ((kn4) t4).getRecommendBooks()) == null) ? new ArrayList() : recommendBooks);
                int size = arrayList4.size();
                List listSubList = arrayList4;
                if (size > ((Number) this.this$0.n.getValue()).intValue() && arrayList4.size() % ((Number) this.this$0.n.getValue()).intValue() > 0) {
                    listSubList = arrayList4;
                    listSubList = arrayList4.subList(0, arrayList4.size() - (arrayList4.size() % ((Number) this.this$0.n.getValue()).intValue()));
                }
                listSubList = arrayList4;
                if (listSubList.isEmpty()) {
                    if (arrayList.isEmpty()) {
                        this.this$0.j.setValue(UIStatus.STATE_EMPTY_DATA);
                    }
                } else if (this.$isRefresh$inlined) {
                    observableArrayList.addAll(listSubList);
                    arrayList.add(new c08(observableArrayList));
                }
            }
            this.this$0.m.setNewData(arrayList);
            if (this.$isRefresh$inlined) {
                this.this$0.k.setValue(Boxing.boxBoolean(true));
            }
        } else {
            ObservableArrayList observableArrayList2 = this.this$0.m;
            if (observableArrayList2 == null || observableArrayList2.isEmpty()) {
                this.this$0.k.setValue(Boxing.boxBoolean(false));
                this.this$0.j.postValue(UIStatus.STATE_REQUEST_ERROR);
            }
        }
        return Unit.a;
    }
}
