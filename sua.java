package defpackage;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.c0;
import androidx.recyclerview.widget.q;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.base.multitype.ItemViewDelegate;
import com.newleaf.app.android.victor.base.multitype.ObservableListMultiTypeAdapter;
import com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder2;
import com.newleaf.app.android.victor.player.bean.ButtonBean;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class sua extends QuickMultiTypeViewHolder2 {
    public final hc a;
    public final /* synthetic */ ds5 b;
    public final /* synthetic */ ArrayList c;
    public final /* synthetic */ int d;
    public final /* synthetic */ String e;
    public final /* synthetic */ boolean f;
    public final /* synthetic */ Function0 g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f4150h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ Function0 f4151i;
    public final /* synthetic */ Function0 j;
    public final /* synthetic */ Function0 k;
    public final /* synthetic */ Function1 l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sua(ds5 ds5Var, ArrayList arrayList, int i2, String str, boolean z, Function0 function0, int i3, Function0 function1, Function0 function2, Function0 function3, Function1 function4) {
        super(ds5Var, 0, R.layout.item_layout_unlock_panel);
        this.b = ds5Var;
        this.c = arrayList;
        this.d = i2;
        this.e = str;
        this.f = z;
        this.g = function0;
        this.f4150h = i3;
        this.f4151i = function1;
        this.j = function2;
        this.k = function3;
        this.l = function4;
        this.a = new hc(ds5Var);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder2
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final void onBindViewHolder(QuickMultiTypeViewHolder2.Holder holder, bta btaVar) {
        holder.getClass();
        btaVar.getClass();
        super.onBindViewHolder(holder, btaVar);
        b(holder);
        RecyclerView recyclerView = ((ma5) holder.getDataBinding()).s;
        ObservableListMultiTypeAdapter observableListMultiTypeAdapter = new ObservableListMultiTypeAdapter(this.c);
        observableListMultiTypeAdapter.register(ButtonBean.class, (ItemViewDelegate) ll4.M(this.b, this.a, this.g, false, this.f4150h, this.f4151i, this.j, null, this.k, null, null, null, 7456));
        recyclerView.setAdapter(observableListMultiTypeAdapter);
        ((ma5) holder.getDataBinding()).q.setChecked(this.d == 1);
        ((ma5) holder.getDataBinding()).q.setText(this.e);
        CheckBox checkBox = ((ma5) holder.getDataBinding()).q;
        checkBox.getClass();
        checkBox.setVisibility(this.f ? 0 : 8);
        ((ma5) holder.getDataBinding()).q.setOnCheckedChangeListener(new g61(this.l, 8));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void b(QuickMultiTypeViewHolder2.Holder holder) {
        holder.getClass();
        TextView textView = ((ma5) holder.getDataBinding()).t;
        textView.getClass();
        textView.setVisibility(8);
        TextView textView2 = ((ma5) holder.getDataBinding()).u;
        textView2.getClass();
        textView2.setVisibility(8);
        ImageView imageView = ((ma5) holder.getDataBinding()).r;
        imageView.getClass();
        imageView.setVisibility(8);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.newleaf.app.android.victor.base.multitype.ItemViewDelegate
    public final void onBindViewHolder(c0 c0Var, Object obj, List list) {
        q adapter;
        QuickMultiTypeViewHolder2.Holder holder = (QuickMultiTypeViewHolder2.Holder) c0Var;
        bta btaVar = (bta) obj;
        holder.getClass();
        btaVar.getClass();
        list.getClass();
        if (list.isEmpty()) {
            super.onBindViewHolder(holder, btaVar, list);
            return;
        }
        for (Object obj2 : list) {
            if (Intrinsics.b(obj2, 0)) {
                b(holder);
            } else if (Intrinsics.b(obj2, 1) && (adapter = ((ma5) holder.getDataBinding()).s.getAdapter()) != null) {
                adapter.notifyItemRangeChanged(0, adapter.getItemCount(), 1);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder2, com.newleaf.app.android.victor.base.multitype.ItemViewBinder
    public final QuickMultiTypeViewHolder2.Holder onCreateViewHolder(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        layoutInflater.getClass();
        viewGroup.getClass();
        QuickMultiTypeViewHolder2.Holder holderOnCreateViewHolder = super.onCreateViewHolder(layoutInflater, viewGroup);
        ((ma5) holderOnCreateViewHolder.getDataBinding()).s.setItemAnimator(null);
        ((ma5) holderOnCreateViewHolder.getDataBinding()).s.addItemDecoration(new rl9(0, 0, goa.e(12.0f), true));
        ((ma5) holderOnCreateViewHolder.getDataBinding()).s.setLayoutManager(new LinearLayoutManager(viewGroup.getContext()));
        return holderOnCreateViewHolder;
    }
}
