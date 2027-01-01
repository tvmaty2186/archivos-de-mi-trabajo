package defpackage;

import com.newleaf.app.android.victor.view.refresh.VictorRefreshLayoutV4;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class w2b implements Function0 {
    public final /* synthetic */ int a;
    public final /* synthetic */ VictorRefreshLayoutV4 b;

    public /* synthetic */ w2b(VictorRefreshLayoutV4 victorRefreshLayoutV4, int i2) {
        this.a = i2;
        this.b = victorRefreshLayoutV4;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.a;
        VictorRefreshLayoutV4 victorRefreshLayoutV4 = this.b;
        switch (i2) {
            case 0:
                int i3 = VictorRefreshLayoutV4.n;
                return new x2b(victorRefreshLayoutV4);
            default:
                if (victorRefreshLayoutV4.c != 1) {
                    victorRefreshLayoutV4.b();
                }
                return Unit.a;
        }
    }
}
