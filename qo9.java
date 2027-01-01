package defpackage;

import android.app.Dialog;
import android.view.View;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.w;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public final class qo9 extends o04 {
    @Override // defpackage.o04
    public final void c(w wVar, Fragment fragment) {
        Dialog dialog;
        if (!(fragment instanceof DialogFragment) || (dialog = ((DialogFragment) fragment).getDialog()) == null) {
            return;
        }
        ro9.c(dialog);
    }

    @Override // defpackage.o04
    public final void d(w wVar, Fragment fragment, View view) {
        Dialog dialog;
        if (!(fragment instanceof DialogFragment) || (dialog = ((DialogFragment) fragment).getDialog()) == null) {
            return;
        }
        ro9.c(dialog);
    }
}
