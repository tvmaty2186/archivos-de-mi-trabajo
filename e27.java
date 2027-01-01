package defpackage;

import android.view.View;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.q;
import com.jeremyliao.liveeventbus.LiveEventBus;
import com.newleaf.app.android.victor.config.EventBusConfigKt;
import com.newleaf.app.android.victor.library.fragment.NewHistoryViewAllFragment;
import com.newleaf.app.android.victor.library.viewmodel.a;
import com.newleaf.app.android.victor.view.LoadFailView;
import com.newleaf.app.android.victor.view.NewDeleteHistoryView;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class e27 implements Function0 {
    public final /* synthetic */ int a;
    public final /* synthetic */ NewHistoryViewAllFragment b;

    public /* synthetic */ e27(NewHistoryViewAllFragment newHistoryViewAllFragment, int i2) {
        this.a = i2;
        this.b = newHistoryViewAllFragment;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.a;
        NewHistoryViewAllFragment newHistoryViewAllFragment = this.b;
        switch (i2) {
            case 0:
                return new l27(newHistoryViewAllFragment);
            case 1:
                a.m((a) newHistoryViewAllFragment.l(), false, 3);
                return Unit.a;
            case 2:
                return new i27(newHistoryViewAllFragment);
            case 3:
                return Integer.valueOf(newHistoryViewAllFragment.k);
            case 4:
                if (((z04) newHistoryViewAllFragment.k()).q.getAndroidx.core.app.NotificationCompat.CATEGORY_STATUS java.lang.String() == LoadFailView.Status.FAIL) {
                    a.m((a) newHistoryViewAllFragment.l(), false, 3);
                } else {
                    LiveEventBus.get(EventBusConfigKt.EVENT_SELECT_MAIN_TABLE_PAGE).post(0);
                    FragmentActivity activity = newHistoryViewAllFragment.getActivity();
                    if (activity != null) {
                        activity.finish();
                    }
                }
                return Unit.a;
            case 5:
                q adapter = ((z04) newHistoryViewAllFragment.k()).r.getAdapter();
                if (adapter != null) {
                    adapter.notifyItemRangeChanged(0, ((a) newHistoryViewAllFragment.l()).g.size());
                }
                return Unit.a;
            default:
                NewDeleteHistoryView newDeleteHistoryView = newHistoryViewAllFragment.g;
                if (newDeleteHistoryView != null) {
                    newDeleteHistoryView.r();
                }
                mr6 mr6Var = ((a) newHistoryViewAllFragment.l()).f2116h;
                Boolean bool = Boolean.FALSE;
                mr6Var.setValue(bool);
                View view = ((z04) newHistoryViewAllFragment.k()).t;
                view.getClass();
                view.setVisibility(8);
                LiveEventBus.get(EventBusConfigKt.EVENT_IS_EDIT_STYLE).post(bool);
                q adapter2 = ((z04) newHistoryViewAllFragment.k()).r.getAdapter();
                if (adapter2 != null) {
                    adapter2.notifyItemRangeChanged(0, ((a) newHistoryViewAllFragment.l()).g.size());
                }
                if (!((a) newHistoryViewAllFragment.l()).f2117i.isEmpty()) {
                    ((a) newHistoryViewAllFragment.l()).l();
                }
                return Unit.a;
        }
    }
}
