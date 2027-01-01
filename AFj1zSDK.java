package com.appsflyer.internal;

import android.annotation.SuppressLint;
import android.content.ContentProviderClient;
import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import com.appsflyer.AFLogger;
import com.facebook.AccessToken;
import com.facebook.ads.internal.util.common.FbValidationUtils;
import com.mbridge.msdk.MBridgeConstans;
import defpackage.l2c;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public final class AFj1zSDK extends AFi1dSDK {

    @NotNull
    private final Runnable component3;

    @Nullable
    private String copydefault;

    @NotNull
    private final AFj1ySDK getMediationNetwork;

    @NotNull
    private final AFc1pSDK getMonetizationNetwork;

    @NotNull
    private final ExecutorService getRevenue;

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    /* JADX INFO: loaded from: classes3.dex */
    public /* synthetic */ class AFa1vSDK {
        public static final /* synthetic */ int[] getMediationNetwork;

        static {
            int[] iArr = new int[AFj1ySDK.values().length];
            try {
                iArr[AFj1ySDK.FACEBOOK.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[AFj1ySDK.INSTAGRAM.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[AFj1ySDK.FACEBOOK_LITE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            getMediationNetwork = iArr;
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public AFj1zSDK(@NotNull AFc1pSDK aFc1pSDK, @NotNull ExecutorService executorService, @NotNull AFj1ySDK aFj1ySDK, @NotNull Runnable runnable, @NotNull Runnable runnable2) {
        String str;
        aFc1pSDK.getClass();
        executorService.getClass();
        aFj1ySDK.getClass();
        runnable.getClass();
        runnable2.getClass();
        int i2 = AFj1xSDK.AFa1ySDK.AFAdRevenueData[aFj1ySDK.ordinal()];
        if (i2 == 1) {
            str = AccessToken.DEFAULT_GRAPH_DOMAIN;
        } else if (i2 == 2) {
            str = "instagram";
        } else {
            if (i2 != 3) {
                l2c.g();
                throw null;
            }
            str = "facebook_lite";
        }
        super(MBridgeConstans.DYNAMIC_VIEW_WX_APP, str, aFc1pSDK, runnable);
        this.getMonetizationNetwork = aFc1pSDK;
        this.getRevenue = executorService;
        this.getMediationNetwork = aFj1ySDK;
        this.component3 = runnable2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:71:0x0215  */
    /* JADX WARN: Code duplicated, block: B:74:0x0227  */
    public static final void AFAdRevenueData(AFj1zSDK aFj1zSDK, Context context) {
        Throwable th;
        Cursor cursor;
        ContentProviderClient contentProviderClient;
        Uri uri;
        String string;
        String str;
        aFj1zSDK.getClass();
        context.getClass();
        aFj1zSDK.component4 = System.currentTimeMillis();
        aFj1zSDK.component2 = AFj1qSDK.AFa1ySDK.STARTED;
        aFj1zSDK.addObserver(new AFj1qSDK.AnonymousClass5());
        String str2 = aFj1zSDK.copydefault;
        str2.getClass();
        try {
            AFj1ySDK aFj1ySDK = aFj1zSDK.getMediationNetwork;
            int[] iArr = AFa1vSDK.getMediationNetwork;
            int i2 = iArr[aFj1ySDK.ordinal()];
            if (i2 != 1) {
                if (i2 != 2) {
                    if (i2 != 3) {
                        throw new NoWhenBranchMatchedException();
                    }
                    if (component2(context)) {
                        AFg1gSDK.d$default(AFLogger.INSTANCE, AFg1cSDK.META_REFERRER, "Found Facebook Lite content provider", false, 4, null);
                        uri = Uri.parse("content://com.facebook.lite.provider.InstallReferrerProvider/".concat(str2));
                    } else {
                        AFg1gSDK.d$default(AFLogger.INSTANCE, AFg1cSDK.META_REFERRER, "Facebook Lite content provider not found", false, 4, null);
                        uri = null;
                    }
                } else if (getCurrencyIso4217Code(context)) {
                    AFg1gSDK.d$default(AFLogger.INSTANCE, AFg1cSDK.META_REFERRER, "Found Instagram content provider", false, 4, null);
                    uri = Uri.parse("content://com.instagram.contentprovider.InstallReferrerProvider/".concat(str2));
                } else {
                    AFg1gSDK.d$default(AFLogger.INSTANCE, AFg1cSDK.META_REFERRER, "Instagram content provider not found", false, 4, null);
                    uri = null;
                }
            } else if (getMediationNetwork(context)) {
                AFg1gSDK.d$default(AFLogger.INSTANCE, AFg1cSDK.META_REFERRER, "Found Facebook content provider", false, 4, null);
                uri = Uri.parse("content://com.facebook.katana.provider.InstallReferrerProvider/".concat(str2));
            } else {
                AFg1gSDK.d$default(AFLogger.INSTANCE, AFg1cSDK.META_REFERRER, "Facebook content provider not found", false, 4, null);
                uri = null;
            }
            if (uri != null) {
                ContentProviderClient contentProviderClientAcquireUnstableContentProviderClient = context.getContentResolver().acquireUnstableContentProviderClient(uri);
                try {
                    Cursor cursorQuery = contentProviderClientAcquireUnstableContentProviderClient != null ? contentProviderClientAcquireUnstableContentProviderClient.query(uri, new String[]{"install_referrer", "is_ct", "actual_timestamp"}, null, null, null) : null;
                    if (cursorQuery != null) {
                        try {
                            if (cursorQuery.moveToFirst()) {
                                int columnIndex = cursorQuery.getColumnIndex("install_referrer");
                                if (columnIndex != -1) {
                                    string = cursorQuery.getString(columnIndex);
                                } else {
                                    AFg1gSDK.d$default(AFLogger.INSTANCE, AFg1cSDK.META_REFERRER, "No such column, " + aFj1zSDK.getMediationNetwork + " provider", false, 4, null);
                                    string = null;
                                }
                                if (string != null) {
                                    AFg1gSDK.d$default(AFLogger.INSTANCE, AFg1cSDK.META_REFERRER, "Collected " + aFj1zSDK.getMediationNetwork + " attribution data.", false, 4, null);
                                    Map<String, Object> map = aFj1zSDK.AFAdRevenueData;
                                    map.getClass();
                                    map.put("response", "OK");
                                    Map<String, Object> map2 = aFj1zSDK.AFAdRevenueData;
                                    map2.getClass();
                                    map2.put("referrer", string);
                                    int columnIndex2 = cursorQuery.getColumnIndex("actual_timestamp");
                                    Long lValueOf = columnIndex2 != -1 ? Long.valueOf(cursorQuery.getLong(columnIndex2)) : null;
                                    if (lValueOf != null) {
                                        aFj1zSDK.AFAdRevenueData.put("click_ts", Long.valueOf(lValueOf.longValue()));
                                    }
                                    int columnIndex3 = cursorQuery.getColumnIndex("is_ct");
                                    Integer numValueOf = columnIndex3 != -1 ? Integer.valueOf(cursorQuery.getInt(columnIndex3)) : null;
                                    if (numValueOf != null) {
                                        aFj1zSDK.AFAdRevenueData.put("meta_custom", kotlin.collections.b.i(new Pair("is_ct", Integer.valueOf(numValueOf.intValue()))));
                                    }
                                    int i3 = iArr[aFj1zSDK.getMediationNetwork.ordinal()];
                                    if (i3 == 1) {
                                        str = FbValidationUtils.FB_PACKAGE;
                                    } else if (i3 == 2) {
                                        str = "com.instagram.android";
                                    } else {
                                        if (i3 != 3) {
                                            throw new NoWhenBranchMatchedException();
                                        }
                                        str = "com.facebook.lite";
                                    }
                                    Map<String, Object> map3 = aFj1zSDK.AFAdRevenueData;
                                    map3.getClass();
                                    map3.put("api_ver", Long.valueOf(AFj1iSDK.getCurrencyIso4217Code(context, str)));
                                    Map<String, Object> map4 = aFj1zSDK.AFAdRevenueData;
                                    map4.getClass();
                                    map4.put("api_ver_name", AFj1iSDK.getRevenue(context, str));
                                }
                                cursorQuery.close();
                                if (contentProviderClientAcquireUnstableContentProviderClient != null) {
                                    contentProviderClientAcquireUnstableContentProviderClient.close();
                                }
                            } else {
                                AFg1gSDK.d$default(AFLogger.INSTANCE, AFg1cSDK.META_REFERRER, "Content provider returned no data", false, 4, null);
                                if (cursorQuery != null) {
                                    cursorQuery.close();
                                }
                                if (contentProviderClientAcquireUnstableContentProviderClient != null) {
                                    contentProviderClientAcquireUnstableContentProviderClient.close();
                                }
                            }
                        } catch (Throwable th2) {
                            th = th2;
                            cursor = cursorQuery;
                            contentProviderClient = contentProviderClientAcquireUnstableContentProviderClient;
                            try {
                                AFg1gSDK.e$default(AFLogger.INSTANCE, AFg1cSDK.META_REFERRER, "Error while collecting Meta Install Referrer for " + aFj1zSDK.getMediationNetwork.name() + " provider", th, false, false, false, false, 120, null);
                                Cursor cursor2 = cursor;
                                if (cursor2 != null) {
                                    cursor2.close();
                                }
                                if (contentProviderClient != null) {
                                    contentProviderClient.close();
                                }
                            } catch (Throwable th3) {
                                Cursor cursor3 = cursor;
                                if (cursor3 != null) {
                                    cursor3.close();
                                }
                                if (contentProviderClient != null) {
                                    contentProviderClient.close();
                                }
                                throw th3;
                            }
                        }
                    } else {
                        AFg1gSDK.d$default(AFLogger.INSTANCE, AFg1cSDK.META_REFERRER, "Content provider returned no data", false, 4, null);
                        if (cursorQuery != null) {
                            cursorQuery.close();
                        }
                        if (contentProviderClientAcquireUnstableContentProviderClient != null) {
                            contentProviderClientAcquireUnstableContentProviderClient.close();
                        }
                    }
                } catch (Throwable th4) {
                    th = th4;
                    contentProviderClient = contentProviderClientAcquireUnstableContentProviderClient;
                    cursor = null;
                }
            }
        } catch (Throwable th5) {
            th = th5;
            cursor = null;
            contentProviderClient = null;
        }
        aFj1zSDK.getMonetizationNetwork();
        aFj1zSDK.component3.run();
    }

    private static boolean component2(Context context) {
        return context.getPackageManager().resolveContentProvider("com.facebook.lite.provider.InstallReferrerProvider", 0) != null;
    }

    private static boolean getCurrencyIso4217Code(Context context) {
        return context.getPackageManager().resolveContentProvider("com.instagram.contentprovider.InstallReferrerProvider", 0) != null;
    }

    private static boolean getMediationNetwork(Context context) {
        return context.getPackageManager().resolveContentProvider("com.facebook.katana.provider.InstallReferrerProvider", 0) != null;
    }

    private final boolean getMonetizationNetwork(Context context) {
        int i2 = AFa1vSDK.getMediationNetwork[this.getMediationNetwork.ordinal()];
        if (i2 == 1) {
            return getMediationNetwork(context);
        }
        if (i2 == 2) {
            return getCurrencyIso4217Code(context);
        }
        if (i2 == 3) {
            return component2(context);
        }
        l2c.g();
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:34:0x008d A[PHI: r0
      0x008d: PHI (r0v7 java.lang.String) = (r0v6 java.lang.String), (r0v13 java.lang.String), (r0v19 java.lang.String) binds: [B:14:0x003c, B:23:0x0063, B:32:0x008a] A[DONT_GENERATE, DONT_INLINE]] */
    private final boolean getRevenue(Context context) {
        String str;
        if (!AFAdRevenueData()) {
            AFg1gSDK.d$default(AFLogger.INSTANCE, AFg1cSDK.META_REFERRER, "Referrer collection disallowed by counter.", false, 4, null);
            return false;
        }
        String strAFAdRevenueData = this.getMonetizationNetwork.AFAdRevenueData("com.facebook.sdk.ApplicationId");
        String strA0 = strAFAdRevenueData != null ? StringsKt.a0(strAFAdRevenueData, "fb") : null;
        if (strA0 == null || strA0.length() == 0) {
            AFg1gSDK.d$default(AFLogger.INSTANCE, AFg1cSDK.META_REFERRER, "Facebook app id Manifest metadata is not found.", false, 4, null);
            strA0 = null;
        }
        if (strA0 == null) {
            String revenue = this.getMonetizationNetwork.getRevenue("facebook_application_id");
            strA0 = revenue != null ? StringsKt.a0(revenue, "fb") : null;
            if (strA0 == null || strA0.length() == 0) {
                AFg1gSDK.d$default(AFLogger.INSTANCE, AFg1cSDK.META_REFERRER, "Facebook app id string resource is not found.", false, 4, null);
                strA0 = null;
            }
            if (strA0 == null) {
                String strAFAdRevenueData2 = this.getMonetizationNetwork.AFAdRevenueData("com.appsflyer.FacebookApplicationId");
                strA0 = strAFAdRevenueData2 != null ? StringsKt.a0(strAFAdRevenueData2, "fb") : null;
                if (strA0 == null || strA0.length() == 0) {
                    AFg1gSDK.d$default(AFLogger.INSTANCE, AFg1cSDK.META_REFERRER, "AF Facebook app id Manifest metadata is not found.", false, 4, null);
                    strA0 = null;
                }
                str = strA0 != null ? strA0 : null;
            }
        }
        this.copydefault = str;
        if (str == null) {
            AFg1gSDK.d$default(AFLogger.INSTANCE, AFg1cSDK.META_REFERRER, "Referrer collection disallowed by missing Facebook app id.", false, 4, null);
            return false;
        }
        if (getMonetizationNetwork(context)) {
            return true;
        }
        AFg1gSDK.d$default(AFLogger.INSTANCE, AFg1cSDK.META_REFERRER, "Referrer collection disallowed by missing content providers.", false, 4, null);
        return false;
    }

    @Override // com.appsflyer.internal.AFj1qSDK
    @SuppressLint({"NewApi"})
    public final void AFAdRevenueData(@NotNull Context context) {
        context.getClass();
        if (!getRevenue(context)) {
            this.component3.run();
        } else {
            this.getRevenue.execute(new e(5, this, context));
        }
    }
}
