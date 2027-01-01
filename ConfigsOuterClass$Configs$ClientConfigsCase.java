package com.moloco.sdk;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public enum ConfigsOuterClass$Configs$ClientConfigsCase {
    ANDROID_CONFIG(1),
    IOS_CONFIG(2),
    CLIENTCONFIGS_NOT_SET(0);

    private final int value;

    ConfigsOuterClass$Configs$ClientConfigsCase(int i2) {
        this.value = i2;
    }

    public static ConfigsOuterClass$Configs$ClientConfigsCase forNumber(int i2) {
        if (i2 == 0) {
            return CLIENTCONFIGS_NOT_SET;
        }
        if (i2 == 1) {
            return ANDROID_CONFIG;
        }
        if (i2 != 2) {
            return null;
        }
        return IOS_CONFIG;
    }

    public int getNumber() {
        return this.value;
    }

    @Deprecated
    public static ConfigsOuterClass$Configs$ClientConfigsCase valueOf(int i2) {
        return forNumber(i2);
    }
}
