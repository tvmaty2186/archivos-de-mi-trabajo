package defpackage;

import android.content.Context;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle$State;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.q;
import androidx.recyclerview.widget.v;
import com.jeremyliao.liveeventbus.LiveEventBus;
import com.newleaf.app.android.victor.config.EventBusConfigKt;
import com.newleaf.app.android.victor.library.fragment.NewHistoryViewAllFragment;
import com.newleaf.app.android.victor.library.viewmodel.a;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class f27 implements Function1 {
    public final /* synthetic */ int a;
    public final /* synthetic */ NewHistoryViewAllFragment b;

    public /* synthetic */ f27(NewHistoryViewAllFragment newHistoryViewAllFragment, int i2) {
        this.a = i2;
        this.b = newHistoryViewAllFragment;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        FragmentActivity activity;
        FragmentActivity activity2;
        int i2 = this.a;
        int i3 = 3;
        NewHistoryViewAllFragment newHistoryViewAllFragment = this.b;
        switch (i2) {
            case 0:
                Boolean bool = (Boolean) obj;
                SmartRefreshLayout smartRefreshLayout = ((z04) newHistoryViewAllFragment.k()).s;
                bool.getClass();
                smartRefreshLayout.A(bool.booleanValue());
                break;
            case 1:
                if (((Boolean) obj).booleanValue()) {
                    ((z04) newHistoryViewAllFragment.k()).s.B = false;
                } else {
                    ((z04) newHistoryViewAllFragment.k()).s.B = true;
                }
                ((z04) newHistoryViewAllFragment.k()).r.invalidateItemDecorations();
                q adapter = ((z04) newHistoryViewAllFragment.k()).r.getAdapter();
                if (adapter != null) {
                    adapter.notifyItemRangeChanged(0, ((a) newHistoryViewAllFragment.l()).g.size());
                }
                break;
            case 2:
                ((v69) obj).getClass();
                if (z69.c || ((activity = newHistoryViewAllFragment.getActivity()) != null && u8b.n(activity))) {
                    i3 = 4;
                }
                newHistoryViewAllFragment.k = i3;
                try {
                    newHistoryViewAllFragment.w();
                    v layoutManager = ((z04) newHistoryViewAllFragment.k()).r.getLayoutManager();
                    GridLayoutManager gridLayoutManager = layoutManager instanceof GridLayoutManager ? (GridLayoutManager) layoutManager : null;
                    if (gridLayoutManager != null) {
                        gridLayoutManager.I(newHistoryViewAllFragment.k);
                    }
                    ((z04) newHistoryViewAllFragment.k()).r.invalidateItemDecorations();
                    q adapter2 = ((z04) newHistoryViewAllFragment.k()).r.getAdapter();
                    if (adapter2 != null) {
                        adapter2.notifyDataSetChanged();
                    }
                    ((z04) newHistoryViewAllFragment.k()).r.requestLayout();
                    ((z04) newHistoryViewAllFragment.k()).r.invalidate();
                } catch (Exception e) {
                    e.printStackTrace();
                }
                break;
            case 3:
                Integer num = (Integer) obj;
                if (num != null && num.intValue() == 1) {
                    ((z04) newHistoryViewAllFragment.k()).q.k();
                } else if (num != null && num.intValue() == 5) {
                    ((z04) newHistoryViewAllFragment.k()).s.s();
                    if (((a) newHistoryViewAllFragment.l()).g.isEmpty()) {
                        ((z04) newHistoryViewAllFragment.k()).q.i();
                    }
                } else if (num != null && num.intValue() == 6) {
                    ((z04) newHistoryViewAllFragment.k()).s.r(true);
                } else if (num != null && num.intValue() == 7) {
                    ((z04) newHistoryViewAllFragment.k()).s.r(true);
                    ((z04) newHistoryViewAllFragment.k()).s.A(false);
                } else if (num != null && num.intValue() == 2) {
                    ((z04) newHistoryViewAllFragment.k()).s.s();
                    ((z04) newHistoryViewAllFragment.k()).q.f();
                    if (!((a) newHistoryViewAllFragment.l()).g.isEmpty()) {
                        ((z04) newHistoryViewAllFragment.k()).s.B = true;
                    }
                    if (newHistoryViewAllFragment.getLifecycle().b() == Lifecycle$State.RESUMED) {
                        LiveEventBus.get(EventBusConfigKt.EVENT_IS_CAN_EDIT).post(Boolean.valueOf(!((a) newHistoryViewAllFragment.l()).g.isEmpty()));
                    }
                } else if (num != null && num.intValue() == 4) {
                    ((z04) newHistoryViewAllFragment.k()).s.s();
                    ((z04) newHistoryViewAllFragment.k()).q.h();
                    ((z04) newHistoryViewAllFragment.k()).s.B = false;
                    ((z04) newHistoryViewAllFragment.k()).s.A(false);
                    if (newHistoryViewAllFragment.getLifecycle().b() == Lifecycle$State.RESUMED) {
                        LiveEventBus.get(EventBusConfigKt.EVENT_IS_CAN_EDIT).post(Boolean.FALSE);
                    }
                } else if (num != null && num.intValue() == 3) {
                    ((z04) newHistoryViewAllFragment.k()).s.r(true);
                    ((z04) newHistoryViewAllFragment.k()).r.invalidateItemDecorations();
                    if (Intrinsics.b(((a) newHistoryViewAllFragment.l()).f2116h.getValue(), Boolean.TRUE)) {
                        newHistoryViewAllFragment.y();
                    }
                } else {
                    ((z04) newHistoryViewAllFragment.k()).q.f();
                }
                break;
            case 4:
                newHistoryViewAllFragment.x();
                break;
            case 5:
                if (((Boolean) obj).booleanValue() && (activity2 = newHistoryViewAllFragment.getActivity()) != null) {
                    activity2.finish();
                }
                break;
            default:
                Integer num2 = (Integer) obj;
                if (num2 != null && num2.intValue() == 1) {
                    Context context = newHistoryViewAllFragment.getContext();
                    if (context != null && newHistoryViewAllFragment.f2109i == null) {
                        newHistoryViewAllFragment.f2109i = new xw5(context);
                    }
                    xw5 xw5Var = newHistoryViewAllFragment.f2109i;
                    if (xw5Var != null) {
                        xw5Var.show();
                    }
                } else {
                    Context context2 = newHistoryViewAllFragment.getContext();
                    if (context2 != null && newHistoryViewAllFragment.f2109i == null) {
                        newHistoryViewAllFragment.f2109i = new xw5(context2);
                    }
                    xw5 xw5Var2 = newHistoryViewAllFragment.f2109i;
                    if (xw5Var2 != null) {
                        xw5Var2.dismiss();
                    }
                }
                break;
        }
        return Unit.a;
    }
}
