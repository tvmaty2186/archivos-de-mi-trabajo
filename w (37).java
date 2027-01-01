package com.facebook.internal;

import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public final class w {
    public static final w a = new w();
    public static final HashMap b = new HashMap();

    public static final void a(r rVar, FeatureManager$Feature featureManager$Feature) {
        featureManager$Feature.getClass();
        y.c(new v(rVar, featureManager$Feature));
    }

    public static final boolean b(FeatureManager$Feature featureManager$Feature) {
        boolean z;
        featureManager$Feature.getClass();
        boolean z2 = false;
        if (FeatureManager$Feature.Unknown != featureManager$Feature) {
            if (FeatureManager$Feature.Core != featureManager$Feature) {
                String string = com.facebook.j0.a().getSharedPreferences("com.facebook.internal.FEATURE_MANAGER", 0).getString(featureManager$Feature.toKey(), null);
                if (string == null || !string.equals("18.0.3")) {
                    FeatureManager$Feature parent = featureManager$Feature.getParent();
                    if (parent == featureManager$Feature) {
                        switch (u.$EnumSwitchMapping$0[featureManager$Feature.ordinal()]) {
                            case 1:
                            case 2:
                            case 3:
                            case 4:
                            case 5:
                            case 6:
                            case 7:
                            case 8:
                            case 9:
                            case 10:
                            case 11:
                            case 12:
                            case 13:
                            case 14:
                            case 15:
                            case 16:
                            case 17:
                            case 18:
                            case 19:
                            case 20:
                            case 21:
                            case 22:
                            case 23:
                            case 24:
                            case 25:
                            case 26:
                            case 27:
                            case 28:
                            case 29:
                            case 30:
                            case 31:
                            case 32:
                            case 33:
                            case 34:
                            case 35:
                            case 36:
                                break;
                            default:
                                z2 = true;
                                break;
                        }
                        return y.b(featureManager$Feature.toKey(), com.facebook.j0.b(), z2);
                    }
                    if (b(parent)) {
                        switch (u.$EnumSwitchMapping$0[featureManager$Feature.ordinal()]) {
                            case 1:
                            case 2:
                            case 3:
                            case 4:
                            case 5:
                            case 6:
                            case 7:
                            case 8:
                            case 9:
                            case 10:
                            case 11:
                            case 12:
                            case 13:
                            case 14:
                            case 15:
                            case 16:
                            case 17:
                            case 18:
                            case 19:
                            case 20:
                            case 21:
                            case 22:
                            case 23:
                            case 24:
                            case 25:
                            case 26:
                            case 27:
                            case 28:
                            case 29:
                            case 30:
                            case 31:
                            case 32:
                            case 33:
                            case 34:
                            case 35:
                            case 36:
                                z = false;
                                break;
                            default:
                                z = true;
                                break;
                        }
                        if (y.b(featureManager$Feature.toKey(), com.facebook.j0.b(), z)) {
                        }
                    }
                }
            }
            return true;
        }
        return false;
    }
}
