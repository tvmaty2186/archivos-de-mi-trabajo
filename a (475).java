package com.facebook.appevents.iap;

import android.app.Application;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.util.Log;
import com.facebook.j0;
import com.unity3d.ads.metadata.InAppPurchaseMetaData;
import defpackage.ew4;
import defpackage.fa0;
import defpackage.st1;
import defpackage.yv4;
import defpackage.zv4;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public final class a {
    public static final AtomicBoolean a = new AtomicBoolean(false);
    public static Boolean b;
    public static Boolean c;
    public static yv4 d;
    public static zv4 e;
    public static Intent f;
    public static Object g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static InAppPurchaseUtils.BillingClientVersion f889h;

    public static final void a(Context context, ArrayList arrayList, boolean z) {
        if (arrayList.isEmpty()) {
            return;
        }
        HashMap map = new HashMap();
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        int i2 = 0;
        int i3 = 0;
        while (i3 < size) {
            int i4 = i3 + 1;
            String str = (String) arrayList.get(i3);
            try {
                String string = new JSONObject(str).getString(InAppPurchaseMetaData.KEY_PRODUCT_ID);
                string.getClass();
                str.getClass();
                map.put(string, str);
                arrayList2.add(string);
            } catch (JSONException e2) {
                Log.e("com.facebook.appevents.iap.a", "Error parsing in-app purchase data.", e2);
            }
            i3 = i4;
        }
        Object obj = g;
        ew4 ew4Var = ew4.a;
        LinkedHashMap linkedHashMap = null;
        if (!st1.a.contains(ew4.class)) {
            try {
                LinkedHashMap linkedHashMapJ = ew4Var.j(arrayList2);
                ArrayList arrayList3 = new ArrayList();
                int size2 = arrayList2.size();
                while (i2 < size2) {
                    Object obj2 = arrayList2.get(i2);
                    i2++;
                    String str2 = (String) obj2;
                    if (!linkedHashMapJ.containsKey(str2)) {
                        arrayList3.add(str2);
                    }
                }
                linkedHashMapJ.putAll(ew4Var.g(context, arrayList3, obj, z));
                linkedHashMap = linkedHashMapJ;
            } catch (Throwable th) {
                st1.a(ew4.class, th);
            }
        }
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            String str3 = (String) entry.getKey();
            String str4 = (String) entry.getValue();
            String str5 = (String) map.get(str3);
            if (str5 != null) {
                fa0.k(str5, str4, z, f889h, false, 16, null);
            }
        }
    }

    public static final void b(InAppPurchaseUtils.BillingClientVersion billingClientVersion) {
        billingClientVersion.getClass();
        if (b == null) {
            Boolean boolValueOf = Boolean.valueOf(InAppPurchaseUtils.a("com.android.vending.billing.IInAppBillingService$Stub") != null);
            b = boolValueOf;
            if (!boolValueOf.equals(Boolean.FALSE)) {
                c = Boolean.valueOf(InAppPurchaseUtils.a("com.android.billingclient.api.ProxyBillingActivity") != null);
                ew4 ew4Var = ew4.a;
                if (!st1.a.contains(ew4.class)) {
                    try {
                        long jCurrentTimeMillis = System.currentTimeMillis() / 1000;
                        SharedPreferences sharedPreferences = ew4.e;
                        long j = sharedPreferences.getLong("LAST_CLEARED_TIME", 0L);
                        if (j == 0) {
                            sharedPreferences.edit().putLong("LAST_CLEARED_TIME", jCurrentTimeMillis).apply();
                        } else if (jCurrentTimeMillis - j > 604800) {
                            sharedPreferences.edit().clear().putLong("LAST_CLEARED_TIME", jCurrentTimeMillis).apply();
                        }
                    } catch (Throwable th) {
                        st1.a(ew4.class, th);
                    }
                }
                Intent intent = new Intent("com.android.vending.billing.InAppBillingService.BIND").setPackage("com.android.vending");
                intent.getClass();
                f = intent;
                d = new yv4(0);
                e = new zv4(0);
            }
        }
        if (!Intrinsics.b(b, Boolean.FALSE) && fa0.g()) {
            f889h = billingClientVersion;
            if (a.compareAndSet(false, true)) {
                Context contextA = j0.a();
                if (contextA instanceof Application) {
                    Application application = (Application) contextA;
                    zv4 zv4Var = e;
                    if (zv4Var == null) {
                        Intrinsics.h("callbacks");
                        throw null;
                    }
                    application.registerActivityLifecycleCallbacks(zv4Var);
                    Intent intent2 = f;
                    if (intent2 == null) {
                        Intrinsics.h("intent");
                        throw null;
                    }
                    yv4 yv4Var = d;
                    if (yv4Var != null) {
                        contextA.bindService(intent2, yv4Var, 1);
                    } else {
                        Intrinsics.h("serviceConnection");
                        throw null;
                    }
                }
            }
        }
    }
}
