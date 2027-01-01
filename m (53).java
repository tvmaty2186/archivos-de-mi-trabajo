package com.facebook;

import android.app.AlarmManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import androidx.core.app.NotificationCompat;
import com.facebook.internal.g1;
import defpackage.ao1;
import defpackage.k5c;
import defpackage.kc1;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashSet;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public final class m {
    public static final g f = new g();
    public static m g;
    public final kc1 a;
    public final h b;
    public AccessToken c;
    public final AtomicBoolean d;
    public Date e;

    public m(kc1 kc1Var, h hVar) {
        kc1Var.getClass();
        this.a = kc1Var;
        this.b = hVar;
        this.d = new AtomicBoolean(false);
        this.e = new Date(0L);
    }

    public final void a() {
        if (Intrinsics.b(Looper.getMainLooper(), Looper.myLooper())) {
            b();
        } else {
            new Handler(Looper.getMainLooper()).post(new com.appsflyer.a(this, 1));
        }
    }

    public final void b() {
        AccessToken accessToken = this.c;
        if (accessToken == null) {
            return;
        }
        int i2 = 0;
        int i3 = 1;
        if (this.d.compareAndSet(false, true)) {
            this.e = new Date();
            HashSet hashSet = new HashSet();
            HashSet hashSet2 = new HashSet();
            HashSet hashSet3 = new HashSet();
            AtomicBoolean atomicBoolean = new AtomicBoolean(false);
            ao1 ao1Var = new ao1();
            i iVar = new i(atomicBoolean, hashSet, hashSet2, hashSet3, 0);
            Bundle bundleF = k5c.f("fields", "permission,status");
            String str = q0.j;
            q0 q0VarR = g.r(accessToken, "me/permissions", iVar);
            q0VarR.d = bundleF;
            HttpMethod httpMethod = HttpMethod.GET;
            q0VarR.k(httpMethod);
            j jVar = new j(ao1Var, i2);
            String graphDomain = accessToken.getGraphDomain();
            if (graphDomain == null) {
                graphDomain = AccessToken.DEFAULT_GRAPH_DOMAIN;
            }
            l lVar = graphDomain.equals("instagram") ? new l(i3) : new l(i2);
            Bundle bundle = new Bundle();
            bundle.putString("grant_type", lVar.l());
            bundle.putString("client_id", accessToken.getApplicationId());
            bundle.putString("fields", "access_token,expires_at,expires_in,data_access_expiration_time,graph_domain");
            q0 q0VarR2 = g.r(accessToken, lVar.m(), jVar);
            q0VarR2.d = bundle;
            q0VarR2.k(httpMethod);
            s0 s0Var = new s0(q0VarR, q0VarR2);
            k kVar = new k(ao1Var, accessToken, atomicBoolean, hashSet, hashSet2, hashSet3, this);
            ArrayList arrayList = s0Var.d;
            if (!arrayList.contains(kVar)) {
                arrayList.add(kVar);
            }
            com.facebook.appevents.g.m(s0Var);
            new r0(s0Var).executeOnExecutor(j0.d(), new Void[0]);
        }
    }

    public final void c(AccessToken accessToken, AccessToken accessToken2) {
        Intent intent = new Intent(j0.a(), (Class<?>) CurrentAccessTokenExpirationBroadcastReceiver.class);
        intent.setAction("com.facebook.sdk.ACTION_CURRENT_ACCESS_TOKEN_CHANGED");
        intent.putExtra("com.facebook.sdk.EXTRA_OLD_ACCESS_TOKEN", accessToken);
        intent.putExtra("com.facebook.sdk.EXTRA_NEW_ACCESS_TOKEN", accessToken2);
        this.a.h(intent);
    }

    public final void d(AccessToken accessToken, boolean z) {
        boolean zEquals;
        AccessToken accessToken2 = this.c;
        this.c = accessToken;
        this.d.set(false);
        this.e = new Date(0L);
        if (z) {
            SharedPreferences sharedPreferences = (SharedPreferences) this.b.a;
            if (accessToken != null) {
                try {
                    sharedPreferences.edit().putString("com.facebook.AccessTokenManager.CachedAccessToken", accessToken.toJSONObject$facebook_core_release().toString()).apply();
                } catch (JSONException unused) {
                }
            } else {
                sharedPreferences.edit().remove("com.facebook.AccessTokenManager.CachedAccessToken").apply();
                g1.c(j0.a());
            }
        }
        if (accessToken2 == null) {
            zEquals = accessToken == null;
        } else {
            zEquals = accessToken2.equals(accessToken);
        }
        if (zEquals) {
            return;
        }
        c(accessToken2, accessToken);
        Context contextA = j0.a();
        AccessToken.Companion.getClass();
        AccessToken accessTokenD = e.d();
        AlarmManager alarmManager = (AlarmManager) contextA.getSystemService(NotificationCompat.CATEGORY_ALARM);
        if (e.f()) {
            if ((accessTokenD != null ? accessTokenD.getExpires() : null) == null || alarmManager == null) {
                return;
            }
            Intent intent = new Intent(contextA, (Class<?>) CurrentAccessTokenExpirationBroadcastReceiver.class);
            intent.setAction("com.facebook.sdk.ACTION_CURRENT_ACCESS_TOKEN_CHANGED");
            try {
                alarmManager.set(1, accessTokenD.getExpires().getTime(), PendingIntent.getBroadcast(contextA, 0, intent, 67108864));
            } catch (Exception unused2) {
            }
        }
    }
}
