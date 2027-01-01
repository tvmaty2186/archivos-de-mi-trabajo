package defpackage;

import android.content.Context;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.datepicker.MaterialCalendar;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class w86 extends LinearLayoutManager {
    public final /* synthetic */ int a;
    public final /* synthetic */ MaterialCalendar b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w86(MaterialCalendar materialCalendar, Context context, int i2, int i3) {
        super(context, i2, false);
        this.b = materialCalendar;
        this.a = i3;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager
    public final void calculateExtraLayoutSpace(wp8 wp8Var, int[] iArr) {
        int i2 = this.a;
        MaterialCalendar materialCalendar = this.b;
        if (i2 == 0) {
            iArr[0] = materialCalendar.j.getWidth();
            iArr[1] = materialCalendar.j.getWidth();
        } else {
            iArr[0] = materialCalendar.j.getHeight();
            iArr[1] = materialCalendar.j.getHeight();
        }
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.v
    public final void smoothScrollToPosition(RecyclerView recyclerView, wp8 wp8Var, int i2) {
        lo9 lo9Var = new lo9(recyclerView.getContext());
        lo9Var.setTargetPosition(i2);
        startSmoothScroll(lo9Var);
    }
}
