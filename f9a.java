package defpackage;

import com.facebook.react.views.text.TextTransform;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class f9a {
    public boolean a = true;
    public float b = Float.NaN;
    public float c = Float.NaN;
    public float d = Float.NaN;
    public float e = Float.NaN;
    public TextTransform f = TextTransform.UNSET;
    public float g = Float.NaN;

    public final int a() {
        float f = !Float.isNaN(this.b) ? this.b : 14.0f;
        return (int) (this.a ? Math.ceil(jr0.W(f, d())) : Math.ceil(jr0.U(f)));
    }

    public final float b() {
        if (Float.isNaN(this.d)) {
            return Float.NaN;
        }
        boolean z = this.a;
        float f = this.d;
        return (z ? jr0.W(f, d()) : jr0.U(f)) / a();
    }

    public final float c() {
        if (Float.isNaN(this.c)) {
            return Float.NaN;
        }
        boolean z = this.a;
        float f = this.c;
        float fW = z ? jr0.W(f, d()) : jr0.U(f);
        if (!Float.isNaN(this.e)) {
            float f2 = this.e;
            if (f2 > fW) {
                return f2;
            }
        }
        return fW;
    }

    public final float d() {
        if (Float.isNaN(this.g)) {
            return 0.0f;
        }
        return this.g;
    }

    public final void e(float f) {
        if (f == 0.0f || f >= 1.0f || Float.isNaN(f)) {
            this.g = f;
        } else {
            xi3.o("ReactNative", "maxFontSizeMultiplier must be NaN, 0, or >= 1");
            this.g = Float.NaN;
        }
    }

    public final String toString() {
        return zy9.c("\n        TextAttributes {\n          getAllowFontScaling(): " + this.a + "\n          getFontSize(): " + this.b + "\n          getEffectiveFontSize(): " + a() + "\n          getHeightOfTallestInlineViewOrImage(): " + this.e + "\n          getLetterSpacing(): " + this.d + "\n          getEffectiveLetterSpacing(): " + b() + "\n          getLineHeight(): " + this.c + "\n          getEffectiveLineHeight(): " + c() + "\n          getTextTransform(): " + this.f + "\n          getMaxFontSizeMultiplier(): " + this.g + "\n          getEffectiveMaxFontSizeMultiplier(): " + d() + "\n        }\n      ");
    }
}
