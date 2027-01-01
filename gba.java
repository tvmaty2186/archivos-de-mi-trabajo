package defpackage;

import android.widget.TextView;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class gba {
    public static int a(TextView textView) {
        return textView.getAutoSizeMaxTextSize();
    }

    public static int b(TextView textView) {
        return textView.getAutoSizeMinTextSize();
    }

    public static int c(TextView textView) {
        return textView.getAutoSizeStepGranularity();
    }

    public static int[] d(TextView textView) {
        return textView.getAutoSizeTextAvailableSizes();
    }

    public static int e(TextView textView) {
        return textView.getAutoSizeTextType();
    }

    public static void f(TextView textView, int i2, int i3, int i4, int i5) {
        textView.setAutoSizeTextTypeUniformWithConfiguration(i2, i3, i4, i5);
    }

    public static void g(TextView textView, int[] iArr, int i2) {
        textView.setAutoSizeTextTypeUniformWithPresetSizes(iArr, i2);
    }

    public static void h(TextView textView, int i2) {
        textView.setAutoSizeTextTypeWithDefaults(i2);
    }
}
