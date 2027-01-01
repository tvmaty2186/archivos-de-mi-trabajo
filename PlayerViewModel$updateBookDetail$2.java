package com.newleaf.app.android.victor.player.view;

import com.newleaf.app.android.victor.base.BaseResp;
import com.newleaf.app.android.victor.player.bean.AdChapterFreeConfig;
import com.newleaf.app.android.victor.player.bean.BookDetailRelatedBooks;
import com.newleaf.app.android.victor.player.bean.BookDetailSeries;
import com.newleaf.app.android.victor.player.bean.BookDetailV2Bean;
import com.newleaf.app.android.victor.player.bean.InsertAdStrategyList;
import com.newleaf.app.android.victor.player.bean.PlayerPlaylistInfo;
import com.newleaf.app.android.victor.player.bean.PlayletEntity;
import com.newleaf.app.android.victor.player.statistics.StatisticsBean;
import defpackage.b46;
import defpackage.gi;
import defpackage.j2b;
import defpackage.ki;
import defpackage.ki1;
import defpackage.m55;
import defpackage.mr6;
import defpackage.n3b;
import defpackage.ow2;
import defpackage.pa2;
import defpackage.ws1;
import defpackage.xxa;
import defpackage.yg4;
import defpackage.zy5;
import io.bidmachine.protobuf.EventTypeExtended;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V"}, k = 3, mv = {2, 3, 0})
@DebugMetadata(c = "com.newleaf.app.android.victor.player.view.PlayerViewModel$updateBookDetail$2", f = "PlayerViewModel.kt", i = {0, 0, 1, 1, 1, 2, 2, 2, 3, 3, 3, 4, 4, 4, 5, 5, 5, 5}, l = {EventTypeExtended.EVENT_TYPE_EXTENDED_COLLAPSE_VALUE, EventTypeExtended.EVENT_TYPE_EXTENDED_MRAID_LOADED_VALUE, 620, 621, 625, 626}, m = "invokeSuspend", n = {"bookId", "playlistSource", "bookId", "playlistSource", "respBean", "bookId", "playlistSource", "respBean", "bookId", "playlistSource", "respBean", "bookId", "playlistSource", "respBean", "bookId", "playlistSource", "respBean", "algorithmCache"}, nl = {EventTypeExtended.EVENT_TYPE_EXTENDED_ACCEPT_INVITATION_VALUE, 620, 621, 622, 626, 641}, s = {"L$0", "L$1", "L$0", "L$1", "L$2", "L$0", "L$1", "L$2", "L$0", "L$1", "L$2", "L$0", "L$1", "L$2", "L$0", "L$1", "L$2", "L$3"}, v = 2)
final class PlayerViewModel$updateBookDetail$2 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    final /* synthetic */ int $generation;
    final /* synthetic */ long $statisticsRequestedAt;
    final /* synthetic */ String $statisticsUserId;
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    int label;
    final /* synthetic */ h this$0;

    /* JADX INFO: renamed from: com.newleaf.app.android.victor.player.view.PlayerViewModel$updateBookDetail$2$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V"}, k = 3, mv = {2, 3, 0})
    @DebugMetadata(c = "com.newleaf.app.android.victor.player.view.PlayerViewModel$updateBookDetail$2$1", f = "PlayerViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
        final /* synthetic */ gi $algorithmCache;
        final /* synthetic */ String $bookId;
        final /* synthetic */ int $generation;
        final /* synthetic */ BaseResp<BookDetailV2Bean> $respBean;
        final /* synthetic */ String $statisticsUserId;
        int label;
        final /* synthetic */ h this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(h hVar, int i2, String str, String str2, BaseResp<BookDetailV2Bean> baseResp, gi giVar, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.this$0 = hVar;
            this.$generation = i2;
            this.$bookId = str;
            this.$statisticsUserId = str2;
            this.$respBean = baseResp;
            this.$algorithmCache = giVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.this$0, this.$generation, this.$bookId, this.$statisticsUserId, this.$respBean, this.$algorithmCache, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(ws1Var, continuation)).invokeSuspend(Unit.a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            m55.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            kotlin.b.b(obj);
            h hVar = this.this$0;
            int i2 = this.$generation;
            String str = this.$bookId;
            mr6 mr6Var = h.h2;
            if (hVar.a0(i2, "updateDetail_apply", str) || !Intrinsics.b(this.$statisticsUserId, xxa.a.A())) {
                return Unit.a;
            }
            if (this.$respBean.isResponceOk()) {
                ki kiVarE = this.this$0.W().e();
                String str2 = this.$bookId;
                BookDetailV2Bean bookDetailV2Bean = this.$respBean.data;
                InsertAdStrategyList insert_ad_strategy_list = bookDetailV2Bean != null ? bookDetailV2Bean.getInsert_ad_strategy_list() : null;
                BookDetailV2Bean bookDetailV2Bean2 = this.$respBean.data;
                kiVarE.k(str2, insert_ad_strategy_list, bookDetailV2Bean2 != null ? bookDetailV2Bean2.getAd_strategy_report_info() : null, this.$algorithmCache);
            }
            h hVar2 = this.this$0;
            BookDetailV2Bean bookDetailV2Bean3 = this.$respBean.data;
            AdChapterFreeConfig ad_vip = bookDetailV2Bean3 != null ? bookDetailV2Bean3.getAd_vip() : null;
            BookDetailV2Bean bookDetailV2Bean4 = this.$respBean.data;
            hVar2.F0(ad_vip, bookDetailV2Bean4 != null ? bookDetailV2Bean4.getAdChapterFreeConfig() : null);
            return Unit.a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PlayerViewModel$updateBookDetail$2(h hVar, int i2, String str, long j, Continuation<? super PlayerViewModel$updateBookDetail$2> continuation) {
        super(2, continuation);
        this.this$0 = hVar;
        this.$generation = i2;
        this.$statisticsUserId = str;
        this.$statisticsRequestedAt = j;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new PlayerViewModel$updateBookDetail$2(this.this$0, this.$generation, this.$statisticsUserId, this.$statisticsRequestedAt, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((PlayerViewModel$updateBookDetail$2) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0257 A[Catch: Exception -> 0x026c, TryCatch #0 {Exception -> 0x026c, blocks: (B:7:0x0023, B:98:0x0251, B:100:0x0257, B:102:0x025d, B:10:0x0034, B:94:0x021f, B:14:0x0049, B:86:0x01e6, B:88:0x01ee, B:89:0x01f2, B:91:0x01fe, B:17:0x005a, B:75:0x019e, B:77:0x01a8, B:79:0x01b1, B:82:0x01df, B:20:0x006b, B:64:0x0157, B:66:0x015f, B:68:0x0168, B:71:0x0197, B:23:0x0079, B:42:0x00ce, B:44:0x00de, B:47:0x00ee, B:49:0x0103, B:51:0x0109, B:53:0x010f, B:55:0x0115, B:57:0x011e, B:60:0x014e, B:103:0x0266, B:26:0x0084, B:28:0x0093, B:31:0x009b, B:38:0x00b7, B:34:0x00b0, B:105:0x0269), top: B:110:0x000a }] */
    /* JADX WARN: Code duplicated, block: B:12:0x0039 A[PHI: r0 r1 r2 r3
      0x0039: PHI (r0v26 com.newleaf.app.android.victor.base.BaseResp) = (r0v22 com.newleaf.app.android.victor.base.BaseResp), (r0v32 com.newleaf.app.android.victor.base.BaseResp) binds: [B:92:0x021c, B:11:0x0037] A[DONT_GENERATE, DONT_INLINE]
      0x0039: PHI (r1v29 java.lang.String) = (r1v25 java.lang.String), (r1v34 java.lang.String) binds: [B:92:0x021c, B:11:0x0037] A[DONT_GENERATE, DONT_INLINE]
      0x0039: PHI (r2v32 java.lang.String) = (r2v28 java.lang.String), (r2v35 java.lang.String) binds: [B:92:0x021c, B:11:0x0037] A[DONT_GENERATE, DONT_INLINE]
      0x0039: PHI (r3v32 java.lang.Object) = (r3v29 java.lang.Object), (r3v33 java.lang.Object) binds: [B:92:0x021c, B:11:0x0037] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:49:0x0103 A[Catch: Exception -> 0x026c, TryCatch #0 {Exception -> 0x026c, blocks: (B:7:0x0023, B:98:0x0251, B:100:0x0257, B:102:0x025d, B:10:0x0034, B:94:0x021f, B:14:0x0049, B:86:0x01e6, B:88:0x01ee, B:89:0x01f2, B:91:0x01fe, B:17:0x005a, B:75:0x019e, B:77:0x01a8, B:79:0x01b1, B:82:0x01df, B:20:0x006b, B:64:0x0157, B:66:0x015f, B:68:0x0168, B:71:0x0197, B:23:0x0079, B:42:0x00ce, B:44:0x00de, B:47:0x00ee, B:49:0x0103, B:51:0x0109, B:53:0x010f, B:55:0x0115, B:57:0x011e, B:60:0x014e, B:103:0x0266, B:26:0x0084, B:28:0x0093, B:31:0x009b, B:38:0x00b7, B:34:0x00b0, B:105:0x0269), top: B:110:0x000a }] */
    /* JADX WARN: Code duplicated, block: B:50:0x0108  */
    /* JADX WARN: Code duplicated, block: B:53:0x010f A[Catch: Exception -> 0x026c, TryCatch #0 {Exception -> 0x026c, blocks: (B:7:0x0023, B:98:0x0251, B:100:0x0257, B:102:0x025d, B:10:0x0034, B:94:0x021f, B:14:0x0049, B:86:0x01e6, B:88:0x01ee, B:89:0x01f2, B:91:0x01fe, B:17:0x005a, B:75:0x019e, B:77:0x01a8, B:79:0x01b1, B:82:0x01df, B:20:0x006b, B:64:0x0157, B:66:0x015f, B:68:0x0168, B:71:0x0197, B:23:0x0079, B:42:0x00ce, B:44:0x00de, B:47:0x00ee, B:49:0x0103, B:51:0x0109, B:53:0x010f, B:55:0x0115, B:57:0x011e, B:60:0x014e, B:103:0x0266, B:26:0x0084, B:28:0x0093, B:31:0x009b, B:38:0x00b7, B:34:0x00b0, B:105:0x0269), top: B:110:0x000a }] */
    /* JADX WARN: Code duplicated, block: B:54:0x0114  */
    /* JADX WARN: Code duplicated, block: B:57:0x011e A[Catch: Exception -> 0x026c, TryCatch #0 {Exception -> 0x026c, blocks: (B:7:0x0023, B:98:0x0251, B:100:0x0257, B:102:0x025d, B:10:0x0034, B:94:0x021f, B:14:0x0049, B:86:0x01e6, B:88:0x01ee, B:89:0x01f2, B:91:0x01fe, B:17:0x005a, B:75:0x019e, B:77:0x01a8, B:79:0x01b1, B:82:0x01df, B:20:0x006b, B:64:0x0157, B:66:0x015f, B:68:0x0168, B:71:0x0197, B:23:0x0079, B:42:0x00ce, B:44:0x00de, B:47:0x00ee, B:49:0x0103, B:51:0x0109, B:53:0x010f, B:55:0x0115, B:57:0x011e, B:60:0x014e, B:103:0x0266, B:26:0x0084, B:28:0x0093, B:31:0x009b, B:38:0x00b7, B:34:0x00b0, B:105:0x0269), top: B:110:0x000a }] */
    /* JADX WARN: Code duplicated, block: B:59:0x014d  */
    /* JADX WARN: Code duplicated, block: B:60:0x014e A[Catch: Exception -> 0x026c, TryCatch #0 {Exception -> 0x026c, blocks: (B:7:0x0023, B:98:0x0251, B:100:0x0257, B:102:0x025d, B:10:0x0034, B:94:0x021f, B:14:0x0049, B:86:0x01e6, B:88:0x01ee, B:89:0x01f2, B:91:0x01fe, B:17:0x005a, B:75:0x019e, B:77:0x01a8, B:79:0x01b1, B:82:0x01df, B:20:0x006b, B:64:0x0157, B:66:0x015f, B:68:0x0168, B:71:0x0197, B:23:0x0079, B:42:0x00ce, B:44:0x00de, B:47:0x00ee, B:49:0x0103, B:51:0x0109, B:53:0x010f, B:55:0x0115, B:57:0x011e, B:60:0x014e, B:103:0x0266, B:26:0x0084, B:28:0x0093, B:31:0x009b, B:38:0x00b7, B:34:0x00b0, B:105:0x0269), top: B:110:0x000a }] */
    /* JADX WARN: Code duplicated, block: B:62:0x0152  */
    /* JADX WARN: Code duplicated, block: B:63:0x0154  */
    /* JADX WARN: Code duplicated, block: B:66:0x015f A[Catch: Exception -> 0x026c, TryCatch #0 {Exception -> 0x026c, blocks: (B:7:0x0023, B:98:0x0251, B:100:0x0257, B:102:0x025d, B:10:0x0034, B:94:0x021f, B:14:0x0049, B:86:0x01e6, B:88:0x01ee, B:89:0x01f2, B:91:0x01fe, B:17:0x005a, B:75:0x019e, B:77:0x01a8, B:79:0x01b1, B:82:0x01df, B:20:0x006b, B:64:0x0157, B:66:0x015f, B:68:0x0168, B:71:0x0197, B:23:0x0079, B:42:0x00ce, B:44:0x00de, B:47:0x00ee, B:49:0x0103, B:51:0x0109, B:53:0x010f, B:55:0x0115, B:57:0x011e, B:60:0x014e, B:103:0x0266, B:26:0x0084, B:28:0x0093, B:31:0x009b, B:38:0x00b7, B:34:0x00b0, B:105:0x0269), top: B:110:0x000a }] */
    /* JADX WARN: Code duplicated, block: B:67:0x0166  */
    /* JADX WARN: Code duplicated, block: B:70:0x0196  */
    /* JADX WARN: Code duplicated, block: B:71:0x0197 A[Catch: Exception -> 0x026c, TryCatch #0 {Exception -> 0x026c, blocks: (B:7:0x0023, B:98:0x0251, B:100:0x0257, B:102:0x025d, B:10:0x0034, B:94:0x021f, B:14:0x0049, B:86:0x01e6, B:88:0x01ee, B:89:0x01f2, B:91:0x01fe, B:17:0x005a, B:75:0x019e, B:77:0x01a8, B:79:0x01b1, B:82:0x01df, B:20:0x006b, B:64:0x0157, B:66:0x015f, B:68:0x0168, B:71:0x0197, B:23:0x0079, B:42:0x00ce, B:44:0x00de, B:47:0x00ee, B:49:0x0103, B:51:0x0109, B:53:0x010f, B:55:0x0115, B:57:0x011e, B:60:0x014e, B:103:0x0266, B:26:0x0084, B:28:0x0093, B:31:0x009b, B:38:0x00b7, B:34:0x00b0, B:105:0x0269), top: B:110:0x000a }] */
    /* JADX WARN: Code duplicated, block: B:73:0x019b  */
    /* JADX WARN: Code duplicated, block: B:74:0x019d  */
    /* JADX WARN: Code duplicated, block: B:77:0x01a8 A[Catch: Exception -> 0x026c, TryCatch #0 {Exception -> 0x026c, blocks: (B:7:0x0023, B:98:0x0251, B:100:0x0257, B:102:0x025d, B:10:0x0034, B:94:0x021f, B:14:0x0049, B:86:0x01e6, B:88:0x01ee, B:89:0x01f2, B:91:0x01fe, B:17:0x005a, B:75:0x019e, B:77:0x01a8, B:79:0x01b1, B:82:0x01df, B:20:0x006b, B:64:0x0157, B:66:0x015f, B:68:0x0168, B:71:0x0197, B:23:0x0079, B:42:0x00ce, B:44:0x00de, B:47:0x00ee, B:49:0x0103, B:51:0x0109, B:53:0x010f, B:55:0x0115, B:57:0x011e, B:60:0x014e, B:103:0x0266, B:26:0x0084, B:28:0x0093, B:31:0x009b, B:38:0x00b7, B:34:0x00b0, B:105:0x0269), top: B:110:0x000a }] */
    /* JADX WARN: Code duplicated, block: B:78:0x01af  */
    /* JADX WARN: Code duplicated, block: B:81:0x01de  */
    /* JADX WARN: Code duplicated, block: B:82:0x01df A[Catch: Exception -> 0x026c, TryCatch #0 {Exception -> 0x026c, blocks: (B:7:0x0023, B:98:0x0251, B:100:0x0257, B:102:0x025d, B:10:0x0034, B:94:0x021f, B:14:0x0049, B:86:0x01e6, B:88:0x01ee, B:89:0x01f2, B:91:0x01fe, B:17:0x005a, B:75:0x019e, B:77:0x01a8, B:79:0x01b1, B:82:0x01df, B:20:0x006b, B:64:0x0157, B:66:0x015f, B:68:0x0168, B:71:0x0197, B:23:0x0079, B:42:0x00ce, B:44:0x00de, B:47:0x00ee, B:49:0x0103, B:51:0x0109, B:53:0x010f, B:55:0x0115, B:57:0x011e, B:60:0x014e, B:103:0x0266, B:26:0x0084, B:28:0x0093, B:31:0x009b, B:38:0x00b7, B:34:0x00b0, B:105:0x0269), top: B:110:0x000a }] */
    /* JADX WARN: Code duplicated, block: B:84:0x01e3  */
    /* JADX WARN: Code duplicated, block: B:85:0x01e4  */
    /* JADX WARN: Code duplicated, block: B:88:0x01ee A[Catch: Exception -> 0x026c, TryCatch #0 {Exception -> 0x026c, blocks: (B:7:0x0023, B:98:0x0251, B:100:0x0257, B:102:0x025d, B:10:0x0034, B:94:0x021f, B:14:0x0049, B:86:0x01e6, B:88:0x01ee, B:89:0x01f2, B:91:0x01fe, B:17:0x005a, B:75:0x019e, B:77:0x01a8, B:79:0x01b1, B:82:0x01df, B:20:0x006b, B:64:0x0157, B:66:0x015f, B:68:0x0168, B:71:0x0197, B:23:0x0079, B:42:0x00ce, B:44:0x00de, B:47:0x00ee, B:49:0x0103, B:51:0x0109, B:53:0x010f, B:55:0x0115, B:57:0x011e, B:60:0x014e, B:103:0x0266, B:26:0x0084, B:28:0x0093, B:31:0x009b, B:38:0x00b7, B:34:0x00b0, B:105:0x0269), top: B:110:0x000a }] */
    /* JADX WARN: Code duplicated, block: B:90:0x01fd  */
    /* JADX WARN: Code duplicated, block: B:93:0x021e  */
    /* JADX WARN: Code duplicated, block: B:97:0x0250  */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        String book_id;
        int i2;
        Object objY;
        String str;
        String str2;
        BaseResp baseResp;
        h hVar;
        int i3;
        BookDetailV2Bean bookDetailV2Bean;
        BookDetailSeries series;
        BookDetailV2Bean bookDetailV2Bean2;
        List<BookDetailRelatedBooks> book_related;
        String str3;
        Object objS;
        String str4;
        String str5;
        BookDetailV2Bean bookDetailV2Bean3;
        PlayerPlaylistInfo playlistInfo;
        Object objS2;
        BookDetailV2Bean bookDetailV2Bean4;
        StatisticsBean playStatistics;
        String str6;
        Object objS3;
        Object objG;
        BaseResp baseResp2;
        yg4 yg4Var;
        AnonymousClass1 anonymousClass1;
        BaseResp baseResp3;
        BookDetailV2Bean bookDetailV2Bean5;
        Integer deeplinkOpt395;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        try {
            switch (this.label) {
                case 0:
                    kotlin.b.b(obj);
                    zy5.a.f("PlayDate", "updateBookDetailV2 start");
                    PlayletEntity playletEntity = this.this$0.E;
                    if (playletEntity != null && (book_id = playletEntity.getBook_id()) != null) {
                        String strO = h.o(this.this$0);
                        n3b n3bVarN = h.n(this.this$0);
                        h hVar2 = this.this$0;
                        if (hVar2.Q) {
                            i2 = 2;
                        } else {
                            i2 = hVar2.P ? 1 : 0;
                        }
                        String strM = h.m(hVar2, book_id);
                        this.L$0 = book_id;
                        this.L$1 = strO;
                        this.label = 1;
                        objY = n3bVarN.Y(book_id, i2, 0, strO, strM, this);
                        if (objY != coroutine_suspended) {
                            str = book_id;
                            str2 = strO;
                            baseResp = (BaseResp) objY;
                            hVar = this.this$0;
                            i3 = this.$generation;
                            mr6 mr6Var = h.h2;
                            if (!hVar.a0(i3, "updateDetail_response", str) && Intrinsics.b(this.$statisticsUserId, xxa.a.A())) {
                                h.j(this.this$0, ((BookDetailV2Bean) baseResp.data).getRetBook());
                                h hVar3 = this.this$0;
                                bookDetailV2Bean = (BookDetailV2Bean) baseResp.data;
                                if (bookDetailV2Bean != null) {
                                    series = bookDetailV2Bean.getSeries();
                                } else {
                                    series = null;
                                }
                                bookDetailV2Bean2 = (BookDetailV2Bean) baseResp.data;
                                if (bookDetailV2Bean2 != null) {
                                    book_related = bookDetailV2Bean2.getBook_related();
                                } else {
                                    book_related = null;
                                }
                                h.t(hVar3, series, book_related);
                                if (baseResp.isResponceOk()) {
                                    h hVar4 = this.this$0;
                                    BookDetailV2Bean bookDetailV2Bean6 = (BookDetailV2Bean) baseResp.data;
                                    int i4 = this.$generation;
                                    String str7 = this.$statisticsUserId;
                                    long j = this.$statisticsRequestedAt;
                                    this.L$0 = str;
                                    this.L$1 = str2;
                                    this.L$2 = baseResp;
                                    this.label = 2;
                                    hVar4.getClass();
                                    pa2 pa2Var = ow2.a;
                                    objS = ki1.S(b46.a, new PlayerViewModel$publishRstvPlayerEntry$$inlined$runOnMain$1(null, i4, hVar4, str7, str, j, bookDetailV2Bean6), this);
                                    if (objS == m55.getCOROUTINE_SUSPENDED()) {
                                        objS = Unit.a;
                                    }
                                    if (objS == coroutine_suspended) {
                                        str4 = str;
                                        str5 = str2;
                                        h hVar5 = this.this$0;
                                        bookDetailV2Bean3 = (BookDetailV2Bean) baseResp.data;
                                        if (bookDetailV2Bean3 != null) {
                                            playlistInfo = bookDetailV2Bean3.getPlaylistInfo();
                                        } else {
                                            playlistInfo = null;
                                        }
                                        int i5 = this.$generation;
                                        String str8 = this.$statisticsUserId;
                                        long j2 = this.$statisticsRequestedAt;
                                        this.L$0 = str4;
                                        this.L$1 = SpillingKt.nullOutSpilledVariable(str5);
                                        this.L$2 = baseResp;
                                        this.label = 3;
                                        mr6 mr6Var2 = h.h2;
                                        hVar5.getClass();
                                        pa2 pa2Var2 = ow2.a;
                                        objS2 = ki1.S(b46.a, new PlayerViewModel$publishPlayerPlaylist$$inlined$runOnMain$1(null, i5, hVar5, str8, str5, j2, playlistInfo), this);
                                        if (objS2 != m55.getCOROUTINE_SUSPENDED()) {
                                            objS2 = Unit.a;
                                        }
                                        if (objS2 != coroutine_suspended) {
                                            str2 = str5;
                                            h hVar6 = this.this$0;
                                            String str9 = this.$statisticsUserId;
                                            bookDetailV2Bean4 = (BookDetailV2Bean) baseResp.data;
                                            if (bookDetailV2Bean4 != null) {
                                                playStatistics = bookDetailV2Bean4.getPlayStatistics();
                                            } else {
                                                playStatistics = null;
                                            }
                                            long j3 = this.$statisticsRequestedAt;
                                            int i6 = this.$generation;
                                            this.L$0 = str4;
                                            this.L$1 = SpillingKt.nullOutSpilledVariable(str2);
                                            this.L$2 = baseResp;
                                            this.label = 4;
                                            mr6 mr6Var3 = h.h2;
                                            hVar6.getClass();
                                            pa2 pa2Var3 = ow2.a;
                                            str6 = str4;
                                            objS3 = ki1.S(b46.a, new PlayerViewModel$publishPlayStatisticsDetail$$inlined$runOnMain$1(null, i6, hVar6, str9, j3, playStatistics, str6), this);
                                            if (objS3 == m55.getCOROUTINE_SUSPENDED()) {
                                                objS3 = Unit.a;
                                            }
                                            if (objS3 == coroutine_suspended) {
                                                str3 = str6;
                                                com.newleaf.app.android.victor.manager.l lVar = xxa.a;
                                                BookDetailV2Bean bookDetailV2Bean7 = (BookDetailV2Bean) baseResp.data;
                                                lVar.B0(bookDetailV2Bean7 != null ? bookDetailV2Bean7.getAd_free_status() : null);
                                                h hVar7 = this.this$0;
                                                mr6 mr6Var4 = h.h2;
                                                hVar7.E0(str3);
                                                ki kiVarE = this.this$0.W().e();
                                                this.L$0 = str3;
                                                this.L$1 = SpillingKt.nullOutSpilledVariable(str2);
                                                this.L$2 = baseResp;
                                                this.label = 5;
                                                kiVarE.getClass();
                                                objG = ki.g(str3, this);
                                                if (objG != coroutine_suspended) {
                                                    baseResp2 = baseResp;
                                                    String str10 = str3;
                                                    gi giVar = (gi) objG;
                                                    pa2 pa2Var4 = ow2.a;
                                                    yg4Var = b46.a;
                                                    anonymousClass1 = new AnonymousClass1(this.this$0, this.$generation, str10, this.$statisticsUserId, baseResp2, giVar, null);
                                                    this.L$0 = SpillingKt.nullOutSpilledVariable(str10);
                                                    this.L$1 = SpillingKt.nullOutSpilledVariable(str2);
                                                    this.L$2 = baseResp2;
                                                    this.L$3 = SpillingKt.nullOutSpilledVariable(giVar);
                                                    this.label = 6;
                                                    if (ki1.S(yg4Var, anonymousClass1, this) != coroutine_suspended) {
                                                        baseResp3 = baseResp2;
                                                        bookDetailV2Bean5 = (BookDetailV2Bean) baseResp3.data;
                                                        if (bookDetailV2Bean5 != null && (deeplinkOpt395 = bookDetailV2Bean5.getDeeplinkOpt395()) != null) {
                                                            this.this$0.T = deeplinkOpt395.intValue();
                                                        }
                                                        return Unit.a;
                                                    }
                                                }
                                            }
                                        }
                                    }
                                } else {
                                    str3 = str;
                                    ki kiVarE2 = this.this$0.W().e();
                                    this.L$0 = str3;
                                    this.L$1 = SpillingKt.nullOutSpilledVariable(str2);
                                    this.L$2 = baseResp;
                                    this.label = 5;
                                    kiVarE2.getClass();
                                    objG = ki.g(str3, this);
                                    if (objG != coroutine_suspended) {
                                        baseResp2 = baseResp;
                                        String str11 = str3;
                                        gi giVar2 = (gi) objG;
                                        pa2 pa2Var5 = ow2.a;
                                        yg4Var = b46.a;
                                        anonymousClass1 = new AnonymousClass1(this.this$0, this.$generation, str11, this.$statisticsUserId, baseResp2, giVar2, null);
                                        this.L$0 = SpillingKt.nullOutSpilledVariable(str11);
                                        this.L$1 = SpillingKt.nullOutSpilledVariable(str2);
                                        this.L$2 = baseResp2;
                                        this.L$3 = SpillingKt.nullOutSpilledVariable(giVar2);
                                        this.label = 6;
                                        if (ki1.S(yg4Var, anonymousClass1, this) != coroutine_suspended) {
                                            baseResp3 = baseResp2;
                                            bookDetailV2Bean5 = (BookDetailV2Bean) baseResp3.data;
                                            if (bookDetailV2Bean5 != null) {
                                                this.this$0.T = deeplinkOpt395.intValue();
                                            }
                                            return Unit.a;
                                        }
                                    }
                                }
                            }
                            return Unit.a;
                        }
                        return coroutine_suspended;
                    }
                    return Unit.a;
                case 1:
                    String str12 = (String) this.L$1;
                    String str13 = (String) this.L$0;
                    kotlin.b.b(obj);
                    str = str13;
                    str2 = str12;
                    objY = obj;
                    baseResp = (BaseResp) objY;
                    hVar = this.this$0;
                    i3 = this.$generation;
                    mr6 mr6Var5 = h.h2;
                    if (!hVar.a0(i3, "updateDetail_response", str)) {
                        h.j(this.this$0, ((BookDetailV2Bean) baseResp.data).getRetBook());
                        h hVar8 = this.this$0;
                        bookDetailV2Bean = (BookDetailV2Bean) baseResp.data;
                        if (bookDetailV2Bean != null) {
                            series = bookDetailV2Bean.getSeries();
                        } else {
                            series = null;
                        }
                        bookDetailV2Bean2 = (BookDetailV2Bean) baseResp.data;
                        if (bookDetailV2Bean2 != null) {
                            book_related = bookDetailV2Bean2.getBook_related();
                        } else {
                            book_related = null;
                        }
                        h.t(hVar8, series, book_related);
                        if (baseResp.isResponceOk()) {
                            h hVar9 = this.this$0;
                            BookDetailV2Bean bookDetailV2Bean8 = (BookDetailV2Bean) baseResp.data;
                            int i7 = this.$generation;
                            String str14 = this.$statisticsUserId;
                            long j4 = this.$statisticsRequestedAt;
                            this.L$0 = str;
                            this.L$1 = str2;
                            this.L$2 = baseResp;
                            this.label = 2;
                            hVar9.getClass();
                            pa2 pa2Var6 = ow2.a;
                            objS = ki1.S(b46.a, new PlayerViewModel$publishRstvPlayerEntry$$inlined$runOnMain$1(null, i7, hVar9, str14, str, j4, bookDetailV2Bean8), this);
                            if (objS == m55.getCOROUTINE_SUSPENDED()) {
                                objS = Unit.a;
                            }
                            if (objS == coroutine_suspended) {
                                str4 = str;
                                str5 = str2;
                                h hVar10 = this.this$0;
                                bookDetailV2Bean3 = (BookDetailV2Bean) baseResp.data;
                                if (bookDetailV2Bean3 != null) {
                                    playlistInfo = bookDetailV2Bean3.getPlaylistInfo();
                                } else {
                                    playlistInfo = null;
                                }
                                int i8 = this.$generation;
                                String str15 = this.$statisticsUserId;
                                long j5 = this.$statisticsRequestedAt;
                                this.L$0 = str4;
                                this.L$1 = SpillingKt.nullOutSpilledVariable(str5);
                                this.L$2 = baseResp;
                                this.label = 3;
                                mr6 mr6Var6 = h.h2;
                                hVar10.getClass();
                                pa2 pa2Var7 = ow2.a;
                                objS2 = ki1.S(b46.a, new PlayerViewModel$publishPlayerPlaylist$$inlined$runOnMain$1(null, i8, hVar10, str15, str5, j5, playlistInfo), this);
                                if (objS2 != m55.getCOROUTINE_SUSPENDED()) {
                                    objS2 = Unit.a;
                                }
                                if (objS2 != coroutine_suspended) {
                                    str2 = str5;
                                    h hVar11 = this.this$0;
                                    String str16 = this.$statisticsUserId;
                                    bookDetailV2Bean4 = (BookDetailV2Bean) baseResp.data;
                                    if (bookDetailV2Bean4 != null) {
                                        playStatistics = bookDetailV2Bean4.getPlayStatistics();
                                    } else {
                                        playStatistics = null;
                                    }
                                    long j6 = this.$statisticsRequestedAt;
                                    int i9 = this.$generation;
                                    this.L$0 = str4;
                                    this.L$1 = SpillingKt.nullOutSpilledVariable(str2);
                                    this.L$2 = baseResp;
                                    this.label = 4;
                                    mr6 mr6Var7 = h.h2;
                                    hVar11.getClass();
                                    pa2 pa2Var8 = ow2.a;
                                    str6 = str4;
                                    objS3 = ki1.S(b46.a, new PlayerViewModel$publishPlayStatisticsDetail$$inlined$runOnMain$1(null, i9, hVar11, str16, j6, playStatistics, str6), this);
                                    if (objS3 == m55.getCOROUTINE_SUSPENDED()) {
                                        objS3 = Unit.a;
                                    }
                                    if (objS3 == coroutine_suspended) {
                                        str3 = str6;
                                        com.newleaf.app.android.victor.manager.l lVar2 = xxa.a;
                                        BookDetailV2Bean bookDetailV2Bean9 = (BookDetailV2Bean) baseResp.data;
                                        lVar2.B0(bookDetailV2Bean9 != null ? bookDetailV2Bean9.getAd_free_status() : null);
                                        h hVar12 = this.this$0;
                                        mr6 mr6Var8 = h.h2;
                                        hVar12.E0(str3);
                                        ki kiVarE3 = this.this$0.W().e();
                                        this.L$0 = str3;
                                        this.L$1 = SpillingKt.nullOutSpilledVariable(str2);
                                        this.L$2 = baseResp;
                                        this.label = 5;
                                        kiVarE3.getClass();
                                        objG = ki.g(str3, this);
                                        if (objG != coroutine_suspended) {
                                            baseResp2 = baseResp;
                                            String str17 = str3;
                                            gi giVar3 = (gi) objG;
                                            pa2 pa2Var9 = ow2.a;
                                            yg4Var = b46.a;
                                            anonymousClass1 = new AnonymousClass1(this.this$0, this.$generation, str17, this.$statisticsUserId, baseResp2, giVar3, null);
                                            this.L$0 = SpillingKt.nullOutSpilledVariable(str17);
                                            this.L$1 = SpillingKt.nullOutSpilledVariable(str2);
                                            this.L$2 = baseResp2;
                                            this.L$3 = SpillingKt.nullOutSpilledVariable(giVar3);
                                            this.label = 6;
                                            if (ki1.S(yg4Var, anonymousClass1, this) != coroutine_suspended) {
                                                baseResp3 = baseResp2;
                                                bookDetailV2Bean5 = (BookDetailV2Bean) baseResp3.data;
                                                if (bookDetailV2Bean5 != null) {
                                                    this.this$0.T = deeplinkOpt395.intValue();
                                                }
                                                return Unit.a;
                                            }
                                        }
                                    }
                                }
                            }
                        } else {
                            str3 = str;
                            ki kiVarE4 = this.this$0.W().e();
                            this.L$0 = str3;
                            this.L$1 = SpillingKt.nullOutSpilledVariable(str2);
                            this.L$2 = baseResp;
                            this.label = 5;
                            kiVarE4.getClass();
                            objG = ki.g(str3, this);
                            if (objG != coroutine_suspended) {
                                baseResp2 = baseResp;
                                String str18 = str3;
                                gi giVar4 = (gi) objG;
                                pa2 pa2Var10 = ow2.a;
                                yg4Var = b46.a;
                                anonymousClass1 = new AnonymousClass1(this.this$0, this.$generation, str18, this.$statisticsUserId, baseResp2, giVar4, null);
                                this.L$0 = SpillingKt.nullOutSpilledVariable(str18);
                                this.L$1 = SpillingKt.nullOutSpilledVariable(str2);
                                this.L$2 = baseResp2;
                                this.L$3 = SpillingKt.nullOutSpilledVariable(giVar4);
                                this.label = 6;
                                if (ki1.S(yg4Var, anonymousClass1, this) != coroutine_suspended) {
                                    baseResp3 = baseResp2;
                                    bookDetailV2Bean5 = (BookDetailV2Bean) baseResp3.data;
                                    if (bookDetailV2Bean5 != null) {
                                        this.this$0.T = deeplinkOpt395.intValue();
                                    }
                                    return Unit.a;
                                }
                            }
                        }
                        return coroutine_suspended;
                    }
                    return Unit.a;
                case 2:
                    baseResp = (BaseResp) this.L$2;
                    str2 = (String) this.L$1;
                    str4 = (String) this.L$0;
                    kotlin.b.b(obj);
                    str5 = str2;
                    h hVar13 = this.this$0;
                    bookDetailV2Bean3 = (BookDetailV2Bean) baseResp.data;
                    if (bookDetailV2Bean3 != null) {
                        playlistInfo = bookDetailV2Bean3.getPlaylistInfo();
                    } else {
                        playlistInfo = null;
                    }
                    int i10 = this.$generation;
                    String str19 = this.$statisticsUserId;
                    long j7 = this.$statisticsRequestedAt;
                    this.L$0 = str4;
                    this.L$1 = SpillingKt.nullOutSpilledVariable(str5);
                    this.L$2 = baseResp;
                    this.label = 3;
                    mr6 mr6Var9 = h.h2;
                    hVar13.getClass();
                    pa2 pa2Var11 = ow2.a;
                    objS2 = ki1.S(b46.a, new PlayerViewModel$publishPlayerPlaylist$$inlined$runOnMain$1(null, i10, hVar13, str19, str5, j7, playlistInfo), this);
                    if (objS2 != m55.getCOROUTINE_SUSPENDED()) {
                        objS2 = Unit.a;
                    }
                    if (objS2 != coroutine_suspended) {
                        str2 = str5;
                        h hVar14 = this.this$0;
                        String str110 = this.$statisticsUserId;
                        bookDetailV2Bean4 = (BookDetailV2Bean) baseResp.data;
                        if (bookDetailV2Bean4 != null) {
                            playStatistics = bookDetailV2Bean4.getPlayStatistics();
                        } else {
                            playStatistics = null;
                        }
                        long j8 = this.$statisticsRequestedAt;
                        int i11 = this.$generation;
                        this.L$0 = str4;
                        this.L$1 = SpillingKt.nullOutSpilledVariable(str2);
                        this.L$2 = baseResp;
                        this.label = 4;
                        mr6 mr6Var10 = h.h2;
                        hVar14.getClass();
                        pa2 pa2Var12 = ow2.a;
                        str6 = str4;
                        objS3 = ki1.S(b46.a, new PlayerViewModel$publishPlayStatisticsDetail$$inlined$runOnMain$1(null, i11, hVar14, str110, j8, playStatistics, str6), this);
                        if (objS3 == m55.getCOROUTINE_SUSPENDED()) {
                            objS3 = Unit.a;
                        }
                        if (objS3 == coroutine_suspended) {
                            str3 = str6;
                            com.newleaf.app.android.victor.manager.l lVar3 = xxa.a;
                            BookDetailV2Bean bookDetailV2Bean10 = (BookDetailV2Bean) baseResp.data;
                            lVar3.B0(bookDetailV2Bean10 != null ? bookDetailV2Bean10.getAd_free_status() : null);
                            h hVar15 = this.this$0;
                            mr6 mr6Var11 = h.h2;
                            hVar15.E0(str3);
                            ki kiVarE5 = this.this$0.W().e();
                            this.L$0 = str3;
                            this.L$1 = SpillingKt.nullOutSpilledVariable(str2);
                            this.L$2 = baseResp;
                            this.label = 5;
                            kiVarE5.getClass();
                            objG = ki.g(str3, this);
                            if (objG != coroutine_suspended) {
                                baseResp2 = baseResp;
                                String str111 = str3;
                                gi giVar5 = (gi) objG;
                                pa2 pa2Var13 = ow2.a;
                                yg4Var = b46.a;
                                anonymousClass1 = new AnonymousClass1(this.this$0, this.$generation, str111, this.$statisticsUserId, baseResp2, giVar5, null);
                                this.L$0 = SpillingKt.nullOutSpilledVariable(str111);
                                this.L$1 = SpillingKt.nullOutSpilledVariable(str2);
                                this.L$2 = baseResp2;
                                this.L$3 = SpillingKt.nullOutSpilledVariable(giVar5);
                                this.label = 6;
                                if (ki1.S(yg4Var, anonymousClass1, this) != coroutine_suspended) {
                                    baseResp3 = baseResp2;
                                    bookDetailV2Bean5 = (BookDetailV2Bean) baseResp3.data;
                                    if (bookDetailV2Bean5 != null) {
                                        this.this$0.T = deeplinkOpt395.intValue();
                                    }
                                    return Unit.a;
                                }
                            }
                        }
                    }
                    return coroutine_suspended;
                case 3:
                    baseResp = (BaseResp) this.L$2;
                    str2 = (String) this.L$1;
                    str4 = (String) this.L$0;
                    kotlin.b.b(obj);
                    h hVar16 = this.this$0;
                    String str112 = this.$statisticsUserId;
                    bookDetailV2Bean4 = (BookDetailV2Bean) baseResp.data;
                    if (bookDetailV2Bean4 != null) {
                        playStatistics = bookDetailV2Bean4.getPlayStatistics();
                    } else {
                        playStatistics = null;
                    }
                    long j9 = this.$statisticsRequestedAt;
                    int i12 = this.$generation;
                    this.L$0 = str4;
                    this.L$1 = SpillingKt.nullOutSpilledVariable(str2);
                    this.L$2 = baseResp;
                    this.label = 4;
                    mr6 mr6Var12 = h.h2;
                    hVar16.getClass();
                    pa2 pa2Var14 = ow2.a;
                    str6 = str4;
                    objS3 = ki1.S(b46.a, new PlayerViewModel$publishPlayStatisticsDetail$$inlined$runOnMain$1(null, i12, hVar16, str112, j9, playStatistics, str6), this);
                    if (objS3 == m55.getCOROUTINE_SUSPENDED()) {
                        objS3 = Unit.a;
                    }
                    if (objS3 == coroutine_suspended) {
                        str3 = str6;
                        com.newleaf.app.android.victor.manager.l lVar4 = xxa.a;
                        BookDetailV2Bean bookDetailV2Bean11 = (BookDetailV2Bean) baseResp.data;
                        lVar4.B0(bookDetailV2Bean11 != null ? bookDetailV2Bean11.getAd_free_status() : null);
                        h hVar17 = this.this$0;
                        mr6 mr6Var13 = h.h2;
                        hVar17.E0(str3);
                        ki kiVarE6 = this.this$0.W().e();
                        this.L$0 = str3;
                        this.L$1 = SpillingKt.nullOutSpilledVariable(str2);
                        this.L$2 = baseResp;
                        this.label = 5;
                        kiVarE6.getClass();
                        objG = ki.g(str3, this);
                        if (objG != coroutine_suspended) {
                            baseResp2 = baseResp;
                            String str113 = str3;
                            gi giVar6 = (gi) objG;
                            pa2 pa2Var15 = ow2.a;
                            yg4Var = b46.a;
                            anonymousClass1 = new AnonymousClass1(this.this$0, this.$generation, str113, this.$statisticsUserId, baseResp2, giVar6, null);
                            this.L$0 = SpillingKt.nullOutSpilledVariable(str113);
                            this.L$1 = SpillingKt.nullOutSpilledVariable(str2);
                            this.L$2 = baseResp2;
                            this.L$3 = SpillingKt.nullOutSpilledVariable(giVar6);
                            this.label = 6;
                            if (ki1.S(yg4Var, anonymousClass1, this) != coroutine_suspended) {
                                baseResp3 = baseResp2;
                                bookDetailV2Bean5 = (BookDetailV2Bean) baseResp3.data;
                                if (bookDetailV2Bean5 != null) {
                                    this.this$0.T = deeplinkOpt395.intValue();
                                }
                                return Unit.a;
                            }
                        }
                    }
                    return coroutine_suspended;
                case 4:
                    baseResp = (BaseResp) this.L$2;
                    str2 = (String) this.L$1;
                    str3 = (String) this.L$0;
                    kotlin.b.b(obj);
                    com.newleaf.app.android.victor.manager.l lVar5 = xxa.a;
                    BookDetailV2Bean bookDetailV2Bean12 = (BookDetailV2Bean) baseResp.data;
                    lVar5.B0(bookDetailV2Bean12 != null ? bookDetailV2Bean12.getAd_free_status() : null);
                    h hVar18 = this.this$0;
                    mr6 mr6Var14 = h.h2;
                    hVar18.E0(str3);
                    ki kiVarE7 = this.this$0.W().e();
                    this.L$0 = str3;
                    this.L$1 = SpillingKt.nullOutSpilledVariable(str2);
                    this.L$2 = baseResp;
                    this.label = 5;
                    kiVarE7.getClass();
                    objG = ki.g(str3, this);
                    if (objG != coroutine_suspended) {
                        baseResp2 = baseResp;
                        String str114 = str3;
                        gi giVar7 = (gi) objG;
                        pa2 pa2Var16 = ow2.a;
                        yg4Var = b46.a;
                        anonymousClass1 = new AnonymousClass1(this.this$0, this.$generation, str114, this.$statisticsUserId, baseResp2, giVar7, null);
                        this.L$0 = SpillingKt.nullOutSpilledVariable(str114);
                        this.L$1 = SpillingKt.nullOutSpilledVariable(str2);
                        this.L$2 = baseResp2;
                        this.L$3 = SpillingKt.nullOutSpilledVariable(giVar7);
                        this.label = 6;
                        if (ki1.S(yg4Var, anonymousClass1, this) != coroutine_suspended) {
                            baseResp3 = baseResp2;
                            bookDetailV2Bean5 = (BookDetailV2Bean) baseResp3.data;
                            if (bookDetailV2Bean5 != null) {
                                this.this$0.T = deeplinkOpt395.intValue();
                            }
                            return Unit.a;
                        }
                    }
                    return coroutine_suspended;
                case 5:
                    baseResp = (BaseResp) this.L$2;
                    str2 = (String) this.L$1;
                    str3 = (String) this.L$0;
                    kotlin.b.b(obj);
                    objG = obj;
                    baseResp2 = baseResp;
                    String str115 = str3;
                    gi giVar8 = (gi) objG;
                    pa2 pa2Var17 = ow2.a;
                    yg4Var = b46.a;
                    anonymousClass1 = new AnonymousClass1(this.this$0, this.$generation, str115, this.$statisticsUserId, baseResp2, giVar8, null);
                    this.L$0 = SpillingKt.nullOutSpilledVariable(str115);
                    this.L$1 = SpillingKt.nullOutSpilledVariable(str2);
                    this.L$2 = baseResp2;
                    this.L$3 = SpillingKt.nullOutSpilledVariable(giVar8);
                    this.label = 6;
                    if (ki1.S(yg4Var, anonymousClass1, this) != coroutine_suspended) {
                        baseResp3 = baseResp2;
                        bookDetailV2Bean5 = (BookDetailV2Bean) baseResp3.data;
                        if (bookDetailV2Bean5 != null) {
                            this.this$0.T = deeplinkOpt395.intValue();
                        }
                        return Unit.a;
                    }
                    return coroutine_suspended;
                case 6:
                    baseResp3 = (BaseResp) this.L$2;
                    kotlin.b.b(obj);
                    bookDetailV2Bean5 = (BookDetailV2Bean) baseResp3.data;
                    if (bookDetailV2Bean5 != null) {
                        this.this$0.T = deeplinkOpt395.intValue();
                    }
                    return Unit.a;
                default:
                    j2b.h("call to 'resume' before 'invoke' with coroutine");
                    return null;
            }
        } catch (Exception unused) {
        }
    }
}
