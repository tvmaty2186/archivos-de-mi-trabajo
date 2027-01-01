package defpackage;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.c0;
import androidx.recyclerview.widget.q;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.base.multitype.ItemViewDelegate;
import com.newleaf.app.android.victor.base.multitype.ObservableArrayList;
import com.newleaf.app.android.victor.base.multitype.ObservableListMultiTypeAdapter;
import com.newleaf.app.android.victor.base.multitype.SupperMultiViewBinder;
import com.newleaf.app.android.victor.hall.PlayingDetailFragment;
import com.newleaf.app.android.victor.hall.bean.HallBookBean;
import com.newleaf.app.android.victor.hall.discover.viewmodel.k;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.a;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class f08 extends SupperMultiViewBinder {
    public final PlayingDetailFragment a;
    public final k b;
    public Pair c;
    public int d;
    public int e;
    public GridLayoutManager f;
    public final Lazy g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Lazy f2724h;

    public f08(PlayingDetailFragment playingDetailFragment, k kVar) {
        FragmentActivity activity;
        super(playingDetailFragment);
        this.a = playingDetailFragment;
        this.b = kVar;
        this.d = (z69.c || ((activity = playingDetailFragment.getActivity()) != null && u8b.n(activity))) ? 4 : 3;
        this.g = a.b(new r97(24));
        this.f2724h = a.b(new r97(25));
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0019  */
    public static final void a(f08 f08Var) {
        int i2;
        if (z69.c) {
            i2 = 4;
        } else {
            PlayingDetailFragment playingDetailFragment = f08Var.a;
            playingDetailFragment.getClass();
            FragmentActivity activity = playingDetailFragment.getActivity();
            if (activity == null || !u8b.n(activity)) {
                i2 = 3;
            } else {
                i2 = 4;
            }
        }
        if (f08Var.d != i2) {
            f08Var.d = i2;
        }
        int i3 = (z69.i() - ((z69.a(18.0f) * 2) + (((Number) f08Var.g.getValue()).intValue() * (f08Var.d - 1)))) / f08Var.d;
        f08Var.c = new Pair(Integer.valueOf(i3), Integer.valueOf((i3 * 140) / 105));
    }

    @Override // com.newleaf.app.android.victor.base.multitype.ItemViewDelegate
    public final void onBindViewHolder(c0 c0Var, Object obj) {
        int i2;
        d08 d08Var = (d08) c0Var;
        d08Var.getClass();
        ((c08) obj).getClass();
        if (d08Var.getDataBinding() instanceof rc5) {
            w7b dataBinding = d08Var.getDataBinding();
            rc5 rc5Var = dataBinding instanceof rc5 ? (rc5) dataBinding : null;
            if (rc5Var != null) {
                try {
                    if (!z69.c) {
                        PlayingDetailFragment playingDetailFragment = this.a;
                        playingDetailFragment.getClass();
                        FragmentActivity activity = playingDetailFragment.getActivity();
                        i2 = (activity == null || !u8b.n(activity)) ? 3 : 4;
                    }
                    int i3 = z69.i();
                    GridLayoutManager gridLayoutManager = this.f;
                    if (gridLayoutManager == null) {
                        Intrinsics.h("layoutManager");
                        throw null;
                    }
                    if (gridLayoutManager.b == i2 && this.e == i3) {
                        return;
                    }
                    this.e = i3;
                    gridLayoutManager.I(i2);
                    q adapter = rc5Var.q.getAdapter();
                    if (adapter != null) {
                        adapter.notifyDataSetChanged();
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.newleaf.app.android.victor.base.multitype.ItemViewBinder
    public final c0 onCreateViewHolder(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        layoutInflater.getClass();
        viewGroup.getClass();
        rc5 rc5Var = (rc5) z02.c(layoutInflater, R.layout.item_playing_detail_more, viewGroup, false);
        rc5Var.s(getMLifecycleOwner());
        RecyclerView recyclerView = rc5Var.q;
        recyclerView.getClass();
        ObservableArrayList observableArrayList = this.b.m;
        int size = observableArrayList.size();
        int i2 = 0;
        ObservableArrayList observableArrayList2 = null;
        while (i2 < size) {
            T t = observableArrayList.get(i2);
            i2++;
            if (t instanceof c08) {
                observableArrayList2 = ((c08) t).m;
            }
        }
        if (observableArrayList2 == null) {
            Intrinsics.h("list");
            throw null;
        }
        ObservableListMultiTypeAdapter observableListMultiTypeAdapter = new ObservableListMultiTypeAdapter(observableArrayList2);
        PlayingDetailFragment playingDetailFragment = this.a;
        observableListMultiTypeAdapter.register(HallBookBean.class, (ItemViewDelegate) new e08(this, playingDetailFragment));
        recyclerView.setNestedScrollingEnabled(false);
        recyclerView.addItemDecoration(new rl9(0, ((Number) this.g.getValue()).intValue(), ((Number) this.f2724h.getValue()).intValue(), false));
        recyclerView.setAdapter(observableListMultiTypeAdapter);
        playingDetailFragment.getClass();
        GridLayoutManager gridLayoutManager = new GridLayoutManager(playingDetailFragment.getActivity(), this.d, 0);
        this.f = gridLayoutManager;
        recyclerView.setLayoutManager(gridLayoutManager);
        return new d08(rc5Var);
    }
}
