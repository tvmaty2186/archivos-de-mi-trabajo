package com.newleaf.app.android.victor.view;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.util.AttributeSet;
import androidx.appcompat.widget.AppCompatTextView;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import defpackage.qe8;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0014\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0011\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\nH\u0002¢\u0006\u0004\b\r\u0010\fJ\u0015\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\u0006¢\u0006\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"Lcom/newleaf/app/android/victor/view/ObliqueLineTextView;", "Landroidx/appcompat/widget/AppCompatTextView;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "", "getLinePointByStyle", "()[F", "getDisplayTextTopAndBottom", TtmlNode.ATTR_TTS_COLOR, "", "setLineColor", "(I)V", "common"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class ObliqueLineTextView extends AppCompatTextView {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Paint f2375h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f2376i;
    public final int j;
    public final int k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ObliqueLineTextView(@NotNull Context context, @Nullable AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        context.getClass();
        Paint paint = new Paint(1);
        this.f2375h = paint;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, qe8.g);
        typedArrayObtainStyledAttributes.getClass();
        int dimension = (int) typedArrayObtainStyledAttributes.getDimension(4, 1.0f);
        this.f2376i = typedArrayObtainStyledAttributes.getInt(3, 1);
        this.j = (int) typedArrayObtainStyledAttributes.getDimension(0, 0.0f);
        this.k = (int) typedArrayObtainStyledAttributes.getDimension(1, 0.0f);
        paint.setColor(typedArrayObtainStyledAttributes.getColor(2, Color.parseColor("#ffffff")));
        paint.setStrokeWidth(dimension);
        paint.setStyle(Paint.Style.FILL);
        typedArrayObtainStyledAttributes.recycle();
    }

    private final float[] getDisplayTextTopAndBottom() {
        return new float[]{((getPaint().getFontMetrics().ascent + getPaint().getFontMetrics().descent) / 2.0f) + (getHeight() / 2), (getPaint().getFontMetrics().descent * 2.0f) + (getHeight() / 2)};
    }

    private final float[] getLinePointByStyle() {
        float[] displayTextTopAndBottom = getDisplayTextTopAndBottom();
        float f = displayTextTopAndBottom[0];
        float f2 = displayTextTopAndBottom[1];
        int i2 = this.k;
        int i3 = this.j;
        int i4 = this.f2376i;
        if (i4 == 0) {
            float f3 = (f + f2) / 2.0f;
            return new float[]{i3 + 0.0f, i2 + f3, getWidth() - i3, f3 + i2};
        }
        if (i4 == 1) {
            return new float[]{i3 + 0.0f, f2 - i2, getWidth() - i3, f + i2};
        }
        if (i4 != 2) {
            return null;
        }
        return new float[]{i3 + 0.0f, f + i2, getWidth() - i3, f2 - i2};
    }

    @Override // android.widget.TextView, android.view.View
    public final void onDraw(Canvas canvas) {
        canvas.getClass();
        super.onDraw(canvas);
        float[] linePointByStyle = getLinePointByStyle();
        if (linePointByStyle != null) {
            canvas.drawLines(linePointByStyle, this.f2375h);
        }
    }

    public final void setLineColor(int color) {
        this.f2375h.setColor(color);
        invalidate();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ObliqueLineTextView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        context.getClass();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ObliqueLineTextView(Context context) {
        this(context, null, 0, 6, null);
        context.getClass();
    }

    public /* synthetic */ ObliqueLineTextView(Context context, AttributeSet attributeSet, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i3 & 2) != 0 ? null : attributeSet, (i3 & 4) != 0 ? 0 : i2);
    }
}
