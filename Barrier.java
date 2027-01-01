package androidx.constraintlayout.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.SparseArray;
import defpackage.do1;
import defpackage.lo1;
import defpackage.mo1;
import defpackage.rc0;
import defpackage.si4;
import defpackage.we8;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public class Barrier extends ConstraintHelper {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f193i;
    public int j;
    public rc0 k;

    public Barrier(Context context) {
        super(context);
        super.setVisibility(8);
    }

    public boolean getAllowsGoneWidget() {
        return this.k.x0;
    }

    public int getMargin() {
        return this.k.y0;
    }

    public int getType() {
        return this.f193i;
    }

    @Override // androidx.constraintlayout.widget.ConstraintHelper
    public final void k(AttributeSet attributeSet) {
        super.k(attributeSet);
        this.k = new rc0();
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, we8.c);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i2 = 0; i2 < indexCount; i2++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i2);
                if (index == 26) {
                    setType(typedArrayObtainStyledAttributes.getInt(index, 0));
                } else if (index == 25) {
                    this.k.x0 = typedArrayObtainStyledAttributes.getBoolean(index, true);
                } else if (index == 27) {
                    this.k.y0 = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, 0);
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }
        this.d = this.k;
        r();
    }

    @Override // androidx.constraintlayout.widget.ConstraintHelper
    public final void l(c cVar, si4 si4Var, Constraints.LayoutParams layoutParams, SparseArray sparseArray) {
        super.l(cVar, si4Var, layoutParams, sparseArray);
        do1 do1Var = cVar.e;
        if (si4Var instanceof rc0) {
            rc0 rc0Var = (rc0) si4Var;
            s(rc0Var, do1Var.g0, ((mo1) si4Var.V).z0);
            rc0Var.x0 = do1Var.o0;
            rc0Var.y0 = do1Var.h0;
        }
    }

    @Override // androidx.constraintlayout.widget.ConstraintHelper
    public final void m(lo1 lo1Var, boolean z) {
        s(lo1Var, this.f193i, z);
    }

    public final void s(lo1 lo1Var, int i2, boolean z) {
        this.j = i2;
        int i3 = this.f193i;
        if (z) {
            if (i3 == 5) {
                this.j = 1;
            } else if (i3 == 6) {
                this.j = 0;
            }
        } else if (i3 == 5) {
            this.j = 0;
        } else if (i3 == 6) {
            this.j = 1;
        }
        if (lo1Var instanceof rc0) {
            ((rc0) lo1Var).w0 = this.j;
        }
    }

    public void setAllowsGoneWidget(boolean z) {
        this.k.x0 = z;
    }

    public void setDpMargin(int i2) {
        this.k.y0 = (int) ((i2 * getResources().getDisplayMetrics().density) + 0.5f);
    }

    public void setMargin(int i2) {
        this.k.y0 = i2;
    }

    public void setType(int i2) {
        this.f193i = i2;
    }

    public Barrier(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        super.setVisibility(8);
    }

    public Barrier(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        super.setVisibility(8);
    }
}
