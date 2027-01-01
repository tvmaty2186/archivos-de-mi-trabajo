package com.newleaf.app.android.victor.player.view;

import com.crazymaple.common.base.AppConfig;
import com.google.gson.reflect.TypeToken;
import com.jeremyliao.liveeventbus.LiveEventBus;
import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.player.bean.AdChapterFreeConfig;
import com.newleaf.app.android.victor.player.bean.AdStrategyReportInfo;
import com.newleaf.app.android.victor.player.bean.EpisodeEntity;
import com.newleaf.app.android.victor.player.bean.InsertAdStrategyList;
import com.newleaf.app.android.victor.player.bean.PlayletEntity;
import defpackage.dq8;
import defpackage.eq8;
import defpackage.g58;
import defpackage.gi;
import defpackage.j2b;
import defpackage.ji1;
import defpackage.ki1;
import defpackage.m55;
import defpackage.mr6;
import defpackage.oq7;
import defpackage.ow2;
import defpackage.pa2;
import defpackage.qc4;
import defpackage.rea;
import defpackage.rv;
import defpackage.u82;
import defpackage.ws1;
import defpackage.xxa;
import java.lang.reflect.Type;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$BooleanRef;
import kotlin.jvm.internal.Ref$ObjectRef;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V"}, k = 3, mv = {2, 3, 0})
@DebugMetadata(c = "com.newleaf.app.android.victor.player.view.PlayerViewModel$loadDetailAndCatalogue$2", f = "PlayerViewModel.kt", i = {0, 1, 1, 1, 1, 1, 1, 2, 2, 2, 3, 3, 3, 4, 4, 4, 4, 6}, l = {1179, 3940, 1193, 1194, 1219, 1317, 1318}, m = "invokeSuspend", n = {"playlistSource", "playlistSource", "respBean", "it", "$completion$iv", "$i$a$-let-PlayerViewModel$loadDetailAndCatalogue$2$1", "$i$f$runOnMain", "playlistSource", "respBean", "playletResp", "playlistSource", "respBean", "playletResp", "playlistSource", "respBean", "playletResp", "tempRentToast", "algorithmCache"}, nl = {1181, 3943, 1194, 1195, 1220, 1318, 1477}, s = {"L$0", "L$0", "L$1", "L$2", "L$3", "I$0", "I$1", "L$0", "L$1", "L$2", "L$0", "L$1", "L$2", "L$0", "L$1", "L$2", "I$0", "L$0"}, v = 2)
final class PlayerViewModel$loadDetailAndCatalogue$2 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    final /* synthetic */ String $bookId;
    final /* synthetic */ Ref$ObjectRef<AdChapterFreeConfig> $detailAdChapterFreeConfig;
    final /* synthetic */ Ref$ObjectRef<AdChapterFreeConfig> $detailAdVipConfig;
    final /* synthetic */ Ref$ObjectRef<InsertAdStrategyList> $detailAlgorithmConfig;
    final /* synthetic */ Ref$ObjectRef<AdStrategyReportInfo> $detailAlgorithmReport;
    final /* synthetic */ int $generation;
    final /* synthetic */ boolean $isTimePassExpiredReset;
    final /* synthetic */ Ref$BooleanRef $needResetData;
    final /* synthetic */ Ref$BooleanRef $needResetDataByVipExpired;
    final /* synthetic */ long $statisticsRequestedAt;
    final /* synthetic */ String $statisticsUserId;
    int I$0;
    int I$1;
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    int label;
    final /* synthetic */ h this$0;

    /* JADX INFO: renamed from: com.newleaf.app.android.victor.player.view.PlayerViewModel$loadDetailAndCatalogue$2$7, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V"}, k = 3, mv = {2, 3, 0})
    @DebugMetadata(c = "com.newleaf.app.android.victor.player.view.PlayerViewModel$loadDetailAndCatalogue$2$7", f = "PlayerViewModel.kt", i = {}, l = {1336}, m = "invokeSuspend", n = {}, nl = {1341}, s = {}, v = 2)
    public static final class AnonymousClass7 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
        final /* synthetic */ gi $algorithmCache;
        final /* synthetic */ String $bookId;
        final /* synthetic */ Ref$ObjectRef<AdChapterFreeConfig> $detailAdChapterFreeConfig;
        final /* synthetic */ Ref$ObjectRef<AdChapterFreeConfig> $detailAdVipConfig;
        final /* synthetic */ Ref$ObjectRef<InsertAdStrategyList> $detailAlgorithmConfig;
        final /* synthetic */ Ref$ObjectRef<AdStrategyReportInfo> $detailAlgorithmReport;
        final /* synthetic */ int $generation;
        final /* synthetic */ boolean $isTimePassExpiredReset;
        final /* synthetic */ Ref$BooleanRef $needResetData;
        final /* synthetic */ Ref$BooleanRef $needResetDataByVipExpired;
        final /* synthetic */ String $statisticsUserId;
        int label;
        final /* synthetic */ h this$0;

        /* JADX INFO: renamed from: com.newleaf.app.android.victor.player.view.PlayerViewModel$loadDetailAndCatalogue$2$7$a */
        /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
        @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u000020\u0012,\u0012*\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0018\u00010\u0002j\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0018\u0001`\u00040\u0001¨\u0006\u0005"}, d2 = {"com/newleaf/app/android/victor/player/view/PlayerViewModel$loadDetailAndCatalogue$2$7$a", "Lcom/google/gson/reflect/TypeToken;", "Ljava/util/HashMap;", "", "Lkotlin/collections/HashMap;", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
        public static final class a extends TypeToken<HashMap<String, String>> {
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass7(h hVar, int i2, String str, String str2, Ref$ObjectRef<InsertAdStrategyList> ref$ObjectRef, Ref$ObjectRef<AdStrategyReportInfo> ref$ObjectRef2, gi giVar, Ref$ObjectRef<AdChapterFreeConfig> ref$ObjectRef3, Ref$ObjectRef<AdChapterFreeConfig> ref$ObjectRef4, Ref$BooleanRef ref$BooleanRef, boolean z, Ref$BooleanRef ref$BooleanRef2, Continuation<? super AnonymousClass7> continuation) {
            super(2, continuation);
            this.this$0 = hVar;
            this.$generation = i2;
            this.$bookId = str;
            this.$statisticsUserId = str2;
            this.$detailAlgorithmConfig = ref$ObjectRef;
            this.$detailAlgorithmReport = ref$ObjectRef2;
            this.$algorithmCache = giVar;
            this.$detailAdVipConfig = ref$ObjectRef3;
            this.$detailAdChapterFreeConfig = ref$ObjectRef4;
            this.$needResetData = ref$BooleanRef;
            this.$isTimePassExpiredReset = z;
            this.$needResetDataByVipExpired = ref$BooleanRef2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass7(this.this$0, this.$generation, this.$bookId, this.$statisticsUserId, this.$detailAlgorithmConfig, this.$detailAlgorithmReport, this.$algorithmCache, this.$detailAdVipConfig, this.$detailAdChapterFreeConfig, this.$needResetData, this.$isTimePassExpiredReset, this.$needResetDataByVipExpired, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
            return ((AnonymousClass7) create(ws1Var, continuation)).invokeSuspend(Unit.a);
        }

        /* JADX WARN: Code duplicated, block: B:55:0x0199  */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objS;
            boolean z;
            Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
            int i2 = this.label;
            if (i2 == 0) {
                kotlin.b.b(obj);
                h hVar = this.this$0;
                int i3 = this.$generation;
                String str = this.$bookId;
                mr6 mr6Var = h.h2;
                if (hVar.a0(i3, "detail_apply", str) || !Intrinsics.b(this.$statisticsUserId, xxa.a.A())) {
                    return Unit.a;
                }
                h hVar2 = this.this$0;
                if (!hVar2.Z || !hVar2.a0) {
                    if (this.$isTimePassExpiredReset || !Intrinsics.b(hVar2.b0.getValue(), Boxing.boxBoolean(true)) || !ji1.w(AppConfig.INSTANCE.getApplication())) {
                        this.this$0.b.setValue(Boxing.boxInt(-1));
                    }
                    h hVar3 = this.this$0;
                    rv.C("PlayDate", "[BookDetail] fail catalog=" + hVar3.a0 + ",detail=" + hVar3.Z);
                } else {
                    if (!Intrinsics.b(hVar2.b0.getValue(), Boxing.boxBoolean(true)) && this.this$0.t.isEmpty()) {
                        this.this$0.b.setValue(Boxing.boxInt(-1));
                        rv.S("PlayDate", "[BookDetail] emptyResult");
                        return Unit.a;
                    }
                    this.this$0.W().e().k(this.$bookId, this.$detailAlgorithmConfig.element, this.$detailAlgorithmReport.element, this.$algorithmCache);
                    h hVar4 = this.this$0;
                    hVar4.F0(this.$detailAdVipConfig.element, this.$detailAdChapterFreeConfig.element);
                    com.newleaf.app.android.victor.player.ad.d dVarJ = hVar4.W().j();
                    String str2 = dVarJ.d;
                    if (str2 != null && !str2.equals(dVarJ.k())) {
                        dVarJ.c = null;
                        dVarJ.d = null;
                        dVarJ.e();
                    }
                    dVarJ.j();
                    rv.S("PlayDate", "[BookDetail] success");
                    pa2 pa2Var = ow2.a;
                    u82 u82Var = u82.b;
                    PlayerViewModel$loadDetailAndCatalogue$2$7$episodeEntityList$1 playerViewModel$loadDetailAndCatalogue$2$7$episodeEntityList$1 = new PlayerViewModel$loadDetailAndCatalogue$2$7$episodeEntityList$1(this.this$0, this.$bookId, null);
                    this.label = 1;
                    objS = ki1.S(u82Var, playerViewModel$loadDetailAndCatalogue$2$7$episodeEntityList$1, this);
                    if (objS == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
                h hVar5 = this.this$0;
                mr6 mr6Var2 = h.h2;
                hVar5.getClass();
                dq8 dq8VarB = eq8.a.b();
                Lazy lazy = com.newleaf.app.android.victor.util.c.a;
                com.newleaf.app.android.victor.util.c.c(null, "api/video/earn-reward/redPoint", new PlayerViewModel$getEarnRewardsStatus$1(null), new PlayerViewModel$getEarnRewardsStatus$2(dq8VarB, hVar5, null));
                h hVar6 = this.this$0;
                hVar6.O = false;
                hVar6.W = false;
                return Unit.a;
            }
            if (i2 != 1) {
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            kotlin.b.b(obj);
            objS = obj;
            List list = (List) objS;
            PlayletEntity playletEntity = this.this$0.E;
            playletEntity.getClass();
            playletEntity.setLastCatalogUpdateTime(this.this$0.P0);
            h hVar7 = this.this$0;
            if (hVar7.O || this.$needResetData.element || hVar7.W) {
                hVar7.b.setValue(Boxing.boxInt(0));
                h hVar8 = this.this$0;
                long j = hVar8.O0;
                long j2 = hVar8.P0;
                if (j == j2 || j2 == 0 || hVar8.W || ji1.s(list)) {
                    if (this.$needResetDataByVipExpired.element) {
                        if (Intrinsics.b(this.this$0.r0, this.$bookId)) {
                            z = true;
                        } else {
                            z = false;
                        }
                    } else {
                        z = false;
                    }
                    if (this.$needResetData.element || ((this.$needResetDataByVipExpired.element && !z) || this.this$0.k0())) {
                        h.k(this.this$0, this.$bookId);
                        com.newleaf.app.android.victor.player.ad.e eVarW = this.this$0.W();
                        eVarW.getClass();
                        eVarW.b("catalogue need reset data");
                        this.this$0.r.setValue(list);
                        rv.C("PlayDate", "[Chapter] update value=1");
                        LiveEventBus.get("catalogue_data_update").post(Boxing.boxInt(1));
                        if (!this.$isTimePassExpiredReset) {
                            PlayletEntity playletEntity2 = this.this$0.E;
                            playletEntity2.getClass();
                            if (playletEntity2.getRent_status() == 2) {
                                rea.g(R.string.rent_over_toast);
                            } else {
                                PlayletEntity playletEntity3 = this.this$0.E;
                                playletEntity3.getClass();
                                if (playletEntity3.getLimit_free_status() == 2) {
                                    rea.g(R.string.free_expired);
                                } else {
                                    PlayletEntity playletEntity4 = this.this$0.E;
                                    playletEntity4.getClass();
                                    if (playletEntity4.getVip_status() == 2) {
                                        com.newleaf.app.android.victor.util.g gVar = com.newleaf.app.android.victor.util.g.a;
                                        if (!com.newleaf.app.android.victor.util.g.K()) {
                                            oq7 oq7Var = this.this$0.w1;
                                            AtomicBoolean atomicBoolean = oq7.o;
                                            if (!oq7Var.e(null)) {
                                                rea.g(R.string.vip_expired);
                                                com.newleaf.app.android.victor.util.g.s0(true);
                                            }
                                        }
                                    } else {
                                        rea.g(R.string.episode_offline_tips);
                                    }
                                }
                            }
                        }
                    } else {
                        h hVar9 = this.this$0;
                        hVar9.r.setValue(hVar9.W().m(list));
                        EpisodeEntity episodeEntity = this.this$0.F;
                        if (episodeEntity != null && episodeEntity.getViewType() == 0 && episodeEntity.getChapter_id().length() > 0) {
                            h hVar10 = this.this$0;
                            PlayletEntity playletEntity5 = hVar10.E;
                            playletEntity5.getClass();
                            h.i0(hVar10, playletEntity5.getBook_id(), episodeEntity.getChapter_id(), 0, 0, null, 492);
                            LiveEventBus.get("catalogue_data_update").post(Boxing.boxInt(0));
                        }
                    }
                } else {
                    h.k(this.this$0, this.$bookId);
                    com.newleaf.app.android.victor.player.ad.e eVarW2 = this.this$0.W();
                    eVarW2.getClass();
                    eVarW2.b("catalogue data update");
                    this.this$0.r.setValue(list);
                    rv.C("PlayDate", "[Chapter] update value=1");
                    LiveEventBus.get("catalogue_data_update").post(Boxing.boxInt(1));
                    if (!this.$isTimePassExpiredReset) {
                        rea.g(R.string.episode_offline_tips);
                    }
                }
            } else {
                rv.C("PlayDate", "[Chapter] uiStatus success");
                h hVar11 = this.this$0;
                hVar11.r.setValue(hVar11.W().m(list));
                this.this$0.b.setValue(Boxing.boxInt(-2));
            }
            this.this$0.b0.setValue(Boxing.boxBoolean(true));
            h hVar12 = this.this$0;
            hVar12.O0 = hVar12.P0;
            g58 g58Var = com.newleaf.app.android.victor.util.g.b;
            if (g58Var == null) {
                Intrinsics.h("preferences");
                throw null;
            }
            String strF = g58Var.f("recommend_chapter_index", "");
            Type type = new a().getType();
            type.getClass();
            this.this$0.L = (HashMap) qc4.a.fromJson(strF, type);
            h hVar13 = this.this$0;
            HashMap map = hVar13.L;
            if (map != null) {
                PlayletEntity playletEntity6 = hVar13.E;
                playletEntity6.getClass();
                String str3 = (String) map.get(playletEntity6.getBook_id());
                if (str3 == null) {
                    str3 = "";
                }
                hVar13.M = str3;
            }
            if (this.this$0.Y()) {
                h hVar14 = this.this$0;
                PlayletEntity playletEntity7 = hVar14.E;
                playletEntity7.getClass();
                hVar14.R(1, playletEntity7.getBook_id());
                h hVar15 = this.this$0;
                if (hVar15.F != null) {
                    hVar15.Q();
                }
            }
            h hVar16 = this.this$0;
            hVar16.P = false;
            PlayletEntity playletEntity8 = hVar16.E;
            if (playletEntity8 != null) {
                hVar16.h(null, null, new PlayerViewModel$requestDramaPackageIdsInBackground$1(playletEntity8.getBook_id(), null));
            }
            if (this.$isTimePassExpiredReset && Intrinsics.b(this.this$0.s0, this.$bookId)) {
                this.this$0.b.setValue(Boxing.boxInt(-5));
                this.this$0.s0 = "";
            }
            h hVar17 = this.this$0;
            mr6 mr6Var3 = h.h2;
            hVar17.getClass();
            dq8 dq8VarB2 = eq8.a.b();
            Lazy lazy2 = com.newleaf.app.android.victor.util.c.a;
            com.newleaf.app.android.victor.util.c.c(null, "api/video/earn-reward/redPoint", new PlayerViewModel$getEarnRewardsStatus$1(null), new PlayerViewModel$getEarnRewardsStatus$2(dq8VarB2, hVar17, null));
            h hVar18 = this.this$0;
            hVar18.O = false;
            hVar18.W = false;
            return Unit.a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PlayerViewModel$loadDetailAndCatalogue$2(h hVar, String str, int i2, String str2, long j, Ref$BooleanRef ref$BooleanRef, Ref$BooleanRef ref$BooleanRef2, Ref$ObjectRef<AdChapterFreeConfig> ref$ObjectRef, Ref$ObjectRef<InsertAdStrategyList> ref$ObjectRef2, Ref$ObjectRef<AdStrategyReportInfo> ref$ObjectRef3, Ref$ObjectRef<AdChapterFreeConfig> ref$ObjectRef4, boolean z, Continuation<? super PlayerViewModel$loadDetailAndCatalogue$2> continuation) {
        super(2, continuation);
        this.this$0 = hVar;
        this.$bookId = str;
        this.$generation = i2;
        this.$statisticsUserId = str2;
        this.$statisticsRequestedAt = j;
        this.$needResetDataByVipExpired = ref$BooleanRef;
        this.$needResetData = ref$BooleanRef2;
        this.$detailAdVipConfig = ref$ObjectRef;
        this.$detailAlgorithmConfig = ref$ObjectRef2;
        this.$detailAlgorithmReport = ref$ObjectRef3;
        this.$detailAdChapterFreeConfig = ref$ObjectRef4;
        this.$isTimePassExpiredReset = z;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new PlayerViewModel$loadDetailAndCatalogue$2(this.this$0, this.$bookId, this.$generation, this.$statisticsUserId, this.$statisticsRequestedAt, this.$needResetDataByVipExpired, this.$needResetData, this.$detailAdVipConfig, this.$detailAlgorithmConfig, this.$detailAlgorithmReport, this.$detailAdChapterFreeConfig, this.$isTimePassExpiredReset, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((PlayerViewModel$loadDetailAndCatalogue$2) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code duplicated, block: B:102:0x0231 A[Catch: Exception -> 0x003a, TryCatch #1 {Exception -> 0x003a, blocks: (B:9:0x0035, B:126:0x02af, B:128:0x02b5, B:129:0x02b8, B:131:0x02df, B:132:0x02e8, B:134:0x0312, B:135:0x031b, B:137:0x0321, B:138:0x0326, B:143:0x0331, B:144:0x0334, B:146:0x033a, B:147:0x0353, B:149:0x0368, B:151:0x036e, B:153:0x0376, B:155:0x037c, B:157:0x038c, B:159:0x0392, B:163:0x03a7, B:164:0x03a9, B:166:0x03af, B:169:0x03b7, B:171:0x03c3, B:173:0x03c9, B:174:0x03cc, B:176:0x03d6, B:178:0x03e2, B:180:0x03e8, B:183:0x03f2, B:184:0x03f7, B:186:0x03fd, B:187:0x0404, B:189:0x0414, B:191:0x041c, B:193:0x0422, B:206:0x044a, B:208:0x044e, B:209:0x0457, B:210:0x045c, B:212:0x0471, B:213:0x047e, B:214:0x0484, B:216:0x04a0, B:219:0x04a3, B:220:0x04a4, B:196:0x042c, B:197:0x0430, B:199:0x0436, B:221:0x04a5, B:223:0x04ab, B:225:0x04b1, B:14:0x0049, B:73:0x01c1, B:75:0x01da, B:76:0x01dd, B:78:0x01e6, B:82:0x01ef, B:84:0x01f5, B:86:0x01fb, B:88:0x0205, B:90:0x020d, B:91:0x0210, B:93:0x0216, B:95:0x021c, B:97:0x0222, B:99:0x0228, B:100:0x022b, B:102:0x0231, B:104:0x0237, B:106:0x023d, B:107:0x0240, B:109:0x0246, B:111:0x024c, B:112:0x0250, B:114:0x0256, B:116:0x025c, B:118:0x0262, B:119:0x0266, B:122:0x02a8, B:17:0x005a, B:67:0x017a, B:70:0x01bb, B:20:0x006f, B:49:0x0112, B:51:0x011b, B:53:0x0121, B:56:0x012e, B:58:0x0136, B:60:0x013f, B:63:0x0172, B:226:0x04bd, B:23:0x0078, B:37:0x00b9, B:39:0x00cb, B:42:0x00db, B:44:0x00e1, B:46:0x00e7, B:227:0x04ef, B:26:0x0082, B:33:0x00a6, B:29:0x009f, B:215:0x0485), top: B:244:0x000e, inners: #0 }] */
    /* JADX WARN: Code duplicated, block: B:109:0x0246 A[Catch: Exception -> 0x003a, TryCatch #1 {Exception -> 0x003a, blocks: (B:9:0x0035, B:126:0x02af, B:128:0x02b5, B:129:0x02b8, B:131:0x02df, B:132:0x02e8, B:134:0x0312, B:135:0x031b, B:137:0x0321, B:138:0x0326, B:143:0x0331, B:144:0x0334, B:146:0x033a, B:147:0x0353, B:149:0x0368, B:151:0x036e, B:153:0x0376, B:155:0x037c, B:157:0x038c, B:159:0x0392, B:163:0x03a7, B:164:0x03a9, B:166:0x03af, B:169:0x03b7, B:171:0x03c3, B:173:0x03c9, B:174:0x03cc, B:176:0x03d6, B:178:0x03e2, B:180:0x03e8, B:183:0x03f2, B:184:0x03f7, B:186:0x03fd, B:187:0x0404, B:189:0x0414, B:191:0x041c, B:193:0x0422, B:206:0x044a, B:208:0x044e, B:209:0x0457, B:210:0x045c, B:212:0x0471, B:213:0x047e, B:214:0x0484, B:216:0x04a0, B:219:0x04a3, B:220:0x04a4, B:196:0x042c, B:197:0x0430, B:199:0x0436, B:221:0x04a5, B:223:0x04ab, B:225:0x04b1, B:14:0x0049, B:73:0x01c1, B:75:0x01da, B:76:0x01dd, B:78:0x01e6, B:82:0x01ef, B:84:0x01f5, B:86:0x01fb, B:88:0x0205, B:90:0x020d, B:91:0x0210, B:93:0x0216, B:95:0x021c, B:97:0x0222, B:99:0x0228, B:100:0x022b, B:102:0x0231, B:104:0x0237, B:106:0x023d, B:107:0x0240, B:109:0x0246, B:111:0x024c, B:112:0x0250, B:114:0x0256, B:116:0x025c, B:118:0x0262, B:119:0x0266, B:122:0x02a8, B:17:0x005a, B:67:0x017a, B:70:0x01bb, B:20:0x006f, B:49:0x0112, B:51:0x011b, B:53:0x0121, B:56:0x012e, B:58:0x0136, B:60:0x013f, B:63:0x0172, B:226:0x04bd, B:23:0x0078, B:37:0x00b9, B:39:0x00cb, B:42:0x00db, B:44:0x00e1, B:46:0x00e7, B:227:0x04ef, B:26:0x0082, B:33:0x00a6, B:29:0x009f, B:215:0x0485), top: B:244:0x000e, inners: #0 }] */
    /* JADX WARN: Code duplicated, block: B:114:0x0256 A[Catch: Exception -> 0x003a, TryCatch #1 {Exception -> 0x003a, blocks: (B:9:0x0035, B:126:0x02af, B:128:0x02b5, B:129:0x02b8, B:131:0x02df, B:132:0x02e8, B:134:0x0312, B:135:0x031b, B:137:0x0321, B:138:0x0326, B:143:0x0331, B:144:0x0334, B:146:0x033a, B:147:0x0353, B:149:0x0368, B:151:0x036e, B:153:0x0376, B:155:0x037c, B:157:0x038c, B:159:0x0392, B:163:0x03a7, B:164:0x03a9, B:166:0x03af, B:169:0x03b7, B:171:0x03c3, B:173:0x03c9, B:174:0x03cc, B:176:0x03d6, B:178:0x03e2, B:180:0x03e8, B:183:0x03f2, B:184:0x03f7, B:186:0x03fd, B:187:0x0404, B:189:0x0414, B:191:0x041c, B:193:0x0422, B:206:0x044a, B:208:0x044e, B:209:0x0457, B:210:0x045c, B:212:0x0471, B:213:0x047e, B:214:0x0484, B:216:0x04a0, B:219:0x04a3, B:220:0x04a4, B:196:0x042c, B:197:0x0430, B:199:0x0436, B:221:0x04a5, B:223:0x04ab, B:225:0x04b1, B:14:0x0049, B:73:0x01c1, B:75:0x01da, B:76:0x01dd, B:78:0x01e6, B:82:0x01ef, B:84:0x01f5, B:86:0x01fb, B:88:0x0205, B:90:0x020d, B:91:0x0210, B:93:0x0216, B:95:0x021c, B:97:0x0222, B:99:0x0228, B:100:0x022b, B:102:0x0231, B:104:0x0237, B:106:0x023d, B:107:0x0240, B:109:0x0246, B:111:0x024c, B:112:0x0250, B:114:0x0256, B:116:0x025c, B:118:0x0262, B:119:0x0266, B:122:0x02a8, B:17:0x005a, B:67:0x017a, B:70:0x01bb, B:20:0x006f, B:49:0x0112, B:51:0x011b, B:53:0x0121, B:56:0x012e, B:58:0x0136, B:60:0x013f, B:63:0x0172, B:226:0x04bd, B:23:0x0078, B:37:0x00b9, B:39:0x00cb, B:42:0x00db, B:44:0x00e1, B:46:0x00e7, B:227:0x04ef, B:26:0x0082, B:33:0x00a6, B:29:0x009f, B:215:0x0485), top: B:244:0x000e, inners: #0 }] */
    /* JADX WARN: Code duplicated, block: B:121:0x02a7  */
    /* JADX WARN: Code duplicated, block: B:122:0x02a8 A[Catch: Exception -> 0x003a, TryCatch #1 {Exception -> 0x003a, blocks: (B:9:0x0035, B:126:0x02af, B:128:0x02b5, B:129:0x02b8, B:131:0x02df, B:132:0x02e8, B:134:0x0312, B:135:0x031b, B:137:0x0321, B:138:0x0326, B:143:0x0331, B:144:0x0334, B:146:0x033a, B:147:0x0353, B:149:0x0368, B:151:0x036e, B:153:0x0376, B:155:0x037c, B:157:0x038c, B:159:0x0392, B:163:0x03a7, B:164:0x03a9, B:166:0x03af, B:169:0x03b7, B:171:0x03c3, B:173:0x03c9, B:174:0x03cc, B:176:0x03d6, B:178:0x03e2, B:180:0x03e8, B:183:0x03f2, B:184:0x03f7, B:186:0x03fd, B:187:0x0404, B:189:0x0414, B:191:0x041c, B:193:0x0422, B:206:0x044a, B:208:0x044e, B:209:0x0457, B:210:0x045c, B:212:0x0471, B:213:0x047e, B:214:0x0484, B:216:0x04a0, B:219:0x04a3, B:220:0x04a4, B:196:0x042c, B:197:0x0430, B:199:0x0436, B:221:0x04a5, B:223:0x04ab, B:225:0x04b1, B:14:0x0049, B:73:0x01c1, B:75:0x01da, B:76:0x01dd, B:78:0x01e6, B:82:0x01ef, B:84:0x01f5, B:86:0x01fb, B:88:0x0205, B:90:0x020d, B:91:0x0210, B:93:0x0216, B:95:0x021c, B:97:0x0222, B:99:0x0228, B:100:0x022b, B:102:0x0231, B:104:0x0237, B:106:0x023d, B:107:0x0240, B:109:0x0246, B:111:0x024c, B:112:0x0250, B:114:0x0256, B:116:0x025c, B:118:0x0262, B:119:0x0266, B:122:0x02a8, B:17:0x005a, B:67:0x017a, B:70:0x01bb, B:20:0x006f, B:49:0x0112, B:51:0x011b, B:53:0x0121, B:56:0x012e, B:58:0x0136, B:60:0x013f, B:63:0x0172, B:226:0x04bd, B:23:0x0078, B:37:0x00b9, B:39:0x00cb, B:42:0x00db, B:44:0x00e1, B:46:0x00e7, B:227:0x04ef, B:26:0x0082, B:33:0x00a6, B:29:0x009f, B:215:0x0485), top: B:244:0x000e, inners: #0 }] */
    /* JADX WARN: Code duplicated, block: B:124:0x02ac  */
    /* JADX WARN: Code duplicated, block: B:125:0x02ae  */
    /* JADX WARN: Code duplicated, block: B:128:0x02b5 A[Catch: Exception -> 0x003a, TryCatch #1 {Exception -> 0x003a, blocks: (B:9:0x0035, B:126:0x02af, B:128:0x02b5, B:129:0x02b8, B:131:0x02df, B:132:0x02e8, B:134:0x0312, B:135:0x031b, B:137:0x0321, B:138:0x0326, B:143:0x0331, B:144:0x0334, B:146:0x033a, B:147:0x0353, B:149:0x0368, B:151:0x036e, B:153:0x0376, B:155:0x037c, B:157:0x038c, B:159:0x0392, B:163:0x03a7, B:164:0x03a9, B:166:0x03af, B:169:0x03b7, B:171:0x03c3, B:173:0x03c9, B:174:0x03cc, B:176:0x03d6, B:178:0x03e2, B:180:0x03e8, B:183:0x03f2, B:184:0x03f7, B:186:0x03fd, B:187:0x0404, B:189:0x0414, B:191:0x041c, B:193:0x0422, B:206:0x044a, B:208:0x044e, B:209:0x0457, B:210:0x045c, B:212:0x0471, B:213:0x047e, B:214:0x0484, B:216:0x04a0, B:219:0x04a3, B:220:0x04a4, B:196:0x042c, B:197:0x0430, B:199:0x0436, B:221:0x04a5, B:223:0x04ab, B:225:0x04b1, B:14:0x0049, B:73:0x01c1, B:75:0x01da, B:76:0x01dd, B:78:0x01e6, B:82:0x01ef, B:84:0x01f5, B:86:0x01fb, B:88:0x0205, B:90:0x020d, B:91:0x0210, B:93:0x0216, B:95:0x021c, B:97:0x0222, B:99:0x0228, B:100:0x022b, B:102:0x0231, B:104:0x0237, B:106:0x023d, B:107:0x0240, B:109:0x0246, B:111:0x024c, B:112:0x0250, B:114:0x0256, B:116:0x025c, B:118:0x0262, B:119:0x0266, B:122:0x02a8, B:17:0x005a, B:67:0x017a, B:70:0x01bb, B:20:0x006f, B:49:0x0112, B:51:0x011b, B:53:0x0121, B:56:0x012e, B:58:0x0136, B:60:0x013f, B:63:0x0172, B:226:0x04bd, B:23:0x0078, B:37:0x00b9, B:39:0x00cb, B:42:0x00db, B:44:0x00e1, B:46:0x00e7, B:227:0x04ef, B:26:0x0082, B:33:0x00a6, B:29:0x009f, B:215:0x0485), top: B:244:0x000e, inners: #0 }] */
    /* JADX WARN: Code duplicated, block: B:131:0x02df A[Catch: Exception -> 0x003a, TryCatch #1 {Exception -> 0x003a, blocks: (B:9:0x0035, B:126:0x02af, B:128:0x02b5, B:129:0x02b8, B:131:0x02df, B:132:0x02e8, B:134:0x0312, B:135:0x031b, B:137:0x0321, B:138:0x0326, B:143:0x0331, B:144:0x0334, B:146:0x033a, B:147:0x0353, B:149:0x0368, B:151:0x036e, B:153:0x0376, B:155:0x037c, B:157:0x038c, B:159:0x0392, B:163:0x03a7, B:164:0x03a9, B:166:0x03af, B:169:0x03b7, B:171:0x03c3, B:173:0x03c9, B:174:0x03cc, B:176:0x03d6, B:178:0x03e2, B:180:0x03e8, B:183:0x03f2, B:184:0x03f7, B:186:0x03fd, B:187:0x0404, B:189:0x0414, B:191:0x041c, B:193:0x0422, B:206:0x044a, B:208:0x044e, B:209:0x0457, B:210:0x045c, B:212:0x0471, B:213:0x047e, B:214:0x0484, B:216:0x04a0, B:219:0x04a3, B:220:0x04a4, B:196:0x042c, B:197:0x0430, B:199:0x0436, B:221:0x04a5, B:223:0x04ab, B:225:0x04b1, B:14:0x0049, B:73:0x01c1, B:75:0x01da, B:76:0x01dd, B:78:0x01e6, B:82:0x01ef, B:84:0x01f5, B:86:0x01fb, B:88:0x0205, B:90:0x020d, B:91:0x0210, B:93:0x0216, B:95:0x021c, B:97:0x0222, B:99:0x0228, B:100:0x022b, B:102:0x0231, B:104:0x0237, B:106:0x023d, B:107:0x0240, B:109:0x0246, B:111:0x024c, B:112:0x0250, B:114:0x0256, B:116:0x025c, B:118:0x0262, B:119:0x0266, B:122:0x02a8, B:17:0x005a, B:67:0x017a, B:70:0x01bb, B:20:0x006f, B:49:0x0112, B:51:0x011b, B:53:0x0121, B:56:0x012e, B:58:0x0136, B:60:0x013f, B:63:0x0172, B:226:0x04bd, B:23:0x0078, B:37:0x00b9, B:39:0x00cb, B:42:0x00db, B:44:0x00e1, B:46:0x00e7, B:227:0x04ef, B:26:0x0082, B:33:0x00a6, B:29:0x009f, B:215:0x0485), top: B:244:0x000e, inners: #0 }] */
    /* JADX WARN: Code duplicated, block: B:134:0x0312 A[Catch: Exception -> 0x003a, TryCatch #1 {Exception -> 0x003a, blocks: (B:9:0x0035, B:126:0x02af, B:128:0x02b5, B:129:0x02b8, B:131:0x02df, B:132:0x02e8, B:134:0x0312, B:135:0x031b, B:137:0x0321, B:138:0x0326, B:143:0x0331, B:144:0x0334, B:146:0x033a, B:147:0x0353, B:149:0x0368, B:151:0x036e, B:153:0x0376, B:155:0x037c, B:157:0x038c, B:159:0x0392, B:163:0x03a7, B:164:0x03a9, B:166:0x03af, B:169:0x03b7, B:171:0x03c3, B:173:0x03c9, B:174:0x03cc, B:176:0x03d6, B:178:0x03e2, B:180:0x03e8, B:183:0x03f2, B:184:0x03f7, B:186:0x03fd, B:187:0x0404, B:189:0x0414, B:191:0x041c, B:193:0x0422, B:206:0x044a, B:208:0x044e, B:209:0x0457, B:210:0x045c, B:212:0x0471, B:213:0x047e, B:214:0x0484, B:216:0x04a0, B:219:0x04a3, B:220:0x04a4, B:196:0x042c, B:197:0x0430, B:199:0x0436, B:221:0x04a5, B:223:0x04ab, B:225:0x04b1, B:14:0x0049, B:73:0x01c1, B:75:0x01da, B:76:0x01dd, B:78:0x01e6, B:82:0x01ef, B:84:0x01f5, B:86:0x01fb, B:88:0x0205, B:90:0x020d, B:91:0x0210, B:93:0x0216, B:95:0x021c, B:97:0x0222, B:99:0x0228, B:100:0x022b, B:102:0x0231, B:104:0x0237, B:106:0x023d, B:107:0x0240, B:109:0x0246, B:111:0x024c, B:112:0x0250, B:114:0x0256, B:116:0x025c, B:118:0x0262, B:119:0x0266, B:122:0x02a8, B:17:0x005a, B:67:0x017a, B:70:0x01bb, B:20:0x006f, B:49:0x0112, B:51:0x011b, B:53:0x0121, B:56:0x012e, B:58:0x0136, B:60:0x013f, B:63:0x0172, B:226:0x04bd, B:23:0x0078, B:37:0x00b9, B:39:0x00cb, B:42:0x00db, B:44:0x00e1, B:46:0x00e7, B:227:0x04ef, B:26:0x0082, B:33:0x00a6, B:29:0x009f, B:215:0x0485), top: B:244:0x000e, inners: #0 }] */
    /* JADX WARN: Code duplicated, block: B:137:0x0321 A[Catch: Exception -> 0x003a, TryCatch #1 {Exception -> 0x003a, blocks: (B:9:0x0035, B:126:0x02af, B:128:0x02b5, B:129:0x02b8, B:131:0x02df, B:132:0x02e8, B:134:0x0312, B:135:0x031b, B:137:0x0321, B:138:0x0326, B:143:0x0331, B:144:0x0334, B:146:0x033a, B:147:0x0353, B:149:0x0368, B:151:0x036e, B:153:0x0376, B:155:0x037c, B:157:0x038c, B:159:0x0392, B:163:0x03a7, B:164:0x03a9, B:166:0x03af, B:169:0x03b7, B:171:0x03c3, B:173:0x03c9, B:174:0x03cc, B:176:0x03d6, B:178:0x03e2, B:180:0x03e8, B:183:0x03f2, B:184:0x03f7, B:186:0x03fd, B:187:0x0404, B:189:0x0414, B:191:0x041c, B:193:0x0422, B:206:0x044a, B:208:0x044e, B:209:0x0457, B:210:0x045c, B:212:0x0471, B:213:0x047e, B:214:0x0484, B:216:0x04a0, B:219:0x04a3, B:220:0x04a4, B:196:0x042c, B:197:0x0430, B:199:0x0436, B:221:0x04a5, B:223:0x04ab, B:225:0x04b1, B:14:0x0049, B:73:0x01c1, B:75:0x01da, B:76:0x01dd, B:78:0x01e6, B:82:0x01ef, B:84:0x01f5, B:86:0x01fb, B:88:0x0205, B:90:0x020d, B:91:0x0210, B:93:0x0216, B:95:0x021c, B:97:0x0222, B:99:0x0228, B:100:0x022b, B:102:0x0231, B:104:0x0237, B:106:0x023d, B:107:0x0240, B:109:0x0246, B:111:0x024c, B:112:0x0250, B:114:0x0256, B:116:0x025c, B:118:0x0262, B:119:0x0266, B:122:0x02a8, B:17:0x005a, B:67:0x017a, B:70:0x01bb, B:20:0x006f, B:49:0x0112, B:51:0x011b, B:53:0x0121, B:56:0x012e, B:58:0x0136, B:60:0x013f, B:63:0x0172, B:226:0x04bd, B:23:0x0078, B:37:0x00b9, B:39:0x00cb, B:42:0x00db, B:44:0x00e1, B:46:0x00e7, B:227:0x04ef, B:26:0x0082, B:33:0x00a6, B:29:0x009f, B:215:0x0485), top: B:244:0x000e, inners: #0 }] */
    /* JADX WARN: Code duplicated, block: B:140:0x032c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:141:0x032e  */
    /* JADX WARN: Code duplicated, block: B:142:0x0330  */
    /* JADX WARN: Code duplicated, block: B:146:0x033a A[Catch: Exception -> 0x003a, TryCatch #1 {Exception -> 0x003a, blocks: (B:9:0x0035, B:126:0x02af, B:128:0x02b5, B:129:0x02b8, B:131:0x02df, B:132:0x02e8, B:134:0x0312, B:135:0x031b, B:137:0x0321, B:138:0x0326, B:143:0x0331, B:144:0x0334, B:146:0x033a, B:147:0x0353, B:149:0x0368, B:151:0x036e, B:153:0x0376, B:155:0x037c, B:157:0x038c, B:159:0x0392, B:163:0x03a7, B:164:0x03a9, B:166:0x03af, B:169:0x03b7, B:171:0x03c3, B:173:0x03c9, B:174:0x03cc, B:176:0x03d6, B:178:0x03e2, B:180:0x03e8, B:183:0x03f2, B:184:0x03f7, B:186:0x03fd, B:187:0x0404, B:189:0x0414, B:191:0x041c, B:193:0x0422, B:206:0x044a, B:208:0x044e, B:209:0x0457, B:210:0x045c, B:212:0x0471, B:213:0x047e, B:214:0x0484, B:216:0x04a0, B:219:0x04a3, B:220:0x04a4, B:196:0x042c, B:197:0x0430, B:199:0x0436, B:221:0x04a5, B:223:0x04ab, B:225:0x04b1, B:14:0x0049, B:73:0x01c1, B:75:0x01da, B:76:0x01dd, B:78:0x01e6, B:82:0x01ef, B:84:0x01f5, B:86:0x01fb, B:88:0x0205, B:90:0x020d, B:91:0x0210, B:93:0x0216, B:95:0x021c, B:97:0x0222, B:99:0x0228, B:100:0x022b, B:102:0x0231, B:104:0x0237, B:106:0x023d, B:107:0x0240, B:109:0x0246, B:111:0x024c, B:112:0x0250, B:114:0x0256, B:116:0x025c, B:118:0x0262, B:119:0x0266, B:122:0x02a8, B:17:0x005a, B:67:0x017a, B:70:0x01bb, B:20:0x006f, B:49:0x0112, B:51:0x011b, B:53:0x0121, B:56:0x012e, B:58:0x0136, B:60:0x013f, B:63:0x0172, B:226:0x04bd, B:23:0x0078, B:37:0x00b9, B:39:0x00cb, B:42:0x00db, B:44:0x00e1, B:46:0x00e7, B:227:0x04ef, B:26:0x0082, B:33:0x00a6, B:29:0x009f, B:215:0x0485), top: B:244:0x000e, inners: #0 }] */
    /* JADX WARN: Code duplicated, block: B:149:0x0368 A[Catch: Exception -> 0x003a, TryCatch #1 {Exception -> 0x003a, blocks: (B:9:0x0035, B:126:0x02af, B:128:0x02b5, B:129:0x02b8, B:131:0x02df, B:132:0x02e8, B:134:0x0312, B:135:0x031b, B:137:0x0321, B:138:0x0326, B:143:0x0331, B:144:0x0334, B:146:0x033a, B:147:0x0353, B:149:0x0368, B:151:0x036e, B:153:0x0376, B:155:0x037c, B:157:0x038c, B:159:0x0392, B:163:0x03a7, B:164:0x03a9, B:166:0x03af, B:169:0x03b7, B:171:0x03c3, B:173:0x03c9, B:174:0x03cc, B:176:0x03d6, B:178:0x03e2, B:180:0x03e8, B:183:0x03f2, B:184:0x03f7, B:186:0x03fd, B:187:0x0404, B:189:0x0414, B:191:0x041c, B:193:0x0422, B:206:0x044a, B:208:0x044e, B:209:0x0457, B:210:0x045c, B:212:0x0471, B:213:0x047e, B:214:0x0484, B:216:0x04a0, B:219:0x04a3, B:220:0x04a4, B:196:0x042c, B:197:0x0430, B:199:0x0436, B:221:0x04a5, B:223:0x04ab, B:225:0x04b1, B:14:0x0049, B:73:0x01c1, B:75:0x01da, B:76:0x01dd, B:78:0x01e6, B:82:0x01ef, B:84:0x01f5, B:86:0x01fb, B:88:0x0205, B:90:0x020d, B:91:0x0210, B:93:0x0216, B:95:0x021c, B:97:0x0222, B:99:0x0228, B:100:0x022b, B:102:0x0231, B:104:0x0237, B:106:0x023d, B:107:0x0240, B:109:0x0246, B:111:0x024c, B:112:0x0250, B:114:0x0256, B:116:0x025c, B:118:0x0262, B:119:0x0266, B:122:0x02a8, B:17:0x005a, B:67:0x017a, B:70:0x01bb, B:20:0x006f, B:49:0x0112, B:51:0x011b, B:53:0x0121, B:56:0x012e, B:58:0x0136, B:60:0x013f, B:63:0x0172, B:226:0x04bd, B:23:0x0078, B:37:0x00b9, B:39:0x00cb, B:42:0x00db, B:44:0x00e1, B:46:0x00e7, B:227:0x04ef, B:26:0x0082, B:33:0x00a6, B:29:0x009f, B:215:0x0485), top: B:244:0x000e, inners: #0 }] */
    /* JADX WARN: Code duplicated, block: B:150:0x036d  */
    /* JADX WARN: Code duplicated, block: B:153:0x0376 A[Catch: Exception -> 0x003a, TryCatch #1 {Exception -> 0x003a, blocks: (B:9:0x0035, B:126:0x02af, B:128:0x02b5, B:129:0x02b8, B:131:0x02df, B:132:0x02e8, B:134:0x0312, B:135:0x031b, B:137:0x0321, B:138:0x0326, B:143:0x0331, B:144:0x0334, B:146:0x033a, B:147:0x0353, B:149:0x0368, B:151:0x036e, B:153:0x0376, B:155:0x037c, B:157:0x038c, B:159:0x0392, B:163:0x03a7, B:164:0x03a9, B:166:0x03af, B:169:0x03b7, B:171:0x03c3, B:173:0x03c9, B:174:0x03cc, B:176:0x03d6, B:178:0x03e2, B:180:0x03e8, B:183:0x03f2, B:184:0x03f7, B:186:0x03fd, B:187:0x0404, B:189:0x0414, B:191:0x041c, B:193:0x0422, B:206:0x044a, B:208:0x044e, B:209:0x0457, B:210:0x045c, B:212:0x0471, B:213:0x047e, B:214:0x0484, B:216:0x04a0, B:219:0x04a3, B:220:0x04a4, B:196:0x042c, B:197:0x0430, B:199:0x0436, B:221:0x04a5, B:223:0x04ab, B:225:0x04b1, B:14:0x0049, B:73:0x01c1, B:75:0x01da, B:76:0x01dd, B:78:0x01e6, B:82:0x01ef, B:84:0x01f5, B:86:0x01fb, B:88:0x0205, B:90:0x020d, B:91:0x0210, B:93:0x0216, B:95:0x021c, B:97:0x0222, B:99:0x0228, B:100:0x022b, B:102:0x0231, B:104:0x0237, B:106:0x023d, B:107:0x0240, B:109:0x0246, B:111:0x024c, B:112:0x0250, B:114:0x0256, B:116:0x025c, B:118:0x0262, B:119:0x0266, B:122:0x02a8, B:17:0x005a, B:67:0x017a, B:70:0x01bb, B:20:0x006f, B:49:0x0112, B:51:0x011b, B:53:0x0121, B:56:0x012e, B:58:0x0136, B:60:0x013f, B:63:0x0172, B:226:0x04bd, B:23:0x0078, B:37:0x00b9, B:39:0x00cb, B:42:0x00db, B:44:0x00e1, B:46:0x00e7, B:227:0x04ef, B:26:0x0082, B:33:0x00a6, B:29:0x009f, B:215:0x0485), top: B:244:0x000e, inners: #0 }] */
    /* JADX WARN: Code duplicated, block: B:157:0x038c A[Catch: Exception -> 0x003a, TryCatch #1 {Exception -> 0x003a, blocks: (B:9:0x0035, B:126:0x02af, B:128:0x02b5, B:129:0x02b8, B:131:0x02df, B:132:0x02e8, B:134:0x0312, B:135:0x031b, B:137:0x0321, B:138:0x0326, B:143:0x0331, B:144:0x0334, B:146:0x033a, B:147:0x0353, B:149:0x0368, B:151:0x036e, B:153:0x0376, B:155:0x037c, B:157:0x038c, B:159:0x0392, B:163:0x03a7, B:164:0x03a9, B:166:0x03af, B:169:0x03b7, B:171:0x03c3, B:173:0x03c9, B:174:0x03cc, B:176:0x03d6, B:178:0x03e2, B:180:0x03e8, B:183:0x03f2, B:184:0x03f7, B:186:0x03fd, B:187:0x0404, B:189:0x0414, B:191:0x041c, B:193:0x0422, B:206:0x044a, B:208:0x044e, B:209:0x0457, B:210:0x045c, B:212:0x0471, B:213:0x047e, B:214:0x0484, B:216:0x04a0, B:219:0x04a3, B:220:0x04a4, B:196:0x042c, B:197:0x0430, B:199:0x0436, B:221:0x04a5, B:223:0x04ab, B:225:0x04b1, B:14:0x0049, B:73:0x01c1, B:75:0x01da, B:76:0x01dd, B:78:0x01e6, B:82:0x01ef, B:84:0x01f5, B:86:0x01fb, B:88:0x0205, B:90:0x020d, B:91:0x0210, B:93:0x0216, B:95:0x021c, B:97:0x0222, B:99:0x0228, B:100:0x022b, B:102:0x0231, B:104:0x0237, B:106:0x023d, B:107:0x0240, B:109:0x0246, B:111:0x024c, B:112:0x0250, B:114:0x0256, B:116:0x025c, B:118:0x0262, B:119:0x0266, B:122:0x02a8, B:17:0x005a, B:67:0x017a, B:70:0x01bb, B:20:0x006f, B:49:0x0112, B:51:0x011b, B:53:0x0121, B:56:0x012e, B:58:0x0136, B:60:0x013f, B:63:0x0172, B:226:0x04bd, B:23:0x0078, B:37:0x00b9, B:39:0x00cb, B:42:0x00db, B:44:0x00e1, B:46:0x00e7, B:227:0x04ef, B:26:0x0082, B:33:0x00a6, B:29:0x009f, B:215:0x0485), top: B:244:0x000e, inners: #0 }] */
    /* JADX WARN: Code duplicated, block: B:158:0x0391  */
    /* JADX WARN: Code duplicated, block: B:161:0x03a4  */
    /* JADX WARN: Code duplicated, block: B:162:0x03a6  */
    /* JADX WARN: Code duplicated, block: B:166:0x03af A[Catch: Exception -> 0x003a, TryCatch #1 {Exception -> 0x003a, blocks: (B:9:0x0035, B:126:0x02af, B:128:0x02b5, B:129:0x02b8, B:131:0x02df, B:132:0x02e8, B:134:0x0312, B:135:0x031b, B:137:0x0321, B:138:0x0326, B:143:0x0331, B:144:0x0334, B:146:0x033a, B:147:0x0353, B:149:0x0368, B:151:0x036e, B:153:0x0376, B:155:0x037c, B:157:0x038c, B:159:0x0392, B:163:0x03a7, B:164:0x03a9, B:166:0x03af, B:169:0x03b7, B:171:0x03c3, B:173:0x03c9, B:174:0x03cc, B:176:0x03d6, B:178:0x03e2, B:180:0x03e8, B:183:0x03f2, B:184:0x03f7, B:186:0x03fd, B:187:0x0404, B:189:0x0414, B:191:0x041c, B:193:0x0422, B:206:0x044a, B:208:0x044e, B:209:0x0457, B:210:0x045c, B:212:0x0471, B:213:0x047e, B:214:0x0484, B:216:0x04a0, B:219:0x04a3, B:220:0x04a4, B:196:0x042c, B:197:0x0430, B:199:0x0436, B:221:0x04a5, B:223:0x04ab, B:225:0x04b1, B:14:0x0049, B:73:0x01c1, B:75:0x01da, B:76:0x01dd, B:78:0x01e6, B:82:0x01ef, B:84:0x01f5, B:86:0x01fb, B:88:0x0205, B:90:0x020d, B:91:0x0210, B:93:0x0216, B:95:0x021c, B:97:0x0222, B:99:0x0228, B:100:0x022b, B:102:0x0231, B:104:0x0237, B:106:0x023d, B:107:0x0240, B:109:0x0246, B:111:0x024c, B:112:0x0250, B:114:0x0256, B:116:0x025c, B:118:0x0262, B:119:0x0266, B:122:0x02a8, B:17:0x005a, B:67:0x017a, B:70:0x01bb, B:20:0x006f, B:49:0x0112, B:51:0x011b, B:53:0x0121, B:56:0x012e, B:58:0x0136, B:60:0x013f, B:63:0x0172, B:226:0x04bd, B:23:0x0078, B:37:0x00b9, B:39:0x00cb, B:42:0x00db, B:44:0x00e1, B:46:0x00e7, B:227:0x04ef, B:26:0x0082, B:33:0x00a6, B:29:0x009f, B:215:0x0485), top: B:244:0x000e, inners: #0 }] */
    /* JADX WARN: Code duplicated, block: B:167:0x03b4  */
    /* JADX WARN: Code duplicated, block: B:169:0x03b7 A[Catch: Exception -> 0x003a, TryCatch #1 {Exception -> 0x003a, blocks: (B:9:0x0035, B:126:0x02af, B:128:0x02b5, B:129:0x02b8, B:131:0x02df, B:132:0x02e8, B:134:0x0312, B:135:0x031b, B:137:0x0321, B:138:0x0326, B:143:0x0331, B:144:0x0334, B:146:0x033a, B:147:0x0353, B:149:0x0368, B:151:0x036e, B:153:0x0376, B:155:0x037c, B:157:0x038c, B:159:0x0392, B:163:0x03a7, B:164:0x03a9, B:166:0x03af, B:169:0x03b7, B:171:0x03c3, B:173:0x03c9, B:174:0x03cc, B:176:0x03d6, B:178:0x03e2, B:180:0x03e8, B:183:0x03f2, B:184:0x03f7, B:186:0x03fd, B:187:0x0404, B:189:0x0414, B:191:0x041c, B:193:0x0422, B:206:0x044a, B:208:0x044e, B:209:0x0457, B:210:0x045c, B:212:0x0471, B:213:0x047e, B:214:0x0484, B:216:0x04a0, B:219:0x04a3, B:220:0x04a4, B:196:0x042c, B:197:0x0430, B:199:0x0436, B:221:0x04a5, B:223:0x04ab, B:225:0x04b1, B:14:0x0049, B:73:0x01c1, B:75:0x01da, B:76:0x01dd, B:78:0x01e6, B:82:0x01ef, B:84:0x01f5, B:86:0x01fb, B:88:0x0205, B:90:0x020d, B:91:0x0210, B:93:0x0216, B:95:0x021c, B:97:0x0222, B:99:0x0228, B:100:0x022b, B:102:0x0231, B:104:0x0237, B:106:0x023d, B:107:0x0240, B:109:0x0246, B:111:0x024c, B:112:0x0250, B:114:0x0256, B:116:0x025c, B:118:0x0262, B:119:0x0266, B:122:0x02a8, B:17:0x005a, B:67:0x017a, B:70:0x01bb, B:20:0x006f, B:49:0x0112, B:51:0x011b, B:53:0x0121, B:56:0x012e, B:58:0x0136, B:60:0x013f, B:63:0x0172, B:226:0x04bd, B:23:0x0078, B:37:0x00b9, B:39:0x00cb, B:42:0x00db, B:44:0x00e1, B:46:0x00e7, B:227:0x04ef, B:26:0x0082, B:33:0x00a6, B:29:0x009f, B:215:0x0485), top: B:244:0x000e, inners: #0 }] */
    /* JADX WARN: Code duplicated, block: B:171:0x03c3 A[Catch: Exception -> 0x003a, TryCatch #1 {Exception -> 0x003a, blocks: (B:9:0x0035, B:126:0x02af, B:128:0x02b5, B:129:0x02b8, B:131:0x02df, B:132:0x02e8, B:134:0x0312, B:135:0x031b, B:137:0x0321, B:138:0x0326, B:143:0x0331, B:144:0x0334, B:146:0x033a, B:147:0x0353, B:149:0x0368, B:151:0x036e, B:153:0x0376, B:155:0x037c, B:157:0x038c, B:159:0x0392, B:163:0x03a7, B:164:0x03a9, B:166:0x03af, B:169:0x03b7, B:171:0x03c3, B:173:0x03c9, B:174:0x03cc, B:176:0x03d6, B:178:0x03e2, B:180:0x03e8, B:183:0x03f2, B:184:0x03f7, B:186:0x03fd, B:187:0x0404, B:189:0x0414, B:191:0x041c, B:193:0x0422, B:206:0x044a, B:208:0x044e, B:209:0x0457, B:210:0x045c, B:212:0x0471, B:213:0x047e, B:214:0x0484, B:216:0x04a0, B:219:0x04a3, B:220:0x04a4, B:196:0x042c, B:197:0x0430, B:199:0x0436, B:221:0x04a5, B:223:0x04ab, B:225:0x04b1, B:14:0x0049, B:73:0x01c1, B:75:0x01da, B:76:0x01dd, B:78:0x01e6, B:82:0x01ef, B:84:0x01f5, B:86:0x01fb, B:88:0x0205, B:90:0x020d, B:91:0x0210, B:93:0x0216, B:95:0x021c, B:97:0x0222, B:99:0x0228, B:100:0x022b, B:102:0x0231, B:104:0x0237, B:106:0x023d, B:107:0x0240, B:109:0x0246, B:111:0x024c, B:112:0x0250, B:114:0x0256, B:116:0x025c, B:118:0x0262, B:119:0x0266, B:122:0x02a8, B:17:0x005a, B:67:0x017a, B:70:0x01bb, B:20:0x006f, B:49:0x0112, B:51:0x011b, B:53:0x0121, B:56:0x012e, B:58:0x0136, B:60:0x013f, B:63:0x0172, B:226:0x04bd, B:23:0x0078, B:37:0x00b9, B:39:0x00cb, B:42:0x00db, B:44:0x00e1, B:46:0x00e7, B:227:0x04ef, B:26:0x0082, B:33:0x00a6, B:29:0x009f, B:215:0x0485), top: B:244:0x000e, inners: #0 }] */
    /* JADX WARN: Code duplicated, block: B:172:0x03c8  */
    /* JADX WARN: Code duplicated, block: B:176:0x03d6 A[Catch: Exception -> 0x003a, TryCatch #1 {Exception -> 0x003a, blocks: (B:9:0x0035, B:126:0x02af, B:128:0x02b5, B:129:0x02b8, B:131:0x02df, B:132:0x02e8, B:134:0x0312, B:135:0x031b, B:137:0x0321, B:138:0x0326, B:143:0x0331, B:144:0x0334, B:146:0x033a, B:147:0x0353, B:149:0x0368, B:151:0x036e, B:153:0x0376, B:155:0x037c, B:157:0x038c, B:159:0x0392, B:163:0x03a7, B:164:0x03a9, B:166:0x03af, B:169:0x03b7, B:171:0x03c3, B:173:0x03c9, B:174:0x03cc, B:176:0x03d6, B:178:0x03e2, B:180:0x03e8, B:183:0x03f2, B:184:0x03f7, B:186:0x03fd, B:187:0x0404, B:189:0x0414, B:191:0x041c, B:193:0x0422, B:206:0x044a, B:208:0x044e, B:209:0x0457, B:210:0x045c, B:212:0x0471, B:213:0x047e, B:214:0x0484, B:216:0x04a0, B:219:0x04a3, B:220:0x04a4, B:196:0x042c, B:197:0x0430, B:199:0x0436, B:221:0x04a5, B:223:0x04ab, B:225:0x04b1, B:14:0x0049, B:73:0x01c1, B:75:0x01da, B:76:0x01dd, B:78:0x01e6, B:82:0x01ef, B:84:0x01f5, B:86:0x01fb, B:88:0x0205, B:90:0x020d, B:91:0x0210, B:93:0x0216, B:95:0x021c, B:97:0x0222, B:99:0x0228, B:100:0x022b, B:102:0x0231, B:104:0x0237, B:106:0x023d, B:107:0x0240, B:109:0x0246, B:111:0x024c, B:112:0x0250, B:114:0x0256, B:116:0x025c, B:118:0x0262, B:119:0x0266, B:122:0x02a8, B:17:0x005a, B:67:0x017a, B:70:0x01bb, B:20:0x006f, B:49:0x0112, B:51:0x011b, B:53:0x0121, B:56:0x012e, B:58:0x0136, B:60:0x013f, B:63:0x0172, B:226:0x04bd, B:23:0x0078, B:37:0x00b9, B:39:0x00cb, B:42:0x00db, B:44:0x00e1, B:46:0x00e7, B:227:0x04ef, B:26:0x0082, B:33:0x00a6, B:29:0x009f, B:215:0x0485), top: B:244:0x000e, inners: #0 }] */
    /* JADX WARN: Code duplicated, block: B:180:0x03e8 A[Catch: Exception -> 0x003a, TryCatch #1 {Exception -> 0x003a, blocks: (B:9:0x0035, B:126:0x02af, B:128:0x02b5, B:129:0x02b8, B:131:0x02df, B:132:0x02e8, B:134:0x0312, B:135:0x031b, B:137:0x0321, B:138:0x0326, B:143:0x0331, B:144:0x0334, B:146:0x033a, B:147:0x0353, B:149:0x0368, B:151:0x036e, B:153:0x0376, B:155:0x037c, B:157:0x038c, B:159:0x0392, B:163:0x03a7, B:164:0x03a9, B:166:0x03af, B:169:0x03b7, B:171:0x03c3, B:173:0x03c9, B:174:0x03cc, B:176:0x03d6, B:178:0x03e2, B:180:0x03e8, B:183:0x03f2, B:184:0x03f7, B:186:0x03fd, B:187:0x0404, B:189:0x0414, B:191:0x041c, B:193:0x0422, B:206:0x044a, B:208:0x044e, B:209:0x0457, B:210:0x045c, B:212:0x0471, B:213:0x047e, B:214:0x0484, B:216:0x04a0, B:219:0x04a3, B:220:0x04a4, B:196:0x042c, B:197:0x0430, B:199:0x0436, B:221:0x04a5, B:223:0x04ab, B:225:0x04b1, B:14:0x0049, B:73:0x01c1, B:75:0x01da, B:76:0x01dd, B:78:0x01e6, B:82:0x01ef, B:84:0x01f5, B:86:0x01fb, B:88:0x0205, B:90:0x020d, B:91:0x0210, B:93:0x0216, B:95:0x021c, B:97:0x0222, B:99:0x0228, B:100:0x022b, B:102:0x0231, B:104:0x0237, B:106:0x023d, B:107:0x0240, B:109:0x0246, B:111:0x024c, B:112:0x0250, B:114:0x0256, B:116:0x025c, B:118:0x0262, B:119:0x0266, B:122:0x02a8, B:17:0x005a, B:67:0x017a, B:70:0x01bb, B:20:0x006f, B:49:0x0112, B:51:0x011b, B:53:0x0121, B:56:0x012e, B:58:0x0136, B:60:0x013f, B:63:0x0172, B:226:0x04bd, B:23:0x0078, B:37:0x00b9, B:39:0x00cb, B:42:0x00db, B:44:0x00e1, B:46:0x00e7, B:227:0x04ef, B:26:0x0082, B:33:0x00a6, B:29:0x009f, B:215:0x0485), top: B:244:0x000e, inners: #0 }] */
    /* JADX WARN: Code duplicated, block: B:182:0x03f0  */
    /* JADX WARN: Code duplicated, block: B:186:0x03fd A[Catch: Exception -> 0x003a, TryCatch #1 {Exception -> 0x003a, blocks: (B:9:0x0035, B:126:0x02af, B:128:0x02b5, B:129:0x02b8, B:131:0x02df, B:132:0x02e8, B:134:0x0312, B:135:0x031b, B:137:0x0321, B:138:0x0326, B:143:0x0331, B:144:0x0334, B:146:0x033a, B:147:0x0353, B:149:0x0368, B:151:0x036e, B:153:0x0376, B:155:0x037c, B:157:0x038c, B:159:0x0392, B:163:0x03a7, B:164:0x03a9, B:166:0x03af, B:169:0x03b7, B:171:0x03c3, B:173:0x03c9, B:174:0x03cc, B:176:0x03d6, B:178:0x03e2, B:180:0x03e8, B:183:0x03f2, B:184:0x03f7, B:186:0x03fd, B:187:0x0404, B:189:0x0414, B:191:0x041c, B:193:0x0422, B:206:0x044a, B:208:0x044e, B:209:0x0457, B:210:0x045c, B:212:0x0471, B:213:0x047e, B:214:0x0484, B:216:0x04a0, B:219:0x04a3, B:220:0x04a4, B:196:0x042c, B:197:0x0430, B:199:0x0436, B:221:0x04a5, B:223:0x04ab, B:225:0x04b1, B:14:0x0049, B:73:0x01c1, B:75:0x01da, B:76:0x01dd, B:78:0x01e6, B:82:0x01ef, B:84:0x01f5, B:86:0x01fb, B:88:0x0205, B:90:0x020d, B:91:0x0210, B:93:0x0216, B:95:0x021c, B:97:0x0222, B:99:0x0228, B:100:0x022b, B:102:0x0231, B:104:0x0237, B:106:0x023d, B:107:0x0240, B:109:0x0246, B:111:0x024c, B:112:0x0250, B:114:0x0256, B:116:0x025c, B:118:0x0262, B:119:0x0266, B:122:0x02a8, B:17:0x005a, B:67:0x017a, B:70:0x01bb, B:20:0x006f, B:49:0x0112, B:51:0x011b, B:53:0x0121, B:56:0x012e, B:58:0x0136, B:60:0x013f, B:63:0x0172, B:226:0x04bd, B:23:0x0078, B:37:0x00b9, B:39:0x00cb, B:42:0x00db, B:44:0x00e1, B:46:0x00e7, B:227:0x04ef, B:26:0x0082, B:33:0x00a6, B:29:0x009f, B:215:0x0485), top: B:244:0x000e, inners: #0 }] */
    /* JADX WARN: Code duplicated, block: B:189:0x0414 A[Catch: Exception -> 0x003a, TryCatch #1 {Exception -> 0x003a, blocks: (B:9:0x0035, B:126:0x02af, B:128:0x02b5, B:129:0x02b8, B:131:0x02df, B:132:0x02e8, B:134:0x0312, B:135:0x031b, B:137:0x0321, B:138:0x0326, B:143:0x0331, B:144:0x0334, B:146:0x033a, B:147:0x0353, B:149:0x0368, B:151:0x036e, B:153:0x0376, B:155:0x037c, B:157:0x038c, B:159:0x0392, B:163:0x03a7, B:164:0x03a9, B:166:0x03af, B:169:0x03b7, B:171:0x03c3, B:173:0x03c9, B:174:0x03cc, B:176:0x03d6, B:178:0x03e2, B:180:0x03e8, B:183:0x03f2, B:184:0x03f7, B:186:0x03fd, B:187:0x0404, B:189:0x0414, B:191:0x041c, B:193:0x0422, B:206:0x044a, B:208:0x044e, B:209:0x0457, B:210:0x045c, B:212:0x0471, B:213:0x047e, B:214:0x0484, B:216:0x04a0, B:219:0x04a3, B:220:0x04a4, B:196:0x042c, B:197:0x0430, B:199:0x0436, B:221:0x04a5, B:223:0x04ab, B:225:0x04b1, B:14:0x0049, B:73:0x01c1, B:75:0x01da, B:76:0x01dd, B:78:0x01e6, B:82:0x01ef, B:84:0x01f5, B:86:0x01fb, B:88:0x0205, B:90:0x020d, B:91:0x0210, B:93:0x0216, B:95:0x021c, B:97:0x0222, B:99:0x0228, B:100:0x022b, B:102:0x0231, B:104:0x0237, B:106:0x023d, B:107:0x0240, B:109:0x0246, B:111:0x024c, B:112:0x0250, B:114:0x0256, B:116:0x025c, B:118:0x0262, B:119:0x0266, B:122:0x02a8, B:17:0x005a, B:67:0x017a, B:70:0x01bb, B:20:0x006f, B:49:0x0112, B:51:0x011b, B:53:0x0121, B:56:0x012e, B:58:0x0136, B:60:0x013f, B:63:0x0172, B:226:0x04bd, B:23:0x0078, B:37:0x00b9, B:39:0x00cb, B:42:0x00db, B:44:0x00e1, B:46:0x00e7, B:227:0x04ef, B:26:0x0082, B:33:0x00a6, B:29:0x009f, B:215:0x0485), top: B:244:0x000e, inners: #0 }] */
    /* JADX WARN: Code duplicated, block: B:203:0x0445  */
    /* JADX WARN: Code duplicated, block: B:206:0x044a A[Catch: Exception -> 0x003a, TRY_ENTER, TryCatch #1 {Exception -> 0x003a, blocks: (B:9:0x0035, B:126:0x02af, B:128:0x02b5, B:129:0x02b8, B:131:0x02df, B:132:0x02e8, B:134:0x0312, B:135:0x031b, B:137:0x0321, B:138:0x0326, B:143:0x0331, B:144:0x0334, B:146:0x033a, B:147:0x0353, B:149:0x0368, B:151:0x036e, B:153:0x0376, B:155:0x037c, B:157:0x038c, B:159:0x0392, B:163:0x03a7, B:164:0x03a9, B:166:0x03af, B:169:0x03b7, B:171:0x03c3, B:173:0x03c9, B:174:0x03cc, B:176:0x03d6, B:178:0x03e2, B:180:0x03e8, B:183:0x03f2, B:184:0x03f7, B:186:0x03fd, B:187:0x0404, B:189:0x0414, B:191:0x041c, B:193:0x0422, B:206:0x044a, B:208:0x044e, B:209:0x0457, B:210:0x045c, B:212:0x0471, B:213:0x047e, B:214:0x0484, B:216:0x04a0, B:219:0x04a3, B:220:0x04a4, B:196:0x042c, B:197:0x0430, B:199:0x0436, B:221:0x04a5, B:223:0x04ab, B:225:0x04b1, B:14:0x0049, B:73:0x01c1, B:75:0x01da, B:76:0x01dd, B:78:0x01e6, B:82:0x01ef, B:84:0x01f5, B:86:0x01fb, B:88:0x0205, B:90:0x020d, B:91:0x0210, B:93:0x0216, B:95:0x021c, B:97:0x0222, B:99:0x0228, B:100:0x022b, B:102:0x0231, B:104:0x0237, B:106:0x023d, B:107:0x0240, B:109:0x0246, B:111:0x024c, B:112:0x0250, B:114:0x0256, B:116:0x025c, B:118:0x0262, B:119:0x0266, B:122:0x02a8, B:17:0x005a, B:67:0x017a, B:70:0x01bb, B:20:0x006f, B:49:0x0112, B:51:0x011b, B:53:0x0121, B:56:0x012e, B:58:0x0136, B:60:0x013f, B:63:0x0172, B:226:0x04bd, B:23:0x0078, B:37:0x00b9, B:39:0x00cb, B:42:0x00db, B:44:0x00e1, B:46:0x00e7, B:227:0x04ef, B:26:0x0082, B:33:0x00a6, B:29:0x009f, B:215:0x0485), top: B:244:0x000e, inners: #0 }] */
    /* JADX WARN: Code duplicated, block: B:208:0x044e A[Catch: Exception -> 0x003a, TryCatch #1 {Exception -> 0x003a, blocks: (B:9:0x0035, B:126:0x02af, B:128:0x02b5, B:129:0x02b8, B:131:0x02df, B:132:0x02e8, B:134:0x0312, B:135:0x031b, B:137:0x0321, B:138:0x0326, B:143:0x0331, B:144:0x0334, B:146:0x033a, B:147:0x0353, B:149:0x0368, B:151:0x036e, B:153:0x0376, B:155:0x037c, B:157:0x038c, B:159:0x0392, B:163:0x03a7, B:164:0x03a9, B:166:0x03af, B:169:0x03b7, B:171:0x03c3, B:173:0x03c9, B:174:0x03cc, B:176:0x03d6, B:178:0x03e2, B:180:0x03e8, B:183:0x03f2, B:184:0x03f7, B:186:0x03fd, B:187:0x0404, B:189:0x0414, B:191:0x041c, B:193:0x0422, B:206:0x044a, B:208:0x044e, B:209:0x0457, B:210:0x045c, B:212:0x0471, B:213:0x047e, B:214:0x0484, B:216:0x04a0, B:219:0x04a3, B:220:0x04a4, B:196:0x042c, B:197:0x0430, B:199:0x0436, B:221:0x04a5, B:223:0x04ab, B:225:0x04b1, B:14:0x0049, B:73:0x01c1, B:75:0x01da, B:76:0x01dd, B:78:0x01e6, B:82:0x01ef, B:84:0x01f5, B:86:0x01fb, B:88:0x0205, B:90:0x020d, B:91:0x0210, B:93:0x0216, B:95:0x021c, B:97:0x0222, B:99:0x0228, B:100:0x022b, B:102:0x0231, B:104:0x0237, B:106:0x023d, B:107:0x0240, B:109:0x0246, B:111:0x024c, B:112:0x0250, B:114:0x0256, B:116:0x025c, B:118:0x0262, B:119:0x0266, B:122:0x02a8, B:17:0x005a, B:67:0x017a, B:70:0x01bb, B:20:0x006f, B:49:0x0112, B:51:0x011b, B:53:0x0121, B:56:0x012e, B:58:0x0136, B:60:0x013f, B:63:0x0172, B:226:0x04bd, B:23:0x0078, B:37:0x00b9, B:39:0x00cb, B:42:0x00db, B:44:0x00e1, B:46:0x00e7, B:227:0x04ef, B:26:0x0082, B:33:0x00a6, B:29:0x009f, B:215:0x0485), top: B:244:0x000e, inners: #0 }] */
    /* JADX WARN: Code duplicated, block: B:210:0x045c A[Catch: Exception -> 0x003a, TryCatch #1 {Exception -> 0x003a, blocks: (B:9:0x0035, B:126:0x02af, B:128:0x02b5, B:129:0x02b8, B:131:0x02df, B:132:0x02e8, B:134:0x0312, B:135:0x031b, B:137:0x0321, B:138:0x0326, B:143:0x0331, B:144:0x0334, B:146:0x033a, B:147:0x0353, B:149:0x0368, B:151:0x036e, B:153:0x0376, B:155:0x037c, B:157:0x038c, B:159:0x0392, B:163:0x03a7, B:164:0x03a9, B:166:0x03af, B:169:0x03b7, B:171:0x03c3, B:173:0x03c9, B:174:0x03cc, B:176:0x03d6, B:178:0x03e2, B:180:0x03e8, B:183:0x03f2, B:184:0x03f7, B:186:0x03fd, B:187:0x0404, B:189:0x0414, B:191:0x041c, B:193:0x0422, B:206:0x044a, B:208:0x044e, B:209:0x0457, B:210:0x045c, B:212:0x0471, B:213:0x047e, B:214:0x0484, B:216:0x04a0, B:219:0x04a3, B:220:0x04a4, B:196:0x042c, B:197:0x0430, B:199:0x0436, B:221:0x04a5, B:223:0x04ab, B:225:0x04b1, B:14:0x0049, B:73:0x01c1, B:75:0x01da, B:76:0x01dd, B:78:0x01e6, B:82:0x01ef, B:84:0x01f5, B:86:0x01fb, B:88:0x0205, B:90:0x020d, B:91:0x0210, B:93:0x0216, B:95:0x021c, B:97:0x0222, B:99:0x0228, B:100:0x022b, B:102:0x0231, B:104:0x0237, B:106:0x023d, B:107:0x0240, B:109:0x0246, B:111:0x024c, B:112:0x0250, B:114:0x0256, B:116:0x025c, B:118:0x0262, B:119:0x0266, B:122:0x02a8, B:17:0x005a, B:67:0x017a, B:70:0x01bb, B:20:0x006f, B:49:0x0112, B:51:0x011b, B:53:0x0121, B:56:0x012e, B:58:0x0136, B:60:0x013f, B:63:0x0172, B:226:0x04bd, B:23:0x0078, B:37:0x00b9, B:39:0x00cb, B:42:0x00db, B:44:0x00e1, B:46:0x00e7, B:227:0x04ef, B:26:0x0082, B:33:0x00a6, B:29:0x009f, B:215:0x0485), top: B:244:0x000e, inners: #0 }] */
    /* JADX WARN: Code duplicated, block: B:212:0x0471 A[Catch: Exception -> 0x003a, TryCatch #1 {Exception -> 0x003a, blocks: (B:9:0x0035, B:126:0x02af, B:128:0x02b5, B:129:0x02b8, B:131:0x02df, B:132:0x02e8, B:134:0x0312, B:135:0x031b, B:137:0x0321, B:138:0x0326, B:143:0x0331, B:144:0x0334, B:146:0x033a, B:147:0x0353, B:149:0x0368, B:151:0x036e, B:153:0x0376, B:155:0x037c, B:157:0x038c, B:159:0x0392, B:163:0x03a7, B:164:0x03a9, B:166:0x03af, B:169:0x03b7, B:171:0x03c3, B:173:0x03c9, B:174:0x03cc, B:176:0x03d6, B:178:0x03e2, B:180:0x03e8, B:183:0x03f2, B:184:0x03f7, B:186:0x03fd, B:187:0x0404, B:189:0x0414, B:191:0x041c, B:193:0x0422, B:206:0x044a, B:208:0x044e, B:209:0x0457, B:210:0x045c, B:212:0x0471, B:213:0x047e, B:214:0x0484, B:216:0x04a0, B:219:0x04a3, B:220:0x04a4, B:196:0x042c, B:197:0x0430, B:199:0x0436, B:221:0x04a5, B:223:0x04ab, B:225:0x04b1, B:14:0x0049, B:73:0x01c1, B:75:0x01da, B:76:0x01dd, B:78:0x01e6, B:82:0x01ef, B:84:0x01f5, B:86:0x01fb, B:88:0x0205, B:90:0x020d, B:91:0x0210, B:93:0x0216, B:95:0x021c, B:97:0x0222, B:99:0x0228, B:100:0x022b, B:102:0x0231, B:104:0x0237, B:106:0x023d, B:107:0x0240, B:109:0x0246, B:111:0x024c, B:112:0x0250, B:114:0x0256, B:116:0x025c, B:118:0x0262, B:119:0x0266, B:122:0x02a8, B:17:0x005a, B:67:0x017a, B:70:0x01bb, B:20:0x006f, B:49:0x0112, B:51:0x011b, B:53:0x0121, B:56:0x012e, B:58:0x0136, B:60:0x013f, B:63:0x0172, B:226:0x04bd, B:23:0x0078, B:37:0x00b9, B:39:0x00cb, B:42:0x00db, B:44:0x00e1, B:46:0x00e7, B:227:0x04ef, B:26:0x0082, B:33:0x00a6, B:29:0x009f, B:215:0x0485), top: B:244:0x000e, inners: #0 }] */
    /* JADX WARN: Code duplicated, block: B:223:0x04ab A[Catch: Exception -> 0x003a, TryCatch #1 {Exception -> 0x003a, blocks: (B:9:0x0035, B:126:0x02af, B:128:0x02b5, B:129:0x02b8, B:131:0x02df, B:132:0x02e8, B:134:0x0312, B:135:0x031b, B:137:0x0321, B:138:0x0326, B:143:0x0331, B:144:0x0334, B:146:0x033a, B:147:0x0353, B:149:0x0368, B:151:0x036e, B:153:0x0376, B:155:0x037c, B:157:0x038c, B:159:0x0392, B:163:0x03a7, B:164:0x03a9, B:166:0x03af, B:169:0x03b7, B:171:0x03c3, B:173:0x03c9, B:174:0x03cc, B:176:0x03d6, B:178:0x03e2, B:180:0x03e8, B:183:0x03f2, B:184:0x03f7, B:186:0x03fd, B:187:0x0404, B:189:0x0414, B:191:0x041c, B:193:0x0422, B:206:0x044a, B:208:0x044e, B:209:0x0457, B:210:0x045c, B:212:0x0471, B:213:0x047e, B:214:0x0484, B:216:0x04a0, B:219:0x04a3, B:220:0x04a4, B:196:0x042c, B:197:0x0430, B:199:0x0436, B:221:0x04a5, B:223:0x04ab, B:225:0x04b1, B:14:0x0049, B:73:0x01c1, B:75:0x01da, B:76:0x01dd, B:78:0x01e6, B:82:0x01ef, B:84:0x01f5, B:86:0x01fb, B:88:0x0205, B:90:0x020d, B:91:0x0210, B:93:0x0216, B:95:0x021c, B:97:0x0222, B:99:0x0228, B:100:0x022b, B:102:0x0231, B:104:0x0237, B:106:0x023d, B:107:0x0240, B:109:0x0246, B:111:0x024c, B:112:0x0250, B:114:0x0256, B:116:0x025c, B:118:0x0262, B:119:0x0266, B:122:0x02a8, B:17:0x005a, B:67:0x017a, B:70:0x01bb, B:20:0x006f, B:49:0x0112, B:51:0x011b, B:53:0x0121, B:56:0x012e, B:58:0x0136, B:60:0x013f, B:63:0x0172, B:226:0x04bd, B:23:0x0078, B:37:0x00b9, B:39:0x00cb, B:42:0x00db, B:44:0x00e1, B:46:0x00e7, B:227:0x04ef, B:26:0x0082, B:33:0x00a6, B:29:0x009f, B:215:0x0485), top: B:244:0x000e, inners: #0 }] */
    /* JADX WARN: Code duplicated, block: B:237:0x0552 A[PHI: r0
      0x0552: PHI (r0v8 java.lang.Object) = (r0v7 java.lang.Object), (r0v85 java.lang.Object) binds: [B:235:0x054f, B:7:0x0020] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:242:0x0485 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:49:0x0112 A[Catch: Exception -> 0x003a, PHI: r0 r1
      0x0112: PHI (r0v24 com.newleaf.app.android.victor.base.BaseResp) = 
      (r0v19 com.newleaf.app.android.victor.base.BaseResp)
      (r0v19 com.newleaf.app.android.victor.base.BaseResp)
      (r0v19 com.newleaf.app.android.victor.base.BaseResp)
      (r0v38 com.newleaf.app.android.victor.base.BaseResp)
     binds: [B:43:0x00df, B:45:0x00e5, B:47:0x010e, B:20:0x006f] A[DONT_GENERATE, DONT_INLINE]
      0x0112: PHI (r1v14 java.lang.String) = (r1v12 java.lang.String), (r1v12 java.lang.String), (r1v12 java.lang.String), (r1v22 java.lang.String) binds: [B:43:0x00df, B:45:0x00e5, B:47:0x010e, B:20:0x006f] A[DONT_GENERATE, DONT_INLINE], TryCatch #1 {Exception -> 0x003a, blocks: (B:9:0x0035, B:126:0x02af, B:128:0x02b5, B:129:0x02b8, B:131:0x02df, B:132:0x02e8, B:134:0x0312, B:135:0x031b, B:137:0x0321, B:138:0x0326, B:143:0x0331, B:144:0x0334, B:146:0x033a, B:147:0x0353, B:149:0x0368, B:151:0x036e, B:153:0x0376, B:155:0x037c, B:157:0x038c, B:159:0x0392, B:163:0x03a7, B:164:0x03a9, B:166:0x03af, B:169:0x03b7, B:171:0x03c3, B:173:0x03c9, B:174:0x03cc, B:176:0x03d6, B:178:0x03e2, B:180:0x03e8, B:183:0x03f2, B:184:0x03f7, B:186:0x03fd, B:187:0x0404, B:189:0x0414, B:191:0x041c, B:193:0x0422, B:206:0x044a, B:208:0x044e, B:209:0x0457, B:210:0x045c, B:212:0x0471, B:213:0x047e, B:214:0x0484, B:216:0x04a0, B:219:0x04a3, B:220:0x04a4, B:196:0x042c, B:197:0x0430, B:199:0x0436, B:221:0x04a5, B:223:0x04ab, B:225:0x04b1, B:14:0x0049, B:73:0x01c1, B:75:0x01da, B:76:0x01dd, B:78:0x01e6, B:82:0x01ef, B:84:0x01f5, B:86:0x01fb, B:88:0x0205, B:90:0x020d, B:91:0x0210, B:93:0x0216, B:95:0x021c, B:97:0x0222, B:99:0x0228, B:100:0x022b, B:102:0x0231, B:104:0x0237, B:106:0x023d, B:107:0x0240, B:109:0x0246, B:111:0x024c, B:112:0x0250, B:114:0x0256, B:116:0x025c, B:118:0x0262, B:119:0x0266, B:122:0x02a8, B:17:0x005a, B:67:0x017a, B:70:0x01bb, B:20:0x006f, B:49:0x0112, B:51:0x011b, B:53:0x0121, B:56:0x012e, B:58:0x0136, B:60:0x013f, B:63:0x0172, B:226:0x04bd, B:23:0x0078, B:37:0x00b9, B:39:0x00cb, B:42:0x00db, B:44:0x00e1, B:46:0x00e7, B:227:0x04ef, B:26:0x0082, B:33:0x00a6, B:29:0x009f, B:215:0x0485), top: B:244:0x000e, inners: #0 }] */
    /* JADX WARN: Code duplicated, block: B:51:0x011b A[Catch: Exception -> 0x003a, TryCatch #1 {Exception -> 0x003a, blocks: (B:9:0x0035, B:126:0x02af, B:128:0x02b5, B:129:0x02b8, B:131:0x02df, B:132:0x02e8, B:134:0x0312, B:135:0x031b, B:137:0x0321, B:138:0x0326, B:143:0x0331, B:144:0x0334, B:146:0x033a, B:147:0x0353, B:149:0x0368, B:151:0x036e, B:153:0x0376, B:155:0x037c, B:157:0x038c, B:159:0x0392, B:163:0x03a7, B:164:0x03a9, B:166:0x03af, B:169:0x03b7, B:171:0x03c3, B:173:0x03c9, B:174:0x03cc, B:176:0x03d6, B:178:0x03e2, B:180:0x03e8, B:183:0x03f2, B:184:0x03f7, B:186:0x03fd, B:187:0x0404, B:189:0x0414, B:191:0x041c, B:193:0x0422, B:206:0x044a, B:208:0x044e, B:209:0x0457, B:210:0x045c, B:212:0x0471, B:213:0x047e, B:214:0x0484, B:216:0x04a0, B:219:0x04a3, B:220:0x04a4, B:196:0x042c, B:197:0x0430, B:199:0x0436, B:221:0x04a5, B:223:0x04ab, B:225:0x04b1, B:14:0x0049, B:73:0x01c1, B:75:0x01da, B:76:0x01dd, B:78:0x01e6, B:82:0x01ef, B:84:0x01f5, B:86:0x01fb, B:88:0x0205, B:90:0x020d, B:91:0x0210, B:93:0x0216, B:95:0x021c, B:97:0x0222, B:99:0x0228, B:100:0x022b, B:102:0x0231, B:104:0x0237, B:106:0x023d, B:107:0x0240, B:109:0x0246, B:111:0x024c, B:112:0x0250, B:114:0x0256, B:116:0x025c, B:118:0x0262, B:119:0x0266, B:122:0x02a8, B:17:0x005a, B:67:0x017a, B:70:0x01bb, B:20:0x006f, B:49:0x0112, B:51:0x011b, B:53:0x0121, B:56:0x012e, B:58:0x0136, B:60:0x013f, B:63:0x0172, B:226:0x04bd, B:23:0x0078, B:37:0x00b9, B:39:0x00cb, B:42:0x00db, B:44:0x00e1, B:46:0x00e7, B:227:0x04ef, B:26:0x0082, B:33:0x00a6, B:29:0x009f, B:215:0x0485), top: B:244:0x000e, inners: #0 }] */
    /* JADX WARN: Code duplicated, block: B:52:0x0120  */
    /* JADX WARN: Code duplicated, block: B:55:0x012c A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:69:0x01ba  */
    /* JADX WARN: Code duplicated, block: B:70:0x01bb A[Catch: Exception -> 0x003a, TryCatch #1 {Exception -> 0x003a, blocks: (B:9:0x0035, B:126:0x02af, B:128:0x02b5, B:129:0x02b8, B:131:0x02df, B:132:0x02e8, B:134:0x0312, B:135:0x031b, B:137:0x0321, B:138:0x0326, B:143:0x0331, B:144:0x0334, B:146:0x033a, B:147:0x0353, B:149:0x0368, B:151:0x036e, B:153:0x0376, B:155:0x037c, B:157:0x038c, B:159:0x0392, B:163:0x03a7, B:164:0x03a9, B:166:0x03af, B:169:0x03b7, B:171:0x03c3, B:173:0x03c9, B:174:0x03cc, B:176:0x03d6, B:178:0x03e2, B:180:0x03e8, B:183:0x03f2, B:184:0x03f7, B:186:0x03fd, B:187:0x0404, B:189:0x0414, B:191:0x041c, B:193:0x0422, B:206:0x044a, B:208:0x044e, B:209:0x0457, B:210:0x045c, B:212:0x0471, B:213:0x047e, B:214:0x0484, B:216:0x04a0, B:219:0x04a3, B:220:0x04a4, B:196:0x042c, B:197:0x0430, B:199:0x0436, B:221:0x04a5, B:223:0x04ab, B:225:0x04b1, B:14:0x0049, B:73:0x01c1, B:75:0x01da, B:76:0x01dd, B:78:0x01e6, B:82:0x01ef, B:84:0x01f5, B:86:0x01fb, B:88:0x0205, B:90:0x020d, B:91:0x0210, B:93:0x0216, B:95:0x021c, B:97:0x0222, B:99:0x0228, B:100:0x022b, B:102:0x0231, B:104:0x0237, B:106:0x023d, B:107:0x0240, B:109:0x0246, B:111:0x024c, B:112:0x0250, B:114:0x0256, B:116:0x025c, B:118:0x0262, B:119:0x0266, B:122:0x02a8, B:17:0x005a, B:67:0x017a, B:70:0x01bb, B:20:0x006f, B:49:0x0112, B:51:0x011b, B:53:0x0121, B:56:0x012e, B:58:0x0136, B:60:0x013f, B:63:0x0172, B:226:0x04bd, B:23:0x0078, B:37:0x00b9, B:39:0x00cb, B:42:0x00db, B:44:0x00e1, B:46:0x00e7, B:227:0x04ef, B:26:0x0082, B:33:0x00a6, B:29:0x009f, B:215:0x0485), top: B:244:0x000e, inners: #0 }] */
    /* JADX WARN: Code duplicated, block: B:72:0x01bf  */
    /* JADX WARN: Code duplicated, block: B:73:0x01c1 A[Catch: Exception -> 0x003a, PHI: r0 r1 r2
      0x01c1: PHI (r0v42 com.newleaf.app.android.victor.player.bean.PlayletEntity) = 
      (r0v39 com.newleaf.app.android.victor.player.bean.PlayletEntity)
      (r0v52 com.newleaf.app.android.victor.player.bean.PlayletEntity)
     binds: [B:71:0x01bd, B:14:0x0049] A[DONT_GENERATE, DONT_INLINE]
      0x01c1: PHI (r1v26 com.newleaf.app.android.victor.base.BaseResp) = (r1v23 com.newleaf.app.android.victor.base.BaseResp), (r1v28 com.newleaf.app.android.victor.base.BaseResp) binds: [B:71:0x01bd, B:14:0x0049] A[DONT_GENERATE, DONT_INLINE]
      0x01c1: PHI (r2v30 java.lang.String) = (r2v27 java.lang.String), (r2v34 java.lang.String) binds: [B:71:0x01bd, B:14:0x0049] A[DONT_GENERATE, DONT_INLINE], TryCatch #1 {Exception -> 0x003a, blocks: (B:9:0x0035, B:126:0x02af, B:128:0x02b5, B:129:0x02b8, B:131:0x02df, B:132:0x02e8, B:134:0x0312, B:135:0x031b, B:137:0x0321, B:138:0x0326, B:143:0x0331, B:144:0x0334, B:146:0x033a, B:147:0x0353, B:149:0x0368, B:151:0x036e, B:153:0x0376, B:155:0x037c, B:157:0x038c, B:159:0x0392, B:163:0x03a7, B:164:0x03a9, B:166:0x03af, B:169:0x03b7, B:171:0x03c3, B:173:0x03c9, B:174:0x03cc, B:176:0x03d6, B:178:0x03e2, B:180:0x03e8, B:183:0x03f2, B:184:0x03f7, B:186:0x03fd, B:187:0x0404, B:189:0x0414, B:191:0x041c, B:193:0x0422, B:206:0x044a, B:208:0x044e, B:209:0x0457, B:210:0x045c, B:212:0x0471, B:213:0x047e, B:214:0x0484, B:216:0x04a0, B:219:0x04a3, B:220:0x04a4, B:196:0x042c, B:197:0x0430, B:199:0x0436, B:221:0x04a5, B:223:0x04ab, B:225:0x04b1, B:14:0x0049, B:73:0x01c1, B:75:0x01da, B:76:0x01dd, B:78:0x01e6, B:82:0x01ef, B:84:0x01f5, B:86:0x01fb, B:88:0x0205, B:90:0x020d, B:91:0x0210, B:93:0x0216, B:95:0x021c, B:97:0x0222, B:99:0x0228, B:100:0x022b, B:102:0x0231, B:104:0x0237, B:106:0x023d, B:107:0x0240, B:109:0x0246, B:111:0x024c, B:112:0x0250, B:114:0x0256, B:116:0x025c, B:118:0x0262, B:119:0x0266, B:122:0x02a8, B:17:0x005a, B:67:0x017a, B:70:0x01bb, B:20:0x006f, B:49:0x0112, B:51:0x011b, B:53:0x0121, B:56:0x012e, B:58:0x0136, B:60:0x013f, B:63:0x0172, B:226:0x04bd, B:23:0x0078, B:37:0x00b9, B:39:0x00cb, B:42:0x00db, B:44:0x00e1, B:46:0x00e7, B:227:0x04ef, B:26:0x0082, B:33:0x00a6, B:29:0x009f, B:215:0x0485), top: B:244:0x000e, inners: #0 }] */
    /* JADX WARN: Code duplicated, block: B:75:0x01da A[Catch: Exception -> 0x003a, TryCatch #1 {Exception -> 0x003a, blocks: (B:9:0x0035, B:126:0x02af, B:128:0x02b5, B:129:0x02b8, B:131:0x02df, B:132:0x02e8, B:134:0x0312, B:135:0x031b, B:137:0x0321, B:138:0x0326, B:143:0x0331, B:144:0x0334, B:146:0x033a, B:147:0x0353, B:149:0x0368, B:151:0x036e, B:153:0x0376, B:155:0x037c, B:157:0x038c, B:159:0x0392, B:163:0x03a7, B:164:0x03a9, B:166:0x03af, B:169:0x03b7, B:171:0x03c3, B:173:0x03c9, B:174:0x03cc, B:176:0x03d6, B:178:0x03e2, B:180:0x03e8, B:183:0x03f2, B:184:0x03f7, B:186:0x03fd, B:187:0x0404, B:189:0x0414, B:191:0x041c, B:193:0x0422, B:206:0x044a, B:208:0x044e, B:209:0x0457, B:210:0x045c, B:212:0x0471, B:213:0x047e, B:214:0x0484, B:216:0x04a0, B:219:0x04a3, B:220:0x04a4, B:196:0x042c, B:197:0x0430, B:199:0x0436, B:221:0x04a5, B:223:0x04ab, B:225:0x04b1, B:14:0x0049, B:73:0x01c1, B:75:0x01da, B:76:0x01dd, B:78:0x01e6, B:82:0x01ef, B:84:0x01f5, B:86:0x01fb, B:88:0x0205, B:90:0x020d, B:91:0x0210, B:93:0x0216, B:95:0x021c, B:97:0x0222, B:99:0x0228, B:100:0x022b, B:102:0x0231, B:104:0x0237, B:106:0x023d, B:107:0x0240, B:109:0x0246, B:111:0x024c, B:112:0x0250, B:114:0x0256, B:116:0x025c, B:118:0x0262, B:119:0x0266, B:122:0x02a8, B:17:0x005a, B:67:0x017a, B:70:0x01bb, B:20:0x006f, B:49:0x0112, B:51:0x011b, B:53:0x0121, B:56:0x012e, B:58:0x0136, B:60:0x013f, B:63:0x0172, B:226:0x04bd, B:23:0x0078, B:37:0x00b9, B:39:0x00cb, B:42:0x00db, B:44:0x00e1, B:46:0x00e7, B:227:0x04ef, B:26:0x0082, B:33:0x00a6, B:29:0x009f, B:215:0x0485), top: B:244:0x000e, inners: #0 }] */
    /* JADX WARN: Code duplicated, block: B:78:0x01e6 A[Catch: Exception -> 0x003a, TryCatch #1 {Exception -> 0x003a, blocks: (B:9:0x0035, B:126:0x02af, B:128:0x02b5, B:129:0x02b8, B:131:0x02df, B:132:0x02e8, B:134:0x0312, B:135:0x031b, B:137:0x0321, B:138:0x0326, B:143:0x0331, B:144:0x0334, B:146:0x033a, B:147:0x0353, B:149:0x0368, B:151:0x036e, B:153:0x0376, B:155:0x037c, B:157:0x038c, B:159:0x0392, B:163:0x03a7, B:164:0x03a9, B:166:0x03af, B:169:0x03b7, B:171:0x03c3, B:173:0x03c9, B:174:0x03cc, B:176:0x03d6, B:178:0x03e2, B:180:0x03e8, B:183:0x03f2, B:184:0x03f7, B:186:0x03fd, B:187:0x0404, B:189:0x0414, B:191:0x041c, B:193:0x0422, B:206:0x044a, B:208:0x044e, B:209:0x0457, B:210:0x045c, B:212:0x0471, B:213:0x047e, B:214:0x0484, B:216:0x04a0, B:219:0x04a3, B:220:0x04a4, B:196:0x042c, B:197:0x0430, B:199:0x0436, B:221:0x04a5, B:223:0x04ab, B:225:0x04b1, B:14:0x0049, B:73:0x01c1, B:75:0x01da, B:76:0x01dd, B:78:0x01e6, B:82:0x01ef, B:84:0x01f5, B:86:0x01fb, B:88:0x0205, B:90:0x020d, B:91:0x0210, B:93:0x0216, B:95:0x021c, B:97:0x0222, B:99:0x0228, B:100:0x022b, B:102:0x0231, B:104:0x0237, B:106:0x023d, B:107:0x0240, B:109:0x0246, B:111:0x024c, B:112:0x0250, B:114:0x0256, B:116:0x025c, B:118:0x0262, B:119:0x0266, B:122:0x02a8, B:17:0x005a, B:67:0x017a, B:70:0x01bb, B:20:0x006f, B:49:0x0112, B:51:0x011b, B:53:0x0121, B:56:0x012e, B:58:0x0136, B:60:0x013f, B:63:0x0172, B:226:0x04bd, B:23:0x0078, B:37:0x00b9, B:39:0x00cb, B:42:0x00db, B:44:0x00e1, B:46:0x00e7, B:227:0x04ef, B:26:0x0082, B:33:0x00a6, B:29:0x009f, B:215:0x0485), top: B:244:0x000e, inners: #0 }] */
    /* JADX WARN: Code duplicated, block: B:81:0x01ee  */
    /* JADX WARN: Code duplicated, block: B:84:0x01f5 A[Catch: Exception -> 0x003a, TryCatch #1 {Exception -> 0x003a, blocks: (B:9:0x0035, B:126:0x02af, B:128:0x02b5, B:129:0x02b8, B:131:0x02df, B:132:0x02e8, B:134:0x0312, B:135:0x031b, B:137:0x0321, B:138:0x0326, B:143:0x0331, B:144:0x0334, B:146:0x033a, B:147:0x0353, B:149:0x0368, B:151:0x036e, B:153:0x0376, B:155:0x037c, B:157:0x038c, B:159:0x0392, B:163:0x03a7, B:164:0x03a9, B:166:0x03af, B:169:0x03b7, B:171:0x03c3, B:173:0x03c9, B:174:0x03cc, B:176:0x03d6, B:178:0x03e2, B:180:0x03e8, B:183:0x03f2, B:184:0x03f7, B:186:0x03fd, B:187:0x0404, B:189:0x0414, B:191:0x041c, B:193:0x0422, B:206:0x044a, B:208:0x044e, B:209:0x0457, B:210:0x045c, B:212:0x0471, B:213:0x047e, B:214:0x0484, B:216:0x04a0, B:219:0x04a3, B:220:0x04a4, B:196:0x042c, B:197:0x0430, B:199:0x0436, B:221:0x04a5, B:223:0x04ab, B:225:0x04b1, B:14:0x0049, B:73:0x01c1, B:75:0x01da, B:76:0x01dd, B:78:0x01e6, B:82:0x01ef, B:84:0x01f5, B:86:0x01fb, B:88:0x0205, B:90:0x020d, B:91:0x0210, B:93:0x0216, B:95:0x021c, B:97:0x0222, B:99:0x0228, B:100:0x022b, B:102:0x0231, B:104:0x0237, B:106:0x023d, B:107:0x0240, B:109:0x0246, B:111:0x024c, B:112:0x0250, B:114:0x0256, B:116:0x025c, B:118:0x0262, B:119:0x0266, B:122:0x02a8, B:17:0x005a, B:67:0x017a, B:70:0x01bb, B:20:0x006f, B:49:0x0112, B:51:0x011b, B:53:0x0121, B:56:0x012e, B:58:0x0136, B:60:0x013f, B:63:0x0172, B:226:0x04bd, B:23:0x0078, B:37:0x00b9, B:39:0x00cb, B:42:0x00db, B:44:0x00e1, B:46:0x00e7, B:227:0x04ef, B:26:0x0082, B:33:0x00a6, B:29:0x009f, B:215:0x0485), top: B:244:0x000e, inners: #0 }] */
    /* JADX WARN: Code duplicated, block: B:85:0x01fa  */
    /* JADX WARN: Code duplicated, block: B:88:0x0205 A[Catch: Exception -> 0x003a, TryCatch #1 {Exception -> 0x003a, blocks: (B:9:0x0035, B:126:0x02af, B:128:0x02b5, B:129:0x02b8, B:131:0x02df, B:132:0x02e8, B:134:0x0312, B:135:0x031b, B:137:0x0321, B:138:0x0326, B:143:0x0331, B:144:0x0334, B:146:0x033a, B:147:0x0353, B:149:0x0368, B:151:0x036e, B:153:0x0376, B:155:0x037c, B:157:0x038c, B:159:0x0392, B:163:0x03a7, B:164:0x03a9, B:166:0x03af, B:169:0x03b7, B:171:0x03c3, B:173:0x03c9, B:174:0x03cc, B:176:0x03d6, B:178:0x03e2, B:180:0x03e8, B:183:0x03f2, B:184:0x03f7, B:186:0x03fd, B:187:0x0404, B:189:0x0414, B:191:0x041c, B:193:0x0422, B:206:0x044a, B:208:0x044e, B:209:0x0457, B:210:0x045c, B:212:0x0471, B:213:0x047e, B:214:0x0484, B:216:0x04a0, B:219:0x04a3, B:220:0x04a4, B:196:0x042c, B:197:0x0430, B:199:0x0436, B:221:0x04a5, B:223:0x04ab, B:225:0x04b1, B:14:0x0049, B:73:0x01c1, B:75:0x01da, B:76:0x01dd, B:78:0x01e6, B:82:0x01ef, B:84:0x01f5, B:86:0x01fb, B:88:0x0205, B:90:0x020d, B:91:0x0210, B:93:0x0216, B:95:0x021c, B:97:0x0222, B:99:0x0228, B:100:0x022b, B:102:0x0231, B:104:0x0237, B:106:0x023d, B:107:0x0240, B:109:0x0246, B:111:0x024c, B:112:0x0250, B:114:0x0256, B:116:0x025c, B:118:0x0262, B:119:0x0266, B:122:0x02a8, B:17:0x005a, B:67:0x017a, B:70:0x01bb, B:20:0x006f, B:49:0x0112, B:51:0x011b, B:53:0x0121, B:56:0x012e, B:58:0x0136, B:60:0x013f, B:63:0x0172, B:226:0x04bd, B:23:0x0078, B:37:0x00b9, B:39:0x00cb, B:42:0x00db, B:44:0x00e1, B:46:0x00e7, B:227:0x04ef, B:26:0x0082, B:33:0x00a6, B:29:0x009f, B:215:0x0485), top: B:244:0x000e, inners: #0 }] */
    /* JADX WARN: Code duplicated, block: B:93:0x0216 A[Catch: Exception -> 0x003a, TryCatch #1 {Exception -> 0x003a, blocks: (B:9:0x0035, B:126:0x02af, B:128:0x02b5, B:129:0x02b8, B:131:0x02df, B:132:0x02e8, B:134:0x0312, B:135:0x031b, B:137:0x0321, B:138:0x0326, B:143:0x0331, B:144:0x0334, B:146:0x033a, B:147:0x0353, B:149:0x0368, B:151:0x036e, B:153:0x0376, B:155:0x037c, B:157:0x038c, B:159:0x0392, B:163:0x03a7, B:164:0x03a9, B:166:0x03af, B:169:0x03b7, B:171:0x03c3, B:173:0x03c9, B:174:0x03cc, B:176:0x03d6, B:178:0x03e2, B:180:0x03e8, B:183:0x03f2, B:184:0x03f7, B:186:0x03fd, B:187:0x0404, B:189:0x0414, B:191:0x041c, B:193:0x0422, B:206:0x044a, B:208:0x044e, B:209:0x0457, B:210:0x045c, B:212:0x0471, B:213:0x047e, B:214:0x0484, B:216:0x04a0, B:219:0x04a3, B:220:0x04a4, B:196:0x042c, B:197:0x0430, B:199:0x0436, B:221:0x04a5, B:223:0x04ab, B:225:0x04b1, B:14:0x0049, B:73:0x01c1, B:75:0x01da, B:76:0x01dd, B:78:0x01e6, B:82:0x01ef, B:84:0x01f5, B:86:0x01fb, B:88:0x0205, B:90:0x020d, B:91:0x0210, B:93:0x0216, B:95:0x021c, B:97:0x0222, B:99:0x0228, B:100:0x022b, B:102:0x0231, B:104:0x0237, B:106:0x023d, B:107:0x0240, B:109:0x0246, B:111:0x024c, B:112:0x0250, B:114:0x0256, B:116:0x025c, B:118:0x0262, B:119:0x0266, B:122:0x02a8, B:17:0x005a, B:67:0x017a, B:70:0x01bb, B:20:0x006f, B:49:0x0112, B:51:0x011b, B:53:0x0121, B:56:0x012e, B:58:0x0136, B:60:0x013f, B:63:0x0172, B:226:0x04bd, B:23:0x0078, B:37:0x00b9, B:39:0x00cb, B:42:0x00db, B:44:0x00e1, B:46:0x00e7, B:227:0x04ef, B:26:0x0082, B:33:0x00a6, B:29:0x009f, B:215:0x0485), top: B:244:0x000e, inners: #0 }] */
    /* JADX WARN: Code duplicated, block: B:95:0x021c A[Catch: Exception -> 0x003a, TryCatch #1 {Exception -> 0x003a, blocks: (B:9:0x0035, B:126:0x02af, B:128:0x02b5, B:129:0x02b8, B:131:0x02df, B:132:0x02e8, B:134:0x0312, B:135:0x031b, B:137:0x0321, B:138:0x0326, B:143:0x0331, B:144:0x0334, B:146:0x033a, B:147:0x0353, B:149:0x0368, B:151:0x036e, B:153:0x0376, B:155:0x037c, B:157:0x038c, B:159:0x0392, B:163:0x03a7, B:164:0x03a9, B:166:0x03af, B:169:0x03b7, B:171:0x03c3, B:173:0x03c9, B:174:0x03cc, B:176:0x03d6, B:178:0x03e2, B:180:0x03e8, B:183:0x03f2, B:184:0x03f7, B:186:0x03fd, B:187:0x0404, B:189:0x0414, B:191:0x041c, B:193:0x0422, B:206:0x044a, B:208:0x044e, B:209:0x0457, B:210:0x045c, B:212:0x0471, B:213:0x047e, B:214:0x0484, B:216:0x04a0, B:219:0x04a3, B:220:0x04a4, B:196:0x042c, B:197:0x0430, B:199:0x0436, B:221:0x04a5, B:223:0x04ab, B:225:0x04b1, B:14:0x0049, B:73:0x01c1, B:75:0x01da, B:76:0x01dd, B:78:0x01e6, B:82:0x01ef, B:84:0x01f5, B:86:0x01fb, B:88:0x0205, B:90:0x020d, B:91:0x0210, B:93:0x0216, B:95:0x021c, B:97:0x0222, B:99:0x0228, B:100:0x022b, B:102:0x0231, B:104:0x0237, B:106:0x023d, B:107:0x0240, B:109:0x0246, B:111:0x024c, B:112:0x0250, B:114:0x0256, B:116:0x025c, B:118:0x0262, B:119:0x0266, B:122:0x02a8, B:17:0x005a, B:67:0x017a, B:70:0x01bb, B:20:0x006f, B:49:0x0112, B:51:0x011b, B:53:0x0121, B:56:0x012e, B:58:0x0136, B:60:0x013f, B:63:0x0172, B:226:0x04bd, B:23:0x0078, B:37:0x00b9, B:39:0x00cb, B:42:0x00db, B:44:0x00e1, B:46:0x00e7, B:227:0x04ef, B:26:0x0082, B:33:0x00a6, B:29:0x009f, B:215:0x0485), top: B:244:0x000e, inners: #0 }] */
    /* JADX WARN: Code restructure failed: missing block: B:238:0x058e, code lost:
    
        if (defpackage.ki1.S(r0, r9, r23) == r8) goto L239;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v41, types: [T, com.newleaf.app.android.victor.player.bean.AdChapterFreeConfig] */
    /* JADX WARN: Type inference failed for: r3v44, types: [T, com.newleaf.app.android.victor.player.bean.InsertAdStrategyList] */
    /* JADX WARN: Type inference failed for: r3v47, types: [T, com.newleaf.app.android.victor.player.bean.AdStrategyReportInfo] */
    /* JADX WARN: Type inference failed for: r3v50, types: [T, com.newleaf.app.android.victor.player.bean.AdChapterFreeConfig] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r24) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 1448
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.newleaf.app.android.victor.player.view.PlayerViewModel$loadDetailAndCatalogue$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
