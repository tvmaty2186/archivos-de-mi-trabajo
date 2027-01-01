package com.appsflyer.internal;

import android.content.Context;
import java.util.HashMap;
import java.util.Map;
import java.util.Observable;
import java.util.Observer;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AFj1qSDK extends Observable {
    public final String areAllFieldsValid;
    public final String component1;
    long component4;
    final Runnable getCurrencyIso4217Code;
    public final Map<String, Object> AFAdRevenueData = new HashMap();
    public AFa1ySDK component2 = AFa1ySDK.NOT_STARTED;

    /* JADX INFO: renamed from: com.appsflyer.internal.AFj1qSDK$5, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    /* JADX INFO: loaded from: classes3.dex */
    public class AnonymousClass5 implements Observer {
        public AnonymousClass5() {
        }

        @Override // java.util.Observer
        public final void update(Observable observable, Object obj) {
            AFj1qSDK.this.getCurrencyIso4217Code.run();
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public enum AFa1ySDK {
        NOT_STARTED,
        STARTED,
        FINISHED
    }

    public AFj1qSDK(String str, String str2, Runnable runnable) {
        this.getCurrencyIso4217Code = runnable;
        this.areAllFieldsValid = str2;
        this.component1 = str;
    }

    public abstract void AFAdRevenueData(Context context);

    public void getCurrencyIso4217Code() {
        this.AFAdRevenueData.put("latency", Long.valueOf(System.currentTimeMillis() - this.component4));
    }

    public final void getMonetizationNetwork() {
        this.AFAdRevenueData.put("source", this.areAllFieldsValid);
        this.AFAdRevenueData.put("type", this.component1);
        getCurrencyIso4217Code();
        this.component2 = AFa1ySDK.FINISHED;
        setChanged();
        notifyObservers();
    }
}
