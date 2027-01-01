package com.facebook.internal;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import com.facebook.AccessToken;
import com.facebook.FacebookActivity;
import com.facebook.FacebookException;
import com.facebook.LoggingBehavior;
import com.tapjoy.TJAdUnitConstants;
import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import defpackage.j2b;
import defpackage.m10;
import defpackage.st1;
import defpackage.zg0;
import java.io.BufferedInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.atomic.AtomicLong;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public abstract class p0 {
    public static i0 a;

    public static final boolean a(j jVar) {
        jVar.getClass();
        return e(jVar).b != -1;
    }

    public static final synchronized i0 b() {
        i0 i0Var;
        try {
            if (a == null) {
                a = new i0("p0", new com.facebook.l(7));
            }
            i0Var = a;
            if (i0Var == null) {
                Intrinsics.h("imageCache");
                throw null;
            }
        } catch (Throwable th) {
            throw th;
        }
        return i0Var;
    }

    public static final BufferedInputStream c(Uri uri) {
        if (uri != null && g(uri)) {
            try {
                i0 i0VarB = b();
                String string = uri.toString();
                string.getClass();
                AtomicLong atomicLong = i0.g;
                return i0VarB.a(string, null);
            } catch (IOException e) {
                com.facebook.g gVar = t0.d;
                com.facebook.g.q(LoggingBehavior.CACHE, "p0", e.toString());
            }
        }
        return null;
    }

    public static Uri d(int i2, int i3, String str, String str2) {
        com.facebook.appevents.g.o(str, "userId");
        int iMax = Math.max(i2, 0);
        int iMax2 = Math.max(i3, 0);
        if (iMax == 0 && iMax2 == 0) {
            zg0.p("Either width or height must be greater than 0");
            return null;
        }
        Uri.Builder builderPath = Uri.parse(String.format("https://graph.%s", Arrays.copyOf(new Object[]{com.facebook.j0.f()}, 1))).buildUpon().path(String.format(Locale.US, "%s/%s/picture", Arrays.copyOf(new Object[]{com.facebook.j0.e(), str}, 2)));
        if (iMax2 != 0) {
            builderPath.appendQueryParameter(TJAdUnitConstants.String.HEIGHT, String.valueOf(iMax2));
        }
        if (iMax != 0) {
            builderPath.appendQueryParameter(TJAdUnitConstants.String.WIDTH, String.valueOf(iMax));
        }
        builderPath.appendQueryParameter("migration_overrides", "{october_2012:true}");
        if (!g1.y(str2)) {
            builderPath.appendQueryParameter(AccessToken.ACCESS_TOKEN_KEY, str2);
        } else if (!g1.y(com.facebook.j0.c()) && !g1.y(com.facebook.j0.b())) {
            builderPath.appendQueryParameter(AccessToken.ACCESS_TOKEN_KEY, com.facebook.j0.b() + '|' + com.facebook.j0.c());
        }
        Uri uriBuild = builderPath.build();
        uriBuild.getClass();
        return uriBuild;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0023  */
    public static final m10 e(j jVar) {
        z zVar;
        int[] iArr;
        jVar.getClass();
        String strB = com.facebook.j0.b();
        String action = jVar.getAction();
        String strName = jVar.name();
        action.getClass();
        strName.getClass();
        if (action.length() == 0 || strName.length() == 0) {
            zVar = null;
        } else {
            a0 a0VarB = c0.b(strB);
            Map map = a0VarB != null ? (Map) a0VarB.f.get(action) : null;
            if (map != null) {
                zVar = (z) map.get(strName);
            } else {
                zVar = null;
            }
        }
        if (zVar == null || (iArr = zVar.c) == null) {
            iArr = new int[]{jVar.getMinVersion()};
        }
        z0 z0Var = z0.a;
        if (st1.a.contains(z0.class)) {
            return null;
        }
        try {
            List list = (List) z0.c.get(action);
            if (list == null) {
                list = EmptyList.INSTANCE;
            }
            return z0.a.k(list, iArr);
        } catch (Throwable th) {
            st1.a(z0.class, th);
            return null;
        }
    }

    public static final InputStream f(HttpURLConnection httpURLConnection) throws IOException {
        if (httpURLConnection.getResponseCode() != 200) {
            return null;
        }
        Uri uri = Uri.parse(httpURLConnection.getURL().toString());
        InputStream inputStream = httpURLConnection.getInputStream();
        try {
            if (g(uri)) {
                i0 i0VarB = b();
                String string = uri.toString();
                string.getClass();
                o0 o0Var = new o0(inputStream, 8192);
                o0Var.a = httpURLConnection;
                return new f0(o0Var, i0VarB.b(string, null));
            }
        } catch (IOException unused) {
        }
        return inputStream;
    }

    public static boolean g(Uri uri) {
        String host;
        if (uri != null && (host = uri.getHost()) != null) {
            if (host.equals("fbcdn.net") || kotlin.text.d.o(host, ".fbcdn.net", false)) {
                return true;
            }
            if (kotlin.text.d.y(host, "fbcdn", false) && kotlin.text.d.o(host, ".akamaihd.net", false)) {
                return true;
            }
        }
        return false;
    }

    public static final void h(a aVar, k kVar, j jVar) {
        Intent intentS;
        aVar.getClass();
        jVar.getClass();
        Context contextA = com.facebook.j0.a();
        String action = jVar.getAction();
        m10 m10VarE = e(jVar);
        int i2 = m10VarE.b;
        if (i2 == -1) {
            com.facebook.g0.f("Cannot present this dialog. This likely means that the Facebook app is not installed.");
            return;
        }
        Bundle parameters = z0.p(i2) ? kVar.getParameters() : kVar.f();
        if (parameters == null) {
            parameters = new Bundle();
        }
        String string = aVar.a().toString();
        Intent intent = null;
        if (!st1.a.contains(z0.class)) {
            try {
                y0 y0Var = (y0) m10VarE.c;
                if (y0Var != null && (intentS = z0.s(contextA, new Intent().setAction("com.facebook.platform.PLATFORM_ACTIVITY").setPackage(y0Var.c()).addCategory("android.intent.category.DEFAULT"))) != null) {
                    z0.q(intentS, string, action, m10VarE.b, parameters);
                    intent = intentS;
                }
            } catch (Throwable th) {
                st1.a(z0.class, th);
            }
        }
        if (intent == null) {
            com.facebook.g0.f("Unable to create Intent; this likely means theFacebook app is not installed.");
        } else {
            if (st1.a.contains(aVar)) {
                return;
            }
            try {
                aVar.c = intent;
            } catch (Throwable th2) {
                st1.a(aVar, th2);
            }
        }
    }

    public static final void i(a aVar, FacebookException facebookException) {
        aVar.getClass();
        com.facebook.appevents.g.j(com.facebook.j0.a(), true);
        Intent intent = new Intent();
        intent.setClass(com.facebook.j0.a(), FacebookActivity.class);
        intent.setAction("PassThrough");
        z0.q(intent, aVar.a().toString(), null, z0.l(), z0.c(facebookException));
        if (st1.a.contains(aVar)) {
            return;
        }
        try {
            aVar.c = intent;
        } catch (Throwable th) {
            st1.a(aVar, th);
        }
    }

    public static final void j(a aVar, String str, Bundle bundle) {
        aVar.getClass();
        com.facebook.appevents.g.j(com.facebook.j0.a(), true);
        if (com.facebook.j0.a().checkCallingOrSelfPermission("android.permission.INTERNET") == -1) {
            j2b.h("No internet permissions granted for the app, please add <uses-permission android:name=\"android.permission.INTERNET\" /> to your AndroidManifest.xml.");
            return;
        }
        Bundle bundle2 = new Bundle();
        bundle2.putString(HandleInvocationsFromAdViewer.KEY_ACTION, str);
        bundle2.putBundle(TJAdUnitConstants.String.BEACON_PARAMS, bundle);
        Intent intent = new Intent();
        z0.q(intent, aVar.a().toString(), str, z0.l(), bundle2);
        intent.setClass(com.facebook.j0.a(), FacebookActivity.class);
        intent.setAction("FacebookDialogFragment");
        if (st1.a.contains(aVar)) {
            return;
        }
        try {
            aVar.c = intent;
        } catch (Throwable th) {
            st1.a(aVar, th);
        }
    }
}
