package defpackage;

import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.q;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.base.multitype.ItemViewDelegate;
import com.newleaf.app.android.victor.base.multitype.ObservableListMultiTypeAdapter;
import com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder2;
import com.newleaf.app.android.victor.hall.bean.HallBookBean;
import com.newleaf.app.android.victor.vip.ComingSoonInfo;
import com.newleaf.app.android.victor.vip.v2.VipMainActivityV2;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import kotlin.collections.EmptyList;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class nh1 extends QuickMultiTypeViewHolder2 {
    public final int a;
    public final boolean b;
    public final bhb c;
    public final chb d;
    public int e;

    public nh1(VipMainActivityV2 vipMainActivityV2, int i2, bhb bhbVar, chb chbVar) {
        super(vipMainActivityV2, 0, R.layout.item_layout_vip_child_book_list);
        this.a = i2;
        this.b = true;
        this.c = bhbVar;
        this.d = chbVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder2
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final void onBindViewHolder(QuickMultiTypeViewHolder2.Holder holder, ComingSoonInfo comingSoonInfo) {
        holder.getClass();
        comingSoonInfo.getClass();
        super.onBindViewHolder(holder, comingSoonInfo);
        this.e = comingSoonInfo.getShelfId();
        ((oa5) holder.getDataBinding()).s.setText(comingSoonInfo.getTitle());
        q adapter = ((oa5) holder.getDataBinding()).r.getAdapter();
        ObservableListMultiTypeAdapter observableListMultiTypeAdapter = adapter instanceof ObservableListMultiTypeAdapter ? (ObservableListMultiTypeAdapter) adapter : null;
        if (observableListMultiTypeAdapter != null) {
            List<HallBookBean> list = comingSoonInfo.getList();
            if (list == null) {
                list = EmptyList.INSTANCE;
            }
            observableListMultiTypeAdapter.setItems(list);
            observableListMultiTypeAdapter.notifyItemRangeChanged(0, observableListMultiTypeAdapter.getItems().size());
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder2, com.newleaf.app.android.victor.base.multitype.ItemViewBinder
    public final QuickMultiTypeViewHolder2.Holder onCreateViewHolder(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        ViewGroup.LayoutParams layoutParams;
        layoutInflater.getClass();
        viewGroup.getClass();
        QuickMultiTypeViewHolder2.Holder holderOnCreateViewHolder = super.onCreateViewHolder(layoutInflater, viewGroup);
        if (this.b) {
            ConstraintLayout constraintLayout = ((oa5) holderOnCreateViewHolder.getDataBinding()).q;
            GradientDrawable gradientDrawable = new GradientDrawable();
            gradientDrawable.setCornerRadius(goa.e(4.0f));
            gradientDrawable.setColor(Color.parseColor("#1B120C"));
            constraintLayout.setBackground(gradientDrawable);
            TextView textView = ((oa5) holderOnCreateViewHolder.getDataBinding()).s;
            textView.getClass();
            uo5.a(textView);
            TextView textView2 = ((oa5) holderOnCreateViewHolder.getDataBinding()).s;
            textView2.getClass();
            w34.J(textView2, new String[]{"#F2CA91", "#FFF0DC", "#F2CA91"}, 0);
        } else {
            ((oa5) holderOnCreateViewHolder.getDataBinding()).q.setBackgroundResource(R.drawable.bg_141414_corner_4);
            TextView textView3 = ((oa5) holderOnCreateViewHolder.getDataBinding()).s;
            textView3.getClass();
            String str = uo5.d;
            ViewGroup.LayoutParams layoutParams2 = textView3.getLayoutParams();
            if (!(layoutParams2 instanceof ConstraintLayout.LayoutParams)) {
                layoutParams2 = null;
            }
            ConstraintLayout.LayoutParams layoutParams3 = (ConstraintLayout.LayoutParams) layoutParams2;
            if (layoutParams3 != null) {
                layoutParams3.v = uo5.c(str);
                layoutParams3.u = -1;
                layoutParams = layoutParams3;
            } else {
                ViewGroup.LayoutParams layoutParams4 = textView3.getLayoutParams();
                int i2 = layoutParams4 != null ? layoutParams4.width : 0;
                ViewGroup.LayoutParams layoutParams5 = textView3.getLayoutParams();
                Object[] objArr = {new ViewGroup.LayoutParams(i2, layoutParams5 != null ? layoutParams5.height : 0)};
                ArrayList arrayList = new ArrayList(1);
                arrayList.add(objArr[0].getClass());
                Class[] clsArr = (Class[]) arrayList.toArray(new Class[0]);
                Object objC = jl5.c(ConstraintLayout.LayoutParams.class.getDeclaredConstructor((Class[]) Arrays.copyOf(clsArr, clsArr.length)), true, objArr, 1);
                ConstraintLayout.LayoutParams layoutParams6 = (ConstraintLayout.LayoutParams) objC;
                layoutParams6.v = uo5.c(str);
                layoutParams6.u = -1;
                layoutParams = (ViewGroup.LayoutParams) objC;
            }
            textView3.setLayoutParams(layoutParams);
            ((oa5) holderOnCreateViewHolder.getDataBinding()).s.getPaint().setShader(null);
        }
        ((oa5) holderOnCreateViewHolder.getDataBinding()).r.setItemAnimator(null);
        RecyclerView recyclerView = ((oa5) holderOnCreateViewHolder.getDataBinding()).r;
        recyclerView.getClass();
        lb0.Y(recyclerView, new ql9(0, 0, goa.e(8.0f), 0, goa.e(16.0f), goa.e(16.0f), null, 75));
        ((oa5) holderOnCreateViewHolder.getDataBinding()).r.setLayoutManager(new LinearLayoutManager(viewGroup.getContext(), 0, false));
        RecyclerView recyclerView2 = ((oa5) holderOnCreateViewHolder.getDataBinding()).r;
        ObservableListMultiTypeAdapter observableListMultiTypeAdapter = new ObservableListMultiTypeAdapter();
        observableListMultiTypeAdapter.register(HallBookBean.class, (ItemViewDelegate) new mh1(this));
        recyclerView2.setAdapter(observableListMultiTypeAdapter);
        return holderOnCreateViewHolder;
    }
}
