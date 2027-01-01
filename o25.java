package defpackage;

import android.animation.Animator;
import android.view.View;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.interackPlayer.view.InteractPlayerOptionsView;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class o25 implements op8 {
    public final /* synthetic */ InteractPlayerOptionsView a;
    public final /* synthetic */ ArrayList b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ boolean d;

    public o25(InteractPlayerOptionsView interactPlayerOptionsView, ArrayList arrayList, boolean z, boolean z2) {
        this.a = interactPlayerOptionsView;
        this.b = arrayList;
        this.c = z;
        this.d = z2;
    }

    @Override // defpackage.op8
    public final void b(View view) {
        view.getClass();
        Object tag = this.a.getTag(R.id.tag_view_interact_panel_animator);
        Animator animator = tag instanceof Animator ? (Animator) tag : null;
        if (animator == null || !animator.isRunning()) {
            return;
        }
        animator.cancel();
    }

    @Override // defpackage.op8
    public final void d(View view) {
        view.getClass();
        InteractPlayerOptionsView interactPlayerOptionsView = this.a;
        if (interactPlayerOptionsView.getMBinding().v.getChildCount() == this.b.size()) {
            interactPlayerOptionsView.getMBinding().v.removeOnChildAttachStateChangeListener(this);
            InteractPlayerOptionsView.v(interactPlayerOptionsView, this.c);
            if (this.d) {
                InteractPlayerOptionsView.w(interactPlayerOptionsView);
            }
        }
    }
}
