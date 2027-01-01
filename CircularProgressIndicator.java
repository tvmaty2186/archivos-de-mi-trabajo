package com.google.android.material.progressindicator;

import android.content.Context;
import android.content.res.Resources;
import android.util.AttributeSet;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.newleaf.app.android.victor.R;
import defpackage.ax4;
import defpackage.cx8;
import defpackage.dh2;
import defpackage.e71;
import defpackage.g71;
import defpackage.sg0;
import defpackage.w0b;
import defpackage.x0b;
import defpackage.xw8;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public class CircularProgressIndicator extends BaseProgressIndicator<CircularProgressIndicatorSpec> {
    public static final /* synthetic */ int n = 0;

    public CircularProgressIndicator(@NonNull Context context, @Nullable AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2, R.style.Widget_MaterialComponents_CircularProgressIndicator);
        CircularProgressIndicatorSpec circularProgressIndicatorSpec = (CircularProgressIndicatorSpec) this.a;
        e71 e71Var = new e71(circularProgressIndicatorSpec);
        Context context2 = getContext();
        ax4 ax4Var = new ax4(context2, circularProgressIndicatorSpec, e71Var, new g71(circularProgressIndicatorSpec));
        Resources resources = context2.getResources();
        x0b x0bVar = new x0b();
        ThreadLocal threadLocal = cx8.a;
        x0bVar.a = xw8.a(resources, R.drawable.indeterminate_static, null);
        new w0b(x0bVar.a.getConstantState());
        ax4Var.n = x0bVar;
        setIndeterminateDrawable(ax4Var);
        setProgressDrawable(new dh2(getContext(), circularProgressIndicatorSpec, e71Var));
    }

    @Override // com.google.android.material.progressindicator.BaseProgressIndicator
    public final sg0 a(Context context, AttributeSet attributeSet) {
        return new CircularProgressIndicatorSpec(context, attributeSet);
    }

    public int getIndicatorDirection() {
        return ((CircularProgressIndicatorSpec) this.a).j;
    }

    public int getIndicatorInset() {
        return ((CircularProgressIndicatorSpec) this.a).f1051i;
    }

    public int getIndicatorSize() {
        return ((CircularProgressIndicatorSpec) this.a).f1050h;
    }

    public void setIndicatorDirection(int i2) {
        ((CircularProgressIndicatorSpec) this.a).j = i2;
        invalidate();
    }

    public void setIndicatorInset(int i2) {
        sg0 sg0Var = this.a;
        if (((CircularProgressIndicatorSpec) sg0Var).f1051i != i2) {
            ((CircularProgressIndicatorSpec) sg0Var).f1051i = i2;
            invalidate();
        }
    }

    public void setIndicatorSize(int i2) {
        int iMax = Math.max(i2, getTrackThickness() * 2);
        sg0 sg0Var = this.a;
        if (((CircularProgressIndicatorSpec) sg0Var).f1050h != iMax) {
            ((CircularProgressIndicatorSpec) sg0Var).f1050h = iMax;
            ((CircularProgressIndicatorSpec) sg0Var).a();
            requestLayout();
            invalidate();
        }
    }

    @Override // com.google.android.material.progressindicator.BaseProgressIndicator
    public void setTrackThickness(int i2) {
        super.setTrackThickness(i2);
        ((CircularProgressIndicatorSpec) this.a).a();
    }

    public CircularProgressIndicator(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.circularProgressIndicatorStyle);
    }

    public CircularProgressIndicator(Context context) {
        this(context, null);
    }
}
