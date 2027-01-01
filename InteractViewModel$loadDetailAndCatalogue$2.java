package com.newleaf.app.android.victor.interackPlayer.viewmodel;

import com.jeremyliao.liveeventbus.LiveEventBus;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.bean.Account;
import com.newleaf.app.android.victor.bean.UserInfo;
import com.newleaf.app.android.victor.bean.UserInfoDetail;
import com.newleaf.app.android.victor.database.HistoryRepository;
import com.newleaf.app.android.victor.interackPlayer.bean.InteractCatalogBean;
import com.newleaf.app.android.victor.interackPlayer.bean.InteractEntity;
import com.newleaf.app.android.victor.interackPlayer.bean.InteractPlayletEntity;
import com.newleaf.app.android.victor.manager.l;
import com.newleaf.app.android.victor.util.g;
import com.unity3d.ads.gatewayclient.CommonGatewayClient;
import defpackage.c35;
import defpackage.eq8;
import defpackage.j2b;
import defpackage.ji1;
import defpackage.ki1;
import defpackage.m55;
import defpackage.mr6;
import defpackage.ow2;
import defpackage.pa2;
import defpackage.rea;
import defpackage.rv;
import defpackage.u82;
import defpackage.ws1;
import defpackage.xxa;
import io.bidmachine.protobuf.EventTypeExtended;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.b;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$BooleanRef;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V"}, k = 3, mv = {2, 3, 0})
@DebugMetadata(c = "com.newleaf.app.android.victor.interackPlayer.viewmodel.InteractViewModel$loadDetailAndCatalogue$2", f = "InteractViewModel.kt", i = {1, 1, 1, 1, 1}, l = {430, 1695, EventTypeExtended.EVENT_TYPE_EXTENDED_AD_EXPIRED_VALUE}, m = "invokeSuspend", n = {"respBean", "it", "$completion$iv", "$i$a$-let-InteractViewModel$loadDetailAndCatalogue$2$1", "$i$f$runOnMain"}, nl = {CommonGatewayClient.CODE_TOO_MANY_REQUESTS, 1698, 596}, s = {"L$0", "L$1", "L$2", "I$0", "I$1"}, v = 2)
final class InteractViewModel$loadDetailAndCatalogue$2 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    final /* synthetic */ String $bookId;
    final /* synthetic */ Ref$BooleanRef $needResetData;
    int I$0;
    int I$1;
    Object L$0;
    Object L$1;
    Object L$2;
    int label;
    final /* synthetic */ a this$0;

    /* JADX INFO: renamed from: com.newleaf.app.android.victor.interackPlayer.viewmodel.InteractViewModel$loadDetailAndCatalogue$2$3, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V"}, k = 3, mv = {2, 3, 0})
    @DebugMetadata(c = "com.newleaf.app.android.victor.interackPlayer.viewmodel.InteractViewModel$loadDetailAndCatalogue$2$3", f = "InteractViewModel.kt", i = {}, l = {522}, m = "invokeSuspend", n = {}, nl = {533}, s = {}, v = 2)
    public static final class AnonymousClass3 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $bookId;
        final /* synthetic */ Ref$BooleanRef $needResetData;
        int label;
        final /* synthetic */ a this$0;

        /* JADX INFO: renamed from: com.newleaf.app.android.victor.interackPlayer.viewmodel.InteractViewModel$loadDetailAndCatalogue$2$3$1, reason: invalid class name */
        /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "Lcom/newleaf/app/android/victor/interackPlayer/bean/InteractPlayletEntity;", "<anonymous>", "(Lws1;)Lcom/newleaf/app/android/victor/interackPlayer/bean/InteractPlayletEntity;"}, k = 3, mv = {2, 3, 0})
        @DebugMetadata(c = "com.newleaf.app.android.victor.interackPlayer.viewmodel.InteractViewModel$loadDetailAndCatalogue$2$3$1", f = "InteractViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
        public static final class AnonymousClass1 extends SuspendLambda implements Function2<ws1, Continuation<? super InteractPlayletEntity>, Object> {
            int label;
            final /* synthetic */ a this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass1(a aVar, Continuation<? super AnonymousClass1> continuation) {
                super(2, continuation);
                this.this$0 = aVar;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new AnonymousClass1(this.this$0, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(ws1 ws1Var, Continuation<? super InteractPlayletEntity> continuation) {
                return ((AnonymousClass1) create(ws1Var, continuation)).invokeSuspend(Unit.a);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                m55.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    j2b.h("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                b.b(obj);
                InteractPlayletEntity interactPlayletEntity = this.this$0.r;
                if (interactPlayletEntity == null) {
                    return null;
                }
                HistoryRepository.INSTANCE.getInstance().updateHistoryEntity(interactPlayletEntity.getBook_id(), interactPlayletEntity.getBook_title(), interactPlayletEntity.getBook_pic(), interactPlayletEntity.getChapter_count());
                return interactPlayletEntity;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass3(a aVar, String str, Ref$BooleanRef ref$BooleanRef, Continuation<? super AnonymousClass3> continuation) {
            super(2, continuation);
            this.this$0 = aVar;
            this.$bookId = str;
            this.$needResetData = ref$BooleanRef;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass3(this.this$0, this.$bookId, this.$needResetData, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
            return ((AnonymousClass3) create(ws1Var, continuation)).invokeSuspend(Unit.a);
        }

        /* JADX WARN: Code duplicated, block: B:59:0x0162  */
        /* JADX WARN: Code duplicated, block: B:64:0x0181  */
        /* JADX WARN: Code duplicated, block: B:66:0x018e  */
        /* JADX WARN: Code duplicated, block: B:68:0x0196  */
        /* JADX WARN: Code duplicated, block: B:75:0x01ab  */
        /* JADX WARN: Code duplicated, block: B:82:0x01c2  */
        /* JADX WARN: Code duplicated, block: B:83:0x01cc  */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            InteractPlayletEntity interactPlayletEntity;
            InteractPlayletEntity interactPlayletEntity2;
            UserInfo userInfoB;
            UserInfo userInfoB2;
            UserInfoDetail user_info;
            Account account;
            UserInfoDetail user_info2;
            Account account2;
            Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
            int i2 = this.label;
            if (i2 == 0) {
                b.b(obj);
                a aVar = this.this$0;
                boolean z = aVar.B;
                mr6 mr6Var = aVar.S;
                if (z && aVar.C) {
                    if (!Intrinsics.b(mr6Var.getValue(), Boxing.boxBoolean(true)) && this.this$0.j.isEmpty()) {
                        this.this$0.b.setValue(Boxing.boxInt(-1));
                        rv.C("interact_Player", "loadDetailAndCatalogue catalogList =" + this.this$0.j.size() + " hasBookLiveData = " + this.this$0.S.getValue());
                        return Unit.a;
                    }
                    pa2 pa2Var = ow2.a;
                    u82 u82Var = u82.b;
                    AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.this$0, null);
                    this.label = 1;
                    if (ki1.S(u82Var, anonymousClass1, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else if (!Intrinsics.b(mr6Var.getValue(), Boxing.boxBoolean(true))) {
                    this.this$0.b.setValue(Boxing.boxInt(-1));
                    rv.C("interact_Player", "loadDetailAndCatalogue resp err");
                }
                a aVar2 = this.this$0;
                aVar2.getClass();
                aVar2.h("api/video/hall/redPoint", new c35(1), new InteractViewModel$getEarnRewardsStatus$2(eq8.a.b(), aVar2, null));
                a aVar3 = this.this$0;
                aVar3.z = false;
                aVar3.Q = false;
                return Unit.a;
            }
            if (i2 != 1) {
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            b.b(obj);
            ArrayList arrayListJ = a.j(this.this$0, this.$bookId);
            a aVar4 = this.this$0;
            InteractPlayletEntity interactPlayletEntity3 = aVar4.r;
            if (interactPlayletEntity3 != null) {
                interactPlayletEntity3.setLastCatalogUpdateTime(aVar4.N);
            }
            a aVar5 = this.this$0;
            if (aVar5.z || this.$needResetData.element || aVar5.Q) {
                aVar5.b.setValue(Boxing.boxInt(0));
                a aVar6 = this.this$0;
                boolean z2 = aVar6.M == aVar6.N || aVar6.Q;
                aVar6.f2099h.setValue(arrayListJ);
                if (!z2 && !ji1.s(this.this$0.t())) {
                    LiveEventBus.get("catalogue_data_update").post(Boxing.boxInt(1));
                    rea.g(R.string.episode_offline_tips);
                } else if (this.$needResetData.element) {
                    LiveEventBus.get("catalogue_data_update").post(Boxing.boxInt(1));
                    interactPlayletEntity = this.this$0.r;
                    if (interactPlayletEntity == null) {
                        interactPlayletEntity2 = this.this$0.r;
                        interactPlayletEntity2.getClass();
                        if (interactPlayletEntity2.getVip_status() == 2) {
                            l lVar = xxa.a;
                            userInfoB = lVar.B();
                            if (userInfoB != null) {
                                account2.setSub_status(2);
                            }
                            userInfoB2 = lVar.B();
                            if (userInfoB2 != null) {
                                account.setVip_status(2);
                            }
                            g gVar = g.a;
                            if (!g.K()) {
                                g.s0(true);
                                rea.g(R.string.vip_expired);
                            }
                        } else {
                            rea.g(R.string.episode_offline_tips);
                        }
                    } else {
                        interactPlayletEntity2 = this.this$0.r;
                        interactPlayletEntity2.getClass();
                        if (interactPlayletEntity2.getVip_status() == 2) {
                            l lVar2 = xxa.a;
                            userInfoB = lVar2.B();
                            if (userInfoB != null) {
                                account2.setSub_status(2);
                            }
                            userInfoB2 = lVar2.B();
                            if (userInfoB2 != null) {
                                account.setVip_status(2);
                            }
                            g gVar2 = g.a;
                            if (!g.K()) {
                                g.s0(true);
                                rea.g(R.string.vip_expired);
                            }
                        } else {
                            rea.g(R.string.episode_offline_tips);
                        }
                    }
                } else {
                    a aVar7 = this.this$0;
                    InteractEntity interactEntity = aVar7.s;
                    interactEntity.getClass();
                    int iR = aVar7.r(interactEntity.getChapter_id()) - 1;
                    if (iR >= 0) {
                        InteractCatalogBean interactCatalogBean = (InteractCatalogBean) aVar7.j.get(iR);
                        if (aVar7.C() || aVar7.B() || interactCatalogBean.is_lock() == 1) {
                            LiveEventBus.get("catalogue_data_update").post(Boxing.boxInt(1));
                            interactPlayletEntity = this.this$0.r;
                            if (interactPlayletEntity == null && interactPlayletEntity.getLimit_free_status() == 2) {
                                rea.g(R.string.free_expired);
                            } else {
                                interactPlayletEntity2 = this.this$0.r;
                                interactPlayletEntity2.getClass();
                                if (interactPlayletEntity2.getVip_status() == 2) {
                                    l lVar3 = xxa.a;
                                    userInfoB = lVar3.B();
                                    if (userInfoB != null && (user_info2 = userInfoB.getUser_info()) != null && (account2 = user_info2.getAccount()) != null) {
                                        account2.setSub_status(2);
                                    }
                                    userInfoB2 = lVar3.B();
                                    if (userInfoB2 != null && (user_info = userInfoB2.getUser_info()) != null && (account = user_info.getAccount()) != null) {
                                        account.setVip_status(2);
                                    }
                                    g gVar3 = g.a;
                                    if (!g.K()) {
                                        g.s0(true);
                                        rea.g(R.string.vip_expired);
                                    }
                                } else {
                                    rea.g(R.string.episode_offline_tips);
                                }
                            }
                        }
                    }
                    rv.C("interact_Player", "CATALOGUE_DATA_UPDATE    0");
                    a aVar8 = this.this$0;
                    InteractEntity interactEntity2 = aVar8.s;
                    if (interactEntity2 != null) {
                        a.G(aVar8, interactEntity2.getBook_id(), interactEntity2.getChapter_id(), 0, 0, 108);
                    }
                    LiveEventBus.get("catalogue_data_update").post(Boxing.boxInt(0));
                }
            } else {
                aVar5.f2099h.setValue(arrayListJ);
                this.this$0.b.setValue(Boxing.boxInt(-2));
            }
            this.this$0.S.setValue(Boxing.boxBoolean(true));
            a aVar9 = this.this$0;
            aVar9.M = aVar9.N;
            if (aVar9.z()) {
                InteractPlayletEntity interactPlayletEntity4 = this.this$0.r;
                interactPlayletEntity4.getClass();
                interactPlayletEntity4.getBook_id().getClass();
            }
            a aVar10 = this.this$0;
            aVar10.a0 = false;
            InteractPlayletEntity interactPlayletEntity5 = aVar10.r;
            if (interactPlayletEntity5 != null) {
                aVar10.h(null, null, new InteractViewModel$requestDramaPackageIdsInBackground$1(interactPlayletEntity5.getBook_id(), null));
            }
            a aVar11 = this.this$0;
            aVar11.getClass();
            aVar11.h("api/video/hall/redPoint", new c35(1), new InteractViewModel$getEarnRewardsStatus$2(eq8.a.b(), aVar11, null));
            a aVar12 = this.this$0;
            aVar12.z = false;
            aVar12.Q = false;
            return Unit.a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InteractViewModel$loadDetailAndCatalogue$2(a aVar, String str, Ref$BooleanRef ref$BooleanRef, Continuation<? super InteractViewModel$loadDetailAndCatalogue$2> continuation) {
        super(2, continuation);
        this.this$0 = aVar;
        this.$bookId = str;
        this.$needResetData = ref$BooleanRef;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new InteractViewModel$loadDetailAndCatalogue$2(this.this$0, this.$bookId, this.$needResetData, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((InteractViewModel$loadDetailAndCatalogue$2) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code duplicated, block: B:107:0x01cf A[Catch: Exception -> 0x002f, TRY_LEAVE, TryCatch #1 {Exception -> 0x002f, blocks: (B:11:0x002a, B:34:0x00a0, B:36:0x00a6, B:38:0x00ac, B:41:0x00b4, B:43:0x00ba, B:45:0x00c0, B:47:0x00ca, B:49:0x00d2, B:50:0x00d5, B:52:0x00db, B:54:0x00e3, B:56:0x00e9, B:58:0x00ef, B:59:0x00f2, B:61:0x00f8, B:63:0x00fe, B:65:0x0104, B:66:0x0107, B:68:0x010d, B:70:0x0113, B:72:0x0119, B:74:0x011f, B:77:0x0126, B:79:0x012c, B:81:0x0132, B:82:0x0136, B:84:0x013c, B:85:0x0140, B:87:0x016a, B:89:0x0176, B:91:0x0184, B:92:0x0191, B:93:0x0197, B:102:0x01c6, B:104:0x01c8, B:105:0x01c9, B:106:0x01ca, B:107:0x01cf, B:14:0x0032, B:27:0x0068, B:29:0x0071, B:31:0x0077, B:17:0x0040, B:24:0x005e, B:20:0x0057, B:94:0x0198, B:96:0x019e, B:98:0x01aa, B:101:0x01b2), top: B:117:0x000b, inners: #0 }] */
    /* JADX WARN: Code duplicated, block: B:36:0x00a6 A[Catch: Exception -> 0x002f, TryCatch #1 {Exception -> 0x002f, blocks: (B:11:0x002a, B:34:0x00a0, B:36:0x00a6, B:38:0x00ac, B:41:0x00b4, B:43:0x00ba, B:45:0x00c0, B:47:0x00ca, B:49:0x00d2, B:50:0x00d5, B:52:0x00db, B:54:0x00e3, B:56:0x00e9, B:58:0x00ef, B:59:0x00f2, B:61:0x00f8, B:63:0x00fe, B:65:0x0104, B:66:0x0107, B:68:0x010d, B:70:0x0113, B:72:0x0119, B:74:0x011f, B:77:0x0126, B:79:0x012c, B:81:0x0132, B:82:0x0136, B:84:0x013c, B:85:0x0140, B:87:0x016a, B:89:0x0176, B:91:0x0184, B:92:0x0191, B:93:0x0197, B:102:0x01c6, B:104:0x01c8, B:105:0x01c9, B:106:0x01ca, B:107:0x01cf, B:14:0x0032, B:27:0x0068, B:29:0x0071, B:31:0x0077, B:17:0x0040, B:24:0x005e, B:20:0x0057, B:94:0x0198, B:96:0x019e, B:98:0x01aa, B:101:0x01b2), top: B:117:0x000b, inners: #0 }] */
    /* JADX WARN: Code duplicated, block: B:37:0x00ab  */
    /* JADX WARN: Code restructure failed: missing block: B:111:0x022a, code lost:
    
        if (defpackage.ki1.S(r12, r1, r11) == r0) goto L112;
     */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r12) {
        /*
            Method dump skipped, instruction units count: 560
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.newleaf.app.android.victor.interackPlayer.viewmodel.InteractViewModel$loadDetailAndCatalogue$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
