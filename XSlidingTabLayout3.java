package com.newleaf.app.android.victor.view;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.drawable.GradientDrawable;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import android.widget.HorizontalScrollView;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewpager2.widget.ViewPager2;
import com.aliyun.sls.android.network_diagnosis.INetworkDiagnosis;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.newleaf.app.android.victor.view.XSlidingTabLayout3;
import defpackage.af7;
import defpackage.bj0;
import defpackage.cx8;
import defpackage.goa;
import defpackage.iq4;
import defpackage.ji1;
import defpackage.jr0;
import defpackage.nu4;
import defpackage.pe;
import defpackage.qe8;
import defpackage.s2b;
import defpackage.vw7;
import defpackage.w34;
import defpackage.wf4;
import defpackage.x94;
import defpackage.y02;
import java.util.ArrayList;
import java.util.Locale;
import java.util.Set;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0012\n\u0002\u0010\u0007\n\u0002\bI\u0018\u00002\u00020\u0001:\u0001rB'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\r\u0010\u000eJ\r\u0010\u000f\u001a\u00020\u0006¢\u0006\u0004\b\u000f\u0010\u0010J\r\u0010\u0011\u001a\u00020\u0006¢\u0006\u0004\b\u0011\u0010\u0010J\u0015\u0010\u0013\u001a\u00020\f2\u0006\u0010\u0012\u001a\u00020\u0006¢\u0006\u0004\b\u0013\u0010\u0014J\u0015\u0010\u0016\u001a\u00020\f2\u0006\u0010\u0015\u001a\u00020\u0006¢\u0006\u0004\b\u0016\u0010\u0014J\u0015\u0010\u0019\u001a\u00020\f2\u0006\u0010\u0018\u001a\u00020\u0017¢\u0006\u0004\b\u0019\u0010\u001aJ\u0015\u0010\u001c\u001a\u00020\f2\u0006\u0010\u001b\u001a\u00020\u0006¢\u0006\u0004\b\u001c\u0010\u0014J\u0015\u0010\u001e\u001a\u00020\f2\u0006\u0010\u001d\u001a\u00020\u0017¢\u0006\u0004\b\u001e\u0010\u001aJ\u0015\u0010 \u001a\u00020\f2\u0006\u0010\u001f\u001a\u00020\u0017¢\u0006\u0004\b \u0010\u001aR\"\u0010%\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010\u0010\"\u0004\b$\u0010\u0014R\"\u0010)\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b&\u0010\"\u001a\u0004\b'\u0010\u0010\"\u0004\b(\u0010\u0014R$\u00100\u001a\u00020*2\u0006\u0010+\u001a\u00020*8\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b,\u0010-\u001a\u0004\b.\u0010/R$\u00103\u001a\u00020*2\u0006\u0010+\u001a\u00020*8\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b1\u0010-\u001a\u0004\b2\u0010/R$\u00106\u001a\u00020*2\u0006\u0010+\u001a\u00020*8\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b4\u0010-\u001a\u0004\b5\u0010/R$\u00109\u001a\u00020*2\u0006\u0010+\u001a\u00020*8\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b7\u0010-\u001a\u0004\b8\u0010/R$\u0010:\u001a\u00020\u00062\u0006\u0010:\u001a\u00020\u00068F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b;\u0010\u0010\"\u0004\b<\u0010\u0014R$\u0010=\u001a\u00020\u00062\u0006\u0010=\u001a\u00020\u00068F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b>\u0010\u0010\"\u0004\b?\u0010\u0014R$\u0010@\u001a\u00020*2\u0006\u0010@\u001a\u00020*8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\bA\u0010/\"\u0004\bB\u0010CR$\u0010E\u001a\u00020\u00172\u0006\u0010D\u001a\u00020\u00178F@FX\u0086\u000e¢\u0006\f\u001a\u0004\bE\u0010F\"\u0004\bG\u0010\u001aR$\u0010H\u001a\u00020*2\u0006\u0010H\u001a\u00020*8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\bI\u0010/\"\u0004\bJ\u0010CR$\u0010K\u001a\u00020*2\u0006\u0010K\u001a\u00020*8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\bL\u0010/\"\u0004\bM\u0010CR$\u0010N\u001a\u00020*2\u0006\u0010N\u001a\u00020*8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\bO\u0010/\"\u0004\bP\u0010CR$\u0010Q\u001a\u00020*2\u0006\u0010Q\u001a\u00020*8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\bR\u0010/\"\u0004\bS\u0010CR$\u0010T\u001a\u00020\u00062\u0006\u0010T\u001a\u00020\u00068F@FX\u0086\u000e¢\u0006\f\u001a\u0004\bU\u0010\u0010\"\u0004\bV\u0010\u0014R$\u0010W\u001a\u00020*2\u0006\u0010W\u001a\u00020*8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\bX\u0010/\"\u0004\bY\u0010CR$\u0010Z\u001a\u00020\u00062\u0006\u0010Z\u001a\u00020\u00068F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b[\u0010\u0010\"\u0004\b\\\u0010\u0014R$\u0010]\u001a\u00020*2\u0006\u0010]\u001a\u00020*8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b^\u0010/\"\u0004\b_\u0010CR$\u0010`\u001a\u00020*2\u0006\u0010`\u001a\u00020*8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\ba\u0010/\"\u0004\bb\u0010CR$\u0010c\u001a\u00020*2\u0006\u0010c\u001a\u00020*8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\bd\u0010/\"\u0004\be\u0010CR$\u0010f\u001a\u00020\u00062\u0006\u0010f\u001a\u00020\u00068F@FX\u0086\u000e¢\u0006\f\u001a\u0004\bg\u0010\u0010\"\u0004\bh\u0010\u0014R$\u0010i\u001a\u00020\u00062\u0006\u0010i\u001a\u00020\u00068F@FX\u0086\u000e¢\u0006\f\u001a\u0004\bj\u0010\u0010\"\u0004\bk\u0010\u0014R$\u0010l\u001a\u00020\u00062\u0006\u0010l\u001a\u00020\u00068F@FX\u0086\u000e¢\u0006\f\u001a\u0004\bm\u0010\u0010\"\u0004\bn\u0010\u0014R$\u0010p\u001a\u00020\u00172\u0006\u0010o\u001a\u00020\u00178F@FX\u0086\u000e¢\u0006\f\u001a\u0004\bp\u0010F\"\u0004\bq\u0010\u001a¨\u0006s"}, d2 = {"Lcom/newleaf/app/android/victor/view/XSlidingTabLayout3;", "Landroid/widget/HorizontalScrollView;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Laf7;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "", "setOnTabSelectListener", "(Laf7;)V", "getItemSize", "()I", "getCurrentPosition", "indicatorColor", "setIndicatorColor", "(I)V", "indicatorGravity", "setIndicatorGravity", "", "indicatorWidthEqualTitle", "setIndicatorWidthEqualTitle", "(Z)V", "underlineGravity", "setUnderlineGravity", "snapOnTabClick", "setSnapOnTabClick", "canclick", "setTabCanclick", "u", "I", "getMIndicatorStartColor", "setMIndicatorStartColor", "mIndicatorStartColor", "v", "getMIndicatorEndColor", "setMIndicatorEndColor", "mIndicatorEndColor", "", "value", INetworkDiagnosis.DNS_TYPE_IPv4, "F", "getIndicatorMarginLeft", "()F", "indicatorMarginLeft", "B", "getIndicatorMarginTop", "indicatorMarginTop", "C", "getIndicatorMarginRight", "indicatorMarginRight", "D", "getIndicatorMarginBottom", "indicatorMarginBottom", "currentTab", "getCurrentTab", "setCurrentTab", "indicatorStyle", "getIndicatorStyle", "setIndicatorStyle", "tabPadding", "getTabPadding", "setTabPadding", "(F)V", "tabSpaceEqual", "isTabSpaceEqual", "()Z", "setTabSpaceEqual", "tabWidth", "getTabWidth", "setTabWidth", "indicatorHeight", "getIndicatorHeight", "setIndicatorHeight", "indicatorWidth", "getIndicatorWidth", "setIndicatorWidth", "indicatorCornerRadius", "getIndicatorCornerRadius", "setIndicatorCornerRadius", "underlineColor", "getUnderlineColor", "setUnderlineColor", "underlineHeight", "getUnderlineHeight", "setUnderlineHeight", "dividerColor", "getDividerColor", "setDividerColor", "dividerWidth", "getDividerWidth", "setDividerWidth", "dividerPadding", "getDividerPadding", "setDividerPadding", "textsize", "getTextsize", "setTextsize", "textSelectColor", "getTextSelectColor", "setTextSelectColor", "textUnselectColor", "getTextUnselectColor", "setTextUnselectColor", "textBold", "getTextBold", "setTextBold", "textAllCaps", "isTextAllCaps", "setTextAllCaps", "lwb", "common"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class XSlidingTabLayout3 extends HorizontalScrollView {
    public static final /* synthetic */ int d0 = 0;

    /* JADX INFO: renamed from: A, reason: from kotlin metadata */
    public final float indicatorMarginLeft;

    /* JADX INFO: renamed from: B, reason: from kotlin metadata */
    public final float indicatorMarginTop;

    /* JADX INFO: renamed from: C, reason: from kotlin metadata */
    public final float indicatorMarginRight;

    /* JADX INFO: renamed from: D, reason: from kotlin metadata */
    public final float indicatorMarginBottom;
    public int E;
    public boolean F;
    public int G;
    public float H;
    public int I;
    public int J;
    public float K;
    public float L;
    public float M;
    public final float N;
    public int O;
    public int P;
    public int Q;
    public final boolean R;
    public boolean S;
    public boolean T;
    public final boolean U;
    public boolean V;
    public af7 W;
    public final Context a;
    public final Paint a0;
    public ViewPager2 b;
    public float b0;
    public final ArrayList c;
    public final bj0 c0;
    public final LinearLayout d;
    public int e;
    public int f;
    public float g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f2407h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Rect f2408i;
    public final Rect j;
    public final GradientDrawable k;
    public final Paint l;
    public final Paint m;
    public final Paint n;
    public final Path o;
    public int p;
    public float q;
    public boolean r;
    public float s;
    public int t;

    /* JADX INFO: renamed from: u, reason: from kotlin metadata */
    public int mIndicatorStartColor;

    /* JADX INFO: renamed from: v, reason: from kotlin metadata */
    public int mIndicatorEndColor;
    public final int[] w;
    public float x;
    public float y;
    public float z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public XSlidingTabLayout3(@NotNull Context context, @Nullable AttributeSet attributeSet, int i2) {
        float f;
        super(context, attributeSet, i2);
        context.getClass();
        this.c = new ArrayList();
        this.f2408i = new Rect();
        this.j = new Rect();
        this.k = new GradientDrawable();
        this.l = new Paint(1);
        this.m = new Paint(1);
        this.n = new Paint(1);
        this.o = new Path();
        this.w = new int[2];
        this.V = true;
        Paint paint = new Paint(1);
        this.a0 = paint;
        new SparseArray();
        setFillViewport(true);
        setWillNotDraw(false);
        setClipChildren(false);
        setClipToPadding(false);
        this.a = context;
        LinearLayout linearLayout = new LinearLayout(context);
        this.d = linearLayout;
        addView(linearLayout, -2, -1);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, qe8.f);
        typedArrayObtainStyledAttributes.getClass();
        int i3 = typedArrayObtainStyledAttributes.getInt(14, -1);
        this.p = i3;
        this.t = typedArrayObtainStyledAttributes.getColor(3, Color.parseColor(i3 == 2 ? "#4B6A87" : "#ffffff"));
        this.mIndicatorStartColor = typedArrayObtainStyledAttributes.getColor(13, Color.parseColor(this.p == 2 ? "#4B6A87" : "#ffffff"));
        this.mIndicatorEndColor = typedArrayObtainStyledAttributes.getColor(5, Color.parseColor(this.p != 2 ? "#ffffff" : "#4B6A87"));
        this.U = typedArrayObtainStyledAttributes.getBoolean(6, false);
        int i4 = this.p;
        if (i4 == 1) {
            f = 4.0f;
        } else {
            f = i4 != 2 ? 2 : -1;
        }
        this.x = typedArrayObtainStyledAttributes.getDimension(8, b(f));
        this.y = typedArrayObtainStyledAttributes.getDimension(15, b(this.p == 1 ? 10.0f : -1.0f));
        this.z = typedArrayObtainStyledAttributes.getDimension(4, b(this.p == 2 ? -1.0f : 0.0f));
        this.indicatorMarginLeft = typedArrayObtainStyledAttributes.getDimension(10, b(0.0f));
        this.indicatorMarginTop = typedArrayObtainStyledAttributes.getDimension(12, b(0.0f));
        this.indicatorMarginRight = typedArrayObtainStyledAttributes.getDimension(11, b(0.0f));
        this.indicatorMarginBottom = typedArrayObtainStyledAttributes.getDimension(9, b(0.0f));
        int i5 = 7;
        this.E = typedArrayObtainStyledAttributes.getInt(7, 80);
        this.F = typedArrayObtainStyledAttributes.getBoolean(16, false);
        this.G = typedArrayObtainStyledAttributes.getColor(34, Color.parseColor("#ffffff"));
        this.H = typedArrayObtainStyledAttributes.getDimension(36, b(0.0f));
        this.I = typedArrayObtainStyledAttributes.getInt(35, 80);
        this.J = typedArrayObtainStyledAttributes.getColor(0, Color.parseColor("#ffffff"));
        this.K = typedArrayObtainStyledAttributes.getDimension(2, b(0.0f));
        this.L = typedArrayObtainStyledAttributes.getDimension(1, b(12.0f));
        this.M = typedArrayObtainStyledAttributes.getDimension(33, f(14.0f));
        this.N = typedArrayObtainStyledAttributes.getDimension(32, f(14.0f));
        this.O = typedArrayObtainStyledAttributes.getColor(27, Color.parseColor("#ffffff"));
        this.P = typedArrayObtainStyledAttributes.getColor(29, Color.parseColor("#ffffff"));
        this.Q = typedArrayObtainStyledAttributes.getInt(26, 0);
        this.R = typedArrayObtainStyledAttributes.getBoolean(28, false);
        this.S = typedArrayObtainStyledAttributes.getBoolean(25, false);
        this.r = typedArrayObtainStyledAttributes.getBoolean(23, false);
        float dimension = typedArrayObtainStyledAttributes.getDimension(24, b(-1.0f));
        this.s = dimension;
        this.q = typedArrayObtainStyledAttributes.getDimension(22, (this.r || dimension > 0.0f) ? b(0.0f) : b(20.0f));
        typedArrayObtainStyledAttributes.getColor(17, 0);
        typedArrayObtainStyledAttributes.getFloat(20, 0.0f);
        typedArrayObtainStyledAttributes.getFloat(18, 0.0f);
        typedArrayObtainStyledAttributes.getFloat(19, 0.0f);
        typedArrayObtainStyledAttributes.recycle();
        paint.setTextSize(this.N);
        if (this.U) {
            this.w = new int[]{this.mIndicatorStartColor, this.mIndicatorEndColor};
        }
        attributeSet.getClass();
        String attributeValue = attributeSet.getAttributeValue("http://schemas.android.com/apk/res/android", "layout_height");
        if (!Intrinsics.b(attributeValue, "-1") && !Intrinsics.b(attributeValue, "-2")) {
            TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes(attributeSet, new int[]{R.attr.layout_height});
            typedArrayObtainStyledAttributes2.getClass();
            typedArrayObtainStyledAttributes2.getDimensionPixelSize(0, -2);
            typedArrayObtainStyledAttributes2.recycle();
        }
        this.c0 = new bj0(this, i5);
    }

    public static void g(View view, ImageView imageView) {
        if (imageView.getVisibility() == 0) {
            ViewGroup.LayoutParams layoutParams = imageView.getLayoutParams();
            ConstraintLayout.LayoutParams layoutParams2 = layoutParams instanceof ConstraintLayout.LayoutParams ? (ConstraintLayout.LayoutParams) layoutParams : null;
            if (layoutParams2 != null) {
                layoutParams2.f198i = view.getId();
                layoutParams2.v = view.getId();
                ((ViewGroup.MarginLayoutParams) layoutParams2).topMargin = goa.e(1.0f);
                layoutParams2.setMarginEnd(goa.e(-6.0f));
                imageView.setLayoutParams(layoutParams2);
            }
        }
    }

    public final void a() {
        Rect rect = this.f2408i;
        LinearLayout linearLayout = this.d;
        try {
            View childAt = linearLayout.getChildAt(this.e);
            float left = childAt.getLeft();
            float right = childAt.getRight();
            int i2 = this.p;
            Paint paint = this.a0;
            if (i2 == 0 && this.F) {
                TextView textView = (TextView) childAt.findViewById(com.newleaf.app.android.victor.R.id.tv_tab_title);
                if (textView == null) {
                    textView = null;
                }
                if (textView != null) {
                    this.b0 = ((right - left) - paint.measureText(textView.getText().toString())) / 2.0f;
                }
            }
            int i3 = this.e;
            if (i3 < this.f2407h - 1) {
                View childAt2 = linearLayout.getChildAt(i3 + 1);
                float left2 = childAt2.getLeft();
                float right2 = childAt2.getRight();
                boolean zX = ji1.x();
                float f = this.g;
                if (zX) {
                    left -= (left - left2) * f;
                    right -= (right - right2) * f;
                } else {
                    left = y02.a(left2, left, f, left);
                    right = y02.a(right2, right, f, right);
                }
                if (this.p == 0 && this.F) {
                    float fMeasureText = ((right2 - left2) - paint.measureText(((TextView) childAt2.findViewById(com.newleaf.app.android.victor.R.id.tv_tab_title)).getText().toString())) / 2.0f;
                    float f2 = this.b0;
                    this.b0 = y02.a(fMeasureText, f2, this.g, f2);
                }
            }
            int i4 = (int) left;
            rect.left = i4;
            int i5 = (int) right;
            rect.right = i5;
            if (this.p == 0 && this.F) {
                float f3 = this.b0;
                rect.left = (int) ((left + f3) - 1.0f);
                rect.right = (int) ((right - f3) - 1.0f);
            }
            Rect rect2 = this.j;
            rect2.left = i4;
            rect2.right = i5;
            if (this.y >= 0.0f) {
                float width = ((childAt.getWidth() - this.y) / 2.0f) + childAt.getLeft();
                TextView textView2 = (TextView) childAt.findViewById(com.newleaf.app.android.victor.R.id.tv_tab_title);
                int iT = StringsKt.T(textView2.getText().toString(), "（", 0, false, 6);
                if (iT > -1) {
                    width = childAt.getLeft() + ((paint.measureText(textView2.getText().toString().substring(0, iT)) - this.y) / 2.0f) + textView2.getLeft();
                }
                int i6 = this.e;
                if (i6 < this.f2407h - 1) {
                    View childAt3 = linearLayout.getChildAt(i6 + 1);
                    boolean zX2 = ji1.x();
                    float f4 = this.g;
                    width = zX2 ? width - (f4 * ((childAt3.getWidth() / 2) + (childAt.getWidth() / 2))) : width + (f4 * ((childAt.getWidth() / 2) + (childAt3.getWidth() / 2)));
                }
                int i7 = (int) width;
                rect.left = i7;
                rect.right = (int) (i7 + this.y);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public final int b(float f) {
        return (int) ((f * this.a.getResources().getDisplayMetrics().density) + 0.5f);
    }

    public final void c() {
        try {
            int[] iArr = this.w;
            iArr[0] = this.mIndicatorStartColor;
            iArr[1] = this.mIndicatorEndColor;
            this.k.setColors(iArr);
            invalidate();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0065 A[Catch: Exception -> 0x0062, TryCatch #0 {Exception -> 0x0062, blocks: (B:8:0x002c, B:10:0x004b, B:12:0x005b, B:16:0x006d, B:20:0x007f, B:22:0x0095, B:24:0x009b, B:28:0x00af, B:30:0x00de, B:33:0x00e5, B:34:0x00e8, B:36:0x00f4, B:38:0x0102, B:40:0x0109, B:41:0x0111, B:37:0x00fc, B:27:0x00a9, B:15:0x0065), top: B:50:0x002c }] */
    public final void d() {
        final int i2;
        LinearLayout linearLayout = this.d;
        linearLayout.removeAllViews();
        ArrayList arrayList = this.c;
        int size = arrayList.size();
        this.f2407h = size;
        final int i3 = 0;
        int i4 = 0;
        while (true) {
            i2 = 1;
            if (i4 >= size) {
                break;
            }
            ColorStateList colorStateListValueOf = null;
            View viewInflate = View.inflate(this.a, com.newleaf.app.android.victor.R.layout.common_layout_tab2, null);
            viewInflate.getClass();
            iq4 iq4Var = (iq4) arrayList.get(i4);
            if (iq4Var != null) {
                try {
                    TextView textView = (TextView) viewInflate.findViewById(com.newleaf.app.android.victor.R.id.tv_tab_title);
                    ImageView imageView = (ImageView) viewInflate.findViewById(com.newleaf.app.android.victor.R.id.iv_tab_icon);
                    ImageView imageView2 = (ImageView) viewInflate.findViewById(com.newleaf.app.android.victor.R.id.iv_red_point);
                    if (iq4Var.isDisplayRedPoint()) {
                        Lazy lazy = s2b.a;
                        if (Intrinsics.b(s2b.f(), iq4Var.getDisplayRedPointTabMark())) {
                            imageView2.getClass();
                            imageView2.setVisibility(8);
                        } else {
                            imageView2.getClass();
                            imageView2.setVisibility(0);
                        }
                    } else {
                        imageView2.getClass();
                        imageView2.setVisibility(8);
                    }
                    textView.getClass();
                    textView.setVisibility(0);
                    textView.setSingleLine(false);
                    String itemName = iq4Var.getItemName();
                    if (itemName == null) {
                        itemName = "";
                    }
                    textView.setText(itemName);
                    int i5 = (int) this.q;
                    jr0.E(textView, i5, 0, i5, 0);
                    k(textView, i4);
                    g(textView, imageView2);
                    String itemPicture = iq4Var.getItemPicture();
                    int i6 = 4;
                    if (itemPicture != null && itemPicture.length() > 0) {
                        imageView.setAdjustViewBounds(true);
                        int i7 = (int) this.q;
                        jr0.E(imageView, i7, 0, i7, 0);
                        if (i4 != this.f) {
                            colorStateListValueOf = ColorStateList.valueOf(this.P);
                        }
                        nu4.c(imageView, colorStateListValueOf);
                        String itemPicture2 = iq4Var.getItemPicture();
                        pe peVar = new pe(textView, this, imageView2, imageView, 20);
                        Set set = x94.a;
                        x94.g(itemPicture2, imageView, null, null, new wf4(peVar, i6), null, false, false, false, null, 8172);
                    }
                    if (this.p != -1 && i4 == 0) {
                        c();
                    }
                    viewInflate.setOnClickListener(new vw7(this, i4, 4));
                    LinearLayout.LayoutParams layoutParams = this.r ? new LinearLayout.LayoutParams(0, -1, 1.0f) : new LinearLayout.LayoutParams(-2, -1);
                    if (this.s > 0.0f) {
                        layoutParams = new LinearLayout.LayoutParams((int) this.s, -1);
                    }
                    linearLayout.addView(viewInflate, i4, layoutParams);
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
            i4++;
        }
        if (ji1.x()) {
            post(new Runnable(this) { // from class: kwb
                public final /* synthetic */ XSlidingTabLayout3 b;

                {
                    this.b = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    int i8 = i3;
                    XSlidingTabLayout3 xSlidingTabLayout3 = this.b;
                    switch (i8) {
                        case 0:
                            int i9 = XSlidingTabLayout3.d0;
                            xSlidingTabLayout3.fullScroll(66);
                            break;
                        default:
                            int i10 = XSlidingTabLayout3.d0;
                            xSlidingTabLayout3.e();
                            break;
                    }
                }
            });
        }
        post(new Runnable(this) { // from class: kwb
            public final /* synthetic */ XSlidingTabLayout3 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                int i8 = i2;
                XSlidingTabLayout3 xSlidingTabLayout3 = this.b;
                switch (i8) {
                    case 0:
                        int i9 = XSlidingTabLayout3.d0;
                        xSlidingTabLayout3.fullScroll(66);
                        break;
                    default:
                        int i10 = XSlidingTabLayout3.d0;
                        xSlidingTabLayout3.e();
                        break;
                }
            }
        });
    }

    public final void e() {
        View childAt;
        LinearLayout linearLayout = this.d;
        try {
            if (getVisibility() == 0 && this.f2407h > 0 && this.e < linearLayout.getChildCount() && (childAt = linearLayout.getChildAt(this.e)) != null) {
                int width = (int) (this.g * childAt.getWidth());
                int left = ji1.x() ? childAt.getLeft() - width : childAt.getLeft() + width;
                if (this.e > 0 || width > 0) {
                    int width2 = left - ((getWidth() / 2) - getPaddingLeft());
                    a();
                    Rect rect = this.j;
                    left = width2 + ((rect.right - rect.left) / 2);
                }
                if (left != getScrollX()) {
                    scrollTo(left, 0);
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public final int f(float f) {
        return (int) ((f * this.a.getResources().getDisplayMetrics().scaledDensity) + 0.5f);
    }

    /* JADX INFO: renamed from: getCurrentPosition, reason: from getter */
    public final int getF() {
        return this.f;
    }

    /* JADX INFO: renamed from: getCurrentTab, reason: from getter */
    public final int getE() {
        return this.e;
    }

    /* JADX INFO: renamed from: getDividerColor, reason: from getter */
    public final int getJ() {
        return this.J;
    }

    /* JADX INFO: renamed from: getDividerPadding, reason: from getter */
    public final float getL() {
        return this.L;
    }

    /* JADX INFO: renamed from: getDividerWidth, reason: from getter */
    public final float getK() {
        return this.K;
    }

    /* JADX INFO: renamed from: getIndicatorCornerRadius, reason: from getter */
    public final float getZ() {
        return this.z;
    }

    /* JADX INFO: renamed from: getIndicatorHeight, reason: from getter */
    public final float getX() {
        return this.x;
    }

    public final float getIndicatorMarginBottom() {
        return this.indicatorMarginBottom;
    }

    public final float getIndicatorMarginLeft() {
        return this.indicatorMarginLeft;
    }

    public final float getIndicatorMarginRight() {
        return this.indicatorMarginRight;
    }

    public final float getIndicatorMarginTop() {
        return this.indicatorMarginTop;
    }

    /* JADX INFO: renamed from: getIndicatorStyle, reason: from getter */
    public final int getP() {
        return this.p;
    }

    /* JADX INFO: renamed from: getIndicatorWidth, reason: from getter */
    public final float getY() {
        return this.y;
    }

    public final int getItemSize() {
        return this.c.size();
    }

    public final int getMIndicatorEndColor() {
        return this.mIndicatorEndColor;
    }

    public final int getMIndicatorStartColor() {
        return this.mIndicatorStartColor;
    }

    /* JADX INFO: renamed from: getTabPadding, reason: from getter */
    public final float getQ() {
        return this.q;
    }

    /* JADX INFO: renamed from: getTabWidth, reason: from getter */
    public final float getS() {
        return this.s;
    }

    /* JADX INFO: renamed from: getTextBold, reason: from getter */
    public final int getQ() {
        return this.Q;
    }

    /* JADX INFO: renamed from: getTextSelectColor, reason: from getter */
    public final int getO() {
        return this.O;
    }

    /* JADX INFO: renamed from: getTextUnselectColor, reason: from getter */
    public final int getP() {
        return this.P;
    }

    /* JADX INFO: renamed from: getTextsize, reason: from getter */
    public final float getM() {
        return this.M;
    }

    /* JADX INFO: renamed from: getUnderlineColor, reason: from getter */
    public final int getG() {
        return this.G;
    }

    /* JADX INFO: renamed from: getUnderlineHeight, reason: from getter */
    public final float getH() {
        return this.H;
    }

    public final void h(int i2) {
        try {
            int i3 = this.f2407h;
            int i4 = 0;
            while (i4 < i3) {
                View childAt = this.d.getChildAt(i4);
                TextView textView = (TextView) childAt.findViewById(com.newleaf.app.android.victor.R.id.tv_tab_title);
                ImageView imageView = (ImageView) childAt.findViewById(com.newleaf.app.android.victor.R.id.iv_tab_icon);
                imageView.getClass();
                if (imageView.getVisibility() == 0) {
                    nu4.c(imageView, i4 == this.f ? null : ColorStateList.valueOf(this.P));
                }
                textView.getClass();
                k(textView, i4);
                if (i4 == i2) {
                    c();
                }
                i4++;
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public final void i() {
        int i2 = this.f2407h;
        int i3 = 0;
        while (i3 < i2) {
            View childAt = this.d.getChildAt(i3);
            View viewFindViewById = childAt.findViewById(com.newleaf.app.android.victor.R.id.tv_tab_title);
            viewFindViewById.getClass();
            TextView textView = (TextView) viewFindViewById;
            View viewFindViewById2 = childAt.findViewById(com.newleaf.app.android.victor.R.id.iv_tab_icon);
            viewFindViewById2.getClass();
            ImageView imageView = (ImageView) viewFindViewById2;
            if (imageView.getVisibility() == 0) {
                nu4.c(imageView, i3 == this.f ? null : ColorStateList.valueOf(this.P));
            }
            k(textView, i3);
            i3++;
        }
    }

    public final void j(int i2) {
        int i3 = this.f2407h;
        int i4 = 0;
        while (i4 < i3) {
            View viewFindViewById = this.d.getChildAt(i4).findViewById(com.newleaf.app.android.victor.R.id.tv_tab_title);
            TextView textView = viewFindViewById instanceof TextView ? (TextView) viewFindViewById : null;
            if (textView != null) {
                textView.setTextColor(i4 == i2 ? this.O : this.P);
                textView.getPaint().setShader(null);
            }
            i4++;
        }
    }

    public final void k(TextView textView, int i2) {
        try {
            boolean z = i2 == this.f;
            textView.setTextColor(z ? this.O : this.P);
            textView.setTextSize(0, z ? this.N : this.M);
            if (this.S) {
                String upperCase = textView.getText().toString().toUpperCase(Locale.ROOT);
                upperCase.getClass();
                textView.setText(upperCase);
            }
            if (this.R) {
                textView.setTypeface(cx8.b(com.newleaf.app.android.victor.R.font.noto_sans_semibold, textView.getContext()));
            } else {
                int i3 = this.Q;
                if (i3 == 2) {
                    w34.N(textView, null);
                } else if (i3 == 0) {
                    w34.O(textView);
                }
            }
            textView.getPaint().setShader(null);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        Canvas canvas2;
        canvas.getClass();
        super.onDraw(canvas);
        if (isInEditMode() || this.f2407h <= 0 || this.p == -1) {
            return;
        }
        int height = getHeight();
        int paddingLeft = getPaddingLeft();
        float f = this.K;
        LinearLayout linearLayout = this.d;
        if (f > 0.0f) {
            Paint paint = this.m;
            paint.setStrokeWidth(f);
            paint.setColor(this.J);
            int i2 = this.f2407h - 1;
            for (int i3 = 0; i3 < i2; i3++) {
                View childAt = linearLayout.getChildAt(i3);
                float f2 = paddingLeft;
                canvas.drawLine(childAt.getRight() + f2, this.L, f2 + childAt.getRight(), height - this.L, paint);
            }
        }
        if (this.H > 0.0f) {
            int i4 = this.G;
            Paint paint2 = this.l;
            paint2.setColor(i4);
            if (this.I == 80) {
                float f3 = paddingLeft;
                float f4 = height;
                canvas2 = canvas;
                canvas2.drawRect(f3, f4 - this.H, linearLayout.getWidth() + f3, f4, paint2);
            } else {
                float f5 = paddingLeft;
                canvas2 = canvas;
                canvas2.drawRect(f5, 0.0f, linearLayout.getWidth() + f5, this.H, paint2);
            }
        } else {
            canvas2 = canvas;
        }
        a();
        int i5 = this.p;
        Rect rect = this.f2408i;
        if (i5 == 1) {
            if (this.x > 0.0f) {
                int i6 = this.t;
                Paint paint3 = this.n;
                paint3.setColor(i6);
                Path path = this.o;
                path.reset();
                float f6 = paddingLeft;
                float f7 = height;
                path.moveTo(rect.left + f6, f7);
                path.lineTo((rect.left / 2) + paddingLeft + (rect.right / 2), f7 - this.x);
                path.lineTo(f6 + rect.right, f7);
                path.close();
                canvas2.drawPath(path, paint3);
                return;
            }
            return;
        }
        float f8 = this.x;
        float f9 = this.indicatorMarginBottom;
        float f10 = this.indicatorMarginRight;
        float f11 = this.indicatorMarginLeft;
        float f12 = this.indicatorMarginTop;
        GradientDrawable gradientDrawable = this.k;
        if (i5 != 2) {
            if (f8 > 0.0f) {
                if (this.U) {
                    gradientDrawable.setColors(this.w);
                }
                gradientDrawable.setGradientType(0);
                gradientDrawable.setOrientation(GradientDrawable.Orientation.LEFT_RIGHT);
                if (this.E == 80) {
                    gradientDrawable.setBounds(((int) f11) + paddingLeft + rect.left, (height - ((int) this.x)) - ((int) f9), (paddingLeft + rect.right) - ((int) f10), height - ((int) f9));
                } else {
                    gradientDrawable.setBounds(((int) f11) + paddingLeft + rect.left, (int) f12, (paddingLeft + rect.right) - ((int) f10), ((int) this.x) + ((int) f12));
                }
                gradientDrawable.setCornerRadius(this.z);
                gradientDrawable.draw(canvas2);
                return;
            }
            return;
        }
        if (f8 < 0.0f) {
            this.x = (height - f12) - f9;
        }
        float f13 = this.x;
        if (f13 > 0.0f) {
            float f14 = this.z;
            if (f14 < 0.0f || f14 > f13 / 2.0f) {
                this.z = f13 / 2.0f;
            }
            gradientDrawable.setColor(this.t);
            gradientDrawable.setBounds(((int) f11) + paddingLeft + rect.left, (int) f12, (int) ((paddingLeft + rect.right) - f10), (int) (f12 + this.x));
            gradientDrawable.setCornerRadius(this.z);
            gradientDrawable.draw(canvas2);
        }
    }

    @Override // android.widget.HorizontalScrollView, android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        parcelable.getClass();
        if (parcelable instanceof Bundle) {
            Bundle bundle = (Bundle) parcelable;
            int i2 = bundle.getInt("mCurrentTab");
            this.e = i2;
            this.f = i2;
            parcelable = bundle.getParcelable("instanceState");
            if (this.e != 0 && this.d.getChildCount() > 0) {
                h(this.e);
                e();
            }
        }
        super.onRestoreInstanceState(parcelable);
    }

    @Override // android.widget.HorizontalScrollView, android.view.View
    public final Parcelable onSaveInstanceState() {
        Bundle bundle = new Bundle();
        bundle.putParcelable("instanceState", super.onSaveInstanceState());
        bundle.putInt("mCurrentTab", this.e);
        return bundle;
    }

    public final void setCurrentTab(int i2) {
        this.e = i2;
        this.f = i2;
        ViewPager2 viewPager2 = this.b;
        if (viewPager2 != null) {
            viewPager2.setCurrentItem(i2);
        }
    }

    public final void setDividerColor(int i2) {
        this.J = i2;
        invalidate();
    }

    public final void setDividerPadding(float f) {
        this.L = b(f);
        invalidate();
    }

    public final void setDividerWidth(float f) {
        this.K = b(f);
        invalidate();
    }

    public final void setIndicatorColor(int indicatorColor) {
        this.t = indicatorColor;
        invalidate();
    }

    public final void setIndicatorCornerRadius(float f) {
        this.z = b(f);
        invalidate();
    }

    public final void setIndicatorGravity(int indicatorGravity) {
        this.E = indicatorGravity;
        invalidate();
    }

    public final void setIndicatorHeight(float f) {
        this.x = b(f);
        invalidate();
    }

    public final void setIndicatorStyle(int i2) {
        this.p = i2;
        invalidate();
    }

    public final void setIndicatorWidth(float f) {
        this.y = b(f);
        invalidate();
    }

    public final void setIndicatorWidthEqualTitle(boolean indicatorWidthEqualTitle) {
        this.F = indicatorWidthEqualTitle;
        invalidate();
    }

    public final void setMIndicatorEndColor(int i2) {
        this.mIndicatorEndColor = i2;
    }

    public final void setMIndicatorStartColor(int i2) {
        this.mIndicatorStartColor = i2;
    }

    public final void setOnTabSelectListener(@Nullable af7 listener) {
        this.W = listener;
    }

    public final void setSnapOnTabClick(boolean snapOnTabClick) {
        this.T = snapOnTabClick;
    }

    public final void setTabCanclick(boolean canclick) {
        this.V = canclick;
    }

    public final void setTabPadding(float f) {
        this.q = b(f);
        i();
    }

    public final void setTabSpaceEqual(boolean z) {
        this.r = z;
        i();
    }

    public final void setTabWidth(float f) {
        this.s = b(f);
        i();
    }

    public final void setTextAllCaps(boolean z) {
        this.S = z;
        i();
    }

    public final void setTextBold(int i2) {
        this.Q = i2;
        i();
    }

    public final void setTextSelectColor(int i2) {
        this.O = i2;
        j(this.f);
    }

    public final void setTextUnselectColor(int i2) {
        this.P = i2;
        j(this.f);
    }

    public final void setTextsize(float f) {
        this.M = f(f);
        i();
    }

    public final void setUnderlineColor(int i2) {
        this.G = i2;
        invalidate();
    }

    public final void setUnderlineGravity(int underlineGravity) {
        this.I = underlineGravity;
        invalidate();
    }

    public final void setUnderlineHeight(float f) {
        this.H = b(f);
        invalidate();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public XSlidingTabLayout3(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        context.getClass();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public XSlidingTabLayout3(Context context) {
        this(context, null, 0, 6, null);
        context.getClass();
    }

    public /* synthetic */ XSlidingTabLayout3(Context context, AttributeSet attributeSet, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i3 & 2) != 0 ? null : attributeSet, (i3 & 4) != 0 ? 0 : i2);
    }
}
