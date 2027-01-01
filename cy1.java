package defpackage;

import android.graphics.Typeface;
import com.cicada.player.utils.ass.BorderedSpan;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public final class cy1 extends BorderedSpan {
    public final Typeface a;
    public final float b;
    public final boolean c;

    public cy1(BorderedSpan.BorderStyle borderStyle, Typeface typeface, float f, boolean z) {
        super(borderStyle);
        this.a = typeface;
        this.b = f;
        this.c = z;
    }

    @Override // com.cicada.player.utils.ass.BorderedSpan
    public final float calculateItalicOffset(float f) {
        return super.calculateItalicOffset(f) * this.b;
    }

    @Override // com.cicada.player.utils.ass.BorderedSpan
    public final Typeface createTypeface() {
        Typeface typeface = this.a;
        if (typeface != null) {
            return typeface;
        }
        Typeface typefaceCreateTypeface = super.createTypeface();
        typefaceCreateTypeface.getClass();
        return typefaceCreateTypeface;
    }

    @Override // com.cicada.player.utils.ass.BorderedSpan
    public final void drawBackground(BorderedSpan.DrawContext drawContext) {
        drawContext.getClass();
    }

    @Override // com.cicada.player.utils.ass.BorderedSpan
    public final void performDraw(BorderedSpan.DrawContext drawContext) {
        drawContext.getClass();
        float f = getBorderStyle().paddingHorizontal;
        if (this.c) {
            f *= 0.4f;
        }
        if (f <= 0.0f) {
            super.performDraw(drawContext);
            return;
        }
        float f2 = drawContext.x;
        drawContext.x = f + f2;
        try {
            super.performDraw(drawContext);
        } finally {
            drawContext.x = f2;
        }
    }
}
