package androidx.fragment.app;

import android.content.res.Resources;
import android.os.BadParcelableException;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.SparseArray;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import com.newleaf.app.android.victor.R;
import com.tapjoy.TJAdUnitConstants;
import defpackage.d7b;
import defpackage.do3;
import defpackage.dv9;
import defpackage.f04;
import defpackage.fbb;
import defpackage.j2b;
import defpackage.l2c;
import defpackage.lr9;
import defpackage.p6b;
import defpackage.py5;
import defpackage.r14;
import defpackage.s14;
import defpackage.u14;
import defpackage.zg0;
import java.util.ArrayList;
import java.util.Objects;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public final class y {
    public final py5 a;
    public final z b;
    public final Fragment c;
    public boolean d = false;
    public int e = -1;

    public y(py5 py5Var, z zVar, ClassLoader classLoader, q qVar, Bundle bundle) {
        this.a = py5Var;
        this.b = zVar;
        Fragment fragmentA = ((FragmentState) bundle.getParcelable("state")).a(qVar, classLoader);
        this.c = fragmentA;
        fragmentA.mSavedFragmentState = bundle;
        Bundle bundle2 = bundle.getBundle(TJAdUnitConstants.String.ARGUMENTS);
        if (bundle2 != null) {
            bundle2.setClassLoader(classLoader);
        }
        fragmentA.setArguments(bundle2);
        if (w.J(2)) {
            Objects.toString(fragmentA);
        }
    }

    public final void a() {
        Fragment fragment;
        View view;
        View view2;
        Fragment fragment2 = this.c;
        View view3 = fragment2.mContainer;
        while (true) {
            fragment = null;
            if (view3 == null) {
                break;
            }
            Object tag = view3.getTag(R.id.fragment_container_view_tag);
            Fragment fragment3 = tag instanceof Fragment ? (Fragment) tag : null;
            if (fragment3 != null) {
                fragment = fragment3;
                break;
            } else {
                Object parent = view3.getParent();
                view3 = parent instanceof View ? (View) parent : null;
            }
        }
        Fragment parentFragment = fragment2.getParentFragment();
        if (fragment != null && !fragment.equals(parentFragment)) {
            u14.m(fragment2, fragment, fragment2.mContainerId);
        }
        ArrayList arrayList = this.b.a;
        ViewGroup viewGroup = fragment2.mContainer;
        int iIndexOfChild = -1;
        if (viewGroup != null) {
            int iIndexOf = arrayList.indexOf(fragment2);
            int i2 = iIndexOf - 1;
            while (true) {
                if (i2 < 0) {
                    while (true) {
                        iIndexOf++;
                        if (iIndexOf >= arrayList.size()) {
                            break;
                        }
                        Fragment fragment4 = (Fragment) arrayList.get(iIndexOf);
                        if (fragment4.mContainer == viewGroup && (view = fragment4.mView) != null) {
                            iIndexOfChild = viewGroup.indexOfChild(view);
                            break;
                        }
                    }
                } else {
                    Fragment fragment5 = (Fragment) arrayList.get(i2);
                    if (fragment5.mContainer == viewGroup && (view2 = fragment5.mView) != null) {
                        iIndexOfChild = viewGroup.indexOfChild(view2) + 1;
                        break;
                    }
                    i2--;
                }
            }
        }
        fragment2.mContainer.addView(fragment2.mView, iIndexOfChild);
    }

    public final void b() {
        boolean zJ = w.J(3);
        Fragment fragment = this.c;
        if (zJ) {
            Objects.toString(fragment);
        }
        Fragment fragment2 = fragment.mTarget;
        y yVar = null;
        z zVar = this.b;
        if (fragment2 != null) {
            y yVar2 = (y) zVar.b.get(fragment2.mWho);
            if (yVar2 == null) {
                StringBuilder sb = new StringBuilder("Fragment ");
                sb.append(fragment);
                l2c.n(sb, " declared target fragment ", fragment.mTarget, " that does not belong to this FragmentManager!");
                return;
            } else {
                fragment.mTargetWho = fragment.mTarget.mWho;
                fragment.mTarget = null;
                yVar = yVar2;
            }
        } else {
            String str = fragment.mTargetWho;
            if (str != null && (yVar = (y) zVar.b.get(str)) == null) {
                StringBuilder sb2 = new StringBuilder("Fragment ");
                sb2.append(fragment);
                sb2.append(" declared target fragment ");
                j2b.h(dv9.l(sb2, fragment.mTargetWho, " that does not belong to this FragmentManager!"));
                return;
            }
        }
        if (yVar != null) {
            yVar.i();
        }
        w wVar = fragment.mFragmentManager;
        fragment.mHost = wVar.w;
        fragment.mParentFragment = wVar.y;
        py5 py5Var = this.a;
        py5Var.n(fragment, false);
        fragment.performAttach();
        py5Var.i(fragment, false);
    }

    public final int c() {
        Fragment fragment = this.c;
        if (fragment.mFragmentManager == null) {
            return fragment.mState;
        }
        int iMin = this.e;
        int i2 = s14.a[fragment.mMaxState.ordinal()];
        if (i2 != 1) {
            if (i2 == 2) {
                iMin = Math.min(iMin, 5);
            } else if (i2 != 3) {
                iMin = i2 != 4 ? Math.min(iMin, -1) : Math.min(iMin, 0);
            } else {
                iMin = Math.min(iMin, 1);
            }
        }
        if (fragment.mFromLayout) {
            boolean z = fragment.mInLayout;
            int i3 = this.e;
            if (z) {
                iMin = Math.max(i3, 2);
                View view = fragment.mView;
                if (view != null && view.getParent() == null) {
                    iMin = Math.min(iMin, 2);
                }
            } else {
                iMin = i3 < 4 ? Math.min(iMin, fragment.mState) : Math.min(iMin, 1);
            }
        }
        if (!fragment.mAdded) {
            iMin = Math.min(iMin, 1);
        }
        ViewGroup viewGroup = fragment.mContainer;
        SpecialEffectsController$Operation$LifecycleImpact specialEffectsController$Operation$LifecycleImpact = null;
        if (viewGroup != null) {
            h hVarJ = h.j(viewGroup, fragment.getParentFragmentManager());
            d0 d0VarG = hVarJ.g(fragment);
            SpecialEffectsController$Operation$LifecycleImpact specialEffectsController$Operation$LifecycleImpact2 = d0VarG != null ? d0VarG.b : null;
            d0 d0VarH = hVarJ.h(fragment);
            specialEffectsController$Operation$LifecycleImpact = d0VarH != null ? d0VarH.b : null;
            int i4 = specialEffectsController$Operation$LifecycleImpact2 == null ? -1 : lr9.$EnumSwitchMapping$0[specialEffectsController$Operation$LifecycleImpact2.ordinal()];
            if (i4 != -1 && i4 != 1) {
                specialEffectsController$Operation$LifecycleImpact = specialEffectsController$Operation$LifecycleImpact2;
            }
        }
        if (specialEffectsController$Operation$LifecycleImpact == SpecialEffectsController$Operation$LifecycleImpact.ADDING) {
            iMin = Math.min(iMin, 6);
        } else if (specialEffectsController$Operation$LifecycleImpact == SpecialEffectsController$Operation$LifecycleImpact.REMOVING) {
            iMin = Math.max(iMin, 3);
        } else if (fragment.mRemoving) {
            iMin = fragment.isInBackStack() ? Math.min(iMin, 1) : Math.min(iMin, -1);
        }
        if (fragment.mDeferStart && fragment.mState < 5) {
            iMin = Math.min(iMin, 4);
        }
        if (fragment.mTransitioning) {
            iMin = Math.max(iMin, 3);
        }
        if (w.J(2)) {
            Objects.toString(fragment);
        }
        return iMin;
    }

    public final void d() {
        String resourceName;
        Fragment fragment = this.c;
        if (fragment.mFromLayout) {
            return;
        }
        if (w.J(3)) {
            Objects.toString(fragment);
        }
        Bundle bundle = fragment.mSavedFragmentState;
        ViewGroup viewGroup = null;
        Bundle bundle2 = bundle != null ? bundle.getBundle("savedInstanceState") : null;
        LayoutInflater layoutInflaterPerformGetLayoutInflater = fragment.performGetLayoutInflater(bundle2);
        ViewGroup viewGroup2 = fragment.mContainer;
        if (viewGroup2 != null) {
            viewGroup = viewGroup2;
        } else {
            int i2 = fragment.mContainerId;
            if (i2 != 0) {
                if (i2 == -1) {
                    zg0.p(do3.h("Cannot create fragment ", fragment, " for a container view with no id"));
                    return;
                }
                viewGroup = (ViewGroup) fragment.mFragmentManager.x.b(i2);
                if (viewGroup == null) {
                    if (!fragment.mRestored) {
                        try {
                            resourceName = fragment.getResources().getResourceName(fragment.mContainerId);
                        } catch (Resources.NotFoundException unused) {
                            resourceName = "unknown";
                        }
                        throw new IllegalArgumentException("No view found for id 0x" + Integer.toHexString(fragment.mContainerId) + " (" + resourceName + ") for fragment " + fragment);
                    }
                } else if (!(viewGroup instanceof FragmentContainerView)) {
                    u14.l(fragment, viewGroup);
                }
            }
        }
        fragment.mContainer = viewGroup;
        fragment.performCreateView(layoutInflaterPerformGetLayoutInflater, viewGroup, bundle2);
        if (fragment.mView != null) {
            if (w.J(3)) {
                Objects.toString(fragment);
            }
            fragment.mView.setSaveFromParentEnabled(false);
            fragment.mView.setTag(R.id.fragment_container_view_tag, fragment);
            if (viewGroup != null) {
                a();
            }
            if (fragment.mHidden) {
                fragment.mView.setVisibility(8);
            }
            boolean zIsAttachedToWindow = fragment.mView.isAttachedToWindow();
            View view = fragment.mView;
            if (zIsAttachedToWindow) {
                WeakHashMap weakHashMap = d7b.a;
                p6b.c(view);
            } else {
                view.addOnAttachStateChangeListener(new r14(view));
            }
            fragment.performViewCreated();
            this.a.u(fragment, fragment.mView, bundle2, false);
            int visibility = fragment.mView.getVisibility();
            fragment.setPostOnViewCreatedAlpha(fragment.mView.getAlpha());
            if (fragment.mContainer != null && visibility == 0) {
                View viewFindFocus = fragment.mView.findFocus();
                if (viewFindFocus != null) {
                    fragment.setFocusedView(viewFindFocus);
                    if (w.J(2)) {
                        viewFindFocus.toString();
                        Objects.toString(fragment);
                    }
                }
                fragment.mView.setAlpha(0.0f);
            }
        }
        fragment.mState = 2;
    }

    public final void e() {
        Fragment fragmentB;
        boolean zJ = w.J(3);
        Fragment fragment = this.c;
        if (zJ) {
            Objects.toString(fragment);
        }
        boolean zIsChangingConfigurations = true;
        int i2 = 0;
        boolean z = fragment.mRemoving && !fragment.isInBackStack();
        z zVar = this.b;
        if (z && !fragment.mBeingSaved) {
            zVar.i(null, fragment.mWho);
        }
        if (!z) {
            x xVar = zVar.d;
            if (!((xVar.b.containsKey(fragment.mWho) && xVar.e) ? xVar.f : true)) {
                String str = fragment.mTargetWho;
                if (str != null && (fragmentB = zVar.b(str)) != null && fragmentB.mRetainInstance) {
                    fragment.mTarget = fragmentB;
                }
                fragment.mState = 0;
                return;
            }
        }
        f04 f04Var = fragment.mHost;
        if (f04Var instanceof fbb) {
            zIsChangingConfigurations = zVar.d.f;
        } else {
            FragmentActivity fragmentActivity = f04Var.b;
            if (fragmentActivity != null) {
                zIsChangingConfigurations = true ^ fragmentActivity.isChangingConfigurations();
            }
        }
        if ((z && !fragment.mBeingSaved) || zIsChangingConfigurations) {
            x xVar2 = zVar.d;
            xVar2.getClass();
            if (w.J(3)) {
                Objects.toString(fragment);
            }
            xVar2.f(fragment.mWho, false);
        }
        fragment.performDestroy();
        this.a.k(fragment, false);
        ArrayList arrayListD = zVar.d();
        int size = arrayListD.size();
        while (i2 < size) {
            Object obj = arrayListD.get(i2);
            i2++;
            y yVar = (y) obj;
            if (yVar != null) {
                Fragment fragment2 = yVar.c;
                if (fragment.mWho.equals(fragment2.mTargetWho)) {
                    fragment2.mTarget = fragment;
                    fragment2.mTargetWho = null;
                }
            }
        }
        String str2 = fragment.mTargetWho;
        if (str2 != null) {
            fragment.mTarget = zVar.b(str2);
        }
        zVar.h(this);
    }

    public final void f() {
        View view;
        boolean zJ = w.J(3);
        Fragment fragment = this.c;
        if (zJ) {
            Objects.toString(fragment);
        }
        ViewGroup viewGroup = fragment.mContainer;
        if (viewGroup != null && (view = fragment.mView) != null) {
            viewGroup.removeView(view);
        }
        fragment.performDestroyView();
        this.a.v(fragment, false);
        fragment.mContainer = null;
        fragment.mView = null;
        fragment.mViewLifecycleOwner = null;
        fragment.mViewLifecycleOwnerLiveData.setValue(null);
        fragment.mInLayout = false;
    }

    public final void g() {
        boolean zJ = w.J(3);
        Fragment fragment = this.c;
        if (zJ) {
            Objects.toString(fragment);
        }
        fragment.performDetach();
        this.a.l(fragment, false);
        fragment.mState = -1;
        fragment.mHost = null;
        fragment.mParentFragment = null;
        fragment.mFragmentManager = null;
        if (!fragment.mRemoving || fragment.isInBackStack()) {
            x xVar = this.b.d;
            if (!((xVar.b.containsKey(fragment.mWho) && xVar.e) ? xVar.f : true)) {
                return;
            }
        }
        if (w.J(3)) {
            Objects.toString(fragment);
        }
        fragment.initState();
    }

    public final void h() {
        Fragment fragment = this.c;
        if (fragment.mFromLayout && fragment.mInLayout && !fragment.mPerformedCreateView) {
            if (w.J(3)) {
                Objects.toString(fragment);
            }
            Bundle bundle = fragment.mSavedFragmentState;
            Bundle bundle2 = bundle != null ? bundle.getBundle("savedInstanceState") : null;
            fragment.performCreateView(fragment.performGetLayoutInflater(bundle2), null, bundle2);
            View view = fragment.mView;
            if (view != null) {
                view.setSaveFromParentEnabled(false);
                fragment.mView.setTag(R.id.fragment_container_view_tag, fragment);
                if (fragment.mHidden) {
                    fragment.mView.setVisibility(8);
                }
                fragment.performViewCreated();
                this.a.u(fragment, fragment.mView, bundle2, false);
                fragment.mState = 2;
            }
        }
    }

    public final void i() {
        int i2;
        z zVar;
        ViewGroup viewGroup;
        ViewGroup viewGroup2;
        ViewGroup viewGroup3;
        boolean z = this.d;
        Fragment fragment = this.c;
        if (z) {
            if (w.J(2)) {
                Objects.toString(fragment);
                return;
            }
            return;
        }
        try {
            this.d = true;
            boolean z2 = false;
            while (true) {
                int iC = c();
                i2 = fragment.mState;
                zVar = this.b;
                if (iC == i2) {
                    break;
                }
                py5 py5Var = this.a;
                if (iC > i2) {
                    switch (i2 + 1) {
                        case 0:
                            b();
                            break;
                        case 1:
                            if (w.J(3)) {
                                Objects.toString(fragment);
                            }
                            Bundle bundle = fragment.mSavedFragmentState;
                            Bundle bundle2 = bundle != null ? bundle.getBundle("savedInstanceState") : null;
                            if (!fragment.mIsCreated) {
                                py5Var.o(fragment, false);
                                fragment.performCreate(bundle2);
                                py5Var.j(fragment, false);
                            } else {
                                fragment.mState = 1;
                                fragment.restoreChildFragmentState();
                            }
                            break;
                        case 2:
                            h();
                            d();
                            break;
                        case 3:
                            if (w.J(3)) {
                                Objects.toString(fragment);
                            }
                            Bundle bundle3 = fragment.mSavedFragmentState;
                            fragment.performActivityCreated(bundle3 != null ? bundle3.getBundle("savedInstanceState") : null);
                            py5Var.g(fragment, false);
                            break;
                        case 4:
                            if (fragment.mView != null && (viewGroup3 = fragment.mContainer) != null) {
                                h hVarJ = h.j(viewGroup3, fragment.getParentFragmentManager());
                                SpecialEffectsController$Operation$State specialEffectsController$Operation$StateFrom = SpecialEffectsController$Operation$State.from(fragment.mView.getVisibility());
                                specialEffectsController$Operation$StateFrom.getClass();
                                if (w.J(2)) {
                                    Objects.toString(fragment);
                                }
                                hVarJ.d(specialEffectsController$Operation$StateFrom, SpecialEffectsController$Operation$LifecycleImpact.ADDING, this);
                            }
                            fragment.mState = 4;
                            break;
                        case 5:
                            if (w.J(3)) {
                                Objects.toString(fragment);
                            }
                            fragment.performStart();
                            py5Var.s(fragment, false);
                            break;
                        case 6:
                            fragment.mState = 6;
                            break;
                        case 7:
                            k();
                            break;
                    }
                } else {
                    switch (i2 - 1) {
                        case -1:
                            g();
                            break;
                        case 0:
                            if (fragment.mBeingSaved) {
                                if (((Bundle) zVar.c.get(fragment.mWho)) == null) {
                                    zVar.i(l(), fragment.mWho);
                                }
                            }
                            e();
                            break;
                        case 1:
                            f();
                            fragment.mState = 1;
                            break;
                        case 2:
                            fragment.mInLayout = false;
                            fragment.mState = 2;
                            break;
                        case 3:
                            if (w.J(3)) {
                                Objects.toString(fragment);
                            }
                            if (fragment.mBeingSaved) {
                                zVar.i(l(), fragment.mWho);
                            } else if (fragment.mView != null && fragment.mSavedViewState == null) {
                                m();
                            }
                            if (fragment.mView != null && (viewGroup2 = fragment.mContainer) != null) {
                                h hVarJ2 = h.j(viewGroup2, fragment.getParentFragmentManager());
                                if (w.J(2)) {
                                    Objects.toString(fragment);
                                }
                                hVarJ2.d(SpecialEffectsController$Operation$State.REMOVED, SpecialEffectsController$Operation$LifecycleImpact.REMOVING, this);
                            }
                            fragment.mState = 3;
                            break;
                        case 4:
                            if (w.J(3)) {
                                Objects.toString(fragment);
                            }
                            fragment.performStop();
                            py5Var.t(fragment, false);
                            break;
                        case 5:
                            fragment.mState = 5;
                            break;
                        case 6:
                            if (w.J(3)) {
                                Objects.toString(fragment);
                            }
                            fragment.performPause();
                            py5Var.m(fragment, false);
                            break;
                    }
                }
                z2 = true;
            }
            if (!z2 && i2 == -1 && fragment.mRemoving && !fragment.isInBackStack() && !fragment.mBeingSaved) {
                if (w.J(3)) {
                    Objects.toString(fragment);
                }
                x xVar = zVar.d;
                xVar.getClass();
                if (w.J(3)) {
                    Objects.toString(fragment);
                }
                xVar.f(fragment.mWho, true);
                zVar.h(this);
                if (w.J(3)) {
                    Objects.toString(fragment);
                }
                fragment.initState();
            }
            if (fragment.mHiddenChanged) {
                if (fragment.mView != null && (viewGroup = fragment.mContainer) != null) {
                    h hVarJ3 = h.j(viewGroup, fragment.getParentFragmentManager());
                    if (fragment.mHidden) {
                        if (w.J(2)) {
                            Objects.toString(fragment);
                        }
                        hVarJ3.d(SpecialEffectsController$Operation$State.GONE, SpecialEffectsController$Operation$LifecycleImpact.NONE, this);
                    } else {
                        if (w.J(2)) {
                            Objects.toString(fragment);
                        }
                        hVarJ3.d(SpecialEffectsController$Operation$State.VISIBLE, SpecialEffectsController$Operation$LifecycleImpact.NONE, this);
                    }
                }
                w wVar = fragment.mFragmentManager;
                if (wVar != null && fragment.mAdded && w.K(fragment)) {
                    wVar.G = true;
                }
                fragment.mHiddenChanged = false;
                fragment.onHiddenChanged(fragment.mHidden);
                fragment.mChildFragmentManager.o();
            }
        } finally {
            this.d = false;
        }
    }

    public final void j(ClassLoader classLoader) {
        Fragment fragment = this.c;
        Bundle bundle = fragment.mSavedFragmentState;
        if (bundle == null) {
            return;
        }
        bundle.setClassLoader(classLoader);
        if (fragment.mSavedFragmentState.getBundle("savedInstanceState") == null) {
            fragment.mSavedFragmentState.putBundle("savedInstanceState", new Bundle());
        }
        try {
            fragment.mSavedViewState = fragment.mSavedFragmentState.getSparseParcelableArray("viewState");
            fragment.mSavedViewRegistryState = fragment.mSavedFragmentState.getBundle("viewRegistryState");
            FragmentState fragmentState = (FragmentState) fragment.mSavedFragmentState.getParcelable("state");
            if (fragmentState != null) {
                fragment.mTargetWho = fragmentState.l;
                fragment.mTargetRequestCode = fragmentState.m;
                Boolean bool = fragment.mSavedUserVisibleHint;
                if (bool != null) {
                    fragment.mUserVisibleHint = bool.booleanValue();
                    fragment.mSavedUserVisibleHint = null;
                } else {
                    fragment.mUserVisibleHint = fragmentState.n;
                }
            }
            if (fragment.mUserVisibleHint) {
                return;
            }
            fragment.mDeferStart = true;
        } catch (BadParcelableException e) {
            throw new IllegalStateException("Failed to restore view hierarchy state for fragment " + fragment, e);
        }
    }

    /* JADX WARN: Code duplicated, block: B:16:0x002b  */
    public final void k() {
        boolean zJ = w.J(3);
        Fragment fragment = this.c;
        if (zJ) {
            Objects.toString(fragment);
        }
        View focusedView = fragment.getFocusedView();
        if (focusedView != null) {
            if (focusedView == fragment.mView) {
                focusedView.requestFocus();
                if (w.J(2)) {
                    focusedView.toString();
                    Objects.toString(fragment);
                    Objects.toString(fragment.mView.findFocus());
                }
            } else {
                ViewParent parent = focusedView.getParent();
                while (true) {
                    if (parent != null) {
                        if (parent == fragment.mView) {
                            break;
                        } else {
                            parent = parent.getParent();
                        }
                    }
                }
                focusedView.requestFocus();
                if (w.J(2)) {
                    focusedView.toString();
                    Objects.toString(fragment);
                    Objects.toString(fragment.mView.findFocus());
                }
            }
        }
        fragment.setFocusedView(null);
        fragment.performResume();
        this.a.q(fragment, false);
        this.b.i(null, fragment.mWho);
        fragment.mSavedFragmentState = null;
        fragment.mSavedViewState = null;
        fragment.mSavedViewRegistryState = null;
    }

    public final Bundle l() {
        Bundle bundle;
        Bundle bundle2 = new Bundle();
        Fragment fragment = this.c;
        if (fragment.mState == -1 && (bundle = fragment.mSavedFragmentState) != null) {
            bundle2.putAll(bundle);
        }
        bundle2.putParcelable("state", new FragmentState(fragment));
        if (fragment.mState > -1) {
            Bundle bundle3 = new Bundle();
            fragment.performSaveInstanceState(bundle3);
            if (!bundle3.isEmpty()) {
                bundle2.putBundle("savedInstanceState", bundle3);
            }
            this.a.r(fragment, bundle3, false);
            Bundle bundle4 = new Bundle();
            fragment.mSavedStateRegistryController.b(bundle4);
            if (!bundle4.isEmpty()) {
                bundle2.putBundle("registryState", bundle4);
            }
            Bundle bundleY = fragment.mChildFragmentManager.Y();
            if (!bundleY.isEmpty()) {
                bundle2.putBundle("childFragmentManager", bundleY);
            }
            if (fragment.mView != null) {
                m();
            }
            SparseArray<Parcelable> sparseArray = fragment.mSavedViewState;
            if (sparseArray != null) {
                bundle2.putSparseParcelableArray("viewState", sparseArray);
            }
            Bundle bundle5 = fragment.mSavedViewRegistryState;
            if (bundle5 != null) {
                bundle2.putBundle("viewRegistryState", bundle5);
            }
        }
        Bundle bundle6 = fragment.mArguments;
        if (bundle6 != null) {
            bundle2.putBundle(TJAdUnitConstants.String.ARGUMENTS, bundle6);
        }
        return bundle2;
    }

    public final void m() {
        Fragment fragment = this.c;
        if (fragment.mView == null) {
            return;
        }
        if (w.J(2)) {
            Objects.toString(fragment);
            Objects.toString(fragment.mView);
        }
        SparseArray<Parcelable> sparseArray = new SparseArray<>();
        fragment.mView.saveHierarchyState(sparseArray);
        if (sparseArray.size() > 0) {
            fragment.mSavedViewState = sparseArray;
        }
        Bundle bundle = new Bundle();
        fragment.mViewLifecycleOwner.f.b(bundle);
        if (bundle.isEmpty()) {
            return;
        }
        fragment.mSavedViewRegistryState = bundle;
    }

    public y(py5 py5Var, z zVar, Fragment fragment) {
        this.a = py5Var;
        this.b = zVar;
        this.c = fragment;
    }

    public y(py5 py5Var, z zVar, Fragment fragment, Bundle bundle) {
        this.a = py5Var;
        this.b = zVar;
        this.c = fragment;
        fragment.mSavedViewState = null;
        fragment.mSavedViewRegistryState = null;
        fragment.mBackStackNesting = 0;
        fragment.mInLayout = false;
        fragment.mAdded = false;
        Fragment fragment2 = fragment.mTarget;
        fragment.mTargetWho = fragment2 != null ? fragment2.mWho : null;
        fragment.mTarget = null;
        fragment.mSavedFragmentState = bundle;
        fragment.mArguments = bundle.getBundle(TJAdUnitConstants.String.ARGUMENTS);
    }
}
