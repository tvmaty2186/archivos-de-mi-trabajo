package androidx.constraintlayout.helper.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.SparseArray;
import android.view.View;
import androidx.constraintlayout.widget.Constraints;
import androidx.constraintlayout.widget.VirtualLayout;
import androidx.constraintlayout.widget.c;
import defpackage.bib;
import defpackage.hr3;
import defpackage.lo1;
import defpackage.si4;
import defpackage.we8;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public class Flow extends VirtualLayout {
    public hr3 k;

    public Flow(Context context) {
        super(context);
    }

    @Override // androidx.constraintlayout.widget.VirtualLayout, androidx.constraintlayout.widget.ConstraintHelper
    public final void k(AttributeSet attributeSet) {
        super.k(attributeSet);
        this.k = new hr3();
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, we8.c);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i2 = 0; i2 < indexCount; i2++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i2);
                if (index == 0) {
                    this.k.Z0 = typedArrayObtainStyledAttributes.getInt(index, 0);
                } else if (index == 1) {
                    hr3 hr3Var = this.k;
                    int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, 0);
                    hr3Var.w0 = dimensionPixelSize;
                    hr3Var.x0 = dimensionPixelSize;
                    hr3Var.y0 = dimensionPixelSize;
                    hr3Var.z0 = dimensionPixelSize;
                } else if (index == 18) {
                    hr3 hr3Var2 = this.k;
                    int dimensionPixelSize2 = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, 0);
                    hr3Var2.y0 = dimensionPixelSize2;
                    hr3Var2.A0 = dimensionPixelSize2;
                    hr3Var2.B0 = dimensionPixelSize2;
                } else if (index == 19) {
                    this.k.z0 = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, 0);
                } else if (index == 2) {
                    this.k.A0 = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, 0);
                } else if (index == 3) {
                    this.k.w0 = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, 0);
                } else if (index == 4) {
                    this.k.B0 = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, 0);
                } else if (index == 5) {
                    this.k.x0 = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, 0);
                } else if (index == 54) {
                    this.k.X0 = typedArrayObtainStyledAttributes.getInt(index, 0);
                } else if (index == 44) {
                    this.k.H0 = typedArrayObtainStyledAttributes.getInt(index, 0);
                } else if (index == 53) {
                    this.k.I0 = typedArrayObtainStyledAttributes.getInt(index, 0);
                } else if (index == 38) {
                    this.k.J0 = typedArrayObtainStyledAttributes.getInt(index, 0);
                } else if (index == 46) {
                    this.k.L0 = typedArrayObtainStyledAttributes.getInt(index, 0);
                } else if (index == 40) {
                    this.k.K0 = typedArrayObtainStyledAttributes.getInt(index, 0);
                } else if (index == 48) {
                    this.k.M0 = typedArrayObtainStyledAttributes.getInt(index, 0);
                } else if (index == 42) {
                    this.k.N0 = typedArrayObtainStyledAttributes.getFloat(index, 0.5f);
                } else if (index == 37) {
                    this.k.P0 = typedArrayObtainStyledAttributes.getFloat(index, 0.5f);
                } else if (index == 45) {
                    this.k.R0 = typedArrayObtainStyledAttributes.getFloat(index, 0.5f);
                } else if (index == 39) {
                    this.k.Q0 = typedArrayObtainStyledAttributes.getFloat(index, 0.5f);
                } else if (index == 47) {
                    this.k.S0 = typedArrayObtainStyledAttributes.getFloat(index, 0.5f);
                } else if (index == 51) {
                    this.k.O0 = typedArrayObtainStyledAttributes.getFloat(index, 0.5f);
                } else if (index == 41) {
                    this.k.V0 = typedArrayObtainStyledAttributes.getInt(index, 2);
                } else if (index == 50) {
                    this.k.W0 = typedArrayObtainStyledAttributes.getInt(index, 2);
                } else if (index == 43) {
                    this.k.T0 = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, 0);
                } else if (index == 52) {
                    this.k.U0 = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, 0);
                } else if (index == 49) {
                    this.k.Y0 = typedArrayObtainStyledAttributes.getInt(index, -1);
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
        if (si4Var instanceof hr3) {
            hr3 hr3Var = (hr3) si4Var;
            int i2 = layoutParams.V;
            if (i2 != -1) {
                hr3Var.Z0 = i2;
            }
        }
    }

    @Override // androidx.constraintlayout.widget.ConstraintHelper
    public final void m(lo1 lo1Var, boolean z) {
        hr3 hr3Var = this.k;
        int i2 = hr3Var.y0;
        if (i2 > 0 || hr3Var.z0 > 0) {
            if (z) {
                hr3Var.A0 = hr3Var.z0;
                hr3Var.B0 = i2;
            } else {
                hr3Var.A0 = i2;
                hr3Var.B0 = hr3Var.z0;
            }
        }
    }

    @Override // androidx.constraintlayout.widget.ConstraintHelper, android.view.View
    public final void onMeasure(int i2, int i3) {
        s(this.k, i2, i3);
    }

    @Override // androidx.constraintlayout.widget.VirtualLayout
    public final void s(bib bibVar, int i2, int i3) {
        int mode = View.MeasureSpec.getMode(i2);
        int size = View.MeasureSpec.getSize(i2);
        int mode2 = View.MeasureSpec.getMode(i3);
        int size2 = View.MeasureSpec.getSize(i3);
        if (bibVar == null) {
            setMeasuredDimension(0, 0);
        } else {
            bibVar.u0(mode, size, mode2, size2);
            setMeasuredDimension(bibVar.D0, bibVar.E0);
        }
    }

    public void setFirstHorizontalBias(float f) {
        this.k.P0 = f;
        requestLayout();
    }

    public void setFirstHorizontalStyle(int i2) {
        this.k.J0 = i2;
        requestLayout();
    }

    public void setFirstVerticalBias(float f) {
        this.k.Q0 = f;
        requestLayout();
    }

    public void setFirstVerticalStyle(int i2) {
        this.k.K0 = i2;
        requestLayout();
    }

    public void setHorizontalAlign(int i2) {
        this.k.V0 = i2;
        requestLayout();
    }

    public void setHorizontalBias(float f) {
        this.k.N0 = f;
        requestLayout();
    }

    public void setHorizontalGap(int i2) {
        this.k.T0 = i2;
        requestLayout();
    }

    public void setHorizontalStyle(int i2) {
        this.k.H0 = i2;
        requestLayout();
    }

    public void setLastHorizontalBias(float f) {
        this.k.R0 = f;
        requestLayout();
    }

    public void setLastHorizontalStyle(int i2) {
        this.k.L0 = i2;
        requestLayout();
    }

    public void setLastVerticalBias(float f) {
        this.k.S0 = f;
        requestLayout();
    }

    public void setLastVerticalStyle(int i2) {
        this.k.M0 = i2;
        requestLayout();
    }

    public void setMaxElementsWrap(int i2) {
        this.k.Y0 = i2;
        requestLayout();
    }

    public void setOrientation(int i2) {
        this.k.Z0 = i2;
        requestLayout();
    }

    public void setPadding(int i2) {
        hr3 hr3Var = this.k;
        hr3Var.w0 = i2;
        hr3Var.x0 = i2;
        hr3Var.y0 = i2;
        hr3Var.z0 = i2;
        requestLayout();
    }

    public void setPaddingBottom(int i2) {
        this.k.x0 = i2;
        requestLayout();
    }

    public void setPaddingLeft(int i2) {
        this.k.A0 = i2;
        requestLayout();
    }

    public void setPaddingRight(int i2) {
        this.k.B0 = i2;
        requestLayout();
    }

    public void setPaddingTop(int i2) {
        this.k.w0 = i2;
        requestLayout();
    }

    public void setVerticalAlign(int i2) {
        this.k.W0 = i2;
        requestLayout();
    }

    public void setVerticalBias(float f) {
        this.k.O0 = f;
        requestLayout();
    }

    public void setVerticalGap(int i2) {
        this.k.U0 = i2;
        requestLayout();
    }

    public void setVerticalStyle(int i2) {
        this.k.I0 = i2;
        requestLayout();
    }

    public void setWrapMode(int i2) {
        this.k.X0 = i2;
        requestLayout();
    }

    public Flow(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public Flow(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
    }
}
