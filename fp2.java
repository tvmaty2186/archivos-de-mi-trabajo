package defpackage;

import com.newleaf.app.android.victor.hall.discover.newhall.viewmodel.c;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class fp2 implements Function0 {
    public final /* synthetic */ int a;
    public final /* synthetic */ c b;

    public /* synthetic */ fp2(c cVar, int i2) {
        this.a = i2;
        this.b = cVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.a;
        c cVar = this.b;
        switch (i2) {
            case 0:
                cVar.b.setValue(2);
                break;
            default:
                cVar.b.setValue(2);
                break;
        }
        return Unit.a;
    }
}
