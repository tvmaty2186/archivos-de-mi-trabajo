package io.bidmachine;

import android.app.Application;
import android.content.Context;
import android.content.SharedPreferences;
import android.os.Handler;
import android.os.SystemClock;
import android.text.TextUtils;
import com.explorestack.protobuf.Struct;
import com.explorestack.protobuf.Value;
import com.unity3d.ads.core.data.datasource.AndroidTcfDataSource;
import defpackage.az5;
import defpackage.b2c;
import defpackage.b7c;
import defpackage.db7;
import defpackage.dd1;
import defpackage.f5c;
import defpackage.g4c;
import defpackage.g8c;
import defpackage.gf8;
import defpackage.h93;
import defpackage.ii3;
import defpackage.in7;
import defpackage.iub;
import defpackage.k7c;
import defpackage.l2c;
import defpackage.lb0;
import defpackage.oz6;
import defpackage.ppb;
import defpackage.pz;
import defpackage.q57;
import defpackage.rl7;
import defpackage.rya;
import defpackage.t4c;
import defpackage.ui1;
import defpackage.w7c;
import defpackage.wt9;
import defpackage.x20;
import defpackage.yza;
import defpackage.zv4;
import io.bidmachine.AnrTracker;
import io.bidmachine.BidMachineSharedPreferenceKt;
import io.bidmachine.CrashTracker;
import io.bidmachine.analytics.AnalyticsConfig;
import io.bidmachine.analytics.BidMachineAnalytics;
import io.bidmachine.internal.C;
import io.bidmachine.internal.w$b;
import io.bidmachine.internal.y;
import io.bidmachine.protobuf.AdCachePlacementControl;
import io.bidmachine.protobuf.AdExtension;
import io.bidmachine.protobuf.InitResponse;
import io.bidmachine.protobuf.TokenConfiguration;
import io.bidmachine.protobuf.sdk.Configuration;
import io.bidmachine.protobuf.sdk.Monitor;
import io.bidmachine.protobuf.sdk.Reader;
import io.bidmachine.protobuf.sdk.RestrictionMode;
import io.bidmachine.t;
import java.util.ArrayList;
import java.util.EnumMap;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONArray;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class t {
    public static final AtomicBoolean E = new AtomicBoolean(false);
    public static volatile t F;
    public long A;
    public ArrayList B;
    public x C;
    public final ppb D;
    public final CopyOnWriteArraySet a = new CopyOnWriteArraySet();
    public final AtomicBoolean b = new AtomicBoolean(false);
    public final AtomicBoolean c = new AtomicBoolean(false);
    public final oz6 d;
    public final rl7 e;
    public final w7c f;
    public final PriceFloorParams g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final AppParams f3268h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final DeviceParams f3269i;
    public final SessionParams j;
    public final pz k;
    public final EnumMap l;
    public final CopyOnWriteArrayList m;
    public final h93 n;
    public final b2c o;
    public final q57 p;
    public final BidMachineAssetCacheInitializer q;
    public final InstallInfoProvider r;
    public Context s;
    public String t;
    public TargetingParams u;
    public Publisher v;
    public boolean w;
    public int x;
    public int y;
    public long z;

    static {
        az5.b = new f5c(7);
        az5.g(az5.a);
    }

    public t() {
        oz6 oz6Var = new oz6((AdExtension.EventConfiguration) null);
        this.d = oz6Var;
        this.e = new rl7(oz6Var);
        w7c w7cVar = new w7c();
        w7cVar.b = new defpackage.n(null, null, null, null, null, null, null, null);
        this.f = w7cVar;
        this.g = new PriceFloorParams().m715addPriceFloor(UUID.randomUUID().toString(), 0.01d);
        this.f3268h = new AppParams(new g4c());
        this.f3269i = new DeviceParams(new DeviceConnectionParams());
        this.j = new SessionParams();
        this.k = new pz(3);
        this.l = new EnumMap(TrackEventType.class);
        this.m = new CopyOnWriteArrayList();
        this.n = new h93();
        this.o = new b2c();
        this.p = new q57(18);
        this.q = new BidMachineAssetCacheInitializer();
        this.r = new InstallInfoProvider();
        this.u = new TargetingParams();
        new CustomParams();
        this.x = 0;
        this.y = 0;
        this.z = 0L;
        this.A = 0L;
        this.B = null;
        this.D = new ppb(this);
    }

    public static t c() {
        t tVar;
        t tVar2 = F;
        if (tVar2 != null) {
            return tVar2;
        }
        synchronized (t.class) {
            try {
                tVar = F;
                if (tVar == null) {
                    tVar = new t();
                    F = tVar;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return tVar;
    }

    public static void h(Context context) {
        if (E.compareAndSet(false, true)) {
            Handler handler = rya.a;
            try {
                if (t4c.a.compareAndSet(false, true)) {
                    try {
                        Context applicationContext = context.getApplicationContext();
                        if (applicationContext instanceof Application) {
                            ((Application) applicationContext).registerActivityLifecycleCallbacks(new zv4(2));
                        }
                    } catch (Throwable th) {
                        az5.i(th);
                    }
                }
            } catch (Throwable unused) {
            }
            try {
                BidMachineAnalytics.initialize(context);
            } catch (Throwable unused2) {
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0095  */
    /* JADX WARN: Code duplicated, block: B:34:0x00b6  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:19:0x0095 -> B:20:0x0096). Please report as a decompilation issue!!! */
    public final b7c a(y yVar) {
        Integer numValueOf;
        Boolean boolValueOf;
        ArrayList arrayList;
        io.bidmachine.internal.i iVar;
        io.bidmachine.internal.k kVar;
        io.bidmachine.internal.k kVar2;
        io.bidmachine.internal.k kVar3;
        io.bidmachine.internal.k kVar4;
        C c;
        w7c w7cVar = this.f;
        String sessionId = SessionManager.get().getSessionId();
        w7cVar.getClass();
        sessionId.getClass();
        defpackage.n nVar = w7cVar.b;
        wt9 wt9Var = w7cVar.a;
        int i2 = 0;
        w$b w_b = null;
        if (wt9Var == null) {
            az5.d.j("PrivacyManager", new l2c(29));
            iVar = new io.bidmachine.internal.i(null, null, null, null, null, null, null);
        } else {
            String strH = gf8.H((SharedPreferences) wt9Var.b, "IABConsent_ConsentString");
            String strH2 = gf8.H((SharedPreferences) wt9Var.b, "IABConsent_SubjectToGDPR");
            Boolean boolValueOf2 = strH2 != null ? Boolean.valueOf(strH2.equals("1")) : null;
            String strH3 = gf8.H((SharedPreferences) wt9Var.b, AndroidTcfDataSource.TCF_TCSTRING_KEY);
            SharedPreferences sharedPreferences = (SharedPreferences) wt9Var.b;
            sharedPreferences.getClass();
            try {
                if (sharedPreferences.contains("IABTCF_gdprApplies")) {
                    Object obj = sharedPreferences.getAll().get("IABTCF_gdprApplies");
                    if (obj instanceof Integer) {
                        numValueOf = (Integer) obj;
                    } else if (obj instanceof Long) {
                        numValueOf = Integer.valueOf((int) ((Number) obj).longValue());
                    } else {
                        numValueOf = null;
                    }
                } else {
                    numValueOf = null;
                }
            } catch (Throwable unused) {
            }
            if (numValueOf == null) {
                numValueOf = null;
            }
            if (numValueOf == null) {
                boolValueOf = null;
            } else {
                int iIntValue = numValueOf.intValue();
                if (iIntValue != 0 && iIntValue != 1) {
                    numValueOf = null;
                }
                if (numValueOf != null) {
                    boolValueOf = Boolean.valueOf(numValueOf.intValue() == 1);
                } else {
                    boolValueOf = null;
                }
            }
            String strH4 = gf8.H((SharedPreferences) wt9Var.b, "IABUSPrivacy_String");
            String strH5 = gf8.H((SharedPreferences) wt9Var.b, "IABGPP_HDR_GppString");
            String strH6 = gf8.H((SharedPreferences) wt9Var.b, "IABGPP_GppSID");
            List listSplit$default = strH6 != null ? StringsKt__StringsKt.split$default(strH6, new String[]{"_"}, false, 0, 6, null) : null;
            if (listSplit$default == null || listSplit$default.isEmpty()) {
                arrayList = null;
            } else {
                ArrayList arrayList2 = new ArrayList();
                Iterator it = listSplit$default.iterator();
                while (it.hasNext()) {
                    Integer intOrNull = StringsKt.toIntOrNull((String) it.next());
                    if (intOrNull != null) {
                        arrayList2.add(intOrNull);
                    }
                }
                arrayList = arrayList2;
            }
            iVar = new io.bidmachine.internal.i(strH, boolValueOf2, strH3, boolValueOf, strH4, strH5, arrayList);
        }
        List list = w7c.c;
        ArrayList arrayList3 = new ArrayList(dd1.o(list, 10));
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            int i3 = ((k7c) it2.next()).a;
            nVar.getClass();
            switch (i3) {
                case 0:
                    String str = nVar.e;
                    if (str == null && (str = iVar.e) == null) {
                        c = C.NONE;
                    } else {
                        c = (str.length() != 4 || !kotlin.text.a.a(str.charAt(2), 'Y', true)) ? C.NONE : C.CCPA_OPT_OUT;
                    }
                    break;
                case 1:
                    c = !Intrinsics.b(nVar.d, Boolean.TRUE) ? C.NONE : C.COPPA;
                    break;
                case 2:
                    Boolean bool = nVar.b;
                    if (bool == null) {
                        bool = iVar.d;
                    }
                    if (!Intrinsics.b(bool, Boolean.TRUE)) {
                        c = C.NONE;
                    } else {
                        Boolean bool2 = nVar.c;
                        if (bool2 == null) {
                            db7 db7Var = (db7) iVar.f3200h.getValue();
                            if (db7Var != null) {
                                c = !db7Var.a ? C.GDPR_NO_CONSENT : C.NONE;
                            } else {
                                c = C.GDPR_NO_CONSENT;
                            }
                        } else if (!bool2.booleanValue()) {
                            c = C.GDPR_NO_CONSENT;
                        } else {
                            c = C.NONE;
                        }
                    }
                    break;
                default:
                    c = !Intrinsics.b(nVar.f3690h, Boolean.TRUE) ? C.NONE : C.NON_PERSONALIZED;
                    break;
            }
            arrayList3.add(c);
        }
        List listQ0 = CollectionsKt.q0(CollectionsKt.s0(arrayList3));
        C c2 = C.NONE;
        ArrayList arrayListY = CollectionsKt.Y(listQ0, c2);
        if (arrayListY.isEmpty()) {
            arrayListY = null;
        }
        if (arrayListY != null) {
            listQ0 = arrayListY;
        }
        y yVar2 = yVar == null ? y.STRICT : yVar;
        yVar2.getClass();
        List listB = listQ0.isEmpty() ? kotlin.collections.a.b(c2) : listQ0;
        ArrayList arrayList4 = new ArrayList(dd1.o(listB, 10));
        Iterator it3 = listB.iterator();
        while (it3.hasNext()) {
            int i4 = g8c.a[((C) it3.next()).ordinal()];
            if (i4 != 1) {
                int i5 = 17;
                if (i4 == 2) {
                    int i6 = g8c.b[yVar2.ordinal()];
                    if (i6 == 1) {
                        w$b w_b2 = w$b.PASS;
                        kVar3 = new io.bidmachine.internal.k(w_b2, w_b2, w_b2, i5);
                        kVar = kVar3;
                    } else if (i6 == 2) {
                        w$b w_b3 = w$b.MASK;
                        w$b w_b4 = w$b.PASS;
                        kVar4 = new io.bidmachine.internal.k(w_b3, w_b4, w_b4, w_b4, w_b3);
                        kVar = kVar4;
                    } else {
                        if (i6 != 3) {
                            l2c.g();
                            return null;
                        }
                        w$b w_b5 = w$b.PASS;
                        kVar2 = new io.bidmachine.internal.k(w_b5, w_b5, w_b5, w_b5, w_b5);
                        kVar = kVar2;
                    }
                } else if (i4 == 3) {
                    int i7 = g8c.b[yVar2.ordinal()];
                    if (i7 == 1) {
                        w$b w_b6 = w$b.PASS;
                        kVar3 = new io.bidmachine.internal.k(w_b6, w_b6, w_b6, i5);
                        kVar = kVar3;
                    } else if (i7 == 2) {
                        w$b w_b7 = w$b.MASK;
                        w$b w_b8 = w$b.PASS;
                        kVar4 = new io.bidmachine.internal.k(w_b7, w_b8, w_b8, w_b8, w_b7);
                        kVar = kVar4;
                    } else {
                        if (i7 != 3) {
                            l2c.g();
                            return null;
                        }
                        w$b w_b9 = w$b.PASS;
                        kVar2 = new io.bidmachine.internal.k(w_b9, w_b9, w_b9, w_b9, w_b9);
                        kVar = kVar2;
                    }
                } else if (i4 == 4) {
                    int i8 = g8c.b[yVar2.ordinal()];
                    if (i8 == 1) {
                        w$b w_b10 = w$b.PASS;
                        kVar4 = new io.bidmachine.internal.k(w_b10, w_b10, w_b10, w_b10, w_b10);
                        kVar = kVar4;
                    } else if (i8 == 2) {
                        w$b w_b11 = w$b.PASS;
                        kVar2 = new io.bidmachine.internal.k(w_b11, w_b11, w_b11, w_b11, w_b11);
                        kVar = kVar2;
                    } else {
                        if (i8 != 3) {
                            l2c.g();
                            return null;
                        }
                        w$b w_b12 = w$b.PASS;
                        kVar = new io.bidmachine.internal.k(w_b12, w_b12, w_b12, w_b12, w_b12);
                    }
                } else {
                    if (i4 != 5) {
                        l2c.g();
                        return null;
                    }
                    w$b w_b13 = w$b.PASS;
                    kVar = new io.bidmachine.internal.k(w_b13, w_b13, w_b13, w_b13, w_b13);
                }
            } else {
                int i9 = g8c.b[yVar2.ordinal()];
                if (i9 == 1) {
                    kVar = new io.bidmachine.internal.k(w_b, w_b, w_b, 31);
                } else if (i9 == 2) {
                    w$b w_b14 = w$b.MASK;
                    kVar2 = new io.bidmachine.internal.k(w_b14, w_b14, w_b14, w_b14, w_b14);
                    kVar = kVar2;
                } else {
                    if (i9 != 3) {
                        l2c.g();
                        return null;
                    }
                    w$b w_b15 = w$b.PASS;
                    kVar = new io.bidmachine.internal.k(w_b15, w_b15, w_b15, w_b15, w_b15);
                }
            }
            arrayList4.add(kVar);
        }
        w$b w_b16 = w$b.PASS;
        io.bidmachine.internal.k kVar5 = new io.bidmachine.internal.k(w_b16, w_b16, w_b16, w_b16, w_b16);
        int size = arrayList4.size();
        io.bidmachine.internal.k kVar6 = kVar5;
        while (i2 < size) {
            Object obj2 = arrayList4.get(i2);
            i2++;
            io.bidmachine.internal.k kVar7 = (io.bidmachine.internal.k) obj2;
            kVar7.getClass();
            kVar6 = new io.bidmachine.internal.k((w$b) ui1.c(kVar6.a, kVar7.a), (w$b) ui1.c(kVar6.b, kVar7.b), (w$b) ui1.c(kVar6.c, kVar7.c), (w$b) ui1.c(kVar6.d, kVar7.d), (w$b) ui1.c(kVar6.e, kVar7.e));
        }
        return new b7c(sessionId, yVar2, nVar, iVar, listQ0, kVar6, new DataRestrictionsImpl(kVar6, nVar, iVar), new io.bidmachine.internal.j(sessionId));
    }

    public final void b(final String str, final InitResponse initResponse, final String str2) {
        UrlProvider.setAuctionUrlFromInit(initResponse.getEndpoint());
        EnumMap enumMap = this.l;
        enumMap.clear();
        lb0.R(enumMap, initResponse.getEventList());
        AdExtension.EventConfiguration eventConfiguration = initResponse.getEventConfiguration();
        oz6 oz6Var = this.d;
        oz6Var.getClass();
        y yVar = null;
        if (eventConfiguration == AdExtension.EventConfiguration.getDefaultInstance()) {
            eventConfiguration = null;
        }
        oz6Var.b = eventConfiguration;
        SessionManager.get().setSessionResetAfter(initResponse.getSessionResetAfter());
        this.x = initResponse.getAdRequestTmax();
        this.y = initResponse.getAdNetworksLoadingTimeout();
        in7.f3036i = initResponse.getShowWithoutInternet();
        List<TokenConfiguration> tokenConfigurationsList = initResponse.getTokenConfigurationsList();
        ConcurrentHashMap concurrentHashMap = u.b;
        concurrentHashMap.clear();
        if (tokenConfigurationsList != null) {
            for (TokenConfiguration tokenConfiguration : tokenConfigurationsList) {
                AdFormat adFormatByRemoteName = AdFormat.byRemoteName(tokenConfiguration.getType());
                if (adFormatByRemoteName != null) {
                    concurrentHashMap.put(adFormatByRemoteName, tokenConfiguration);
                }
            }
        }
        Map<String, AdCachePlacementControl> adCachePlacementControlMap = initResponse.getAdCachePlacementControlMap();
        if (adCachePlacementControlMap != null) {
            ConcurrentHashMap concurrentHashMap2 = q.d;
            concurrentHashMap2.clear();
            concurrentHashMap2.putAll(adCachePlacementControlMap);
            AdCachePlacementControl adCachePlacementControl = adCachePlacementControlMap.get(AdsType.Interstitial.getName());
            int maxCacheSize = adCachePlacementControl != null ? adCachePlacementControl.getMaxCacheSize() : 0;
            AdCachePlacementControl adCachePlacementControl2 = adCachePlacementControlMap.get(AdsType.Rewarded.getName());
            if (adCachePlacementControl2 != null) {
                maxCacheSize += adCachePlacementControl2.getMaxCacheSize();
            }
            if (maxCacheSize > 5 && maxCacheSize > 0) {
                yza.v = maxCacheSize;
            }
        }
        Struct internal = initResponse.getExtras().getInternal();
        internal.getClass();
        Value value = internal.getFieldsMap().get("mraid_js");
        io.bidmachine.iab.mraid.e.c = (value == null || !value.hasStringValue()) ? null : value.getStringValue();
        RestrictionMode restrictionMode = initResponse.getRestrictionMode();
        if (restrictionMode != null) {
            int i2 = ii3.a[restrictionMode.ordinal()];
            if (i2 == 1) {
                yVar = y.STRICT;
            } else if (i2 == 2) {
                yVar = y.MODERATE;
            } else if (i2 == 3) {
                yVar = y.OPEN;
            }
        }
        final y yVar2 = yVar;
        rya.h(this.s, new Executable() { // from class: e5c
            @Override // io.bidmachine.Executable
            public final void execute(Object obj) {
                Context context = (Context) obj;
                t tVar = this.a;
                tVar.p.getClass();
                context.getClass();
                String str3 = str;
                str3.getClass();
                InitResponse initResponse2 = initResponse;
                initResponse2.getClass();
                String str4 = str2;
                str4.getClass();
                try {
                    if (initResponse2.hasSdkAnalyticConfigV2()) {
                        Configuration sdkAnalyticConfigV2 = initResponse2.getSdkAnalyticConfigV2();
                        List<Monitor.Configuration> monitorsList = sdkAnalyticConfigV2.getMonitorsList();
                        monitorsList.getClass();
                        ArrayList arrayList = new ArrayList(dd1.o(monitorsList, 10));
                        for (Monitor.Configuration configuration : monitorsList) {
                            configuration.getClass();
                            arrayList.add(jx6.b(configuration));
                        }
                        List<Reader.Configuration> readersList = sdkAnalyticConfigV2.getReadersList();
                        readersList.getClass();
                        ArrayList arrayList2 = new ArrayList(dd1.o(readersList, 10));
                        for (Reader.Configuration configuration2 : readersList) {
                            configuration2.getClass();
                            arrayList2.add(jx6.c(configuration2));
                        }
                        Struct struct = initResponse2.getExtras().getPrivate();
                        String value2 = sdkAnalyticConfigV2.getBpk().getValue();
                        value2.getClass();
                        struct.getClass();
                        AnalyticsConfig analyticsConfig = new AnalyticsConfig(str4, arrayList, arrayList2, value2, struct);
                        BidMachineAnalytics bidMachineAnalytics = BidMachineAnalytics.INSTANCE;
                        bidMachineAnalytics.configure(context, analyticsConfig);
                        if (!str3.equals(str4)) {
                            bidMachineAnalytics.configure(context, new AnalyticsConfig(str3, arrayList, arrayList2, value2, struct));
                        }
                    }
                } catch (Throwable unused) {
                }
                tVar.q.configure(context, initResponse2);
                b2c b2cVar = tVar.o;
                int bmifvTtlSessions = initResponse2.getBmifvTtlSessions();
                b2cVar.getClass();
                int i3 = b2cVar.b;
                int iMax = Math.max(bmifvTtlSessions, 0);
                if (iMax != i3) {
                    b2cVar.b = iMax;
                    if (iMax <= 0) {
                        BidMachineSharedPreferenceKt.INSTANCE.setBMIFVTtlSessionCountRemaining(context, 0);
                    } else if (i3 == 0) {
                        BidMachineSharedPreferenceKt.INSTANCE.setBMIFVTtlSessionCountRemaining(context, iMax);
                    } else if (iMax < i3) {
                        BidMachineSharedPreferenceKt bidMachineSharedPreferenceKt = BidMachineSharedPreferenceKt.INSTANCE;
                        bidMachineSharedPreferenceKt.decreaseBMIFVTtlSessionCountRemaining(context, i3 - iMax);
                        if (iMax > 0 && bidMachineSharedPreferenceKt.getBMIFVTtlSessionCountRemaining(context) <= 0) {
                            b2cVar.c = bidMachineSharedPreferenceKt.generateBMIFV(context, iMax);
                        }
                    } else {
                        BidMachineSharedPreferenceKt.INSTANCE.increaseBMIFVTtlSessionCountRemaining(context, iMax - i3);
                    }
                    BidMachineSharedPreferenceKt.INSTANCE.setLastBMIFVTtlSessionCount(context, iMax);
                }
                y yVar3 = yVar2;
                if (yVar3 == null) {
                    gf8.O(gf8.a(context), "restriction_mode");
                } else {
                    gf8.I(gf8.a(context), "restriction_mode", Integer.valueOf(yVar3.b()));
                }
                if (yVar3 == y.STRICT) {
                    gf8.L(gf8.a(context), "ua", null);
                }
                CrashTracker.reportAndInit(context, initResponse2.getCrashSignalConfig());
                AnrTracker.initAndReport(context, initResponse2.getCrashSignalConfig());
            }
        });
    }

    public final b7c d(Context context) {
        return a(y.a(Integer.valueOf(gf8.F(gf8.a(context), "restriction_mode", -1))));
    }

    public final String e(Context context) {
        b2c b2cVar = this.o;
        b2cVar.getClass();
        context.getClass();
        String str = b2cVar.c;
        if (str == null || str.length() == 0) {
            str = null;
        }
        if (str != null) {
            return str;
        }
        String strObtainBMIFV = BidMachineSharedPreferenceKt.INSTANCE.obtainBMIFV(context, b2cVar.b);
        b2cVar.c = strObtainBMIFV;
        return strObtainBMIFV;
    }

    public final List f(Context context) {
        ArrayList arrayList;
        ArrayList arrayList2 = this.B;
        if (arrayList2 != null) {
            return arrayList2;
        }
        long jG = g(context);
        SharedPreferences sharedPreferencesA = gf8.a(context);
        String strH = gf8.H(sharedPreferencesA, "last_bootup_history");
        int i2 = 0;
        if (TextUtils.isEmpty(strH)) {
            arrayList = new ArrayList();
        } else {
            try {
                ArrayList arrayListU = x20.U(new JSONArray(strH));
                ArrayList arrayList3 = new ArrayList(arrayListU.size());
                int size = arrayListU.size();
                int i3 = 0;
                while (i3 < size) {
                    Object obj = arrayListU.get(i3);
                    i3++;
                    Long l = (Long) x20.d.Y(obj, null);
                    if (l != null) {
                        arrayList3.add(l);
                    }
                }
                arrayList = arrayList3;
            } catch (Throwable unused) {
                arrayList = new ArrayList();
            }
        }
        if (arrayList.isEmpty() || ((Long) arrayList.get(0)).longValue() != jG) {
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            linkedHashSet.add(Long.valueOf(jG));
            int size2 = arrayList.size();
            while (i2 < size2) {
                Object obj2 = arrayList.get(i2);
                i2++;
                Long l2 = (Long) obj2;
                if (linkedHashSet.size() >= 100) {
                    break;
                }
                linkedHashSet.add(l2);
            }
            arrayList = new ArrayList(linkedHashSet);
            gf8.L(sharedPreferencesA, "last_bootup_history", x20.S(arrayList).toString());
        }
        this.B = arrayList;
        return arrayList;
    }

    public final long g(Context context) {
        long j = this.A;
        if (j != 0) {
            return j;
        }
        SharedPreferences sharedPreferencesA = gf8.a(context);
        long jG = gf8.G(sharedPreferencesA, "last_bootup_time", 0L);
        long jCurrentTimeMillis = System.currentTimeMillis() - SystemClock.elapsedRealtime();
        if (Math.abs(jG - jCurrentTimeMillis) > 3000) {
            gf8.K(sharedPreferencesA, "last_bootup_time", Long.valueOf(jCurrentTimeMillis));
            jG = jCurrentTimeMillis;
        }
        this.A = jG;
        return jG;
    }

    public final void i() {
        az5.d("Notify initialization finished");
        this.c.set(true);
        this.b.set(false);
        CopyOnWriteArraySet<InitializationCallback> copyOnWriteArraySet = this.a;
        for (InitializationCallback initializationCallback : copyOnWriteArraySet) {
            if (initializationCallback != null) {
                rya.l(new iub(initializationCallback, 26));
            }
        }
        copyOnWriteArraySet.clear();
    }
}
