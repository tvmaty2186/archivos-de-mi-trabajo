package com.appsflyer.internal;

import android.content.Context;
import android.content.res.Resources;
import android.util.DisplayMetrics;
import com.tapjoy.TJAdUnitConstants;
import java.util.LinkedHashMap;
import java.util.Map;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public final class AFg1tSDK implements AFg1vSDK {

    @NotNull
    private Map<String, String> AFAdRevenueData = new LinkedHashMap();

    @Override // com.appsflyer.internal.AFg1vSDK
    @NotNull
    public final Map<String, String> getMediationNetwork(@NotNull Context context) {
        context.getClass();
        if (this.AFAdRevenueData.isEmpty()) {
            Resources resources = context.getResources();
            DisplayMetrics displayMetrics = resources.getDisplayMetrics();
            int i2 = resources.getConfiguration().screenLayout & 15;
            this.AFAdRevenueData.put("xdp", String.valueOf(displayMetrics.xdpi));
            this.AFAdRevenueData.put("ydp", String.valueOf(displayMetrics.ydpi));
            this.AFAdRevenueData.put("x_px", String.valueOf(displayMetrics.widthPixels));
            this.AFAdRevenueData.put("y_px", String.valueOf(displayMetrics.heightPixels));
            this.AFAdRevenueData.put("d_dpi", String.valueOf(displayMetrics.densityDpi));
            this.AFAdRevenueData.put(TJAdUnitConstants.String.SIZE, String.valueOf(i2));
        }
        return this.AFAdRevenueData;
    }
}
