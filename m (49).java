package com.google.android.material.timepicker;

import android.view.View;
import com.newleaf.app.android.victor.R;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class m implements View.OnClickListener {
    public final /* synthetic */ TimePickerView a;

    public m(TimePickerView timePickerView) {
        this.a = timePickerView;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        g gVar = this.a.y;
        if (gVar != null) {
            gVar.a(((Integer) view.getTag(R.id.selection_type)).intValue(), true);
        }
    }
}
