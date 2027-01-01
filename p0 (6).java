package com.tapjoy.internal;

import com.tapjoy.TJApiDecoded;
import com.tapjoy.TJAppInfo;
import com.tapjoy.TJTracking;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class p0 {
    public final String a;
    public final String b;
    public final String c;
    public final String d;
    public final String e;
    public final String f;
    public final String g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f2484h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final String f2485i;
    public final e1 j;

    public p0() {
        e1 e1Var = new e1();
        this.a = null;
        this.b = null;
        this.c = null;
        this.d = null;
        this.e = null;
        this.f = null;
        this.g = null;
        this.f2484h = null;
        this.f2485i = null;
        this.j = e1Var;
        this.a = TJApiDecoded.INSTANCE.getAppID();
        TJTracking tJTracking = TJTracking.INSTANCE;
        this.b = tJTracking.getUnityAdsIdfi();
        this.c = tJTracking.getLevelPlayAuid();
        TJAppInfo tJAppInfo = TJAppInfo.INSTANCE;
        this.d = tJAppInfo.getAppVersion();
        this.e = tJAppInfo.getPkgId();
        this.f = tJAppInfo.getPkgVer();
        Integer pkgRev = tJAppInfo.getPkgRev();
        this.g = pkgRev != null ? pkgRev.toString() : null;
        this.f2484h = tJAppInfo.getAppGroupId();
        this.f2485i = tJAppInfo.getAppCategory();
    }
}
