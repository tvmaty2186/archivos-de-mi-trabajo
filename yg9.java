package defpackage;

import android.text.TextPaint;
import android.text.style.CharacterStyle;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class yg9 extends CharacterStyle implements al8 {
    public final float a;
    public final float b;
    public final float c;
    public final int d;

    public yg9(int i2, float f, float f2, float f3) {
        this.a = f;
        this.b = f2;
        this.c = f3;
        this.d = i2;
    }

    @Override // android.text.style.CharacterStyle
    public final void updateDrawState(TextPaint textPaint) {
        textPaint.getClass();
        textPaint.setShadowLayer(this.c, this.a, this.b, this.d);
    }
}
