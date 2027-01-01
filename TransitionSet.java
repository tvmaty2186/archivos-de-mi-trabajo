package androidx.transition;

import android.animation.TimeInterpolator;
import android.content.Context;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.util.AndroidRuntimeException;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import defpackage.dv9;
import defpackage.f6c;
import defpackage.gha;
import defpackage.ij6;
import defpackage.lb0;
import defpackage.mja;
import defpackage.n39;
import defpackage.sja;
import defpackage.ve9;
import defpackage.wja;
import defpackage.yk7;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public class TransitionSet extends Transition {
    public ArrayList F;
    public boolean G;
    public int H;
    public boolean I;
    public int J;

    public TransitionSet(@NonNull Context context, @NonNull AttributeSet attributeSet) {
        super(context, attributeSet);
        this.F = new ArrayList();
        this.G = true;
        this.I = false;
        this.J = 0;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, n39.f3699i);
        R(f6c.v(typedArrayObtainStyledAttributes, (XmlResourceParser) attributeSet, "transitionOrdering", 0, 0));
        typedArrayObtainStyledAttributes.recycle();
    }

    @Override // androidx.transition.Transition
    public final Transition A(mja mjaVar) {
        super.A(mjaVar);
        return this;
    }

    @Override // androidx.transition.Transition
    public final void B(View view) {
        for (int i2 = 0; i2 < this.F.size(); i2++) {
            ((Transition) this.F.get(i2)).B(view);
        }
        this.f.remove(view);
    }

    @Override // androidx.transition.Transition
    public final void C(View view) {
        super.C(view);
        int size = this.F.size();
        for (int i2 = 0; i2 < size; i2++) {
            ((Transition) this.F.get(i2)).C(view);
        }
    }

    @Override // androidx.transition.Transition
    public final void D() {
        ArrayList arrayList;
        if (this.F.isEmpty()) {
            L();
            m();
            return;
        }
        sja sjaVar = new sja();
        sjaVar.b = this;
        ArrayList arrayList2 = this.F;
        int size = arrayList2.size();
        int i2 = 0;
        int i3 = 0;
        while (i3 < size) {
            Object obj = arrayList2.get(i3);
            i3++;
            ((Transition) obj).a(sjaVar);
        }
        this.H = this.F.size();
        if (this.G) {
            ArrayList arrayList3 = this.F;
            int size2 = arrayList3.size();
            while (i2 < size2) {
                Object obj2 = arrayList3.get(i2);
                i2++;
                ((Transition) obj2).D();
            }
            return;
        }
        int i4 = 1;
        while (true) {
            int size3 = this.F.size();
            arrayList = this.F;
            if (i4 >= size3) {
                break;
            }
            ((Transition) arrayList.get(i4 - 1)).a(new sja((Transition) this.F.get(i4), 2));
            i4++;
        }
        Transition transition = (Transition) arrayList.get(0);
        if (transition != null) {
            transition.D();
        }
    }

    /* JADX WARN: Code duplicated, block: B:55:0x00c7  */
    /* JADX WARN: Code duplicated, block: B:63:0x00d7  */
    /* JADX WARN: Code duplicated, block: B:74:? A[RETURN, SYNTHETIC] */
    @Override // androidx.transition.Transition
    public final void E(long j, long j2) {
        long j3;
        long j4 = this.y;
        long j5 = 0;
        if (this.f274i != null) {
            if (j < 0 && j2 < 0) {
                return;
            }
            if (j > j4 && j2 > j4) {
                return;
            }
        }
        boolean z = j < j2;
        if ((j >= 0 && j2 < 0) || (j <= j4 && j2 > j4)) {
            this.r = false;
            x(this, gha.b, z);
        }
        if (!this.G) {
            int size = 1;
            while (true) {
                int size2 = this.F.size();
                ArrayList arrayList = this.F;
                if (size >= size2) {
                    size = arrayList.size();
                    break;
                } else if (((Transition) arrayList.get(size)).A > j2) {
                    break;
                } else {
                    size++;
                }
            }
            int i2 = size - 1;
            if (j >= j2) {
                while (true) {
                    if (i2 < this.F.size()) {
                        Transition transition = (Transition) this.F.get(i2);
                        long j6 = transition.A;
                        j3 = j5;
                        long j7 = j - j6;
                        if (j7 < j3) {
                            break;
                        }
                        transition.E(j7, j2 - j6);
                        i2++;
                        j5 = j3;
                    }
                }
            } else {
                j3 = 0;
                while (i2 >= 0) {
                    Transition transition2 = (Transition) this.F.get(i2);
                    long j8 = transition2.A;
                    long j9 = j - j8;
                    transition2.E(j9, j2 - j8);
                    if (j9 >= 0) {
                        break;
                    } else {
                        i2--;
                    }
                }
            }
            if (this.f274i != null) {
                if ((j > j4 || j2 > j4) && (j >= 0 || j2 < j3)) {
                    return;
                }
                if (j > j4) {
                    this.r = true;
                }
                x(this, gha.c, z);
            }
        }
        for (int i3 = 0; i3 < this.F.size(); i3++) {
            ((Transition) this.F.get(i3)).E(j, j2);
        }
        j3 = j5;
        if (this.f274i != null) {
            if (j > j4) {
                return;
            } else {
                return;
            }
            if (j > j4) {
                this.r = true;
            }
            x(this, gha.c, z);
        }
    }

    @Override // androidx.transition.Transition
    public final void G(yk7 yk7Var) {
        this.w = yk7Var;
        this.J |= 8;
        int size = this.F.size();
        for (int i2 = 0; i2 < size; i2++) {
            ((Transition) this.F.get(i2)).G(yk7Var);
        }
    }

    @Override // androidx.transition.Transition
    public final void I(PathMotion pathMotion) {
        super.I(pathMotion);
        this.J |= 4;
        if (this.F != null) {
            for (int i2 = 0; i2 < this.F.size(); i2++) {
                ((Transition) this.F.get(i2)).I(pathMotion);
            }
        }
    }

    @Override // androidx.transition.Transition
    public final void J(lb0 lb0Var) {
        this.v = lb0Var;
        this.J |= 2;
        int size = this.F.size();
        for (int i2 = 0; i2 < size; i2++) {
            ((Transition) this.F.get(i2)).J(lb0Var);
        }
    }

    @Override // androidx.transition.Transition
    public final void K(long j) {
        this.b = j;
    }

    @Override // androidx.transition.Transition
    public final String M(String str) {
        String strM = super.M(str);
        for (int i2 = 0; i2 < this.F.size(); i2++) {
            StringBuilder sbS = ij6.s(strM, "\n");
            sbS.append(((Transition) this.F.get(i2)).M(str.concat("  ")));
            strM = sbS.toString();
        }
        return strM;
    }

    public final void N(Transition transition) {
        this.F.add(transition);
        transition.f274i = this;
        long j = this.c;
        if (j >= 0) {
            transition.F(j);
        }
        if ((this.J & 1) != 0) {
            transition.H(this.d);
        }
        if ((this.J & 2) != 0) {
            transition.J(this.v);
        }
        if ((this.J & 4) != 0) {
            transition.I(this.x);
        }
        if ((this.J & 8) != 0) {
            transition.G(this.w);
        }
    }

    public final Transition O(int i2) {
        if (i2 < 0 || i2 >= this.F.size()) {
            return null;
        }
        return (Transition) this.F.get(i2);
    }

    @Override // androidx.transition.Transition
    /* JADX INFO: renamed from: P, reason: merged with bridge method [inline-methods] */
    public final void F(long j) {
        ArrayList arrayList;
        this.c = j;
        if (j < 0 || (arrayList = this.F) == null) {
            return;
        }
        int size = arrayList.size();
        for (int i2 = 0; i2 < size; i2++) {
            ((Transition) this.F.get(i2)).F(j);
        }
    }

    @Override // androidx.transition.Transition
    /* JADX INFO: renamed from: Q, reason: merged with bridge method [inline-methods] */
    public final void H(TimeInterpolator timeInterpolator) {
        this.J |= 1;
        ArrayList arrayList = this.F;
        if (arrayList != null) {
            int size = arrayList.size();
            for (int i2 = 0; i2 < size; i2++) {
                ((Transition) this.F.get(i2)).H(timeInterpolator);
            }
        }
        this.d = timeInterpolator;
    }

    public final void R(int i2) {
        if (i2 == 0) {
            this.G = true;
        } else {
            if (i2 != 1) {
                throw new AndroidRuntimeException(dv9.h("Invalid parameter for TransitionSet ordering: ", i2));
            }
            this.G = false;
        }
    }

    @Override // androidx.transition.Transition
    public final void b(View view) {
        for (int i2 = 0; i2 < this.F.size(); i2++) {
            ((Transition) this.F.get(i2)).b(view);
        }
        this.f.add(view);
    }

    @Override // androidx.transition.Transition
    public final void cancel() {
        super.cancel();
        int size = this.F.size();
        for (int i2 = 0; i2 < size; i2++) {
            ((Transition) this.F.get(i2)).cancel();
        }
    }

    @Override // androidx.transition.Transition
    public final void d(wja wjaVar) {
        View view = wjaVar.b;
        if (v(view)) {
            ArrayList arrayList = this.F;
            int size = arrayList.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList.get(i2);
                i2++;
                Transition transition = (Transition) obj;
                if (transition.v(view)) {
                    transition.d(wjaVar);
                    wjaVar.c.add(transition);
                }
            }
        }
    }

    @Override // androidx.transition.Transition
    public final void f(wja wjaVar) {
        super.f(wjaVar);
        int size = this.F.size();
        for (int i2 = 0; i2 < size; i2++) {
            ((Transition) this.F.get(i2)).f(wjaVar);
        }
    }

    @Override // androidx.transition.Transition
    public final void g(wja wjaVar) {
        View view = wjaVar.b;
        if (v(view)) {
            ArrayList arrayList = this.F;
            int size = arrayList.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList.get(i2);
                i2++;
                Transition transition = (Transition) obj;
                if (transition.v(view)) {
                    transition.g(wjaVar);
                    wjaVar.c.add(transition);
                }
            }
        }
    }

    @Override // androidx.transition.Transition
    /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
    public final Transition clone() {
        TransitionSet transitionSet = (TransitionSet) super.clone();
        transitionSet.F = new ArrayList();
        int size = this.F.size();
        for (int i2 = 0; i2 < size; i2++) {
            Transition transitionClone = ((Transition) this.F.get(i2)).clone();
            transitionSet.F.add(transitionClone);
            transitionClone.f274i = transitionSet;
        }
        return transitionSet;
    }

    @Override // androidx.transition.Transition
    public final void l(ViewGroup viewGroup, ve9 ve9Var, ve9 ve9Var2, ArrayList arrayList, ArrayList arrayList2) {
        long j = this.b;
        int size = this.F.size();
        for (int i2 = 0; i2 < size; i2++) {
            Transition transition = (Transition) this.F.get(i2);
            if (j > 0 && (this.G || i2 == 0)) {
                long j2 = transition.b;
                if (j2 > 0) {
                    transition.K(j2 + j);
                } else {
                    transition.K(j);
                }
            }
            transition.l(viewGroup, ve9Var, ve9Var2, arrayList, arrayList2);
        }
    }

    @Override // androidx.transition.Transition
    public final boolean s() {
        for (int i2 = 0; i2 < this.F.size(); i2++) {
            if (((Transition) this.F.get(i2)).s()) {
                return true;
            }
        }
        return false;
    }

    @Override // androidx.transition.Transition
    public final boolean t() {
        int size = this.F.size();
        for (int i2 = 0; i2 < size; i2++) {
            if (!((Transition) this.F.get(i2)).t()) {
                return false;
            }
        }
        return true;
    }

    @Override // androidx.transition.Transition
    public final void y(View view) {
        super.y(view);
        int size = this.F.size();
        for (int i2 = 0; i2 < size; i2++) {
            ((Transition) this.F.get(i2)).y(view);
        }
    }

    @Override // androidx.transition.Transition
    public final void z() {
        this.y = 0L;
        int i2 = 0;
        sja sjaVar = new sja(this, i2);
        while (i2 < this.F.size()) {
            Transition transition = (Transition) this.F.get(i2);
            transition.a(sjaVar);
            transition.z();
            long j = transition.y;
            boolean z = this.G;
            long j2 = this.y;
            if (z) {
                this.y = Math.max(j2, j);
            } else {
                transition.A = j2;
                this.y = j2 + j;
            }
            i2++;
        }
    }

    public TransitionSet() {
        this.F = new ArrayList();
        this.G = true;
        this.I = false;
        this.J = 0;
    }
}
