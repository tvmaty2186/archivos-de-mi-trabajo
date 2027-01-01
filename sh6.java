package defpackage;

import android.content.Context;
import android.view.ActionProvider;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class sh6 extends y5 implements ActionProvider.VisibilityListener {
    public ph6 c;
    public final ActionProvider d;

    public sh6(vh6 vh6Var, Context context, ActionProvider actionProvider) {
        super(context);
        this.d = actionProvider;
    }

    @Override // android.view.ActionProvider.VisibilityListener
    public final void onActionProviderVisibilityChanged(boolean z) {
        ph6 ph6Var = this.c;
        if (ph6Var != null) {
            hh6 hh6Var = ((qh6) ph6Var.b).n;
            hh6Var.f2937h = true;
            hh6Var.q(true);
        }
    }
}
