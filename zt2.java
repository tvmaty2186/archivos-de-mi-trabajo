package defpackage;

import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.q;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.base.multitype.BaseRecyclerViewRootViewHolder;
import com.newleaf.app.android.victor.base.multitype.ItemViewDelegate;
import com.newleaf.app.android.victor.base.multitype.ObservableListMultiTypeAdapter;
import com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolderNoBinding;
import com.newleaf.app.android.victor.hall.bean.HallBookBean;
import com.newleaf.app.android.victor.hall.discover.viewmodel.c;
import com.newleaf.app.android.victor.hall.discover.viewmodel.d;
import com.newleaf.app.android.victor.view.CustomBackgroundLinearDrawable$Angle;
import java.text.NumberFormat;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import kotlin.Lazy;
import kotlin.a;
import kotlin.collections.EmptyList;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class zt2 extends QuickMultiTypeViewHolderNoBinding {
    public static final int d = Color.parseColor("#292929");
    public static final int e = Color.parseColor("#4D790E0E");
    public static final int f = Color.parseColor("#FFA99D");
    public static final int g = Color.parseColor("#CCFF472D");

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final int f4768h = Color.parseColor("#990F19");

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final int f4769i = Color.parseColor("#E52E2E");
    public static final int j = Color.parseColor("#EB4C46");
    public final c a;
    public final NumberFormat b;
    public final Lazy c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zt2(ds5 ds5Var, c cVar) {
        super(ds5Var, R.layout.item_discover_staggered_grid_ranking_layout);
        cVar.getClass();
        this.a = cVar;
        NumberFormat numberInstance = NumberFormat.getNumberInstance(Locale.US);
        numberInstance.getClass();
        this.b = numberInstance;
        this.c = a.b(new nt2(2));
    }

    @Override // com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolderNoBinding
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final void onBindViewHolder(BaseRecyclerViewRootViewHolder baseRecyclerViewRootViewHolder, d dVar) {
        String title;
        List<HallBookBean> rank_list;
        baseRecyclerViewRootViewHolder.getClass();
        dVar.getClass();
        super.onBindViewHolder(baseRecyclerViewRootViewHolder, dVar);
        HallBookBean hallBookBean = dVar.b;
        TextView textView = (TextView) baseRecyclerViewRootViewHolder.view(R.id.tv_title);
        if (hallBookBean == null || (title = hallBookBean.getTitle()) == null) {
            title = "";
        }
        textView.setText(title);
        RecyclerView recyclerView = (RecyclerView) baseRecyclerViewRootViewHolder.view(R.id.rv_list);
        q adapter = recyclerView.getAdapter();
        q qVar = adapter;
        if (adapter == null) {
            ObservableListMultiTypeAdapter observableListMultiTypeAdapter = new ObservableListMultiTypeAdapter();
            observableListMultiTypeAdapter.register(HallBookBean.class, (ItemViewDelegate) new yt2(this, dVar, getMLifecycleOwner()));
            qVar = observableListMultiTypeAdapter;
        }
        if (qVar instanceof ObservableListMultiTypeAdapter) {
            ObservableListMultiTypeAdapter observableListMultiTypeAdapter2 = (ObservableListMultiTypeAdapter) qVar;
            int iFirstIndexOf = observableListMultiTypeAdapter2.getTypes().firstIndexOf(HallBookBean.class);
            yt2 yt2Var = null;
            if (iFirstIndexOf >= 0) {
                ItemViewDelegate delegate = observableListMultiTypeAdapter2.getTypes().getType(iFirstIndexOf).getDelegate();
                if (delegate instanceof yt2) {
                    yt2Var = (yt2) delegate;
                }
            }
            if (yt2Var != null) {
                yt2Var.a = dVar;
            }
            if (hallBookBean == null || (rank_list = hallBookBean.getRank_list()) == null) {
                rank_list = EmptyList.INSTANCE;
            }
            hya.s0(observableListMultiTypeAdapter2, rank_list);
        }
        if (recyclerView.getAdapter() == null) {
            recyclerView.setAdapter(qVar);
        }
        goa.n(new pe(dVar, hallBookBean, baseRecyclerViewRootViewHolder, this, 5), baseRecyclerViewRootViewHolder.view(R.id.tv_button));
        c cVar = this.a;
        dVar.a(cVar.n, cVar.s(), getMLifecycleOwner());
    }

    @Override // com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolderNoBinding, com.newleaf.app.android.victor.base.multitype.ItemViewBinder
    public final BaseRecyclerViewRootViewHolder onCreateViewHolder(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        layoutInflater.getClass();
        viewGroup.getClass();
        BaseRecyclerViewRootViewHolder baseRecyclerViewRootViewHolderOnCreateViewHolder = super.onCreateViewHolder(layoutInflater, viewGroup);
        RecyclerView recyclerView = (RecyclerView) baseRecyclerViewRootViewHolderOnCreateViewHolder.view(R.id.rv_list);
        recyclerView.setItemAnimator(null);
        recyclerView.setNestedScrollingEnabled(false);
        recyclerView.setRecycledViewPool((tp8) this.c.getValue());
        recyclerView.setLayoutManager(new LinearLayoutManager(viewGroup.getContext()));
        recyclerView.addItemDecoration(new rl9(0, 0, goa.e(8.0f), true));
        w34.J((TextView) baseRecyclerViewRootViewHolderOnCreateViewHolder.view(R.id.tv_title), new String[]{"#EFDCB2", "#FFEDAF", "#D7A455"}, 1);
        View view = baseRecyclerViewRootViewHolderOnCreateViewHolder.itemView;
        ArrayList arrayListK = cd1.k(new qx1(d, 1.0f));
        CustomBackgroundLinearDrawable$Angle customBackgroundLinearDrawable$Angle = CustomBackgroundLinearDrawable$Angle.LEFT_TOP_TO_RIGHT_BOTTOM;
        rx1 rx1Var = new rx1(arrayListK, customBackgroundLinearDrawable$Angle);
        ArrayList arrayListK2 = cd1.k(new qx1(e, 0.2f), new qx1(0, 0.8f));
        CustomBackgroundLinearDrawable$Angle customBackgroundLinearDrawable$Angle2 = CustomBackgroundLinearDrawable$Angle.RIGHT_BOTTOM_TO_LEFT_TOP;
        view.setBackground(new xx1(cd1.k(rx1Var, new rx1(arrayListK2, customBackgroundLinearDrawable$Angle2)), z69.b(4.0f), new rx1(cd1.k(new qx1(f, 0.0f), new qx1(g, 0.05f), new qx1(0, 0.2f)), customBackgroundLinearDrawable$Angle2), z69.b(0.5f), 0.0f, null, 0.0f, 0.0f, 496));
        ((TextView) baseRecyclerViewRootViewHolderOnCreateViewHolder.view(R.id.tv_button)).setBackground(new xx1(cd1.k(new rx1(cd1.k(new qx1(f4768h, 0.0f), new qx1(f4769i, 1.0f)), customBackgroundLinearDrawable$Angle)), z69.b(4.0f), new rx1(cd1.k(new qx1(j, 0.0f), new qx1(0, 0.5f)), customBackgroundLinearDrawable$Angle2), z69.b(0.5f), 0.0f, null, 0.0f, 0.0f, 496));
        return baseRecyclerViewRootViewHolderOnCreateViewHolder;
    }
}
