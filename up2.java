package defpackage;

import com.newleaf.app.android.victor.base.UIStatus;
import com.newleaf.app.android.victor.hall.bean.RefreshScene;
import com.newleaf.app.android.victor.hall.discover.newhall.viewmodel.d;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class up2 implements Function0 {
    public final /* synthetic */ int a;
    public final /* synthetic */ d b;
    public final /* synthetic */ RefreshScene c;

    public /* synthetic */ up2(d dVar, RefreshScene refreshScene, int i2) {
        this.a = i2;
        this.b = dVar;
        this.c = refreshScene;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.a) {
            case 0:
                this.b.p(UIStatus.STATE_HIDE_LOADING, this.c);
                break;
            default:
                this.b.p(UIStatus.STATE_HIDE_LOADING, this.c);
                break;
        }
        return Unit.a;
    }
}
