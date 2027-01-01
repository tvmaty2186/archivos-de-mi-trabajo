package com.newleaf.app.android.victor.hall.discover;

import android.app.Activity;
import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.appcompat.widget.AppCompatTextView;
import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.util.ImageProcessOptions;
import defpackage.a9b;
import defpackage.cc4;
import defpackage.fz1;
import defpackage.id9;
import defpackage.jd9;
import defpackage.kd9;
import defpackage.lu0;
import defpackage.lw3;
import defpackage.m31;
import defpackage.m96;
import defpackage.mv8;
import defpackage.n03;
import defpackage.nd9;
import defpackage.pq1;
import defpackage.px8;
import defpackage.qt4;
import defpackage.r32;
import defpackage.wu8;
import defpackage.xr2;
import defpackage.y02;
import defpackage.y09;
import defpackage.z69;
import defpackage.zb4;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u001d\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0011\u0010\t\u001a\u0004\u0018\u00010\bH\u0002¢\u0006\u0004\b\t\u0010\nR#\u0010\u0011\u001a\n \f*\u0004\u0018\u00010\u000b0\u000b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0012"}, d2 = {"Lcom/newleaf/app/android/victor/hall/discover/GridSeriesCombineCoverView;", "Landroid/widget/FrameLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "Lmv8;", "getAvailableRequestManager", "()Lmv8;", "La9b;", "kotlin.jvm.PlatformType", "a", "Lkotlin/Lazy;", "getMBinding", "()La9b;", "mBinding", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class GridSeriesCombineCoverView extends FrameLayout {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final Lazy mBinding;
    public List b;
    public final ArrayList c;
    public mv8 d;
    public int e;
    public boolean f;
    public boolean g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f2001h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public kd9 f2002i;
    public float j;
    public final lw3 k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GridSeriesCombineCoverView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        context.getClass();
        this.mBinding = kotlin.a.b(new xr2(this, 6));
        this.b = EmptyList.INSTANCE;
        this.c = new ArrayList();
        this.j = 1.0f;
        float fB = z69.b(12.0f);
        this.k = new lw3(this, 5);
        id9.a(this, fB);
        getMBinding().t.setCenterShadowEnabled(!r32.z().booleanValue());
        int[] iArr = id9.a;
        int i2 = iArr[0];
        int i3 = iArr[1];
        int i4 = iArr[2];
        e(i2, i3, i4, id9.b, i4);
        g();
    }

    public static final void a(GridSeriesCombineCoverView gridSeriesCombineCoverView, List list, LinkedHashMap linkedHashMap) {
        AppCompatTextView appCompatTextView = gridSeriesCombineCoverView.getMBinding().r;
        appCompatTextView.getClass();
        CharSequence text = gridSeriesCombineCoverView.getMBinding().r.getText();
        text.getClass();
        appCompatTextView.setVisibility(text.length() > 0 ? 0 : 8);
        SeriesCombineCoverImageView seriesCombineCoverImageView = gridSeriesCombineCoverView.getMBinding().t;
        seriesCombineCoverImageView.getClass();
        seriesCombineCoverImageView.setVisibility(0);
        gridSeriesCombineCoverView.getMBinding().t.b(list, linkedHashMap);
    }

    private final mv8 getAvailableRequestManager() {
        Object objH;
        Context context = getContext();
        context.getClass();
        Activity activityB = com.newleaf.app.android.victor.common.a.b(context);
        if ((activityB != null && activityB.isFinishing()) || (activityB != null && activityB.isDestroyed())) {
            return null;
        }
        try {
            px8 px8Var = Result.Companion;
            objH = Result.m806constructorimpl(com.bumptech.glide.a.e(this));
        } catch (Throwable th) {
            px8 px8Var2 = Result.Companion;
            objH = y02.h(th);
        }
        return (mv8) (Result.m812isFailureimpl(objH) ? null : objH);
    }

    private final a9b getMBinding() {
        return (a9b) this.mBinding.getValue();
    }

    public final kd9 b() {
        return new kd9(id9.c(72.0f, this.j), id9.c(96.0f, this.j), id9.c(75.0f, this.j), id9.c(100.0f, this.j), id9.c(8.0f, this.j));
    }

    public final void c() {
        if (this.f2001h) {
            removeCallbacks(this.k);
            this.f2001h = false;
        }
        this.e++;
        mv8 mv8Var = this.d;
        ArrayList arrayList = this.c;
        if (mv8Var != null) {
            int size = arrayList.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList.get(i2);
                i2++;
                mv8Var.l((fz1) obj);
            }
        }
        arrayList.clear();
        this.d = null;
        this.f = false;
        this.g = false;
        getMBinding().t.c();
    }

    public final void d(List list) {
        kd9 kd9VarB = b();
        c();
        g();
        mv8 availableRequestManager = getAvailableRequestManager();
        if (availableRequestManager == null) {
            return;
        }
        this.f2002i = kd9VarB;
        this.f = true;
        this.g = false;
        int i2 = this.e + 1;
        this.e = i2;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        this.d = availableRequestManager;
        Iterator it = list.iterator();
        while (it.hasNext()) {
            nd9 nd9Var = (nd9) it.next();
            zb4 zb4Var = new zb4(i2, this, linkedHashMap, nd9Var, list, 0);
            this.c.add(zb4Var);
            int i3 = nd9Var.a == 2 ? kd9VarB.c : kd9VarB.a;
            wu8 wu8VarH = availableRequestManager.h();
            List list2 = qt4.a;
            wu8 wu8Var = (wu8) ((wu8) wu8VarH.S(qt4.a(nd9Var.b, new ImageProcessOptions(Integer.valueOf(i3), null, null, 6, null))).t(i3, nd9Var.a == 2 ? kd9VarB.d : kd9VarB.b)).E(new m31(), new y09(kd9VarB.e));
            wu8Var.L(zb4Var, null, wu8Var, lu0.g);
        }
    }

    public final void e(int i2, int i3, int i4, int i5, int i6) {
        getMBinding().s.setBackground(new ColorDrawable(i5));
        if (r32.z().booleanValue()) {
            getMBinding().u.setBackground(new ColorDrawable(i6));
        } else {
            getMBinding().u.setBackground(new cc4(i2, i3, i4));
        }
    }

    public final void f(String str, String str2, String str3, String str4, int i2, int i3, int i4, int i5, int i6) {
        getMBinding().r.setText(str4);
        e(i2, i3, i4, i5, i6);
        List listB = id9.b(str, str2, str3);
        if (listB.isEmpty()) {
            this.b = EmptyList.INSTANCE;
            c();
            g();
        } else {
            if (listB.equals(this.b) && ((this.f || this.g) && Intrinsics.b(this.f2002i, b()))) {
                return;
            }
            this.b = listB;
            d(listB);
        }
    }

    public final void g() {
        AppCompatTextView appCompatTextView = getMBinding().r;
        appCompatTextView.getClass();
        CharSequence text = getMBinding().r.getText();
        text.getClass();
        appCompatTextView.setVisibility(text.length() > 0 ? 0 : 8);
        SeriesCombineCoverImageView seriesCombineCoverImageView = getMBinding().t;
        seriesCombineCoverImageView.getClass();
        seriesCombineCoverImageView.setVisibility(0);
        getMBinding().t.c();
    }

    public final void h(int i2) {
        Drawable drawableMutate;
        if (i2 <= 0) {
            return;
        }
        float fB = z69.b(111.0f);
        this.j = fB > 0.0f ? i2 / fB : 1.0f;
        View view = getMBinding().u;
        view.getClass();
        id9.f(id9.c(126.0f, this.j), view);
        SeriesCombineCoverImageView seriesCombineCoverImageView = getMBinding().t;
        seriesCombineCoverImageView.getClass();
        id9.f(id9.c(126.0f, this.j), seriesCombineCoverImageView);
        SeriesCombineCoverImageView seriesCombineCoverImageView2 = getMBinding().t;
        int iC = id9.c(72.0f, this.j);
        int iC2 = id9.c(96.0f, this.j);
        int iC3 = id9.c(75.0f, this.j);
        int iC4 = id9.c(100.0f, this.j);
        int iC5 = id9.c(7.2605f, this.j);
        int iC6 = id9.c(31.7405f, this.j);
        int iC7 = id9.c(18.0f, this.j);
        int iC8 = id9.c(18.3945f, this.j);
        seriesCombineCoverImageView2.e(new jd9(iC, iC2, iC3, iC4, iC5, iC6, iC7, iC8, id9.c(16.0f, this.j), id9.c(8.0f, this.j), id9.c(4.0f, this.j), id9.c(4.0f, this.j), iC8, iC8));
        AppCompatTextView appCompatTextView = getMBinding().r;
        appCompatTextView.getClass();
        int iC9 = id9.c(4.0f, this.j);
        ViewGroup.LayoutParams layoutParams = appCompatTextView.getLayoutParams();
        ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
        if (marginLayoutParams != null && marginLayoutParams.bottomMargin != iC9) {
            marginLayoutParams.bottomMargin = iC9;
            appCompatTextView.setLayoutParams(marginLayoutParams);
        }
        Drawable drawable = pq1.getDrawable(getContext(), R.drawable.icon_item_video_catalogue);
        if (drawable == null || (drawableMutate = drawable.mutate()) == null) {
            drawableMutate = null;
        }
        int iC10 = id9.c(12.0f, this.j);
        if (drawableMutate != null) {
            drawableMutate.setBounds(0, 0, iC10, iC10);
        }
        if (drawableMutate != null) {
            n03.g(drawableMutate, pq1.getColor(getContext(), R.color.texticon_primary));
        }
        getMBinding().r.setCompoundDrawablesRelative(drawableMutate, null, null, null);
        getMBinding().r.setCompoundDrawablePadding(id9.c(2.0f, this.j));
        if (this.b.isEmpty()) {
            return;
        }
        if ((!this.f && !this.g) || this.f2001h || Intrinsics.b(this.f2002i, b())) {
            return;
        }
        this.f2001h = true;
        post(this.k);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.b.isEmpty() || this.f || this.g) {
            return;
        }
        d(this.b);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        c();
        super.onDetachedFromWindow();
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i2, int i3) {
        int iA = z69.a(111.0f);
        int mode = View.MeasureSpec.getMode(i2);
        if (mode == Integer.MIN_VALUE || mode == 1073741824) {
            Integer numValueOf = Integer.valueOf(View.MeasureSpec.getSize(i2));
            if (numValueOf.intValue() <= 0) {
                numValueOf = null;
            }
            if (numValueOf != null) {
                iA = numValueOf.intValue();
            }
        }
        int iC = m96.c((iA * 148.0f) / 111.0f);
        h(iA);
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(iA, 1073741824), View.MeasureSpec.makeMeasureSpec(iC, 1073741824));
    }

    @Override // android.view.View
    public final void onSizeChanged(int i2, int i3, int i4, int i5) {
        super.onSizeChanged(i2, i3, i4, i5);
        h(i2);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public GridSeriesCombineCoverView(Context context) {
        this(context, null, 2, 0 == true ? 1 : 0);
        context.getClass();
    }

    public /* synthetic */ GridSeriesCombineCoverView(Context context, AttributeSet attributeSet, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet);
    }
}
