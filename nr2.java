package defpackage;

import com.newleaf.app.android.victor.hall.bean.HallBookBean;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class nr2 implements Function1 {
    public final /* synthetic */ qf4 a;
    public final /* synthetic */ int b;
    public final /* synthetic */ int c;
    public final /* synthetic */ int d;
    public final /* synthetic */ String e;
    public final /* synthetic */ List f;

    public nr2(qf4 qf4Var, int i2, int i3, int i4, String str, ArrayList arrayList) {
        this.a = qf4Var;
        this.b = i2;
        this.c = i3;
        this.d = i4;
        this.e = str;
        this.f = arrayList;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        pd8 pd8Var = (pd8) obj;
        pd8Var.getClass();
        qf4 qf4Var = this.a;
        pd8Var.a = Integer.valueOf(qf4Var.a + 1);
        HallBookBean hallBookBean = qf4Var.b;
        pd8Var.b = hallBookBean.getBook_id();
        pd8Var.c = Integer.valueOf(this.b);
        pd8Var.d = Integer.valueOf(qf4Var.c);
        pd8Var.e = Integer.valueOf(this.c);
        pd8Var.g = Integer.valueOf(qf4Var.l);
        pd8Var.f = Integer.valueOf(this.d);
        pd8Var.f3873h = this.e;
        pd8Var.l = hallBookBean.getReport();
        pd8Var.m = xxa.a.m0() ? y02.i(hallBookBean.getScore(), "1:") : y02.i(hallBookBean.getRead_count(), "2:");
        List list = this.f;
        if (list != null && (!list.isEmpty())) {
            pd8Var.q = list;
        }
        return Unit.a;
    }
}
