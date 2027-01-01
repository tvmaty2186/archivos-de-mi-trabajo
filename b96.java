package defpackage;

import android.view.View;
import com.google.android.material.datepicker.MaterialDatePicker;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class b96 implements View.OnClickListener {
    public final /* synthetic */ int a;
    public final /* synthetic */ MaterialDatePicker b;

    public /* synthetic */ b96(MaterialDatePicker materialDatePicker, int i2) {
        this.a = i2;
        this.b = materialDatePicker;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i2 = this.a;
        MaterialDatePicker materialDatePicker = this.b;
        switch (i2) {
            case 0:
                Iterator it = materialDatePicker.a.iterator();
                if (!it.hasNext()) {
                    materialDatePicker.dismiss();
                    return;
                } else if (it.next() != null) {
                    j2b.c();
                    return;
                } else {
                    materialDatePicker.j().getSelection();
                    throw null;
                }
            default:
                Iterator it2 = materialDatePicker.b.iterator();
                while (it2.hasNext()) {
                    ((View.OnClickListener) it2.next()).onClick(view);
                }
                materialDatePicker.dismiss();
                return;
        }
    }
}
