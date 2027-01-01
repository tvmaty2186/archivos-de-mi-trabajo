package com.tapjoy.internal;

import android.os.Build;
import com.tapjoy.TJDeviceInfo;
import com.tapjoy.TJStore;
import com.tapjoy.TJTracking;
import com.tapjoy.TapjoyConnectCore;
import java.util.Locale;
import java.util.TimeZone;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class b1 {
    public final String a;
    public final String b;
    public final Boolean c;
    public final boolean d;
    public final String e;
    public final String f;
    public final String g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f2473h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final String f2474i;
    public final n0 j;

    public b1() {
        n0 n0Var = new n0();
        this.a = null;
        this.b = null;
        this.c = null;
        this.d = false;
        this.e = null;
        this.f = null;
        this.g = null;
        this.f2473h = null;
        this.f2474i = null;
        this.j = n0Var;
        this.a = Locale.getDefault().getLanguage();
        TJStore tJStore = TJStore.INSTANCE;
        this.b = tJStore.getStore();
        this.c = Boolean.valueOf(tJStore.getStoreView());
        TJTracking tJTracking = TJTracking.INSTANCE;
        this.d = tJTracking.getAdTrackingEnableIfPresent();
        this.e = tJTracking.getAdvertisingIdIfAllowed();
        this.f = "android";
        this.g = Build.VERSION.RELEASE;
        this.f2473h = TimeZone.getDefault().getID();
        this.f2474i = TJDeviceInfo.INSTANCE.getTheme(TapjoyConnectCore.getInstance().getContext());
    }
}
