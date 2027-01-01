package defpackage;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.c0;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder;
import com.newleaf.app.android.victor.hall.bean.HallBookBean;
import com.newleaf.app.android.victor.hall.bean.HallBookShelf;
import com.newleaf.app.android.victor.hall.discover.GridSeriesCombineCoverView;
import com.newleaf.app.android.victor.hall.discover.GridSeriesCombineCoverViewV2;
import com.newleaf.app.android.victor.hall.discover.b;
import com.newleaf.app.android.victor.hall.discover.viewmodel.c;
import java.util.List;
import kotlin.Pair;
import kotlin.collections.EmptyList;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class su2 extends b {
    public final /* synthetic */ ho2 c;
    public final /* synthetic */ yu2 d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public su2(int i2, ho2 ho2Var, yu2 yu2Var, ds5 ds5Var, c cVar) {
        super(ds5Var, i2, cVar, true);
        this.c = ho2Var;
        this.d = yu2Var;
    }

    @Override // com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder
    /* JADX INFO: renamed from: b */
    public final void onBindViewHolder(QuickMultiTypeViewHolder.Holder holder, HallBookBean hallBookBean) {
        holder.getClass();
        hallBookBean.getClass();
        super.onBindViewHolder(holder, hallBookBean);
        Pair pairA = hf4.a();
        w7b dataBinding = holder.getDataBinding();
        boolean z = dataBinding instanceof i95;
        ho2 ho2Var = this.c;
        if (!z) {
            if (dataBinding instanceof j95) {
                j95 j95Var = (j95) dataBinding;
                HallBookShelf hallBookShelf = ho2Var.f2944i;
                jf4.a(j95Var, hallBookBean, hallBookShelf != null ? hallBookShelf.getDisplay_play_num() : false);
                return;
            }
            return;
        }
        i95 i95Var = (i95) dataBinding;
        int[] iArr = com.newleaf.app.android.victor.hall.discover.viewmodel.b.d;
        r34.j(i95Var, pairA);
        HallBookShelf hallBookShelf2 = ho2Var.f2944i;
        boolean display_play_num = hallBookShelf2 != null ? hallBookShelf2.getDisplay_play_num() : false;
        HallBookShelf hallBookShelf3 = ho2Var.f2944i;
        boolean display_episode_num = hallBookShelf3 != null ? hallBookShelf3.getDisplay_episode_num() : false;
        HallBookShelf hallBookShelf4 = ho2Var.f2944i;
        r34.w(i95Var, hallBookBean, display_play_num, display_episode_num, hallBookShelf4 != null ? hallBookShelf4.getDisplay_theme() : false, pairA);
    }

    @Override // com.newleaf.app.android.victor.hall.discover.b, com.newleaf.app.android.victor.base.multitype.ItemViewDelegate
    /* JADX INFO: renamed from: c */
    public final void onBindViewHolder(QuickMultiTypeViewHolder.Holder holder, HallBookBean hallBookBean, List list) {
        holder.getClass();
        hallBookBean.getClass();
        list.getClass();
        if (!this.d.e || list.isEmpty()) {
            super.onBindViewHolder(holder, hallBookBean, list);
        } else {
            onBindViewHolder(holder, hallBookBean);
        }
    }

    @Override // com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder, com.newleaf.app.android.victor.base.multitype.ItemViewBinder
    public final QuickMultiTypeViewHolder.Holder onCreateViewHolder(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        layoutInflater.getClass();
        viewGroup.getClass();
        QuickMultiTypeViewHolder.Holder holderOnCreateViewHolder = super.onCreateViewHolder(layoutInflater, viewGroup);
        w7b dataBinding = holderOnCreateViewHolder.getDataBinding();
        i95 i95Var = dataBinding instanceof i95 ? (i95) dataBinding : null;
        if (i95Var != null) {
            Pair pairA = hf4.a();
            i95Var.r.setBackground(new g95(i95Var.d.getContext().getResources().getDimension(R.dimen.v_book_poster_image_radius)));
            int[] iArr = com.newleaf.app.android.victor.hall.discover.viewmodel.b.d;
            r34.j(i95Var, pairA);
        }
        return holderOnCreateViewHolder;
    }

    @Override // com.newleaf.app.android.victor.base.multitype.ItemViewDelegate
    public final void onViewRecycled(c0 c0Var) {
        View view;
        GridSeriesCombineCoverView gridSeriesCombineCoverView;
        QuickMultiTypeViewHolder.Holder holder = (QuickMultiTypeViewHolder.Holder) c0Var;
        holder.getClass();
        w7b dataBinding = holder.getDataBinding();
        i95 i95Var = dataBinding instanceof i95 ? (i95) dataBinding : null;
        if (i95Var != null && (view = i95Var.d) != null && (gridSeriesCombineCoverView = (GridSeriesCombineCoverView) view.findViewById(R.id.grid_series_cover_view)) != null) {
            gridSeriesCombineCoverView.c();
            gridSeriesCombineCoverView.b = EmptyList.INSTANCE;
            gridSeriesCombineCoverView.g();
            gridSeriesCombineCoverView.setVisibility(8);
        }
        w7b dataBinding2 = holder.getDataBinding();
        j95 j95Var = dataBinding2 instanceof j95 ? (j95) dataBinding2 : null;
        if (j95Var != null) {
            int[] iArr = jf4.a;
            GridSeriesCombineCoverViewV2 gridSeriesCombineCoverViewV2 = (GridSeriesCombineCoverViewV2) j95Var.d.findViewById(R.id.grid_series_cover_view_v2);
            if (gridSeriesCombineCoverViewV2 != null) {
                gridSeriesCombineCoverViewV2.g();
                gridSeriesCombineCoverViewV2.setVisibility(8);
            }
        }
        super.onViewRecycled(holder);
    }
}
