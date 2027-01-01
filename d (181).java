package com.facebook.yoga;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public abstract /* synthetic */ class d {
    public static final /* synthetic */ int[] a;

    static {
        int[] iArr = new int[YogaEdge.values().length];
        a = iArr;
        try {
            iArr[YogaEdge.LEFT.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            a[YogaEdge.TOP.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            a[YogaEdge.RIGHT.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            a[YogaEdge.BOTTOM.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
        try {
            a[YogaEdge.START.ordinal()] = 5;
        } catch (NoSuchFieldError unused5) {
        }
        try {
            a[YogaEdge.END.ordinal()] = 6;
        } catch (NoSuchFieldError unused6) {
        }
    }
}
