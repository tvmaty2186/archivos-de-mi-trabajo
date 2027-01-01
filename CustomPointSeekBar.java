package com.newleaf.app.android.victor.view;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.util.AttributeSet;
import androidx.appcompat.widget.AppCompatSeekBar;
import com.applovin.sdk.AppLovinMediationProvider;
import com.mbridge.msdk.MBridgeConstans;
import defpackage.goa;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u001b\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007B#\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u0006\u0010\nJ\u0017\u0010\r\u001a\u00020\f2\b\b\u0002\u0010\u000b\u001a\u00020\b¢\u0006\u0004\b\r\u0010\u000eJ\u0015\u0010\u0010\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\b¢\u0006\u0004\b\u0010\u0010\u000eJ\u0015\u0010\u0013\u001a\u00020\f2\u0006\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0013\u0010\u0014J\u0015\u0010\u0016\u001a\u00020\f2\u0006\u0010\u0015\u001a\u00020\b¢\u0006\u0004\b\u0016\u0010\u000eJ\u0015\u0010\u0019\u001a\u00020\f2\u0006\u0010\u0018\u001a\u00020\u0017¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001c\u001a\u00020\f2\u0006\u0010\u001b\u001a\u00020\bH\u0016¢\u0006\u0004\b\u001c\u0010\u000eJ\u001b\u0010\u001f\u001a\u00020\f2\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00110\u001d¢\u0006\u0004\b\u001f\u0010 ¨\u0006!"}, d2 = {"Lcom/newleaf/app/android/victor/view/CustomPointSeekBar;", "Landroidx/appcompat/widget/AppCompatSeekBar;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "padding", "", "setPointParam", "(I)V", "mPointWidth", "setPointWidth", "", "radio", "setPointRadio", "(F)V", "mPointColor", "setPointColor", "", "isShowTopOfThumb", "setShowTopOfThumb", "(Z)V", AppLovinMediationProvider.MAX, "setMax", "", "points", "setPoints", "(Ljava/util/List;)V", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class CustomPointSeekBar extends AppCompatSeekBar {
    public final Paint b;
    public int c;
    public int d;
    public float e;
    public final ArrayList f;
    public List g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f2352h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f2353i;
    public int j;
    public Rect k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CustomPointSeekBar(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        context.getClass();
        this.c = goa.e(2.0f);
        this.d = -1;
        this.f = new ArrayList();
        Paint paint = new Paint();
        this.b = paint;
        paint.setColor(this.d);
        Paint paint2 = this.b;
        if (paint2 != null) {
            paint2.setAntiAlias(true);
        }
        setSplitTrack(false);
    }

    public final void a(List list) {
        ArrayList arrayList = this.f;
        arrayList.clear();
        int width = (getWidth() - getPaddingLeft()) - getPaddingRight();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            float fFloatValue = ((Number) it.next()).floatValue() / getMax();
            if (fFloatValue < 0.0f) {
                fFloatValue = 0.0f;
            }
            if (fFloatValue > 1.0f) {
                fFloatValue = 1.0f;
            }
            arrayList.add(Integer.valueOf((int) (fFloatValue * width)));
        }
        requestLayout();
    }

    /* JADX WARN: Code duplicated, block: B:30:0x006e  */
    /* JADX WARN: Code duplicated, block: B:31:0x0070 A[Catch: all -> 0x003e, TryCatch #0 {all -> 0x003e, blocks: (B:3:0x0001, B:5:0x000d, B:8:0x0017, B:10:0x002b, B:12:0x0039, B:16:0x0042, B:18:0x004a, B:20:0x004e, B:22:0x0058, B:25:0x005e, B:27:0x0068, B:31:0x0070, B:33:0x0074), top: B:41:0x0001 }] */
    /* JADX WARN: Code duplicated, block: B:33:0x0074 A[Catch: all -> 0x003e, TRY_LEAVE, TryCatch #0 {all -> 0x003e, blocks: (B:3:0x0001, B:5:0x000d, B:8:0x0017, B:10:0x002b, B:12:0x0039, B:16:0x0042, B:18:0x004a, B:20:0x004e, B:22:0x0058, B:25:0x005e, B:27:0x0068, B:31:0x0070, B:33:0x0074), top: B:41:0x0001 }] */
    @Override // androidx.appcompat.widget.AppCompatSeekBar, android.widget.AbsSeekBar, android.widget.ProgressBar, android.view.View
    public final synchronized void onDraw(Canvas canvas) {
        Paint paint;
        Canvas canvas2;
        try {
            canvas.getClass();
            super.onDraw(canvas);
            if (getWidth() > 0 && this.f.size() > 0) {
                this.k = getThumb().getBounds();
                int size = this.f.size();
                int i2 = 0;
                while (i2 < size) {
                    int paddingLeft = getPaddingLeft();
                    Integer num = (Integer) CollectionsKt.R(i2, this.f);
                    int iIntValue = paddingLeft + (num != null ? num.intValue() : 0);
                    int i3 = this.c + iIntValue;
                    if (this.f2352h || this.k == null) {
                        paint = this.b;
                        if (paint != null) {
                            float f = this.j;
                            float f2 = this.e;
                            canvas2 = canvas;
                            canvas2.drawRoundRect(iIntValue, this.f2353i, i3, f, f2, f2, paint);
                        } else {
                            canvas2 = canvas;
                        }
                    } else {
                        int paddingLeft2 = iIntValue - getPaddingLeft();
                        Rect rect = this.k;
                        if (paddingLeft2 > (rect != null ? rect.left : 0)) {
                            int paddingLeft3 = i3 - getPaddingLeft();
                            Rect rect2 = this.k;
                            if (paddingLeft3 < (rect2 != null ? rect2.right : 0)) {
                                canvas2 = canvas;
                            } else {
                                paint = this.b;
                                if (paint != null) {
                                    float f3 = this.j;
                                    float f4 = this.e;
                                    canvas2 = canvas;
                                    canvas2.drawRoundRect(iIntValue, this.f2353i, i3, f3, f4, f4, paint);
                                } else {
                                    canvas2 = canvas;
                                }
                            }
                        } else {
                            paint = this.b;
                            if (paint != null) {
                                float f5 = this.j;
                                float f6 = this.e;
                                canvas2 = canvas;
                                canvas2.drawRoundRect(iIntValue, this.f2353i, i3, f5, f6, f6, paint);
                            } else {
                                canvas2 = canvas;
                            }
                        }
                    }
                    i2++;
                    canvas = canvas2;
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // android.widget.AbsSeekBar, android.widget.ProgressBar, android.view.View
    public final void onSizeChanged(int i2, int i3, int i4, int i5) {
        super.onSizeChanged(i2, i3, i4, i5);
        setPointParam(0);
    }

    @Override // android.widget.AbsSeekBar, android.widget.ProgressBar
    public void setMax(int max) {
        super.setMax(max);
        List list = this.g;
        if (list != null) {
            a(list);
        }
    }

    public final void setPointColor(int mPointColor) {
        this.d = mPointColor;
        Paint paint = this.b;
        if (paint != null) {
            if (paint != null) {
                paint.setColor(mPointColor);
            }
            requestLayout();
        }
    }

    public final void setPointParam(int padding) {
        int paddingTop = ((getPaddingTop() + ((((getHeight() - getPaddingTop()) - getPaddingBottom()) / 2) - (getProgressDrawable().getMinimumHeight() / 2))) - 1) + padding;
        this.f2353i = paddingTop;
        this.j = (getProgressDrawable().getMinimumHeight() + paddingTop) - (padding * 2);
        List list = this.g;
        if (list != null) {
            a(list);
        }
    }

    public final void setPointRadio(float radio) {
        this.e = radio;
        requestLayout();
    }

    public final void setPointWidth(int mPointWidth) {
        this.c = mPointWidth;
        requestLayout();
    }

    public final void setPoints(@NotNull List<Float> points) {
        points.getClass();
        this.g = points;
        a(points);
    }

    public final void setShowTopOfThumb(boolean isShowTopOfThumb) {
        this.f2352h = isShowTopOfThumb;
        requestLayout();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CustomPointSeekBar(@NotNull Context context, @Nullable AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        context.getClass();
        this.c = goa.e(2.0f);
        this.d = -1;
        this.f = new ArrayList();
        Paint paint = new Paint();
        this.b = paint;
        paint.setColor(this.d);
        Paint paint2 = this.b;
        if (paint2 != null) {
            paint2.setAntiAlias(true);
        }
        setSplitTrack(false);
    }
}
