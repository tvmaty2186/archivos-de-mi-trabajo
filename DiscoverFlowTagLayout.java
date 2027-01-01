package com.newleaf.app.android.victor.hall.discover.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.hall.bean.FilterTagInfo;
import defpackage.goa;
import defpackage.ji1;
import defpackage.re8;
import defpackage.u8b;
import defpackage.z69;
import defpackage.zo0;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0015\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\r\u0010\u000eJ)\u0010\u0013\u001a\u00020\f2\u001a\u0010\u0012\u001a\u0016\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u000fj\n\u0012\u0004\u0012\u00020\u0010\u0018\u0001`\u0011¢\u0006\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"Lcom/newleaf/app/android/victor/hall/discover/widget/DiscoverFlowTagLayout;", "Landroid/view/ViewGroup;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "", "isExpand", "", "setIsExpand", "(Z)V", "Ljava/util/ArrayList;", "Lcom/newleaf/app/android/victor/hall/bean/FilterTagInfo;", "Lkotlin/collections/ArrayList;", "list", "setTagList", "(Ljava/util/ArrayList;)V", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class DiscoverFlowTagLayout extends ViewGroup {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final /* synthetic */ int f2038i = 0;
    public ArrayList a;
    public final int b;
    public final int c;
    public final int d;
    public boolean e;
    public boolean f;
    public final int g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f2039h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DiscoverFlowTagLayout(@NotNull Context context, @Nullable AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        context.getClass();
        this.b = getPaddingBottom() + getPaddingTop();
        this.c = getPaddingEnd() + getPaddingStart();
        this.d = 4;
        int iA = z69.a(12.0f);
        this.g = iA;
        this.f2039h = z69.a(12.0f);
        TypedArray typedArrayObtainStyledAttributes = null;
        try {
            try {
                typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, re8.g, i2, 0);
                this.d = typedArrayObtainStyledAttributes.getInt(2, 4);
                this.f = typedArrayObtainStyledAttributes.getBoolean(0, false);
                int dimensionPixelOffset = typedArrayObtainStyledAttributes.getDimensionPixelOffset(3, iA);
                this.g = dimensionPixelOffset;
                this.f2039h = typedArrayObtainStyledAttributes.getDimensionPixelSize(1, dimensionPixelOffset);
                typedArrayObtainStyledAttributes.recycle();
            } catch (Exception e) {
                e.printStackTrace();
                if (typedArrayObtainStyledAttributes != null) {
                    typedArrayObtainStyledAttributes.recycle();
                }
            }
        } catch (Throwable th) {
            if (typedArrayObtainStyledAttributes != null) {
                typedArrayObtainStyledAttributes.recycle();
            }
            throw th;
        }
    }

    public static void a(TextView textView, boolean z) {
        textView.setTextColor(ji1.g(z ? R.color.color_ffffff_alpha_90 : R.color.color_ffffff_alpha_70));
        textView.setBackgroundResource(z ? R.drawable.bg_store_ffffff_alpha_90_corner4 : R.drawable.bg_ffffff_alpha_5_corner4);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i2, int i3, int i4, int i5) {
        Context context = getContext();
        context.getClass();
        boolean zP = u8b.p(context);
        int i6 = this.f2039h;
        int i7 = this.d;
        int i8 = this.g;
        int i9 = 1;
        int i10 = this.c;
        if (zP) {
            int right = getRight() - getLeft();
            int measuredWidth = getMeasuredWidth() - getPaddingEnd();
            int paddingTop = getPaddingTop();
            int childCount = getChildCount();
            int i11 = i10;
            for (int i12 = 0; i12 < childCount; i12++) {
                View childAt = getChildAt(i12);
                if (childAt != null) {
                    int measuredWidth2 = childAt.getMeasuredWidth();
                    int measuredHeight = childAt.getMeasuredHeight() + i8;
                    if (i11 + measuredWidth2 > right) {
                        i9++;
                        if (!this.f && i9 > i7) {
                            childAt.layout(0, 0, 0, 0);
                            return;
                        } else {
                            measuredWidth = getMeasuredWidth() - getPaddingEnd();
                            paddingTop += measuredHeight;
                            i11 = i10;
                        }
                    }
                    childAt.layout(measuredWidth - childAt.getMeasuredWidth(), paddingTop, measuredWidth, childAt.getMeasuredHeight() + paddingTop);
                    int i13 = measuredWidth2 + i6;
                    measuredWidth -= i13;
                    i11 += i13;
                }
            }
            return;
        }
        int right2 = getRight() - getLeft();
        int paddingStart = getPaddingStart();
        int paddingTop2 = getPaddingTop();
        int childCount2 = getChildCount();
        int i14 = i10;
        int i15 = paddingTop2;
        int i16 = 1;
        int paddingStart2 = paddingStart;
        for (int i17 = 0; i17 < childCount2; i17++) {
            View childAt2 = getChildAt(i17);
            if (childAt2 != null) {
                int measuredWidth3 = childAt2.getMeasuredWidth();
                int measuredHeight2 = childAt2.getMeasuredHeight() + i8;
                if (i14 + measuredWidth3 > right2) {
                    i16++;
                    if (!this.f && i16 > i7) {
                        childAt2.layout(0, 0, 0, 0);
                        return;
                    } else {
                        paddingStart2 = getPaddingStart();
                        i15 += measuredHeight2;
                        i14 = i10;
                    }
                }
                childAt2.layout(paddingStart2, i15, childAt2.getMeasuredWidth() + paddingStart2, childAt2.getMeasuredHeight() + i15);
                int i18 = measuredWidth3 + i6;
                paddingStart2 += i18;
                i14 += i18;
            }
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i2, int i3) {
        int i4;
        int size = View.MeasureSpec.getSize(i2);
        int childCount = getChildCount();
        int i5 = this.c;
        int i6 = this.b;
        int i7 = i5;
        int i8 = i6;
        int i9 = 0;
        int i10 = 1;
        while (true) {
            i4 = this.d;
            if (i9 >= childCount) {
                break;
            }
            View childAt = getChildAt(i9);
            if (childAt != null) {
                measureChild(childAt, i2, i3);
                int measuredWidth = childAt.getMeasuredWidth();
                int measuredHeight = childAt.getMeasuredHeight() + this.g;
                if (i8 == i6) {
                    i8 += measuredHeight;
                }
                if (i7 + measuredWidth > size) {
                    i10++;
                    if (!this.f && i10 > i4) {
                        break;
                    }
                    i8 += measuredHeight;
                    i7 = i5;
                }
                i7 += measuredWidth + this.f2039h;
            }
            i9++;
        }
        this.e = i10 > i4;
        setMeasuredDimension(size, i8);
    }

    public final void setIsExpand(boolean isExpand) {
        this.f = isExpand;
        requestLayout();
    }

    public final void setTagList(@Nullable ArrayList<FilterTagInfo> list) {
        TextView textView;
        try {
            removeAllViews();
            this.e = false;
            this.a = list;
            if (list != null) {
                int size = list.size();
                int i2 = 0;
                while (i2 < size) {
                    FilterTagInfo filterTagInfo = list.get(i2);
                    i2++;
                    FilterTagInfo filterTagInfo2 = filterTagInfo;
                    String text = filterTagInfo2.getText();
                    if (text != null && text.length() > 0) {
                        String text2 = filterTagInfo2.getText();
                        if (text2 == null) {
                            text2 = "";
                        }
                        try {
                            textView = new TextView(getContext());
                            textView.setText(text2);
                            textView.setTextSize(14.0f);
                            textView.setMaxLines(1);
                            textView.setGravity(16);
                            textView.setEllipsize(TextUtils.TruncateAt.END);
                            textView.setPadding(goa.e(12.0f), 0, goa.e(12.0f), 0);
                        } catch (Exception e) {
                            e.printStackTrace();
                            textView = null;
                        }
                        if (textView != null) {
                            textView.setTag(filterTagInfo2);
                            a(textView, filterTagInfo2.isSelect());
                            textView.setOnClickListener(new zo0(3, this, textView));
                            addView(textView, new ViewGroup.LayoutParams(-2, goa.e(36.0f)));
                        }
                    }
                }
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public DiscoverFlowTagLayout(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        context.getClass();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public DiscoverFlowTagLayout(Context context) {
        this(context, null, 0, 6, null);
        context.getClass();
    }

    public /* synthetic */ DiscoverFlowTagLayout(Context context, AttributeSet attributeSet, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i3 & 2) != 0 ? null : attributeSet, (i3 & 4) != 0 ? 0 : i2);
    }
}
