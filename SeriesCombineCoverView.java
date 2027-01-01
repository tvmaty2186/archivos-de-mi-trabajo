package com.newleaf.app.android.victor.hall.discover;

import android.app.Activity;
import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.util.ImageProcessOptions;
import defpackage.fz1;
import defpackage.gd9;
import defpackage.id9;
import defpackage.jd9;
import defpackage.kd9;
import defpackage.lu0;
import defpackage.m31;
import defpackage.m96;
import defpackage.mv8;
import defpackage.nd9;
import defpackage.nw7;
import defpackage.px8;
import defpackage.qdb;
import defpackage.qt4;
import defpackage.r32;
import defpackage.wu8;
import defpackage.y02;
import defpackage.y09;
import defpackage.yz7;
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
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u001d\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0011\u0010\t\u001a\u0004\u0018\u00010\bH\u0002¢\u0006\u0004\b\t\u0010\nR#\u0010\u0011\u001a\n \f*\u0004\u0018\u00010\u000b0\u000b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0012"}, d2 = {"Lcom/newleaf/app/android/victor/hall/discover/SeriesCombineCoverView;", "Landroid/widget/FrameLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "Lmv8;", "getAvailableRequestManager", "()Lmv8;", "Lqdb;", "kotlin.jvm.PlatformType", "a", "Lkotlin/Lazy;", "getMBinding", "()Lqdb;", "mBinding", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class SeriesCombineCoverView extends FrameLayout {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final Lazy mBinding;
    public List b;
    public int c;
    public final ArrayList d;
    public mv8 e;
    public boolean f;
    public boolean g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f2007h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public kd9 f2008i;
    public float j;
    public final yz7 k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SeriesCombineCoverView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        context.getClass();
        this.mBinding = kotlin.a.b(new nw7(this, 13));
        this.b = EmptyList.INSTANCE;
        this.d = new ArrayList();
        this.j = 1.0f;
        float fB = z69.b(12.0f);
        this.k = new yz7(this, 18);
        id9.a(this, fB);
        getMBinding().u.setCenterShadowEnabled(!r32.z().booleanValue());
        View view = getMBinding().v;
        int[] iArr = id9.a;
        int i2 = iArr[0];
        int i3 = iArr[1];
        int i4 = iArr[2];
        view.setBackground(r32.z().booleanValue() ? new ColorDrawable(i4) : new gd9(new int[]{i2, i3, i4}));
        getMBinding().w.setBackground(new ColorDrawable(id9.b));
        f();
    }

    public static final void a(SeriesCombineCoverView seriesCombineCoverView, List list, LinkedHashMap linkedHashMap) {
        SeriesCombineCoverImageView seriesCombineCoverImageView = seriesCombineCoverView.getMBinding().u;
        seriesCombineCoverImageView.getClass();
        seriesCombineCoverImageView.setVisibility(0);
        seriesCombineCoverView.getMBinding().u.b(list, linkedHashMap);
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

    private final qdb getMBinding() {
        return (qdb) this.mBinding.getValue();
    }

    public final kd9 b() {
        return new kd9(id9.c(105.0f, this.j), id9.c(140.0f, this.j), id9.c(108.0f, this.j), id9.c(144.0f, this.j), id9.c(8.0f, this.j));
    }

    public final void c() {
        if (this.f2007h) {
            removeCallbacks(this.k);
            this.f2007h = false;
        }
        this.c++;
        mv8 mv8Var = this.e;
        ArrayList arrayList = this.d;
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
        this.e = null;
        this.f = false;
        this.g = false;
        getMBinding().u.c();
    }

    public final void d(List list) {
        kd9 kd9VarB = b();
        c();
        f();
        mv8 availableRequestManager = getAvailableRequestManager();
        if (availableRequestManager == null) {
            return;
        }
        this.f2008i = kd9VarB;
        this.f = true;
        this.g = false;
        int i2 = this.c + 1;
        this.c = i2;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        this.e = availableRequestManager;
        Iterator it = list.iterator();
        while (it.hasNext()) {
            nd9 nd9Var = (nd9) it.next();
            zb4 zb4Var = new zb4(i2, this, linkedHashMap, nd9Var, list, 2);
            this.d.add(zb4Var);
            int i3 = nd9Var.a == 2 ? kd9VarB.c : kd9VarB.a;
            wu8 wu8VarH = availableRequestManager.h();
            List list2 = qt4.a;
            wu8 wu8Var = (wu8) ((wu8) wu8VarH.S(qt4.a(nd9Var.b, new ImageProcessOptions(Integer.valueOf(i3), null, null, 6, null))).t(i3, nd9Var.a == 2 ? kd9VarB.d : kd9VarB.b)).E(new m31(), new y09(kd9VarB.e));
            wu8Var.L(zb4Var, null, wu8Var, lu0.g);
        }
    }

    public final void e(int i2, int i3, int i4, int i5, int i6, String str, String str2, String str3, String str4, String str5) {
        getMBinding().t.setText(str4);
        getMBinding().s.setText(str5);
        getMBinding().v.setBackground(r32.z().booleanValue() ? new ColorDrawable(i6) : new gd9(new int[]{i2, i3, i4}));
        getMBinding().w.setBackground(new ColorDrawable(i5));
        List listB = id9.b(str, str2, str3);
        if (listB.isEmpty()) {
            this.b = EmptyList.INSTANCE;
            c();
            f();
        } else {
            if (listB.equals(this.b) && ((this.f || this.g) && Intrinsics.b(this.f2008i, b()))) {
                return;
            }
            this.b = listB;
            d(listB);
        }
    }

    public final void f() {
        SeriesCombineCoverImageView seriesCombineCoverImageView = getMBinding().u;
        seriesCombineCoverImageView.getClass();
        seriesCombineCoverImageView.setVisibility(0);
        getMBinding().u.c();
    }

    public final void g(int i2) {
        if (i2 <= 0) {
            return;
        }
        float fB = z69.b(169.0f);
        this.j = fB > 0.0f ? i2 / fB : 1.0f;
        ConstraintLayout constraintLayout = getMBinding().q;
        constraintLayout.getClass();
        id9.f(-2, constraintLayout);
        ConstraintLayout constraintLayout2 = getMBinding().r;
        constraintLayout2.getClass();
        id9.f(m96.c((i2 * 154.0f) / 169.0f), constraintLayout2);
        SeriesCombineCoverImageView seriesCombineCoverImageView = getMBinding().u;
        int iC = id9.c(105.0f, this.j);
        int iC2 = id9.c(140.0f, this.j);
        int iC3 = id9.c(108.0f, this.j);
        int iC4 = id9.c(144.0f, this.j);
        int iC5 = id9.c(12.75f, this.j);
        int iC6 = id9.c(51.25f, this.j);
        int iC7 = id9.c(30.5f, this.j);
        int iC8 = id9.c(19.49f, this.j);
        seriesCombineCoverImageView.e(new jd9(iC, iC2, iC3, iC4, iC5, iC6, iC7, iC8, id9.c(12.0f, this.j), id9.c(8.0f, this.j), id9.c(4.0f, this.j), id9.c(4.0f, this.j), iC8, iC8));
        if (this.b.isEmpty()) {
            return;
        }
        if ((!this.f && !this.g) || this.f2007h || Intrinsics.b(this.f2008i, b())) {
            return;
        }
        this.f2007h = true;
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
        int iA = z69.a(169.0f);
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
        g(iA);
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(iA, 1073741824), i3);
    }

    @Override // android.view.View
    public final void onSizeChanged(int i2, int i3, int i4, int i5) {
        super.onSizeChanged(i2, i3, i4, i5);
        g(i2);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public SeriesCombineCoverView(Context context) {
        this(context, null, 2, 0 == true ? 1 : 0);
        context.getClass();
    }

    public /* synthetic */ SeriesCombineCoverView(Context context, AttributeSet attributeSet, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet);
    }
}
