package defpackage;

import android.graphics.Paint;
import android.text.style.LineHeightSpan;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class rs5 implements LineHeightSpan {
    public final float a;
    public final int b;
    public final int c;
    public int d;
    public int e;
    public int f;
    public int g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f4071h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f4072i;

    public rs5(float f, int i2, int i3) {
        this.a = f;
        this.b = i2;
        this.c = i3;
        if ((i3 < 0 || i3 >= 101) && i3 != -1) {
            j2b.h("topRatio should be in [0..100] range or -1");
            throw null;
        }
    }

    @Override // android.text.style.LineHeightSpan
    public final void chooseHeight(CharSequence charSequence, int i2, int i3, int i4, int i5, Paint.FontMetricsInt fontMetricsInt) {
        charSequence.getClass();
        fontMetricsInt.getClass();
        int i6 = fontMetricsInt.descent;
        int i7 = fontMetricsInt.ascent;
        if (i6 - i7 <= 0) {
            return;
        }
        boolean z = i2 == 0;
        boolean z2 = i3 == this.b;
        if (z && z2) {
            return;
        }
        if (z) {
            int iCeil = (int) Math.ceil(this.a);
            int i8 = iCeil - (i6 - i7);
            int iAbs = this.c;
            if (iAbs == -1) {
                iAbs = (int) ((Math.abs(fontMetricsInt.ascent) / (fontMetricsInt.descent - fontMetricsInt.ascent)) * 100.0f);
            }
            int iCeil2 = (int) (i8 <= 0 ? Math.ceil((i8 * iAbs) / 100.0f) : Math.ceil(((100 - iAbs) * i8) / 100.0f));
            int i9 = fontMetricsInt.descent;
            int i10 = iCeil2 + i9;
            this.f = i10;
            this.e = i10 - iCeil;
            this.d = fontMetricsInt.ascent;
            this.g = i9;
            this.f4071h = 0;
            this.f4072i = 0;
        }
        fontMetricsInt.ascent = z ? this.d : this.e;
        fontMetricsInt.descent = z2 ? this.g : this.f;
    }
}
