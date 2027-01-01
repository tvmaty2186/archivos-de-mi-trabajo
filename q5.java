package defpackage;

import android.content.Context;
import android.view.View;
import androidx.appcompat.widget.b;
import com.newleaf.app.android.victor.R;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class q5 extends yh6 {
    public final /* synthetic */ int l = 1;
    public final /* synthetic */ b m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q5(b bVar, Context context, k0a k0aVar, View view) {
        super(context, k0aVar, view, false, R.attr.actionOverflowMenuStyle, 0);
        this.m = bVar;
        if ((k0aVar.A.x & 32) != 32) {
            View view2 = bVar.j;
            this.e = view2 == null ? (View) bVar.f433h : view2;
        }
        oz6 oz6Var = bVar.x;
        this.f4632h = oz6Var;
        wh6 wh6Var = this.f4633i;
        if (wh6Var != null) {
            wh6Var.c(oz6Var);
        }
    }

    @Override // defpackage.yh6
    public final void c() {
        int i2 = this.l;
        b bVar = this.m;
        switch (i2) {
            case 0:
                bVar.u = null;
                bVar.y = 0;
                super.c();
                break;
            default:
                hh6 hh6Var = bVar.c;
                if (hh6Var != null) {
                    hh6Var.d(true);
                }
                bVar.t = null;
                super.c();
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q5(b bVar, Context context, hh6 hh6Var, View view) {
        super(context, hh6Var, view, true, R.attr.actionOverflowMenuStyle, 0);
        this.m = bVar;
        this.f = 8388613;
        oz6 oz6Var = bVar.x;
        this.f4632h = oz6Var;
        wh6 wh6Var = this.f4633i;
        if (wh6Var != null) {
            wh6Var.c(oz6Var);
        }
    }
}
