package defpackage;

import androidx.fragment.app.Fragment;
import com.google.android.material.datepicker.MaterialDatePicker;
import com.google.android.material.datepicker.MaterialTextInputPicker;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class c96 extends xe7 {
    public final /* synthetic */ int a;
    public final /* synthetic */ Fragment b;

    public /* synthetic */ c96(Fragment fragment, int i2) {
        this.a = i2;
        this.b = fragment;
    }

    @Override // defpackage.xe7
    public final void a() {
        int i2 = this.a;
        Fragment fragment = this.b;
        switch (i2) {
            case 0:
                ((MaterialDatePicker) fragment).A.setEnabled(false);
                break;
            default:
                Iterator it = ((MaterialTextInputPicker) fragment).a.iterator();
                while (it.hasNext()) {
                    ((xe7) it.next()).a();
                }
                break;
        }
    }

    @Override // defpackage.xe7
    public final void b(Object obj) {
        int i2 = this.a;
        Fragment fragment = this.b;
        switch (i2) {
            case 0:
                MaterialDatePicker materialDatePicker = (MaterialDatePicker) fragment;
                String selectionDisplayString = materialDatePicker.j().getSelectionDisplayString(materialDatePicker.getContext());
                materialDatePicker.x.setContentDescription(materialDatePicker.j().getSelectionContentDescription(materialDatePicker.requireContext()));
                materialDatePicker.x.setText(selectionDisplayString);
                materialDatePicker.A.setEnabled(materialDatePicker.j().isSelectionComplete());
                break;
            default:
                Iterator it = ((MaterialTextInputPicker) fragment).a.iterator();
                while (it.hasNext()) {
                    ((xe7) it.next()).b(obj);
                }
                break;
        }
    }
}
