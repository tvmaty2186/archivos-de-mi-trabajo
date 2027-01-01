package defpackage;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.c0;
import androidx.recyclerview.widget.q;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.base.multitype.BaseRecyclerViewRootViewHolder;
import com.newleaf.app.android.victor.base.multitype.ItemViewDelegate;
import com.newleaf.app.android.victor.base.multitype.ObservableListMultiTypeAdapter;
import com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolderNoBinding;
import com.newleaf.app.android.victor.hall.bean.HallBookBean;
import com.newleaf.app.android.victor.hall.bean.TagBean;
import com.newleaf.app.android.victor.hall.discover.viewmodel.c;
import com.newleaf.app.android.victor.hall.seeall.SeeAllActivity;
import com.newleaf.app.android.victor.view.BookCoverView;
import com.newleaf.app.android.victor.view.HallSecondChannelTabViewV2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.ThreadPoolExecutor;
import kotlin.Lazy;
import kotlin.a;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class pt2 extends QuickMultiTypeViewHolderNoBinding {
    public final /* synthetic */ int a = 2;
    public final Object b;
    public final Object c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pt2(ds5 ds5Var, c cVar) {
        super(ds5Var, R.layout.item_discover_staggered_grid_tag_layout);
        cVar.getClass();
        this.b = cVar;
        this.c = a.b(new nt2(0));
    }

    public void a(BaseRecyclerViewRootViewHolder baseRecyclerViewRootViewHolder, hg4 hg4Var) {
        String title;
        baseRecyclerViewRootViewHolder.getClass();
        hg4Var.getClass();
        super.onBindViewHolder(baseRecyclerViewRootViewHolder, hg4Var);
        TextView textView = (TextView) baseRecyclerViewRootViewHolder.view(R.id.tv_title);
        HallBookBean hallBookBean = hg4Var.b;
        if (hallBookBean == null || (title = hallBookBean.getTitle()) == null) {
            title = "";
        }
        textView.setText(title);
        RecyclerView recyclerView = (RecyclerView) baseRecyclerViewRootViewHolder.view(R.id.rv_list);
        q adapter = recyclerView.getAdapter();
        q qVar = adapter;
        if (adapter == null) {
            ObservableListMultiTypeAdapter observableListMultiTypeAdapter = new ObservableListMultiTypeAdapter();
            observableListMultiTypeAdapter.register(ot2.class, (ItemViewDelegate) new p11(this, getMLifecycleOwner()));
            qVar = observableListMultiTypeAdapter;
        }
        if (qVar instanceof ObservableListMultiTypeAdapter) {
            List listA = hg4Var.a();
            List list = listA;
            ArrayList arrayList = new ArrayList(dd1.o(list, 10));
            Iterator it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(new ot2((TagBean) it.next(), hg4Var.c, hg4Var.f, hg4Var.d, hg4Var.a));
            }
            hya.r0((ObservableListMultiTypeAdapter) qVar, arrayList);
            Lazy lazy = ss2.a;
            ((ThreadPoolExecutor) ss2.a.getValue()).execute(new u11(listA, hg4Var, ((c) this.b).n, 7));
        }
        if (recyclerView.getAdapter() == null) {
            recyclerView.setAdapter(qVar);
        }
    }

    public void b(BaseRecyclerViewRootViewHolder baseRecyclerViewRootViewHolder, iq4 iq4Var) {
        iq4 iq4Var2;
        baseRecyclerViewRootViewHolder.getClass();
        iq4Var.getClass();
        HallSecondChannelTabViewV2 hallSecondChannelTabViewV2 = (HallSecondChannelTabViewV2) this.b;
        ObservableListMultiTypeAdapter observableListMultiTypeAdapter = (ObservableListMultiTypeAdapter) this.c;
        int i2 = HallSecondChannelTabViewV2.f2368h;
        TextView textView = (TextView) baseRecyclerViewRootViewHolder.view(R.id.tv_tab);
        ImageView imageView = (ImageView) baseRecyclerViewRootViewHolder.view(R.id.iv_tab);
        String itemName = iq4Var.getItemName();
        if (itemName == null) {
            itemName = "";
        }
        textView.setText(itemName);
        String itemName2 = iq4Var.getItemName();
        int i3 = 0;
        textView.setVisibility((itemName2 == null || itemName2.length() == 0) ? 8 : 0);
        Object obj = new Object();
        imageView.setTag(obj);
        imageView.setImageDrawable(null);
        imageView.setVisibility(8);
        HallSecondChannelTabViewV2.d(baseRecyclerViewRootViewHolder, iq4Var);
        String itemPicture = iq4Var.getItemPicture();
        if (itemPicture == null || itemPicture.length() == 0) {
            iq4Var2 = iq4Var;
        } else {
            String itemPicture2 = iq4Var.getItemPicture();
            iq4Var2 = iq4Var;
            sk skVar = new sk(imageView, obj, textView, hallSecondChannelTabViewV2, iq4Var2);
            Set set = x94.a;
            Context context = hallSecondChannelTabViewV2.getContext();
            context.getClass();
            x94.n(context, itemPicture2, new wf4(skVar, i3), 8);
        }
        baseRecyclerViewRootViewHolder.itemView.setOnClickListener(new ju2(hallSecondChannelTabViewV2, observableListMultiTypeAdapter, baseRecyclerViewRootViewHolder, iq4Var2));
    }

    public void c(BaseRecyclerViewRootViewHolder baseRecyclerViewRootViewHolder, HallBookBean hallBookBean) {
        baseRecyclerViewRootViewHolder.getClass();
        hallBookBean.getClass();
        super.onBindViewHolder(baseRecyclerViewRootViewHolder, hallBookBean);
        BookCoverView bookCoverView = (BookCoverView) baseRecyclerViewRootViewHolder.view(R.id.book_cover_view);
        BookCoverView.u(bookCoverView, hallBookBean, false, false, R.drawable.bg_rs_fills_backgrounds_bg_2_r12, 6);
        bookCoverView.w(hallBookBean.getBook_type(), hallBookBean.getRead_count(), hallBookBean.getScore());
        goa.n(new ft6(this, 19, hallBookBean, baseRecyclerViewRootViewHolder), baseRecyclerViewRootViewHolder.itemView);
        ((Function2) this.c).invoke(hallBookBean, Integer.valueOf(getPosition(baseRecyclerViewRootViewHolder)));
    }

    @Override // com.newleaf.app.android.victor.base.multitype.ItemViewDelegate
    public void onBindViewHolder(c0 c0Var, Object obj, List list) {
        switch (this.a) {
            case 1:
                BaseRecyclerViewRootViewHolder baseRecyclerViewRootViewHolder = (BaseRecyclerViewRootViewHolder) c0Var;
                iq4 iq4Var = (iq4) obj;
                baseRecyclerViewRootViewHolder.getClass();
                iq4Var.getClass();
                list.getClass();
                if (!list.isEmpty()) {
                    HallSecondChannelTabViewV2.d(baseRecyclerViewRootViewHolder, iq4Var);
                } else {
                    super.onBindViewHolder(baseRecyclerViewRootViewHolder, iq4Var, list);
                }
                break;
            default:
                super.onBindViewHolder(c0Var, obj, list);
                break;
        }
    }

    @Override // com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolderNoBinding, com.newleaf.app.android.victor.base.multitype.ItemViewBinder
    public BaseRecyclerViewRootViewHolder onCreateViewHolder(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        switch (this.a) {
            case 0:
                layoutInflater.getClass();
                viewGroup.getClass();
                BaseRecyclerViewRootViewHolder baseRecyclerViewRootViewHolderOnCreateViewHolder = super.onCreateViewHolder(layoutInflater, viewGroup);
                RecyclerView recyclerView = (RecyclerView) baseRecyclerViewRootViewHolderOnCreateViewHolder.view(R.id.rv_list);
                recyclerView.setItemAnimator(null);
                recyclerView.setNestedScrollingEnabled(false);
                recyclerView.setRecycledViewPool((tp8) ((Lazy) this.c).getValue());
                recyclerView.setLayoutManager(new LinearLayoutManager(viewGroup.getContext()));
                recyclerView.addItemDecoration(new rl9(0, 0, goa.e(8.0f), true));
                return baseRecyclerViewRootViewHolderOnCreateViewHolder;
            default:
                return super.onCreateViewHolder(layoutInflater, viewGroup);
        }
    }

    public pt2(SeeAllActivity seeAllActivity, Function2 function2, Function2 function3) {
        super(seeAllActivity, R.layout.item_see_all_book_v2);
        this.b = function2;
        this.c = function3;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pt2(HallSecondChannelTabViewV2 hallSecondChannelTabViewV2, ObservableListMultiTypeAdapter observableListMultiTypeAdapter) {
        super(null, R.layout.item_discover_second_tab_v2_layout);
        this.b = hallSecondChannelTabViewV2;
        this.c = observableListMultiTypeAdapter;
    }

    @Override // com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolderNoBinding
    public final /* bridge */ /* synthetic */ void onBindViewHolder(BaseRecyclerViewRootViewHolder baseRecyclerViewRootViewHolder, Object obj) {
        switch (this.a) {
            case 0:
                a(baseRecyclerViewRootViewHolder, (hg4) obj);
                break;
            case 1:
                b(baseRecyclerViewRootViewHolder, (iq4) obj);
                break;
            default:
                c(baseRecyclerViewRootViewHolder, (HallBookBean) obj);
                break;
        }
    }

    @Override // com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolderNoBinding, com.newleaf.app.android.victor.base.multitype.ItemViewDelegate
    public final /* bridge */ /* synthetic */ void onBindViewHolder(c0 c0Var, Object obj) {
        switch (this.a) {
            case 0:
                a((BaseRecyclerViewRootViewHolder) c0Var, (hg4) obj);
                break;
            case 1:
                b((BaseRecyclerViewRootViewHolder) c0Var, (iq4) obj);
                break;
            default:
                c((BaseRecyclerViewRootViewHolder) c0Var, (HallBookBean) obj);
                break;
        }
    }

    @Override // com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolderNoBinding, com.newleaf.app.android.victor.base.multitype.ItemViewBinder
    public /* bridge */ /* synthetic */ c0 onCreateViewHolder(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        switch (this.a) {
            case 0:
                return onCreateViewHolder(layoutInflater, viewGroup);
            default:
                return super.onCreateViewHolder(layoutInflater, viewGroup);
        }
    }
}
