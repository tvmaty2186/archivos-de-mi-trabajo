package defpackage;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Group;
import androidx.recyclerview.widget.q;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.base.multitype.ItemViewDelegate;
import com.newleaf.app.android.victor.base.multitype.ObservableListMultiTypeAdapter;
import com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder2;
import com.newleaf.app.android.victor.hall.bean.SeriesCombineBookInfo;
import com.newleaf.app.android.victor.hall.bean.SeriesCombineInfo;
import com.newleaf.app.android.victor.library.widget.WatchListUiHelper$initSeriesRecyclerView$1$1;
import com.newleaf.app.android.victor.view.RecyclerViewAtViewPager2;
import java.util.List;
import kotlin.collections.EmptyList;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class mlb extends QuickMultiTypeViewHolder2 {
    public final /* synthetic */ ds5 a;
    public final /* synthetic */ h63 b;
    public final /* synthetic */ Function1 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mlb(ds5 ds5Var, h63 h63Var, Function1 function1) {
        super(ds5Var, 0, R.layout.item_new_my_list_watchlist_edit_layout);
        this.a = ds5Var;
        this.b = h63Var;
        this.c = function1;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder2
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final void onBindViewHolder(QuickMultiTypeViewHolder2.Holder holder, SeriesCombineInfo seriesCombineInfo) {
        holder.getClass();
        seriesCombineInfo.getClass();
        rb5 rb5Var = (rb5) holder.getDataBinding();
        vcb vcbVar = rb5Var.s;
        vcbVar.d.setAlpha(seriesCombineInfo.getViewStatus() == 1 ? 0.3f : 1.0f);
        vcbVar.getClass();
        AppCompatTextView appCompatTextView = vcbVar.B;
        AppCompatTextView appCompatTextView2 = vcbVar.x;
        AppCompatTextView appCompatTextView3 = vcbVar.z;
        boolean z = seriesCombineInfo.isCreatedByMe() == 1;
        vcbVar.r.setBackgroundResource(R.drawable.bg_rs_fills_backgrounds_bg_2_start_corner12);
        appCompatTextView2.getClass();
        appCompatTextView2.setVisibility(z ? 0 : 8);
        Group group = vcbVar.s;
        group.getClass();
        group.setVisibility(8);
        vcbVar.t.setImageResource(R.drawable.icon_collect_white_16);
        ViewGroup.LayoutParams layoutParams = appCompatTextView3.getLayoutParams();
        ConstraintLayout.LayoutParams layoutParams2 = layoutParams instanceof ConstraintLayout.LayoutParams ? (ConstraintLayout.LayoutParams) layoutParams : null;
        if (layoutParams2 != null) {
            layoutParams2.u = -1;
            layoutParams2.v = 0;
            layoutParams2.setMarginEnd(goa.e(12.0f));
            appCompatTextView3.setLayoutParams(layoutParams2);
        }
        ViewGroup.LayoutParams layoutParams3 = appCompatTextView.getLayoutParams();
        ConstraintLayout.LayoutParams layoutParams4 = layoutParams3 instanceof ConstraintLayout.LayoutParams ? (ConstraintLayout.LayoutParams) layoutParams3 : null;
        if (layoutParams4 != null) {
            layoutParams4.u = -1;
            layoutParams4.v = 0;
            layoutParams4.setMarginEnd(goa.e(12.0f));
            appCompatTextView.setLayoutParams(layoutParams4);
        }
        View view = vcbVar.d;
        String title = seriesCombineInfo.getTitle();
        if (title == null) {
            title = "";
        }
        appCompatTextView3.setText(title);
        appCompatTextView2.setText(view.getContext().getString(R.string.new_my_list_my_creations));
        appCompatTextView2.setVisibility(seriesCombineInfo.isCreatedByMe() != 1 ? 8 : 0);
        appCompatTextView.setText(view.getContext().getString(R.string.watched_x_y, String.valueOf(seriesCombineInfo.getReadCount()), String.valueOf(seriesCombineInfo.getTotalCount())));
        vcbVar.w.setText(mq5.R(seriesCombineInfo.getCollectCount()));
        q adapter = vcbVar.u.getAdapter();
        ObservableListMultiTypeAdapter observableListMultiTypeAdapter = adapter instanceof ObservableListMultiTypeAdapter ? (ObservableListMultiTypeAdapter) adapter : null;
        if (observableListMultiTypeAdapter != null) {
            List<SeriesCombineBookInfo> list = seriesCombineInfo.getList();
            if (list == null) {
                list = EmptyList.INSTANCE;
            }
            hya.r0(observableListMultiTypeAdapter, list);
        }
        rb5Var.q.setChecked(((Boolean) this.b.invoke(seriesCombineInfo)).booleanValue());
        rb5Var.r.setOnClickListener(new zo0(13, this.c, seriesCombineInfo));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder2, com.newleaf.app.android.victor.base.multitype.ItemViewBinder
    public final QuickMultiTypeViewHolder2.Holder onCreateViewHolder(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        layoutInflater.getClass();
        viewGroup.getClass();
        QuickMultiTypeViewHolder2.Holder holderOnCreateViewHolder = super.onCreateViewHolder(layoutInflater, viewGroup);
        RecyclerViewAtViewPager2 recyclerViewAtViewPager2 = ((rb5) holderOnCreateViewHolder.getDataBinding()).s.u;
        recyclerViewAtViewPager2.getClass();
        nlb nlbVar = new nlb(this.a, new os2(holderOnCreateViewHolder, 1));
        recyclerViewAtViewPager2.setItemAnimator(null);
        recyclerViewAtViewPager2.setHasFixedSize(true);
        recyclerViewAtViewPager2.setLayoutManager(new WatchListUiHelper$initSeriesRecyclerView$1$1(recyclerViewAtViewPager2.getContext(), 0, false));
        ObservableListMultiTypeAdapter observableListMultiTypeAdapter = new ObservableListMultiTypeAdapter();
        observableListMultiTypeAdapter.register(SeriesCombineBookInfo.class, (ItemViewDelegate) nlbVar);
        recyclerViewAtViewPager2.setAdapter(observableListMultiTypeAdapter);
        int i2 = 0;
        int i3 = 0;
        int i4 = 0;
        lb0.Y(recyclerViewAtViewPager2, new ql9(goa.e(8.0f), i2, i3, i4, goa.e(12.0f), goa.e(12.0f), null, 78));
        return holderOnCreateViewHolder;
    }
}
