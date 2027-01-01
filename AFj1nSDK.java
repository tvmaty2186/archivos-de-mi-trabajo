package com.appsflyer.internal;

import android.content.Context;
import android.hardware.Sensor;
import android.hardware.SensorManager;
import android.os.Handler;
import android.os.HandlerThread;
import androidx.annotation.NonNull;
import com.appsflyer.AFLogger;
import java.util.BitSet;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.ExecutorService;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class AFj1nSDK implements AFj1lSDK {
    private static final BitSet component3;
    final Runnable AFAdRevenueData;
    private final Map<AFj1pSDK, AFj1pSDK> areAllFieldsValid;
    private final SensorManager component1;
    private final ExecutorService component2;
    private final Map<AFj1pSDK, Map<String, Object>> component4;
    private boolean copydefault;
    boolean getCurrencyIso4217Code;
    final Handler getMediationNetwork;
    final Object getMonetizationNetwork;
    final Runnable getRevenue;
    private final Runnable hashCode;

    static {
        BitSet bitSet = new BitSet(6);
        component3 = bitSet;
        bitSet.set(1);
        bitSet.set(2);
        bitSet.set(4);
    }

    private AFj1nSDK(@NonNull SensorManager sensorManager, Handler handler, ExecutorService executorService) {
        this.getMonetizationNetwork = new Object();
        BitSet bitSet = component3;
        this.areAllFieldsValid = new HashMap(bitSet.size());
        this.component4 = new ConcurrentHashMap(bitSet.size());
        this.AFAdRevenueData = new Runnable() { // from class: com.appsflyer.internal.AFj1nSDK.4
            @Override // java.lang.Runnable
            public final void run() {
                synchronized (AFj1nSDK.this.getMonetizationNetwork) {
                    AFj1nSDK.this.getMonetizationNetwork();
                    AFj1nSDK aFj1nSDK = AFj1nSDK.this;
                    aFj1nSDK.getMediationNetwork.postDelayed(aFj1nSDK.getRevenue, 150L);
                    AFj1nSDK.this.getCurrencyIso4217Code = true;
                }
            }
        };
        this.getRevenue = new l(this, 2);
        this.hashCode = new Runnable() { // from class: com.appsflyer.internal.AFj1nSDK.1
            @Override // java.lang.Runnable
            public final void run() {
                synchronized (AFj1nSDK.this.getMonetizationNetwork) {
                    try {
                        AFj1nSDK aFj1nSDK = AFj1nSDK.this;
                        if (aFj1nSDK.getCurrencyIso4217Code) {
                            aFj1nSDK.getMediationNetwork.removeCallbacks(aFj1nSDK.AFAdRevenueData);
                            AFj1nSDK aFj1nSDK2 = AFj1nSDK.this;
                            aFj1nSDK2.getMediationNetwork.removeCallbacks(aFj1nSDK2.getRevenue);
                            AFj1nSDK.this.AFAdRevenueData();
                            AFj1nSDK.this.getCurrencyIso4217Code = false;
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
        };
        this.component1 = sensorManager;
        this.getMediationNetwork = handler;
        this.component2 = executorService;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void areAllFieldsValid() {
        try {
            if (!this.areAllFieldsValid.isEmpty()) {
                for (AFj1pSDK aFj1pSDK : this.areAllFieldsValid.values()) {
                    this.component1.unregisterListener(aFj1pSDK);
                    aFj1pSDK.getMonetizationNetwork(this.component4, true);
                }
            }
        } catch (Throwable th) {
            AFLogger.afErrorLogForExcManagerOnly("error while unregistering listeners", th);
        }
        this.copydefault = false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void component1() {
        synchronized (this.getMonetizationNetwork) {
            this.getMediationNetwork.post(new l(this, 0));
        }
    }

    @NonNull
    private List<Map<String, Object>> component2() {
        synchronized (this.getMonetizationNetwork) {
            try {
                if (!this.areAllFieldsValid.isEmpty() && this.copydefault) {
                    Iterator<AFj1pSDK> it = this.areAllFieldsValid.values().iterator();
                    while (it.hasNext()) {
                        it.next().getMonetizationNetwork(this.component4, false);
                    }
                }
                if (this.component4.isEmpty()) {
                    return new CopyOnWriteArrayList(Collections.EMPTY_LIST);
                }
                return new CopyOnWriteArrayList(this.component4.values());
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void component3() {
        try {
            for (Sensor sensor : this.component1.getSensorList(-1)) {
                if (getMediationNetwork(sensor.getType())) {
                    AFj1pSDK aFj1pSDK = new AFj1pSDK(sensor, this.component2);
                    if (!this.areAllFieldsValid.containsKey(aFj1pSDK)) {
                        this.areAllFieldsValid.put(aFj1pSDK, aFj1pSDK);
                    }
                    this.component1.registerListener(this.areAllFieldsValid.get(aFj1pSDK), sensor, 1, this.getMediationNetwork);
                }
            }
        } catch (Throwable th) {
            AFLogger.afErrorLogForExcManagerOnly("registerListeners error", th);
        }
        this.copydefault = true;
    }

    @NonNull
    private List<Map<String, Object>> component4() {
        synchronized (this.getMonetizationNetwork) {
            try {
                Iterator<AFj1pSDK> it = this.areAllFieldsValid.values().iterator();
                while (it.hasNext()) {
                    it.next().getMonetizationNetwork(this.component4, true);
                }
                if (this.component4.isEmpty()) {
                    return new CopyOnWriteArrayList(Collections.EMPTY_LIST);
                }
                return new CopyOnWriteArrayList(this.component4.values());
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void AFAdRevenueData() {
        this.getMediationNetwork.post(new l(this, 0));
    }

    @Override // com.appsflyer.internal.AFj1lSDK
    public final void getCurrencyIso4217Code() {
        this.getMediationNetwork.post(this.hashCode);
        this.getMediationNetwork.post(this.AFAdRevenueData);
    }

    @Override // com.appsflyer.internal.AFj1lSDK
    @NonNull
    public final Map<String, Object> getMediationNetwork() {
        ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap();
        List<Map<String, Object>> listComponent2 = component2();
        if (!listComponent2.isEmpty()) {
            concurrentHashMap.put("sensors", listComponent2);
            return concurrentHashMap;
        }
        List<Map<String, Object>> listComponent4 = component4();
        if (!listComponent4.isEmpty()) {
            concurrentHashMap.put("sensors", listComponent4);
        }
        return concurrentHashMap;
    }

    public final void getMonetizationNetwork() {
        this.getMediationNetwork.post(new l(this, 1));
    }

    @Override // com.appsflyer.internal.AFj1lSDK
    public final synchronized void getRevenue() {
        this.getMediationNetwork.post(this.hashCode);
    }

    private static boolean getMediationNetwork(int i2) {
        return i2 >= 0 && component3.get(i2);
    }

    public AFj1nSDK(@NonNull Context context, ExecutorService executorService) {
        SensorManager sensorManager = (SensorManager) context.getApplicationContext().getSystemService("sensor");
        HandlerThread handlerThread = new HandlerThread("internal");
        handlerThread.start();
        this(sensorManager, new Handler(handlerThread.getLooper()), executorService);
    }
}
