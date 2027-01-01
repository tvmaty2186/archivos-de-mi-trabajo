package defpackage;

import android.graphics.LinearGradient;
import android.graphics.Shader;
import android.text.Layout;
import android.text.TextPaint;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class rb implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ TextView b;
    public final /* synthetic */ String c;
    public final /* synthetic */ int d;
    public final /* synthetic */ int[] e;

    public /* synthetic */ rb(AppCompatTextView appCompatTextView, String str, int i2, int[] iArr, int i3) {
        this.a = i3;
        this.b = appCompatTextView;
        this.c = str;
        this.d = i2;
        this.e = iArr;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Layout layout;
        Layout layout2;
        Layout layout3;
        Layout layout4;
        int i2 = this.a;
        int i3 = this.d;
        String str = this.c;
        TextView textView = this.b;
        switch (i2) {
            case 0:
                if (Intrinsics.b(textView.getText().toString(), str) && (layout = textView.getLayout()) != null && layout.getLineCount() != 0) {
                    float lineTop = layout.getLineTop(0);
                    float lineBottom = layout.getLineBottom(0);
                    float width = layout.getWidth();
                    if (width > 0.0f && lineBottom > lineTop) {
                        float f = width / 2.0f;
                        float f2 = (lineTop + lineBottom) / 2.0f;
                        double radians = Math.toRadians(i3 == 1 ? 180.0d : 166.65716604145584d);
                        float fSin = (float) Math.sin(radians);
                        float f3 = -((float) Math.cos(radians));
                        float fAbs = ((Math.abs(f3) * (lineBottom - lineTop)) + (Math.abs(fSin) * width)) / 2.0f;
                        float f4 = fSin * fAbs;
                        float f5 = f3 * fAbs;
                        textView.getPaint().setShader(new LinearGradient(f - f4, f2 - f5, f + f4, f2 + f5, this.e, i3 == 1 ? new float[]{0.0f, 0.8f} : new float[]{0.13098f, 0.93703f}, Shader.TileMode.CLAMP));
                        textView.getPaint().setAlpha(255);
                        textView.invalidate();
                        break;
                    }
                }
                break;
            case 1:
                if (Intrinsics.b(textView.getText().toString(), str) && (layout2 = textView.getLayout()) != null && layout2.getLineCount() != 0) {
                    float lineTop2 = layout2.getLineTop(0);
                    float lineBottom2 = layout2.getLineBottom(0);
                    float width2 = layout2.getWidth();
                    if (width2 > 0.0f && lineBottom2 > lineTop2) {
                        float f6 = width2 / 2.0f;
                        float f7 = (lineTop2 + lineBottom2) / 2.0f;
                        double radians2 = Math.toRadians(i3 == 1 ? 180.0d : 166.65716604145584d);
                        float fSin2 = (float) Math.sin(radians2);
                        float f8 = -((float) Math.cos(radians2));
                        float fAbs2 = ((Math.abs(f8) * (lineBottom2 - lineTop2)) + (Math.abs(fSin2) * width2)) / 2.0f;
                        float f9 = fSin2 * fAbs2;
                        float f10 = f8 * fAbs2;
                        textView.getPaint().setShader(new LinearGradient(f6 - f9, f7 - f10, f6 + f9, f7 + f10, this.e, i3 == 1 ? new float[]{0.0f, 0.8f} : new float[]{0.13098f, 0.93703f}, Shader.TileMode.CLAMP));
                        textView.getPaint().setAlpha(255);
                        textView.invalidate();
                        break;
                    }
                }
                break;
            case 2:
                if (Intrinsics.b(textView.getText().toString(), str) && (layout3 = textView.getLayout()) != null && layout3.getLineCount() != 0) {
                    float width3 = layout3.getWidth();
                    float lineTop3 = layout3.getLineTop(0);
                    float lineBottom3 = layout3.getLineBottom(0) - lineTop3;
                    if (width3 > 0.0f && lineBottom3 > 0.0f) {
                        double radians3 = Math.toRadians(i3 != 1 ? 161.28218860544132d : 180.0d);
                        float fSin3 = (float) Math.sin(radians3);
                        float f11 = -((float) Math.cos(radians3));
                        float fAbs3 = ((Math.abs(f11) * lineBottom3) + (Math.abs(fSin3) * width3)) / 2.0f;
                        float f12 = width3 / 2.0f;
                        float f13 = (lineBottom3 / 2.0f) + lineTop3;
                        TextPaint paint = textView.getPaint();
                        float f14 = fSin3 * fAbs3;
                        float f15 = f12 - f14;
                        float f16 = f11 * fAbs3;
                        float f17 = f13 - f16;
                        float f18 = f12 + f14;
                        float f19 = f13 + f16;
                        float[] fArr = new float[2];
                        if (i3 == 1) {
                            fArr[0] = 0.0f;
                            fArr[1] = 0.8f;
                        } else {
                            fArr[0] = 0.13098f;
                            fArr[1] = 0.93703f;
                        }
                        paint.setShader(new LinearGradient(f15, f17, f18, f19, this.e, fArr, Shader.TileMode.CLAMP));
                        textView.invalidate();
                        break;
                    }
                }
                break;
            default:
                if (Intrinsics.b(textView.getText().toString(), str) && (layout4 = textView.getLayout()) != null && layout4.getLineCount() != 0) {
                    float lineTop4 = layout4.getLineTop(0);
                    float lineBottom4 = layout4.getLineBottom(0);
                    float width4 = layout4.getWidth();
                    if (width4 > 0.0f && lineBottom4 > lineTop4) {
                        float f20 = width4 / 2.0f;
                        float f21 = (lineTop4 + lineBottom4) / 2.0f;
                        double radians4 = Math.toRadians(i3 == 1 ? 180.0d : 166.65716604145584d);
                        float fSin4 = (float) Math.sin(radians4);
                        float f22 = -((float) Math.cos(radians4));
                        float fAbs4 = ((Math.abs(f22) * (lineBottom4 - lineTop4)) + (Math.abs(fSin4) * width4)) / 2.0f;
                        float f23 = fSin4 * fAbs4;
                        float f24 = f22 * fAbs4;
                        textView.getPaint().setShader(new LinearGradient(f20 - f23, f21 - f24, f20 + f23, f21 + f24, this.e, i3 == 1 ? new float[]{0.0f, 0.8f} : new float[]{0.13098f, 0.93703f}, Shader.TileMode.CLAMP));
                        textView.getPaint().setAlpha(255);
                        textView.invalidate();
                        break;
                    }
                }
                break;
        }
    }
}
