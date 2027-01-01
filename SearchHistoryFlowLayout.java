package com.newleaf.app.android.victor.search.view;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.AppCompatImageView;
import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.R;
import defpackage.ji1;
import defpackage.re8;
import defpackage.u8b;
import defpackage.z69;
import defpackage.zo0;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u000b\u0018\u00002\u00020\u0001B\u0011\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005B\u001b\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0004\u0010\bB#\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u0004\u0010\u000bJ\u0015\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000f\u0010\u0010J\u0015\u0010\u0012\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\f¢\u0006\u0004\b\u0012\u0010\u0010R\"\u0010\u0018\u001a\u00020\f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0010¨\u0006\u0019"}, d2 = {"Lcom/newleaf/app/android/victor/search/view/SearchHistoryFlowLayout;", "Landroid/view/ViewGroup;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Landroid/util/AttributeSet;", "attrs", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "", "isExpand", "", "setIsExpand", "(Z)V", "isShow", "setExpandViewVisible", "e", "Z", "getExpand", "()Z", "setExpand", "expand", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class SearchHistoryFlowLayout extends ViewGroup {
    public final int a;
    public final int b;
    public final int c;
    public boolean d;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public boolean expand;
    public final AppCompatImageView f;
    public final int g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f2324h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SearchHistoryFlowLayout(@NotNull Context context, @Nullable AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        context.getClass();
        this.a = getPaddingBottom() + getPaddingTop();
        this.b = getPaddingEnd() + getPaddingStart();
        this.c = 2;
        int iA = z69.a(8.0f);
        this.g = iA;
        this.f2324h = z69.a(8.0f);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, re8.q);
        this.c = typedArrayObtainStyledAttributes.getInt(1, 2);
        this.expand = typedArrayObtainStyledAttributes.getBoolean(0, false);
        int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(3, iA);
        this.g = dimensionPixelSize;
        this.f2324h = typedArrayObtainStyledAttributes.getDimensionPixelSize(2, dimensionPixelSize);
        typedArrayObtainStyledAttributes.recycle();
        AppCompatImageView appCompatImageView = new AppCompatImageView(context);
        appCompatImageView.setLayoutParams(new ViewGroup.LayoutParams(-2, z69.a(30.0f)));
        appCompatImageView.setImageResource(R.drawable.icon_triangular_arrow_down);
        appCompatImageView.setRotation(!this.expand ? 0.0f : 180.0f);
        appCompatImageView.setOnClickListener(new zo0(9, this, appCompatImageView));
        this.f = appCompatImageView;
        appCompatImageView.setContentDescription(ji1.o(R.string.description_expand));
    }

    public final boolean getExpand() {
        return this.expand;
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0068 A[PHI: r19
      0x0068: PHI (r19v5 int) = (r19v4 int), (r19v7 int) binds: [B:19:0x0066, B:16:0x005f] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:57:0x0122 A[PHI: r16
      0x0122: PHI (r16v3 int) = (r16v2 int), (r16v5 int) binds: [B:56:0x0120, B:53:0x0119] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i2, int i3, int i4, int i5) {
        int i6;
        int i7;
        Context context = getContext();
        context.getClass();
        boolean zP = u8b.p(context);
        int i8 = this.g;
        int i9 = this.f2324h;
        int i10 = 1;
        int i11 = this.b;
        AppCompatImageView appCompatImageView = this.f;
        int i12 = this.c;
        if (zP) {
            int right = getRight() - getLeft();
            int measuredWidth = getMeasuredWidth() - getPaddingEnd();
            int paddingTop = getPaddingTop();
            int childCount = getChildCount() - 1;
            int i13 = i11;
            int i14 = 0;
            while (i14 < childCount) {
                View childAt = getChildAt(i14);
                if (childAt != null) {
                    int measuredWidth2 = childAt.getMeasuredWidth() + i9;
                    int measuredHeight = childAt.getMeasuredHeight() + i8;
                    if (this.expand || i10 != i12) {
                        i7 = i8;
                        if (i13 + measuredWidth2 > right) {
                            i10++;
                            if (this.expand && i10 > i12) {
                                childAt.layout(0, 0, 0, 0);
                                break;
                            } else {
                                measuredWidth = getMeasuredWidth() - getPaddingEnd();
                                paddingTop += measuredHeight;
                                i13 = i11;
                            }
                        }
                    } else {
                        i7 = i8;
                        if (i13 + measuredWidth2 + (this.d ? appCompatImageView.getMeasuredWidth() : 0) > right) {
                            i10++;
                            if (this.expand) {
                            }
                            measuredWidth = getMeasuredWidth() - getPaddingEnd();
                            paddingTop += measuredHeight;
                            i13 = i11;
                        }
                    }
                    childAt.layout(measuredWidth - childAt.getMeasuredWidth(), paddingTop, measuredWidth, childAt.getMeasuredHeight() + paddingTop);
                    measuredWidth -= measuredWidth2;
                    i13 += measuredWidth2;
                    if (i14 == getChildCount() - 2 && this.expand && i10 > i12 && appCompatImageView.getMeasuredWidth() + i13 > right) {
                        paddingTop += measuredHeight;
                        measuredWidth = getMeasuredWidth() - getPaddingEnd();
                    }
                } else {
                    i7 = i8;
                }
                i14++;
                i8 = i7;
            }
            if (this.d) {
                appCompatImageView.layout(measuredWidth - appCompatImageView.getMeasuredWidth(), paddingTop, measuredWidth, appCompatImageView.getMeasuredHeight() + paddingTop);
                return;
            } else {
                appCompatImageView.layout(0, 0, 0, 0);
                return;
            }
        }
        int right2 = getRight() - getLeft();
        int paddingStart = getPaddingStart();
        int paddingTop2 = getPaddingTop();
        int childCount2 = getChildCount() - 1;
        int i15 = 1;
        int i16 = i11;
        int i17 = paddingTop2;
        int paddingStart2 = paddingStart;
        int i18 = 0;
        while (i18 < childCount2) {
            View childAt2 = getChildAt(i18);
            if (childAt2 != null) {
                int measuredWidth3 = childAt2.getMeasuredWidth() + i9;
                int measuredHeight2 = childAt2.getMeasuredHeight() + i8;
                if (this.expand || i15 != i12) {
                    i6 = i9;
                    if (i16 + measuredWidth3 > right2) {
                        i15++;
                        if (this.expand && i15 > i12) {
                            childAt2.layout(0, 0, 0, 0);
                            break;
                        } else {
                            paddingStart2 = getPaddingStart();
                            i17 += measuredHeight2;
                            i16 = i11;
                        }
                    }
                } else {
                    i6 = i9;
                    if (i16 + measuredWidth3 + (this.d ? appCompatImageView.getMeasuredWidth() : 0) > right2) {
                        i15++;
                        if (this.expand) {
                        }
                        paddingStart2 = getPaddingStart();
                        i17 += measuredHeight2;
                        i16 = i11;
                    }
                }
                childAt2.layout(paddingStart2, i17, childAt2.getMeasuredWidth() + paddingStart2, childAt2.getMeasuredHeight() + i17);
                paddingStart2 += measuredWidth3;
                i16 += measuredWidth3;
                if (i18 == getChildCount() - 2 && this.expand && i15 > i12 && appCompatImageView.getMeasuredWidth() + i16 > right2) {
                    i17 += measuredHeight2;
                    paddingStart2 = getPaddingStart();
                }
            } else {
                i6 = i9;
            }
            i18++;
            i9 = i6;
        }
        if (this.d) {
            appCompatImageView.layout(paddingStart2, i17, appCompatImageView.getMeasuredWidth() + paddingStart2, appCompatImageView.getMeasuredHeight() + i17);
        } else {
            appCompatImageView.layout(0, 0, 0, 0);
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i2, int i3) {
        int i4;
        int size = View.MeasureSpec.getSize(i2);
        AppCompatImageView appCompatImageView = this.f;
        measureChild(appCompatImageView, i2, i3);
        int childCount = getChildCount() - 1;
        int i5 = this.b;
        int i6 = this.a;
        int i7 = 1;
        int i8 = i5;
        int measuredHeight = i6;
        int i9 = 0;
        while (true) {
            i4 = this.c;
            if (i9 >= childCount) {
                break;
            }
            View childAt = getChildAt(i9);
            if (childAt != null) {
                measureChild(childAt, i2, i3);
                int measuredWidth = childAt.getMeasuredWidth() + this.f2324h;
                int measuredHeight2 = childAt.getMeasuredHeight();
                int i10 = this.g;
                int i11 = measuredHeight2 + i10;
                if (measuredHeight == i6) {
                    measuredHeight += i11;
                }
                if (i8 + measuredWidth > size) {
                    i7++;
                    if (!this.expand && i7 > i4) {
                        break;
                    }
                    measuredHeight += i11;
                    i8 = i5;
                }
                i8 += measuredWidth;
                if (i9 == getChildCount() - 2 && this.expand && i7 > i4 && appCompatImageView.getMeasuredWidth() + i8 > size && appCompatImageView.getVisibility() == 0) {
                    measuredHeight += appCompatImageView.getMeasuredHeight() + i10;
                }
            }
            i9++;
        }
        this.d = i7 > i4;
        setMeasuredDimension(size, measuredHeight);
    }

    public final void setExpand(boolean z) {
        this.expand = z;
    }

    public final void setExpandViewVisible(boolean isShow) {
        this.f.setVisibility(isShow ? 0 : 8);
    }

    public final void setIsExpand(boolean isExpand) {
        this.expand = isExpand;
        this.f.setRotation(!isExpand ? 0.0f : 180.0f);
        requestLayout();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SearchHistoryFlowLayout(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        context.getClass();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SearchHistoryFlowLayout(Context context) {
        this(context, null);
        context.getClass();
    }
}
