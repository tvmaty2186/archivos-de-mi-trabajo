package com.newleaf.app.android.victor.view;

import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.Shader;
import android.graphics.drawable.GradientDrawable;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import android.widget.HorizontalScrollView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewpager2.widget.ViewPager2;
import com.flyco.tablayout.widget.MsgView;
import com.google.android.gms.ads.RequestConfiguration;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import defpackage.af7;
import defpackage.bj0;
import defpackage.iub;
import defpackage.ji1;
import defpackage.q14;
import defpackage.qe8;
import defpackage.r32;
import defpackage.vw7;
import defpackage.w34;
import defpackage.y02;
import java.util.ArrayList;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0010\u0007\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b@\u0018\u00002\u00020\u0001:\u0002\u0082\u0001B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\r\u0010\n\u001a\u00020\u0006¢\u0006\u0004\b\n\u0010\u000bJ\r\u0010\f\u001a\u00020\u0006¢\u0006\u0004\b\f\u0010\u000bJ\u0015\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\u0006¢\u0006\u0004\b\u000f\u0010\u0010J\u0015\u0010\u0012\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u0006¢\u0006\u0004\b\u0012\u0010\u0010J\u0015\u0010\u0015\u001a\u00020\u000e2\u0006\u0010\u0014\u001a\u00020\u0013¢\u0006\u0004\b\u0015\u0010\u0016J\u0015\u0010\u0018\u001a\u00020\u000e2\u0006\u0010\u0017\u001a\u00020\u0006¢\u0006\u0004\b\u0018\u0010\u0010J\u0015\u0010\u001a\u001a\u00020\u000e2\u0006\u0010\u0019\u001a\u00020\u0013¢\u0006\u0004\b\u001a\u0010\u0016J\u0015\u0010\u001c\u001a\u00020\u000e2\u0006\u0010\u001b\u001a\u00020\u0013¢\u0006\u0004\b\u001c\u0010\u0016J\u0017\u0010\u001f\u001a\u00020\u000e2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001d¢\u0006\u0004\b\u001f\u0010 R\"\u0010%\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010\u000b\"\u0004\b$\u0010\u0010R\"\u0010+\u001a\u00020\u00138\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b&\u0010'\u001a\u0004\b(\u0010)\"\u0004\b*\u0010\u0016R\"\u0010/\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b,\u0010\"\u001a\u0004\b-\u0010\u000b\"\u0004\b.\u0010\u0010R\"\u00103\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b0\u0010\"\u001a\u0004\b1\u0010\u000b\"\u0004\b2\u0010\u0010R$\u0010:\u001a\u0002042\u0006\u00105\u001a\u0002048\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b6\u00107\u001a\u0004\b8\u00109R$\u0010=\u001a\u0002042\u0006\u00105\u001a\u0002048\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b;\u00107\u001a\u0004\b<\u00109R$\u0010?\u001a\u0002042\u0006\u00105\u001a\u0002048\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b7\u00107\u001a\u0004\b>\u00109R$\u0010B\u001a\u0002042\u0006\u00105\u001a\u0002048\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b@\u00107\u001a\u0004\bA\u00109R0\u0010J\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u000e\u0018\u00010C8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bD\u0010E\u001a\u0004\bF\u0010G\"\u0004\bH\u0010IR$\u0010K\u001a\u00020\u00062\u0006\u0010K\u001a\u00020\u00068F@FX\u0086\u000e¢\u0006\f\u001a\u0004\bL\u0010\u000b\"\u0004\bM\u0010\u0010R$\u0010N\u001a\u00020\u00062\u0006\u0010N\u001a\u00020\u00068F@FX\u0086\u000e¢\u0006\f\u001a\u0004\bO\u0010\u000b\"\u0004\bP\u0010\u0010R$\u0010Q\u001a\u0002042\u0006\u0010Q\u001a\u0002048F@FX\u0086\u000e¢\u0006\f\u001a\u0004\bR\u00109\"\u0004\bS\u0010TR$\u0010V\u001a\u00020\u00132\u0006\u0010U\u001a\u00020\u00138F@FX\u0086\u000e¢\u0006\f\u001a\u0004\bV\u0010)\"\u0004\bW\u0010\u0016R$\u0010X\u001a\u0002042\u0006\u0010X\u001a\u0002048F@FX\u0086\u000e¢\u0006\f\u001a\u0004\bY\u00109\"\u0004\bZ\u0010TR$\u0010[\u001a\u0002042\u0006\u0010[\u001a\u0002048F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\\\u00109\"\u0004\b]\u0010TR$\u0010^\u001a\u0002042\u0006\u0010^\u001a\u0002048F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b_\u00109\"\u0004\b`\u0010TR$\u0010a\u001a\u0002042\u0006\u0010a\u001a\u0002048F@FX\u0086\u000e¢\u0006\f\u001a\u0004\bb\u00109\"\u0004\bc\u0010TR$\u0010d\u001a\u00020\u00062\u0006\u0010d\u001a\u00020\u00068F@FX\u0086\u000e¢\u0006\f\u001a\u0004\be\u0010\u000b\"\u0004\bf\u0010\u0010R$\u0010g\u001a\u0002042\u0006\u0010g\u001a\u0002048F@FX\u0086\u000e¢\u0006\f\u001a\u0004\bh\u00109\"\u0004\bi\u0010TR$\u0010j\u001a\u00020\u00062\u0006\u0010j\u001a\u00020\u00068F@FX\u0086\u000e¢\u0006\f\u001a\u0004\bk\u0010\u000b\"\u0004\bl\u0010\u0010R$\u0010m\u001a\u0002042\u0006\u0010m\u001a\u0002048F@FX\u0086\u000e¢\u0006\f\u001a\u0004\bn\u00109\"\u0004\bo\u0010TR$\u0010p\u001a\u0002042\u0006\u0010p\u001a\u0002048F@FX\u0086\u000e¢\u0006\f\u001a\u0004\bq\u00109\"\u0004\br\u0010TR$\u0010s\u001a\u0002042\u0006\u0010s\u001a\u0002048F@FX\u0086\u000e¢\u0006\f\u001a\u0004\bt\u00109\"\u0004\bu\u0010TR$\u0010v\u001a\u00020\u00062\u0006\u0010v\u001a\u00020\u00068F@FX\u0086\u000e¢\u0006\f\u001a\u0004\bw\u0010\u000b\"\u0004\bx\u0010\u0010R$\u0010y\u001a\u00020\u00062\u0006\u0010y\u001a\u00020\u00068F@FX\u0086\u000e¢\u0006\f\u001a\u0004\bz\u0010\u000b\"\u0004\b{\u0010\u0010R$\u0010|\u001a\u00020\u00062\u0006\u0010|\u001a\u00020\u00068F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b}\u0010\u000b\"\u0004\b~\u0010\u0010R'\u0010\u0080\u0001\u001a\u00020\u00132\u0006\u0010\u007f\u001a\u00020\u00138F@FX\u0086\u000e¢\u0006\u000e\u001a\u0005\b\u0080\u0001\u0010)\"\u0005\b\u0081\u0001\u0010\u0016¨\u0006\u0083\u0001"}, d2 = {"Lcom/newleaf/app/android/victor/view/XSlidingTabLayout2;", "Landroid/widget/HorizontalScrollView;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "getItemSize", "()I", "getCurrentPosition", "indicatorColor", "", "setIndicatorColor", "(I)V", "indicatorGravity", "setIndicatorGravity", "", "indicatorWidthEqualTitle", "setIndicatorWidthEqualTitle", "(Z)V", "underlineGravity", "setUnderlineGravity", "snapOnTabClick", "setSnapOnTabClick", "canclick", "setTabCanclick", "Laf7;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "setOnTabSelectListener", "(Laf7;)V", "h", "I", "getTabCount", "setTabCount", "tabCount", "i", "Z", "getSelectGradientEnable", "()Z", "setSelectGradientEnable", "selectGradientEnable", "x", "getMIndicatorStartColor", "setMIndicatorStartColor", "mIndicatorStartColor", "y", "getMIndicatorEndColor", "setMIndicatorEndColor", "mIndicatorEndColor", "", "value", "D", "F", "getIndicatorMarginLeft", "()F", "indicatorMarginLeft", "E", "getIndicatorMarginTop", "indicatorMarginTop", "getIndicatorMarginRight", "indicatorMarginRight", RequestConfiguration.MAX_AD_CONTENT_RATING_G, "getIndicatorMarginBottom", "indicatorMarginBottom", "Lkotlin/Function1;", "g0", "Lkotlin/jvm/functions/Function1;", "getOnPageSelectedAction", "()Lkotlin/jvm/functions/Function1;", "setOnPageSelectedAction", "(Lkotlin/jvm/functions/Function1;)V", "onPageSelectedAction", "currentTab", "getCurrentTab", "setCurrentTab", "indicatorStyle", "getIndicatorStyle", "setIndicatorStyle", "tabPadding", "getTabPadding", "setTabPadding", "(F)V", "tabSpaceEqual", "isTabSpaceEqual", "setTabSpaceEqual", "tabWidth", "getTabWidth", "setTabWidth", "indicatorHeight", "getIndicatorHeight", "setIndicatorHeight", "indicatorWidth", "getIndicatorWidth", "setIndicatorWidth", "indicatorCornerRadius", "getIndicatorCornerRadius", "setIndicatorCornerRadius", "underlineColor", "getUnderlineColor", "setUnderlineColor", "underlineHeight", "getUnderlineHeight", "setUnderlineHeight", "dividerColor", "getDividerColor", "setDividerColor", "dividerWidth", "getDividerWidth", "setDividerWidth", "dividerPadding", "getDividerPadding", "setDividerPadding", "textsize", "getTextsize", "setTextsize", "textSelectColor", "getTextSelectColor", "setTextSelectColor", "textUnselectColor", "getTextUnselectColor", "setTextUnselectColor", "textBold", "getTextBold", "setTextBold", "textAllCaps", "isTextAllCaps", "setTextAllCaps", "jwb", "common"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class XSlidingTabLayout2 extends HorizontalScrollView {
    public static final /* synthetic */ int m0 = 0;
    public float A;
    public float B;
    public float C;

    /* JADX INFO: renamed from: D, reason: from kotlin metadata */
    public final float indicatorMarginLeft;

    /* JADX INFO: renamed from: E, reason: from kotlin metadata */
    public final float indicatorMarginTop;

    /* JADX INFO: renamed from: F, reason: from kotlin metadata */
    public final float indicatorMarginRight;

    /* JADX INFO: renamed from: G, reason: from kotlin metadata */
    public final float indicatorMarginBottom;
    public int H;
    public boolean I;
    public int J;
    public float K;
    public int L;
    public int M;
    public float N;
    public float O;
    public float P;
    public final float Q;
    public int R;
    public int S;
    public int T;
    public boolean U;
    public final int V;
    public boolean W;
    public final Context a;
    public final boolean a0;
    public ViewPager2 b;
    public boolean b0;
    public final ArrayList c;
    public final int c0;
    public final LinearLayout d;
    public final float d0;
    public int e;
    public final float e0;
    public int f;
    public final float f0;
    public float g;

    /* JADX INFO: renamed from: g0, reason: from kotlin metadata */
    public Function1 onPageSelectedAction;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    public int tabCount;
    public float h0;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    public boolean selectGradientEnable;
    public final Paint i0;
    public final int j;
    public final SparseArray j0;
    public final Rect k;
    public af7 k0;
    public final Rect l;
    public final bj0 l0;
    public final GradientDrawable m;
    public final Paint n;
    public final Paint o;
    public final Paint p;
    public final Path q;
    public int r;
    public float s;
    public boolean t;
    public float u;
    public final int v;
    public int w;

    /* JADX INFO: renamed from: x, reason: from kotlin metadata */
    public int mIndicatorStartColor;

    /* JADX INFO: renamed from: y, reason: from kotlin metadata */
    public int mIndicatorEndColor;
    public final int[] z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public XSlidingTabLayout2(@NotNull Context context, @Nullable AttributeSet attributeSet, int i2) {
        float f;
        super(context, attributeSet, i2);
        context.getClass();
        this.c = new ArrayList();
        this.k = new Rect();
        this.l = new Rect();
        this.m = new GradientDrawable();
        this.n = new Paint(1);
        this.o = new Paint(1);
        this.p = new Paint(1);
        this.q = new Path();
        this.v = 16;
        this.z = new int[2];
        this.b0 = true;
        Paint paint = new Paint(1);
        this.i0 = paint;
        this.j0 = new SparseArray();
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
        int i3 = typedArrayObtainStyledAttributes.getInt(14, 0);
        this.r = i3;
        this.w = typedArrayObtainStyledAttributes.getColor(3, Color.parseColor(i3 == 2 ? "#4B6A87" : "#ffffff"));
        this.mIndicatorStartColor = typedArrayObtainStyledAttributes.getColor(13, Color.parseColor(this.r == 2 ? "#4B6A87" : "#ffffff"));
        this.mIndicatorEndColor = typedArrayObtainStyledAttributes.getColor(5, Color.parseColor(this.r != 2 ? "#ffffff" : "#4B6A87"));
        this.a0 = typedArrayObtainStyledAttributes.getBoolean(6, false);
        int i4 = this.r;
        if (i4 == 1) {
            f = 4.0f;
        } else {
            f = i4 != 2 ? 2 : -1;
        }
        this.A = typedArrayObtainStyledAttributes.getDimension(8, b(f));
        this.B = typedArrayObtainStyledAttributes.getDimension(15, b(this.r == 1 ? 10.0f : -1.0f));
        this.C = typedArrayObtainStyledAttributes.getDimension(4, b(this.r == 2 ? -1.0f : 0.0f));
        this.indicatorMarginLeft = typedArrayObtainStyledAttributes.getDimension(10, b(0.0f));
        this.indicatorMarginTop = typedArrayObtainStyledAttributes.getDimension(12, b(0.0f));
        this.indicatorMarginRight = typedArrayObtainStyledAttributes.getDimension(11, b(0.0f));
        this.indicatorMarginBottom = typedArrayObtainStyledAttributes.getDimension(9, b(0.0f));
        this.H = typedArrayObtainStyledAttributes.getInt(7, 80);
        this.I = typedArrayObtainStyledAttributes.getBoolean(16, false);
        this.J = typedArrayObtainStyledAttributes.getColor(34, Color.parseColor("#ffffff"));
        this.K = typedArrayObtainStyledAttributes.getDimension(36, b(0.0f));
        this.L = typedArrayObtainStyledAttributes.getInt(35, 80);
        this.M = typedArrayObtainStyledAttributes.getColor(0, Color.parseColor("#ffffff"));
        this.N = typedArrayObtainStyledAttributes.getDimension(2, b(0.0f));
        this.O = typedArrayObtainStyledAttributes.getDimension(1, b(12.0f));
        this.P = typedArrayObtainStyledAttributes.getDimension(33, i(14.0f));
        this.Q = typedArrayObtainStyledAttributes.getDimension(32, i(14.0f));
        this.R = typedArrayObtainStyledAttributes.getColor(27, Color.parseColor("#ffffff"));
        this.S = typedArrayObtainStyledAttributes.getColor(29, Color.parseColor("#ffffff"));
        this.T = typedArrayObtainStyledAttributes.getInt(26, 0);
        this.U = typedArrayObtainStyledAttributes.getBoolean(25, false);
        this.t = typedArrayObtainStyledAttributes.getBoolean(23, false);
        this.u = typedArrayObtainStyledAttributes.getDimension(24, b(-1.0f));
        this.v = typedArrayObtainStyledAttributes.getInt(21, 16);
        this.s = typedArrayObtainStyledAttributes.getDimension(22, (this.t || this.u > 0.0f) ? b(0.0f) : b(20.0f));
        this.c0 = typedArrayObtainStyledAttributes.getColor(17, 0);
        this.f0 = typedArrayObtainStyledAttributes.getFloat(20, 0.0f);
        this.d0 = typedArrayObtainStyledAttributes.getFloat(18, 0.0f);
        this.e0 = typedArrayObtainStyledAttributes.getFloat(19, 0.0f);
        this.selectGradientEnable = typedArrayObtainStyledAttributes.getBoolean(30, false);
        this.j = typedArrayObtainStyledAttributes.getInt(31, 0);
        typedArrayObtainStyledAttributes.recycle();
        paint.setTextSize(this.Q);
        if (this.a0) {
            this.z = new int[]{this.mIndicatorStartColor, this.mIndicatorEndColor};
        }
        attributeSet.getClass();
        String attributeValue = attributeSet.getAttributeValue("http://schemas.android.com/apk/res/android", "layout_height");
        if (!Intrinsics.b(attributeValue, "-1") && !Intrinsics.b(attributeValue, "-2")) {
            TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes(attributeSet, new int[]{R.attr.layout_height});
            typedArrayObtainStyledAttributes2.getClass();
            this.V = typedArrayObtainStyledAttributes2.getDimensionPixelSize(0, -2);
            typedArrayObtainStyledAttributes2.recycle();
        }
        this.l0 = new bj0(this, 6);
    }

    public final void a() {
        int i2 = this.e;
        LinearLayout linearLayout = this.d;
        View childAt = linearLayout.getChildAt(i2);
        float left = childAt.getLeft();
        float right = childAt.getRight();
        int i3 = this.r;
        Paint paint = this.i0;
        if (i3 == 0 && this.I) {
            this.h0 = ((right - left) - paint.measureText(((TextView) childAt.findViewById(com.newleaf.app.android.victor.R.id.tv_tab_title)).getText().toString())) / 2.0f;
        }
        int i4 = this.e;
        if (i4 < this.tabCount - 1) {
            View childAt2 = linearLayout.getChildAt(i4 + 1);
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
            if (this.r == 0 && this.I) {
                float fMeasureText = ((right2 - left2) - paint.measureText(((TextView) childAt2.findViewById(com.newleaf.app.android.victor.R.id.tv_tab_title)).getText().toString())) / 2.0f;
                float f2 = this.h0;
                this.h0 = y02.a(fMeasureText, f2, this.g, f2);
            }
        }
        int i5 = (int) left;
        Rect rect = this.k;
        rect.left = i5;
        int i6 = (int) right;
        rect.right = i6;
        if (this.r == 0 && this.I) {
            float f3 = this.h0;
            rect.left = (int) ((left + f3) - 1.0f);
            rect.right = (int) ((right - f3) - 1.0f);
        }
        Rect rect2 = this.l;
        rect2.left = i5;
        rect2.right = i6;
        if (this.B >= 0.0f) {
            float width = ((childAt.getWidth() - this.B) / 2.0f) + childAt.getLeft();
            TextView textView = (TextView) childAt.findViewById(com.newleaf.app.android.victor.R.id.tv_tab_title);
            int iT = StringsKt.T(textView.getText().toString(), "（", 0, false, 6);
            if (iT > -1) {
                width = childAt.getLeft() + textView.getLeft() + ((paint.measureText(textView.getText().toString().substring(0, iT)) - this.B) / 2.0f);
            }
            int i7 = this.e;
            if (i7 < this.tabCount - 1) {
                View childAt3 = linearLayout.getChildAt(i7 + 1);
                boolean zX2 = ji1.x();
                float f4 = this.g;
                if (zX2) {
                    width -= f4 * ((childAt.getWidth() / 2) + (childAt3.getWidth() / 2));
                } else {
                    width += f4 * ((childAt3.getWidth() / 2) + (childAt.getWidth() / 2));
                }
            }
            int i8 = (int) width;
            rect.left = i8;
            rect.right = (int) (i8 + this.B);
        }
    }

    public final int b(float f) {
        return (int) ((f * this.a.getResources().getDisplayMetrics().density) + 0.5f);
    }

    public final void c(int i2) {
        int i3 = this.tabCount;
        if (i2 >= i3) {
            i2 = i3 - 1;
        }
        View childAt = this.d.getChildAt(i2);
        View viewFindViewById = childAt != null ? childAt.findViewById(com.newleaf.app.android.victor.R.id.rtv_msg_tip) : null;
        MsgView msgView = viewFindViewById instanceof MsgView ? (MsgView) viewFindViewById : null;
        if (msgView != null) {
            msgView.setVisibility(8);
        }
    }

    public final void d() {
        int i2;
        LinearLayout linearLayout = this.d;
        linearLayout.removeAllViews();
        ArrayList arrayList = this.c;
        int size = arrayList.size();
        this.tabCount = size;
        int i3 = 0;
        while (true) {
            i2 = 3;
            if (i3 >= size) {
                break;
            }
            View viewInflate = View.inflate(this.a, com.newleaf.app.android.victor.R.layout.common_layout_tab, null);
            viewInflate.getClass();
            String str = (String) arrayList.get(i3);
            TextView textView = (TextView) viewInflate.findViewById(com.newleaf.app.android.victor.R.id.tv_tab_title);
            if (textView != null) {
                textView.setSingleLine(false);
            }
            int i4 = this.c0;
            if (i4 != 0 && !r32.z().booleanValue() && textView != null) {
                textView.setShadowLayer(this.f0, this.d0, this.e0, i4);
            }
            if (str != null) {
                if (textView != null) {
                    textView.setText(str);
                }
                if (i3 == 0) {
                    int[] iArr = this.z;
                    iArr.getClass();
                    iArr[0] = this.mIndicatorStartColor;
                    iArr[1] = this.mIndicatorEndColor;
                    this.m.setColors(iArr);
                    invalidate();
                }
            }
            viewInflate.setOnClickListener(new vw7(this, i3, 3));
            float f = 1.0f;
            LinearLayout.LayoutParams layoutParams = this.t ? new LinearLayout.LayoutParams(0, -1, 1.0f) : new LinearLayout.LayoutParams(-2, -1);
            if (this.u > 0.0f) {
                layoutParams = new LinearLayout.LayoutParams((int) this.u, -1);
            }
            int i5 = this.v;
            if (textView != null && layoutParams.height == -1) {
                ViewGroup.LayoutParams layoutParams2 = textView.getLayoutParams();
                ConstraintLayout.LayoutParams layoutParams3 = layoutParams2 instanceof ConstraintLayout.LayoutParams ? (ConstraintLayout.LayoutParams) layoutParams2 : null;
                if (layoutParams3 != null) {
                    if (i5 == 48) {
                        f = 0.0f;
                    } else if (i5 != 80) {
                        f = 0.5f;
                    }
                    layoutParams3.F = f;
                    textView.setLayoutParams(layoutParams3);
                }
            }
            layoutParams.gravity = i5;
            linearLayout.addView(viewInflate, i3, layoutParams);
            i3++;
        }
        l();
        if (ji1.x()) {
            post(new iub(this, i2));
        }
    }

    public final void e() {
        int left;
        LinearLayout linearLayout = this.d;
        try {
            if (this.tabCount > 0 && this.e < linearLayout.getChildCount()) {
                int width = (int) (this.g * linearLayout.getChildAt(this.e).getWidth());
                if (ji1.x()) {
                    int i2 = this.e;
                    left = (i2 == 0 && width == 0) ? linearLayout.getChildAt(i2).getRight() - ((getWidth() - getPaddingLeft()) - getPaddingRight()) : linearLayout.getChildAt(i2).getLeft() - width;
                } else {
                    left = linearLayout.getChildAt(this.e).getLeft() + width;
                }
                if (this.e > 0 || width > 0) {
                    int width2 = left - ((getWidth() / 2) - getPaddingLeft());
                    a();
                    Rect rect = this.l;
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

    public final void f(int i2, ArrayList arrayList) {
        this.e = i2;
        this.f = i2;
        ArrayList arrayList2 = this.c;
        arrayList2.clear();
        arrayList2.addAll(arrayList);
        d();
    }

    public final void g(ViewPager2 viewPager2, ArrayList arrayList, q14 q14Var) {
        ArrayList arrayList2 = this.c;
        arrayList2.clear();
        if (arrayList != null) {
            arrayList2.addAll(arrayList);
        }
        this.b = viewPager2;
        if (q14Var != null && viewPager2 != null) {
            viewPager2.setAdapter(q14Var);
        }
        ViewPager2 viewPager3 = this.b;
        bj0 bj0Var = this.l0;
        if (viewPager3 != null) {
            viewPager3.f(bj0Var);
        }
        ViewPager2 viewPager4 = this.b;
        if (viewPager4 != null) {
            viewPager4.b(bj0Var);
        }
        d();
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
    public final int getM() {
        return this.M;
    }

    /* JADX INFO: renamed from: getDividerPadding, reason: from getter */
    public final float getO() {
        return this.O;
    }

    /* JADX INFO: renamed from: getDividerWidth, reason: from getter */
    public final float getN() {
        return this.N;
    }

    /* JADX INFO: renamed from: getIndicatorCornerRadius, reason: from getter */
    public final float getC() {
        return this.C;
    }

    /* JADX INFO: renamed from: getIndicatorHeight, reason: from getter */
    public final float getA() {
        return this.A;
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
    public final int getR() {
        return this.r;
    }

    /* JADX INFO: renamed from: getIndicatorWidth, reason: from getter */
    public final float getB() {
        return this.B;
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

    @Nullable
    public final Function1<Integer, Unit> getOnPageSelectedAction() {
        return this.onPageSelectedAction;
    }

    public final boolean getSelectGradientEnable() {
        return this.selectGradientEnable;
    }

    public final int getTabCount() {
        return this.tabCount;
    }

    /* JADX INFO: renamed from: getTabPadding, reason: from getter */
    public final float getS() {
        return this.s;
    }

    /* JADX INFO: renamed from: getTabWidth, reason: from getter */
    public final float getU() {
        return this.u;
    }

    /* JADX INFO: renamed from: getTextBold, reason: from getter */
    public final int getT() {
        return this.T;
    }

    /* JADX INFO: renamed from: getTextSelectColor, reason: from getter */
    public final int getR() {
        return this.R;
    }

    /* JADX INFO: renamed from: getTextUnselectColor, reason: from getter */
    public final int getS() {
        return this.S;
    }

    /* JADX INFO: renamed from: getTextsize, reason: from getter */
    public final float getP() {
        return this.P;
    }

    /* JADX INFO: renamed from: getUnderlineColor, reason: from getter */
    public final int getJ() {
        return this.J;
    }

    /* JADX INFO: renamed from: getUnderlineHeight, reason: from getter */
    public final float getK() {
        return this.K;
    }

    public final void h(int i2) {
        int i3 = this.tabCount;
        if (i2 >= i3) {
            i2 = i3 - 1;
        }
        if (i2 >= i3) {
            i2 = i3 - 1;
        }
        LinearLayout linearLayout = this.d;
        View childAt = linearLayout.getChildAt(i2);
        View viewFindViewById = childAt != null ? childAt.findViewById(com.newleaf.app.android.victor.R.id.rtv_msg_tip) : null;
        MsgView msgView = viewFindViewById instanceof MsgView ? (MsgView) viewFindViewById : null;
        if (msgView != null) {
            try {
                ViewGroup.LayoutParams layoutParams = msgView.getLayoutParams();
                layoutParams.getClass();
                DisplayMetrics displayMetrics = msgView.getResources().getDisplayMetrics();
                msgView.setVisibility(0);
                msgView.setStrokeWidth(0);
                msgView.setText("");
                int i4 = (int) (5.0f * displayMetrics.density);
                layoutParams.width = i4;
                layoutParams.height = i4;
                msgView.setLayoutParams(layoutParams);
            } catch (Exception e) {
                e.printStackTrace();
            }
            SparseArray sparseArray = this.j0;
            if (sparseArray.get(i2) != null) {
                Object obj = sparseArray.get(i2);
                obj.getClass();
                if (((Boolean) obj).booleanValue()) {
                    return;
                }
            }
            int i5 = this.tabCount;
            View childAt2 = linearLayout.getChildAt(i2 >= i5 ? i5 - 1 : i2);
            View viewFindViewById2 = childAt2 != null ? childAt2.findViewById(com.newleaf.app.android.victor.R.id.rtv_msg_tip) : null;
            MsgView msgView2 = viewFindViewById2 instanceof MsgView ? (MsgView) viewFindViewById2 : null;
            if (msgView2 != null) {
                View viewFindViewById3 = childAt2.findViewById(com.newleaf.app.android.victor.R.id.tv_tab_title);
                viewFindViewById3.getClass();
                float f = this.P;
                Paint paint = this.i0;
                paint.setTextSize(f);
                float fMeasureText = paint.measureText(((TextView) viewFindViewById3).getText().toString());
                float fDescent = paint.descent() - paint.ascent();
                ViewGroup.LayoutParams layoutParams2 = msgView2.getLayoutParams();
                if (layoutParams2 != null && (layoutParams2 instanceof ConstraintLayout.LayoutParams)) {
                    ConstraintLayout.LayoutParams layoutParams3 = (ConstraintLayout.LayoutParams) layoutParams2;
                    float f2 = this.u;
                    layoutParams3.setMarginStart(f2 >= 0.0f ? (int) ((fMeasureText / 2.0f) + (f2 / 2.0f) + b(2.0f)) : (int) (this.s + fMeasureText + b(2.0f)));
                    int i6 = this.V;
                    ((ViewGroup.MarginLayoutParams) layoutParams3).topMargin = i6 > 0 ? (((int) (i6 - fDescent)) / 2) - b(-1.0f) : 0;
                    msgView2.setLayoutParams(layoutParams2);
                }
            }
            sparseArray.put(i2, Boolean.TRUE);
        }
    }

    public final int i(float f) {
        return (int) ((f * this.a.getResources().getDisplayMetrics().scaledDensity) + 0.5f);
    }

    public final void j(TextView textView, boolean z) {
        if (!this.selectGradientEnable || !z) {
            textView.getPaint().setShader(null);
            textView.invalidate();
            return;
        }
        float fMeasureText = textView.getPaint().measureText(textView.getText().toString());
        float fIntValue = 1.0f;
        if (fMeasureText < 1.0f) {
            fMeasureText = 1.0f;
        }
        int height = (textView.getHeight() - textView.getPaddingTop()) - textView.getPaddingBottom();
        Integer numValueOf = height > 0 ? Integer.valueOf(height) : null;
        if (numValueOf != null) {
            fIntValue = numValueOf.intValue();
        } else {
            float fDescent = textView.getPaint().descent() - textView.getPaint().ascent();
            if (fDescent >= 1.0f) {
                fIntValue = fDescent;
            }
        }
        int i2 = this.j;
        textView.getPaint().setShader(new LinearGradient(0.0f, 0.0f, i2 == 1 ? 0.0f : fMeasureText, i2 == 1 ? fIntValue : 0.0f, this.mIndicatorStartColor, this.mIndicatorEndColor, Shader.TileMode.CLAMP));
        textView.invalidate();
    }

    public final void k(int i2) {
        int i3 = this.tabCount;
        int i4 = 0;
        while (i4 < i3) {
            View childAt = this.d.getChildAt(i4);
            boolean z = i4 == i2;
            TextView textView = (TextView) childAt.findViewById(com.newleaf.app.android.victor.R.id.tv_tab_title);
            textView.setTextColor(z ? this.R : this.S);
            textView.setTextSize(0, z ? this.Q : this.P);
            if (this.T == 1) {
                if (z) {
                    w34.N(textView, null);
                } else {
                    w34.O(textView);
                }
            }
            if (z) {
                int[] iArr = this.z;
                iArr.getClass();
                iArr[0] = this.mIndicatorStartColor;
                iArr[1] = this.mIndicatorEndColor;
                this.m.setColors(iArr);
                invalidate();
            }
            j(textView, z);
            i4++;
        }
    }

    public final void l() {
        int i2 = this.tabCount;
        int i3 = 0;
        while (i3 < i2) {
            View viewFindViewById = this.d.getChildAt(i3).findViewById(com.newleaf.app.android.victor.R.id.tv_tab_title);
            viewFindViewById.getClass();
            TextView textView = (TextView) viewFindViewById;
            textView.setTextColor(i3 == this.f ? this.R : this.S);
            textView.setTextSize(0, i3 == this.f ? this.Q : this.P);
            int i4 = (int) this.s;
            textView.setPadding(i4, 0, i4, 0);
            if (this.U) {
                String upperCase = textView.getText().toString().toUpperCase(Locale.ROOT);
                upperCase.getClass();
                textView.setText(upperCase);
            }
            int i5 = this.T;
            boolean z = true;
            if (i5 == 0) {
                w34.O(textView);
            } else if (i5 != 1) {
                if (i5 == 2) {
                    w34.N(textView, null);
                }
            } else if (i3 == this.f) {
                w34.N(textView, null);
            } else {
                w34.O(textView);
            }
            if (i3 != this.f) {
                z = false;
            }
            j(textView, z);
            i3++;
        }
    }

    public final void m(int i2) {
        int i3 = this.tabCount;
        int i4 = 0;
        while (i4 < i3) {
            View viewFindViewById = this.d.getChildAt(i4).findViewById(com.newleaf.app.android.victor.R.id.tv_tab_title);
            TextView textView = viewFindViewById instanceof TextView ? (TextView) viewFindViewById : null;
            if (textView != null) {
                textView.setTextColor(i4 == i2 ? this.R : this.S);
                j(textView, i4 == i2);
            }
            i4++;
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        Canvas canvas2;
        canvas.getClass();
        super.onDraw(canvas);
        if (isInEditMode() || this.tabCount <= 0) {
            return;
        }
        int height = getHeight();
        int paddingLeft = getPaddingLeft();
        float f = this.N;
        LinearLayout linearLayout = this.d;
        if (f > 0.0f) {
            Paint paint = this.o;
            paint.setStrokeWidth(f);
            paint.setColor(this.M);
            int i2 = this.tabCount - 1;
            for (int i3 = 0; i3 < i2; i3++) {
                View childAt = linearLayout.getChildAt(i3);
                float f2 = paddingLeft;
                canvas.drawLine(childAt.getRight() + f2, this.O, f2 + childAt.getRight(), height - this.O, paint);
            }
        }
        if (this.K > 0.0f) {
            int i4 = this.J;
            Paint paint2 = this.n;
            paint2.setColor(i4);
            if (this.L == 80) {
                float f3 = paddingLeft;
                float f4 = height;
                canvas2 = canvas;
                canvas2.drawRect(f3, f4 - this.K, linearLayout.getWidth() + f3, f4, paint2);
            } else {
                float f5 = paddingLeft;
                canvas2 = canvas;
                canvas2.drawRect(f5, 0.0f, linearLayout.getWidth() + f5, this.K, paint2);
            }
        } else {
            canvas2 = canvas;
        }
        a();
        int i5 = this.r;
        Rect rect = this.k;
        if (i5 == 1) {
            if (this.A > 0.0f) {
                int i6 = this.w;
                Paint paint3 = this.p;
                paint3.setColor(i6);
                Path path = this.q;
                path.reset();
                float f6 = paddingLeft;
                float f7 = height;
                path.moveTo(rect.left + f6, f7);
                path.lineTo((rect.left / 2) + paddingLeft + (rect.right / 2), f7 - this.A);
                path.lineTo(f6 + rect.right, f7);
                path.close();
                canvas2.drawPath(path, paint3);
                return;
            }
            return;
        }
        float f8 = this.A;
        float f9 = this.indicatorMarginBottom;
        float f10 = this.indicatorMarginRight;
        float f11 = this.indicatorMarginLeft;
        float f12 = this.indicatorMarginTop;
        GradientDrawable gradientDrawable = this.m;
        if (i5 != 2) {
            if (f8 > 0.0f) {
                if (this.a0) {
                    gradientDrawable.setColors(this.z);
                }
                gradientDrawable.setGradientType(0);
                gradientDrawable.setOrientation(GradientDrawable.Orientation.LEFT_RIGHT);
                if (this.H == 80) {
                    gradientDrawable.setBounds(((int) f11) + paddingLeft + rect.left, (height - ((int) this.A)) - ((int) f9), (paddingLeft + rect.right) - ((int) f10), height - ((int) f9));
                } else {
                    gradientDrawable.setBounds(((int) f11) + paddingLeft + rect.left, (int) f12, (paddingLeft + rect.right) - ((int) f10), ((int) this.A) + ((int) f12));
                }
                gradientDrawable.setCornerRadius(this.C);
                gradientDrawable.draw(canvas2);
                return;
            }
            return;
        }
        if (f8 < 0.0f) {
            this.A = (height - f12) - f9;
        }
        float f13 = this.A;
        if (f13 > 0.0f) {
            float f14 = this.C;
            if (f14 < 0.0f || f14 > f13 / 2.0f) {
                this.C = f13 / 2.0f;
            }
            gradientDrawable.setColor(this.w);
            gradientDrawable.setBounds(((int) f11) + paddingLeft + rect.left, (int) f12, (int) ((paddingLeft + rect.right) - f10), (int) (f12 + this.A));
            gradientDrawable.setCornerRadius(this.C);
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
                k(this.e);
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
        this.M = i2;
        invalidate();
    }

    public final void setDividerPadding(float f) {
        this.O = b(f);
        invalidate();
    }

    public final void setDividerWidth(float f) {
        this.N = b(f);
        invalidate();
    }

    public final void setIndicatorColor(int indicatorColor) {
        this.w = indicatorColor;
        invalidate();
    }

    public final void setIndicatorCornerRadius(float f) {
        this.C = b(f);
        invalidate();
    }

    public final void setIndicatorGravity(int indicatorGravity) {
        this.H = indicatorGravity;
        invalidate();
    }

    public final void setIndicatorHeight(float f) {
        this.A = b(f);
        invalidate();
    }

    public final void setIndicatorStyle(int i2) {
        this.r = i2;
        invalidate();
    }

    public final void setIndicatorWidth(float f) {
        this.B = b(f);
        invalidate();
    }

    public final void setIndicatorWidthEqualTitle(boolean indicatorWidthEqualTitle) {
        this.I = indicatorWidthEqualTitle;
        invalidate();
    }

    public final void setMIndicatorEndColor(int i2) {
        this.mIndicatorEndColor = i2;
    }

    public final void setMIndicatorStartColor(int i2) {
        this.mIndicatorStartColor = i2;
    }

    public final void setOnPageSelectedAction(@Nullable Function1<? super Integer, Unit> function1) {
        this.onPageSelectedAction = function1;
    }

    public final void setOnTabSelectListener(@Nullable af7 listener) {
        this.k0 = listener;
    }

    public final void setSelectGradientEnable(boolean z) {
        this.selectGradientEnable = z;
    }

    public final void setSnapOnTabClick(boolean snapOnTabClick) {
        this.W = snapOnTabClick;
    }

    public final void setTabCanclick(boolean canclick) {
        this.b0 = canclick;
    }

    public final void setTabCount(int i2) {
        this.tabCount = i2;
    }

    public final void setTabPadding(float f) {
        this.s = b(f);
        l();
    }

    public final void setTabSpaceEqual(boolean z) {
        this.t = z;
        l();
    }

    public final void setTabWidth(float f) {
        this.u = b(f);
        l();
    }

    public final void setTextAllCaps(boolean z) {
        this.U = z;
        l();
    }

    public final void setTextBold(int i2) {
        this.T = i2;
        l();
    }

    public final void setTextSelectColor(int i2) {
        this.R = i2;
        m(this.f);
    }

    public final void setTextUnselectColor(int i2) {
        this.S = i2;
        m(this.f);
    }

    public final void setTextsize(float f) {
        this.P = i(f);
        l();
    }

    public final void setUnderlineColor(int i2) {
        this.J = i2;
        invalidate();
    }

    public final void setUnderlineGravity(int underlineGravity) {
        this.L = underlineGravity;
        invalidate();
    }

    public final void setUnderlineHeight(float f) {
        this.K = b(f);
        invalidate();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public XSlidingTabLayout2(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        context.getClass();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public XSlidingTabLayout2(Context context) {
        this(context, null, 0, 6, null);
        context.getClass();
    }

    public /* synthetic */ XSlidingTabLayout2(Context context, AttributeSet attributeSet, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i3 & 2) != 0 ? null : attributeSet, (i3 & 4) != 0 ? 0 : i2);
    }
}
