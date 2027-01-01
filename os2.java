package defpackage;

import com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder2;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class os2 implements Function0 {
    public final /* synthetic */ int a;
    public final /* synthetic */ QuickMultiTypeViewHolder2.Holder b;

    public /* synthetic */ os2(QuickMultiTypeViewHolder2.Holder holder, int i2) {
        this.a = i2;
        this.b = holder;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.a;
        QuickMultiTypeViewHolder2.Holder holder = this.b;
        switch (i2) {
            case 0:
                ((c85) holder.getDataBinding()).q.performClick();
                break;
            default:
                ((rb5) holder.getDataBinding()).r.performClick();
                break;
        }
        return Unit.a;
    }
}
