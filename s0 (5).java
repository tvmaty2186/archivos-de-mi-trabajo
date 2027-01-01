package com.tapjoy;

import java.util.ArrayList;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
import org.json.JSONArray;
import org.json.JSONException;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class s0 extends Thread {
    public final /* synthetic */ JSONArray a;
    public final /* synthetic */ TJCacheListener b;
    public final /* synthetic */ TapjoyCache c;

    public s0(TapjoyCache tapjoyCache, JSONArray jSONArray, TJCacheListener tJCacheListener) {
        this.c = tapjoyCache;
        this.a = jSONArray;
        this.b = tJCacheListener;
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() {
        TapjoyLog.d("Starting to cache asset group size of " + this.a.length());
        ArrayList arrayList = new ArrayList();
        int i2 = 0;
        for (int i3 = 0; i3 < this.a.length(); i3++) {
            try {
                Future<Boolean> futureCacheAssetFromJSONObject = this.c.cacheAssetFromJSONObject(this.a.getJSONObject(i3));
                if (futureCacheAssetFromJSONObject != null) {
                    arrayList.add(futureCacheAssetFromJSONObject);
                }
            } catch (JSONException unused) {
                TapjoyLog.d("Failed to load JSON object from JSONArray");
            }
        }
        int size = arrayList.size();
        int i4 = 1;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            try {
                if (!((Boolean) ((Future) obj).get()).booleanValue()) {
                    i4 = 2;
                }
            } catch (InterruptedException e) {
                TapjoyLog.d("Caching thread failed: " + e.getMessage());
            } catch (ExecutionException e2) {
                TapjoyLog.d("Caching thread failed: " + e2.getMessage());
            }
        }
        TapjoyLog.d("Finished caching group");
        TJCacheListener tJCacheListener = this.b;
        if (tJCacheListener != null) {
            tJCacheListener.onCachingComplete(i4);
        }
    }
}
