package com.newleaf.app.android.victor.player.view;

import com.aliyun.loader.MediaLoaderV2;
import com.newleaf.app.android.victor.bean.StartPlay;
import com.newleaf.app.android.victor.player.bean.CatalogBean;
import com.newleaf.app.android.victor.player.bean.EpisodeEntity;
import com.newleaf.app.android.victor.player.bean.PlayerRecommendResp;
import com.newleaf.app.android.victor.player.bean.PlayletEntity;
import com.newleaf.app.android.victor.player.bean.PlaylistRecommendBook;
import com.newleaf.app.android.victor.player.bean.PlaylistRecommendData;
import com.newleaf.app.android.victor.player.bean.RecommendBean;
import com.newleaf.app.android.victor.player.bean.RecommendBook;
import com.newleaf.app.android.victor.player.bean.RecommendData;
import com.newleaf.app.android.victor.player.bean.RecommendRequestInfo;
import defpackage.do3;
import defpackage.dv9;
import defpackage.j2b;
import defpackage.ji1;
import defpackage.m55;
import defpackage.n3b;
import defpackage.rv;
import defpackage.ws1;
import defpackage.xxa;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V"}, k = 3, mv = {2, 3, 0})
@DebugMetadata(c = "com.newleaf.app.android.victor.player.view.PlayerViewModel$getRecommendData$1", f = "PlayerViewModel.kt", i = {0, 0, 0, 0}, l = {2766}, m = "invokeSuspend", n = {"requestPlayListId", "localRequestId", "requestTimeMs", "requestUid"}, nl = {2765}, s = {"L$0", "L$1", "J$0", "J$1"}, v = 2)
final class PlayerViewModel$getRecommendData$1 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    final /* synthetic */ String $bookId;
    final /* synthetic */ int $type;
    long J$0;
    long J$1;
    Object L$0;
    Object L$1;
    int label;
    final /* synthetic */ h this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PlayerViewModel$getRecommendData$1(h hVar, String str, int i2, Continuation<? super PlayerViewModel$getRecommendData$1> continuation) {
        super(2, continuation);
        this.this$0 = hVar;
        this.$bookId = str;
        this.$type = i2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new PlayerViewModel$getRecommendData$1(this.this$0, this.$bookId, this.$type, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((PlayerViewModel$getRecommendData$1) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code duplicated, block: B:132:0x024b A[PHI: r3 r4
      0x024b: PHI (r3v16 java.lang.String) = (r3v12 java.lang.String), (r3v18 java.lang.String) binds: [B:159:0x02a4, B:130:0x0243] A[DONT_GENERATE, DONT_INLINE]
      0x024b: PHI (r4v17 java.lang.String) = (r4v9 java.lang.String), (r4v21 java.lang.String) binds: [B:159:0x02a4, B:130:0x0243] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objM0;
        String str;
        long j;
        long j2;
        String book_id;
        String book_id2;
        String chapter_id;
        String play_info;
        RecommendData finishRecommendNoStyle;
        List<RecommendBook> books;
        RecommendData middleRecommend;
        List<RecommendBook> books2;
        RecommendData finishRecommend;
        List<RecommendBook> books3;
        PlaylistRecommendData playlistRecommend;
        List<PlaylistRecommendBook> books4;
        h hVar;
        RecommendBean recommendBean;
        RecommendData exitRecommend;
        List<RecommendBook> books5;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i2 = this.label;
        if (i2 == 0) {
            kotlin.b.b(obj);
            String string = StringsKt.x0(this.this$0.S0).toString();
            String str2 = string.length() > 0 ? string : null;
            h hVar2 = this.this$0;
            int i3 = hVar2.I;
            if (i3 == 50020 && hVar2.J == null) {
                hVar2.J = Boxing.boxInt(i3);
            }
            String strD = do3.d();
            long jCurrentTimeMillis = System.currentTimeMillis();
            long jZ = xxa.a.z();
            n3b n3bVar = (n3b) ji1.n(n3b.class);
            String str3 = this.$bookId;
            h hVar3 = this.this$0;
            String str4 = hVar3.R1;
            int i4 = this.$type;
            String str5 = hVar3.T0;
            if (str5.length() <= 0) {
                str5 = null;
            }
            Integer num = this.this$0.J;
            this.L$0 = SpillingKt.nullOutSpilledVariable(str2);
            this.L$1 = strD;
            this.J$0 = jCurrentTimeMillis;
            this.J$1 = jZ;
            this.label = 1;
            objM0 = n3bVar.M0(str3, str2, str4, i4, str5, num, this);
            if (objM0 == coroutine_suspended) {
                return coroutine_suspended;
            }
            str = strD;
            j = jCurrentTimeMillis;
            j2 = jZ;
        } else {
            if (i2 != 1) {
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            long j3 = this.J$1;
            long j4 = this.J$0;
            String str6 = (String) this.L$1;
            kotlin.b.b(obj);
            j2 = j3;
            j = j4;
            str = str6;
            objM0 = obj;
        }
        PlayerRecommendResp playerRecommendResp = (PlayerRecommendResp) objM0;
        if (playerRecommendResp == null || !playerRecommendResp.isResponceOk()) {
            String str7 = this.$bookId;
            h hVar4 = this.this$0;
            String str8 = hVar4.S0;
            String str9 = hVar4.T0;
            StringBuilder sbO = dv9.o("getRecommendData fail bookId=", str7, ",playListId=", str8, ",nextBookIds=");
            sbO.append(str9);
            rv.C("PlayDate", sbO.toString());
        } else {
            long jCurrentTimeMillis2 = System.currentTimeMillis();
            String str10 = this.$bookId;
            int i5 = this.$type;
            int i6 = playerRecommendResp.server_time;
            String clientTraceId = playerRecommendResp.getClientTraceId();
            if (clientTraceId == null) {
                clientTraceId = "";
            }
            RecommendRequestInfo recommendRequestInfo = new RecommendRequestInfo(str, j, jCurrentTimeMillis2, j2, str10, i5, null, i6, clientTraceId, 64, null);
            RecommendBean recommendBean2 = (RecommendBean) playerRecommendResp.data;
            if (recommendBean2 != null && (exitRecommend = recommendBean2.getExitRecommend()) != null && (books5 = exitRecommend.getBooks()) != null) {
                Iterator<T> it = books5.iterator();
                while (it.hasNext()) {
                    ((RecommendBook) it.next()).getPreLoad().setRecommendRequestInfo(recommendRequestInfo);
                }
            }
            int i7 = this.$type;
            if (i7 == 0 || (recommendBean = (hVar = this.this$0).G0) == null) {
                this.this$0.G0 = (RecommendBean) playerRecommendResp.data;
            } else if (i7 == 1) {
                RecommendBean recommendBean3 = (RecommendBean) playerRecommendResp.data;
                PlaylistRecommendData playlistRecommend2 = recommendBean3 != null ? recommendBean3.getPlaylistRecommend() : null;
                RecommendBean recommendBean4 = (RecommendBean) playerRecommendResp.data;
                hVar.G0 = RecommendBean.copy$default(recommendBean, playlistRecommend2, recommendBean4 != null ? recommendBean4.getExitRecommend() : null, null, null, null, null, 60, null);
            } else if (i7 == 2) {
                RecommendBean recommendBean5 = (RecommendBean) playerRecommendResp.data;
                PlaylistRecommendData playlistRecommend3 = recommendBean5 != null ? recommendBean5.getPlaylistRecommend() : null;
                RecommendBean recommendBean6 = (RecommendBean) playerRecommendResp.data;
                RecommendData middleRecommend2 = recommendBean6 != null ? recommendBean6.getMiddleRecommend() : null;
                RecommendBean recommendBean7 = (RecommendBean) playerRecommendResp.data;
                hVar.G0 = RecommendBean.copy$default(recommendBean, playlistRecommend3, null, recommendBean7 != null ? recommendBean7.getFinishRecommend() : null, middleRecommend2, null, null, 50, null);
            }
            h hVar5 = this.this$0;
            hVar5.L0 = false;
            EpisodeEntity episodeEntity = hVar5.F;
            String chapter_id2 = episodeEntity != null ? episodeEntity.getChapter_id() : null;
            CatalogBean catalogBean = (CatalogBean) CollectionsKt.W(CollectionsKt.q0(hVar5.t));
            if (Intrinsics.b(chapter_id2, catalogBean != null ? catalogBean.getChapter_id() : null)) {
                PlayletEntity playletEntity = hVar5.E;
                if (playletEntity == null || (book_id = playletEntity.getBook_id()) == null) {
                    EpisodeEntity episodeEntity2 = hVar5.F;
                    book_id = episodeEntity2 != null ? episodeEntity2.getBook_id() : null;
                }
                RecommendBean recommendBean8 = hVar5.G0;
                PlaylistRecommendBook playlistRecommendBook = (recommendBean8 == null || (playlistRecommend = recommendBean8.getPlaylistRecommend()) == null || (books4 = playlistRecommend.getBooks()) == null) ? null : (PlaylistRecommendBook) CollectionsKt.firstOrNull(books4);
                RecommendBean recommendBean9 = hVar5.G0;
                RecommendBook recommendBook = (recommendBean9 == null || (finishRecommend = recommendBean9.getFinishRecommend()) == null || (books3 = finishRecommend.getBooks()) == null) ? null : (RecommendBook) CollectionsKt.firstOrNull(books3);
                RecommendBean recommendBean10 = hVar5.G0;
                RecommendBook recommendBook2 = (recommendBean10 == null || (middleRecommend = recommendBean10.getMiddleRecommend()) == null || (books2 = middleRecommend.getBooks()) == null) ? null : (RecommendBook) CollectionsKt.firstOrNull(books2);
                RecommendBean recommendBean11 = hVar5.G0;
                RecommendBook recommendBook3 = (recommendBean11 == null || (finishRecommendNoStyle = recommendBean11.getFinishRecommendNoStyle()) == null || (books = finishRecommendNoStyle.getBooks()) == null) ? null : (RecommendBook) CollectionsKt.firstOrNull(books);
                if (playlistRecommendBook != null) {
                    book_id2 = playlistRecommendBook.getBook_id();
                    StartPlay start_play = playlistRecommendBook.getStart_play();
                    chapter_id = start_play != null ? start_play.getChapter_id() : null;
                    StartPlay start_play2 = playlistRecommendBook.getStart_play();
                    if (start_play2 != null) {
                        play_info = start_play2.getPlay_info();
                    } else {
                        play_info = null;
                    }
                    if (book_id2.length() != 0 && !book_id2.equals(book_id) && play_info != null && play_info.length() != 0 && (!Intrinsics.b(hVar5.d2, book_id2) || !Intrinsics.b(hVar5.e2, chapter_id))) {
                        MediaLoaderV2 mediaLoaderV2 = com.newleaf.app.android.victor.player.realPlayer.a.a;
                        com.newleaf.app.android.victor.player.realPlayer.a.c(book_id2, play_info);
                        hVar5.d2 = book_id2;
                        hVar5.e2 = chapter_id;
                    }
                } else {
                    if (recommendBook != null) {
                        String book_id3 = recommendBook.getBook_id();
                        StartPlay start_play3 = recommendBook.getStart_play();
                        chapter_id = start_play3 != null ? start_play3.getChapter_id() : null;
                        StartPlay start_play4 = recommendBook.getStart_play();
                        play_info = start_play4 != null ? start_play4.getPlay_info() : null;
                        book_id2 = book_id3;
                    } else if (recommendBook2 != null) {
                        book_id2 = recommendBook2.getBook_id();
                        StartPlay start_play5 = recommendBook2.getStart_play();
                        String chapter_id3 = start_play5 != null ? start_play5.getChapter_id() : null;
                        StartPlay start_play6 = recommendBook2.getStart_play();
                        play_info = start_play6 != null ? start_play6.getPlay_info() : null;
                        chapter_id = chapter_id3;
                    } else if (recommendBook3 != null) {
                        book_id2 = recommendBook3.getBook_id();
                        StartPlay start_play7 = recommendBook3.getStart_play();
                        chapter_id = start_play7 != null ? start_play7.getChapter_id() : null;
                        StartPlay start_play8 = recommendBook3.getStart_play();
                        if (start_play8 != null) {
                            play_info = start_play8.getPlay_info();
                        } else {
                            play_info = null;
                        }
                    }
                    if (book_id2.length() != 0) {
                        MediaLoaderV2 mediaLoaderV3 = com.newleaf.app.android.victor.player.realPlayer.a.a;
                        com.newleaf.app.android.victor.player.realPlayer.a.c(book_id2, play_info);
                        hVar5.d2 = book_id2;
                        hVar5.e2 = chapter_id;
                    }
                }
            }
        }
        return Unit.a;
    }
}
