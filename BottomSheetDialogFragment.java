package com.google.android.material.bottomsheet;

import android.app.Dialog;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatDialogFragment;
import defpackage.aj0;
import defpackage.hr0;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public class BottomSheetDialogFragment extends AppCompatDialogFragment {
    public boolean a;

    @Override // androidx.fragment.app.DialogFragment
    public void dismiss() {
        if (k(false)) {
            return;
        }
        super.dismiss();
    }

    @Override // androidx.fragment.app.DialogFragment
    public void dismissAllowingStateLoss() {
        if (k(true)) {
            return;
        }
        super.dismissAllowingStateLoss();
    }

    public final void j() {
        if (this.a) {
            super.dismissAllowingStateLoss();
        } else {
            super.dismiss();
        }
    }

    public final boolean k(boolean z) {
        Dialog dialog = getDialog();
        if (!(dialog instanceof hr0)) {
            return false;
        }
        hr0 hr0Var = (hr0) dialog;
        BottomSheetBehavior bottomSheetBehaviorJ = hr0Var.j();
        if (!bottomSheetBehaviorJ.I || !hr0Var.j) {
            return false;
        }
        this.a = z;
        if (bottomSheetBehaviorJ.L == 5) {
            j();
            return true;
        }
        if (getDialog() instanceof hr0) {
            hr0 hr0Var2 = (hr0) getDialog();
            BottomSheetBehavior bottomSheetBehavior = hr0Var2.f;
            bottomSheetBehavior.X.remove(hr0Var2.q);
        }
        bottomSheetBehaviorJ.w(new aj0(this, 2));
        bottomSheetBehaviorJ.N(5);
        return true;
    }

    @Override // androidx.appcompat.app.AppCompatDialogFragment, androidx.fragment.app.DialogFragment
    public Dialog onCreateDialog(Bundle bundle) {
        return new hr0(getContext(), getTheme());
    }
}
