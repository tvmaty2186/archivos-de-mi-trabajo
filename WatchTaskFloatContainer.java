package com.newleaf.app.android.victor.view.floatview;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.RectF;
import android.os.Handler;
import android.os.Looper;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.mbridge.msdk.MBridgeConstans;
import defpackage.ds5;
import defpackage.goa;
import defpackage.i2b;
import defpackage.jl5;
import defpackage.l2c;
import defpackage.olb;
import defpackage.qr5;
import defpackage.re8;
import defpackage.s2b;
import defpackage.slb;
import defpackage.uo5;
import defpackage.zy5;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Calendar;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u000b\u0018\u00002\u00020\u0001:\u0001\u0016B%\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0015\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\r\u0010\u000eJ\u0015\u0010\u0010\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\n¢\u0006\u0004\b\u0010\u0010\u000eR\"\u0010\u0013\u001a\u00020\n8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u000e¨\u0006\u0017"}, d2 = {"Lcom/newleaf/app/android/victor/view/floatview/WatchTaskFloatContainer;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "style", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "", "isActive", "", "setPageActive", "(Z)V", "suppressed", "setSuppressedByPlayStatistics", "C", "Z", "isInited", "()Z", "setInited", "RetractGuideState", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class WatchTaskFloatContainer extends ConstraintLayout {
    public static final /* synthetic */ int F = 0;
    public boolean A;
    public boolean B;

    /* JADX INFO: renamed from: C, reason: from kotlin metadata */
    public boolean isInited;
    public final olb D;
    public final f E;
    public final Test3WatchTaskFloatView s;
    public final Test3WatchTaskFloatView t;
    public final WatchTaskRetractGuideView u;
    public final Handler v;
    public final int[] w;
    public final RectF x;
    public RetractGuideState y;
    public ds5 z;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0004\b\u0082\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001j\u0002\b\u0002j\u0002\b\u0003j\u0002\b\u0004¨\u0006\u0005"}, d2 = {"Lcom/newleaf/app/android/victor/view/floatview/WatchTaskFloatContainer$RetractGuideState;", "", "HIDDEN", "NORMAL", "HIT", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class RetractGuideState {
        public static final RetractGuideState HIDDEN;
        public static final RetractGuideState HIT;
        public static final RetractGuideState NORMAL;
        public static final /* synthetic */ RetractGuideState[] a;
        public static final /* synthetic */ EnumEntries b;

        static {
            RetractGuideState retractGuideState = new RetractGuideState("HIDDEN", 0);
            HIDDEN = retractGuideState;
            RetractGuideState retractGuideState2 = new RetractGuideState("NORMAL", 1);
            NORMAL = retractGuideState2;
            RetractGuideState retractGuideState3 = new RetractGuideState("HIT", 2);
            HIT = retractGuideState3;
            RetractGuideState[] retractGuideStateArr = {retractGuideState, retractGuideState2, retractGuideState3};
            a = retractGuideStateArr;
            b = kotlin.enums.a.a(retractGuideStateArr);
        }

        @NotNull
        public static EnumEntries getEntries() {
            return b;
        }

        public static RetractGuideState valueOf(String str) {
            return (RetractGuideState) Enum.valueOf(RetractGuideState.class, str);
        }

        public static RetractGuideState[] values() {
            return (RetractGuideState[]) a.clone();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WatchTaskFloatContainer(@NotNull Context context, @Nullable AttributeSet attributeSet, int i2) {
        ViewGroup.LayoutParams layoutParams;
        ViewGroup.LayoutParams layoutParams2;
        ViewGroup.LayoutParams layoutParams3;
        ViewGroup.LayoutParams layoutParams4;
        super(context, attributeSet, i2);
        context.getClass();
        Test3WatchTaskFloatView test3WatchTaskFloatView = new Test3WatchTaskFloatView(context, attributeSet, i2);
        this.t = test3WatchTaskFloatView;
        WatchTaskRetractGuideView watchTaskRetractGuideView = new WatchTaskRetractGuideView(context, false ? 1 : 0, 6, 0);
        this.u = watchTaskRetractGuideView;
        this.v = new Handler(Looper.getMainLooper());
        this.w = new int[2];
        this.x = new RectF();
        this.y = RetractGuideState.HIDDEN;
        this.A = true;
        this.D = new olb(this, 1);
        this.E = new f(this);
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, re8.C);
            try {
                typedArrayObtainStyledAttributes.getInt(0, 0);
                typedArrayObtainStyledAttributes.recycle();
            } catch (Throwable th) {
                typedArrayObtainStyledAttributes.recycle();
                throw th;
            }
        }
        watchTaskRetractGuideView.setId(View.generateViewId());
        ConstraintLayout.LayoutParams layoutParams5 = new ConstraintLayout.LayoutParams(0, goa.e(136.0f));
        layoutParams5.t = 0;
        layoutParams5.v = 0;
        layoutParams5.l = 0;
        layoutParams5.setMarginStart(goa.e(12.0f));
        layoutParams5.setMarginEnd(goa.e(12.0f));
        ((ViewGroup.MarginLayoutParams) layoutParams5).bottomMargin = goa.e(12.0f);
        watchTaskRetractGuideView.setLayoutParams(layoutParams5);
        addView(watchTaskRetractGuideView);
        int iB = uo5.c;
        Integer numValueOf = Integer.valueOf(iB);
        int iB2 = uo5.b(numValueOf) > 0 ? uo5.b(numValueOf) : iB;
        ViewGroup.LayoutParams layoutParams6 = test3WatchTaskFloatView.getLayoutParams();
        int i3 = layoutParams6 != null ? layoutParams6.height : 0;
        ViewGroup.LayoutParams layoutParams7 = test3WatchTaskFloatView.getLayoutParams();
        layoutParams7 = layoutParams7 == null ? null : layoutParams7;
        if (layoutParams7 == null) {
            ViewGroup.LayoutParams layoutParams8 = test3WatchTaskFloatView.getLayoutParams();
            int i4 = layoutParams8 != null ? layoutParams8.width : 0;
            ViewGroup.LayoutParams layoutParams9 = test3WatchTaskFloatView.getLayoutParams();
            Object[] objArr = {new ViewGroup.LayoutParams(i4, layoutParams9 != null ? layoutParams9.height : 0)};
            ArrayList arrayList = new ArrayList(1);
            arrayList.add(objArr[0].getClass());
            Class[] clsArr = (Class[]) arrayList.toArray(new Class[0]);
            layoutParams7 = (ViewGroup.LayoutParams) jl5.c(ViewGroup.LayoutParams.class.getDeclaredConstructor((Class[]) Arrays.copyOf(clsArr, clsArr.length)), true, objArr, 1);
        }
        layoutParams7.width = iB2;
        layoutParams7.height = i3;
        test3WatchTaskFloatView.setLayoutParams(layoutParams7);
        Integer numValueOf2 = Integer.valueOf(iB);
        ViewGroup.LayoutParams layoutParams10 = test3WatchTaskFloatView.getLayoutParams();
        int i5 = layoutParams10 != null ? layoutParams10.width : 0;
        iB = uo5.b(numValueOf2) > 0 ? uo5.b(numValueOf2) : iB;
        ViewGroup.LayoutParams layoutParams11 = test3WatchTaskFloatView.getLayoutParams();
        layoutParams11 = layoutParams11 == null ? null : layoutParams11;
        if (layoutParams11 == null) {
            ViewGroup.LayoutParams layoutParams12 = test3WatchTaskFloatView.getLayoutParams();
            int i6 = layoutParams12 != null ? layoutParams12.width : 0;
            ViewGroup.LayoutParams layoutParams13 = test3WatchTaskFloatView.getLayoutParams();
            Object[] objArr2 = {new ViewGroup.LayoutParams(i6, layoutParams13 != null ? layoutParams13.height : 0)};
            ArrayList arrayList2 = new ArrayList(1);
            arrayList2.add(objArr2[0].getClass());
            Class[] clsArr2 = (Class[]) arrayList2.toArray(new Class[0]);
            layoutParams11 = (ViewGroup.LayoutParams) jl5.c(ViewGroup.LayoutParams.class.getDeclaredConstructor((Class[]) Arrays.copyOf(clsArr2, clsArr2.length)), true, objArr2, 1);
        }
        layoutParams11.width = i5;
        layoutParams11.height = iB;
        test3WatchTaskFloatView.setLayoutParams(layoutParams11);
        String str = uo5.d;
        ViewGroup.LayoutParams layoutParams14 = test3WatchTaskFloatView.getLayoutParams();
        ConstraintLayout.LayoutParams layoutParams15 = (ConstraintLayout.LayoutParams) (layoutParams14 instanceof ConstraintLayout.LayoutParams ? layoutParams14 : null);
        if (layoutParams15 != null) {
            layoutParams15.f198i = uo5.c(str);
            layoutParams15.j = -1;
            layoutParams = layoutParams15;
        } else {
            ViewGroup.LayoutParams layoutParams16 = test3WatchTaskFloatView.getLayoutParams();
            int i7 = layoutParams16 != null ? layoutParams16.width : 0;
            ViewGroup.LayoutParams layoutParams17 = test3WatchTaskFloatView.getLayoutParams();
            Object[] objArr3 = {new ViewGroup.LayoutParams(i7, layoutParams17 != null ? layoutParams17.height : 0)};
            ArrayList arrayList3 = new ArrayList(1);
            arrayList3.add(objArr3[0].getClass());
            Class[] clsArr3 = (Class[]) arrayList3.toArray(new Class[0]);
            Object objC = jl5.c(ConstraintLayout.LayoutParams.class.getDeclaredConstructor((Class[]) Arrays.copyOf(clsArr3, clsArr3.length)), true, objArr3, 1);
            ConstraintLayout.LayoutParams layoutParams18 = (ConstraintLayout.LayoutParams) objC;
            layoutParams18.f198i = uo5.c(str);
            layoutParams18.j = -1;
            layoutParams = (ViewGroup.LayoutParams) objC;
        }
        test3WatchTaskFloatView.setLayoutParams(layoutParams);
        ViewGroup.LayoutParams layoutParams19 = test3WatchTaskFloatView.getLayoutParams();
        ConstraintLayout.LayoutParams layoutParams20 = (ConstraintLayout.LayoutParams) (layoutParams19 instanceof ConstraintLayout.LayoutParams ? layoutParams19 : null);
        if (layoutParams20 != null) {
            layoutParams20.f197h = uo5.c(str);
            layoutParams20.g = -1;
            layoutParams2 = layoutParams20;
        } else {
            ViewGroup.LayoutParams layoutParams21 = test3WatchTaskFloatView.getLayoutParams();
            int i8 = layoutParams21 != null ? layoutParams21.width : 0;
            ViewGroup.LayoutParams layoutParams22 = test3WatchTaskFloatView.getLayoutParams();
            Object[] objArr4 = {new ViewGroup.LayoutParams(i8, layoutParams22 != null ? layoutParams22.height : 0)};
            ArrayList arrayList4 = new ArrayList(1);
            arrayList4.add(objArr4[0].getClass());
            Class[] clsArr4 = (Class[]) arrayList4.toArray(new Class[0]);
            Object objC2 = jl5.c(ConstraintLayout.LayoutParams.class.getDeclaredConstructor((Class[]) Arrays.copyOf(clsArr4, clsArr4.length)), true, objArr4, 1);
            ConstraintLayout.LayoutParams layoutParams23 = (ConstraintLayout.LayoutParams) objC2;
            layoutParams23.f197h = uo5.c(str);
            layoutParams23.g = -1;
            layoutParams2 = (ViewGroup.LayoutParams) objC2;
        }
        test3WatchTaskFloatView.setLayoutParams(layoutParams2);
        ViewGroup.LayoutParams layoutParams24 = test3WatchTaskFloatView.getLayoutParams();
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) (layoutParams24 instanceof ViewGroup.MarginLayoutParams ? layoutParams24 : null);
        if (marginLayoutParams != null) {
            marginLayoutParams.topMargin = uo5.b(379);
            layoutParams3 = marginLayoutParams;
        } else {
            ViewGroup.LayoutParams layoutParams25 = test3WatchTaskFloatView.getLayoutParams();
            int i9 = layoutParams25 != null ? layoutParams25.width : 0;
            ViewGroup.LayoutParams layoutParams26 = test3WatchTaskFloatView.getLayoutParams();
            Object[] objArr5 = {new ViewGroup.LayoutParams(i9, layoutParams26 != null ? layoutParams26.height : 0)};
            ArrayList arrayList5 = new ArrayList(1);
            arrayList5.add(objArr5[0].getClass());
            Class[] clsArr5 = (Class[]) arrayList5.toArray(new Class[0]);
            Object objC3 = jl5.c(ViewGroup.MarginLayoutParams.class.getDeclaredConstructor((Class[]) Arrays.copyOf(clsArr5, clsArr5.length)), true, objArr5, 1);
            ((ViewGroup.MarginLayoutParams) objC3).topMargin = uo5.b(379);
            layoutParams3 = (ViewGroup.LayoutParams) objC3;
        }
        test3WatchTaskFloatView.setLayoutParams(layoutParams3);
        ViewGroup.LayoutParams layoutParams27 = test3WatchTaskFloatView.getLayoutParams();
        ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) (layoutParams27 instanceof ViewGroup.MarginLayoutParams ? layoutParams27 : null);
        if (marginLayoutParams2 != null) {
            marginLayoutParams2.rightMargin = uo5.b(13);
            layoutParams4 = marginLayoutParams2;
        } else {
            ViewGroup.LayoutParams layoutParams28 = test3WatchTaskFloatView.getLayoutParams();
            int i10 = layoutParams28 != null ? layoutParams28.width : 0;
            ViewGroup.LayoutParams layoutParams29 = test3WatchTaskFloatView.getLayoutParams();
            Object[] objArr6 = {new ViewGroup.LayoutParams(i10, layoutParams29 != null ? layoutParams29.height : 0)};
            ArrayList arrayList6 = new ArrayList(1);
            arrayList6.add(objArr6[0].getClass());
            Class[] clsArr6 = (Class[]) arrayList6.toArray(new Class[0]);
            Object objC4 = jl5.c(ViewGroup.MarginLayoutParams.class.getDeclaredConstructor((Class[]) Arrays.copyOf(clsArr6, clsArr6.length)), true, objArr6, 1);
            ((ViewGroup.MarginLayoutParams) objC4).rightMargin = uo5.b(13);
            layoutParams4 = (ViewGroup.LayoutParams) objC4;
        }
        test3WatchTaskFloatView.setLayoutParams(layoutParams4);
        test3WatchTaskFloatView.setRetractDragListener(new d(this));
        this.s = test3WatchTaskFloatView;
        addView(test3WatchTaskFloatView);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.isInited) {
            post(new olb(this, 0));
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        this.v.removeCallbacks(this.D);
        this.u.d();
        this.y = RetractGuideState.HIDDEN;
        super.onDetachedFromWindow();
    }

    public final void q(ds5 ds5Var, slb slbVar) {
        qr5 lifecycle;
        if (!this.isInited) {
            this.isInited = true;
            ds5 ds5Var2 = this.z;
            f fVar = this.E;
            if (ds5Var2 != null && (lifecycle = ds5Var2.getLifecycle()) != null) {
                lifecycle.c(fVar);
            }
            this.z = ds5Var;
            ds5Var.getLifecycle().a(fVar);
            Test3WatchTaskFloatView test3WatchTaskFloatView = this.s;
            if (test3WatchTaskFloatView != null) {
                zy5.a.f("Test3WatchTaskFloatView", "init(), isInited-->" + test3WatchTaskFloatView.A);
                if (!test3WatchTaskFloatView.A) {
                    test3WatchTaskFloatView.A = true;
                    Test3WatchTaskFloatChildView test3WatchTaskFloatChildView = test3WatchTaskFloatView.B;
                    if (test3WatchTaskFloatChildView != null) {
                        test3WatchTaskFloatChildView.f(ds5Var, slbVar);
                    }
                }
            }
        }
        s();
    }

    public final void r() {
        Test3WatchTaskFloatChildView test3WatchTaskFloatChildView;
        slb slbVar;
        Test3WatchTaskFloatView test3WatchTaskFloatView = this.s;
        if (test3WatchTaskFloatView == null || (test3WatchTaskFloatChildView = test3WatchTaskFloatView.B) == null) {
            return;
        }
        c cVar = test3WatchTaskFloatChildView.c;
        if (cVar != null) {
            cVar.a();
        }
        c cVar2 = test3WatchTaskFloatChildView.c;
        if (cVar2 == null || (slbVar = cVar2.a) == null) {
            return;
        }
        Lazy lazy = com.newleaf.app.android.victor.util.c.a;
        com.newleaf.app.android.victor.util.c.c(null, null, null, new StatisticsWatchTaskViewModel$recordToDb$1$1(slbVar, null));
    }

    public final void s() {
        boolean z;
        this.v.removeCallbacks(this.D);
        try {
            Lazy lazy = s2b.a;
            int iIntValue = s2b.k().b(0, "watch_task_float_retracted_local_date").intValue();
            Calendar calendar = Calendar.getInstance();
            calendar.getClass();
            z = true;
            int i2 = calendar.get(5) + ((calendar.get(2) + 1) * 100) + (calendar.get(1) * 10000);
            if (iIntValue == 0) {
                z = false;
            } else if (iIntValue != i2) {
                try {
                    s2b.k().c().t("watch_task_float_retracted_local_date");
                } catch (Exception e) {
                    zy5.a.e("WatchTaskFloatCollapse", "clear watch task pendant collapse state failed: " + e.getMessage());
                }
                zy5.a.f("WatchTaskFloatCollapse", "watch task pendant collapse expired, localDate=" + i2);
                z = false;
            }
        } catch (Exception e2) {
            zy5.a.e("WatchTaskFloatCollapse", "read watch task pendant collapse state failed: " + e2.getMessage());
        }
        this.t.setVisibility(z ? 8 : 0);
        if (z) {
            u(RetractGuideState.HIDDEN);
            t();
        }
    }

    public final void setInited(boolean z) {
        this.isInited = z;
    }

    public final void setPageActive(boolean isActive) {
        boolean z = isActive && !this.B;
        if (this.A == isActive) {
            if ((getVisibility() == 0) == z) {
                return;
            }
        }
        this.A = isActive;
        setVisibility(z ? 0 : 8);
        if (!isActive) {
            u(RetractGuideState.HIDDEN);
        } else if (this.isInited) {
            s();
        }
    }

    public final void setSuppressedByPlayStatistics(boolean suppressed) {
        if (this.B == suppressed) {
            return;
        }
        this.B = suppressed;
        setVisibility(this.A && !suppressed ? 0 : 8);
        if (suppressed) {
            u(RetractGuideState.HIDDEN);
        } else if (this.isInited) {
            s();
        }
    }

    public final void t() {
        Handler handler = this.v;
        olb olbVar = this.D;
        handler.removeCallbacks(olbVar);
        Calendar calendar = Calendar.getInstance();
        calendar.add(6, 1);
        calendar.set(11, 0);
        calendar.set(12, 0);
        calendar.set(13, 0);
        calendar.set(14, 0);
        long timeInMillis = calendar.getTimeInMillis() - System.currentTimeMillis();
        if (timeInMillis < 0) {
            timeInMillis = 0;
        }
        handler.postDelayed(olbVar, timeInMillis);
    }

    public final void u(RetractGuideState retractGuideState) {
        RetractGuideState retractGuideState2 = this.y;
        if (retractGuideState2 == retractGuideState) {
            return;
        }
        zy5.a.f("WatchTaskFloatContainer", "watch task retract guide: " + retractGuideState2 + " -> " + retractGuideState);
        this.y = retractGuideState;
        int i2 = e.$EnumSwitchMapping$0[retractGuideState.ordinal()];
        WatchTaskRetractGuideView watchTaskRetractGuideView = this.u;
        if (i2 == 1) {
            watchTaskRetractGuideView.g();
            return;
        }
        if (i2 == 2) {
            watchTaskRetractGuideView.i();
        } else if (i2 != 3) {
            l2c.g();
        } else {
            watchTaskRetractGuideView.h();
            i2b.a();
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public WatchTaskFloatContainer(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        context.getClass();
    }

    public /* synthetic */ WatchTaskFloatContainer(Context context, AttributeSet attributeSet, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, attributeSet, (i3 & 4) != 0 ? 0 : i2);
    }
}
