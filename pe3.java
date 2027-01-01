package defpackage;

import coil.decode.ExifOrientationPolicy;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public abstract /* synthetic */ class pe3 {
    public static final /* synthetic */ int[] $EnumSwitchMapping$0;

    static {
        int[] iArr = new int[ExifOrientationPolicy.values().length];
        iArr[ExifOrientationPolicy.RESPECT_PERFORMANCE.ordinal()] = 1;
        iArr[ExifOrientationPolicy.IGNORE.ordinal()] = 2;
        iArr[ExifOrientationPolicy.RESPECT_ALL.ordinal()] = 3;
        $EnumSwitchMapping$0 = iArr;
    }
}
