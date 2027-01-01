package com.newleaf.app.android.victor.view;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Typeface;
import android.text.TextPaint;
import android.util.AttributeSet;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import com.tapjoy.TJAdUnitConstants;
import defpackage.qe8;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0007\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u001d\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0019\u0010\u000b\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000f\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u0019\u0010\u0013\u001a\u00020\n2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0016\u001a\u00020\n2\u0006\u0010\u0015\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0016\u0010\u0010J\u0017\u0010\u0019\u001a\u00020\n2\u0006\u0010\u0018\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u0019\u0010\u001a¨\u0006\u001b"}, d2 = {"Lcom/newleaf/app/android/victor/view/StrokeTextView;", "Landroidx/appcompat/widget/AppCompatTextView;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "Landroid/graphics/Typeface;", "tf", "", "setTypeface", "(Landroid/graphics/Typeface;)V", "", "maxPixels", "setMaxWidth", "(I)V", "Landroid/view/ViewGroup$LayoutParams;", TJAdUnitConstants.String.BEACON_PARAMS, "setLayoutParams", "(Landroid/view/ViewGroup$LayoutParams;)V", "gravity", "setGravity", "", TJAdUnitConstants.String.SIZE, "setTextSize", "(F)V", "common"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class StrokeTextView extends AppCompatTextView {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final float f2396h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final TextView f2397i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StrokeTextView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        context.getClass();
        TextView textView = new TextView(context);
        this.f2397i = textView;
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, qe8.n, 0, 0);
        try {
            int color = typedArrayObtainStyledAttributes.getColor(0, -16777216);
            float dimension = typedArrayObtainStyledAttributes.getDimension(1, 0.0f);
            this.f2396h = dimension;
            typedArrayObtainStyledAttributes.recycle();
            textView.setTypeface(getTypeface());
            textView.setTextSize(0, getTextSize());
            textView.setTextColor(color);
            textView.setGravity(getGravity());
            TextPaint paint = textView.getPaint();
            paint.getClass();
            paint.setStrokeWidth(dimension);
            paint.setFakeBoldText(true);
            paint.setStyle(Paint.Style.FILL_AND_STROKE);
        } catch (Throwable th) {
            typedArrayObtainStyledAttributes.recycle();
            throw th;
        }
    }

    @Override // android.widget.TextView, android.view.View
    public final void onDraw(Canvas canvas) {
        canvas.getClass();
        if (this.f2396h > 0.0f) {
            this.f2397i.draw(canvas);
        }
        super.onDraw(canvas);
    }

    @Override // androidx.appcompat.widget.AppCompatTextView, android.widget.TextView, android.view.View
    public final void onLayout(boolean z, int i2, int i3, int i4, int i5) {
        super.onLayout(z, i2, i3, i4, i5);
        this.f2397i.layout(i2, i3, i4, i5);
    }

    @Override // androidx.appcompat.widget.AppCompatTextView, android.widget.TextView, android.view.View
    public final void onMeasure(int i2, int i3) {
        super.onMeasure(i2, i3);
        try {
            this.f2397i.measure(i2, i3);
        } catch (Exception unused) {
        }
    }

    @Override // androidx.appcompat.widget.AppCompatTextView, android.widget.TextView
    public final void onTextChanged(CharSequence charSequence, int i2, int i3, int i4) {
        super.onTextChanged(charSequence, i2, i3, i4);
        try {
            this.f2397i.setText(String.valueOf(charSequence));
            postInvalidate();
        } catch (Exception unused) {
        }
    }

    @Override // android.widget.TextView
    public void setGravity(int gravity) {
        super.setGravity(gravity);
        try {
            this.f2397i.setGravity(gravity);
        } catch (Exception unused) {
        }
    }

    @Override // android.view.View
    public void setLayoutParams(@Nullable ViewGroup.LayoutParams params) {
        super.setLayoutParams(params);
        try {
            this.f2397i.setLayoutParams(params);
        } catch (Exception unused) {
        }
    }

    @Override // android.widget.TextView
    public final void setLineSpacing(float f, float f2) {
        super.setLineSpacing(f, f2);
        try {
            this.f2397i.setLineSpacing(f, f2);
        } catch (Exception unused) {
        }
    }

    @Override // android.widget.TextView
    public void setMaxWidth(int maxPixels) {
        super.setMaxWidth(maxPixels);
        try {
            this.f2397i.setMaxWidth(maxPixels);
        } catch (Exception unused) {
        }
    }

    @Override // android.widget.TextView, android.view.View
    public final void setPadding(int i2, int i3, int i4, int i5) {
        super.setPadding(i2, i3, i4, i5);
        try {
            this.f2397i.setPadding(i2, i3, i4, i5);
        } catch (Exception unused) {
        }
    }

    @Override // androidx.appcompat.widget.AppCompatTextView, android.widget.TextView
    public final void setTextSize(int i2, float f) {
        super.setTextSize(i2, f);
        try {
            this.f2397i.setTextSize(i2, f);
        } catch (Exception unused) {
        }
    }

    @Override // androidx.appcompat.widget.AppCompatTextView, android.widget.TextView
    public final void setTypeface(Typeface typeface, int i2) {
        super.setTypeface(typeface, i2);
        try {
            this.f2397i.setTypeface(typeface, i2);
        } catch (Exception unused) {
        }
    }

    @Override // android.widget.TextView
    public void setTextSize(float size) {
        super.setTextSize(size);
        try {
            this.f2397i.setTextSize(size);
        } catch (Exception unused) {
        }
    }

    @Override // android.widget.TextView
    public void setTypeface(@Nullable Typeface tf) {
        super.setTypeface(tf);
        try {
            this.f2397i.setTypeface(tf);
        } catch (Exception unused) {
        }
    }
}
