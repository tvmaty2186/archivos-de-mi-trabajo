package defpackage;

import android.os.Handler;
import android.os.Looper;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.strictmode.FragmentReuseViolation;
import androidx.fragment.app.strictmode.FragmentStrictMode$Flag;
import androidx.fragment.app.strictmode.FragmentTagUsageViolation;
import androidx.fragment.app.strictmode.GetRetainInstanceUsageViolation;
import androidx.fragment.app.strictmode.GetTargetFragmentRequestCodeUsageViolation;
import androidx.fragment.app.strictmode.GetTargetFragmentUsageViolation;
import androidx.fragment.app.strictmode.SetRetainInstanceUsageViolation;
import androidx.fragment.app.strictmode.SetTargetFragmentUsageViolation;
import androidx.fragment.app.strictmode.SetUserVisibleHintViolation;
import androidx.fragment.app.strictmode.Violation;
import androidx.fragment.app.strictmode.WrongFragmentContainerViolation;
import androidx.fragment.app.strictmode.WrongNestedHierarchyViolation;
import androidx.fragment.app.w;
import java.util.Set;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.DispatchException;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class u14 {
    public static final t14 a = t14.c;

    public static t14 a(Fragment fragment) {
        while (fragment != null) {
            if (fragment.isAdded()) {
                fragment.getParentFragmentManager().getClass();
            }
            fragment = fragment.getParentFragment();
        }
        return a;
    }

    public static void b(t14 t14Var, Violation violation) throws DispatchException {
        Fragment fragment = violation.getFragment();
        String name = fragment.getClass().getName();
        Set set = t14Var.a;
        set.contains(FragmentStrictMode$Flag.PENALTY_LOG);
        if (set.contains(FragmentStrictMode$Flag.PENALTY_DEATH)) {
            ld2 ld2Var = new ld2(23, name, violation);
            if (!fragment.isAdded()) {
                ld2Var.run();
                throw null;
            }
            Handler handler = fragment.getParentFragmentManager().w.c;
            if (Intrinsics.b(handler.getLooper(), Looper.myLooper())) {
                ld2Var.run();
                throw null;
            }
            handler.post(ld2Var);
        }
    }

    public static void c(Violation violation) {
        if (w.J(3)) {
            violation.getFragment().getClass();
        }
    }

    public static final void d(Fragment fragment, String str) {
        fragment.getClass();
        str.getClass();
        FragmentReuseViolation fragmentReuseViolation = new FragmentReuseViolation(fragment, str);
        c(fragmentReuseViolation);
        t14 t14VarA = a(fragment);
        if (t14VarA.a.contains(FragmentStrictMode$Flag.DETECT_FRAGMENT_REUSE) && n(t14VarA, fragment.getClass(), FragmentReuseViolation.class)) {
            b(t14VarA, fragmentReuseViolation);
        }
    }

    public static final void e(Fragment fragment, ViewGroup viewGroup) {
        FragmentTagUsageViolation fragmentTagUsageViolation = new FragmentTagUsageViolation(fragment, viewGroup);
        c(fragmentTagUsageViolation);
        t14 t14VarA = a(fragment);
        if (t14VarA.a.contains(FragmentStrictMode$Flag.DETECT_FRAGMENT_TAG_USAGE) && n(t14VarA, fragment.getClass(), FragmentTagUsageViolation.class)) {
            b(t14VarA, fragmentTagUsageViolation);
        }
    }

    public static final void f(Fragment fragment) {
        GetRetainInstanceUsageViolation getRetainInstanceUsageViolation = new GetRetainInstanceUsageViolation(fragment);
        c(getRetainInstanceUsageViolation);
        t14 t14VarA = a(fragment);
        if (t14VarA.a.contains(FragmentStrictMode$Flag.DETECT_RETAIN_INSTANCE_USAGE) && n(t14VarA, fragment.getClass(), GetRetainInstanceUsageViolation.class)) {
            b(t14VarA, getRetainInstanceUsageViolation);
        }
    }

    public static final void g(Fragment fragment) {
        GetTargetFragmentRequestCodeUsageViolation getTargetFragmentRequestCodeUsageViolation = new GetTargetFragmentRequestCodeUsageViolation(fragment);
        c(getTargetFragmentRequestCodeUsageViolation);
        t14 t14VarA = a(fragment);
        if (t14VarA.a.contains(FragmentStrictMode$Flag.DETECT_TARGET_FRAGMENT_USAGE) && n(t14VarA, fragment.getClass(), GetTargetFragmentRequestCodeUsageViolation.class)) {
            b(t14VarA, getTargetFragmentRequestCodeUsageViolation);
        }
    }

    public static final void h(Fragment fragment) {
        GetTargetFragmentUsageViolation getTargetFragmentUsageViolation = new GetTargetFragmentUsageViolation(fragment);
        c(getTargetFragmentUsageViolation);
        t14 t14VarA = a(fragment);
        if (t14VarA.a.contains(FragmentStrictMode$Flag.DETECT_TARGET_FRAGMENT_USAGE) && n(t14VarA, fragment.getClass(), GetTargetFragmentUsageViolation.class)) {
            b(t14VarA, getTargetFragmentUsageViolation);
        }
    }

    public static final void i(Fragment fragment) {
        SetRetainInstanceUsageViolation setRetainInstanceUsageViolation = new SetRetainInstanceUsageViolation(fragment);
        c(setRetainInstanceUsageViolation);
        t14 t14VarA = a(fragment);
        if (t14VarA.a.contains(FragmentStrictMode$Flag.DETECT_RETAIN_INSTANCE_USAGE) && n(t14VarA, fragment.getClass(), SetRetainInstanceUsageViolation.class)) {
            b(t14VarA, setRetainInstanceUsageViolation);
        }
    }

    public static final void j(Fragment fragment, Fragment fragment2, int i2) {
        SetTargetFragmentUsageViolation setTargetFragmentUsageViolation = new SetTargetFragmentUsageViolation(fragment, fragment2, i2);
        c(setTargetFragmentUsageViolation);
        t14 t14VarA = a(fragment);
        if (t14VarA.a.contains(FragmentStrictMode$Flag.DETECT_TARGET_FRAGMENT_USAGE) && n(t14VarA, fragment.getClass(), SetTargetFragmentUsageViolation.class)) {
            b(t14VarA, setTargetFragmentUsageViolation);
        }
    }

    public static final void k(Fragment fragment, boolean z) {
        SetUserVisibleHintViolation setUserVisibleHintViolation = new SetUserVisibleHintViolation(fragment, z);
        c(setUserVisibleHintViolation);
        t14 t14VarA = a(fragment);
        if (t14VarA.a.contains(FragmentStrictMode$Flag.DETECT_SET_USER_VISIBLE_HINT) && n(t14VarA, fragment.getClass(), SetUserVisibleHintViolation.class)) {
            b(t14VarA, setUserVisibleHintViolation);
        }
    }

    public static final void l(Fragment fragment, ViewGroup viewGroup) {
        fragment.getClass();
        WrongFragmentContainerViolation wrongFragmentContainerViolation = new WrongFragmentContainerViolation(fragment, viewGroup);
        c(wrongFragmentContainerViolation);
        t14 t14VarA = a(fragment);
        if (t14VarA.a.contains(FragmentStrictMode$Flag.DETECT_WRONG_FRAGMENT_CONTAINER) && n(t14VarA, fragment.getClass(), WrongFragmentContainerViolation.class)) {
            b(t14VarA, wrongFragmentContainerViolation);
        }
    }

    public static final void m(Fragment fragment, Fragment fragment2, int i2) {
        fragment.getClass();
        WrongNestedHierarchyViolation wrongNestedHierarchyViolation = new WrongNestedHierarchyViolation(fragment, fragment2, i2);
        c(wrongNestedHierarchyViolation);
        t14 t14VarA = a(fragment);
        if (t14VarA.a.contains(FragmentStrictMode$Flag.DETECT_WRONG_NESTED_HIERARCHY) && n(t14VarA, fragment.getClass(), WrongNestedHierarchyViolation.class)) {
            b(t14VarA, wrongNestedHierarchyViolation);
        }
    }

    public static boolean n(t14 t14Var, Class cls, Class cls2) {
        Set set = (Set) t14Var.b.get(cls.getName());
        if (set == null) {
            return true;
        }
        if (Intrinsics.b(cls2.getSuperclass(), Violation.class) || !CollectionsKt.H(set, cls2.getSuperclass())) {
            return !set.contains(cls2);
        }
        return false;
    }
}
