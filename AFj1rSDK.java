package com.appsflyer.internal;

import android.content.ContentProviderClient;
import android.content.Context;
import android.content.pm.PackageItemInfo;
import android.content.pm.ProviderInfo;
import android.database.Cursor;
import android.net.Uri;
import android.os.DeadObjectException;
import android.os.RemoteException;
import androidx.annotation.Nullable;
import com.applovin.sdk.AppLovinEventParameters;
import com.appsflyer.AFLogger;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class AFj1rSDK extends AFj1qSDK {
    final ProviderInfo getMonetizationNetwork;
    private final AFc1dSDK getRevenue;

    public AFj1rSDK(ProviderInfo providerInfo, Runnable runnable, AFc1dSDK aFc1dSDK) {
        super("af_referrer", providerInfo.authority, runnable);
        this.getRevenue = aFc1dSDK;
        this.getMonetizationNetwork = providerInfo;
    }

    @Nullable
    public static ContentProviderClient A_(Context context, Uri uri) {
        try {
            return context.getContentResolver().acquireUnstableContentProviderClient(uri);
        } catch (SecurityException e) {
            AFLogger.INSTANCE.e(AFg1cSDK.PREINSTALL, "Failed to acquire unstable content providerClient due to SecurityException", e, false, true, false);
            return null;
        } catch (Throwable th) {
            AFLogger.INSTANCE.e(AFg1cSDK.PREINSTALL, "Failed to acquire unstable content providerClient due to unexpected throwable", th, false, true, false);
            return null;
        }
    }

    @Override // com.appsflyer.internal.AFj1qSDK
    public final void AFAdRevenueData(final Context context) {
        this.getRevenue.AFAdRevenueData().execute(new Runnable() { // from class: com.appsflyer.internal.AFj1rSDK.5
            @Override // java.lang.Runnable
            public final void run() {
                Cursor cursorQuery;
                AFj1rSDK aFj1rSDK = AFj1rSDK.this;
                aFj1rSDK.component4 = System.currentTimeMillis();
                aFj1rSDK.component2 = AFj1qSDK.AFa1ySDK.STARTED;
                aFj1rSDK.addObserver(new AFj1qSDK.AnonymousClass5());
                StringBuilder sb = new StringBuilder("content://");
                sb.append(AFj1rSDK.this.getMonetizationNetwork.authority);
                sb.append("/transaction_id");
                Uri uri = Uri.parse(sb.toString());
                ContentProviderClient contentProviderClientA_ = AFj1rSDK.A_(context, uri);
                try {
                    if (contentProviderClientA_ != null) {
                        StringBuilder sb2 = new StringBuilder("app_id=");
                        sb2.append(context.getPackageName());
                        cursorQuery = contentProviderClientA_.query(uri, null, sb2.toString(), null, null);
                    } else {
                        cursorQuery = null;
                    }
                } catch (RemoteException e) {
                    AFLogger.INSTANCE.e(AFg1cSDK.PREINSTALL, "Failed to query unstable content providerClient", e, false, true, false);
                    cursorQuery = null;
                } catch (DeadObjectException e2) {
                    AFLogger.INSTANCE.e(AFg1cSDK.PREINSTALL, "Failed to acquire unstable content providerClient", e2, false, true, false);
                    cursorQuery = null;
                } catch (Throwable th) {
                    AFLogger.INSTANCE.e(AFg1cSDK.PREINSTALL, "Error to get data from providerClient ", th, false, true, false);
                    cursorQuery = null;
                } finally {
                    contentProviderClientA_.close();
                }
                if (cursorQuery != null) {
                    int columnIndex = cursorQuery.getColumnIndex(AppLovinEventParameters.CHECKOUT_TRANSACTION_IDENTIFIER);
                    if (columnIndex == -1) {
                        AFLogger.INSTANCE.w(AFg1cSDK.PREINSTALL, "Wrong column name");
                        AFj1rSDK.this.AFAdRevenueData.put("response", "FEATURE_NOT_SUPPORTED");
                    } else {
                        AFj1rSDK.this.AFAdRevenueData.put("response", "OK");
                        if (cursorQuery.moveToFirst()) {
                            String string = cursorQuery.getString(columnIndex);
                            cursorQuery.close();
                            if (string != null && !string.isEmpty()) {
                                AFj1rSDK.this.AFAdRevenueData.put("referrer", string);
                            }
                        }
                    }
                    cursorQuery.close();
                } else {
                    AFLogger.INSTANCE.w(AFg1cSDK.PREINSTALL, "ContentProvider query failed, got null Cursor");
                    AFj1rSDK.this.AFAdRevenueData.put("response", "SERVICE_UNAVAILABLE");
                }
                AFj1rSDK aFj1rSDK2 = AFj1rSDK.this;
                aFj1rSDK2.AFAdRevenueData.put("api_ver", Long.valueOf(AFj1iSDK.getCurrencyIso4217Code(context, ((PackageItemInfo) aFj1rSDK2.getMonetizationNetwork).packageName)));
                AFj1rSDK aFj1rSDK3 = AFj1rSDK.this;
                aFj1rSDK3.AFAdRevenueData.put("api_ver_name", AFj1iSDK.getRevenue(context, ((PackageItemInfo) aFj1rSDK3.getMonetizationNetwork).packageName));
                AFj1rSDK.this.getMonetizationNetwork();
            }
        });
    }
}
