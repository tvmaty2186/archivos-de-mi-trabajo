package defpackage;

import android.view.View;
import androidx.appcompat.view.menu.ActionMenuItemView;
import androidx.appcompat.widget.ActivityChooserView;
import androidx.appcompat.widget.b;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class o5 extends by3 {
    public final /* synthetic */ int j;
    public final /* synthetic */ View k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o5(ActionMenuItemView actionMenuItemView) {
        super(actionMenuItemView);
        this.j = 0;
        this.k = actionMenuItemView;
    }

    @Override // defpackage.by3
    public final nk9 b() {
        q5 q5Var;
        int i2 = this.j;
        View view = this.k;
        switch (i2) {
            case 0:
                p5 p5Var = ((ActionMenuItemView) view).m;
                if (p5Var == null || (q5Var = ((r5) p5Var).a.u) == null) {
                    return null;
                }
                return q5Var.a();
            case 1:
                q5 q5Var2 = ((t5) view).a.t;
                if (q5Var2 == null) {
                    return null;
                }
                return q5Var2.a();
            default:
                return ((ActivityChooserView) view).getListPopupWindow();
        }
    }

    @Override // defpackage.by3
    public final boolean c() {
        nk9 nk9VarB;
        int i2 = this.j;
        View view = this.k;
        switch (i2) {
            case 0:
                ActionMenuItemView actionMenuItemView = (ActionMenuItemView) view;
                gh6 gh6Var = actionMenuItemView.k;
                return gh6Var != null && gh6Var.b(actionMenuItemView.f81h) && (nk9VarB = b()) != null && nk9VarB.a();
            case 1:
                ((t5) view).a.n();
                return true;
            default:
                ActivityChooserView activityChooserView = (ActivityChooserView) view;
                if (activityChooserView.b() || !activityChooserView.k) {
                    return true;
                }
                activityChooserView.a.getClass();
                j2b.h("No data model. Did you call #setDataModel?");
                return false;
        }
    }

    @Override // defpackage.by3
    public boolean d() {
        int i2 = this.j;
        View view = this.k;
        switch (i2) {
            case 1:
                b bVar = ((t5) view).a;
                if (bVar.v != null) {
                    return false;
                }
                bVar.h();
                return true;
            case 2:
                ((ActivityChooserView) view).a();
                return true;
            default:
                return super.d();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ o5(View view, View view2, int i2) {
        super(view2);
        this.j = i2;
        this.k = view;
    }
}
