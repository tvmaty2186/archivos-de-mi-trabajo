package defpackage;

import android.app.Activity;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.view.MotionEvent;
import androidx.work.DirectExecutor;
import com.applovin.impl.g0;
import com.applovin.impl.j7;
import com.applovin.impl.m5;
import com.applovin.impl.n2;
import com.applovin.impl.sdk.ad.b;
import com.applovin.impl.sdk.l;
import com.applovin.impl.v0;
import com.applovin.impl.v2;
import com.applovin.impl.w2;
import com.applovin.mediation.adapter.listeners.MaxSignalCollectionListener;
import com.applovin.mediation.adapters.UnityAdsMediationAdapter;
import com.appsflyer.AFAdRevenueData;
import com.appsflyer.AdRevenueScheme;
import com.appsflyer.AppsFlyerAdNetworkEventType;
import com.appsflyer.AppsFlyerLib;
import com.appsflyer.AppsFlyerProperties;
import com.appsflyer.MediationNetwork;
import com.cms.ad.sdk.api.ump.UmpManager;
import com.facebook.react.devsupport.InspectorFlags;
import com.facebook.react.devsupport.inspector.FrameTimingsObserver;
import com.facebook.react.devsupport.inspector.TracingState;
import com.facebook.react.devsupport.inspector.TracingStateListener;
import com.facebook.react.runtime.ReactHostImpl;
import com.facebook.react.runtime.ReactHostInspectorTarget;
import com.google.android.datatransport.Priority;
import com.google.android.datatransport.runtime.firebase.transport.LogEventDropped$Reason;
import com.google.android.gms.ads.AdFormat;
import com.google.android.gms.ads.AdValue;
import com.google.android.gms.ads.AdapterResponseInfo;
import com.google.android.gms.ads.OnPaidEventListener;
import com.google.android.gms.ads.rewarded.RewardedAd;
import com.google.android.gms.ads.rewarded.RewardedAdLoadCallback;
import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.Task;
import com.google.android.ump.ConsentInformation;
import com.google.android.ump.FormError;
import com.mbridge.msdk.config.component.load.downloader.core.g;
import com.mbridge.msdk.config.component.load.downloader.database.c;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.videoplayer.d;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.videoplayer.f;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.videoplayer.i;
import com.newleaf.app.android.victor.ad.AdReportInfo;
import com.newleaf.app.android.victor.report.kissreport.a;
import com.unity3d.ads.IUnityAdsTokenListener;
import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import java.io.File;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.Currency;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.ListIterator;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class hf6 implements xo1, ol3, lc2, kq5, TracingStateListener, Continuation, OnPaidEventListener, k29, q3a, ConsentInformation.OnConsentInfoUpdateFailureListener, IUnityAdsTokenListener, z3a, py0, d54, a22, c.a, w2.a, v0.c {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ hf6(int i2, Object obj, Object obj2) {
        this.a = i2;
        this.b = obj;
        this.c = obj2;
    }

    @Override // com.applovin.impl.w2.a
    public void a(n2 n2Var, v2 v2Var) {
        int i2 = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (i2) {
            case 24:
                ((g0) obj2).a((List) obj, n2Var, v2Var);
                break;
            default:
                ((j7) obj2).a((l) obj, n2Var, v2Var);
                break;
        }
    }

    @Override // defpackage.xo1
    public void accept(Object obj) {
        u13 u13Var = (u13) this.b;
        ((kf6) obj).d(u13Var.a, u13Var.b, (xd6) this.c);
    }

    @Override // defpackage.k29
    public Object apply(Object obj) {
        int i2 = this.a;
        Object obj2 = this.c;
        Object obj3 = this.b;
        switch (i2) {
            case 9:
                m29 m29Var = (m29) obj3;
                y90 y90Var = (y90) obj2;
                SQLiteDatabase sQLiteDatabase = (SQLiteDatabase) obj;
                x80 x80Var = m29Var.d;
                ArrayList arrayListK = m29Var.k(sQLiteDatabase, y90Var, x80Var.b);
                for (Priority priority : Priority.values()) {
                    if (priority != y90Var.c) {
                        int size = x80Var.b - arrayListK.size();
                        if (size <= 0) {
                            break;
                        }
                        arrayListK.addAll(m29Var.k(sQLiteDatabase, y90Var.b(priority), size));
                    }
                }
                HashMap map = new HashMap();
                StringBuilder sb = new StringBuilder("event_id IN (");
                for (int i3 = 0; i3 < arrayListK.size(); i3++) {
                    sb.append(((l90) arrayListK.get(i3)).a);
                    if (i3 < arrayListK.size() - 1) {
                        sb.append(',');
                    }
                }
                sb.append(')');
                Cursor cursorQuery = sQLiteDatabase.query("event_metadata", new String[]{"event_id", "name", "value"}, sb.toString(), null, null, null, null);
                try {
                    Cursor cursor = cursorQuery;
                    while (cursor.moveToNext()) {
                        long j = cursor.getLong(0);
                        Set hashSet = (Set) map.get(Long.valueOf(j));
                        if (hashSet == null) {
                            hashSet = new HashSet();
                            map.put(Long.valueOf(j), hashSet);
                        }
                        hashSet.add(new l29(cursor.getString(1), cursor.getString(2)));
                        break;
                    }
                    cursorQuery.close();
                    ListIterator listIterator = arrayListK.listIterator();
                    while (listIterator.hasNext()) {
                        l90 l90Var = (l90) listIterator.next();
                        long j2 = l90Var.a;
                        if (map.containsKey(Long.valueOf(j2))) {
                            v80 v80VarC = l90Var.c.c();
                            for (l29 l29Var : (Set) map.get(Long.valueOf(j2))) {
                                v80VarC.a(l29Var.a, l29Var.b);
                            }
                            listIterator.set(new l90(j2, l90Var.b, v80VarC.b()));
                        }
                    }
                    return arrayListK;
                } catch (Throwable th) {
                    cursorQuery.close();
                    throw th;
                }
            default:
                return ((b) obj3).a((MotionEvent) obj2, (m5) obj);
        }
    }

    @Override // defpackage.py0
    public Object attachCompleter(androidx.concurrent.futures.b bVar) {
        Executor executor = (Executor) this.b;
        Function0 function0 = (Function0) this.c;
        AtomicBoolean atomicBoolean = new AtomicBoolean(false);
        int i2 = 1;
        av5 av5Var = new av5(atomicBoolean, 1);
        DirectExecutor directExecutor = DirectExecutor.INSTANCE;
        ew8 ew8Var = bVar.c;
        if (ew8Var != null) {
            ew8Var.addListener(av5Var, directExecutor);
        }
        executor.execute(new bv5(atomicBoolean, bVar, function0, i2));
        return Unit.a;
    }

    @Override // defpackage.ol3
    public void b(File file) {
        ul6 ul6Var = (ul6) this.b;
        ll6 ll6Var = (ll6) this.c;
        file.getClass();
        ul6Var.g = ll6Var;
        ul6Var.f = file;
        Runnable runnable = ul6Var.f4302h;
        if (runnable != null) {
            runnable.run();
        }
    }

    @Override // defpackage.a22
    /* JADX INFO: renamed from: createDataSource */
    public c22 mo1createDataSource() {
        int i2 = this.a;
        Object obj = this.c;
        String str = (String) this.b;
        switch (i2) {
            case 21:
                return new f(str, ((d) obj).c);
            default:
                i iVar = (i) obj;
                f fVar = new f(str, iVar.c);
                iVar.q = fVar;
                return fVar;
        }
    }

    @Override // defpackage.z3a
    public Object execute() {
        int i2 = this.a;
        Object obj = this.c;
        lwa lwaVar = (lwa) this.b;
        switch (i2) {
            case 14:
                Iterable iterable = (Iterable) obj;
                m29 m29Var = lwaVar.c;
                m29Var.getClass();
                if (iterable.iterator().hasNext()) {
                    m29Var.d().compileStatement("DELETE FROM events WHERE _id in ".concat(m29.p(iterable))).execute();
                }
                break;
            default:
                for (Map.Entry entry : ((HashMap) obj).entrySet()) {
                    lwaVar.f3603i.m(((Integer) entry.getValue()).intValue(), LogEventDropped$Reason.INVALID_PAYLOD, (String) entry.getKey());
                }
                break;
        }
        return null;
    }

    @Override // defpackage.lc2
    public void g(tb8 tb8Var) {
        lc2 lc2Var = (lc2) this.b;
        lc2 lc2Var2 = (lc2) this.c;
        lc2Var.g(tb8Var);
        lc2Var2.g(tb8Var);
    }

    @Override // defpackage.kq5
    public Object get() {
        int i2 = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (i2) {
            case 4:
                return "Downgrade detected: " + ((l1b) obj2) + " -> " + ((l1b) obj);
            case 16:
                return "(" + ((wlb) obj2).d + ") onWaterfallRequestFail - " + ((String) obj);
            default:
                i0c i0cVar = (i0c) obj2;
                return i0cVar.c + " (" + i0cVar.d + ") - Header bidding collect fail - " + ((eb0) obj);
        }
    }

    @Override // com.google.android.ump.ConsentInformation.OnConsentInfoUpdateFailureListener
    public void onConsentInfoUpdateFailure(FormError formError) {
        UmpManager.gatherConsent$lambda$5((UmpManager) this.b, (UmpManager.OnConsentGatheringCompleteListener) this.c, formError);
    }

    @Override // com.google.android.gms.ads.OnPaidEventListener
    public void onPaidEvent(AdValue adValue) {
        Object obj;
        Object obj2;
        rs9 rs9Var;
        int i2 = this.a;
        Object obj3 = this.c;
        Object obj4 = this.b;
        switch (i2) {
            case 7:
                RewardedAd rewardedAd = (RewardedAd) obj4;
                my8 my8Var = (my8) obj3;
                adValue.getClass();
                try {
                    long valueMicros = adValue.getValueMicros();
                    String currencyCode = adValue.getCurrencyCode();
                    currencyCode.getClass();
                    int precisionType = adValue.getPrecisionType();
                    String adUnitId = rewardedAd.getAdUnitId();
                    adUnitId.getClass();
                    AdapterResponseInfo loadedAdapterResponseInfo = rewardedAd.getResponseInfo().getLoadedAdapterResponseInfo();
                    loadedAdapterResponseInfo.getClass();
                    String adSourceName = loadedAdapterResponseInfo.getAdSourceName();
                    adSourceName.getClass();
                    String adSourceId = loadedAdapterResponseInfo.getAdSourceId();
                    adSourceId.getClass();
                    String adSourceInstanceName = loadedAdapterResponseInfo.getAdSourceInstanceName();
                    adSourceInstanceName.getClass();
                    String adSourceInstanceId = loadedAdapterResponseInfo.getAdSourceInstanceId();
                    adSourceInstanceId.getClass();
                    HashMap map = new HashMap();
                    map.put("valueMicros", Long.valueOf(valueMicros));
                    map.put(AppsFlyerProperties.CURRENCY_CODE, currencyCode);
                    map.put("precision", Integer.valueOf(precisionType));
                    map.put(HandleInvocationsFromAdViewer.KEY_AD_UNIT_ID, adUnitId);
                    map.put("adSourceName", adSourceName);
                    map.put("adSourceId", adSourceId);
                    map.put("adSourceInstanceName", adSourceInstanceName);
                    map.put("adSourceInstanceId", adSourceInstanceId);
                    String string = map.toString();
                    string.getClass();
                    my8.c(my8Var, "impression", string, null, 12);
                    Lazy lazy = lj3.a;
                    double d = valueMicros / 1000000.0d;
                    AdReportInfo adReportInfo = my8Var.f3684h;
                    lj3.a(adReportInfo != null ? adReportInfo.getStoryId() : null, d);
                    AdReportInfo adReportInfo2 = my8Var.f3684h;
                    a.a(adReportInfo2 != null ? adReportInfo2.getStoryId() : null, d);
                    uc ucVar = my8Var.k;
                    if (ucVar != null) {
                        ucVar.A(string, d, adUnitId, AdFormat.REWARDED);
                    }
                    HashMap map2 = new HashMap();
                    map2.put(AdRevenueScheme.COUNTRY, "US");
                    map2.put("ad_unit", adUnitId);
                    map2.put("ad_type", AppsFlyerAdNetworkEventType.REWARDED.toString());
                    map2.put(AdRevenueScheme.PLACEMENT, "place");
                    MediationNetwork mediationNetwork = MediationNetwork.GOOGLE_ADMOB;
                    String currencyCode2 = Currency.getInstance(Locale.US).getCurrencyCode();
                    currencyCode2.getClass();
                    AppsFlyerLib.getInstance().logAdRevenue(new AFAdRevenueData(adSourceName, mediationNetwork, currencyCode2, d), map2);
                    jna.a0(adValue);
                } catch (Exception e) {
                    e.printStackTrace();
                    return;
                }
                break;
            case 8:
                ny8 ny8Var = (ny8) obj4;
                RewardedAd rewardedAd2 = (RewardedAd) obj3;
                adValue.getClass();
                try {
                    long valueMicros2 = adValue.getValueMicros();
                    String currencyCode3 = adValue.getCurrencyCode();
                    currencyCode3.getClass();
                    int precisionType2 = adValue.getPrecisionType();
                    try {
                        obj = "adSourceInstanceName";
                        obj2 = HandleInvocationsFromAdViewer.KEY_AD_UNIT_ID;
                        try {
                            ny8Var.s = Double.valueOf(new BigDecimal(String.valueOf(valueMicros2 / 1000.0d)).setScale(2, RoundingMode.HALF_UP).doubleValue());
                        } catch (Exception e2) {
                            e = e2;
                            e.printStackTrace();
                        }
                    } catch (Exception e3) {
                        e = e3;
                        obj = "adSourceInstanceName";
                        obj2 = HandleInvocationsFromAdViewer.KEY_AD_UNIT_ID;
                    }
                    rv.r(ny8Var.e, "RewardAdLoader: " + ny8.a(rewardedAd2) + "On Paid Event, adUnitId=" + ny8Var.l + "   valueMicros=" + valueMicros2 + ", currencyCode=" + currencyCode3 + ", precision=" + precisionType2 + "  adListener = " + ny8Var.f3768h);
                    String str = ny8Var.e;
                    String strA = ny8.a(rewardedAd2);
                    Double d2 = ny8Var.s;
                    StringBuilder sb = new StringBuilder("RewardAdLoader: ");
                    sb.append(strA);
                    sb.append("On Paid Event, cache lastAdValue  valueMicros=");
                    sb.append(valueMicros2);
                    sb.append("  mLastAdValue=");
                    sb.append(d2);
                    rv.r(str, sb.toString());
                    String adUnitId2 = rewardedAd2.getAdUnitId();
                    adUnitId2.getClass();
                    AdapterResponseInfo loadedAdapterResponseInfo2 = rewardedAd2.getResponseInfo().getLoadedAdapterResponseInfo();
                    loadedAdapterResponseInfo2.getClass();
                    String adSourceName2 = loadedAdapterResponseInfo2.getAdSourceName();
                    adSourceName2.getClass();
                    String adSourceId2 = loadedAdapterResponseInfo2.getAdSourceId();
                    adSourceId2.getClass();
                    String adSourceInstanceName2 = loadedAdapterResponseInfo2.getAdSourceInstanceName();
                    adSourceInstanceName2.getClass();
                    String adSourceInstanceId2 = loadedAdapterResponseInfo2.getAdSourceInstanceId();
                    adSourceInstanceId2.getClass();
                    HashMap map3 = new HashMap();
                    map3.put("valueMicros", Long.valueOf(valueMicros2));
                    map3.put(AppsFlyerProperties.CURRENCY_CODE, currencyCode3);
                    map3.put("precision", Integer.valueOf(precisionType2));
                    map3.put(obj2, adUnitId2);
                    map3.put("adSourceName", adSourceName2);
                    map3.put("adSourceId", adSourceId2);
                    map3.put(obj, adSourceInstanceName2);
                    map3.put("adSourceInstanceId", adSourceInstanceId2);
                    String string2 = map3.toString();
                    string2.getClass();
                    ny8.e(ny8Var, "impression", string2, null, null, 12);
                    Lazy lazy2 = lj3.a;
                    double d3 = valueMicros2 / 1000000.0d;
                    AdReportInfo adReportInfo3 = ny8Var.v;
                    lj3.a(adReportInfo3 != null ? adReportInfo3.getStoryId() : null, d3);
                    AdReportInfo adReportInfo4 = ny8Var.v;
                    a.a(adReportInfo4 != null ? adReportInfo4.getStoryId() : null, d3);
                    uc ucVar2 = ny8Var.f3768h;
                    if (ucVar2 != null) {
                        ucVar2.A(string2, d3, adUnitId2, AdFormat.REWARDED);
                    }
                    HashMap map4 = new HashMap();
                    map4.put(AdRevenueScheme.COUNTRY, "US");
                    map4.put("ad_unit", adUnitId2);
                    map4.put("ad_type", AppsFlyerAdNetworkEventType.REWARDED.toString());
                    map4.put(AdRevenueScheme.PLACEMENT, "place");
                    MediationNetwork mediationNetwork2 = MediationNetwork.GOOGLE_ADMOB;
                    String currencyCode4 = Currency.getInstance(Locale.US).getCurrencyCode();
                    currencyCode4.getClass();
                    AppsFlyerLib.getInstance().logAdRevenue(new AFAdRevenueData(adSourceName2, mediationNetwork2, currencyCode4, d3), map4);
                    jna.a0(adValue);
                } catch (Exception e4) {
                    e4.printStackTrace();
                    return;
                }
                break;
            default:
                rs9 rs9Var2 = (rs9) obj4;
                RewardedAd rewardedAd3 = (RewardedAd) obj3;
                adValue.getClass();
                try {
                    long valueMicros3 = adValue.getValueMicros();
                    String currencyCode5 = adValue.getCurrencyCode();
                    currencyCode5.getClass();
                    int precisionType3 = adValue.getPrecisionType();
                    rs9Var2.getClass();
                    rs9Var2.c(rs9.a(rewardedAd3) + "On Paid Event, adUnitId=" + rs9Var2.f4073h + "   valueMicros=" + valueMicros3 + ", currencyCode=" + currencyCode5 + ", precision=" + precisionType3 + "  adListener = " + rs9Var2.q);
                    String adUnitId3 = rewardedAd3.getAdUnitId();
                    adUnitId3.getClass();
                    AdapterResponseInfo loadedAdapterResponseInfo3 = rewardedAd3.getResponseInfo().getLoadedAdapterResponseInfo();
                    loadedAdapterResponseInfo3.getClass();
                    String adSourceName3 = loadedAdapterResponseInfo3.getAdSourceName();
                    adSourceName3.getClass();
                    String adSourceId3 = loadedAdapterResponseInfo3.getAdSourceId();
                    adSourceId3.getClass();
                    String adSourceInstanceName3 = loadedAdapterResponseInfo3.getAdSourceInstanceName();
                    adSourceInstanceName3.getClass();
                    String adSourceInstanceId3 = loadedAdapterResponseInfo3.getAdSourceInstanceId();
                    adSourceInstanceId3.getClass();
                    HashMap map5 = new HashMap();
                    map5.put("valueMicros", Long.valueOf(valueMicros3));
                    map5.put(AppsFlyerProperties.CURRENCY_CODE, currencyCode5);
                    map5.put("precision", Integer.valueOf(precisionType3));
                    map5.put(HandleInvocationsFromAdViewer.KEY_AD_UNIT_ID, adUnitId3);
                    map5.put("adSourceName", adSourceName3);
                    map5.put("adSourceId", adSourceId3);
                    map5.put("adSourceInstanceName", adSourceInstanceName3);
                    map5.put("adSourceInstanceId", adSourceInstanceId3);
                    String string3 = map5.toString();
                    string3.getClass();
                    try {
                        rs9.d(rs9Var2, "impression", string3, null, null, 12);
                        rs9Var = rs9Var2;
                        try {
                            Lazy lazy3 = lj3.a;
                            double d4 = valueMicros3 / 1000000.0d;
                            AdReportInfo adReportInfo5 = rs9Var.n;
                            lj3.a(adReportInfo5 != null ? adReportInfo5.getStoryId() : null, d4);
                            AdReportInfo adReportInfo6 = rs9Var.n;
                            a.a(adReportInfo6 != null ? adReportInfo6.getStoryId() : null, d4);
                            uc ucVar3 = rs9Var.q;
                            if (ucVar3 != null) {
                                ucVar3.A(string3, d4, adUnitId3, AdFormat.REWARDED);
                            }
                            HashMap map6 = new HashMap();
                            map6.put(AdRevenueScheme.COUNTRY, "US");
                            map6.put("ad_unit", adUnitId3);
                            map6.put("ad_type", AppsFlyerAdNetworkEventType.REWARDED.toString());
                            map6.put(AdRevenueScheme.PLACEMENT, "place");
                            MediationNetwork mediationNetwork3 = MediationNetwork.GOOGLE_ADMOB;
                            String currencyCode6 = Currency.getInstance(Locale.US).getCurrencyCode();
                            currencyCode6.getClass();
                            AppsFlyerLib.getInstance().logAdRevenue(new AFAdRevenueData(adSourceName3, mediationNetwork3, currencyCode6, d4), map6);
                            jna.a0(adValue);
                            Unit unit = Unit.a;
                        } catch (Throwable th) {
                            th = th;
                            th.printStackTrace();
                            rs9Var.c("onPaidEvent  Exception=" + th);
                            Unit unit2 = Unit.a;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        rs9Var = rs9Var2;
                    }
                } catch (Throwable th3) {
                    th = th3;
                    rs9Var = rs9Var2;
                }
                break;
        }
    }

    @Override // com.facebook.react.devsupport.inspector.TracingStateListener
    public void onStateChanged(TracingState tracingState, boolean z) {
        ReactHostImpl reactHostImpl = (ReactHostImpl) this.b;
        ReactHostInspectorTarget reactHostInspectorTarget = (ReactHostInspectorTarget) this.c;
        AtomicInteger atomicInteger = ReactHostImpl.z;
        tracingState.getClass();
        int i2 = wi8.$EnumSwitchMapping$0[tracingState.ordinal()];
        if (i2 == 1 || i2 == 2) {
            if (InspectorFlags.getFrameRecordingEnabled()) {
                FrameTimingsObserver frameTimingsObserver = new FrameTimingsObserver(z, new rz7(reactHostInspectorTarget, 8));
                Activity activityB = reactHostImpl.b();
                frameTimingsObserver.setCurrentWindow(activityB != null ? activityB.getWindow() : null);
                frameTimingsObserver.start();
                reactHostImpl.u = frameTimingsObserver;
                return;
            }
            return;
        }
        if (i2 != 3) {
            l2c.g();
            return;
        }
        FrameTimingsObserver frameTimingsObserver2 = reactHostImpl.u;
        if (frameTimingsObserver2 != null) {
            frameTimingsObserver2.stop();
        }
        reactHostImpl.u = null;
    }

    @Override // com.unity3d.ads.IUnityAdsTokenListener
    public void onUnityAdsTokenReady(String str) {
        ((UnityAdsMediationAdapter) this.b).lambda$collectSignal$0((MaxSignalCollectionListener) this.c, str);
    }

    @Override // com.google.android.gms.tasks.Continuation
    public Object then(Task task) {
        py5 py5Var = (py5) this.b;
        String str = (String) this.c;
        synchronized (py5Var) {
            ((uy) py5Var.c).remove(str);
        }
        return task;
    }

    public /* synthetic */ hf6(RewardedAdLoadCallback rewardedAdLoadCallback, Object obj, Object obj2, int i2) {
        this.a = i2;
        this.b = obj;
        this.c = obj2;
    }

    @Override // com.applovin.impl.v0.c
    public void a(v0.b bVar) {
        ((v0) this.b).a((v0.c) this.c, bVar);
    }

    @Override // com.mbridge.msdk.config.component.load.downloader.database.c.a
    public void a(com.mbridge.msdk.config.component.load.downloader.database.b bVar) {
        ((g) this.b).a((CountDownLatch) this.c, bVar);
    }
}
