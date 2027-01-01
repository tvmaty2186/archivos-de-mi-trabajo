package defpackage;

import com.newleaf.app.android.victor.hall.discover.newhall.viewmodel.g;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class ns2 implements Function0 {
    public final /* synthetic */ int a;
    public final /* synthetic */ g b;

    public /* synthetic */ ns2(g gVar, int i2) {
        this.a = i2;
        this.b = gVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.a;
        g gVar = this.b;
        switch (i2) {
            case 0:
                gVar.b.setValue(2);
                break;
            default:
                gVar.b.setValue(2);
                break;
        }
        return Unit.a;
    }
}
