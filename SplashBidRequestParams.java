package com.mbridge.msdk.mbbid.out;

import com.mbridge.msdk.foundation.controller.c;
import com.mbridge.msdk.foundation.tools.m0;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public class SplashBidRequestParams extends BannerBidRequestParams {
    private static int g = 1;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static int f1400h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static int f1401i;
    private boolean f;

    public SplashBidRequestParams(String str, String str2, String str3, boolean z, int i2, int i3, int i4) {
        super(str, str2, str3, 0, 0);
        this.f = false;
        g = i2;
        a(i3, i4);
        this.f = z;
    }

    private void a(int i2, int i3) {
        int iN = m0.n(c.n().d());
        int iM = m0.m(c.n().d());
        int i4 = g;
        if (i4 == 1) {
            if (iM > i3 * 4) {
                setHeight(iM - i3);
                setWidth(iN);
                return;
            } else {
                setHeight(0);
                setWidth(0);
                return;
            }
        }
        if (i4 == 2) {
            if (iN > i2 * 4) {
                setWidth(iN - i2);
                setHeight(iM);
            } else {
                setHeight(0);
                setWidth(0);
            }
        }
    }

    public int getOrientation() {
        return g;
    }

    public SplashBidRequestParams(String str, String str2, String str3) {
        this(str, str2, str3, false, g, f1401i, f1400h);
    }

    public SplashBidRequestParams(String str, String str2, boolean z, int i2, int i3, int i4) {
        this(str, str2, "", z, i2, i4, i3);
    }

    public SplashBidRequestParams(String str, String str2) {
        this(str, str2, "");
    }

    public boolean a() {
        return this.f;
    }
}
