package com.google.android.material.progressindicator;

import android.content.Context;
import android.util.AttributeSet;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.newleaf.app.android.victor.R;
import defpackage.ax4;
import defpackage.bt5;
import defpackage.d7b;
import defpackage.dh2;
import defpackage.j2b;
import defpackage.sg0;
import defpackage.ts5;
import defpackage.zs5;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public class LinearProgressIndicator extends BaseProgressIndicator<LinearProgressIndicatorSpec> {
    public static final /* synthetic */ int n = 0;

    public LinearProgressIndicator(@NonNull Context context, @Nullable AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2, R.style.Widget_MaterialComponents_LinearProgressIndicator);
        LinearProgressIndicatorSpec linearProgressIndicatorSpec = (LinearProgressIndicatorSpec) this.a;
        ts5 ts5Var = new ts5(linearProgressIndicatorSpec);
        ts5Var.b = 300.0f;
        Context context2 = getContext();
        setIndeterminateDrawable(new ax4(context2, linearProgressIndicatorSpec, ts5Var, linearProgressIndicatorSpec.f1052h == 0 ? new zs5(linearProgressIndicatorSpec) : new bt5(context2, linearProgressIndicatorSpec)));
        setProgressDrawable(new dh2(getContext(), linearProgressIndicatorSpec, ts5Var));
    }

    @Override // com.google.android.material.progressindicator.BaseProgressIndicator
    public final sg0 a(Context context, AttributeSet attributeSet) {
        return new LinearProgressIndicatorSpec(context, attributeSet);
    }

    @Override // com.google.android.material.progressindicator.BaseProgressIndicator
    public final void b(int i2, boolean z) {
        sg0 sg0Var = this.a;
        if (sg0Var != null && ((LinearProgressIndicatorSpec) sg0Var).f1052h == 0 && isIndeterminate()) {
            return;
        }
        super.b(i2, z);
    }

    public int getIndeterminateAnimationType() {
        return ((LinearProgressIndicatorSpec) this.a).f1052h;
    }

    public int getIndicatorDirection() {
        return ((LinearProgressIndicatorSpec) this.a).f1053i;
    }

    public int getTrackStopIndicatorSize() {
        return ((LinearProgressIndicatorSpec) this.a).k;
    }

    @Override // android.view.View
    public final void onLayout(boolean z, int i2, int i3, int i4, int i5) {
        super.onLayout(z, i2, i3, i4, i5);
        sg0 sg0Var = this.a;
        LinearProgressIndicatorSpec linearProgressIndicatorSpec = (LinearProgressIndicatorSpec) sg0Var;
        boolean z2 = true;
        if (((LinearProgressIndicatorSpec) sg0Var).f1053i != 1) {
            WeakHashMap weakHashMap = d7b.a;
            if ((getLayoutDirection() != 1 || ((LinearProgressIndicatorSpec) sg0Var).f1053i != 2) && (getLayoutDirection() != 0 || ((LinearProgressIndicatorSpec) sg0Var).f1053i != 3)) {
                z2 = false;
            }
        }
        linearProgressIndicatorSpec.j = z2;
    }

    @Override // android.widget.ProgressBar, android.view.View
    public final void onSizeChanged(int i2, int i3, int i4, int i5) {
        int paddingRight = i2 - (getPaddingRight() + getPaddingLeft());
        int paddingBottom = i3 - (getPaddingBottom() + getPaddingTop());
        ax4 indeterminateDrawable = getIndeterminateDrawable();
        if (indeterminateDrawable != null) {
            indeterminateDrawable.setBounds(0, 0, paddingRight, paddingBottom);
        }
        dh2 progressDrawable = getProgressDrawable();
        if (progressDrawable != null) {
            progressDrawable.setBounds(0, 0, paddingRight, paddingBottom);
        }
    }

    public void setIndeterminateAnimationType(int i2) {
        sg0 sg0Var = this.a;
        if (((LinearProgressIndicatorSpec) sg0Var).f1052h == i2) {
            return;
        }
        if (c() && isIndeterminate()) {
            j2b.h("Cannot change indeterminate animation type while the progress indicator is show in indeterminate mode.");
            return;
        }
        ((LinearProgressIndicatorSpec) sg0Var).f1052h = i2;
        ((LinearProgressIndicatorSpec) sg0Var).a();
        if (i2 == 0) {
            ax4 indeterminateDrawable = getIndeterminateDrawable();
            zs5 zs5Var = new zs5((LinearProgressIndicatorSpec) sg0Var);
            indeterminateDrawable.m = zs5Var;
            zs5Var.a = indeterminateDrawable;
        } else {
            ax4 indeterminateDrawable2 = getIndeterminateDrawable();
            bt5 bt5Var = new bt5(getContext(), (LinearProgressIndicatorSpec) sg0Var);
            indeterminateDrawable2.m = bt5Var;
            bt5Var.a = indeterminateDrawable2;
        }
        invalidate();
    }

    @Override // com.google.android.material.progressindicator.BaseProgressIndicator
    public void setIndicatorColor(@NonNull int... iArr) {
        super.setIndicatorColor(iArr);
        ((LinearProgressIndicatorSpec) this.a).a();
    }

    public void setIndicatorDirection(int i2) {
        sg0 sg0Var = this.a;
        ((LinearProgressIndicatorSpec) sg0Var).f1053i = i2;
        LinearProgressIndicatorSpec linearProgressIndicatorSpec = (LinearProgressIndicatorSpec) sg0Var;
        boolean z = true;
        if (i2 != 1) {
            WeakHashMap weakHashMap = d7b.a;
            if ((getLayoutDirection() != 1 || ((LinearProgressIndicatorSpec) sg0Var).f1053i != 2) && (getLayoutDirection() != 0 || i2 != 3)) {
                z = false;
            }
        }
        linearProgressIndicatorSpec.j = z;
        invalidate();
    }

    @Override // com.google.android.material.progressindicator.BaseProgressIndicator
    public void setTrackCornerRadius(int i2) {
        super.setTrackCornerRadius(i2);
        ((LinearProgressIndicatorSpec) this.a).a();
        invalidate();
    }

    public void setTrackStopIndicatorSize(int i2) {
        sg0 sg0Var = this.a;
        if (((LinearProgressIndicatorSpec) sg0Var).k != i2) {
            ((LinearProgressIndicatorSpec) sg0Var).k = Math.min(i2, ((LinearProgressIndicatorSpec) sg0Var).a);
            ((LinearProgressIndicatorSpec) sg0Var).a();
            invalidate();
        }
    }

    public LinearProgressIndicator(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.linearProgressIndicatorStyle);
    }
}
