package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.text.TextPaint;
import android.text.style.ReplacementSpan;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class ng3 extends ReplacementSpan {
    public final String a;
    public final int b;
    public final TextPaint c;
    public final boolean d;
    public final boolean e;

    public ng3(String str, int i2, TextPaint textPaint, boolean z, boolean z2) {
        this.a = str;
        this.b = i2;
        this.c = textPaint;
        this.d = z;
        this.e = z2;
    }

    @Override // android.text.style.ReplacementSpan
    public final void draw(Canvas canvas, CharSequence charSequence, int i2, int i3, float f, int i4, int i5, int i6, Paint paint) {
        canvas.getClass();
        charSequence.getClass();
        paint.getClass();
        TextPaint textPaint = this.c;
        String str = this.a;
        float fMeasureText = this.d ? f : (this.b + f) - textPaint.measureText(str);
        String str2 = this.a;
        canvas.drawTextRun(str2, 0, str2.length(), 0, str.length(), fMeasureText, i5, this.e, this.c);
    }

    @Override // android.text.style.ReplacementSpan
    public final int getSize(Paint paint, CharSequence charSequence, int i2, int i3, Paint.FontMetricsInt fontMetricsInt) {
        paint.getClass();
        charSequence.getClass();
        if (fontMetricsInt != null) {
            Paint.FontMetricsInt fontMetricsInt2 = paint.getFontMetricsInt();
            Paint.FontMetricsInt fontMetricsInt3 = this.c.getFontMetricsInt();
            fontMetricsInt.top = Math.min(fontMetricsInt2.top, fontMetricsInt3.top);
            fontMetricsInt.ascent = Math.min(fontMetricsInt2.ascent, fontMetricsInt3.ascent);
            fontMetricsInt.descent = Math.max(fontMetricsInt2.descent, fontMetricsInt3.descent);
            fontMetricsInt.bottom = Math.max(fontMetricsInt2.bottom, fontMetricsInt3.bottom);
            fontMetricsInt.leading = Math.max(fontMetricsInt2.leading, fontMetricsInt3.leading);
        }
        return this.b;
    }
}
