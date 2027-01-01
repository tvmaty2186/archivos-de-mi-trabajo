package com.newleaf.app.android.victor.hall.discover.viewmodel;

import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.c0;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder;
import com.newleaf.app.android.victor.hall.discover.GridSeriesCombineCoverView;
import com.newleaf.app.android.victor.hall.discover.GridSeriesCombineCoverViewV2;
import defpackage.ds5;
import defpackage.g95;
import defpackage.gf4;
import defpackage.hf4;
import defpackage.i95;
import defpackage.j95;
import defpackage.jf4;
import defpackage.r34;
import defpackage.w7b;
import java.util.List;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.collections.EmptyList;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class b extends com.newleaf.app.android.victor.hall.discover.a {
    public static final int[] d = {Color.rgb(151, 203, 255), Color.rgb(26, 96, 158), Color.rgb(5, 24, 43)};
    public final boolean c;

    public b(ds5 ds5Var, c cVar, boolean z) {
        super(ds5Var, z ? R.layout.item_hall_grid_type_layout_v2 : R.layout.item_hall_grid_type_layout_new, cVar, true);
        this.c = z;
    }

    @Override // com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public final void onBindViewHolder(QuickMultiTypeViewHolder.Holder holder, gf4 gf4Var) {
        holder.getClass();
        gf4Var.getClass();
        b(holder, gf4Var);
        try {
            Pair pairA = hf4.a();
            w7b dataBinding = holder.getDataBinding();
            if (dataBinding instanceof i95) {
                i95 i95Var = (i95) dataBinding;
                r34.j(i95Var, pairA);
                r34.w(i95Var, gf4Var.b, gf4Var.j, gf4Var.k, gf4Var.m, pairA);
            } else if (dataBinding instanceof j95) {
                jf4.a((j95) dataBinding, gf4Var.b, gf4Var.j);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        Lazy lazy = com.newleaf.app.android.victor.util.c.a;
        com.newleaf.app.android.victor.util.c.c(null, null, null, new DiscoverGridNewItemViewHolder$onBindViewHolder$2(this, gf4Var, null));
    }

    @Override // com.newleaf.app.android.victor.hall.discover.a, com.newleaf.app.android.victor.base.multitype.ItemViewDelegate
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public final void onBindViewHolder(QuickMultiTypeViewHolder.Holder holder, gf4 gf4Var, List list) {
        holder.getClass();
        gf4Var.getClass();
        list.getClass();
        if (!this.c || list.isEmpty()) {
            super.onBindViewHolder(holder, gf4Var, list);
        } else {
            onBindViewHolder(holder, gf4Var);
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
