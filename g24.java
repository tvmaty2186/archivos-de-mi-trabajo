package defpackage;

import android.view.View;
import androidx.transition.Transition;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class g24 implements mja {
    public final /* synthetic */ View a;
    public final /* synthetic */ ArrayList b;

    public g24(View view, ArrayList arrayList) {
        this.a = view;
        this.b = arrayList;
    }

    @Override // defpackage.mja
    public final void e(Transition transition) {
        transition.A(this);
        transition.a(this);
    }

    @Override // defpackage.mja
    public final void f(Transition transition) {
        transition.A(this);
        this.a.setVisibility(8);
        ArrayList arrayList = this.b;
        int size = arrayList.size();
        for (int i2 = 0; i2 < size; i2++) {
            ((View) arrayList.get(i2)).setVisibility(0);
        }
    }

    @Override // defpackage.mja
    public final void a() {
    }

    @Override // defpackage.mja
    public final void c() {
    }

    @Override // defpackage.mja
    public final void g(Transition transition) {
    }
}
