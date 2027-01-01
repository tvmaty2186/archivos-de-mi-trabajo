package defpackage;

import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.q;
import com.jeremyliao.liveeventbus.LiveEventBus;
import com.newleaf.app.android.victor.config.EventBusConfigKt;
import com.newleaf.app.android.victor.library.fragment.HistoryNewFragment;
import com.newleaf.app.android.victor.library.viewmodel.a;
import com.newleaf.app.android.victor.view.LoadFailView;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class cj4 implements Function0 {
    public final /* synthetic */ int a;
    public final /* synthetic */ HistoryNewFragment b;

    public /* synthetic */ cj4(HistoryNewFragment historyNewFragment, int i2) {
        this.a = i2;
        this.b = historyNewFragment;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.a;
        HistoryNewFragment historyNewFragment = this.b;
        switch (i2) {
            case 0:
                return new gj4(historyNewFragment);
            case 1:
                return new ej4(historyNewFragment);
            case 2:
                q adapter = ((e04) historyNewFragment.k()).r.getAdapter();
                if (adapter != null) {
                    adapter.notifyItemRangeChanged(0, ((a) historyNewFragment.l()).g.size());
                }
                return Unit.a;
            case 3:
                a.m((a) historyNewFragment.l(), false, 3);
                return Unit.a;
            default:
                if (((e04) historyNewFragment.k()).q.getAndroidx.core.app.NotificationCompat.CATEGORY_STATUS java.lang.String() == LoadFailView.Status.FAIL) {
                    a.m((a) historyNewFragment.l(), false, 3);
                } else {
                    LiveEventBus.get(EventBusConfigKt.EVENT_SELECT_MAIN_TABLE_PAGE).post(0);
                    FragmentActivity activity = historyNewFragment.getActivity();
                    if (activity != null) {
                        activity.finish();
                    }
                }
                return Unit.a;
        }
    }
}
