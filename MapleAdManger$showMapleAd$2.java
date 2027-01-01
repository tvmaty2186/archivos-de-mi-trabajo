package com.newleaf.app.android.victor.ad.mapleAd;

import android.content.Context;
import android.content.Intent;
import com.google.android.gms.ads.AdError;
import com.newleaf.app.android.victor.ad.AdReportInfo;
import com.newleaf.app.android.victor.database.MapleAdEntity;
import com.newleaf.app.android.victor.report.kissreport.c;
import defpackage.j2b;
import defpackage.ki1;
import defpackage.lt8;
import defpackage.m55;
import defpackage.ow2;
import defpackage.pa2;
import defpackage.rv;
import defpackage.u82;
import defpackage.uc;
import defpackage.ws1;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.b;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref$BooleanRef;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)Z"}, k = 3, mv = {2, 3, 0})
@DebugMetadata(c = "com.newleaf.app.android.victor.ad.mapleAd.MapleAdManger$showMapleAd$2", f = "MapleAdManger.kt", i = {0}, l = {283}, m = "invokeSuspend", n = {"entity"}, nl = {286}, s = {"L$0"}, v = 2)
final class MapleAdManger$showMapleAd$2 extends SuspendLambda implements Function2<ws1, Continuation<? super Boolean>, Object> {
    final /* synthetic */ Ref$BooleanRef $adStarted;
    final /* synthetic */ Context $context;
    final /* synthetic */ AdReportInfo $reportInfo;
    final /* synthetic */ MapleAdEntity $validEntity;
    Object L$0;
    int label;

    /* JADX INFO: renamed from: com.newleaf.app.android.victor.ad.mapleAd.MapleAdManger$showMapleAd$2$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V"}, k = 3, mv = {2, 3, 0})
    @DebugMetadata(c = "com.newleaf.app.android.victor.ad.mapleAd.MapleAdManger$showMapleAd$2$1", f = "MapleAdManger.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
        final /* synthetic */ MapleAdEntity $entity;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(MapleAdEntity mapleAdEntity, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$entity = mapleAdEntity;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$entity, continuation);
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
            b.b(obj);
            a aVar = a.a;
            a.f(this.$entity);
            return Unit.a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MapleAdManger$showMapleAd$2(MapleAdEntity mapleAdEntity, Context context, AdReportInfo adReportInfo, Ref$BooleanRef ref$BooleanRef, Continuation<? super MapleAdManger$showMapleAd$2> continuation) {
        super(2, continuation);
        this.$validEntity = mapleAdEntity;
        this.$context = context;
        this.$reportInfo = adReportInfo;
        this.$adStarted = ref$BooleanRef;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new MapleAdManger$showMapleAd$2(this.$validEntity, this.$context, this.$reportInfo, this.$adStarted, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Boolean> continuation) {
        return ((MapleAdManger$showMapleAd$2) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i2 = this.label;
        boolean z = true;
        try {
            if (i2 == 0) {
                b.b(obj);
                MapleAdEntity mapleAdEntity = this.$validEntity;
                if (mapleAdEntity == null) {
                    a aVar = a.a;
                    a.l(this.$context);
                    return Boxing.boxBoolean(false);
                }
                a aVar2 = a.a;
                if (a.k(mapleAdEntity)) {
                    try {
                        a.k = mapleAdEntity.getId().toString();
                        a.g = this.$reportInfo;
                        a.d = a.c;
                        a.j.set(false);
                        rv.r("MapleAdManager", "show maple Ad path: " + mapleAdEntity.getVideoPath());
                        int i3 = MapleAdActivity.G;
                        Context context = this.$context;
                        context.getClass();
                        Intent intent = new Intent(context, (Class<?>) MapleAdActivity.class);
                        intent.putExtra("key_show_maple_ad", mapleAdEntity);
                        context.startActivity(intent);
                        this.$adStarted.element = true;
                    } catch (Exception e) {
                        uc ucVar = a.d;
                        if (ucVar != null) {
                            String message = e.getMessage();
                            if (message == null) {
                                message = "start maple ad error";
                            }
                            AdError adError = new AdError(0, message, "");
                            String id = mapleAdEntity.getId();
                            id.getClass();
                            uc.n(ucVar, adError, id, null, 8);
                        }
                        z = false;
                    }
                    return Boxing.boxBoolean(z);
                }
                uc ucVar2 = a.c;
                if (ucVar2 != null) {
                    AdError adError2 = new AdError(0, "maple ad expired or cache be delete", "");
                    String id2 = mapleAdEntity.getId();
                    id2.getClass();
                    uc.n(ucVar2, adError2, id2, null, 8);
                }
                c cVar = lt8.a;
                Integer numBoxInt = Boxing.boxInt(0);
                AdReportInfo adReportInfo = this.$reportInfo;
                Integer numBoxInt2 = adReportInfo != null ? Boxing.boxInt(adReportInfo.getLocation()) : null;
                AdReportInfo adReportInfo2 = this.$reportInfo;
                String storyId = adReportInfo2 != null ? adReportInfo2.getStoryId() : null;
                AdReportInfo adReportInfo3 = this.$reportInfo;
                String chapterId = adReportInfo3 != null ? adReportInfo3.getChapterId() : null;
                AdReportInfo adReportInfo4 = this.$reportInfo;
                Integer numBoxInt3 = adReportInfo4 != null ? Boxing.boxInt(adReportInfo4.getChapOrder()) : null;
                AdReportInfo adReportInfo5 = this.$reportInfo;
                String tBookId = adReportInfo5 != null ? adReportInfo5.getTBookId() : null;
                String id3 = mapleAdEntity.getId();
                AdReportInfo adReportInfo6 = this.$reportInfo;
                c.n1(cVar, "fail", numBoxInt, numBoxInt2, "", "", "", storyId, chapterId, numBoxInt3, tBookId, "maple ad expired or cache be delete", null, "rs_ad", id3, 0, adReportInfo6 != null ? adReportInfo6.getPlayTraceId() : null, null, "show_fail", null, null, null, null, null, null, null, null, 66930688);
                pa2 pa2Var = ow2.a;
                u82 u82Var = u82.b;
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(mapleAdEntity, null);
                this.L$0 = SpillingKt.nullOutSpilledVariable(mapleAdEntity);
                this.label = 1;
                if (ki1.S(u82Var, anonymousClass1, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i2 != 1) {
                    j2b.h("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                b.b(obj);
            }
        } catch (CancellationException e2) {
            throw e2;
        } catch (Exception unused) {
        }
        a aVar3 = a.a;
        a.l(this.$context);
        return Boxing.boxBoolean(false);
    }
}
