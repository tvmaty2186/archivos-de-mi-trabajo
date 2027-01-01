package defpackage;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.base.multitype.BaseRecyclerViewRootViewHolder;
import com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolderNoBinding;
import com.newleaf.app.android.victor.hall.bean.BookMarkInfo;
import com.newleaf.app.android.victor.hall.bean.HallBookBean;
import com.newleaf.app.android.victor.hall.bean.HallSecondChannelDetail;
import com.newleaf.app.android.victor.hall.bean.TagBean;
import com.newleaf.app.android.victor.hall.discover.PvPage;
import com.newleaf.app.android.victor.hall.discover.viewmodel.c;
import com.newleaf.app.android.victor.view.BookMarkView;
import java.util.List;
import java.util.concurrent.ExecutorService;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.a;
import kotlin.collections.CollectionsKt;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class wp2 extends QuickMultiTypeViewHolderNoBinding {
    public final c a;
    public final Lazy b;
    public final Lazy c;
    public Pair d;

    public wp2(ds5 ds5Var, c cVar) {
        super(ds5Var, R.layout.item_discover_filter_result_book);
        this.a = cVar;
        this.b = a.b(new b52(17));
        this.c = a.b(new b52(18));
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0039  */
    @Override // com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolderNoBinding
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final void onBindViewHolder(BaseRecyclerViewRootViewHolder baseRecyclerViewRootViewHolder, ff4 ff4Var) {
        int i2;
        HallSecondChannelDetail hallSecondChannelDetail;
        HallSecondChannelDetail hallSecondChannelDetail2;
        baseRecyclerViewRootViewHolder.getClass();
        ff4Var.getClass();
        super.onBindViewHolder(baseRecyclerViewRootViewHolder, ff4Var);
        HallBookBean hallBookBean = ff4Var.b;
        int i3 = ff4Var.c;
        boolean z = ff4Var.n;
        c cVar = this.a;
        int i4 = cVar != null ? cVar.n : -1;
        String strS = cVar != null ? cVar.s() : "";
        if (cVar == null || (hallSecondChannelDetail2 = cVar.o) == null) {
            i2 = i3;
        } else if (!hallSecondChannelDetail2.getIsFilterResultPage()) {
            if (hallSecondChannelDetail2.getTabCategory() == 3) {
                if (ff4Var.m) {
                    if (z) {
                        i2 = 10012;
                    } else {
                        i3 = 10011;
                    }
                } else if (z) {
                    i3 = 10014;
                }
            } else if (z) {
                i3 = 10013;
            }
            i2 = i3;
        } else if (z) {
            i2 = 10012;
        } else {
            i3 = 10010;
            i2 = i3;
        }
        if (cVar != null && (hallSecondChannelDetail = cVar.o) != null && hallSecondChannelDetail.getIsFilterResultPage()) {
            strS = "filter-001";
        }
        ImageView imageView = (ImageView) baseRecyclerViewRootViewHolder.view(R.id.iv_book_poster);
        String book_pic = hallBookBean.getBook_pic();
        Integer numValueOf = Integer.valueOf(R.drawable.icon_poster_default);
        Pair pair = this.d;
        boolean zNeedLoadImageForARGB8888 = hallBookBean.needLoadImageForARGB8888();
        Pair pair2 = this.d;
        f6c.A(imageView, book_pic, numValueOf, null, null, pair, zNeedLoadImageForARGB8888, pair2 != null ? (Integer) pair2.getFirst() : null, 5560);
        ((BookMarkView) baseRecyclerViewRootViewHolder.view(R.id.bookMarkView)).h(hallBookBean.getBook_mark());
        TextView textView = (TextView) baseRecyclerViewRootViewHolder.view(R.id.tv_book_name);
        String book_title = hallBookBean.getBook_title();
        textView.setText(book_title != null ? book_title : "");
        TextView textView2 = (TextView) baseRecyclerViewRootViewHolder.view(R.id.tv_book_theme);
        List<TagBean> tag_list = hallBookBean.getTag_list();
        if (tag_list == null || tag_list.isEmpty()) {
            goa.j(textView2);
        } else {
            textView2.setText(((TagBean) CollectionsKt.P(hallBookBean.getTag_list())).getTagName());
            textView2.setVisibility(0);
        }
        lb0.a0((TextView) baseRecyclerViewRootViewHolder.view(R.id.tv_play_count), hallBookBean.getBook_type(), hallBookBean.getRead_count(), hallBookBean.getScore());
        String str = strS;
        goa.n(new ko2(this, baseRecyclerViewRootViewHolder, ff4Var, i2, i4, hallBookBean, str), baseRecyclerViewRootViewHolder.itemView);
        try {
            BookMarkInfo book_mark = hallBookBean.getBook_mark();
            int type = book_mark != null ? book_mark.getType() : 0;
            int i5 = ff4Var.d + 1;
            ExecutorService executorService = od8.a;
            od8.b(PvPage.Discover, i4, str, getMLifecycleOwner(), new vp2(ff4Var, type, i2, i5, i4, str), 16);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override // com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolderNoBinding, com.newleaf.app.android.victor.base.multitype.ItemViewBinder
    public final BaseRecyclerViewRootViewHolder onCreateViewHolder(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        layoutInflater.getClass();
        viewGroup.getClass();
        int i2 = z69.i();
        Lazy lazy = this.b;
        int iA = (i2 - ((z69.a(18.0f) * 2) + (((Number) this.c.getValue()).intValue() * (((Number) lazy.getValue()).intValue() - 1)))) / ((Number) lazy.getValue()).intValue();
        int i3 = (iA * 140) / 105;
        this.d = new Pair(Integer.valueOf(iA), Integer.valueOf(i3));
        BaseRecyclerViewRootViewHolder baseRecyclerViewRootViewHolderOnCreateViewHolder = super.onCreateViewHolder(layoutInflater, viewGroup);
        u8b.a(baseRecyclerViewRootViewHolderOnCreateViewHolder.view(R.id.iv_book_poster), Integer.valueOf(iA), Integer.valueOf(i3));
        ou2.a((TextView) baseRecyclerViewRootViewHolderOnCreateViewHolder.view(R.id.tv_play_count));
        return baseRecyclerViewRootViewHolderOnCreateViewHolder;
    }
}
