package com.facebook.internal;

import android.content.Context;
import android.content.Intent;
import android.content.pm.ResolveInfo;
import android.content.pm.ServiceInfo;
import com.facebook.LoggingBehavior;
import defpackage.ho3;
import defpackage.oz;
import defpackage.st1;
import defpackage.t76;
import java.io.BufferedInputStream;
import java.io.IOException;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicLong;
import kotlin.text.Charsets;
import org.json.JSONException;
import org.json.JSONObject;
import org.json.JSONTokener;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public abstract class i {
    public static final String[] a = {"com.android.chrome", "com.chrome.beta", "com.chrome.dev"};
    public static final d0 b = new d0(0);
    public static final d0 c = new d0(1);

    public static final String a() {
        if (!st1.a.contains(i.class)) {
            try {
                Context contextA = com.facebook.j0.a();
                List<ResolveInfo> listQueryIntentServices = contextA.getPackageManager().queryIntentServices(new Intent("android.support.customtabs.action.CustomTabsService"), 0);
                listQueryIntentServices.getClass();
                String[] strArr = a;
                HashSet hashSet = new HashSet(t76.b(3));
                oz.M(strArr, hashSet);
                Iterator<ResolveInfo> it = listQueryIntentServices.iterator();
                while (it.hasNext()) {
                    ServiceInfo serviceInfo = it.next().serviceInfo;
                    if (serviceInfo != null && hashSet.contains(serviceInfo.packageName)) {
                        return serviceInfo.packageName;
                    }
                }
            } catch (Throwable th) {
                st1.a(i.class, th);
                return null;
            }
        }
        return null;
    }

    public static final String b() {
        if (st1.a.contains(i.class)) {
            return null;
        }
        try {
            return "fbconnect://cct." + com.facebook.j0.a().getPackageName();
        } catch (Throwable th) {
            st1.a(i.class, th);
            return null;
        }
    }

    public static final String c(String str) {
        if (st1.a.contains(i.class)) {
            return null;
        }
        try {
            str.getClass();
            if (com.facebook.appevents.g.i(com.facebook.j0.a(), str)) {
                return str;
            }
            return com.facebook.appevents.g.i(com.facebook.j0.a(), b()) ? b() : "";
        } catch (Throwable th) {
            st1.a(i.class, th);
            return null;
        }
    }

    public static JSONObject d(BufferedInputStream bufferedInputStream) throws IOException {
        if (bufferedInputStream.read() != 0) {
            return null;
        }
        int i2 = 0;
        int i3 = 0;
        for (int i4 = 0; i4 < 3; i4++) {
            int i5 = bufferedInputStream.read();
            if (i5 == -1) {
                com.facebook.g gVar = t0.d;
                LoggingBehavior loggingBehavior = LoggingBehavior.CACHE;
                AtomicLong atomicLong = i0.g;
                com.facebook.g.o(loggingBehavior, "i0", "readHeader: stream.read returned -1 while reading header size");
                return null;
            }
            i3 = (i3 << 8) + (i5 & 255);
        }
        byte[] bArr = new byte[i3];
        while (i2 < i3) {
            int i6 = bufferedInputStream.read(bArr, i2, i3 - i2);
            if (i6 < 1) {
                com.facebook.g gVar2 = t0.d;
                LoggingBehavior loggingBehavior2 = LoggingBehavior.CACHE;
                AtomicLong atomicLong2 = i0.g;
                com.facebook.g.o(loggingBehavior2, "i0", "readHeader: stream.read stopped at " + Integer.valueOf(i2) + " when expected " + i3);
                return null;
            }
            i2 += i6;
        }
        try {
            Object objNextValue = new JSONTokener(new String(bArr, Charsets.UTF_8)).nextValue();
            if (objNextValue instanceof JSONObject) {
                return (JSONObject) objNextValue;
            }
            com.facebook.g gVar3 = t0.d;
            LoggingBehavior loggingBehavior3 = LoggingBehavior.CACHE;
            AtomicLong atomicLong3 = i0.g;
            com.facebook.g.o(loggingBehavior3, "i0", "readHeader: expected JSONObject, got " + objNextValue.getClass().getCanonicalName());
            return null;
        } catch (JSONException e) {
            ho3.h(e.getMessage());
            return null;
        }
    }
}
