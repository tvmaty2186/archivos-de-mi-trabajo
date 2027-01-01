package com.google.android.material.navigation;

import android.content.Context;
import android.os.Parcelable;
import android.util.SparseArray;
import android.view.MenuItem;
import androidx.transition.AutoTransition;
import com.google.android.material.badge.BadgeState$State;
import com.google.android.material.internal.ParcelableSparseArray;
import defpackage.ci6;
import defpackage.hh6;
import defpackage.k0a;
import defpackage.qh6;
import defpackage.rja;
import defpackage.xb0;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class b implements ci6 {
    public NavigationBarMenuView a;
    public boolean b;
    public int c;

    @Override // defpackage.ci6
    public final Parcelable d() {
        NavigationBarPresenter$SavedState navigationBarPresenter$SavedState = new NavigationBarPresenter$SavedState();
        navigationBarPresenter$SavedState.a = this.a.getSelectedItemId();
        SparseArray<xb0> badgeDrawables = this.a.getBadgeDrawables();
        ParcelableSparseArray parcelableSparseArray = new ParcelableSparseArray();
        for (int i2 = 0; i2 < badgeDrawables.size(); i2++) {
            int iKeyAt = badgeDrawables.keyAt(i2);
            xb0 xb0VarValueAt = badgeDrawables.valueAt(i2);
            parcelableSparseArray.put(iKeyAt, xb0VarValueAt != null ? xb0VarValueAt.e.a : null);
        }
        navigationBarPresenter$SavedState.b = parcelableSparseArray;
        return navigationBarPresenter$SavedState;
    }

    @Override // defpackage.ci6
    public final void e(boolean z) {
        AutoTransition autoTransition;
        if (this.b) {
            return;
        }
        NavigationBarMenuView navigationBarMenuView = this.a;
        if (z) {
            navigationBarMenuView.b();
            return;
        }
        hh6 hh6Var = navigationBarMenuView.E;
        if (hh6Var == null || navigationBarMenuView.f == null) {
            return;
        }
        int size = hh6Var.f.size();
        if (size != navigationBarMenuView.f.length) {
            navigationBarMenuView.b();
            return;
        }
        int i2 = navigationBarMenuView.g;
        for (int i3 = 0; i3 < size; i3++) {
            MenuItem item = navigationBarMenuView.E.getItem(i3);
            if (item.isChecked()) {
                navigationBarMenuView.g = item.getItemId();
                navigationBarMenuView.f1042h = i3;
            }
        }
        if (i2 != navigationBarMenuView.g && (autoTransition = navigationBarMenuView.a) != null) {
            rja.a(navigationBarMenuView, autoTransition);
        }
        boolean zF = NavigationBarMenuView.f(navigationBarMenuView.e, navigationBarMenuView.E.m().size());
        for (int i4 = 0; i4 < size; i4++) {
            navigationBarMenuView.D.b = true;
            navigationBarMenuView.f[i4].setLabelVisibilityMode(navigationBarMenuView.e);
            navigationBarMenuView.f[i4].setShifting(zF);
            navigationBarMenuView.f[i4].c((qh6) navigationBarMenuView.E.getItem(i4));
            navigationBarMenuView.D.b = false;
        }
    }

    @Override // defpackage.ci6
    public final boolean f() {
        return false;
    }

    @Override // defpackage.ci6
    public final boolean g(qh6 qh6Var) {
        return false;
    }

    @Override // defpackage.ci6
    public final int getId() {
        return this.c;
    }

    @Override // defpackage.ci6
    public final boolean i(k0a k0aVar) {
        return false;
    }

    @Override // defpackage.ci6
    public final boolean j(qh6 qh6Var) {
        return false;
    }

    @Override // defpackage.ci6
    public final void k(Parcelable parcelable) {
        if (parcelable instanceof NavigationBarPresenter$SavedState) {
            NavigationBarMenuView navigationBarMenuView = this.a;
            NavigationBarPresenter$SavedState navigationBarPresenter$SavedState = (NavigationBarPresenter$SavedState) parcelable;
            int i2 = navigationBarPresenter$SavedState.a;
            int size = navigationBarMenuView.E.f.size();
            for (int i3 = 0; i3 < size; i3++) {
                MenuItem item = navigationBarMenuView.E.getItem(i3);
                if (i2 == item.getItemId()) {
                    navigationBarMenuView.g = i2;
                    navigationBarMenuView.f1042h = i3;
                    item.setChecked(true);
                    break;
                }
            }
            Context context = this.a.getContext();
            ParcelableSparseArray parcelableSparseArray = navigationBarPresenter$SavedState.b;
            SparseArray sparseArray = new SparseArray(parcelableSparseArray.size());
            for (int i4 = 0; i4 < parcelableSparseArray.size(); i4++) {
                int iKeyAt = parcelableSparseArray.keyAt(i4);
                BadgeState$State badgeState$State = (BadgeState$State) parcelableSparseArray.valueAt(i4);
                sparseArray.put(iKeyAt, badgeState$State != null ? new xb0(context, badgeState$State) : null);
            }
            NavigationBarMenuView navigationBarMenuView2 = this.a;
            SparseArray sparseArray2 = navigationBarMenuView2.s;
            for (int i5 = 0; i5 < sparseArray.size(); i5++) {
                int iKeyAt2 = sparseArray.keyAt(i5);
                if (sparseArray2.indexOfKey(iKeyAt2) < 0) {
                    sparseArray2.append(iKeyAt2, (xb0) sparseArray.get(iKeyAt2));
                }
            }
            NavigationBarItemView[] navigationBarItemViewArr = navigationBarMenuView2.f;
            if (navigationBarItemViewArr != null) {
                for (NavigationBarItemView navigationBarItemView : navigationBarItemViewArr) {
                    xb0 xb0Var = (xb0) sparseArray2.get(navigationBarItemView.getId());
                    if (xb0Var != null) {
                        navigationBarItemView.setBadge(xb0Var);
                    }
                }
            }
        }
    }

    @Override // defpackage.ci6
    public final void l(Context context, hh6 hh6Var) {
        this.a.E = hh6Var;
    }

    @Override // defpackage.ci6
    public final void b(hh6 hh6Var, boolean z) {
    }
}
