package defpackage;

import android.text.TextPaint;
import android.text.style.CharacterStyle;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class xg9 extends CharacterStyle {
    public final int a;
    public final float b;
    public final float c;
    public final float d;

    public xg9(int i2, float f, float f2, float f3) {
        this.a = i2;
        this.b = f;
        this.c = f2;
        this.d = f3;
    }

    @Override // android.text.style.CharacterStyle
    public final void updateDrawState(TextPaint textPaint) {
        textPaint.getClass();
        textPaint.setShadowLayer(this.d, this.b, this.c, this.a);
    }
}
