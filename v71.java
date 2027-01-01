package defpackage;

import android.content.DialogInterface;
import com.jeremyliao.liveeventbus.LiveEventBus;
import com.newleaf.app.android.victor.config.EventBusConfigKt;
import com.newleaf.app.android.victor.hall.TabType;
import com.newleaf.app.android.victor.manager.k;
import com.newleaf.app.android.victor.util.g;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class v71 implements DialogInterface.OnDismissListener {
    public final /* synthetic */ int a;

    public /* synthetic */ v71(int i2) {
        this.a = i2;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        switch (this.a) {
            case 1:
                HashMap map = nk2.a;
                TabType tabType = TabType.HOME;
                nk2.a(tabType).o();
                nk2.a(tabType).s();
                break;
            case 2:
                HashMap map2 = nk2.a;
                TabType tabType2 = TabType.HOME;
                nk2.a(tabType2).o();
                nk2.a(tabType2).s();
                break;
            case 3:
                HashMap map3 = nk2.a;
                TabType tabType3 = TabType.HOME;
                nk2.a(tabType3).o();
                nk2.a(tabType3).s();
                break;
            case 7:
                g gVar = g.a;
                if (k.k.n(g.r())) {
                    LiveEventBus.get(EventBusConfigKt.EVENT_SHOW_APP_RATE_DIALOG).post("top_up");
                }
                break;
        }
    }

    public /* synthetic */ v71(td0 td0Var, int i2) {
        this.a = i2;
    }

    private final void a(DialogInterface dialogInterface) {
    }

    private final void b(DialogInterface dialogInterface) {
    }

    private final void c(DialogInterface dialogInterface) {
    }

    private final void d(DialogInterface dialogInterface) {
    }

    private final void e(DialogInterface dialogInterface) {
    }
}
