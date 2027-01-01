package com.google.android.material.bottomsheet;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.coordinatorlayout.widget.c;
import com.newleaf.app.android.victor.R;
import defpackage.aj0;
import defpackage.d7b;
import defpackage.f4;
import defpackage.jk8;
import defpackage.yk7;
import defpackage.zc;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public class BottomSheetDragHandleView extends AppCompatImageView implements AccessibilityManager.AccessibilityStateChangeListener {
    public static final /* synthetic */ int j = 0;
    public final AccessibilityManager a;
    public BottomSheetBehavior b;
    public boolean c;
    public boolean d;
    public boolean e;
    public final String f;
    public final String g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f1009h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final aj0 f1010i;

    public BottomSheetDragHandleView(@NonNull Context context, @Nullable AttributeSet attributeSet, int i2) {
        super(yk7.k0(context, attributeSet, i2, R.style.Widget_Material3_BottomSheet_DragHandle), attributeSet, i2);
        this.f = getResources().getString(R.string.bottomsheet_action_expand);
        this.g = getResources().getString(R.string.bottomsheet_action_collapse);
        this.f1009h = getResources().getString(R.string.bottomsheet_drag_handle_clicked);
        this.f1010i = new aj0(this, 3);
        this.a = (AccessibilityManager) getContext().getSystemService("accessibility");
        e();
        d7b.o(this, new jk8(this, 4));
    }

    private void setBottomSheetBehavior(@Nullable BottomSheetBehavior<?> bottomSheetBehavior) {
        BottomSheetBehavior bottomSheetBehavior2 = this.b;
        aj0 aj0Var = this.f1010i;
        if (bottomSheetBehavior2 != null) {
            bottomSheetBehavior2.X.remove(aj0Var);
            this.b.J(null);
        }
        this.b = bottomSheetBehavior;
        if (bottomSheetBehavior != null) {
            bottomSheetBehavior.J(this);
            d(this.b.L);
            this.b.w(aj0Var);
        }
        e();
    }

    public final boolean c() {
        if (!this.d) {
            return false;
        }
        AccessibilityManager accessibilityManager = this.a;
        if (accessibilityManager != null) {
            AccessibilityEvent accessibilityEventObtain = AccessibilityEvent.obtain(16384);
            accessibilityEventObtain.getText().add(this.f1009h);
            accessibilityManager.sendAccessibilityEvent(accessibilityEventObtain);
        }
        BottomSheetBehavior bottomSheetBehavior = this.b;
        boolean z = bottomSheetBehavior.b;
        int i2 = bottomSheetBehavior.L;
        int i3 = 6;
        int i4 = 3;
        if (i2 == 4) {
            if (z) {
                i3 = i4;
            }
        } else if (i2 != 3) {
            if (!this.e) {
                i4 = 4;
            }
            i3 = i4;
        } else if (z) {
            i3 = 4;
        }
        bottomSheetBehavior.N(i3);
        return true;
    }

    public final void d(int i2) {
        if (i2 == 4) {
            this.e = true;
        } else if (i2 == 3) {
            this.e = false;
        }
        d7b.m(this, f4.g, this.e ? this.f : this.g, new zc(this, 18));
    }

    public final void e() {
        this.d = this.c && this.b != null;
        int i2 = this.b == null ? 2 : 1;
        WeakHashMap weakHashMap = d7b.a;
        setImportantForAccessibility(i2);
        setClickable(this.d);
    }

    @Override // android.view.accessibility.AccessibilityManager.AccessibilityStateChangeListener
    public final void onAccessibilityStateChanged(boolean z) {
        this.c = z;
        e();
    }

    @Override // android.widget.ImageView, android.view.View
    public final void onAttachedToWindow() {
        BottomSheetBehavior<?> bottomSheetBehavior;
        super.onAttachedToWindow();
        View view = this;
        while (true) {
            Object parent = view.getParent();
            bottomSheetBehavior = null;
            view = parent instanceof View ? (View) parent : null;
            if (view == null) {
                break;
            }
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            if (layoutParams instanceof c) {
                CoordinatorLayout.Behavior behavior = ((c) layoutParams).a;
                if (behavior instanceof BottomSheetBehavior) {
                    bottomSheetBehavior = (BottomSheetBehavior) behavior;
                    break;
                }
            }
        }
        setBottomSheetBehavior(bottomSheetBehavior);
        AccessibilityManager accessibilityManager = this.a;
        if (accessibilityManager != null) {
            accessibilityManager.addAccessibilityStateChangeListener(this);
            onAccessibilityStateChanged(accessibilityManager.isEnabled());
        }
    }

    @Override // android.widget.ImageView, android.view.View
    public final void onDetachedFromWindow() {
        AccessibilityManager accessibilityManager = this.a;
        if (accessibilityManager != null) {
            accessibilityManager.removeAccessibilityStateChangeListener(this);
        }
        setBottomSheetBehavior(null);
        super.onDetachedFromWindow();
    }

    public BottomSheetDragHandleView(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.bottomSheetDragHandleStyle);
    }
}
