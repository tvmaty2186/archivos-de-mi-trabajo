package defpackage;

import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.q;
import androidx.recyclerview.widget.v;
import com.newleaf.app.android.victor.actor.ActorSeriesFragment;
import com.newleaf.app.android.victor.base.multitype.ObservableListMultiTypeAdapter;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class tb implements Function1 {
    public final /* synthetic */ int a;
    public final /* synthetic */ ActorSeriesFragment b;

    public /* synthetic */ tb(ActorSeriesFragment actorSeriesFragment, int i2) {
        this.a = i2;
        this.b = actorSeriesFragment;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        FragmentActivity activity;
        int i2 = this.a;
        ActorSeriesFragment actorSeriesFragment = this.b;
        switch (i2) {
            case 0:
                List<? extends Object> list = (List) actorSeriesFragment.w().n.get(actorSeriesFragment.j);
                if (list != null) {
                    if (list.isEmpty()) {
                        ((yy3) actorSeriesFragment.k()).q.h();
                    } else {
                        q adapter = ((yy3) actorSeriesFragment.k()).r.getAdapter();
                        adapter.getClass();
                        ((ObservableListMultiTypeAdapter) adapter).setItems(list);
                        q adapter2 = ((yy3) actorSeriesFragment.k()).r.getAdapter();
                        if (adapter2 != null) {
                            adapter2.notifyItemRangeChanged(0, list.size());
                        }
                    }
                }
                break;
            case 1:
                Integer num = (Integer) obj;
                if (num != null && num.intValue() == 1) {
                    ((yy3) actorSeriesFragment.k()).q.k();
                } else if (num != null && num.intValue() == 11) {
                    ((yy3) actorSeriesFragment.k()).q.j(true);
                } else if (num != null && num.intValue() == 5) {
                    if (actorSeriesFragment.w().n.get(actorSeriesFragment.j) == null) {
                        ((yy3) actorSeriesFragment.k()).q.j(true);
                    } else {
                        ((yy3) actorSeriesFragment.k()).q.f();
                    }
                } else if (num == null || num.intValue() == -1) {
                    ((yy3) actorSeriesFragment.k()).q.f();
                } else {
                    ((yy3) actorSeriesFragment.k()).q.f();
                }
                break;
            default:
                ((v69) obj).getClass();
                int i3 = (z69.c || ((activity = actorSeriesFragment.getActivity()) != null && u8b.n(activity))) ? 4 : 3;
                int i4 = z69.i();
                if (actorSeriesFragment.m != i3 || actorSeriesFragment.n != i4) {
                    actorSeriesFragment.m = i3;
                    actorSeriesFragment.n = i4;
                    actorSeriesFragment.v();
                    try {
                        v layoutManager = ((yy3) actorSeriesFragment.k()).r.getLayoutManager();
                        GridLayoutManager gridLayoutManager = layoutManager instanceof GridLayoutManager ? (GridLayoutManager) layoutManager : null;
                        if (gridLayoutManager != null) {
                            gridLayoutManager.I(actorSeriesFragment.m);
                        }
                        q adapter3 = ((yy3) actorSeriesFragment.k()).r.getAdapter();
                        if (adapter3 != null) {
                            adapter3.notifyDataSetChanged();
                        }
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                }
                break;
        }
        return Unit.a;
    }
}
