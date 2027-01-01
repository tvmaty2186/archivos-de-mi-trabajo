package defpackage;

import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.q;
import com.cms.ad.sdk.cache.SubSlotAdStatusManager;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.base.multitype.ItemViewDelegate;
import com.newleaf.app.android.victor.base.multitype.ObservableListMultiTypeAdapter;
import com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder2;
import com.newleaf.app.android.victor.hall.bean.HallBookBean;
import com.newleaf.app.android.victor.hall.bean.SeriesCombineBookInfo;
import com.newleaf.app.android.victor.hall.bean.SeriesCombineInfo;
import com.newleaf.app.android.victor.hall.discover.DiscoverStaggeredPlantGrassSeriesItemViewHolder$initCoverRecyclerView$1$1;
import com.newleaf.app.android.victor.hall.discover.viewmodel.c;
import com.newleaf.app.android.victor.hall.discover.viewmodel.j;
import com.newleaf.app.android.victor.hall.plantgrass.PlantGrassSeriesDetailActivity;
import com.vungle.ads.internal.protos.Sdk;
import java.util.List;
import kotlin.Lazy;
import kotlin.a;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class tt2 extends QuickMultiTypeViewHolder2 {
    public final c a;
    public final Lazy b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tt2(ds5 ds5Var, c cVar) {
        super(ds5Var, 0, R.layout.item_discover_staggered_plant_grass_series_layout);
        cVar.getClass();
        this.a = cVar;
        this.b = a.b(new nt2(1));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder2
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final void onBindViewHolder(QuickMultiTypeViewHolder2.Holder holder, j jVar) {
        holder.getClass();
        jVar.getClass();
        super.onBindViewHolder(holder, jVar);
        q85 q85Var = (q85) holder.getDataBinding();
        AppCompatTextView appCompatTextView = q85Var.s;
        HallBookBean hallBookBean = jVar.b;
        SeriesCombineInfo playList = hallBookBean.getPlayList();
        String title = playList != null ? playList.getTitle() : null;
        if (title == null) {
            title = "";
        }
        appCompatTextView.setText(title);
        AppCompatTextView appCompatTextView2 = q85Var.r;
        SeriesCombineInfo playList2 = hallBookBean.getPlayList();
        String strP = playList2 != null ? ji1.p(R.string.watched_x_y, String.valueOf(playList2.getReadCount()), String.valueOf(playList2.getTotalCount())) : null;
        appCompatTextView2.setText(strP != null ? strP : "");
        q adapter = q85Var.q.getAdapter();
        ObservableListMultiTypeAdapter observableListMultiTypeAdapter = adapter instanceof ObservableListMultiTypeAdapter ? (ObservableListMultiTypeAdapter) adapter : null;
        if (observableListMultiTypeAdapter != null) {
            SeriesCombineInfo playList3 = hallBookBean.getPlayList();
            List<SeriesCombineBookInfo> list = playList3 != null ? playList3.getList() : null;
            if (list == null) {
                list = EmptyList.INSTANCE;
            }
            hya.r0(observableListMultiTypeAdapter, list);
        }
        c cVar = this.a;
        jVar.b(cVar.n, cVar.s(), getMLifecycleOwner());
        String strA = jVar.a();
        String str = jVar.c + SubSlotAdStatusManager.SPLIT_S + strA;
        if (strA.length() <= 0 || !cVar.p.add(str)) {
            return;
        }
        int i2 = jVar.l;
        int i3 = cVar.n;
        int i4 = jVar.c;
        SeriesCombineInfo playList4 = hallBookBean.getPlayList();
        ql4.K("show", 3, i2, i3, i4, "discover", strA, playList4 != null ? playList4.getAuditStatus() : -1, null, 528, null);
    }

    /* JADX WARN: Code duplicated, block: B:4:0x0008  */
    public final void b(QuickMultiTypeViewHolder2.Holder holder) {
        j jVar;
        int position = getPosition(holder);
        if (position == -1) {
            jVar = null;
        } else {
            Object objR = CollectionsKt.R(position, getAdapter().getItems());
            if (objR instanceof j) {
                jVar = (j) objR;
            } else {
                jVar = null;
            }
        }
        if (jVar == null) {
            return;
        }
        String string = StringsKt.x0(jVar.a()).toString();
        String str = string.length() > 0 ? string : null;
        if (str == null) {
            return;
        }
        int i2 = jVar.l;
        int i3 = this.a.n;
        int i4 = jVar.c;
        SeriesCombineInfo playList = jVar.b.getPlayList();
        ql4.K("click", 3, i2, i3, i4, "discover", str, playList != null ? playList.getAuditStatus() : -1, null, 528, null);
        int i5 = PlantGrassSeriesDetailActivity.G;
        Context context = holder.itemView.getContext();
        context.getClass();
        ol4.B(context, "discover", jVar.l, str);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder2, com.newleaf.app.android.victor.base.multitype.ItemViewBinder
    public final QuickMultiTypeViewHolder2.Holder onCreateViewHolder(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        layoutInflater.getClass();
        viewGroup.getClass();
        QuickMultiTypeViewHolder2.Holder holderOnCreateViewHolder = super.onCreateViewHolder(layoutInflater, viewGroup);
        View view = ((q85) holderOnCreateViewHolder.getDataBinding()).d;
        GradientDrawable gradientDrawable = new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{Color.parseColor("#05182B"), Color.parseColor("#234B84")});
        gradientDrawable.setCornerRadius(goa.e(12.0f));
        view.setBackground(gradientDrawable);
        View view2 = ((q85) holderOnCreateViewHolder.getDataBinding()).d;
        view2.getClass();
        u8b.r(goa.e(12.0f), view2);
        RecyclerView recyclerView = ((q85) holderOnCreateViewHolder.getDataBinding()).q;
        recyclerView.getClass();
        st2 st2Var = new st2(this, holderOnCreateViewHolder, getMLifecycleOwner());
        recyclerView.setItemAnimator(null);
        recyclerView.setNestedScrollingEnabled(false);
        recyclerView.setHasFixedSize(true);
        recyclerView.setLayoutManager(new DiscoverStaggeredPlantGrassSeriesItemViewHolder$initCoverRecyclerView$1$1(recyclerView.getContext(), 0, false));
        recyclerView.setRecycledViewPool((tp8) this.b.getValue());
        ObservableListMultiTypeAdapter observableListMultiTypeAdapter = new ObservableListMultiTypeAdapter();
        observableListMultiTypeAdapter.register(SeriesCombineBookInfo.class, (ItemViewDelegate) st2Var);
        recyclerView.setAdapter(observableListMultiTypeAdapter);
        lb0.Y(recyclerView, new ql9(0, 0, goa.e(4.0f), 0, 0, 0, null, Sdk.SDKError.Reason.INVALID_RI_ENDPOINT_VALUE));
        goa.n(new rt2(this, holderOnCreateViewHolder, 0), ((q85) holderOnCreateViewHolder.getDataBinding()).d);
        return holderOnCreateViewHolder;
    }
}
