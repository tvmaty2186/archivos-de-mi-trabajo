package com.newleaf.app.android.victor.ad.mapleAd;

import android.content.Context;
import android.text.TextUtils;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.newleaf.app.android.victor.ad.AdReportInfo;
import com.newleaf.app.android.victor.database.MapleAdEntity;
import com.newleaf.app.android.victor.database.MapleAdRepository;
import com.newleaf.app.android.victor.util.c;
import defpackage.b46;
import defpackage.j2b;
import defpackage.jx5;
import defpackage.ki1;
import defpackage.kl3;
import defpackage.lt8;
import defpackage.m55;
import defpackage.ow2;
import defpackage.pa2;
import defpackage.pz2;
import defpackage.rv;
import defpackage.u82;
import defpackage.uc;
import defpackage.yg4;
import java.io.File;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Lazy;
import kotlin.b;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$BooleanRef;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class a {
    public static uc c;
    public static uc d;
    public static pz2 e;
    public static pz2 f;
    public static AdReportInfo g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static long f1910h;
    public static String k;
    public static final a a = new a();
    public static final Lazy b = kotlin.a.b(new jx5(25));

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final AtomicBoolean f1911i = new AtomicBoolean(false);
    public static final AtomicBoolean j = new AtomicBoolean(false);

    public static final void a(String str, MapleAdInfo mapleAdInfo, Function0 function0) {
        mapleAdInfo.getClass();
        MapleAdEntity mapleAdEntity = new MapleAdEntity(mapleAdInfo.getAd_id(), mapleAdInfo.getPlay_url(), mapleAdInfo.getLanding_page(), mapleAdInfo.getExpired_at(), mapleAdInfo.getCount_down(), str, mapleAdInfo.getVideo_pic(), mapleAdInfo.getTitle(), mapleAdInfo.getContent(), mapleAdInfo.getJump_type(), mapleAdInfo.getAd_position(), mapleAdInfo.getChapter_id());
        Lazy lazy = c.a;
        c.a(new MapleAdManger$downloadSuccess$1(mapleAdEntity, function0, null));
    }

    public static final MapleAdEntity b(String str, boolean z) {
        MapleAdEntity mapleAdByChapterId = !Intrinsics.b(str, "all") ? MapleAdRepository.INSTANCE.getInstance().getMapleAdByChapterId(str) : null;
        return ((!z || Intrinsics.b(str, "all")) && mapleAdByChapterId == null) ? MapleAdRepository.INSTANCE.getInstance().getMapleAdByChapterId("all") : mapleAdByChapterId;
    }

    public static void c() {
        uc ucVar = d;
        k = null;
        g = null;
        f1910h = 0L;
        d = null;
        if (ucVar != null && c == ucVar) {
            c = null;
        }
        f1911i.set(false);
    }

    public static void d(pz2 pz2Var) {
        String absolutePath;
        pz2Var.getClass();
        File fileI = pz2Var.i();
        if (fileI == null || (absolutePath = fileI.getAbsolutePath()) == null) {
            return;
        }
        File file = new File(absolutePath);
        if (file.exists()) {
            file.delete();
        }
    }

    public static void e(int i2) {
        List<MapleAdEntity> mapleAdsByPosition = MapleAdRepository.INSTANCE.getInstance().getMapleAdsByPosition(i2);
        if (mapleAdsByPosition != null) {
            Iterator<T> it = mapleAdsByPosition.iterator();
            while (it.hasNext()) {
                f((MapleAdEntity) it.next());
            }
        }
    }

    public static void f(MapleAdEntity mapleAdEntity) {
        MapleAdRepository.INSTANCE.getInstance().delete(mapleAdEntity);
        String videoPath = mapleAdEntity.getVideoPath();
        if (videoPath != null) {
            File file = new File(videoPath);
            if (file.exists()) {
                file.delete();
            }
        }
    }

    public static void g(Context context, MapleAdInfo mapleAdInfo) {
        context.getClass();
        mapleAdInfo.getClass();
        Lazy lazy = c.a;
        c.c(null, null, null, new MapleAdManger$downLoadAdVideoForEpisode$1(mapleAdInfo, context, null));
    }

    public static kl3 h() {
        return (kl3) b.getValue();
    }

    public static /* synthetic */ Object j(String str, SuspendLambda suspendLambda, int i2) {
        if ((i2 & 1) != 0) {
            str = "all";
        }
        return a.i(str, false, suspendLambda);
    }

    public static boolean k(MapleAdEntity mapleAdEntity) {
        return mapleAdEntity != null && !TextUtils.isEmpty(mapleAdEntity.getVideoPath()) && new File(mapleAdEntity.getVideoPath()).exists() && mapleAdEntity.getExpiredAt() > System.currentTimeMillis() / 1000;
    }

    public static void l(Context context) {
        context.getClass();
        Lazy lazy = c.a;
        c.c(null, "api/video/advert/incentiveList", new MapleAdManger$loadMapleAd$1(null), new MapleAdManger$loadMapleAd$2(context, null));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void m(String str) {
        Integer numValueOf;
        Integer num;
        String playTraceId;
        str.getClass();
        if (Intrinsics.b(k, str) && j.compareAndSet(false, true)) {
            try {
                uc ucVar = d;
                if (ucVar != null) {
                    uc.q(ucVar, str, "rs_ad", null, 4);
                }
                if (f1910h != 0) {
                    int iCurrentTimeMillis = (int) (System.currentTimeMillis() - f1910h);
                    f1910h = 0L;
                    numValueOf = Integer.valueOf(iCurrentTimeMillis);
                } else {
                    numValueOf = null;
                }
                com.newleaf.app.android.victor.report.kissreport.c cVar = lt8.a;
                AdReportInfo adReportInfo = g;
                Integer numValueOf2 = adReportInfo != null ? Integer.valueOf(adReportInfo.getChangeAmount()) : null;
                AdReportInfo adReportInfo2 = g;
                Integer numValueOf3 = adReportInfo2 != null ? Integer.valueOf(adReportInfo2.getLocation()) : null;
                AdReportInfo adReportInfo3 = g;
                String storyId = adReportInfo3 != null ? adReportInfo3.getStoryId() : null;
                AdReportInfo adReportInfo4 = g;
                String chapterId = adReportInfo4 != null ? adReportInfo4.getChapterId() : null;
                AdReportInfo adReportInfo5 = g;
                Integer numValueOf4 = adReportInfo5 != null ? Integer.valueOf(adReportInfo5.getChapOrder()) : null;
                AdReportInfo adReportInfo6 = g;
                String tBookId = adReportInfo6 != null ? adReportInfo6.getTBookId() : null;
                AdReportInfo adReportInfo7 = g;
                if (adReportInfo7 != null) {
                    playTraceId = adReportInfo7.getPlayTraceId();
                    num = null;
                } else {
                    num = null;
                    playTraceId = null;
                }
                Integer num2 = num;
                com.newleaf.app.android.victor.report.kissreport.c.n1(cVar, CampaignEx.JSON_NATIVE_VIDEO_COMPLETE, numValueOf2, numValueOf3, "", "", "", storyId, chapterId, numValueOf4, tBookId, "maple ad expired or cache be delete", numValueOf, "rs_ad", str, 0, playTraceId, null, null, null, null, null, null, null, null, null, null, 67059712);
                AdReportInfo adReportInfo8 = g;
                Integer numValueOf5 = adReportInfo8 != null ? Integer.valueOf(adReportInfo8.getLocation()) : num2;
                AdReportInfo adReportInfo9 = g;
                String storyId2 = adReportInfo9 != null ? adReportInfo9.getStoryId() : num2;
                AdReportInfo adReportInfo10 = g;
                String chapterId2 = adReportInfo10 != null ? adReportInfo10.getChapterId() : num2;
                AdReportInfo adReportInfo11 = g;
                Integer numValueOf6 = adReportInfo11 != null ? Integer.valueOf(adReportInfo11.getChapOrder()) : num2;
                AdReportInfo adReportInfo12 = g;
                String tBookId2 = adReportInfo12 != null ? adReportInfo12.getTBookId() : num2;
                AdReportInfo adReportInfo13 = g;
                com.newleaf.app.android.victor.report.kissreport.c.n1(cVar, "close", 0, numValueOf5, "", "", "", storyId2, chapterId2, numValueOf6, tBookId2, "maple ad expired or cache be delete", null, "rs_ad", str, 0, adReportInfo13 != null ? adReportInfo13.getPlayTraceId() : num2, null, null, null, null, null, null, null, null, null, null, 67061760);
            } finally {
                c();
            }
        }
    }

    public static void n() {
        if (f1911i.get()) {
            return;
        }
        c = null;
    }

    public static void o(uc ucVar) {
        ucVar.getClass();
        if (f1911i.get()) {
            return;
        }
        c = ucVar;
    }

    public static /* synthetic */ Object q(Context context, String str, AdReportInfo adReportInfo, SuspendLambda suspendLambda, int i2) {
        if ((i2 & 2) != 0) {
            str = "all";
        }
        return a.p(context, str, adReportInfo, false, suspendLambda);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object i(String str, boolean z, ContinuationImpl continuationImpl) throws Throwable {
        MapleAdManger$hasValidMapleAd$1 mapleAdManger$hasValidMapleAd$1;
        boolean zBooleanValue;
        if (continuationImpl instanceof MapleAdManger$hasValidMapleAd$1) {
            mapleAdManger$hasValidMapleAd$1 = (MapleAdManger$hasValidMapleAd$1) continuationImpl;
            int i2 = mapleAdManger$hasValidMapleAd$1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                mapleAdManger$hasValidMapleAd$1.label = i2 - Integer.MIN_VALUE;
            } else {
                mapleAdManger$hasValidMapleAd$1 = new MapleAdManger$hasValidMapleAd$1(this, continuationImpl);
            }
        } else {
            mapleAdManger$hasValidMapleAd$1 = new MapleAdManger$hasValidMapleAd$1(this, continuationImpl);
        }
        Object objS = mapleAdManger$hasValidMapleAd$1.result;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i3 = mapleAdManger$hasValidMapleAd$1.label;
        try {
            if (i3 == 0) {
                b.b(objS);
                pa2 pa2Var = ow2.a;
                u82 u82Var = u82.b;
                MapleAdManger$hasValidMapleAd$2 mapleAdManger$hasValidMapleAd$2 = new MapleAdManger$hasValidMapleAd$2(str, z, null);
                mapleAdManger$hasValidMapleAd$1.L$0 = SpillingKt.nullOutSpilledVariable(str);
                mapleAdManger$hasValidMapleAd$1.Z$0 = z;
                mapleAdManger$hasValidMapleAd$1.label = 1;
                objS = ki1.S(u82Var, mapleAdManger$hasValidMapleAd$2, mapleAdManger$hasValidMapleAd$1);
                if (objS == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i3 != 1) {
                    j2b.h("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                b.b(objS);
            }
            zBooleanValue = ((Boolean) objS).booleanValue();
        } catch (CancellationException e2) {
            throw e2;
        } catch (Exception unused) {
            zBooleanValue = false;
        }
        return Boxing.boxBoolean(zBooleanValue);
    }

    /* JADX WARN: Code duplicated, block: B:43:0x00e3  */
    /* JADX WARN: Code duplicated, block: B:50:0x00f2  */
    /* JADX WARN: Code duplicated, block: B:60:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object p(Context context, String str, AdReportInfo adReportInfo, boolean z, ContinuationImpl continuationImpl) throws Throwable {
        MapleAdManger$showMapleAd$1 mapleAdManger$showMapleAd$1;
        MapleAdEntity mapleAdEntity;
        Context context2;
        AdReportInfo adReportInfo2;
        Ref$BooleanRef ref$BooleanRef;
        Throwable th;
        Ref$BooleanRef ref$BooleanRef2;
        if (continuationImpl instanceof MapleAdManger$showMapleAd$1) {
            mapleAdManger$showMapleAd$1 = (MapleAdManger$showMapleAd$1) continuationImpl;
            int i2 = mapleAdManger$showMapleAd$1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                mapleAdManger$showMapleAd$1.label = i2 - Integer.MIN_VALUE;
            } else {
                mapleAdManger$showMapleAd$1 = new MapleAdManger$showMapleAd$1(this, continuationImpl);
            }
        } else {
            mapleAdManger$showMapleAd$1 = new MapleAdManger$showMapleAd$1(this, continuationImpl);
        }
        Object objS = mapleAdManger$showMapleAd$1.result;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i3 = mapleAdManger$showMapleAd$1.label;
        try {
            try {
                if (i3 == 0) {
                    b.b(objS);
                    if (!f1911i.compareAndSet(false, true)) {
                        rv.r("MapleAdManager", "ignore repeated maple ad show request");
                        return Boxing.boxBoolean(false);
                    }
                    pa2 pa2Var = ow2.a;
                    u82 u82Var = u82.b;
                    MapleAdManger$showMapleAd$validEntity$1 mapleAdManger$showMapleAd$validEntity$1 = new MapleAdManger$showMapleAd$validEntity$1(str, z, null);
                    mapleAdManger$showMapleAd$1.L$0 = context;
                    mapleAdManger$showMapleAd$1.L$1 = SpillingKt.nullOutSpilledVariable(str);
                    mapleAdManger$showMapleAd$1.L$2 = adReportInfo;
                    mapleAdManger$showMapleAd$1.Z$0 = z;
                    mapleAdManger$showMapleAd$1.label = 1;
                    objS = ki1.S(u82Var, mapleAdManger$showMapleAd$validEntity$1, mapleAdManger$showMapleAd$1);
                    if (objS == coroutine_suspended) {
                    }
                    return coroutine_suspended;
                }
                if (i3 != 1) {
                    if (i3 != 2) {
                        j2b.h("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    ref$BooleanRef2 = (Ref$BooleanRef) mapleAdManger$showMapleAd$1.L$4;
                    try {
                        b.b(objS);
                        boolean zBooleanValue = ((Boolean) objS).booleanValue();
                        if (!ref$BooleanRef2.element) {
                            c();
                        }
                        return Boxing.boxBoolean(zBooleanValue);
                    } catch (Throwable th2) {
                        th = th2;
                        if (!ref$BooleanRef2.element) {
                            throw th;
                        }
                        c();
                        throw th;
                    }
                }
                z = mapleAdManger$showMapleAd$1.Z$0;
                adReportInfo = (AdReportInfo) mapleAdManger$showMapleAd$1.L$2;
                str = (String) mapleAdManger$showMapleAd$1.L$1;
                context = (Context) mapleAdManger$showMapleAd$1.L$0;
                b.b(objS);
                mapleAdEntity = (MapleAdEntity) objS;
            } catch (CancellationException e2) {
                c();
                throw e2;
            } catch (Exception unused) {
                c();
                mapleAdEntity = null;
            }
            pa2 pa2Var2 = ow2.a;
            yg4 yg4Var = b46.a;
            MapleAdManger$showMapleAd$2 mapleAdManger$showMapleAd$2 = new MapleAdManger$showMapleAd$2(mapleAdEntity, context2, adReportInfo2, ref$BooleanRef, null);
            mapleAdManger$showMapleAd$1.L$0 = SpillingKt.nullOutSpilledVariable(context2);
            mapleAdManger$showMapleAd$1.L$1 = SpillingKt.nullOutSpilledVariable(str);
            mapleAdManger$showMapleAd$1.L$2 = SpillingKt.nullOutSpilledVariable(adReportInfo2);
            mapleAdManger$showMapleAd$1.L$3 = SpillingKt.nullOutSpilledVariable(mapleAdEntity);
            mapleAdManger$showMapleAd$1.L$4 = ref$BooleanRef;
            mapleAdManger$showMapleAd$1.Z$0 = z;
            mapleAdManger$showMapleAd$1.label = 2;
            objS = ki1.S(yg4Var, mapleAdManger$showMapleAd$2, mapleAdManger$showMapleAd$1);
            if (objS != coroutine_suspended) {
                ref$BooleanRef2 = ref$BooleanRef;
                boolean zBooleanValue2 = ((Boolean) objS).booleanValue();
                if (!ref$BooleanRef2.element) {
                    c();
                }
                return Boxing.boxBoolean(zBooleanValue2);
            }
            return coroutine_suspended;
        } catch (Throwable th3) {
            th = th3;
            ref$BooleanRef2 = ref$BooleanRef;
            if (!ref$BooleanRef2.element) {
                throw th;
            }
            c();
            throw th;
        }
        context2 = context;
        adReportInfo2 = adReportInfo;
        ref$BooleanRef = new Ref$BooleanRef();
    }
}
