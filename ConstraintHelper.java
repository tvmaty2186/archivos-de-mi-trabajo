package androidx.constraintlayout.widget;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.util.AttributeSet;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import defpackage.do1;
import defpackage.he8;
import defpackage.lo1;
import defpackage.si4;
import defpackage.we8;
import java.util.Arrays;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class ConstraintHelper extends View {
    public int[] a;
    public int b;
    public final Context c;
    public si4 d;
    public String e;
    public String f;
    public View[] g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final HashMap f194h;

    public ConstraintHelper(Context context) {
        super(context);
        this.a = new int[32];
        this.g = null;
        this.f194h = new HashMap();
        this.c = context;
        k(null);
    }

    public final void b(String str) {
        if (str.length() == 0 || this.c == null) {
            return;
        }
        String strTrim = str.trim();
        if (getParent() instanceof ConstraintLayout) {
        }
        int i2 = i(strTrim);
        if (i2 != 0) {
            this.f194h.put(Integer.valueOf(i2), strTrim);
            c(i2);
        }
    }

    public final void c(int i2) {
        if (i2 == getId()) {
            return;
        }
        int i3 = this.b + 1;
        int[] iArr = this.a;
        if (i3 > iArr.length) {
            this.a = Arrays.copyOf(iArr, iArr.length * 2);
        }
        int[] iArr2 = this.a;
        int i4 = this.b;
        iArr2[i4] = i2;
        this.b = i4 + 1;
    }

    public final void d(String str) {
        if (str.length() == 0 || this.c == null) {
            return;
        }
        String strTrim = str.trim();
        ConstraintLayout constraintLayout = getParent() instanceof ConstraintLayout ? (ConstraintLayout) getParent() : null;
        if (constraintLayout == null) {
            return;
        }
        int childCount = constraintLayout.getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = constraintLayout.getChildAt(i2);
            ViewGroup.LayoutParams layoutParams = childAt.getLayoutParams();
            if ((layoutParams instanceof ConstraintLayout.LayoutParams) && strTrim.equals(((ConstraintLayout.LayoutParams) layoutParams).Y) && childAt.getId() != -1) {
                c(childAt.getId());
            }
        }
    }

    public final void e() {
        ViewParent parent = getParent();
        if (parent == null || !(parent instanceof ConstraintLayout)) {
            return;
        }
        f((ConstraintLayout) parent);
    }

    public final void f(ConstraintLayout constraintLayout) {
        int visibility = getVisibility();
        float elevation = getElevation();
        for (int i2 = 0; i2 < this.b; i2++) {
            View viewF = constraintLayout.f(this.a[i2]);
            if (viewF != null) {
                viewF.setVisibility(visibility);
                if (elevation > 0.0f) {
                    viewF.setTranslationZ(viewF.getTranslationZ() + elevation);
                }
            }
        }
    }

    public int[] getReferencedIds() {
        return Arrays.copyOf(this.a, this.b);
    }

    public final int h(ConstraintLayout constraintLayout, String str) {
        Resources resources;
        String resourceEntryName;
        if (str != null && (resources = this.c.getResources()) != null) {
            int childCount = constraintLayout.getChildCount();
            for (int i2 = 0; i2 < childCount; i2++) {
                View childAt = constraintLayout.getChildAt(i2);
                if (childAt.getId() != -1) {
                    try {
                        resourceEntryName = resources.getResourceEntryName(childAt.getId());
                    } catch (Resources.NotFoundException unused) {
                        resourceEntryName = null;
                    }
                    if (str.equals(resourceEntryName)) {
                        return childAt.getId();
                    }
                }
            }
        }
        return 0;
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0038  */
    public final int i(String str) {
        int iH;
        HashMap map;
        ConstraintLayout constraintLayout = getParent() instanceof ConstraintLayout ? (ConstraintLayout) getParent() : null;
        if (!isInEditMode() || constraintLayout == null) {
            iH = 0;
        } else {
            Object obj = (str == null || (map = constraintLayout.m) == null || !map.containsKey(str)) ? null : constraintLayout.m.get(str);
            if (obj instanceof Integer) {
                iH = ((Integer) obj).intValue();
            } else {
                iH = 0;
            }
        }
        if (iH == 0 && constraintLayout != null) {
            iH = h(constraintLayout, str);
        }
        if (iH == 0) {
            try {
                iH = he8.class.getField(str).getInt(null);
            } catch (Exception unused) {
            }
        }
        if (iH != 0) {
            return iH;
        }
        Context context = this.c;
        return context.getResources().getIdentifier(str, "id", context.getPackageName());
    }

    public final View[] j(ConstraintLayout constraintLayout) {
        View[] viewArr = this.g;
        if (viewArr == null || viewArr.length != this.b) {
            this.g = new View[this.b];
        }
        for (int i2 = 0; i2 < this.b; i2++) {
            this.g[i2] = constraintLayout.f(this.a[i2]);
        }
        return this.g;
    }

    public void k(AttributeSet attributeSet) {
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, we8.c);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i2 = 0; i2 < indexCount; i2++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i2);
                if (index == 35) {
                    String string = typedArrayObtainStyledAttributes.getString(index);
                    this.e = string;
                    setIds(string);
                } else if (index == 36) {
                    String string2 = typedArrayObtainStyledAttributes.getString(index);
                    this.f = string2;
                    setReferenceTags(string2);
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    public void l(c cVar, si4 si4Var, Constraints.LayoutParams layoutParams, SparseArray sparseArray) {
        do1 do1Var = cVar.e;
        int[] iArr = do1Var.j0;
        int i2 = 0;
        if (iArr != null) {
            setReferencedIds(iArr);
        } else {
            String str = do1Var.k0;
            if (str != null) {
                if (str.length() > 0) {
                    String[] strArrSplit = do1Var.k0.split(",");
                    getContext();
                    int[] iArrCopyOf = new int[strArrSplit.length];
                    int i3 = 0;
                    for (String str2 : strArrSplit) {
                        int i4 = i(str2.trim());
                        if (i4 != 0) {
                            iArrCopyOf[i3] = i4;
                            i3++;
                        }
                    }
                    if (i3 != strArrSplit.length) {
                        iArrCopyOf = Arrays.copyOf(iArrCopyOf, i3);
                    }
                    do1Var.j0 = iArrCopyOf;
                } else {
                    do1Var.j0 = null;
                }
            }
        }
        si4Var.v0 = 0;
        Arrays.fill(si4Var.u0, (Object) null);
        if (do1Var.j0 == null) {
            return;
        }
        while (true) {
            int[] iArr2 = do1Var.j0;
            if (i2 >= iArr2.length) {
                return;
            }
            lo1 lo1Var = (lo1) sparseArray.get(iArr2[i2]);
            if (lo1Var != null) {
                si4Var.r0(lo1Var);
            }
            i2++;
        }
    }

    @Override // android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        String str = this.e;
        if (str != null) {
            setIds(str);
        }
        String str2 = this.f;
        if (str2 != null) {
            setReferenceTags(str2);
        }
    }

    @Override // android.view.View
    public void onMeasure(int i2, int i3) {
        setMeasuredDimension(0, 0);
    }

    public void p(si4 si4Var, SparseArray sparseArray) {
        si4Var.v0 = 0;
        Arrays.fill(si4Var.u0, (Object) null);
        for (int i2 = 0; i2 < this.b; i2++) {
            si4Var.r0((lo1) sparseArray.get(this.a[i2]));
        }
    }

    public final void q(ConstraintLayout constraintLayout) {
        if (isInEditMode()) {
            setIds(this.e);
        }
        si4 si4Var = this.d;
        if (si4Var == null) {
            return;
        }
        si4Var.v0 = 0;
        Arrays.fill(si4Var.u0, (Object) null);
        for (int i2 = 0; i2 < this.b; i2++) {
            int i3 = this.a[i2];
            View viewF = constraintLayout.f(i3);
            if (viewF == null) {
                Integer numValueOf = Integer.valueOf(i3);
                HashMap map = this.f194h;
                String str = (String) map.get(numValueOf);
                int iH = h(constraintLayout, str);
                if (iH != 0) {
                    this.a[i2] = iH;
                    map.put(Integer.valueOf(iH), str);
                    viewF = constraintLayout.f(iH);
                }
            }
            if (viewF != null) {
                this.d.r0(constraintLayout.g(viewF));
            }
        }
        this.d.t0();
    }

    public final void r() {
        if (this.d == null) {
            return;
        }
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        if (layoutParams instanceof ConstraintLayout.LayoutParams) {
            ((ConstraintLayout.LayoutParams) layoutParams).q0 = this.d;
        }
    }

    public void setIds(String str) {
        this.e = str;
        if (str == null) {
            return;
        }
        int i2 = 0;
        this.b = 0;
        while (true) {
            int iIndexOf = str.indexOf(44, i2);
            if (iIndexOf == -1) {
                b(str.substring(i2));
                return;
            } else {
                b(str.substring(i2, iIndexOf));
                i2 = iIndexOf + 1;
            }
        }
    }

    public void setReferenceTags(String str) {
        this.f = str;
        if (str == null) {
            return;
        }
        int i2 = 0;
        this.b = 0;
        while (true) {
            int iIndexOf = str.indexOf(44, i2);
            if (iIndexOf == -1) {
                d(str.substring(i2));
                return;
            } else {
                d(str.substring(i2, iIndexOf));
                i2 = iIndexOf + 1;
            }
        }
    }

    public void setReferencedIds(int[] iArr) {
        this.e = null;
        this.b = 0;
        for (int i2 : iArr) {
            c(i2);
        }
    }

    @Override // android.view.View
    public final void setTag(int i2, Object obj) {
        super.setTag(i2, obj);
        if (obj == null && this.e == null) {
            c(i2);
        }
    }

    public void n() {
    }

    public ConstraintHelper(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.a = new int[32];
        this.g = null;
        this.f194h = new HashMap();
        this.c = context;
        k(attributeSet);
    }

    public void g(ConstraintLayout constraintLayout) {
    }

    public void o(ConstraintLayout constraintLayout) {
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
    }

    public ConstraintHelper(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        this.a = new int[32];
        this.g = null;
        this.f194h = new HashMap();
        this.c = context;
        k(attributeSet);
    }

    public void m(lo1 lo1Var, boolean z) {
    }
}
