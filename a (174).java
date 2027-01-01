package androidx.fragment.app;

import androidx.lifecycle.Lifecycle$State;
import com.facebook.g0;
import defpackage.cp;
import defpackage.f04;
import defpackage.ho3;
import defpackage.ij6;
import defpackage.j2b;
import defpackage.my5;
import defpackage.q04;
import defpackage.ty5;
import defpackage.u14;
import defpackage.v10;
import defpackage.w14;
import defpackage.x14;
import java.io.PrintWriter;
import java.lang.reflect.Modifier;
import java.util.ArrayList;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public final class a extends x14 implements q04 {
    public final w r;
    public boolean s;
    public int t;

    public a(w wVar) {
        wVar.H();
        f04 f04Var = wVar.w;
        if (f04Var != null) {
            f04Var.b.getClassLoader();
        }
        this.a = new ArrayList();
        this.f4534h = true;
        this.p = false;
        this.t = -1;
        this.r = wVar;
    }

    @Override // defpackage.q04
    public final boolean a(ArrayList arrayList, ArrayList arrayList2) {
        if (w.J(2)) {
            toString();
        }
        arrayList.add(this);
        arrayList2.add(Boolean.FALSE);
        if (!this.g) {
            return true;
        }
        this.r.d.add(this);
        return true;
    }

    @Override // defpackage.x14
    public final void c(int i2, Fragment fragment, String str, int i3) {
        String str2 = fragment.mPreviousWho;
        if (str2 != null) {
            u14.d(fragment, str2);
        }
        Class<?> cls = fragment.getClass();
        int modifiers = cls.getModifiers();
        if (cls.isAnonymousClass() || !Modifier.isPublic(modifiers) || (cls.isMemberClass() && !Modifier.isStatic(modifiers))) {
            g0.g("Fragment ", cls.getCanonicalName(), " must be a public static class to be  properly recreated from instance state.");
            return;
        }
        if (str != null) {
            String str3 = fragment.mTag;
            if (str3 != null && !str.equals(str3)) {
                StringBuilder sb = new StringBuilder("Can't change tag of fragment ");
                sb.append(fragment);
                sb.append(": was ");
                j2b.h(ij6.q(sb, fragment.mTag, " now ", str));
                return;
            }
            fragment.mTag = str;
        }
        if (i2 != 0) {
            if (i2 == -1) {
                ho3.i("Can't add fragment ", fragment, " with tag ", str, " to container view with no id");
                return;
            }
            int i4 = fragment.mFragmentId;
            if (i4 != 0 && i4 != i2) {
                StringBuilder sb2 = new StringBuilder("Can't change container ID of fragment ");
                sb2.append(fragment);
                sb2.append(": was ");
                j2b.h(v10.d(fragment.mFragmentId, i2, " now ", sb2));
                return;
            }
            fragment.mFragmentId = i2;
            fragment.mContainerId = i2;
        }
        b(new w14(fragment, i3));
        fragment.mFragmentManager = this.r;
    }

    public final void e(int i2) {
        ArrayList arrayList = this.a;
        if (this.g) {
            if (w.J(2)) {
                toString();
            }
            int size = arrayList.size();
            for (int i3 = 0; i3 < size; i3++) {
                w14 w14Var = (w14) arrayList.get(i3);
                Fragment fragment = w14Var.b;
                if (fragment != null) {
                    fragment.mBackStackNesting += i2;
                    if (w.J(2)) {
                        Objects.toString(w14Var.b);
                        int i4 = w14Var.b.mBackStackNesting;
                    }
                }
            }
        }
    }

    public final int f(boolean z) {
        if (this.s) {
            j2b.h("commit already called");
            return 0;
        }
        if (w.J(2)) {
            toString();
            PrintWriter printWriter = new PrintWriter(new ty5());
            i("  ", printWriter, true);
            printWriter.close();
        }
        this.s = true;
        boolean z2 = this.g;
        w wVar = this.r;
        if (z2) {
            this.t = wVar.j.getAndIncrement();
        } else {
            this.t = -1;
        }
        wVar.x(this, z);
        return this.t;
    }

    public final void g() {
        if (this.g) {
            j2b.h("This transaction is already being added to the back stack");
        } else {
            this.f4534h = false;
            this.r.A(this, false);
        }
    }

    public final void h() {
        if (this.g) {
            j2b.h("This transaction is already being added to the back stack");
        } else {
            this.f4534h = false;
            this.r.A(this, true);
        }
    }

    public final void i(String str, PrintWriter printWriter, boolean z) {
        String str2;
        ArrayList arrayList = this.a;
        if (z) {
            printWriter.print(str);
            printWriter.print("mName=");
            printWriter.print(this.f4535i);
            printWriter.print(" mIndex=");
            printWriter.print(this.t);
            printWriter.print(" mCommitted=");
            printWriter.println(this.s);
            if (this.f != 0) {
                printWriter.print(str);
                printWriter.print("mTransition=#");
                printWriter.print(Integer.toHexString(this.f));
            }
            if (this.b != 0 || this.c != 0) {
                printWriter.print(str);
                printWriter.print("mEnterAnim=#");
                printWriter.print(Integer.toHexString(this.b));
                printWriter.print(" mExitAnim=#");
                printWriter.println(Integer.toHexString(this.c));
            }
            if (this.d != 0 || this.e != 0) {
                printWriter.print(str);
                printWriter.print("mPopEnterAnim=#");
                printWriter.print(Integer.toHexString(this.d));
                printWriter.print(" mPopExitAnim=#");
                printWriter.println(Integer.toHexString(this.e));
            }
            if (this.j != 0 || this.k != null) {
                printWriter.print(str);
                printWriter.print("mBreadCrumbTitleRes=#");
                printWriter.print(Integer.toHexString(this.j));
                printWriter.print(" mBreadCrumbTitleText=");
                printWriter.println(this.k);
            }
            if (this.l != 0 || this.m != null) {
                printWriter.print(str);
                printWriter.print("mBreadCrumbShortTitleRes=#");
                printWriter.print(Integer.toHexString(this.l));
                printWriter.print(" mBreadCrumbShortTitleText=");
                printWriter.println(this.m);
            }
        }
        if (arrayList.isEmpty()) {
            return;
        }
        printWriter.print(str);
        printWriter.println("Operations:");
        int size = arrayList.size();
        for (int i2 = 0; i2 < size; i2++) {
            w14 w14Var = (w14) arrayList.get(i2);
            switch (w14Var.a) {
                case 0:
                    str2 = "NULL";
                    break;
                case 1:
                    str2 = "ADD";
                    break;
                case 2:
                    str2 = "REPLACE";
                    break;
                case 3:
                    str2 = "REMOVE";
                    break;
                case 4:
                    str2 = "HIDE";
                    break;
                case 5:
                    str2 = "SHOW";
                    break;
                case 6:
                    str2 = "DETACH";
                    break;
                case 7:
                    str2 = "ATTACH";
                    break;
                case 8:
                    str2 = "SET_PRIMARY_NAV";
                    break;
                case 9:
                    str2 = "UNSET_PRIMARY_NAV";
                    break;
                case 10:
                    str2 = "OP_SET_MAX_LIFECYCLE";
                    break;
                default:
                    str2 = "cmd=" + w14Var.a;
                    break;
            }
            printWriter.print(str);
            printWriter.print("  Op #");
            printWriter.print(i2);
            printWriter.print(": ");
            printWriter.print(str2);
            printWriter.print(" ");
            printWriter.println(w14Var.b);
            if (z) {
                if (w14Var.d != 0 || w14Var.e != 0) {
                    printWriter.print(str);
                    printWriter.print("enterAnim=#");
                    printWriter.print(Integer.toHexString(w14Var.d));
                    printWriter.print(" exitAnim=#");
                    printWriter.println(Integer.toHexString(w14Var.e));
                }
                if (w14Var.f != 0 || w14Var.g != 0) {
                    printWriter.print(str);
                    printWriter.print("popEnterAnim=#");
                    printWriter.print(Integer.toHexString(w14Var.f));
                    printWriter.print(" popExitAnim=#");
                    printWriter.println(Integer.toHexString(w14Var.g));
                }
            }
        }
    }

    public final a j(Fragment fragment) {
        w wVar = fragment.mFragmentManager;
        if (wVar == null || wVar == this.r) {
            b(new w14(fragment, 4));
            return this;
        }
        cp.j(fragment, "Cannot hide Fragment attached to a different FragmentManager. Fragment ");
        return null;
    }

    public final a k(Fragment fragment) {
        w wVar = fragment.mFragmentManager;
        if (wVar == null || wVar == this.r) {
            b(new w14(fragment, 3));
            return this;
        }
        cp.j(fragment, "Cannot remove Fragment attached to a different FragmentManager. Fragment ");
        return null;
    }

    public final a l(Fragment fragment, Lifecycle$State lifecycle$State) {
        w wVar = fragment.mFragmentManager;
        w wVar2 = this.r;
        if (wVar != wVar2) {
            ho3.g(wVar2, "Cannot setMaxLifecycle for Fragment not attached to FragmentManager ");
            return null;
        }
        if (lifecycle$State == Lifecycle$State.INITIALIZED && fragment.mState > -1) {
            my5.i("Cannot set maximum Lifecycle to ", lifecycle$State, " after the Fragment has been created");
            return null;
        }
        if (lifecycle$State == Lifecycle$State.DESTROYED) {
            my5.i("Cannot set maximum Lifecycle to ", lifecycle$State, ". Use remove() to remove the fragment from the FragmentManager and trigger its destruction.");
            return null;
        }
        w14 w14Var = new w14();
        w14Var.a = 10;
        w14Var.b = fragment;
        w14Var.c = false;
        w14Var.f4431h = fragment.mMaxState;
        w14Var.f4432i = lifecycle$State;
        b(w14Var);
        return this;
    }

    public final a m(Fragment fragment) {
        w wVar = fragment.mFragmentManager;
        if (wVar == null || wVar == this.r) {
            b(new w14(fragment, 5));
            return this;
        }
        cp.j(fragment, "Cannot show Fragment attached to a different FragmentManager. Fragment ");
        return null;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder(128);
        sb.append("BackStackEntry{");
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        if (this.t >= 0) {
            sb.append(" #");
            sb.append(this.t);
        }
        if (this.f4535i != null) {
            sb.append(" ");
            sb.append(this.f4535i);
        }
        sb.append("}");
        return sb.toString();
    }
}
