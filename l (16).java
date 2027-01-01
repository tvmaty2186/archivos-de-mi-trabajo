package io.bidmachine;

import defpackage.ac3;
import defpackage.az5;
import defpackage.do3;
import defpackage.eb0;
import defpackage.qf;
import defpackage.sga;
import defpackage.vz6;
import defpackage.wz6;
import defpackage.xz6;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class l implements Runnable {
    public static final ExecutorService g = Executors.newFixedThreadPool(Math.max(8, Runtime.getRuntime().availableProcessors() * 4));

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final Object f3202h = new Object();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final CopyOnWriteArrayList f3203i = new CopyOnWriteArrayList();
    public final ContextProvider a;
    public final InitializationParams b;
    public final NetworkConfig c;
    public final xz6 d;
    public final String e;
    public final BidMachineTrackingObject f;

    public l(ContextProvider contextProvider, InitializationParams initializationParams, NetworkConfig networkConfig, xz6 xz6Var) {
        this.a = contextProvider;
        this.b = initializationParams;
        this.c = networkConfig;
        this.d = xz6Var;
        String networkKey = networkConfig.getNetworkKey();
        this.e = networkKey;
        this.f = new BidMachineTrackingObject(do3.i(networkKey, "_initialize"));
    }

    public final void a(String str) {
        qf qfVar = new qf(str, 10);
        String str2 = this.e;
        az5.f(str2, qfVar);
        TrackEventType trackEventType = TrackEventType.HeaderBiddingNetworkInitialize;
        ac3 ac3Var = new ac3();
        ac3Var.b = str2;
        eb0 eb0Var = eb0.e;
        this.f.eventFinish(trackEventType, null, ac3Var, eb0.a("Adapter SDK initialization error: " + str));
        f3203i.remove(this);
    }

    @Override // java.lang.Runnable
    public final void run() {
        az5.c(this.e, "Initialization started");
        try {
            BidMachineTrackingObject bidMachineTrackingObject = this.f;
            TrackEventType trackEventType = TrackEventType.HeaderBiddingNetworkInitialize;
            sga sgaVar = new sga();
            sgaVar.a(this.e, "HB_NETWORK");
            bidMachineTrackingObject.eventStart(trackEventType, sgaVar);
            NetworkAdapter networkAdapterObtainAdapter = NetworkRegistry.obtainAdapter(this.c);
            networkAdapterObtainAdapter.setLogging(az5.a);
            networkAdapterObtainAdapter.initialize(this.a, this.b, this.c.getNetworkConfigParams(), new wz6(this));
            Map<String, NetworkConfig> map = NetworkRegistry.INITIALIZED_NETWORK_CONFIG_MAP;
            if (!map.containsKey(this.e)) {
                map.put(this.e, this.c);
            }
            for (AdsType adsType : this.c.getSupportedAdsTypes(networkAdapterObtainAdapter)) {
                synchronized (f3202h) {
                    try {
                        if (NetworkRegistry.CORE_NETWORK_CONFIG_MAP.containsKey(this.e)) {
                            Map<AdsType, Map<String, NetworkConfig>> map2 = NetworkRegistry.INITIALIZED_CORE_NETWORK_CONFIG_TYPED_MAP;
                            String str = this.e;
                            NetworkConfig networkConfig = this.c;
                            Map<String, NetworkConfig> concurrentHashMap = map2.get(adsType);
                            if (concurrentHashMap == null) {
                                concurrentHashMap = new ConcurrentHashMap<>();
                                map2.put(adsType, concurrentHashMap);
                            }
                            concurrentHashMap.put(str, networkConfig);
                        }
                        Map<AdsType, Map<String, NetworkConfig>> map3 = NetworkRegistry.INITIALIZED_NETWORK_CONFIG_TYPED_MAP;
                        String str2 = this.e;
                        NetworkConfig networkConfig2 = this.c;
                        Map<String, NetworkConfig> concurrentHashMap2 = map3.get(adsType);
                        if (concurrentHashMap2 == null) {
                            concurrentHashMap2 = new ConcurrentHashMap<>();
                            map3.put(adsType, concurrentHashMap2);
                        }
                        concurrentHashMap2.put(str2, networkConfig2);
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
            NetworkRegistry.PENDING_NETWORK_CONFIG_MAP.remove(this.e);
        } catch (Throwable th2) {
            az5.i(th2);
            a("Network initialization exception");
        }
        xz6 xz6Var = this.d;
        if (xz6Var != null) {
            ((vz6) xz6Var).a.countDown();
        }
    }
}
