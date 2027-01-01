package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.mraid;

import com.tapjoy.TJAdUnitConstants;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class y {
    public static p a(String str) {
        if (str == null) {
            return null;
        }
        int iHashCode = str.hashCode();
        if (iHashCode == 3387192) {
            if (str.equals("none")) {
                return p.None;
            }
            return null;
        }
        if (iHashCode == 729267099) {
            if (str.equals(TJAdUnitConstants.String.PORTRAIT)) {
                return p.Portrait;
            }
            return null;
        }
        if (iHashCode == 1430647483 && str.equals(TJAdUnitConstants.String.LANDSCAPE)) {
            return p.Landscape;
        }
        return null;
    }
}
