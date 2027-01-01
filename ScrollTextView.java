package com.newleaf.app.android.victor.view;

import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Shader;
import android.util.AttributeSet;
import android.view.View;
import android.view.animation.DecelerateInterpolator;
import com.crazymaple.common.base.AppConfig;
import com.mbridge.msdk.MBridgeConstans;
import defpackage.lg;
import defpackage.re8;
import defpackage.z69;
import java.util.Collection;
import java.util.List;
import java.util.ListIterator;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0007\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u001d\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u0017\u0010\r\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\fR\u0014\u0010\u0011\u001a\u00020\u000e8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0012"}, d2 = {"Lcom/newleaf/app/android/victor/view/ScrollTextView;", "Landroid/view/View;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "Landroid/graphics/Paint;", "i", "Landroid/graphics/Paint;", "getPaint", "()Landroid/graphics/Paint;", "paint", "", "getTextBaseline", "()F", "textBaseline", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class ScrollTextView extends View {
    public static final /* synthetic */ int j = 0;
    public String a;
    public String b;
    public ValueAnimator c;
    public float d;
    public final long e;
    public final float f;
    public final int[] g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f2386h;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    public final Paint paint;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ScrollTextView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        Collection collectionL0;
        super(context, attributeSet);
        context.getClass();
        this.a = "";
        this.b = "";
        this.e = 200L;
        float fR = z69.r(20);
        this.f = fR;
        this.g = new int[]{Color.parseColor("#FF9350"), Color.parseColor("#FFF1D9")};
        Paint paint = new Paint(1);
        paint.setColor(-1);
        paint.setTextSize(fR);
        paint.setTextAlign(Paint.Align.LEFT);
        paint.setTypeface(AppConfig.INSTANCE.getMBoldTypeface());
        this.paint = paint;
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, re8.p);
            try {
                this.f2386h = typedArrayObtainStyledAttributes.getInt(1, 0);
                this.f = typedArrayObtainStyledAttributes.getDimension(3, z69.r(20));
                this.e = typedArrayObtainStyledAttributes.getInt(2, (int) 200);
                String string = typedArrayObtainStyledAttributes.getString(0);
                if (string != null && !StringsKt.V(string)) {
                    List<String> listSplit = new Regex(",").split(string, 0);
                    if (listSplit.isEmpty()) {
                        collectionL0 = EmptyList.INSTANCE;
                        break;
                    }
                    ListIterator<String> listIterator = listSplit.listIterator(listSplit.size());
                    while (true) {
                        if (listIterator.hasPrevious()) {
                            if (listIterator.previous().length() != 0) {
                                collectionL0 = CollectionsKt.l0(listSplit, listIterator.nextIndex() + 1);
                                break;
                            }
                        } else {
                            collectionL0 = EmptyList.INSTANCE;
                            break;
                        }
                    }
                    String[] strArr = (String[]) collectionL0.toArray(new String[0]);
                    int length = strArr.length;
                    this.g = new int[length];
                    for (int i2 = 0; i2 < length; i2++) {
                        this.g[i2] = Color.parseColor(strArr[i2]);
                    }
                }
                typedArrayObtainStyledAttributes.recycle();
            } catch (Throwable th) {
                typedArrayObtainStyledAttributes.recycle();
                throw th;
            }
        }
        this.paint.setTextSize(this.f);
    }

    public static void a(ScrollTextView scrollTextView, String str) {
        scrollTextView.getClass();
        str.getClass();
        if (str.equals(scrollTextView.b)) {
            return;
        }
        if (scrollTextView.b.length() == 0) {
            scrollTextView.a = str;
            scrollTextView.b = str;
            scrollTextView.invalidate();
            return;
        }
        scrollTextView.a = scrollTextView.b;
        scrollTextView.b = str;
        ValueAnimator valueAnimator = scrollTextView.c;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat.setDuration(scrollTextView.e);
        valueAnimatorOfFloat.setInterpolator(new DecelerateInterpolator());
        valueAnimatorOfFloat.addUpdateListener(new lg(scrollTextView, 16));
        valueAnimatorOfFloat.start();
        scrollTextView.c = valueAnimatorOfFloat;
    }

    private final float getTextBaseline() {
        Paint.FontMetrics fontMetrics = this.paint.getFontMetrics();
        return (getHeight() / 2.0f) - ((fontMetrics.ascent + fontMetrics.descent) / 2.0f);
    }

    @NotNull
    public final Paint getPaint() {
        return this.paint;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        Paint paint;
        char cCharValue;
        canvas.getClass();
        super.onDraw(canvas);
        float textBaseline = getTextBaseline();
        char[] charArray = this.a.toCharArray();
        charArray.getClass();
        char[] charArray2 = this.b.toCharArray();
        charArray2.getClass();
        int iMax = Math.max(charArray.length, charArray2.length);
        String strZ = StringsKt.Z(this.a, iMax, ' ');
        String strZ2 = StringsKt.Z(this.b, iMax, ' ');
        float fMeasureText = 0.0f;
        int i2 = 0;
        while (true) {
            paint = this.paint;
            if (i2 >= iMax) {
                break;
            }
            strZ2.getClass();
            Character chValueOf = null;
            Character chValueOf2 = (i2 < 0 || i2 >= strZ2.length()) ? null : Character.valueOf(strZ2.charAt(i2));
            if (chValueOf2 != null) {
                cCharValue = chValueOf2.charValue();
            } else {
                strZ.getClass();
                if (i2 >= 0 && i2 < strZ.length()) {
                    chValueOf = Character.valueOf(strZ.charAt(i2));
                }
                cCharValue = chValueOf != null ? chValueOf.charValue() : ' ';
            }
            fMeasureText += paint.measureText(String.valueOf(cCharValue));
            i2++;
        }
        float width = (getWidth() - fMeasureText) / 2.0f;
        for (int i3 = 0; i3 < iMax; i3++) {
            char cCharAt = strZ.charAt(i3);
            char cCharAt2 = strZ2.charAt(i3);
            float fMeasureText2 = paint.measureText(String.valueOf(cCharAt2));
            if (!Character.isDigit(cCharAt2) && !Character.isDigit(cCharAt)) {
                if (cCharAt2 != ' ') {
                    cCharAt = cCharAt2;
                }
                canvas.drawText(String.valueOf(cCharAt), width, textBaseline, paint);
            } else if (cCharAt != cCharAt2) {
                float textSize = paint.getTextSize() * this.d;
                if (this.f2386h == 0) {
                    canvas.drawText(String.valueOf(cCharAt), width, textBaseline - textSize, paint);
                    canvas.drawText(String.valueOf(cCharAt2), width, (paint.getTextSize() + textBaseline) - textSize, paint);
                } else {
                    canvas.drawText(String.valueOf(cCharAt), width, textBaseline + textSize, paint);
                    canvas.drawText(String.valueOf(cCharAt2), width, (textBaseline - paint.getTextSize()) + textSize, paint);
                }
            } else {
                canvas.drawText(String.valueOf(cCharAt2), width, textBaseline, paint);
            }
            width += fMeasureText2;
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i2, int i3) {
        super.onMeasure(i2, i3);
    }

    @Override // android.view.View
    public final void onSizeChanged(int i2, int i3, int i4, int i5) {
        super.onSizeChanged(i2, i3, i4, i5);
        this.paint.setShader(new LinearGradient(0.0f, 0.0f, 0.0f, getHeight(), this.g, (float[]) null, Shader.TileMode.CLAMP));
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ScrollTextView(Context context) {
        this(context, null, 2, 0 == true ? 1 : 0);
        context.getClass();
    }

    public /* synthetic */ ScrollTextView(Context context, AttributeSet attributeSet, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet);
    }
}
