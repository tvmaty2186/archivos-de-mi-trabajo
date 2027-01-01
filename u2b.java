package defpackage;

import com.newleaf.app.android.victor.view.refresh.VictorRefreshLayoutV3;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class u2b implements Function0 {
    public final /* synthetic */ int a;
    public final /* synthetic */ VictorRefreshLayoutV3 b;

    public /* synthetic */ u2b(VictorRefreshLayoutV3 victorRefreshLayoutV3, int i2) {
        this.a = i2;
        this.b = victorRefreshLayoutV3;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.a;
        VictorRefreshLayoutV3 victorRefreshLayoutV3 = this.b;
        switch (i2) {
            case 0:
                int i3 = VictorRefreshLayoutV3.m;
                return new v2b(victorRefreshLayoutV3);
            default:
                if (victorRefreshLayoutV3.c != 1) {
                    victorRefreshLayoutV3.b();
                }
                return Unit.a;
        }
    }
}
