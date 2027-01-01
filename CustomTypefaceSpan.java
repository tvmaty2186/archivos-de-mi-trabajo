package com.newleaf.app.android.victor.player.realPlayer;

import android.graphics.Typeface;
import android.text.TextPaint;
import android.text.style.TypefaceSpan;
import com.mbridge.msdk.MBridgeConstans;
import defpackage.hz1;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\n\u0018\u0000 \u00122\u00020\u0001:\u0001\u0013B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000e\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000e\u0010\fJ\u0017\u0010\u000f\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000f\u0010\fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0010R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0011¨\u0006\u0014"}, d2 = {"Lcom/newleaf/app/android/victor/player/realPlayer/CustomTypefaceSpan;", "Landroid/text/style/TypefaceSpan;", "Landroid/graphics/Typeface;", "customTypeface", "", "style", "<init>", "(Landroid/graphics/Typeface;I)V", "Landroid/text/TextPaint;", "paint", "", "applyCustomTypeface", "(Landroid/text/TextPaint;)V", "ds", "updateDrawState", "updateMeasureState", "Landroid/graphics/Typeface;", "I", "Companion", "hz1", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class CustomTypefaceSpan extends TypefaceSpan {

    @NotNull
    public static final hz1 Companion = new hz1();

    @NotNull
    private static final String TAG = "CustomTypefaceSpan";

    @NotNull
    private final Typeface customTypeface;
    private final int style;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CustomTypefaceSpan(@NotNull Typeface typeface, int i2) {
        super("");
        typeface.getClass();
        this.customTypeface = typeface;
        this.style = i2;
    }

    private final void applyCustomTypeface(TextPaint paint) {
        Typeface typefaceCreate = Typeface.create(this.customTypeface, this.style);
        int i2 = this.style & (~typefaceCreate.getStyle());
        if ((i2 & 1) != 0) {
            paint.setFakeBoldText(true);
        }
        if ((i2 & 2) != 0) {
            paint.setTextSkewX(-0.25f);
        }
        paint.setTypeface(typefaceCreate);
    }

    @Override // android.text.style.TypefaceSpan, android.text.style.CharacterStyle
    public void updateDrawState(@NotNull TextPaint ds) {
        ds.getClass();
        applyCustomTypeface(ds);
    }

    @Override // android.text.style.TypefaceSpan, android.text.style.MetricAffectingSpan
    public void updateMeasureState(@NotNull TextPaint paint) {
        paint.getClass();
        applyCustomTypeface(paint);
    }

    public /* synthetic */ CustomTypefaceSpan(Typeface typeface, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(typeface, (i3 & 2) != 0 ? 0 : i2);
    }
}
