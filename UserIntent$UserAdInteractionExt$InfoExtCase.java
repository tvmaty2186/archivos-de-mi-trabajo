package com.moloco.sdk;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public enum UserIntent$UserAdInteractionExt$InfoExtCase {
    IMP_INTERACTION(100),
    CLICK_INTERACTION(101),
    APP_FOREGROUNDING_INTERACTION(102),
    APP_BACKGROUNDING_INTERACTION(103),
    INFOEXT_NOT_SET(0);

    private final int value;

    UserIntent$UserAdInteractionExt$InfoExtCase(int i2) {
        this.value = i2;
    }

    public static UserIntent$UserAdInteractionExt$InfoExtCase forNumber(int i2) {
        if (i2 == 0) {
            return INFOEXT_NOT_SET;
        }
        switch (i2) {
            case 100:
                return IMP_INTERACTION;
            case 101:
                return CLICK_INTERACTION;
            case 102:
                return APP_FOREGROUNDING_INTERACTION;
            case 103:
                return APP_BACKGROUNDING_INTERACTION;
            default:
                return null;
        }
    }

    public int getNumber() {
        return this.value;
    }

    @Deprecated
    public static UserIntent$UserAdInteractionExt$InfoExtCase valueOf(int i2) {
        return forNumber(i2);
    }
}
