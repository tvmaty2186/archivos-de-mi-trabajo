package com.newleaf.app.android.victor.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import androidx.appcompat.widget.AppCompatEditText;
import com.mbridge.msdk.MBridgeConstans;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lcom/newleaf/app/android/victor/view/ScrollEdittext;", "Landroidx/appcompat/widget/AppCompatEditText;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class ScrollEdittext extends AppCompatEditText {
    public int g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f2384h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f2385i;
    public int j;
    public int k;
    public float l;
    public float m;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ScrollEdittext(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        context.getClass();
    }

    @Override // android.widget.TextView, android.view.View
    public final void onMeasure(int i2, int i3) {
        super.onMeasure(i2, i3);
        this.f2385i = getLayout().getHeight();
        this.g = getTotalPaddingTop();
        this.f2384h = getTotalPaddingBottom();
        this.j = ((this.f2385i + this.g) + this.f2384h) - getHeight();
    }

    @Override // android.widget.TextView, android.view.View
    public final void onScrollChanged(int i2, int i3, int i4, int i5) {
        super.onScrollChanged(i2, i3, i4, i5);
        this.k = i3;
    }

    @Override // android.widget.TextView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        motionEvent.getClass();
        boolean zOnTouchEvent = super.onTouchEvent(motionEvent);
        int action = motionEvent.getAction();
        if (action == 0) {
            this.l = motionEvent.getY();
            getParent().requestDisallowInterceptTouchEvent(true);
            return zOnTouchEvent;
        }
        if (action != 2) {
            return zOnTouchEvent;
        }
        float y = motionEvent.getY();
        this.m = y;
        float f = y - this.l;
        if (f > 0.0f) {
            int i2 = this.k;
            if (i2 == 0) {
                getParent().requestDisallowInterceptTouchEvent(false);
            } else if (i2 > 0) {
                getParent().requestDisallowInterceptTouchEvent(true);
            }
        } else if (f < 0.0f) {
            int i3 = this.k;
            int i4 = this.j;
            if (i3 == i4) {
                getParent().requestDisallowInterceptTouchEvent(false);
            } else if (i3 < i4) {
                getParent().requestDisallowInterceptTouchEvent(true);
            }
        }
        this.l = this.m;
        return zOnTouchEvent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ScrollEdittext(@NotNull Context context, @Nullable AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        context.getClass();
    }
}
