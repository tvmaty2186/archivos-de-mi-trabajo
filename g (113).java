package com.facebook.appevents;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import android.content.pm.ProviderInfo;
import android.content.pm.ResolveInfo;
import android.database.Cursor;
import android.net.Uri;
import android.os.Looper;
import android.util.Log;
import com.facebook.AccessToken;
import com.facebook.FacebookException;
import com.facebook.FacebookRequestError;
import com.facebook.FacebookSdkNotInitializedException;
import com.facebook.LoggingBehavior;
import com.facebook.e0;
import com.facebook.g0;
import com.facebook.internal.BoltsMeasurementEventListener;
import com.facebook.internal.g1;
import com.facebook.j0;
import com.facebook.q0;
import com.facebook.s0;
import com.facebook.t0;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import defpackage.dd1;
import defpackage.gha;
import defpackage.j2b;
import defpackage.kc1;
import defpackage.st1;
import defpackage.yz0;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.io.ObjectOutputStream;
import java.lang.reflect.Method;
import java.net.HttpURLConnection;
import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.UUID;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import org.json.JSONTokener;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public abstract class g {
    public static final /* synthetic */ int a = 0;

    public static ArrayList a(AbstractList abstractList, HttpURLConnection httpURLConnection, FacebookException facebookException) {
        abstractList.getClass();
        ArrayList arrayList = new ArrayList(dd1.o(abstractList, 10));
        Iterator it = abstractList.iterator();
        while (it.hasNext()) {
            arrayList.add(new t0((q0) it.next(), httpURLConnection, new FacebookRequestError(httpURLConnection, facebookException)));
        }
        return arrayList;
    }

    public static t0 b(q0 q0Var, HttpURLConnection httpURLConnection, Object obj, Object obj2) throws JSONException {
        AccessToken accessToken;
        if (obj instanceof JSONObject) {
            JSONObject jSONObject = (JSONObject) obj;
            FacebookRequestError.Companion.getClass();
            FacebookRequestError facebookRequestErrorA = e0.a(jSONObject, obj2, httpURLConnection);
            if (facebookRequestErrorA != null) {
                Log.e("com.facebook.t0", facebookRequestErrorA.toString());
                if (facebookRequestErrorA.getErrorCode() == 190 && (accessToken = q0Var.a) != null) {
                    AccessToken.Companion.getClass();
                    if (accessToken.equals(com.facebook.e.d())) {
                        if (facebookRequestErrorA.getSubErrorCode() != 493) {
                            com.facebook.m.f.j().d(null, true);
                        } else {
                            AccessToken accessTokenD = com.facebook.e.d();
                            if (accessTokenD != null && !accessTokenD.isExpired()) {
                                com.facebook.e.c();
                            }
                        }
                    }
                }
                return new t0(q0Var, httpURLConnection, facebookRequestErrorA);
            }
            Object objS = g1.s(TtmlNode.TAG_BODY, "FACEBOOK_NON_JSON_RESULT", jSONObject);
            if (objS instanceof JSONObject) {
                JSONObject jSONObject2 = (JSONObject) objS;
                return new t0(q0Var, httpURLConnection, jSONObject2.toString(), jSONObject2);
            }
            if (objS instanceof JSONArray) {
                JSONArray jSONArray = (JSONArray) objS;
                String string = jSONArray.toString();
                q0Var.getClass();
                string.getClass();
                return new t0(q0Var, httpURLConnection, null, jSONArray, null);
            }
            obj = JSONObject.NULL;
            obj.getClass();
        }
        if (obj == JSONObject.NULL) {
            return new t0(q0Var, httpURLConnection, obj.toString(), null);
        }
        g0.f("Got unexpected object type in response, class: ".concat(obj.getClass().getSimpleName()));
        return null;
    }

    public static ArrayList c(InputStream inputStream, HttpURLConnection httpURLConnection, s0 s0Var) throws Throwable {
        Object obj;
        s0Var.getClass();
        String strI = g1.I(inputStream);
        com.facebook.g gVar = com.facebook.internal.t0.d;
        com.facebook.g.p(LoggingBehavior.INCLUDE_RAW_RESPONSES, "Response", "Response (raw)\n  Size: %d\n  Response:\n%s\n", Integer.valueOf(strI.length()), strI);
        Object objNextValue = new JSONTokener(strI).nextValue();
        objNextValue.getClass();
        int size = s0Var.c.size();
        ArrayList arrayList = new ArrayList(size);
        if (size == 1) {
            q0 q0Var = (q0) s0Var.get(0);
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put(TtmlNode.TAG_BODY, objNextValue);
                jSONObject.put("code", httpURLConnection.getResponseCode());
                JSONArray jSONArray = new JSONArray();
                jSONArray.put(jSONObject);
                obj = jSONArray;
            } catch (IOException e) {
                arrayList.add(new t0(q0Var, httpURLConnection, new FacebookRequestError(httpURLConnection, e)));
                obj = objNextValue;
            } catch (JSONException e2) {
                arrayList.add(new t0(q0Var, httpURLConnection, new FacebookRequestError(httpURLConnection, e2)));
                obj = objNextValue;
            }
        } else {
            obj = objNextValue;
        }
        if (obj instanceof JSONArray) {
            JSONArray jSONArray2 = (JSONArray) obj;
            if (jSONArray2.length() == size) {
                int length = jSONArray2.length();
                for (int i2 = 0; i2 < length; i2++) {
                    q0 q0Var2 = (q0) s0Var.get(i2);
                    try {
                        Object obj2 = ((JSONArray) obj).get(i2);
                        obj2.getClass();
                        arrayList.add(b(q0Var2, httpURLConnection, obj2, objNextValue));
                    } catch (FacebookException e3) {
                        arrayList.add(new t0(q0Var2, httpURLConnection, new FacebookRequestError(httpURLConnection, e3)));
                    } catch (JSONException e4) {
                        arrayList.add(new t0(q0Var2, httpURLConnection, new FacebookRequestError(httpURLConnection, e4)));
                    }
                }
                com.facebook.g gVar2 = com.facebook.internal.t0.d;
                com.facebook.g.p(LoggingBehavior.REQUESTS, "Response", "Response\n  Id: %s\n  Size: %d\n  Responses:\n%s\n", s0Var.b, Integer.valueOf(strI.length()), arrayList);
                return arrayList;
            }
        }
        g0.f("Unexpected number of results");
        return null;
    }

    public static String d(Context context) {
        context.getClass();
        if (k.a() == null) {
            synchronized (k.c()) {
                try {
                    if (k.a() == null) {
                        String string = context.getSharedPreferences("com.facebook.sdk.appEventPreferences", 0).getString("anonymousAppDeviceGUID", null);
                        if (!st1.a.contains(k.class)) {
                            try {
                                k.f = string;
                            } catch (Throwable th) {
                                st1.a(k.class, th);
                            }
                        }
                        if (k.a() == null) {
                            String str = "XZ" + UUID.randomUUID();
                            if (!st1.a.contains(k.class)) {
                                try {
                                    k.f = str;
                                } catch (Throwable th2) {
                                    st1.a(k.class, th2);
                                }
                            }
                            context.getSharedPreferences("com.facebook.sdk.appEventPreferences", 0).edit().putString("anonymousAppDeviceGUID", k.a()).apply();
                        }
                    }
                    Unit unit = Unit.a;
                } catch (Throwable th3) {
                    throw th3;
                }
            }
        }
        String strA = k.a();
        if (strA != null) {
            return strA;
        }
        j2b.h("Required value was null.");
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:101:0x01cb  */
    /* JADX WARN: Code duplicated, block: B:115:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:26:0x0079  */
    /* JADX WARN: Code duplicated, block: B:57:0x011c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:58:0x011e A[Catch: all -> 0x00e6, Exception -> 0x00ea, TryCatch #8 {Exception -> 0x00ea, all -> 0x00e6, blocks: (B:40:0x00c5, B:42:0x00d3, B:44:0x00d7, B:51:0x00ef, B:53:0x0109, B:55:0x0114, B:62:0x0131, B:64:0x0137, B:67:0x0143, B:69:0x0147, B:70:0x0150, B:58:0x011e, B:60:0x0129, B:92:0x01b3, B:93:0x01ba), top: B:114:0x00c5 }] */
    /* JADX WARN: Code duplicated, block: B:5:0x0011  */
    /* JADX WARN: Code duplicated, block: B:60:0x0129 A[Catch: all -> 0x00e6, Exception -> 0x00ea, TryCatch #8 {Exception -> 0x00ea, all -> 0x00e6, blocks: (B:40:0x00c5, B:42:0x00d3, B:44:0x00d7, B:51:0x00ef, B:53:0x0109, B:55:0x0114, B:62:0x0131, B:64:0x0137, B:67:0x0143, B:69:0x0147, B:70:0x0150, B:58:0x011e, B:60:0x0129, B:92:0x01b3, B:93:0x01ba), top: B:114:0x00c5 }] */
    public static com.facebook.internal.d e(Context context) throws Throwable {
        com.facebook.internal.d dVar;
        Exception exc;
        Cursor cursor;
        Throwable th;
        Uri uri;
        String str;
        Uri uri2;
        Method methodR;
        Object objT;
        context.getClass();
        Cursor cursor2 = null;
        try {
            if (!k(context) || (methodR = g1.r("com.google.android.gms.ads.identifier.AdvertisingIdClient", "getAdvertisingIdInfo", Context.class)) == null || (objT = g1.t(null, methodR, context)) == null) {
                dVar = null;
            } else {
                Method methodQ = g1.q(objT.getClass(), "getId", new Class[0]);
                Method methodQ2 = g1.q(objT.getClass(), "isLimitAdTrackingEnabled", new Class[0]);
                if (methodQ == null || methodQ2 == null) {
                    dVar = null;
                } else {
                    dVar = new com.facebook.internal.d();
                    dVar.a = (String) g1.t(objT, methodQ, new Object[0]);
                    Boolean bool = (Boolean) g1.t(objT, methodQ2, new Object[0]);
                    dVar.e = bool != null ? bool.booleanValue() : false;
                }
            }
        } catch (Exception unused) {
            j0 j0Var = j0.a;
        }
        if (dVar == null) {
            if (k(context)) {
                com.facebook.internal.c cVar = new com.facebook.internal.c();
                Intent intent = new Intent("com.google.android.gms.ads.identifier.service.START");
                intent.setPackage("com.google.android.gms");
                try {
                    try {
                        if (context.bindService(intent, cVar, 1)) {
                            try {
                                com.facebook.internal.b bVar = new com.facebook.internal.b(cVar.a());
                                com.facebook.internal.d dVar2 = new com.facebook.internal.d();
                                dVar2.a = bVar.F();
                                dVar2.e = bVar.G();
                                context.unbindService(cVar);
                                dVar = dVar2;
                            } catch (Exception unused2) {
                                j0 j0Var2 = j0.a;
                                context.unbindService(cVar);
                                dVar = null;
                            }
                        } else {
                            dVar = null;
                        }
                    } catch (Throwable th2) {
                        context.unbindService(cVar);
                        throw th2;
                    }
                } catch (SecurityException unused3) {
                }
            } else {
                dVar = null;
            }
            if (dVar == null) {
                dVar = new com.facebook.internal.d();
            }
        }
        try {
            if (Intrinsics.b(Looper.myLooper(), Looper.getMainLooper())) {
                throw new FacebookException("getAttributionIdentifiers cannot be called on the main thread.");
            }
            com.facebook.internal.d dVar3 = com.facebook.internal.d.f;
            if (dVar3 != null && System.currentTimeMillis() - dVar3.b < 3600000) {
                return dVar3;
            }
            String[] strArr = {"aid", "androidid", "limit_tracking"};
            ProviderInfo providerInfoResolveContentProvider = context.getPackageManager().resolveContentProvider("com.facebook.katana.provider.AttributionIdProvider", 0);
            ProviderInfo providerInfoResolveContentProvider2 = context.getPackageManager().resolveContentProvider("com.facebook.wakizashi.provider.AttributionIdProvider", 0);
            if (providerInfoResolveContentProvider != null) {
                String str2 = providerInfoResolveContentProvider.packageName;
                str2.getClass();
                if (com.facebook.internal.p.a(context, str2)) {
                    uri2 = Uri.parse("content://com.facebook.katana.provider.AttributionIdProvider");
                } else {
                    if (providerInfoResolveContentProvider2 != null) {
                        str = providerInfoResolveContentProvider2.packageName;
                        str.getClass();
                        if (com.facebook.internal.p.a(context, str)) {
                            uri2 = Uri.parse("content://com.facebook.wakizashi.provider.AttributionIdProvider");
                        }
                    }
                    uri = null;
                }
                uri = uri2;
            } else {
                if (providerInfoResolveContentProvider2 != null) {
                    str = providerInfoResolveContentProvider2.packageName;
                    str.getClass();
                    if (com.facebook.internal.p.a(context, str)) {
                        uri2 = Uri.parse("content://com.facebook.wakizashi.provider.AttributionIdProvider");
                        uri = uri2;
                    }
                }
                uri = null;
            }
            PackageManager packageManager = context.getPackageManager();
            String installerPackageName = packageManager != null ? packageManager.getInstallerPackageName(context.getPackageName()) : null;
            if (installerPackageName != null) {
                dVar.d = installerPackageName;
            }
            if (uri == null) {
                dVar.b = System.currentTimeMillis();
                com.facebook.internal.d.f = dVar;
            } else {
                Cursor cursorQuery = context.getContentResolver().query(uri, strArr, null, null, null);
                if (cursorQuery != null) {
                    try {
                        if (cursorQuery.moveToFirst()) {
                            int columnIndex = cursorQuery.getColumnIndex("aid");
                            int columnIndex2 = cursorQuery.getColumnIndex("androidid");
                            int columnIndex3 = cursorQuery.getColumnIndex("limit_tracking");
                            dVar.c = cursorQuery.getString(columnIndex);
                            if (columnIndex2 > 0 && columnIndex3 > 0 && dVar.a() == null) {
                                dVar.a = cursorQuery.getString(columnIndex2);
                                dVar.e = Boolean.parseBoolean(cursorQuery.getString(columnIndex3));
                            }
                            cursorQuery.close();
                            dVar.b = System.currentTimeMillis();
                            com.facebook.internal.d.f = dVar;
                            return dVar;
                        }
                    } catch (Exception e) {
                        cursor = cursorQuery;
                        exc = e;
                        try {
                            exc.toString();
                            j0 j0Var3 = j0.a;
                            if (cursor != null) {
                                cursor.close();
                            }
                            return null;
                        } catch (Throwable th3) {
                            th = th3;
                            cursor2 = cursor;
                            if (cursor2 != null) {
                                throw th;
                            }
                            cursor2.close();
                            throw th;
                        }
                    } catch (Throwable th4) {
                        th = th4;
                        cursor2 = cursorQuery;
                        th = th;
                        if (cursor2 != null) {
                            throw th;
                        }
                        cursor2.close();
                        throw th;
                    }
                }
                dVar.b = System.currentTimeMillis();
                com.facebook.internal.d.f = dVar;
                if (cursorQuery != null) {
                    cursorQuery.close();
                }
            }
            return dVar;
        } catch (Exception e2) {
            exc = e2;
            cursor = null;
        } catch (Throwable th5) {
            th = th5;
        }
    }

    public static final String f() {
        return String.format("m.%s", Arrays.copyOf(new Object[]{j0.r}, 1));
    }

    public static final String g() {
        return String.format("m.%s", Arrays.copyOf(new Object[]{j0.q}, 1));
    }

    public static void h(Context context) {
        context.getClass();
        if (BoltsMeasurementEventListener.a() != null) {
            BoltsMeasurementEventListener.a();
            return;
        }
        BoltsMeasurementEventListener boltsMeasurementEventListener = new BoltsMeasurementEventListener(context);
        Set set = st1.a;
        if (!set.contains(BoltsMeasurementEventListener.class)) {
            try {
                if (!set.contains(boltsMeasurementEventListener)) {
                    try {
                        kc1 kc1VarC = kc1.c(boltsMeasurementEventListener.a);
                        kc1VarC.getClass();
                        kc1VarC.e(boltsMeasurementEventListener, new IntentFilter("com.parse.bolts.measurement_event"));
                    } catch (Throwable th) {
                        st1.a(boltsMeasurementEventListener, th);
                    }
                }
            } catch (Throwable th2) {
                st1.a(BoltsMeasurementEventListener.class, th2);
            }
        }
        if (!st1.a.contains(BoltsMeasurementEventListener.class)) {
            try {
                BoltsMeasurementEventListener.b = boltsMeasurementEventListener;
            } catch (Throwable th3) {
                st1.a(BoltsMeasurementEventListener.class, th3);
            }
        }
        BoltsMeasurementEventListener.a();
    }

    public static final boolean i(Context context, String str) {
        List<ResolveInfo> listQueryIntentActivities;
        str.getClass();
        PackageManager packageManager = context.getPackageManager();
        if (packageManager != null) {
            Intent intent = new Intent();
            intent.setAction("android.intent.action.VIEW");
            intent.addCategory("android.intent.category.DEFAULT");
            intent.addCategory("android.intent.category.BROWSABLE");
            intent.setData(Uri.parse(str));
            listQueryIntentActivities = packageManager.queryIntentActivities(intent, 64);
        } else {
            listQueryIntentActivities = null;
        }
        if (listQueryIntentActivities != null) {
            Iterator<ResolveInfo> it = listQueryIntentActivities.iterator();
            boolean z = false;
            while (it.hasNext()) {
                ActivityInfo activityInfo = it.next().activityInfo;
                if (Intrinsics.b(activityInfo.name, "com.facebook.CustomTabActivity") && Intrinsics.b(activityInfo.packageName, context.getPackageName())) {
                    z = true;
                }
            }
            return z;
        }
        return false;
    }

    public static final void j(Context context, boolean z) {
        ActivityInfo activityInfo;
        context.getClass();
        PackageManager packageManager = context.getPackageManager();
        if (packageManager != null) {
            try {
                activityInfo = packageManager.getActivityInfo(new ComponentName(context, "com.facebook.FacebookActivity"), 1);
            } catch (PackageManager.NameNotFoundException unused) {
                activityInfo = null;
            }
        } else {
            activityInfo = null;
        }
        if (activityInfo == null && z) {
            j2b.h("FacebookActivity is not declared in the AndroidManifest.xml. If you are using the facebook-common module or dependent modules please add com.facebook.FacebookActivity to your AndroidManifest.xml file. See https://developers.facebook.com/docs/android/getting-started for more info.");
        }
    }

    public static boolean k(Context context) {
        Method methodR = g1.r("com.google.android.gms.common.GooglePlayServicesUtil", "isGooglePlayServicesAvailable", Context.class);
        if (methodR != null) {
            Object objT = g1.t(null, methodR, context);
            if ((objT instanceof Integer) && objT.equals(0)) {
                return true;
            }
        }
        return false;
    }

    public static final void l(String str, String str2) {
        str.getClass();
        if (str.length() > 0) {
            return;
        }
        gha.i(yz0.h("Argument '", str2, "' cannot be empty"));
    }

    public static final void m(s0 s0Var) {
        s0Var.getClass();
        Iterator it = s0Var.iterator();
        while (it.hasNext()) {
            if (it.next() == null) {
                j2b.o("Container 'requests' cannot contain null values");
                return;
            }
        }
        if (s0Var.isEmpty()) {
            gha.i("Container 'requests' cannot be empty");
        }
    }

    public static final void n(Object obj, String str) {
        if (obj != null) {
            return;
        }
        j2b.o(yz0.h("Argument '", str, "' cannot be null"));
    }

    public static final void o(String str, String str2) {
        if (str == null || str.length() <= 0) {
            gha.i(yz0.h("Argument '", str2, "' cannot be null or empty"));
        }
    }

    public static final synchronized PersistedEvents p() {
        PersistedEvents persistedEvents;
        f fVar;
        Throwable th;
        String str;
        Context contextA = j0.a();
        persistedEvents = null;
        try {
            FileInputStream fileInputStreamOpenFileInput = contextA.openFileInput("AppEventsLogger.persistedevents");
            fileInputStreamOpenFileInput.getClass();
            fVar = new f(new BufferedInputStream(fileInputStreamOpenFileInput));
            try {
                Object object = fVar.readObject();
                object.getClass();
                PersistedEvents persistedEvents2 = (PersistedEvents) object;
                g1.d(fVar);
                try {
                    contextA.getFileStreamPath("AppEventsLogger.persistedevents").delete();
                } catch (Exception unused) {
                }
                persistedEvents = persistedEvents2;
            } catch (FileNotFoundException unused2) {
                g1.d(fVar);
                str = "AppEventsLogger.persistedevents";
                try {
                    contextA.getFileStreamPath(str).delete();
                } catch (Exception unused3) {
                }
            } catch (Exception unused4) {
                g1.d(fVar);
                str = "AppEventsLogger.persistedevents";
                contextA.getFileStreamPath(str).delete();
            } catch (Throwable th2) {
                th = th2;
                g1.d(fVar);
                try {
                    contextA.getFileStreamPath("AppEventsLogger.persistedevents").delete();
                } catch (Exception unused5) {
                }
                throw th;
            }
        } catch (FileNotFoundException unused6) {
            fVar = null;
        } catch (Exception unused7) {
            fVar = null;
        } catch (Throwable th3) {
            fVar = null;
            th = th3;
        }
        if (persistedEvents == null) {
            persistedEvents = new PersistedEvents();
        }
        return persistedEvents;
    }

    public static final void q(PersistedEvents persistedEvents) {
        Context contextA = j0.a();
        ObjectOutputStream objectOutputStream = null;
        try {
            ObjectOutputStream objectOutputStream2 = new ObjectOutputStream(new BufferedOutputStream(contextA.openFileOutput("AppEventsLogger.persistedevents", 0)));
            try {
                objectOutputStream2.writeObject(persistedEvents);
                g1.d(objectOutputStream2);
            } catch (Throwable unused) {
                objectOutputStream = objectOutputStream2;
                try {
                    contextA.getFileStreamPath("AppEventsLogger.persistedevents").delete();
                } catch (Exception unused2) {
                } finally {
                    g1.d(objectOutputStream);
                }
            }
        } catch (Throwable unused3) {
        }
    }

    public static final void r() {
        if (!j0.p.get()) {
            throw new FacebookSdkNotInitializedException("The SDK has not been initialized, make sure to call FacebookSdk.sdkInitialize() first.");
        }
    }
}
