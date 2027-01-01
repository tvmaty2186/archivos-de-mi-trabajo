package defpackage;

import com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder2;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class rt2 implements Function0 {
    public final /* synthetic */ int a;
    public final /* synthetic */ tt2 b;
    public final /* synthetic */ QuickMultiTypeViewHolder2.Holder c;

    public /* synthetic */ rt2(tt2 tt2Var, QuickMultiTypeViewHolder2.Holder holder, int i2) {
        this.a = i2;
        this.b = tt2Var;
        this.c = holder;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.a;
        QuickMultiTypeViewHolder2.Holder holder = this.c;
        tt2 tt2Var = this.b;
        switch (i2) {
            case 0:
                tt2Var.b(holder);
                break;
            default:
                tt2Var.b(holder);
                break;
        }
        return Unit.a;
    }
}
