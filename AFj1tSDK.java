package com.appsflyer.internal;

import android.content.ContentResolver;
import android.content.Context;
import android.content.pm.PackageItemInfo;
import android.database.Cursor;
import android.net.Uri;
import com.appsflyer.AFLogger;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public final class AFj1tSDK extends AFi1bSDK {
    private final AFc1dSDK getMediationNetwork;

    public AFj1tSDK(Runnable runnable, AFc1dSDK aFc1dSDK) {
        super("store", "samsung", runnable);
        this.getMediationNetwork = aFc1dSDK;
    }

    @Override // com.appsflyer.internal.AFj1qSDK
    public final void AFAdRevenueData(Context context) {
        AFb1tSDK<Map<String, Object>> aFb1tSDK = new AFb1tSDK<Map<String, Object>>(context, this.getMediationNetwork.AFAdRevenueData(), "com.sec.android.app.samsungapps.referrer", "FBA3AF4E7757D9016E953FB3EE4671CA2BD9AF725F9A53D52ED4A38EAAA08901") { // from class: com.appsflyer.internal.AFj1tSDK.2
            private static void C_(String str, Map<String, Object> map, Cursor cursor) {
                int columnIndex = cursor.getColumnIndex(str);
                if (columnIndex == -1) {
                    return;
                }
                long j = cursor.getLong(columnIndex);
                if (j == 0) {
                    return;
                }
                map.put(str, Long.valueOf(j));
            }

            private static void D_(String str, Map<String, Object> map, Cursor cursor) {
                String string;
                int columnIndex = cursor.getColumnIndex(str);
                if (columnIndex == -1 || (string = cursor.getString(columnIndex)) == null) {
                    return;
                }
                map.put(str, string);
            }

            /* JADX INFO: Access modifiers changed from: private */
            @Override // com.appsflyer.internal.AFb1tSDK
            /* JADX INFO: renamed from: getMediationNetwork, reason: merged with bridge method [inline-methods] */
            public Map<String, Object> AFAdRevenueData() {
                String string;
                Cursor cursorQuery = null;
                try {
                    try {
                        ContentResolver contentResolver = this.getMonetizationNetwork.getContentResolver();
                        StringBuilder sb = new StringBuilder("content://");
                        sb.append(this.AFAdRevenueData);
                        cursorQuery = contentResolver.query(Uri.parse(sb.toString()), null, null, null, null);
                        if (cursorQuery != null) {
                            boolean zMoveToFirst = cursorQuery.moveToFirst();
                            AFj1tSDK aFj1tSDK = AFj1tSDK.this;
                            if (zMoveToFirst) {
                                aFj1tSDK.AFAdRevenueData.put("response", "OK");
                                D_("referrer", AFj1tSDK.this.AFAdRevenueData, cursorQuery);
                                C_("click_ts", AFj1tSDK.this.AFAdRevenueData, cursorQuery);
                                C_("install_begin_ts", AFj1tSDK.this.AFAdRevenueData, cursorQuery);
                                C_("install_end_ts", AFj1tSDK.this.AFAdRevenueData, cursorQuery);
                                D_("organic_keywords", AFj1tSDK.this.AFAdRevenueData, cursorQuery);
                                D_("attr_type", AFj1tSDK.this.AFAdRevenueData, cursorQuery);
                                HashMap map = new HashMap();
                                int columnIndex = cursorQuery.getColumnIndex("instant");
                                if (columnIndex != -1 && (string = cursorQuery.getString(columnIndex)) != null) {
                                    map.put("instant", Boolean.valueOf(Boolean.parseBoolean(string)));
                                }
                                C_("click_server_ts", map, cursorQuery);
                                C_("install_begin_server_ts", map, cursorQuery);
                                D_("install_version", map, cursorQuery);
                                if (!map.isEmpty()) {
                                    AFj1tSDK.this.AFAdRevenueData.put("custom", map);
                                }
                            } else {
                                aFj1tSDK.AFAdRevenueData.put("response", "FEATURE_NOT_SUPPORTED");
                            }
                        } else {
                            AFj1tSDK.this.AFAdRevenueData.put("response", "SERVICE_UNAVAILABLE");
                        }
                        if (cursorQuery != null) {
                            cursorQuery.close();
                        }
                    } catch (Exception e) {
                        AFj1tSDK.this.AFAdRevenueData.put("response", "FEATURE_NOT_SUPPORTED");
                        AFLogger.afErrorLog(e.getMessage(), e, false, true);
                        if (0 != 0) {
                        }
                    }
                    String str = ((PackageItemInfo) this.getMonetizationNetwork.getPackageManager().resolveContentProvider(this.AFAdRevenueData, 128)).packageName;
                    AFj1tSDK.this.AFAdRevenueData.put("api_ver", Long.valueOf(AFj1iSDK.getCurrencyIso4217Code(this.getMonetizationNetwork, str)));
                    AFj1tSDK.this.AFAdRevenueData.put("api_ver_name", AFj1iSDK.getRevenue(this.getMonetizationNetwork, str));
                    AFj1tSDK.this.getMonetizationNetwork();
                    return AFj1tSDK.this.AFAdRevenueData;
                } catch (Throwable th) {
                    if (0 == 0) {
                        throw th;
                    }
                    cursorQuery.close();
                    throw th;
                }
            }
        };
        AFc1qSDK aFc1qSDKComponent1 = this.getMediationNetwork.component1();
        AFa1tSDK.getRevenue();
        if (AFa1tSDK.getCurrencyIso4217Code(aFc1qSDKComponent1, false) > 0 || !aFb1tSDK.getMonetizationNetwork()) {
            return;
        }
        aFb1tSDK.getCurrencyIso4217Code.execute(aFb1tSDK.getRevenue);
        this.component4 = System.currentTimeMillis();
        this.component2 = AFj1qSDK.AFa1ySDK.STARTED;
        addObserver(new AFj1qSDK.AnonymousClass5());
    }
}
