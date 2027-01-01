package com.appsflyer.internal;

import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.os.Looper;
import androidx.annotation.NonNull;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class AFj1pSDK implements SensorEventListener {
    private final int AFAdRevenueData;

    @NonNull
    private final Executor component1;
    private long component4;

    @NonNull
    private final String getCurrencyIso4217Code;
    private double getMediationNetwork;
    private final int getMonetizationNetwork;

    @NonNull
    private final String getRevenue;
    private final float[][] areAllFieldsValid = new float[2][];
    private final long[] component2 = new long[2];

    public AFj1pSDK(Sensor sensor, @NonNull ExecutorService executorService) {
        int type = sensor.getType();
        this.AFAdRevenueData = type;
        String name = sensor.getName();
        name = name == null ? "" : name;
        this.getRevenue = name;
        String vendor = sensor.getVendor();
        String str = vendor != null ? vendor : "";
        this.getCurrencyIso4217Code = str;
        this.getMonetizationNetwork = str.hashCode() + ((name.hashCode() + ((type + 31) * 31)) * 31);
        this.component1 = executorService;
    }

    private static double AFAdRevenueData(@NonNull float[] fArr, @NonNull float[] fArr2) {
        int iMin = Math.min(fArr.length, fArr2.length);
        double dPow = 0.0d;
        for (int i2 = 0; i2 < iMin; i2++) {
            dPow += StrictMath.pow(fArr[i2] - fArr2[i2], 2.0d);
        }
        return Math.sqrt(dPow);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: E_, reason: merged with bridge method [inline-methods] */
    public void F_(SensorEvent sensorEvent) {
        long j = sensorEvent.timestamp;
        float[] fArr = sensorEvent.values;
        long jCurrentTimeMillis = System.currentTimeMillis();
        float[][] fArr2 = this.areAllFieldsValid;
        float[] fArr3 = fArr2[0];
        if (fArr3 == null) {
            fArr2[0] = Arrays.copyOf(fArr, fArr.length);
            this.component2[0] = jCurrentTimeMillis;
            return;
        }
        float[] fArr4 = fArr2[1];
        if (fArr4 == null) {
            float[] fArrCopyOf = Arrays.copyOf(fArr, fArr.length);
            this.areAllFieldsValid[1] = fArrCopyOf;
            this.component2[1] = jCurrentTimeMillis;
            this.getMediationNetwork = AFAdRevenueData(fArr3, fArrCopyOf);
            return;
        }
        if (50000000 <= j - this.component4) {
            this.component4 = j;
            if (Arrays.equals(fArr4, fArr)) {
                this.component2[1] = jCurrentTimeMillis;
                return;
            }
            double dAFAdRevenueData = AFAdRevenueData(fArr3, fArr);
            if (dAFAdRevenueData > this.getMediationNetwork) {
                this.areAllFieldsValid[1] = Arrays.copyOf(fArr, fArr.length);
                this.component2[1] = jCurrentTimeMillis;
                this.getMediationNetwork = dAFAdRevenueData;
            }
        }
    }

    private boolean getCurrencyIso4217Code(int i2, @NonNull String str, @NonNull String str2) {
        return this.AFAdRevenueData == i2 && this.getRevenue.equals(str) && this.getCurrencyIso4217Code.equals(str2);
    }

    @NonNull
    private Map<String, Object> getRevenue() {
        ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap(7);
        concurrentHashMap.put("sT", Integer.valueOf(this.AFAdRevenueData));
        concurrentHashMap.put("sN", this.getRevenue);
        concurrentHashMap.put("sV", this.getCurrencyIso4217Code);
        float[] fArr = this.areAllFieldsValid[0];
        if (fArr != null) {
            concurrentHashMap.put("sVS", getMonetizationNetwork(fArr));
        }
        float[] fArr2 = this.areAllFieldsValid[1];
        if (fArr2 != null) {
            concurrentHashMap.put("sVE", getMonetizationNetwork(fArr2));
        }
        return concurrentHashMap;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof AFj1pSDK)) {
            return false;
        }
        AFj1pSDK aFj1pSDK = (AFj1pSDK) obj;
        return getCurrencyIso4217Code(aFj1pSDK.AFAdRevenueData, aFj1pSDK.getRevenue, aFj1pSDK.getCurrencyIso4217Code);
    }

    public final void getMonetizationNetwork(@NonNull Map<AFj1pSDK, Map<String, Object>> map, boolean z) {
        if (!AFAdRevenueData()) {
            if (map.containsKey(this)) {
                return;
            }
            map.put(this, getRevenue());
            return;
        }
        map.put(this, getRevenue());
        if (z) {
            int length = this.areAllFieldsValid.length;
            for (int i2 = 0; i2 < length; i2++) {
                this.areAllFieldsValid[i2] = null;
            }
            int length2 = this.component2.length;
            for (int i3 = 0; i3 < length2; i3++) {
                this.component2[i3] = 0;
            }
            this.getMediationNetwork = 0.0d;
            this.component4 = 0L;
        }
    }

    public final int hashCode() {
        return this.getMonetizationNetwork;
    }

    @Override // android.hardware.SensorEventListener
    public final void onSensorChanged(SensorEvent sensorEvent) {
        if (Looper.myLooper() == Looper.getMainLooper()) {
            this.component1.execute(new e(2, this, sensorEvent));
        } else {
            F_(sensorEvent);
        }
    }

    private boolean AFAdRevenueData() {
        return this.areAllFieldsValid[0] != null;
    }

    @Override // android.hardware.SensorEventListener
    public final void onAccuracyChanged(Sensor sensor, int i2) {
    }

    @NonNull
    private static List<Float> getMonetizationNetwork(@NonNull float[] fArr) {
        ArrayList arrayList = new ArrayList(fArr.length);
        for (float f : fArr) {
            arrayList.add(Float.valueOf(f));
        }
        return arrayList;
    }
}
