package defpackage;

import android.graphics.Color;
import android.text.TextPaint;
import android.text.style.CharacterStyle;
import android.text.style.UpdateAppearance;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class zj8 extends CharacterStyle implements UpdateAppearance, al8 {
    public final float a;

    public zj8(float f) {
        this.a = f;
    }

    @Override // android.text.style.CharacterStyle
    public final void updateDrawState(TextPaint textPaint) {
        textPaint.getClass();
        float fAlpha = Color.alpha(textPaint.getColor());
        float f = this.a;
        textPaint.setAlpha(m96.c(fAlpha * f));
        int i2 = textPaint.bgColor;
        if (i2 != 0) {
            textPaint.bgColor = Color.argb(m96.c(Color.alpha(i2) * f), Color.red(textPaint.bgColor), Color.green(textPaint.bgColor), Color.blue(textPaint.bgColor));
        }
    }
}
