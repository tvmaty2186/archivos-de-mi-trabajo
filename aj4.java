package defpackage;

import android.content.Context;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle$State;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.q;
import androidx.recyclerview.widget.v;
import com.jeremyliao.liveeventbus.LiveEventBus;
import com.newleaf.app.android.victor.config.EventBusConfigKt;
import com.newleaf.app.android.victor.library.fragment.HistoryNewFragment;
import com.newleaf.app.android.victor.library.viewmodel.a;
import com.newleaf.app.android.victor.view.DeleteHistoryView;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class aj4 implements Function1 {
    public final /* synthetic */ int a;
    public final /* synthetic */ HistoryNewFragment b;

    public /* synthetic */ aj4(HistoryNewFragment historyNewFragment, int i2) {
        this.a = i2;
        this.b = historyNewFragment;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        FragmentActivity activity;
        DeleteHistoryView deleteHistoryView;
        FragmentActivity activity2;
        int i2 = this.a;
        int i3 = 3;
        HistoryNewFragment historyNewFragment = this.b;
        switch (i2) {
            case 0:
                ((v69) obj).getClass();
                if (z69.c || ((activity = historyNewFragment.getActivity()) != null && u8b.n(activity))) {
                    i3 = 4;
                }
                historyNewFragment.k = i3;
                try {
                    historyNewFragment.w();
                    v layoutManager = ((e04) historyNewFragment.k()).r.getLayoutManager();
                    GridLayoutManager gridLayoutManager = layoutManager instanceof GridLayoutManager ? (GridLayoutManager) layoutManager : null;
                    if (gridLayoutManager != null) {
                        gridLayoutManager.I(historyNewFragment.k);
                    }
                    q adapter = ((e04) historyNewFragment.k()).r.getAdapter();
                    if (adapter != null) {
                        adapter.notifyDataSetChanged();
                    }
                    ((e04) historyNewFragment.k()).r.requestLayout();
                    ((e04) historyNewFragment.k()).r.invalidate();
                } catch (Exception e) {
                    e.printStackTrace();
                }
                break;
            case 1:
                if (((Boolean) obj).booleanValue()) {
                    ((e04) historyNewFragment.k()).s.B = false;
                } else {
                    ((e04) historyNewFragment.k()).s.B = true;
                }
                q adapter2 = ((e04) historyNewFragment.k()).r.getAdapter();
                if (adapter2 != null) {
                    adapter2.notifyItemRangeChanged(0, ((a) historyNewFragment.l()).g.size());
                }
                break;
            case 2:
                Integer num = (Integer) obj;
                if (num != null && num.intValue() == 1) {
                    ((e04) historyNewFragment.k()).q.k();
                } else if (num != null && num.intValue() == 5) {
                    ((e04) historyNewFragment.k()).s.s();
                    if (((a) historyNewFragment.l()).g.isEmpty()) {
                        ((e04) historyNewFragment.k()).q.i();
                    }
                } else if (num != null && num.intValue() == 6) {
                    ((e04) historyNewFragment.k()).s.r(true);
                } else if (num != null && num.intValue() == 7) {
                    ((e04) historyNewFragment.k()).s.r(true);
                    ((e04) historyNewFragment.k()).s.A(false);
                } else if (num != null && num.intValue() == 2) {
                    ((e04) historyNewFragment.k()).s.s();
                    ((e04) historyNewFragment.k()).q.f();
                    if (!((a) historyNewFragment.l()).g.isEmpty()) {
                        ((e04) historyNewFragment.k()).s.B = true;
                    }
                    if (historyNewFragment.getLifecycle().b() == Lifecycle$State.RESUMED) {
                        LiveEventBus.get(EventBusConfigKt.EVENT_IS_CAN_EDIT).post(Boolean.valueOf(!((a) historyNewFragment.l()).g.isEmpty()));
                    }
                } else if (num != null && num.intValue() == 4) {
                    ((e04) historyNewFragment.k()).s.s();
                    ((e04) historyNewFragment.k()).q.h();
                    ((e04) historyNewFragment.k()).s.B = false;
                    ((e04) historyNewFragment.k()).s.A(false);
                    if (historyNewFragment.getLifecycle().b() == Lifecycle$State.RESUMED) {
                        LiveEventBus.get(EventBusConfigKt.EVENT_IS_CAN_EDIT).post(Boolean.FALSE);
                    }
                } else if (num != null && num.intValue() == 3) {
                    ((e04) historyNewFragment.k()).s.r(true);
                    if (Intrinsics.b(((a) historyNewFragment.l()).f2116h.getValue(), Boolean.TRUE) && (deleteHistoryView = historyNewFragment.g) != null) {
                        deleteHistoryView.setDeleteCount(((a) historyNewFragment.l()).f2117i.size());
                    }
                } else {
                    ((e04) historyNewFragment.k()).q.f();
                }
                break;
            case 3:
                historyNewFragment.x();
                break;
            case 4:
                if (((Boolean) obj).booleanValue() && (activity2 = historyNewFragment.getActivity()) != null) {
                    activity2.finish();
                }
                break;
            case 5:
                Integer num2 = (Integer) obj;
                if (num2 != null && num2.intValue() == 1) {
                    Context context = historyNewFragment.getContext();
                    if (context != null && historyNewFragment.f2102i == null) {
                        historyNewFragment.f2102i = new xw5(context);
                    }
                    xw5 xw5Var = historyNewFragment.f2102i;
                    if (xw5Var != null) {
                        xw5Var.show();
                    }
                } else {
                    Context context2 = historyNewFragment.getContext();
                    if (context2 != null && historyNewFragment.f2102i == null) {
                        historyNewFragment.f2102i = new xw5(context2);
                    }
                    xw5 xw5Var2 = historyNewFragment.f2102i;
                    if (xw5Var2 != null) {
                        xw5Var2.dismiss();
                    }
                }
                break;
            default:
                Boolean bool = (Boolean) obj;
                SmartRefreshLayout smartRefreshLayout = ((e04) historyNewFragment.k()).s;
                bool.getClass();
                smartRefreshLayout.A(bool.booleanValue());
                break;
        }
        return Unit.a;
    }
}
