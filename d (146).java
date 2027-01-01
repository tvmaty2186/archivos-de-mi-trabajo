package com.google.android.material.slider;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public abstract /* synthetic */ class d {
    public static final /* synthetic */ int[] a;

    static {
        int[] iArr = new int[BaseSlider.FullCornerDirection.values().length];
        a = iArr;
        try {
            iArr[BaseSlider.FullCornerDirection.NONE.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            a[BaseSlider.FullCornerDirection.LEFT.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            a[BaseSlider.FullCornerDirection.RIGHT.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            a[BaseSlider.FullCornerDirection.BOTH.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
    }
}
