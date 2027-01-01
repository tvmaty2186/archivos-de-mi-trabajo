package defpackage;

import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.c0;
import com.cms.ad.sdk.cache.SubSlotAdStatusManager;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder2;
import com.newleaf.app.android.victor.hall.bean.SeriesCombineBookInfo;
import com.newleaf.app.android.victor.hall.bean.SeriesCombineInfo;
import com.newleaf.app.android.victor.hall.discover.viewmodel.c;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.sequences.a;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class ar2 extends QuickMultiTypeViewHolder2 {
    public final /* synthetic */ RecyclerView a;
    public final /* synthetic */ br2 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ar2(RecyclerView recyclerView, br2 br2Var, ds5 ds5Var) {
        super(ds5Var, 0, R.layout.item_hall_plant_grass_series_list_child_layout);
        this.a = recyclerView;
        this.b = br2Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder2
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final void onBindViewHolder(QuickMultiTypeViewHolder2.Holder holder, SeriesCombineInfo seriesCombineInfo) {
        holder.getClass();
        seriesCombineInfo.getClass();
        B dataBinding = holder.getDataBinding();
        br2 br2Var = this.b;
        c cVar = br2Var.a;
        l95 l95Var = (l95) dataBinding;
        Object tag = this.a.getTag();
        cr2 cr2Var = tag instanceof cr2 ? (cr2) tag : null;
        TextView textView = l95Var.r;
        String title = seriesCombineInfo.getTitle();
        if (title == null) {
            title = "";
        }
        textView.setText(title);
        l95Var.s.setText(mq5.R(seriesCombineInfo.getCollectCount()));
        TextView textView2 = l95Var.t;
        textView2.setText(textView2.getContext().getString(R.string.watched_x_y, String.valueOf(seriesCombineInfo.getReadCount()), String.valueOf(seriesCombineInfo.getTotalCount())));
        List<SeriesCombineBookInfo> list = seriesCombineInfo.getList();
        if (list == null) {
            list = EmptyList.INSTANCE;
        }
        l95Var.q.setImageUrls(a.n(a.j(a.m(new jx2(CollectionsKt.F(list), new se7(14), 2), 3), new ls1(10))));
        if (cr2Var != null) {
            String id = seriesCombineInfo.getId();
            String str = id == null ? "" : id;
            int bs_id = cr2Var.b.getBs_id();
            String str2 = bs_id + SubSlotAdStatusManager.SPLIT_S + str;
            if (str.length() > 0 && cVar.p.add(str2)) {
                ql4.K("show", 1, cr2Var.d, cVar.n, bs_id, "discover", str, seriesCombineInfo.getAuditStatus(), null, 528, null);
            }
        }
        goa.n(new pe(cr2Var, l95Var, seriesCombineInfo, br2Var, 3), l95Var.d);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.newleaf.app.android.victor.base.multitype.ItemViewDelegate
    public final void onViewRecycled(c0 c0Var) {
        QuickMultiTypeViewHolder2.Holder holder = (QuickMultiTypeViewHolder2.Holder) c0Var;
        holder.getClass();
        ((l95) holder.getDataBinding()).q.setImageUrls(EmptyList.INSTANCE);
        ((l95) holder.getDataBinding()).d.setOnClickListener(null);
        super.onViewRecycled(holder);
    }
}
