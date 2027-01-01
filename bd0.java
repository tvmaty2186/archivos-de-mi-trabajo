package defpackage;

import android.app.Dialog;
import android.view.View;
import android.widget.FrameLayout;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.w;
import com.newleaf.app.android.victor.base.mvvm.BaseVMDialogFragment;
import com.newleaf.app.android.victor.dialog.BaseBottomDialog;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class bd0 implements jc7 {
    public final /* synthetic */ int a;
    public final /* synthetic */ DialogFragment b;

    public /* synthetic */ bd0(DialogFragment dialogFragment, int i2) {
        this.a = i2;
        this.b = dialogFragment;
    }

    @Override // defpackage.jc7
    public final void onChanged(Object obj) {
        int i2 = this.a;
        DialogFragment dialogFragment = this.b;
        switch (i2) {
            case 0:
                BaseBottomDialog baseBottomDialog = (BaseBottomDialog) dialogFragment;
                if (((ds5) obj) != null && baseBottomDialog.getShowsDialog()) {
                    View viewRequireView = baseBottomDialog.requireView();
                    viewRequireView.getClass();
                    if (viewRequireView.getParent() != null) {
                        j2b.h("DialogFragment can not be attached to a container view");
                    } else if (baseBottomDialog.getDialog() != null) {
                        FrameLayout.LayoutParams layoutParams = (z69.m(baseBottomDialog.getActivity()) && baseBottomDialog.e) ? new FrameLayout.LayoutParams(z69.a(375.0f), -2) : new FrameLayout.LayoutParams(-1, -2);
                        layoutParams.gravity = 81;
                        Dialog dialog = baseBottomDialog.getDialog();
                        if (dialog != null) {
                            dialog.setContentView(viewRequireView, layoutParams);
                        }
                    }
                    break;
                }
                break;
            case 1:
                BaseVMDialogFragment baseVMDialogFragment = (BaseVMDialogFragment) dialogFragment;
                if (((ds5) obj) != null && baseVMDialogFragment.getShowsDialog()) {
                    View viewRequireView2 = baseVMDialogFragment.requireView();
                    viewRequireView2.getClass();
                    if (viewRequireView2.getParent() != null) {
                        j2b.h("DialogFragment can not be attached to a container view");
                    } else if (baseVMDialogFragment.getDialog() != null) {
                        FrameLayout.LayoutParams layoutParams2 = (z69.c && baseVMDialogFragment.x()) ? new FrameLayout.LayoutParams(z69.a(375.0f), baseVMDialogFragment.n()) : new FrameLayout.LayoutParams(-1, baseVMDialogFragment.n());
                        layoutParams2.gravity = baseVMDialogFragment.m();
                        Dialog dialog2 = baseVMDialogFragment.getDialog();
                        if (dialog2 != null) {
                            dialog2.setContentView(viewRequireView2, layoutParams2);
                        }
                    }
                    break;
                }
                break;
            default:
                if (((ds5) obj) != null && dialogFragment.mShowsDialog) {
                    View viewRequireView3 = dialogFragment.requireView();
                    if (viewRequireView3.getParent() != null) {
                        j2b.h("DialogFragment can not be attached to a container view");
                    } else if (dialogFragment.mDialog != null) {
                        if (w.J(3)) {
                            Objects.toString(dialogFragment.mDialog);
                        }
                        dialogFragment.mDialog.setContentView(viewRequireView3);
                    }
                    break;
                }
                break;
        }
    }
}
