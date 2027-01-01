package defpackage;

import androidx.recyclerview.widget.c0;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder2;
import com.newleaf.app.android.victor.hall.bean.HallBookBean;
import com.newleaf.app.android.victor.hall.bean.SeriesCombineBookInfo;
import kotlin.Pair;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class st2 extends QuickMultiTypeViewHolder2 {
    public final /* synthetic */ tt2 a;
    public final /* synthetic */ QuickMultiTypeViewHolder2.Holder b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public st2(tt2 tt2Var, QuickMultiTypeViewHolder2.Holder holder, ds5 ds5Var) {
        super(ds5Var, 0, R.layout.item_discover_staggered_plant_grass_series_cover_layout);
        this.a = tt2Var;
        this.b = holder;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder2
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final void onBindViewHolder(QuickMultiTypeViewHolder2.Holder holder, SeriesCombineBookInfo seriesCombineBookInfo) {
        holder.getClass();
        seriesCombineBookInfo.getClass();
        super.onBindViewHolder(holder, seriesCombineBookInfo);
        p85 p85Var = (p85) holder.getDataBinding();
        HallBookBean bookInfo = seriesCombineBookInfo.getBookInfo();
        String book_pic = bookInfo != null ? bookInfo.getBook_pic() : null;
        if (book_pic == null) {
            book_pic = "";
        }
        f6c.A(p85Var.q, book_pic, Integer.valueOf(R.drawable.icon_poster_default), null, Float.valueOf(8.0f), new Pair(Integer.valueOf(goa.e(66.0f)), Integer.valueOf(goa.e(88.0f))), false, Integer.valueOf(goa.e(66.0f)), 5800);
        goa.n(new rt2(this.a, this.b, 1), ((p85) holder.getDataBinding()).d);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.newleaf.app.android.victor.base.multitype.ItemViewDelegate
    public final void onViewRecycled(c0 c0Var) {
        QuickMultiTypeViewHolder2.Holder holder = (QuickMultiTypeViewHolder2.Holder) c0Var;
        holder.getClass();
        ((p85) holder.getDataBinding()).d.setOnClickListener(null);
        super.onViewRecycled(holder);
    }
}
