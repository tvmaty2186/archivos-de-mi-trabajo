package com.tapjoy;

import android.content.Context;
import android.text.TextUtils;
import com.tapjoy.internal.j2;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public class TJPlacementManager {
    public static final j2 a = new j2();
    public static int b = 0;
    public static int c = 0;
    public static int d = 3;
    public static int e = 3;

    public static TJCorePlacement a(String str, boolean z) {
        TJCorePlacement tJCorePlacementA;
        StringBuilder sb = new StringBuilder();
        sb.append(z ? "!SYSTEM!" : "");
        sb.append(!TextUtils.isEmpty(str) ? str : "");
        String string = sb.toString();
        TapjoyLog.d("TJCorePlacement key=".concat(string));
        j2 j2Var = a;
        synchronized (j2Var) {
            try {
                tJCorePlacementA = a(string);
                if (tJCorePlacementA == null) {
                    tJCorePlacementA = new TJCorePlacement(str, string, z);
                    j2Var.put(string, tJCorePlacementA);
                    TapjoyLog.d("Created TJCorePlacement with GUID: " + tJCorePlacementA.e);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return tJCorePlacementA;
    }

    public static boolean canCachePlacement() {
        return getCachedPlacementCount() < getCachedPlacementLimit();
    }

    public static boolean canPreRenderPlacement() {
        return getPreRenderedPlacementCount() < getPreRenderedPlacementLimit();
    }

    public static TJPlacement createPlacement(Context context, String str, boolean z, TJPlacementListener tJPlacementListener) {
        TJCorePlacement tJCorePlacementA = a(str, z);
        tJCorePlacementA.setContext(context);
        return new TJPlacement(tJCorePlacementA, tJPlacementListener);
    }

    public static void decrementPlacementCacheCount() {
        int i2 = b - 1;
        b = i2;
        if (i2 < 0) {
            b = 0;
        }
        printPlacementCacheInformation();
    }

    public static void decrementPlacementPreRenderCount() {
        int i2 = c - 1;
        c = i2;
        if (i2 < 0) {
            c = 0;
        }
    }

    public static void dismissContentShowing() {
        TJAdUnitActivity tJAdUnitActivity = TJAdUnitActivity.f2453i;
        if (tJAdUnitActivity != null) {
            tJAdUnitActivity.a(true);
        }
    }

    public static int getCachedPlacementCount() {
        return b;
    }

    public static int getCachedPlacementLimit() {
        return d;
    }

    public static int getPreRenderedPlacementCount() {
        return c;
    }

    public static int getPreRenderedPlacementLimit() {
        return e;
    }

    public static void incrementPlacementCacheCount() {
        int i2 = b + 1;
        b = i2;
        int i3 = d;
        if (i2 > i3) {
            b = i3;
        }
        printPlacementCacheInformation();
    }

    public static void incrementPlacementPreRenderCount() {
        int i2 = c + 1;
        c = i2;
        int i3 = e;
        if (i2 > i3) {
            c = i3;
        }
    }

    public static void printPlacementCacheInformation() {
        TapjoyLog.i("Space available in placement cache: " + b + " out of " + d);
    }

    public static void printPlacementPreRenderInformation() {
        TapjoyLog.i("Space available for placement pre-render: " + c + " out of " + e);
    }

    public static void setCachedPlacementLimit(int i2) {
        d = i2;
    }

    public static void setPreRenderedPlacementLimit(int i2) {
        e = i2;
    }

    public static TJCorePlacement a(String str) {
        TJCorePlacement tJCorePlacement;
        j2 j2Var = a;
        synchronized (j2Var) {
            tJCorePlacement = (TJCorePlacement) j2Var.get(str);
        }
        return tJCorePlacement;
    }
}
