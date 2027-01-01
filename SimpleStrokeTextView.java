package com.newleaf.app.android.victor.view;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.Typeface;
import android.text.TextPaint;
import android.util.AttributeSet;
import android.view.View;
import defpackage.gb;
import defpackage.qe8;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0015\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Lcom/newleaf/app/android/victor/view/SimpleStrokeTextView;", "Landroid/view/View;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "", "text", "", "setText", "(Ljava/lang/String;)V", "common"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class SimpleStrokeTextView extends View {
    public String a;
    public final float b;
    public final int c;
    public final int d;
    public final float e;
    public final TextPaint f;
    public LinearGradient g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final PorterDuffXfermode f2394h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final RectF f2395i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SimpleStrokeTextView(@NotNull Context context, @Nullable AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        context.getClass();
        String str = "";
        this.a = "";
        TextPaint textPaint = new TextPaint(1);
        this.f = textPaint;
        this.f2394h = new PorterDuffXfermode(PorterDuff.Mode.CLEAR);
        this.f2395i = new RectF();
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, qe8.n, i2, 0);
        try {
            this.c = typedArrayObtainStyledAttributes.getColor(0, -16777216);
            float dimension = typedArrayObtainStyledAttributes.getDimension(1, 0.0f);
            this.b = dimension;
            int i3 = typedArrayObtainStyledAttributes.getInt(2, 0);
            int i4 = i3 != 1 ? i3 != 2 ? 0 : 2 : 1;
            String string = typedArrayObtainStyledAttributes.getString(3);
            if (string != null) {
                str = string;
            }
            this.a = str;
            this.d = typedArrayObtainStyledAttributes.getColor(4, -16777216);
            float dimension2 = typedArrayObtainStyledAttributes.getDimension(5, 0.0f);
            textPaint.setTypeface(Typeface.create(Typeface.DEFAULT, i4));
            textPaint.setTextSize(dimension2);
            this.e = dimension / 2.0f;
        } finally {
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    public static final LinearGradient a(SimpleStrokeTextView simpleStrokeTextView, String[] strArr) {
        TextPaint textPaint = simpleStrokeTextView.f;
        float fAbs = Math.abs(Math.abs(textPaint.getFontMetrics().bottom) - Math.abs(textPaint.getFontMetrics().top));
        ArrayList arrayList = new ArrayList(strArr.length);
        for (String str : strArr) {
            arrayList.add(Integer.valueOf(Color.parseColor(str)));
        }
        int[] iArrP0 = CollectionsKt.p0(arrayList);
        textPaint.measureText(simpleStrokeTextView.a);
        float measuredHeight = (simpleStrokeTextView.getMeasuredHeight() - fAbs) / 2.0f;
        return new LinearGradient(0.0f, measuredHeight, 0.0f, measuredHeight + fAbs, iArrP0, (float[]) null, Shader.TileMode.CLAMP);
    }

    public final void b(String[] strArr) {
        if (!isLaidOut() || isLayoutRequested()) {
            addOnLayoutChangeListener(new gb(3, this, strArr));
        } else {
            this.g = a(this, strArr);
            postInvalidate();
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        canvas.getClass();
        super.onDraw(canvas);
        float measuredWidth = getMeasuredWidth();
        float measuredHeight = getMeasuredHeight();
        RectF rectF = this.f2395i;
        rectF.set(0.0f, 0.0f, measuredWidth, measuredHeight);
        TextPaint textPaint = this.f;
        int iSaveLayer = canvas.saveLayer(rectF, textPaint);
        float fAbs = Math.abs(Math.abs(textPaint.getFontMetrics().bottom) - Math.abs(textPaint.getFontMetrics().top));
        textPaint.setStyle(Paint.Style.FILL_AND_STROKE);
        textPaint.setColor(this.c);
        textPaint.setStrokeWidth(this.b);
        textPaint.setShader(null);
        textPaint.setXfermode(null);
        String str = this.a;
        float measuredHeight2 = ((getMeasuredHeight() - fAbs) / 2.0f) + fAbs;
        float f = this.e;
        canvas.drawText(str, f, measuredHeight2, textPaint);
        textPaint.setShader(null);
        textPaint.setXfermode(this.f2394h);
        Paint.Style style = Paint.Style.FILL;
        textPaint.setStyle(style);
        canvas.drawText(this.a, f, ((getMeasuredHeight() - fAbs) / 2.0f) + fAbs, textPaint);
        canvas.restoreToCount(iSaveLayer);
        canvas.save();
        textPaint.setShader(null);
        textPaint.setXfermode(null);
        textPaint.setStyle(style);
        textPaint.setColor(this.d);
        LinearGradient linearGradient = this.g;
        if (linearGradient != null) {
            textPaint.setShader(linearGradient);
        }
        canvas.drawText(this.a, f, ((getMeasuredHeight() - fAbs) / 2.0f) + fAbs, textPaint);
        canvas.restore();
    }

    @Override // android.view.View
    public final void onMeasure(int i2, int i3) {
        String str = this.a;
        TextPaint textPaint = this.f;
        float fMeasureText = textPaint.measureText(str);
        float f = this.b;
        super.onMeasure(View.MeasureSpec.makeMeasureSpec((int) (fMeasureText + f), 1073741824), View.MeasureSpec.makeMeasureSpec((View.MeasureSpec.getMode(i3) == 1073741824 ? Integer.valueOf(View.MeasureSpec.getSize(i3)) : Float.valueOf(Math.abs(Math.abs(textPaint.getFontMetrics().bottom) - Math.abs(textPaint.getFontMetrics().top)) + f)).intValue(), 1073741824));
    }

    public final void setText(@NotNull String text) {
        text.getClass();
        this.a = text;
        requestLayout();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SimpleStrokeTextView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        context.getClass();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SimpleStrokeTextView(Context context) {
        this(context, null, 0, 6, null);
        context.getClass();
    }

    public /* synthetic */ SimpleStrokeTextView(Context context, AttributeSet attributeSet, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i3 & 2) != 0 ? null : attributeSet, (i3 & 4) != 0 ? 0 : i2);
    }
}
