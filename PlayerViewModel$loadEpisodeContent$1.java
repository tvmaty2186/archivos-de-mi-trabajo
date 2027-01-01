package com.newleaf.app.android.victor.player.view;

import android.os.SystemClock;
import com.jeremyliao.liveeventbus.LiveEventBus;
import com.jeremyliao.liveeventbus.core.Observable;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.base.BaseResp;
import com.newleaf.app.android.victor.bean.Account;
import com.newleaf.app.android.victor.hall.bean.AdvertPopBean;
import com.newleaf.app.android.victor.player.bean.AdvUnlockEntity;
import com.newleaf.app.android.victor.player.bean.CatalogBean;
import com.newleaf.app.android.victor.player.bean.EpisodeEntity;
import com.newleaf.app.android.victor.player.bean.LotteryChapterProp;
import com.newleaf.app.android.victor.player.bean.PlayletEntity;
import defpackage.c94;
import defpackage.d0;
import defpackage.dd1;
import defpackage.gf8;
import defpackage.j2b;
import defpackage.ji1;
import defpackage.m55;
import defpackage.mr6;
import defpackage.mz7;
import defpackage.nz7;
import defpackage.rv;
import defpackage.ws1;
import defpackage.xxa;
import defpackage.yt9;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V"}, k = 3, mv = {2, 3, 0})
@DebugMetadata(c = "com.newleaf.app.android.victor.player.view.PlayerViewModel$loadEpisodeContent$1", f = "PlayerViewModel.kt", i = {1, 2, 2}, l = {2517, 2312, 2314, 2517, 2517, 2517, 2517}, m = "invokeSuspend", n = {"keyMap", "keyMap", "episodeResp"}, nl = {2301, 2313, 2516, 2520, 2511, 2520, 2521}, s = {"L$0", "L$0", "L$1"}, v = 2)
final class PlayerViewModel$loadEpisodeContent$1 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    final /* synthetic */ String $bookId;
    final /* synthetic */ String $chapterId;
    final /* synthetic */ int $durationCardCatalogStateGenerationAtRequest;
    final /* synthetic */ boolean $hadTimePassContextAtRequest;
    final /* synthetic */ boolean $isAccountBind;
    final /* synthetic */ boolean $isAdvUnlock;
    final /* synthetic */ int $isAutoUnlock;
    final /* synthetic */ boolean $isFirstloadChapter;
    final /* synthetic */ int $isHandPay;
    final /* synthetic */ boolean $isWaitFreeUnlock;
    final /* synthetic */ Function0<Unit> $onComplete;
    final /* synthetic */ int $requestGeneration;
    Object L$0;
    Object L$1;
    int label;
    final /* synthetic */ h this$0;

    /* JADX INFO: renamed from: com.newleaf.app.android.victor.player.view.PlayerViewModel$loadEpisodeContent$1$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V"}, k = 3, mv = {2, 3, 0})
    @DebugMetadata(c = "com.newleaf.app.android.victor.player.view.PlayerViewModel$loadEpisodeContent$1$1", f = "PlayerViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $bookId;
        final /* synthetic */ String $chapterId;
        final /* synthetic */ int $durationCardCatalogStateGenerationAtRequest;
        final /* synthetic */ BaseResp<EpisodeEntity> $episodeResp;
        final /* synthetic */ boolean $hadTimePassContextAtRequest;
        final /* synthetic */ boolean $isAdvUnlock;
        final /* synthetic */ boolean $isFirstloadChapter;
        final /* synthetic */ boolean $isWaitFreeUnlock;
        final /* synthetic */ int $requestGeneration;
        int label;
        final /* synthetic */ h this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(int i2, h hVar, BaseResp<EpisodeEntity> baseResp, String str, String str2, boolean z, int i3, boolean z2, boolean z3, boolean z4, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$requestGeneration = i2;
            this.this$0 = hVar;
            this.$episodeResp = baseResp;
            this.$bookId = str;
            this.$chapterId = str2;
            this.$hadTimePassContextAtRequest = z;
            this.$durationCardCatalogStateGenerationAtRequest = i3;
            this.$isAdvUnlock = z2;
            this.$isWaitFreeUnlock = z3;
            this.$isFirstloadChapter = z4;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$requestGeneration, this.this$0, this.$episodeResp, this.$bookId, this.$chapterId, this.$hadTimePassContextAtRequest, this.$durationCardCatalogStateGenerationAtRequest, this.$isAdvUnlock, this.$isWaitFreeUnlock, this.$isFirstloadChapter, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(ws1Var, continuation)).invokeSuspend(Unit.a);
        }

        /* JADX WARN: Code duplicated, block: B:30:0x00aa  */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Integer numBoxInt;
            mz7 mz7Var;
            ArrayList arrayList;
            Object next;
            Object next2;
            Object next3;
            LotteryChapterProp lottery_prop;
            Object next4;
            Integer unlock_chapters;
            AdvUnlockEntity advUnlock;
            String book_id;
            yt9 yt9Var;
            LotteryChapterProp lottery_prop2;
            m55.getCOROUTINE_SUSPENDED();
            Object obj2 = null;
            if (this.label != 0) {
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            kotlin.b.b(obj);
            if (this.$requestGeneration != this.this$0.v0) {
                return Unit.a;
            }
            boolean z = false;
            this.this$0.b.setValue(Boxing.boxInt(0));
            BaseResp<EpisodeEntity> baseResp = this.$episodeResp;
            EpisodeEntity episodeEntity = baseResp.data;
            if (episodeEntity == null || baseResp.code != 0) {
                int i2 = baseResp.code;
                z = episodeEntity == null;
                rv.C("PlayDate", "book/getChapterContent fail " + i2 + "," + z + "," + this.$bookId + "," + this.$chapterId);
                LiveEventBus.get("load_episode_content_fail").post(new Pair(this.$chapterId, Boxing.boxInt(this.$episodeResp.code)));
            } else {
                com.newleaf.app.android.victor.manager.k.k.b(Boxing.boxInt(episodeEntity.getUac_privilege()), "getchapterContent");
                com.newleaf.app.android.victor.manager.l lVar = xxa.a;
                lVar.y0(this.$episodeResp.data.getCoins());
                lVar.x0(this.$episodeResp.data.getBonus());
                Account account = this.$episodeResp.data.getAccount();
                Integer ad_free_status = this.$episodeResp.data.getAd_free_status();
                if (account == null) {
                    lVar.B0(ad_free_status);
                } else {
                    Integer numU0 = com.newleaf.app.android.victor.manager.l.u0(ad_free_status);
                    account.setAd_free_status(numU0 != null ? numU0.intValue() : lVar.e());
                    lVar.E0(account, false);
                }
                h hVar = this.this$0;
                mz7 mz7Var2 = hVar.q0;
                if (mz7Var2 != null) {
                    if (!Intrinsics.b(hVar.p0, this.$bookId) || mz7Var2.a != 1) {
                        mz7Var2 = null;
                    }
                    if (mz7Var2 != null) {
                        numBoxInt = Boxing.boxInt(mz7Var2.b);
                    } else {
                        numBoxInt = null;
                    }
                } else {
                    numBoxInt = null;
                }
                h hVar2 = this.this$0;
                String str = this.$bookId;
                LotteryChapterProp lottery_prop3 = this.$episodeResp.data.getLottery_prop();
                if (lottery_prop3 != null) {
                    hVar2.getClass();
                    mz7Var = new mz7(lottery_prop3.getType(), lottery_prop3.getScope(), lottery_prop3.getStatus(), lottery_prop3.getType() == 1 ? 0L : lottery_prop3.getRemaining_seconds(), lottery_prop3.getRemaining_quantity());
                } else {
                    mz7Var = null;
                }
                boolean z2 = !Intrinsics.b(hVar2.p0, str) ? mz7Var == null : Intrinsics.b(hVar2.q0, mz7Var);
                boolean z3 = lottery_prop3 != null && lottery_prop3.getType() == 2 && lottery_prop3.getConsume_quantity() == 1;
                hVar2.p0 = str;
                hVar2.q0 = mz7Var;
                boolean z4 = z2 || z3;
                h hVar3 = this.this$0;
                String str2 = this.$bookId;
                String str3 = this.$chapterId;
                EpisodeEntity episodeEntity2 = this.$episodeResp.data;
                episodeEntity2.getClass();
                EpisodeEntity episodeEntity3 = episodeEntity2;
                synchronized (hVar3) {
                    try {
                        if (Intrinsics.b(hVar3.t0, str2) && Intrinsics.b(hVar3.u0, str3)) {
                            hVar3.t0 = "";
                            hVar3.u0 = "";
                            LotteryChapterProp lottery_prop4 = episodeEntity3.getLottery_prop();
                            boolean z5 = lottery_prop4 != null && lottery_prop4.getType() == 1;
                            if (episodeEntity3.getIs_lock() == 1 && !z5) {
                                z = true;
                            }
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                h hVar4 = this.this$0;
                String str4 = this.$bookId;
                EpisodeEntity episodeEntity4 = this.$episodeResp.data;
                episodeEntity4.getClass();
                EpisodeEntity episodeEntity5 = episodeEntity4;
                boolean z6 = this.$hadTimePassContextAtRequest;
                PlayletEntity playletEntity = hVar4.E;
                if (Intrinsics.b(playletEntity != null ? playletEntity.getBook_id() : null, str4) && Intrinsics.b(episodeEntity5.getBook_id(), str4) && ((z || z6 || Intrinsics.b(hVar4.r0, str4)) && episodeEntity5.getIs_lock() == 1 && ((lottery_prop2 = episodeEntity5.getLottery_prop()) == null || lottery_prop2.getType() != 1))) {
                    int iIntValue = numBoxInt != null ? numBoxInt.intValue() : 1;
                    this.this$0.D(this.$bookId);
                    yt9 yt9Var2 = this.this$0.y0;
                    if (yt9Var2 != null) {
                        yt9Var2.h(null);
                    }
                    h hVar5 = this.this$0;
                    hVar5.y0 = null;
                    hVar5.x0();
                    this.this$0.E0(this.$bookId);
                    this.this$0.k0.setValue(new nz7(this.$bookId, iIntValue));
                    return Unit.a;
                }
                LotteryChapterProp lottery_prop5 = this.$episodeResp.data.getLottery_prop();
                if (lottery_prop5 != null && lottery_prop5.getType() == 1) {
                    h hVar6 = this.this$0;
                    String str5 = this.$bookId;
                    synchronized (hVar6) {
                        hVar6.r0 = str5;
                        hVar6.s0 = "";
                        hVar6.t0 = "";
                        hVar6.u0 = "";
                    }
                    h hVar7 = this.this$0;
                    String str6 = this.$bookId;
                    int i3 = this.$durationCardCatalogStateGenerationAtRequest;
                    if (i3 == hVar7.C0 && ((!Intrinsics.b(hVar7.B0, str6) || hVar7.D0 != i3) && ((yt9Var = hVar7.A0) == null || !yt9Var.isActive()))) {
                        hVar7.A0 = hVar7.h("api/video/book/getChapterList", new d0(str6, 11), new PlayerViewModel$refreshCatalogAfterDurationCardActivated$5(hVar7, str6, i3, null));
                    }
                }
                if (z4) {
                    this.this$0.E0(this.$bookId);
                }
                if (this.$isAdvUnlock && this.$episodeResp.data.getIs_lock() != 1) {
                    this.this$0.W().e().f3497i = this.$chapterId;
                    h hVar8 = this.this$0;
                    EpisodeEntity episodeEntity6 = hVar8.F;
                    if (episodeEntity6 != null && (advUnlock = episodeEntity6.getAdvUnlock()) != null && advUnlock.getAdv_used_times() >= advUnlock.getAdv_limit_times() - 1) {
                        EpisodeEntity episodeEntity7 = hVar8.F;
                        if (episodeEntity7 == null || (book_id = episodeEntity7.getBook_id()) == null) {
                            book_id = "";
                        }
                        h.V(hVar8, book_id, false, null, null, 0, 60);
                    }
                    if (this.this$0.l1.getUnlock_flow() != 3) {
                        mr6 mr6Var = this.this$0.t1;
                        Locale locale = Locale.ENGLISH;
                        String strO = ji1.o(R.string.ad_free_unlock);
                        strO.getClass();
                        EpisodeEntity episodeEntity8 = this.this$0.F;
                        mr6Var.setValue(String.format(locale, strO, Arrays.copyOf(new Object[]{episodeEntity8 != null ? Boxing.boxInt(episodeEntity8.getSerial_number()) : null}, 1)));
                    }
                }
                this.$episodeResp.data.setRequestLocalTime(SystemClock.elapsedRealtime());
                AdvUnlockEntity advUnlock2 = this.$episodeResp.data.getAdvUnlock();
                if (advUnlock2 != null && Intrinsics.b(advUnlock2.getSource(), "api") && (unlock_chapters = advUnlock2.getUnlock_chapters()) != null) {
                    if (unlock_chapters.intValue() <= 0) {
                        unlock_chapters = null;
                    }
                    if (unlock_chapters != null) {
                        advUnlock2.setAdv_chapters(unlock_chapters.intValue());
                    }
                }
                AdvUnlockEntity advUnlock3 = this.$episodeResp.data.getAdvUnlock();
                if (advUnlock3 != null) {
                    advUnlock3.setRequestLocalTime(SystemClock.elapsedRealtime());
                }
                this.$episodeResp.data.setWaitFreeLocalTime(SystemClock.elapsedRealtime());
                this.$episodeResp.data.setHandWaitFreeUnlock(this.$isWaitFreeUnlock);
                int iM = this.this$0.M(this.$episodeResp.data.getChapter_id());
                mr6 mr6Var2 = this.this$0.r;
                List list = (List) mr6Var2.getValue();
                if (list != null) {
                    List<EpisodeEntity> list2 = list;
                    BaseResp<EpisodeEntity> baseResp2 = this.$episodeResp;
                    boolean z7 = this.$isFirstloadChapter;
                    h hVar9 = this.this$0;
                    arrayList = new ArrayList(dd1.o(list2, 10));
                    for (EpisodeEntity episodeEntity9 : list2) {
                        if (Intrinsics.b(episodeEntity9.getChapter_id(), baseResp2.data.getChapter_id())) {
                            rv.S("PlayDate", "[Detail] load success chapterId=" + episodeEntity9.getChapter_id() + ",lockState=" + episodeEntity9.getIs_lock());
                            episodeEntity9.set_lock(baseResp2.data.getIs_lock());
                            episodeEntity9.setPlay_info(baseResp2.data.getPlay_info());
                            episodeEntity9.setVideo_pic(baseResp2.data.getVideo_pic());
                            episodeEntity9.setCost_coins(baseResp2.data.getCost_coins());
                            episodeEntity9.setLike_count(baseResp2.data.getLike_count());
                            episodeEntity9.setCollect_count(baseResp2.data.getCollect_count());
                            episodeEntity9.set_collect(baseResp2.data.getIs_collect());
                            episodeEntity9.set_like(baseResp2.data.getIs_like());
                            EpisodeEntity episodeEntity10 = baseResp2.data;
                            episodeEntity10.setStartPlayDuration(episodeEntity9.getStartPlayDuration());
                            episodeEntity10.setAd_vip_locked(episodeEntity9.getAd_vip_locked());
                            episodeEntity10.setRealServiceData(true);
                            episodeEntity10.setFirstLoad(z7);
                            PlayletEntity playletEntity2 = hVar9.E;
                            playletEntity2.getClass();
                            Iterator<T> it = playletEntity2.getAdvert_pop().iterator();
                            do {
                                if (!it.hasNext()) {
                                    next4 = null;
                                    break;
                                }
                                next4 = it.next();
                            } while (!Intrinsics.b(((AdvertPopBean) next4).getChapter_id(), baseResp2.data.getChapter_id()));
                            episodeEntity10.setAdPobBean((AdvertPopBean) next4);
                            episodeEntity10.setHdExperienceStatus(episodeEntity9.getHdExperienceStatus());
                            episodeEntity9 = episodeEntity10;
                        }
                        arrayList.add(episodeEntity9);
                    }
                } else {
                    arrayList = null;
                }
                mr6Var2.setValue(arrayList);
                if (this.$episodeResp.data.getIs_lock() != 1 && ((lottery_prop = this.$episodeResp.data.getLottery_prop()) == null || lottery_prop.getType() != 1)) {
                    h hVar10 = this.this$0;
                    CopyOnWriteArrayList copyOnWriteArrayList = hVar10.t;
                    BaseResp<EpisodeEntity> baseResp3 = this.$episodeResp;
                    synchronized (copyOnWriteArrayList) {
                        try {
                            CatalogBean catalogBean = (CatalogBean) gf8.z(iM, hVar10.t);
                            if (catalogBean != null) {
                                catalogBean.set_lock(baseResp3.data.getIs_lock());
                            }
                            Unit unit = Unit.a;
                        } catch (Throwable th2) {
                            throw th2;
                        }
                    }
                }
                this.this$0.x.setValue(Boxing.boxInt(this.$episodeResp.data.is_auto()));
                List<String> insertScreenAdvChapterId = this.$episodeResp.data.getInsertScreenAdvChapterId();
                if (insertScreenAdvChapterId != null) {
                    h hVar11 = this.this$0;
                    for (String str7 : insertScreenAdvChapterId) {
                        Iterator it2 = hVar11.t.iterator();
                        do {
                            if (!it2.hasNext()) {
                                next3 = null;
                                break;
                            }
                            next3 = it2.next();
                        } while (!Intrinsics.b(((CatalogBean) next3).getChapter_id(), str7));
                        CatalogBean catalogBean2 = (CatalogBean) next3;
                        if (catalogBean2 != null) {
                            catalogBean2.setNeedShowInterstitialAd(true);
                        }
                    }
                }
                this.$episodeResp.data.setInsertScreenAdvChapterId(null);
                Observable<Object> observable = LiveEventBus.get("load_next_episode_success");
                List listP = this.this$0.P();
                String str8 = this.$chapterId;
                Iterator it3 = listP.iterator();
                do {
                    if (!it3.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it3.next();
                } while (!Intrinsics.b(((EpisodeEntity) next).getChapter_id(), str8));
                observable.post(next);
                if (this.$isFirstloadChapter) {
                    this.this$0.b.setValue(Boxing.boxInt(-4));
                }
                List<String> advUnlockChapters = this.$episodeResp.data.getAdvUnlockChapters();
                if (advUnlockChapters != null) {
                    h hVar12 = this.this$0;
                    String str9 = this.$bookId;
                    if (!advUnlockChapters.isEmpty()) {
                        CopyOnWriteArrayList copyOnWriteArrayList2 = hVar12.t;
                        ArrayList arrayListR0 = CollectionsKt.r0(hVar12.P());
                        for (String str10 : advUnlockChapters) {
                            Iterator it4 = copyOnWriteArrayList2.iterator();
                            do {
                                if (!it4.hasNext()) {
                                    next2 = null;
                                    break;
                                }
                                next2 = it4.next();
                            } while (!Intrinsics.b(((CatalogBean) next2).getChapter_id(), str10));
                            CatalogBean catalogBean3 = (CatalogBean) next2;
                            if (catalogBean3 != null) {
                                catalogBean3.set_lock(2);
                            } else {
                                catalogBean3 = null;
                            }
                            if (catalogBean3 != null) {
                                List listP2 = hVar12.P();
                                if (!(listP2 instanceof Collection) || !listP2.isEmpty()) {
                                    Iterator it5 = listP2.iterator();
                                    do {
                                        if (it5.hasNext()) {
                                        }
                                    } while (!Intrinsics.b(((EpisodeEntity) it5.next()).getChapter_id(), catalogBean3.getChapter_id()));
                                }
                                arrayListR0.add(c94.F(catalogBean3, str9));
                                break;
                            }
                        }
                        for (Object obj3 : copyOnWriteArrayList2) {
                            if (((CatalogBean) obj3).is_lock() == 1) {
                                obj2 = obj3;
                                break;
                            }
                        }
                        CatalogBean catalogBean4 = (CatalogBean) obj2;
                        if (catalogBean4 != null) {
                            arrayListR0.add(c94.F(catalogBean4, str9));
                        }
                        hVar12.r.setValue(arrayListR0);
                    }
                }
            }
            return Unit.a;
        }
    }

    /* JADX INFO: renamed from: com.newleaf.app.android.victor.player.view.PlayerViewModel$loadEpisodeContent$1$3, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V"}, k = 3, mv = {2, 3, 0})
    @DebugMetadata(c = "com.newleaf.app.android.victor.player.view.PlayerViewModel$loadEpisodeContent$1$3", f = "PlayerViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
    public static final class AnonymousClass3 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
        final /* synthetic */ Function0<Unit> $onComplete;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass3(Function0<Unit> function0, Continuation<? super AnonymousClass3> continuation) {
            super(2, continuation);
            this.$onComplete = function0;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass3(this.$onComplete, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
            return ((AnonymousClass3) create(ws1Var, continuation)).invokeSuspend(Unit.a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            m55.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            kotlin.b.b(obj);
            Function0<Unit> function0 = this.$onComplete;
            if (function0 == null) {
                return null;
            }
            function0.invoke();
            return Unit.a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PlayerViewModel$loadEpisodeContent$1(int i2, h hVar, String str, String str2, int i3, int i4, boolean z, boolean z2, boolean z3, boolean z4, int i5, boolean z5, Function0<Unit> function0, Continuation<? super PlayerViewModel$loadEpisodeContent$1> continuation) {
        super(2, continuation);
        this.$requestGeneration = i2;
        this.this$0 = hVar;
        this.$chapterId = str;
        this.$bookId = str2;
        this.$isHandPay = i3;
        this.$isAutoUnlock = i4;
        this.$isWaitFreeUnlock = z;
        this.$isAdvUnlock = z2;
        this.$isAccountBind = z3;
        this.$hadTimePassContextAtRequest = z4;
        this.$durationCardCatalogStateGenerationAtRequest = i5;
        this.$isFirstloadChapter = z5;
        this.$onComplete = function0;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new PlayerViewModel$loadEpisodeContent$1(this.$requestGeneration, this.this$0, this.$chapterId, this.$bookId, this.$isHandPay, this.$isAutoUnlock, this.$isWaitFreeUnlock, this.$isAdvUnlock, this.$isAccountBind, this.$hadTimePassContextAtRequest, this.$durationCardCatalogStateGenerationAtRequest, this.$isFirstloadChapter, this.$onComplete, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((PlayerViewModel$loadEpisodeContent$1) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code duplicated, block: B:36:0x0146  */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x0174, code lost:
    
        if (defpackage.ki1.S(r0, r2, r18) == r3) goto L54;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x0237, code lost:
    
        if (defpackage.ki1.S(r0, r2, r18) == r3) goto L54;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r19) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 644
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.newleaf.app.android.victor.player.view.PlayerViewModel$loadEpisodeContent$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
