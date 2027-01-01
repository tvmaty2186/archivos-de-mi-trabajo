package com.applovin.impl;

import android.app.Activity;
import android.content.Context;
import android.content.res.Configuration;
import com.applovin.sdk.AppLovinSdkUtils;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public class s4 {
    private final Activity a;
    private final int b;
    private final int c;
    private final boolean d;
    private final boolean e;

    public s4(Activity activity) {
        this.a = activity;
        int iD = u7.d(activity);
        this.c = iD;
        boolean zIsTablet = AppLovinSdkUtils.isTablet(activity);
        this.d = zIsTablet;
        this.b = a(iD, zIsTablet);
        this.e = zIsTablet && 2 == a(activity);
    }

    private void a(com.applovin.impl.sdk.ad.b.c cVar) {
        if (cVar != com.applovin.impl.sdk.ad.b.c.ACTIVITY_PORTRAIT) {
            if (cVar == com.applovin.impl.sdk.ad.b.c.ACTIVITY_LANDSCAPE) {
                if (this.d && this.e) {
                    int i2 = this.c;
                    if (i2 == 0 || i2 == 2) {
                        a(i2 != 2 ? 0 : 8);
                        return;
                    } else {
                        a(0);
                        return;
                    }
                }
                int i3 = this.c;
                if (i3 == 1 || i3 == 3) {
                    a(i3 == 1 ? 0 : 8);
                    return;
                } else {
                    a(0);
                    return;
                }
            }
            return;
        }
        if (!this.d || !this.e) {
            int i4 = this.c;
            if (i4 == 0 || i4 == 2) {
                a(i4 != 0 ? 9 : 1);
                return;
            } else {
                a(1);
                return;
            }
        }
        int i5 = this.c;
        if (i5 != 1 && i5 != 3) {
            a(1);
        } else if (i5 == 1) {
            a(9);
        } else {
            a(1);
        }
    }

    private int a(int i2, boolean z) {
        if (z && this.e) {
            if (i2 == 0) {
                return 0;
            }
            if (i2 == 1) {
                return 9;
            }
            if (i2 == 2) {
                return 8;
            }
            return i2 == 3 ? 1 : -1;
        }
        if (i2 == 0) {
            return 1;
        }
        if (i2 == 1) {
            return 0;
        }
        if (i2 == 2) {
            return 9;
        }
        return i2 == 3 ? 8 : -1;
    }

    public void a(com.applovin.impl.sdk.ad.b bVar) {
        int i2;
        if (bVar.y0() && (i2 = this.b) != -1) {
            a(i2);
        } else {
            a(bVar.Z());
        }
    }

    private static int a(Context context) {
        Configuration configuration = context.getResources().getConfiguration();
        int rotation = u7.f(context).getDefaultDisplay().getRotation();
        return (((rotation == 0 || rotation == 2) && configuration.orientation == 2) || ((rotation == 1 || rotation == 3) && configuration.orientation == 1)) ? 2 : 1;
    }

    private void a(int i2) {
        try {
            this.a.setRequestedOrientation(i2);
        } catch (Throwable unused) {
        }
    }
}
