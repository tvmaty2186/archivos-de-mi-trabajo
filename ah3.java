package defpackage;

import android.animation.Animator;
import com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton;
import com.newleaf.app.android.victor.R;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class ah3 extends nf0 {
    public boolean g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ ExtendedFloatingActionButton f68h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ah3(ExtendedFloatingActionButton extendedFloatingActionButton, h9c h9cVar) {
        super(extendedFloatingActionButton, h9cVar);
        this.f68h = extendedFloatingActionButton;
    }

    @Override // defpackage.nf0
    public final int c() {
        return R.animator.mtrl_extended_fab_hide_motion_spec;
    }

    @Override // defpackage.nf0
    public final void d() {
        super.d();
        this.g = true;
    }

    @Override // defpackage.nf0
    public final void e() {
        ((h9c) this.d).b = null;
        ExtendedFloatingActionButton extendedFloatingActionButton = this.f68h;
        extendedFloatingActionButton.t = 0;
        if (this.g) {
            return;
        }
        extendedFloatingActionButton.setVisibility(8);
    }

    @Override // defpackage.nf0
    public final void f(Animator animator) {
        h9c h9cVar = (h9c) this.d;
        Animator animator2 = (Animator) h9cVar.b;
        if (animator2 != null) {
            animator2.cancel();
        }
        h9cVar.b = animator;
        this.g = false;
        ExtendedFloatingActionButton extendedFloatingActionButton = this.f68h;
        extendedFloatingActionButton.setVisibility(0);
        extendedFloatingActionButton.t = 1;
    }

    @Override // defpackage.nf0
    public final void g() {
        this.f68h.setVisibility(8);
    }

    @Override // defpackage.nf0
    public final boolean h() {
        u31 u31Var = ExtendedFloatingActionButton.I;
        ExtendedFloatingActionButton extendedFloatingActionButton = this.f68h;
        int visibility = extendedFloatingActionButton.getVisibility();
        int i2 = extendedFloatingActionButton.t;
        if (visibility == 0) {
            if (i2 != 1) {
                return false;
            }
        } else if (i2 == 2) {
            return false;
        }
        return true;
    }
}
