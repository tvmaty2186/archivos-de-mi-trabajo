package androidx.viewpager.widget;

import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.flexbox.FlexItem;
import defpackage.gcb;
import defpackage.j2b;
import defpackage.jj7;
import defpackage.kj7;
import java.lang.ref.WeakReference;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
@gcb
public class PagerTitleStrip extends ViewGroup {
    public static final int[] o = {R.attr.textAppearance, R.attr.textSize, R.attr.textColor, R.attr.gravity};
    public static final int[] p = {R.attr.textAllCaps};
    public ViewPager a;
    public final TextView b;
    public final TextView c;
    public final TextView d;
    public int e;
    public float f;
    public int g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f275h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f276i;
    public boolean j;
    public final jj7 k;
    public WeakReference l;
    public int m;
    public int n;

    public PagerTitleStrip(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        this.e = -1;
        this.f = -1.0f;
        this.k = new jj7(this);
        TextView textView = new TextView(context);
        this.b = textView;
        addView(textView);
        TextView textView2 = new TextView(context);
        this.c = textView2;
        addView(textView2);
        TextView textView3 = new TextView(context);
        this.d = textView3;
        addView(textView3);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, o);
        boolean z = false;
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(0, 0);
        if (resourceId != 0) {
            textView.setTextAppearance(resourceId);
            textView2.setTextAppearance(resourceId);
            textView3.setTextAppearance(resourceId);
        }
        int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(1, 0);
        if (dimensionPixelSize != 0) {
            float f = dimensionPixelSize;
            textView.setTextSize(0, f);
            textView2.setTextSize(0, f);
            textView3.setTextSize(0, f);
        }
        if (typedArrayObtainStyledAttributes.hasValue(2)) {
            int color = typedArrayObtainStyledAttributes.getColor(2, 0);
            textView.setTextColor(color);
            textView2.setTextColor(color);
            textView3.setTextColor(color);
        }
        this.f275h = typedArrayObtainStyledAttributes.getInteger(3, 80);
        typedArrayObtainStyledAttributes.recycle();
        this.n = textView2.getTextColors().getDefaultColor();
        setNonPrimaryAlpha(0.6f);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView.setEllipsize(truncateAt);
        textView2.setEllipsize(truncateAt);
        textView3.setEllipsize(truncateAt);
        if (resourceId != 0) {
            TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes(resourceId, p);
            z = typedArrayObtainStyledAttributes2.getBoolean(0, false);
            typedArrayObtainStyledAttributes2.recycle();
        }
        if (z) {
            setSingleLineAllCaps(textView);
            setSingleLineAllCaps(textView2);
            setSingleLineAllCaps(textView3);
        } else {
            textView.setSingleLine();
            textView2.setSingleLine();
            textView3.setSingleLine();
        }
        this.g = (int) (context.getResources().getDisplayMetrics().density * 16.0f);
    }

    private static void setSingleLineAllCaps(TextView textView) {
        Context context = textView.getContext();
        kj7 kj7Var = new kj7();
        kj7Var.a = context.getResources().getConfiguration().locale;
        textView.setTransformationMethod(kj7Var);
    }

    public final void a(PagerAdapter pagerAdapter, PagerAdapter pagerAdapter2) {
        jj7 jj7Var = this.k;
        if (pagerAdapter != null) {
            pagerAdapter.unregisterDataSetObserver(jj7Var);
            this.l = null;
        }
        if (pagerAdapter2 != null) {
            pagerAdapter2.registerDataSetObserver(jj7Var);
            this.l = new WeakReference(pagerAdapter2);
        }
        ViewPager viewPager = this.a;
        if (viewPager != null) {
            this.e = -1;
            this.f = -1.0f;
            b(viewPager.getCurrentItem(), pagerAdapter2);
            requestLayout();
        }
    }

    public final void b(int i2, PagerAdapter pagerAdapter) {
        int count = pagerAdapter != null ? pagerAdapter.getCount() : 0;
        this.f276i = true;
        CharSequence pageTitle = null;
        CharSequence pageTitle2 = (i2 < 1 || pagerAdapter == null) ? null : pagerAdapter.getPageTitle(i2 - 1);
        TextView textView = this.b;
        textView.setText(pageTitle2);
        CharSequence pageTitle3 = (pagerAdapter == null || i2 >= count) ? null : pagerAdapter.getPageTitle(i2);
        TextView textView2 = this.c;
        textView2.setText(pageTitle3);
        int i3 = i2 + 1;
        if (i3 < count && pagerAdapter != null) {
            pageTitle = pagerAdapter.getPageTitle(i3);
        }
        TextView textView3 = this.d;
        textView3.setText(pageTitle);
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(Math.max(0, (int) (((getWidth() - getPaddingLeft()) - getPaddingRight()) * 0.8f)), Integer.MIN_VALUE);
        int iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(Math.max(0, (getHeight() - getPaddingTop()) - getPaddingBottom()), Integer.MIN_VALUE);
        textView.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
        textView2.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
        textView3.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
        this.e = i2;
        if (!this.j) {
            c(i2, this.f, false);
        }
        this.f276i = false;
    }

    public void c(int i2, float f, boolean z) {
        int i3;
        int i4;
        int i5;
        int i6;
        if (i2 != this.e) {
            b(i2, this.a.getAdapter());
        } else if (!z && f == this.f) {
            return;
        }
        this.j = true;
        TextView textView = this.b;
        int measuredWidth = textView.getMeasuredWidth();
        TextView textView2 = this.c;
        int measuredWidth2 = textView2.getMeasuredWidth();
        TextView textView3 = this.d;
        int measuredWidth3 = textView3.getMeasuredWidth();
        int i7 = measuredWidth2 / 2;
        int width = getWidth();
        int height = getHeight();
        int paddingLeft = getPaddingLeft();
        int paddingRight = getPaddingRight();
        int paddingTop = getPaddingTop();
        int paddingBottom = getPaddingBottom();
        int i8 = paddingRight + i7;
        int i9 = (width - (paddingLeft + i7)) - i8;
        float f2 = f + 0.5f;
        if (f2 > 1.0f) {
            f2 -= 1.0f;
        }
        int i10 = ((width - i8) - ((int) (i9 * f2))) - i7;
        int i11 = measuredWidth2 + i10;
        int baseline = textView.getBaseline();
        int baseline2 = textView2.getBaseline();
        int baseline3 = textView3.getBaseline();
        int iMax = Math.max(Math.max(baseline, baseline2), baseline3);
        int i12 = iMax - baseline;
        int i13 = iMax - baseline2;
        int i14 = iMax - baseline3;
        int iMax2 = Math.max(Math.max(textView.getMeasuredHeight() + i12, textView2.getMeasuredHeight() + i13), textView3.getMeasuredHeight() + i14);
        int i15 = this.f275h & 112;
        if (i15 != 16) {
            if (i15 != 80) {
                i4 = i12 + paddingTop;
                i5 = paddingTop + i13;
                i6 = paddingTop + i14;
            } else {
                i3 = (height - paddingBottom) - iMax2;
            }
            textView2.layout(i10, i5, i11, textView2.getMeasuredHeight() + i5);
            int iMin = Math.min(paddingLeft, (i10 - this.g) - measuredWidth);
            textView.layout(iMin, i4, iMin + measuredWidth, textView.getMeasuredHeight() + i4);
            int iMax3 = Math.max((width - paddingRight) - measuredWidth3, i11 + this.g);
            textView3.layout(iMax3, i6, iMax3 + measuredWidth3, textView3.getMeasuredHeight() + i6);
            this.f = f;
            this.j = false;
        }
        i3 = (((height - paddingTop) - paddingBottom) - iMax2) / 2;
        i4 = i12 + i3;
        i5 = i3 + i13;
        i6 = i3 + i14;
        textView2.layout(i10, i5, i11, textView2.getMeasuredHeight() + i5);
        int iMin2 = Math.min(paddingLeft, (i10 - this.g) - measuredWidth);
        textView.layout(iMin2, i4, iMin2 + measuredWidth, textView.getMeasuredHeight() + i4);
        int iMax4 = Math.max((width - paddingRight) - measuredWidth3, i11 + this.g);
        textView3.layout(iMax4, i6, iMax4 + measuredWidth3, textView3.getMeasuredHeight() + i6);
        this.f = f;
        this.j = false;
    }

    public int getMinHeight() {
        Drawable background = getBackground();
        if (background != null) {
            return background.getIntrinsicHeight();
        }
        return 0;
    }

    public int getTextSpacing() {
        return this.g;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        ViewParent parent = getParent();
        if (!(parent instanceof ViewPager)) {
            j2b.h("PagerTitleStrip must be a direct child of a ViewPager.");
            return;
        }
        ViewPager viewPager = (ViewPager) parent;
        PagerAdapter adapter = viewPager.getAdapter();
        jj7 jj7Var = this.k;
        viewPager.setInternalPageChangeListener(jj7Var);
        viewPager.addOnAdapterChangeListener(jj7Var);
        this.a = viewPager;
        WeakReference weakReference = this.l;
        a(weakReference != null ? (PagerAdapter) weakReference.get() : null, adapter);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ViewPager viewPager = this.a;
        if (viewPager != null) {
            a(viewPager.getAdapter(), null);
            this.a.setInternalPageChangeListener(null);
            this.a.removeOnAdapterChangeListener(this.k);
            this.a = null;
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i2, int i3, int i4, int i5) {
        if (this.a != null) {
            float f = this.f;
            if (f < 0.0f) {
                f = 0.0f;
            }
            c(this.e, f, true);
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i2, int i3) {
        int iMax;
        if (View.MeasureSpec.getMode(i2) != 1073741824) {
            j2b.h("Must measure with an exact width");
            return;
        }
        int paddingBottom = getPaddingBottom() + getPaddingTop();
        int childMeasureSpec = ViewGroup.getChildMeasureSpec(i3, paddingBottom, -2);
        int size = View.MeasureSpec.getSize(i2);
        int childMeasureSpec2 = ViewGroup.getChildMeasureSpec(i2, (int) (size * 0.2f), -2);
        this.b.measure(childMeasureSpec2, childMeasureSpec);
        TextView textView = this.c;
        textView.measure(childMeasureSpec2, childMeasureSpec);
        this.d.measure(childMeasureSpec2, childMeasureSpec);
        if (View.MeasureSpec.getMode(i3) == 1073741824) {
            iMax = View.MeasureSpec.getSize(i3);
        } else {
            iMax = Math.max(getMinHeight(), textView.getMeasuredHeight() + paddingBottom);
        }
        setMeasuredDimension(size, View.resolveSizeAndState(iMax, i3, textView.getMeasuredState() << 16));
    }

    @Override // android.view.View, android.view.ViewParent
    public final void requestLayout() {
        if (this.f276i) {
            return;
        }
        super.requestLayout();
    }

    public void setGravity(int i2) {
        this.f275h = i2;
        requestLayout();
    }

    public void setNonPrimaryAlpha(float f) {
        int i2 = ((int) (f * 255.0f)) & 255;
        this.m = i2;
        int i3 = (i2 << 24) | (this.n & FlexItem.MAX_SIZE);
        this.b.setTextColor(i3);
        this.d.setTextColor(i3);
    }

    public void setTextColor(int i2) {
        this.n = i2;
        this.c.setTextColor(i2);
        int i3 = (this.m << 24) | (this.n & FlexItem.MAX_SIZE);
        this.b.setTextColor(i3);
        this.d.setTextColor(i3);
    }

    public void setTextSpacing(int i2) {
        this.g = i2;
        requestLayout();
    }
}
