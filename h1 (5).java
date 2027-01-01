package com.tapjoy.internal;

import androidx.core.app.NotificationCompat;
import com.tapjoy.TJAppInfo;
import com.tapjoy.TJTracking;
import com.tapjoy.TJVerifier;
import com.tapjoy.TapjoyConstants;
import com.tapjoy.TapjoyLog;
import com.tapjoy.TapjoyPluginAPI;
import com.tapjoy.TapjoyRevision;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class h1 {
    public final String a;
    public final Boolean b;
    public final String c;
    public final Long d;
    public final String e;
    public final String f;
    public final String g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f2478h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final String f2479i;
    public final String j;
    public final i1 k;

    public h1(long j) {
        i1 i1Var = new i1();
        this.a = null;
        this.b = null;
        this.d = null;
        this.e = null;
        this.f = null;
        this.g = null;
        this.f2478h = null;
        this.f2479i = null;
        this.j = null;
        this.k = i1Var;
        this.c = NotificationCompat.CATEGORY_EVENT;
        this.b = Boolean.valueOf(TapjoyLog.INSTANCE.isLoggingEnabled());
        this.d = Long.valueOf(TJAppInfo.INSTANCE.getInstallTime());
        this.e = TapjoyPluginAPI.getPlugin();
        TJTracking tJTracking = TJTracking.INSTANCE;
        this.f = tJTracking.getTestID();
        this.g = tJTracking.getInstallID();
        this.f2478h = "14.4.0";
        this.f2479i = TapjoyRevision.GIT_REVISION;
        this.j = TapjoyConstants.TJC_BRIDGE_VERSION_NUMBER;
        this.a = TJVerifier.INSTANCE.getVerifier(j);
    }
}
