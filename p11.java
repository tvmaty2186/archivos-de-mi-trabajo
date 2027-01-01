package defpackage;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.c0;
import com.bumptech.glide.a;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.base.multitype.BaseRecyclerViewRootViewHolder;
import com.newleaf.app.android.victor.base.multitype.MultiTypeAdapter;
import com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolderNoBinding;
import com.newleaf.app.android.victor.hall.bean.HallBookBean;
import com.newleaf.app.android.victor.hall.category.CategoryFilterFragment;
import com.newleaf.app.android.victor.hall.discover.HallItemChange;
import com.newleaf.app.android.victor.hall.discover.PvPage;
import com.newleaf.app.android.victor.view.BookCoverView;
import com.newleaf.app.android.victor.view.BookMarkView;
import com.newleaf.app.android.victor.view.roundview.RoundConstraintLayout;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutorService;
import kotlin.collections.CollectionsKt;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class p11 extends QuickMultiTypeViewHolderNoBinding {
    public final /* synthetic */ int a = 0;
    public final Object b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p11(td9 td9Var) {
        super(td9Var.a, R.layout.item_series_season_card);
        this.b = td9Var;
    }

    public void a(sd9 sd9Var, od9 od9Var, kf4 kf4Var) {
        String string;
        td9 td9Var = (td9) this.b;
        MultiTypeAdapter adapter = getAdapter();
        adapter.getClass();
        rd9 rd9Var = (rd9) adapter;
        sd9Var.c = od9Var;
        ViewGroup.LayoutParams layoutParams = sd9Var.itemView.getLayoutParams();
        int i2 = layoutParams.width;
        int i3 = rd9Var.j;
        if (i2 != i3) {
            layoutParams.width = i3;
            sd9Var.itemView.setLayoutParams(layoutParams);
        }
        if (kf4Var == null || kf4Var.a(HallItemChange.TITLE)) {
            ((TextView) sd9Var.view(R.id.tv_book_name)).setText(od9Var.a);
        }
        if (kf4Var == null || kf4Var.a(HallItemChange.PROGRESS)) {
            TextView textView = (TextView) sd9Var.view(R.id.tv_progress);
            int i4 = od9Var.g;
            int i5 = od9Var.f;
            if (i4 < 0) {
                i4 = 0;
            }
            if (od9Var.d) {
                string = textView.getContext().getString(R.string.coming_soon, new Object[0]);
            } else if (i4 == 0) {
                string = "";
            } else if (i5 > 0) {
                Context context = textView.getContext();
                Context context2 = textView.getContext();
                if (i5 > i4) {
                    i5 = i4;
                }
                string = context.getString(R.string.series_season_watch_progress, context2.getString(R.string.ep_d, Integer.valueOf(i5)), textView.getContext().getString(R.string.ep_d, Integer.valueOf(i4)));
            } else {
                string = textView.getContext().getString(R.string.ep_d, Integer.valueOf(i4));
            }
            textView.setText(string);
        }
        if (kf4Var == null || kf4Var.a(HallItemChange.BOOK_MARK)) {
            ((BookMarkView) sd9Var.view(R.id.bookMarkView)).h(od9Var.f3791h.j);
        }
        if (kf4Var == null || kf4Var.a(HallItemChange.PLAY_COUNT)) {
            TextView textView2 = (TextView) sd9Var.view(R.id.tv_play_count);
            HallBookBean hallBookBean = od9Var.b;
            textView2.setVisibility(0);
            HallBookBean hallBookBean2 = od9Var.b;
            lb0.b0(textView2, hallBookBean2.getBook_type(), hallBookBean2.getRead_count(), hallBookBean2.getScore());
            sd9Var.view(R.id.view_bottom_mask).setVisibility(sd9Var.view(R.id.tv_play_count).getVisibility() == 0 ? 0 : 8);
        }
        ImageView imageView = (ImageView) sd9Var.view(R.id.iv_book_cover);
        if ((kf4Var == null || kf4Var.a(HallItemChange.IMAGE)) && !imageView.isLayoutRequested()) {
            td9.c(sd9Var, false);
        }
        td9Var.e(sd9Var, rd9Var, od9Var, getPosition(sd9Var));
    }

    public void b(BaseRecyclerViewRootViewHolder baseRecyclerViewRootViewHolder, ot2 ot2Var) {
        baseRecyclerViewRootViewHolder.getClass();
        ot2Var.getClass();
        super.onBindViewHolder(baseRecyclerViewRootViewHolder, ot2Var);
        ((TextView) baseRecyclerViewRootViewHolder.view(R.id.tv_tag_name)).setText(ot2Var.a.getTagName());
        goa.n(new pe((pt2) this.b, baseRecyclerViewRootViewHolder, ot2Var, this, 4), baseRecyclerViewRootViewHolder.itemView);
    }

    public void c(BaseRecyclerViewRootViewHolder baseRecyclerViewRootViewHolder, ff4 ff4Var) {
        baseRecyclerViewRootViewHolder.getClass();
        ff4Var.getClass();
        super.onBindViewHolder(baseRecyclerViewRootViewHolder, ff4Var);
        HallBookBean hallBookBean = ff4Var.b;
        BookCoverView bookCoverView = (BookCoverView) baseRecyclerViewRootViewHolder.view(R.id.book_cover_view);
        BookCoverView.u(bookCoverView, hallBookBean, false, false, 0, 14);
        bookCoverView.w(hallBookBean.getBook_type(), hallBookBean.getRead_count(), hallBookBean.getScore());
        goa.n(new c0(19, this, ff4Var), baseRecyclerViewRootViewHolder.itemView);
        try {
            ExecutorService executorService = od8.a;
            od8.b(PvPage.Categories, 0, null, (CategoryFilterFragment) this.b, new op0(ff4Var, 2), 22);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override // com.newleaf.app.android.victor.base.multitype.ItemViewDelegate
    public void onBindViewHolder(c0 c0Var, Object obj, List list) {
        kf4 kf4Var;
        switch (this.a) {
            case 2:
                BaseRecyclerViewRootViewHolder baseRecyclerViewRootViewHolder = (BaseRecyclerViewRootViewHolder) c0Var;
                od9 od9Var = (od9) obj;
                baseRecyclerViewRootViewHolder.getClass();
                od9Var.getClass();
                list.getClass();
                List list2 = list;
                ArrayList arrayList = new ArrayList();
                for (Object obj2 : list2) {
                    if (obj2 instanceof kf4) {
                        arrayList.add(obj2);
                    }
                }
                int i2 = 0;
                boolean z = true;
                if (!(list2 instanceof Collection) || !list2.isEmpty()) {
                    for (Object obj3 : list2) {
                        if (!(obj3 instanceof kf4) && obj3 != k05.f3449h) {
                            z = false;
                            break;
                        }
                    }
                }
                if (list.isEmpty() || !z) {
                    kf4Var = null;
                } else {
                    ArrayList arrayList2 = new ArrayList();
                    int size = arrayList.size();
                    while (i2 < size) {
                        Object obj4 = arrayList.get(i2);
                        i2++;
                        hd1.s(((kf4) obj4).a, arrayList2);
                    }
                    kf4Var = new kf4(CollectionsKt.t0(arrayList2));
                }
                a((sd9) baseRecyclerViewRootViewHolder, od9Var, kf4Var);
                break;
            default:
                super.onBindViewHolder(c0Var, obj, list);
                break;
        }
    }

    @Override // com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolderNoBinding, com.newleaf.app.android.victor.base.multitype.ItemViewBinder
    public BaseRecyclerViewRootViewHolder onCreateViewHolder(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        switch (this.a) {
            case 2:
                layoutInflater.getClass();
                viewGroup.getClass();
                ConcurrentHashMap concurrentHashMap = z58.a;
                View viewB = z58.b(getLayoutId(), viewGroup, layoutInflater.getContext());
                if (viewB == null) {
                    viewB = layoutInflater.inflate(getLayoutId(), viewGroup, false);
                }
                viewB.getClass();
                sd9 sd9Var = new sd9(viewB);
                sd9Var.j = -1;
                sd9Var.l = -1;
                td9 td9Var = (td9) this.b;
                ((RoundConstraintLayout) sd9Var.view(R.id.cover_clip_container)).q(8.0f, 8.0f);
                ((ImageView) sd9Var.view(R.id.iv_book_cover)).addOnLayoutChangeListener(new m01(sd9Var, td9Var));
                sd9Var.itemView.setOnClickListener(new ju2(this, sd9Var, td9Var, sd9Var, 3));
                return sd9Var;
            default:
                return super.onCreateViewHolder(layoutInflater, viewGroup);
        }
    }

    @Override // com.newleaf.app.android.victor.base.multitype.ItemViewDelegate
    public void onViewAttachedToWindow(c0 c0Var) {
        switch (this.a) {
            case 2:
                BaseRecyclerViewRootViewHolder baseRecyclerViewRootViewHolder = (BaseRecyclerViewRootViewHolder) c0Var;
                td9 td9Var = (td9) this.b;
                baseRecyclerViewRootViewHolder.getClass();
                super.onViewAttachedToWindow(baseRecyclerViewRootViewHolder);
                MultiTypeAdapter adapter = getAdapter();
                adapter.getClass();
                rd9 rd9Var = (rd9) adapter;
                int position = getPosition(baseRecyclerViewRootViewHolder);
                Object objR = CollectionsKt.R(position, rd9Var.getItems());
                od9 od9Var = objR instanceof od9 ? (od9) objR : null;
                if (od9Var != null) {
                    sd9 sd9Var = (sd9) baseRecyclerViewRootViewHolder;
                    sd9Var.c = od9Var;
                    if (((ImageView) sd9Var.view(R.id.iv_book_cover)).isLayoutRequested()) {
                        sd9Var.f4123i = true;
                    } else {
                        sd9Var.f4123i = false;
                        td9.c(sd9Var, true);
                    }
                    td9Var.e(sd9Var, rd9Var, od9Var, position);
                    break;
                }
                break;
            default:
                super.onViewAttachedToWindow(c0Var);
                break;
        }
    }

    @Override // com.newleaf.app.android.victor.base.multitype.ItemViewDelegate
    public void onViewRecycled(c0 c0Var) {
        switch (this.a) {
            case 2:
                BaseRecyclerViewRootViewHolder baseRecyclerViewRootViewHolder = (BaseRecyclerViewRootViewHolder) c0Var;
                baseRecyclerViewRootViewHolder.getClass();
                sd9 sd9Var = (sd9) baseRecyclerViewRootViewHolder;
                sd9Var.c = null;
                sd9Var.d = false;
                sd9Var.f4123i = false;
                sd9Var.j = -1;
                ImageView imageView = (ImageView) baseRecyclerViewRootViewHolder.view(R.id.iv_book_cover);
                mv8 mv8VarE = a.e(imageView);
                mv8VarE.getClass();
                mv8VarE.l(new kv8(imageView));
                super.onViewRecycled(baseRecyclerViewRootViewHolder);
                break;
            default:
                super.onViewRecycled(c0Var);
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p11(pt2 pt2Var, ds5 ds5Var) {
        super(ds5Var, R.layout.item_discover_staggered_grid_tag_child_layout);
        this.b = pt2Var;
    }

    public p11(CategoryFilterFragment categoryFilterFragment) {
        super(categoryFilterFragment, R.layout.item_category_filter_book_v2);
        this.b = categoryFilterFragment;
    }

    @Override // com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolderNoBinding, com.newleaf.app.android.victor.base.multitype.ItemViewBinder
    public /* bridge */ /* synthetic */ c0 onCreateViewHolder(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        switch (this.a) {
            case 2:
                return onCreateViewHolder(layoutInflater, viewGroup);
            default:
                return super.onCreateViewHolder(layoutInflater, viewGroup);
        }
    }

    @Override // com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolderNoBinding, com.newleaf.app.android.victor.base.multitype.ItemViewDelegate
    public final void onBindViewHolder(c0 c0Var, Object obj) {
        switch (this.a) {
            case 0:
                c((BaseRecyclerViewRootViewHolder) c0Var, (ff4) obj);
                break;
            case 1:
                b((BaseRecyclerViewRootViewHolder) c0Var, (ot2) obj);
                break;
            default:
                BaseRecyclerViewRootViewHolder baseRecyclerViewRootViewHolder = (BaseRecyclerViewRootViewHolder) c0Var;
                od9 od9Var = (od9) obj;
                baseRecyclerViewRootViewHolder.getClass();
                od9Var.getClass();
                a((sd9) baseRecyclerViewRootViewHolder, od9Var, null);
                break;
        }
    }

    @Override // com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolderNoBinding
    public final void onBindViewHolder(BaseRecyclerViewRootViewHolder baseRecyclerViewRootViewHolder, Object obj) {
        switch (this.a) {
            case 0:
                c(baseRecyclerViewRootViewHolder, (ff4) obj);
                break;
            case 1:
                b(baseRecyclerViewRootViewHolder, (ot2) obj);
                break;
            default:
                od9 od9Var = (od9) obj;
                baseRecyclerViewRootViewHolder.getClass();
                od9Var.getClass();
                a((sd9) baseRecyclerViewRootViewHolder, od9Var, null);
                break;
        }
    }
}
