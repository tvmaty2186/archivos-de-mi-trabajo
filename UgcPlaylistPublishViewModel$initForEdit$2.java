package com.newleaf.app.android.victor.profile.ugcPlayList;

import com.newleaf.app.android.victor.base.BaseResp;
import com.newleaf.app.android.victor.base.multitype.ObservableArrayList;
import com.newleaf.app.android.victor.hall.bean.BookMarkInfo;
import com.newleaf.app.android.victor.hall.bean.HallBookBean;
import com.newleaf.app.android.victor.hall.bean.SeriesCombineBookInfo;
import com.newleaf.app.android.victor.hall.bean.SeriesCombineInfo;
import com.newleaf.app.android.victor.hall.bean.TagBean;
import com.newleaf.app.android.victor.hall.plantgrass.PlantGrassSeriesDetailInfo;
import com.newleaf.app.android.victor.profile.ugcPlayList.bean.UgcDraftBook;
import defpackage.cqa;
import defpackage.dd1;
import defpackage.j2b;
import defpackage.m55;
import defpackage.ws1;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.b;
import kotlin.collections.EmptyList;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.ranges.IntRange;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V"}, k = 3, mv = {2, 3, 0})
@DebugMetadata(c = "com.newleaf.app.android.victor.profile.ugcPlayList.UgcPlaylistPublishViewModel$initForEdit$2", f = "UgcPlaylistPublishViewModel.kt", i = {1}, l = {128, 129}, m = "invokeSuspend", n = {"resp"}, nl = {129, 161}, s = {"L$0"}, v = 2)
final class UgcPlaylistPublishViewModel$initForEdit$2 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    final /* synthetic */ String $id;
    Object L$0;
    int label;
    final /* synthetic */ a this$0;

    /* JADX INFO: renamed from: com.newleaf.app.android.victor.profile.ugcPlayList.UgcPlaylistPublishViewModel$initForEdit$2$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V"}, k = 3, mv = {2, 3, 0})
    @DebugMetadata(c = "com.newleaf.app.android.victor.profile.ugcPlayList.UgcPlaylistPublishViewModel$initForEdit$2$1", f = "UgcPlaylistPublishViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
        final /* synthetic */ BaseResp<PlantGrassSeriesDetailInfo> $resp;
        int label;
        final /* synthetic */ a this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(BaseResp<PlantGrassSeriesDetailInfo> baseResp, a aVar, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$resp = baseResp;
            this.this$0 = aVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$resp, this.this$0, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(ws1Var, continuation)).invokeSuspend(Unit.a);
        }

        /* JADX WARN: Code duplicated, block: B:74:0x017c  */
        /* JADX WARN: Multi-variable type inference failed */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            UgcDraftBook ugcDraftBook;
            PlantGrassSeriesDetailInfo plantGrassSeriesDetailInfo;
            m55.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            b.b(obj);
            BaseResp<PlantGrassSeriesDetailInfo> baseResp = this.$resp;
            SeriesCombineInfo playList = (baseResp == null || (plantGrassSeriesDetailInfo = baseResp.data) == null) ? null : plantGrassSeriesDetailInfo.getPlayList();
            BaseResp<PlantGrassSeriesDetailInfo> baseResp2 = this.$resp;
            if (baseResp2 == null) {
                this.this$0.p.setValue(Boxing.boxInt(11));
            } else if (baseResp2.isResponceOk()) {
                PlantGrassSeriesDetailInfo plantGrassSeriesDetailInfo2 = this.$resp.data;
                if (plantGrassSeriesDetailInfo2 != null && plantGrassSeriesDetailInfo2.getStatus() == 2) {
                    this.this$0.p.setValue(Boxing.boxInt(4));
                    return Unit.a;
                }
                a aVar = this.this$0;
                if (playList != null) {
                    int i2 = 0;
                    aVar.k = playList.isCreatedByMe() == 1;
                    a aVar2 = this.this$0;
                    if (!aVar2.k) {
                        aVar2.p.setValue(Boxing.boxInt(11));
                        return Unit.a;
                    }
                    aVar2.f2295i = playList.getAuditStatus();
                    this.this$0.j = playList.getAuditRejectReason();
                    a aVar3 = this.this$0;
                    String title = playList.getTitle();
                    if (title == null) {
                        title = "";
                    }
                    aVar3.getClass();
                    aVar3.m = title;
                    a aVar4 = this.this$0;
                    String recommendation = playList.getRecommendation();
                    String str = recommendation != null ? recommendation : "";
                    String recommendation2 = playList.getRecommendation();
                    String strSubstring = str.substring(0, Math.min(recommendation2 != null ? recommendation2.length() : 0, 260));
                    aVar4.getClass();
                    aVar4.n = strSubstring;
                    ObservableArrayList observableArrayList = this.this$0.l;
                    List<SeriesCombineBookInfo> list = playList.getList();
                    if (list == null) {
                        list = EmptyList.INSTANCE;
                    }
                    ArrayList arrayList = new ArrayList();
                    for (SeriesCombineBookInfo seriesCombineBookInfo : list) {
                        IntRange intRange = cqa.a;
                        seriesCombineBookInfo.getClass();
                        String resolvedBookId = seriesCombineBookInfo.getResolvedBookId();
                        if (resolvedBookId == null) {
                            ugcDraftBook = null;
                        } else {
                            String bookPic = seriesCombineBookInfo.getBookPic();
                            String bookTitle = seriesCombineBookInfo.getBookTitle();
                            HallBookBean bookInfo = seriesCombineBookInfo.getBookInfo();
                            List<TagBean> tag_list = bookInfo != null ? bookInfo.getTag_list() : null;
                            HallBookBean bookInfo2 = seriesCombineBookInfo.getBookInfo();
                            String special_desc = bookInfo2 != null ? bookInfo2.getSpecial_desc() : null;
                            HallBookBean bookInfo3 = seriesCombineBookInfo.getBookInfo();
                            BookMarkInfo book_mark = bookInfo3 != null ? bookInfo3.getBook_mark() : null;
                            HallBookBean bookInfo4 = seriesCombineBookInfo.getBookInfo();
                            ugcDraftBook = new UgcDraftBook(resolvedBookId, bookPic, bookTitle, tag_list, special_desc, book_mark, 0, bookInfo4 != null ? bookInfo4.getChapter_count() : 0, seriesCombineBookInfo.getBookStatus(), 64, null);
                        }
                        if (ugcDraftBook != null) {
                            arrayList.add(ugcDraftBook);
                        }
                    }
                    observableArrayList.setNewData(arrayList);
                    a aVar5 = this.this$0;
                    aVar5.x = aVar5.m;
                    aVar5.y = aVar5.n;
                    ObservableArrayList observableArrayList2 = aVar5.l;
                    ArrayList arrayList2 = new ArrayList(dd1.o(observableArrayList2, 10));
                    int size = observableArrayList2.size();
                    while (i2 < size) {
                        T t = observableArrayList2.get(i2);
                        i2++;
                        arrayList2.add(((UgcDraftBook) t).getBookId());
                    }
                    aVar5.z = arrayList2;
                    this.this$0.n();
                    this.this$0.p.setValue(Boxing.boxInt(-1));
                } else {
                    aVar.p.setValue(Boxing.boxInt(11));
                }
            } else {
                this.this$0.p.setValue(Boxing.boxInt(11));
            }
            return Unit.a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UgcPlaylistPublishViewModel$initForEdit$2(String str, a aVar, Continuation<? super UgcPlaylistPublishViewModel$initForEdit$2> continuation) {
        super(2, continuation);
        this.$id = str;
        this.this$0 = aVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new UgcPlaylistPublishViewModel$initForEdit$2(this.$id, this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((UgcPlaylistPublishViewModel$initForEdit$2) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x004c, code lost:
    
        if (defpackage.ki1.S(r1, r4, r6) == r0) goto L15;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r7) {
        /*
            r6 = this;
            java.lang.Object r0 = defpackage.m55.getCOROUTINE_SUSPENDED()
            int r1 = r6.label
            r2 = 0
            r3 = 2
            r4 = 1
            if (r1 == 0) goto L21
            if (r1 == r4) goto L1d
            if (r1 != r3) goto L17
            java.lang.Object r6 = r6.L$0
            com.newleaf.app.android.victor.base.BaseResp r6 = (com.newleaf.app.android.victor.base.BaseResp) r6
            kotlin.b.b(r7)
            goto L4f
        L17:
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.j2b.h(r6)
            return r2
        L1d:
            kotlin.b.b(r7)
            goto L33
        L21:
            kotlin.b.b(r7)
            n3b r7 = defpackage.qp.c()
            java.lang.String r1 = r6.$id
            r6.label = r4
            java.lang.Object r7 = r7.D1(r1, r6)
            if (r7 != r0) goto L33
            goto L4e
        L33:
            com.newleaf.app.android.victor.base.BaseResp r7 = (com.newleaf.app.android.victor.base.BaseResp) r7
            pa2 r1 = defpackage.ow2.a
            yg4 r1 = defpackage.b46.a
            com.newleaf.app.android.victor.profile.ugcPlayList.UgcPlaylistPublishViewModel$initForEdit$2$1 r4 = new com.newleaf.app.android.victor.profile.ugcPlayList.UgcPlaylistPublishViewModel$initForEdit$2$1
            com.newleaf.app.android.victor.profile.ugcPlayList.a r5 = r6.this$0
            r4.<init>(r7, r5, r2)
            java.lang.Object r7 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r7)
            r6.L$0 = r7
            r6.label = r3
            java.lang.Object r6 = defpackage.ki1.S(r1, r4, r6)
            if (r6 != r0) goto L4f
        L4e:
            return r0
        L4f:
            kotlin.Unit r6 = kotlin.Unit.a
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.newleaf.app.android.victor.profile.ugcPlayList.UgcPlaylistPublishViewModel$initForEdit$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
