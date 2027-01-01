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
import com.newleaf.app.android.victor.hall.bean.TagBean;
import com.newleaf.app.android.victor.hall.category.CategoryFilterFragment;
import com.newleaf.app.android.victor.hall.discover.PvPage;
import com.newleaf.app.android.victor.view.BookMarkView;
import java.util.List;
import java.util.concurrent.ExecutorService;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.a;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class r11 extends QuickMultiTypeViewHolderNoBinding {
    public final CategoryFilterFragment a;
    public final Lazy b;
    public final Lazy c;
    public Pair d;

    public r11(CategoryFilterFragment categoryFilterFragment) {
        super(categoryFilterFragment, R.layout.item_discover_filter_result_book);
        this.a = categoryFilterFragment;
        this.b = a.b(new xc0(21));
        this.c = a.b(new xc0(22));
    }

    @Override // com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolderNoBinding
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final void onBindViewHolder(BaseRecyclerViewRootViewHolder baseRecyclerViewRootViewHolder, final ff4 ff4Var) {
        baseRecyclerViewRootViewHolder.getClass();
        ff4Var.getClass();
        super.onBindViewHolder(baseRecyclerViewRootViewHolder, ff4Var);
        HallBookBean hallBookBean = ff4Var.b;
        final int i2 = ff4Var.c;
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
        if (book_title == null) {
            book_title = "";
        }
        textView.setText(book_title);
        TextView textView2 = (TextView) baseRecyclerViewRootViewHolder.view(R.id.tv_book_theme);
        List<TagBean> tag_list = hallBookBean.getTag_list();
        if (tag_list == null || tag_list.isEmpty()) {
            goa.j(textView2);
        } else {
            textView2.setText(((TagBean) CollectionsKt.P(hallBookBean.getTag_list())).getTagName());
            textView2.setVisibility(0);
        }
        lb0.a0((TextView) baseRecyclerViewRootViewHolder.view(R.id.tv_play_count), hallBookBean.getBook_type(), hallBookBean.getRead_count(), hallBookBean.getScore());
        goa.n(new qb(this, ff4Var, i2, hallBookBean, 2), baseRecyclerViewRootViewHolder.itemView);
        try {
            BookMarkInfo book_mark = hallBookBean.getBook_mark();
            final int type = book_mark != null ? book_mark.getType() : 0;
            final int i3 = ff4Var.d + 1;
            ExecutorService executorService = od8.a;
            od8.b(PvPage.Categories, 0, null, getMLifecycleOwner(), new Function1() { // from class: q11
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    pd8 pd8Var = (pd8) obj;
                    pd8Var.getClass();
                    ff4 ff4Var2 = ff4Var;
                    pd8Var.a = Integer.valueOf(ff4Var2.a + 1);
                    HallBookBean hallBookBean2 = ff4Var2.b;
                    pd8Var.b = hallBookBean2.getBook_id();
                    pd8Var.c = Integer.valueOf(type);
                    pd8Var.d = Integer.valueOf(i2);
                    pd8Var.e = Integer.valueOf(i3);
                    pd8Var.g = Integer.valueOf(ff4Var2.l);
                    pd8Var.f = -1;
                    pd8Var.f3873h = "";
                    pd8Var.l = hallBookBean2.getReport();
                    pd8Var.m = xxa.a.m0() ? y02.i(hallBookBean2.getScore(), "1:") : y02.i(hallBookBean2.getRead_count(), "2:");
                    return Unit.a;
                }
            }, 22);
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
