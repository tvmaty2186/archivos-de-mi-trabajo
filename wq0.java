package defpackage;

import com.google.android.material.bottomappbar.BottomAppBar;
import com.google.android.material.floatingactionbutton.FloatingActionButton;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class wq0 extends lb0 {
    public final /* synthetic */ int f;
    public final /* synthetic */ BottomAppBar g;

    public wq0(BottomAppBar bottomAppBar, int i2) {
        this.g = bottomAppBar;
        this.f = i2;
    }

    @Override // defpackage.lb0
    public final void O(FloatingActionButton floatingActionButton) {
        int i2 = BottomAppBar.u0;
        floatingActionButton.setTranslationX(this.g.E(this.f));
        floatingActionButton.l(new vq0(), true);
    }
}
