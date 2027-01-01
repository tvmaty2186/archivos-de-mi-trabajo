package defpackage;

import android.app.Activity;
import android.content.Context;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.c0;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.view.RoundImageView;
import java.util.Set;
import kotlin.Pair;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class oy6 extends c0 {
    public final i93 c;
    public final /* synthetic */ py6 d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public oy6(py6 py6Var, i93 i93Var) {
        super((ConstraintLayout) i93Var.b);
        this.d = py6Var;
        this.c = i93Var;
    }

    public final void a(int i2, String str) {
        Integer numValueOf = Integer.valueOf(R.drawable.icon_poster_default);
        py6 py6Var = this.d;
        qy6 qy6Var = py6Var.k;
        rg1 rg1Var = new rg1(qy6Var, py6Var, i2);
        Context context = qy6Var.d;
        context.getClass();
        int i3 = z69.m((Activity) context) ? 4 : 3;
        int i4 = ((z69.i() - goa.e(30.0f)) - ((i3 - 1) * goa.e(10.0f))) / i3;
        Set set = x94.a;
        x94.m(str, (RoundImageView) this.c.c, goa.e(4.0f), numValueOf, numValueOf, rg1Var, null, new Pair(Integer.valueOf(i4), Integer.valueOf((int) (((double) i4) * 1.25d))), false, false, false, null, 16192);
    }
}
