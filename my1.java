package defpackage;

import android.content.res.AssetManager;
import android.text.TextPaint;
import android.text.style.MetricAffectingSpan;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class my1 extends MetricAffectingSpan implements al8 {
    public static final /* synthetic */ int f = 0;
    public final int a;
    public final int b;
    public final String c;
    public final String d;
    public final AssetManager e;

    public my1(int i2, int i3, String str, String str2, AssetManager assetManager) {
        assetManager.getClass();
        this.a = i2;
        this.b = i3;
        this.c = str;
        this.d = str2;
        this.e = assetManager;
    }

    @Override // android.text.style.CharacterStyle
    public final void updateDrawState(TextPaint textPaint) {
        textPaint.getClass();
        s57.d(textPaint, this.a, this.b, this.c, this.d, this.e);
    }

    @Override // android.text.style.MetricAffectingSpan
    public final void updateMeasureState(TextPaint textPaint) {
        textPaint.getClass();
        s57.d(textPaint, this.a, this.b, this.c, this.d, this.e);
    }
}
