package com.tapjoy.internal;

import android.content.Context;
import android.os.Build;
import com.tapjoy.TJAppInfo;
import com.tapjoy.TJDeviceInfo;
import com.tapjoy.TJDeviceNetwork;
import com.tapjoy.TapjoyConnectCore;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class y0 {
    public final String a;
    public final String b;
    public final String c;
    public final String d;
    public final String e;
    public final Float f;
    public final Float g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Float f2493h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Integer f2494i;
    public final Integer j;
    public final Integer k;
    public final z0 l;
    public final u0 m;
    public final b1 n;

    public y0() {
        z0 z0Var = new z0();
        u0 u0Var = new u0();
        b1 b1Var = new b1();
        this.a = null;
        this.b = null;
        this.c = null;
        this.d = null;
        this.e = null;
        this.f = null;
        this.g = null;
        this.f2493h = null;
        this.f2494i = null;
        this.j = null;
        this.k = null;
        this.l = z0Var;
        this.m = u0Var;
        this.n = b1Var;
        this.a = TJAppInfo.INSTANCE.getManagedDeviceID();
        this.b = "android";
        TJDeviceNetwork tJDeviceNetwork = TJDeviceNetwork.INSTANCE;
        this.c = tJDeviceNetwork.getConnectionType();
        this.d = tJDeviceNetwork.getConnectionSubType();
        this.e = Build.MODEL;
        Context context = TapjoyConnectCore.getInstance().getContext();
        TJDeviceInfo tJDeviceInfo = TJDeviceInfo.INSTANCE;
        this.f = tJDeviceInfo.getVolume(context);
        this.g = tJDeviceInfo.getBatteryLevel(context);
        this.f2493h = tJDeviceInfo.getBrightness(context);
        this.f2494i = tJDeviceInfo.getScreenWidth(context);
        this.j = tJDeviceInfo.getScreenHeight(context);
        this.k = tJDeviceInfo.getScreenDPI(context);
    }
}
