package defpackage;

import android.view.View;
import androidx.fragment.app.DialogFragment;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class hk2 extends gz3 {
    public final /* synthetic */ gz3 a;
    public final /* synthetic */ DialogFragment b;

    public hk2(DialogFragment dialogFragment, gz3 gz3Var) {
        this.b = dialogFragment;
        this.a = gz3Var;
    }

    @Override // defpackage.gz3
    public final View b(int i2) {
        gz3 gz3Var = this.a;
        return gz3Var.c() ? gz3Var.b(i2) : this.b.onFindViewById(i2);
    }

    @Override // defpackage.gz3
    public final boolean c() {
        return this.a.c() || this.b.onHasView();
    }
}
