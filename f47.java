package defpackage;

import com.newleaf.app.android.victor.player.ad.e;
import com.newleaf.app.android.victor.player.newunlock.NewPlayerPanelView;
import com.newleaf.app.android.victor.player.view.h;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class f47 implements Function0 {
    public final /* synthetic */ int a;
    public final /* synthetic */ h b;

    public /* synthetic */ f47(h hVar, int i2) {
        this.a = i2;
        this.b = hVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.a;
        h hVar = this.b;
        switch (i2) {
            case 0:
                int i3 = NewPlayerPanelView.z;
                hVar.y1 = true;
                return Unit.a;
            default:
                mr6 mr6Var = h.h2;
                return new e(hVar);
        }
    }
}
