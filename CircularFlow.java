package androidx.constraintlayout.helper.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.VirtualLayout;
import defpackage.we8;
import java.util.Arrays;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public class CircularFlow extends VirtualLayout {
    public static int u;
    public static float v;
    public ConstraintLayout k;
    public int l;
    public float[] m;
    public int[] n;
    public int o;
    public int p;
    public String q;
    public String r;
    public Float s;
    public Integer t;

    public CircularFlow(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    private void setAngles(String str) {
        if (str == null) {
            return;
        }
        int i2 = 0;
        this.p = 0;
        while (true) {
            int iIndexOf = str.indexOf(44, i2);
            if (iIndexOf == -1) {
                t(str.substring(i2).trim());
                return;
            } else {
                t(str.substring(i2, iIndexOf).trim());
                i2 = iIndexOf + 1;
            }
        }
    }

    private void setRadius(String str) {
        if (str == null) {
            return;
        }
        int i2 = 0;
        this.o = 0;
        while (true) {
            int iIndexOf = str.indexOf(44, i2);
            if (iIndexOf == -1) {
                u(str.substring(i2).trim());
                return;
            } else {
                u(str.substring(i2, iIndexOf).trim());
                i2 = iIndexOf + 1;
            }
        }
    }

    public float[] getAngles() {
        return Arrays.copyOf(this.m, this.p);
    }

    public int[] getRadius() {
        return Arrays.copyOf(this.n, this.o);
    }

    @Override // androidx.constraintlayout.widget.VirtualLayout, androidx.constraintlayout.widget.ConstraintHelper
    public final void k(AttributeSet attributeSet) {
        super.k(attributeSet);
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, we8.c);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i2 = 0; i2 < indexCount; i2++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i2);
                if (index == 33) {
                    this.l = typedArrayObtainStyledAttributes.getResourceId(index, 0);
                } else if (index == 29) {
                    String string = typedArrayObtainStyledAttributes.getString(index);
                    this.q = string;
                    setAngles(string);
                } else if (index == 32) {
                    String string2 = typedArrayObtainStyledAttributes.getString(index);
                    this.r = string2;
                    setRadius(string2);
                } else if (index == 30) {
                    Float fValueOf = Float.valueOf(typedArrayObtainStyledAttributes.getFloat(index, v));
                    this.s = fValueOf;
                    setDefaultAngle(fValueOf.floatValue());
                } else if (index == 31) {
                    Integer numValueOf = Integer.valueOf(typedArrayObtainStyledAttributes.getDimensionPixelSize(index, u));
                    this.t = numValueOf;
                    setDefaultRadius(numValueOf.intValue());
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    @Override // androidx.constraintlayout.widget.VirtualLayout, androidx.constraintlayout.widget.ConstraintHelper, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        String str = this.q;
        if (str != null) {
            this.m = new float[1];
            setAngles(str);
        }
        String str2 = this.r;
        if (str2 != null) {
            this.n = new int[1];
            setRadius(str2);
        }
        Float f = this.s;
        if (f != null) {
            setDefaultAngle(f.floatValue());
        }
        Integer num = this.t;
        if (num != null) {
            setDefaultRadius(num.intValue());
        }
        this.k = (ConstraintLayout) getParent();
        for (int i2 = 0; i2 < this.b; i2++) {
            View viewF = this.k.f(this.a[i2]);
            if (viewF != null) {
                int i3 = u;
                float f2 = v;
                int[] iArr = this.n;
                HashMap map = this.f194h;
                if (iArr == null || i2 >= iArr.length) {
                    Integer num2 = this.t;
                    if (num2 == null || num2.intValue() == -1) {
                        Log.e("CircularFlow", "Added radius to view with id: " + ((String) map.get(Integer.valueOf(viewF.getId()))));
                    } else {
                        this.o++;
                        if (this.n == null) {
                            this.n = new int[1];
                        }
                        int[] radius = getRadius();
                        this.n = radius;
                        radius[this.o - 1] = i3;
                    }
                } else {
                    i3 = iArr[i2];
                }
                float[] fArr = this.m;
                if (fArr == null || i2 >= fArr.length) {
                    Float f3 = this.s;
                    if (f3 == null || f3.floatValue() == -1.0f) {
                        Log.e("CircularFlow", "Added angle to view with id: " + ((String) map.get(Integer.valueOf(viewF.getId()))));
                    } else {
                        this.p++;
                        if (this.m == null) {
                            this.m = new float[1];
                        }
                        float[] angles = getAngles();
                        this.m = angles;
                        angles[this.p - 1] = f2;
                    }
                } else {
                    f2 = fArr[i2];
                }
                ConstraintLayout.LayoutParams layoutParams = (ConstraintLayout.LayoutParams) viewF.getLayoutParams();
                layoutParams.r = f2;
                layoutParams.p = this.l;
                layoutParams.q = i3;
                viewF.setLayoutParams(layoutParams);
            }
        }
        e();
    }

    public void setDefaultAngle(float f) {
        v = f;
    }

    public void setDefaultRadius(int i2) {
        u = i2;
    }

    public final void t(String str) {
        float[] fArr;
        if (str == null || str.length() == 0 || this.c == null || (fArr = this.m) == null) {
            return;
        }
        if (this.p + 1 > fArr.length) {
            this.m = Arrays.copyOf(fArr, fArr.length + 1);
        }
        this.m[this.p] = Integer.parseInt(str);
        this.p++;
    }

    public final void u(String str) {
        Context context;
        int[] iArr;
        if (str == null || str.length() == 0 || (context = this.c) == null || (iArr = this.n) == null) {
            return;
        }
        if (this.o + 1 > iArr.length) {
            this.n = Arrays.copyOf(iArr, iArr.length + 1);
        }
        this.n[this.o] = (int) (Integer.parseInt(str) * context.getResources().getDisplayMetrics().density);
        this.o++;
    }

    public CircularFlow(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
    }
}
