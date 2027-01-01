package defpackage;

import android.graphics.Paint;
import android.text.style.LineHeightSpan;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class fy1 implements LineHeightSpan, al8 {
    public final int a;

    public fy1(float f) {
        this.a = (int) Math.ceil(f);
    }

    @Override // android.text.style.LineHeightSpan
    public final void chooseHeight(CharSequence charSequence, int i2, int i3, int i4, int i5, Paint.FontMetricsInt fontMetricsInt) {
        charSequence.getClass();
        fontMetricsInt.getClass();
        int i6 = fontMetricsInt.ascent;
        double d = (this.a - ((-i6) + fontMetricsInt.descent)) / 2.0f;
        fontMetricsInt.ascent = i6 - ((int) Math.ceil(d));
        fontMetricsInt.descent += (int) Math.floor(d);
        if (i2 == 0) {
            fontMetricsInt.top = fontMetricsInt.ascent;
        }
        if (i3 == charSequence.length()) {
            fontMetricsInt.bottom = fontMetricsInt.descent;
        }
    }
}
