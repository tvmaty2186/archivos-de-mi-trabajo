package defpackage;

import android.content.DialogInterface;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.newleaf.app.android.victor.base.mvvm.BottomSheetVMDialogFragment;
import com.newleaf.app.android.victor.dialog.BaseBottomDialog;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class zc0 implements DialogInterface.OnShowListener {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ zc0(Object obj, int i2) {
        this.a = i2;
        this.b = obj;
    }

    @Override // android.content.DialogInterface.OnShowListener
    public final void onShow(DialogInterface dialogInterface) {
        BottomSheetBehavior bottomSheetBehavior;
        View view;
        int i2 = this.a;
        Object obj = this.b;
        switch (i2) {
            case 0:
                BaseBottomDialog baseBottomDialog = (BaseBottomDialog) obj;
                Function0 function0 = baseBottomDialog.g;
                if (function0 != null) {
                    function0.invoke();
                }
                FragmentActivity activity = baseBottomDialog.getActivity();
                if ((activity == null || !u8b.n(activity) || !baseBottomDialog.f) && (bottomSheetBehavior = baseBottomDialog.b) != null) {
                    w7b w7bVar = baseBottomDialog.c;
                    Integer numValueOf = (w7bVar == null || (view = w7bVar.d) == null) ? null : Integer.valueOf(view.getHeight());
                    bottomSheetBehavior.M(numValueOf != null ? numValueOf.intValue() : 0);
                }
                break;
            case 1:
                BottomSheetVMDialogFragment bottomSheetVMDialogFragment = (BottomSheetVMDialogFragment) obj;
                BottomSheetBehavior bottomSheetBehavior2 = bottomSheetVMDialogFragment.d;
                if (bottomSheetBehavior2 != null) {
                    bottomSheetBehavior2.M(bottomSheetVMDialogFragment.q());
                }
                break;
            case 2:
                Function0 function1 = ((dn7) obj).k;
                if (function1 != null) {
                    function1.invoke();
                }
                break;
            default:
                ((Function0) obj).invoke();
                break;
        }
    }
}
