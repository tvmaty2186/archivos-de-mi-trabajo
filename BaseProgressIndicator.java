package com.google.android.material.progressindicator;

import android.content.ContentResolver;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.os.SystemClock;
import android.provider.Settings;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ProgressBar;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.newleaf.app.android.victor.R;
import defpackage.ax4;
import defpackage.c13;
import defpackage.d7b;
import defpackage.dh2;
import defpackage.jna;
import defpackage.lb0;
import defpackage.no;
import defpackage.pe8;
import defpackage.qg0;
import defpackage.r13;
import defpackage.rg0;
import defpackage.sg0;
import defpackage.yk7;
import defpackage.zg0;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public abstract class BaseProgressIndicator<S extends sg0> extends ProgressBar {
    public static final /* synthetic */ int m = 0;
    public final sg0 a;
    public int b;
    public boolean c;
    public final boolean d;
    public final int e;
    public no f;
    public boolean g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f1048h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final qg0 f1049i;
    public final qg0 j;
    public final rg0 k;
    public final rg0 l;

    public BaseProgressIndicator(Context context, AttributeSet attributeSet, int i2, int i3) {
        super(yk7.k0(context, attributeSet, i2, R.style.Widget_MaterialComponents_ProgressIndicator), attributeSet, i2);
        this.g = false;
        this.f1048h = 4;
        this.f1049i = new qg0(this, 0);
        this.j = new qg0(this, 1);
        this.k = new rg0(0, this);
        this.l = new rg0(1, this);
        Context context2 = getContext();
        this.a = a(context2, attributeSet);
        TypedArray typedArrayL = jna.L(context2, attributeSet, pe8.d, i2, i3, new int[0]);
        typedArrayL.getInt(6, -1);
        this.e = Math.min(typedArrayL.getInt(4, -1), 1000);
        typedArrayL.recycle();
        this.f = new no();
        this.d = true;
    }

    @Nullable
    private r13 getCurrentDrawingDelegate() {
        if (isIndeterminate()) {
            if (getIndeterminateDrawable() == null) {
                return null;
            }
            return getIndeterminateDrawable().l;
        }
        if (getProgressDrawable() == null) {
            return null;
        }
        return getProgressDrawable().l;
    }

    public abstract sg0 a(Context context, AttributeSet attributeSet);

    public void b(int i2, boolean z) {
        if (!isIndeterminate()) {
            super.setProgress(i2);
            if (getProgressDrawable() == null || z) {
                return;
            }
            getProgressDrawable().jumpToCurrentState();
            return;
        }
        if (getProgressDrawable() != null) {
            this.b = i2;
            this.c = z;
            this.g = true;
            if (getIndeterminateDrawable().isVisible()) {
                no noVar = this.f;
                ContentResolver contentResolver = getContext().getContentResolver();
                noVar.getClass();
                if (Settings.Global.getFloat(contentResolver, "animator_duration_scale", 1.0f) != 0.0f) {
                    getIndeterminateDrawable().m.w();
                    return;
                }
            }
            this.k.a(getIndeterminateDrawable());
        }
    }

    public final boolean c() {
        WeakHashMap weakHashMap = d7b.a;
        if (!isAttachedToWindow() || getWindowVisibility() != 0) {
            return false;
        }
        View view = this;
        while (view.getVisibility() == 0) {
            Object parent = view.getParent();
            if (parent == null) {
                return getWindowVisibility() == 0;
            }
            if (!(parent instanceof View)) {
                return true;
            }
            view = (View) parent;
        }
        return false;
    }

    @Override // android.widget.ProgressBar
    @Nullable
    public Drawable getCurrentDrawable() {
        return isIndeterminate() ? getIndeterminateDrawable() : getProgressDrawable();
    }

    public int getHideAnimationBehavior() {
        return this.a.f;
    }

    @Override // android.widget.ProgressBar
    @Nullable
    public ax4 getIndeterminateDrawable() {
        return (ax4) super.getIndeterminateDrawable();
    }

    @NonNull
    public int[] getIndicatorColor() {
        return this.a.c;
    }

    public int getIndicatorTrackGapSize() {
        return this.a.g;
    }

    @Override // android.widget.ProgressBar
    @Nullable
    public dh2 getProgressDrawable() {
        return (dh2) super.getProgressDrawable();
    }

    public int getShowAnimationBehavior() {
        return this.a.e;
    }

    public int getTrackColor() {
        return this.a.d;
    }

    public int getTrackCornerRadius() {
        return this.a.b;
    }

    public int getTrackThickness() {
        return this.a.a;
    }

    @Override // android.view.View
    public final void invalidate() {
        super.invalidate();
        if (getCurrentDrawable() != null) {
            getCurrentDrawable().invalidateSelf();
        }
    }

    @Override // android.widget.ProgressBar, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (getProgressDrawable() != null && getIndeterminateDrawable() != null) {
            getIndeterminateDrawable().m.v(this.k);
        }
        dh2 progressDrawable = getProgressDrawable();
        rg0 rg0Var = this.l;
        if (progressDrawable != null) {
            dh2 progressDrawable2 = getProgressDrawable();
            if (progressDrawable2.f == null) {
                progressDrawable2.f = new ArrayList();
            }
            if (!progressDrawable2.f.contains(rg0Var)) {
                progressDrawable2.f.add(rg0Var);
            }
        }
        if (getIndeterminateDrawable() != null) {
            ax4 indeterminateDrawable = getIndeterminateDrawable();
            if (indeterminateDrawable.f == null) {
                indeterminateDrawable.f = new ArrayList();
            }
            if (!indeterminateDrawable.f.contains(rg0Var)) {
                indeterminateDrawable.f.add(rg0Var);
            }
        }
        if (c()) {
            if (this.e > 0) {
                SystemClock.uptimeMillis();
            }
            setVisibility(0);
        }
    }

    @Override // android.widget.ProgressBar, android.view.View
    public final void onDetachedFromWindow() {
        removeCallbacks(this.j);
        removeCallbacks(this.f1049i);
        ((c13) getCurrentDrawable()).c(false, false, false);
        ax4 indeterminateDrawable = getIndeterminateDrawable();
        rg0 rg0Var = this.l;
        if (indeterminateDrawable != null) {
            getIndeterminateDrawable().e(rg0Var);
            getIndeterminateDrawable().m.z();
        }
        if (getProgressDrawable() != null) {
            getProgressDrawable().e(rg0Var);
        }
        super.onDetachedFromWindow();
    }

    @Override // android.widget.ProgressBar, android.view.View
    public final synchronized void onDraw(Canvas canvas) {
        try {
            int iSave = canvas.save();
            if (getPaddingLeft() != 0 || getPaddingTop() != 0) {
                canvas.translate(getPaddingLeft(), getPaddingTop());
            }
            if (getPaddingRight() != 0 || getPaddingBottom() != 0) {
                canvas.clipRect(0, 0, getWidth() - (getPaddingLeft() + getPaddingRight()), getHeight() - (getPaddingTop() + getPaddingBottom()));
            }
            getCurrentDrawable().draw(canvas);
            canvas.restoreToCount(iSave);
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // android.widget.ProgressBar, android.view.View
    public final synchronized void onMeasure(int i2, int i3) {
        try {
            r13 currentDrawingDelegate = getCurrentDrawingDelegate();
            if (currentDrawingDelegate == null) {
                return;
            }
            setMeasuredDimension(currentDrawingDelegate.f() < 0 ? View.getDefaultSize(getSuggestedMinimumWidth(), i2) : currentDrawingDelegate.f() + getPaddingLeft() + getPaddingRight(), currentDrawingDelegate.e() < 0 ? View.getDefaultSize(getSuggestedMinimumHeight(), i3) : currentDrawingDelegate.e() + getPaddingTop() + getPaddingBottom());
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // android.view.View
    public final void onVisibilityChanged(View view, int i2) {
        super.onVisibilityChanged(view, i2);
        boolean z = i2 == 0;
        if (this.d) {
            ((c13) getCurrentDrawable()).c(c(), false, z);
        }
    }

    @Override // android.view.View
    public final void onWindowVisibilityChanged(int i2) {
        super.onWindowVisibilityChanged(i2);
        if (this.d) {
            ((c13) getCurrentDrawable()).c(c(), false, false);
        }
    }

    public void setAnimatorDurationScaleProvider(@NonNull no noVar) {
        this.f = noVar;
        if (getProgressDrawable() != null) {
            getProgressDrawable().c = noVar;
        }
        if (getIndeterminateDrawable() != null) {
            getIndeterminateDrawable().c = noVar;
        }
    }

    public void setHideAnimationBehavior(int i2) {
        this.a.f = i2;
        invalidate();
    }

    @Override // android.widget.ProgressBar
    public synchronized void setIndeterminate(boolean z) {
        try {
            if (z == isIndeterminate()) {
                return;
            }
            c13 c13Var = (c13) getCurrentDrawable();
            if (c13Var != null) {
                c13Var.c(false, false, false);
            }
            super.setIndeterminate(z);
            c13 c13Var2 = (c13) getCurrentDrawable();
            if (c13Var2 != null) {
                c13Var2.c(c(), false, false);
            }
            if ((c13Var2 instanceof ax4) && c()) {
                ((ax4) c13Var2).m.y();
            }
            this.g = false;
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // android.widget.ProgressBar
    public void setIndeterminateDrawable(@Nullable Drawable drawable) {
        if (drawable == null) {
            super.setIndeterminateDrawable(null);
        } else if (!(drawable instanceof ax4)) {
            zg0.p("Cannot set framework drawable as indeterminate drawable.");
        } else {
            ((c13) drawable).c(false, false, false);
            super.setIndeterminateDrawable(drawable);
        }
    }

    public void setIndicatorColor(int... iArr) {
        if (iArr.length == 0) {
            iArr = new int[]{lb0.z(getContext(), R.attr.colorPrimary, -1)};
        }
        if (Arrays.equals(getIndicatorColor(), iArr)) {
            return;
        }
        this.a.c = iArr;
        getIndeterminateDrawable().m.s();
        invalidate();
    }

    public void setIndicatorTrackGapSize(int i2) {
        sg0 sg0Var = this.a;
        if (sg0Var.g != i2) {
            sg0Var.g = i2;
            sg0Var.a();
            invalidate();
        }
    }

    @Override // android.widget.ProgressBar
    public synchronized void setProgress(int i2) {
        if (isIndeterminate()) {
            return;
        }
        b(i2, false);
    }

    @Override // android.widget.ProgressBar
    public void setProgressDrawable(@Nullable Drawable drawable) {
        if (drawable == null) {
            super.setProgressDrawable(null);
            return;
        }
        if (!(drawable instanceof dh2)) {
            zg0.p("Cannot set framework drawable as progress drawable.");
            return;
        }
        dh2 dh2Var = (dh2) drawable;
        dh2Var.c(false, false, false);
        super.setProgressDrawable(dh2Var);
        dh2Var.setLevel((int) ((getProgress() / getMax()) * 10000.0f));
    }

    public void setShowAnimationBehavior(int i2) {
        this.a.e = i2;
        invalidate();
    }

    public void setTrackColor(int i2) {
        sg0 sg0Var = this.a;
        if (sg0Var.d != i2) {
            sg0Var.d = i2;
            invalidate();
        }
    }

    public void setTrackCornerRadius(int i2) {
        sg0 sg0Var = this.a;
        if (sg0Var.b != i2) {
            sg0Var.b = Math.min(i2, sg0Var.a / 2);
            invalidate();
        }
    }

    public void setTrackThickness(int i2) {
        sg0 sg0Var = this.a;
        if (sg0Var.a != i2) {
            sg0Var.a = i2;
            requestLayout();
        }
    }

    public void setVisibilityAfterHide(int i2) {
        if (i2 == 0 || i2 == 4 || i2 == 8) {
            this.f1048h = i2;
        } else {
            zg0.p("The component's visibility must be one of VISIBLE, INVISIBLE, and GONE defined in View.");
        }
    }
}
