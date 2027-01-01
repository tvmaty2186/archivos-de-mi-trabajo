package defpackage;

import android.view.CollapsibleActionView;
import android.view.View;
import android.widget.FrameLayout;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class th6 extends FrameLayout implements oc1 {
    public final CollapsibleActionView a;

    /* JADX WARN: Multi-variable type inference failed */
    public th6(View view) {
        super(view.getContext());
        this.a = (CollapsibleActionView) view;
        addView(view);
    }

    @Override // defpackage.oc1
    public final void onActionViewCollapsed() {
        this.a.onActionViewCollapsed();
    }

    @Override // defpackage.oc1
    public final void onActionViewExpanded() {
        this.a.onActionViewExpanded();
    }
}
