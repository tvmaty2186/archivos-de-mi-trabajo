package defpackage;

import com.newleaf.app.android.victor.hall.bean.HallBookBean;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class l35 implements Function1 {
    public final /* synthetic */ int a;
    public final /* synthetic */ HallBookBean b;
    public final /* synthetic */ int c;
    public final /* synthetic */ List d;

    public l35(int i2, HallBookBean hallBookBean, int i3, ArrayList arrayList) {
        this.a = i2;
        this.b = hallBookBean;
        this.c = i3;
        this.d = arrayList;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        pd8 pd8Var = (pd8) obj;
        pd8Var.getClass();
        pd8Var.a = Integer.valueOf(this.a + 1);
        HallBookBean hallBookBean = this.b;
        pd8Var.b = hallBookBean.getBook_id();
        pd8Var.c = Integer.valueOf(this.c);
        pd8Var.d = 97004;
        pd8Var.l = hallBookBean.getReport();
        pd8Var.m = xxa.a.m0() ? y02.i(hallBookBean.getScore(), "1:") : y02.i(hallBookBean.getRead_count(), "2:");
        List list = this.d;
        if (list != null && (!list.isEmpty())) {
            pd8Var.q = list;
        }
        return Unit.a;
    }
}
