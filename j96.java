package defpackage;

import android.view.View;
import com.google.android.material.timepicker.MaterialTimePicker;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class j96 implements View.OnClickListener {
    public final /* synthetic */ int a;
    public final /* synthetic */ MaterialTimePicker b;

    public /* synthetic */ j96(MaterialTimePicker materialTimePicker, int i2) {
        this.a = i2;
        this.b = materialTimePicker;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i2 = this.a;
        MaterialTimePicker materialTimePicker = this.b;
        switch (i2) {
            case 0:
                Iterator it = materialTimePicker.a.iterator();
                while (it.hasNext()) {
                    ((View.OnClickListener) it.next()).onClick(view);
                }
                materialTimePicker.dismiss();
                break;
            case 1:
                Iterator it2 = materialTimePicker.b.iterator();
                while (it2.hasNext()) {
                    ((View.OnClickListener) it2.next()).onClick(view);
                }
                materialTimePicker.dismiss();
                break;
            default:
                materialTimePicker.t = materialTimePicker.t == 0 ? 1 : 0;
                materialTimePicker.j(materialTimePicker.r);
                break;
        }
    }
}
