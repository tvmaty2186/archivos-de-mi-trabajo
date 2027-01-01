package defpackage;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.c0;
import androidx.recyclerview.widget.q;
import com.cms.ad.sdk.cache.SubSlotAdStatusManager;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.base.multitype.ItemViewDelegate;
import com.newleaf.app.android.victor.base.multitype.ObservableListMultiTypeAdapter;
import com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder2;
import com.newleaf.app.android.victor.hall.bean.HallBookShelf;
import com.newleaf.app.android.victor.hall.bean.SeriesCombineInfo;
import com.newleaf.app.android.victor.hall.discover.newhall.viewmodel.c;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class yq2 extends QuickMultiTypeViewHolder2 {
    public final c a;

    public yq2(ds5 ds5Var, c cVar) {
        super(ds5Var, 0, R.layout.view_item_hall_plant_grass_series_list_layout);
        this.a = cVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder2
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final void onBindViewHolder(QuickMultiTypeViewHolder2.Holder holder, zq2 zq2Var) {
        holder.getClass();
        zq2Var.getClass();
        w9b w9bVar = (w9b) holder.getDataBinding();
        TextView textView = w9bVar.t;
        LinearLayout linearLayout = w9bVar.r;
        HallBookShelf hallBookShelf = zq2Var.b;
        String bookshelf_name = hallBookShelf.getBookshelf_name();
        if (bookshelf_name == null) {
            bookshelf_name = "";
        }
        textView.setText(bookshelf_name);
        if (hallBookShelf.getOpenSeeAll() == 1) {
            linearLayout.getClass();
            linearLayout.setVisibility(0);
            goa.n(new gr1(6, zq2Var, w9bVar), linearLayout);
        } else {
            linearLayout.getClass();
            linearLayout.setVisibility(8);
            linearLayout.setOnClickListener(null);
        }
        q adapter = ((w9b) holder.getDataBinding()).s.getAdapter();
        ObservableListMultiTypeAdapter observableListMultiTypeAdapter = adapter instanceof ObservableListMultiTypeAdapter ? (ObservableListMultiTypeAdapter) adapter : null;
        if (observableListMultiTypeAdapter == null) {
            return;
        }
        ((w9b) holder.getDataBinding()).s.setTag(zq2Var);
        c cVar = this.a;
        String strValueOf = String.valueOf(cVar.n);
        String strS = cVar.s();
        strValueOf.getClass();
        ArrayList arrayList = zq2Var.f;
        if (arrayList == null) {
            ArrayList arrayListE = zq2Var.e();
            ArrayList arrayList2 = new ArrayList(dd1.o(arrayListE, 10));
            int size = arrayListE.size();
            int i2 = 0;
            int i3 = 0;
            while (i2 < size) {
                Object obj = arrayListE.get(i2);
                int i4 = i2 + 1;
                int i5 = i3 + 1;
                if (i3 < 0) {
                    cd1.n();
                    throw null;
                }
                arrayList2.add(new hr7("discover", i3, zq2Var.c, Integer.valueOf(zq2Var.d), Integer.valueOf(hallBookShelf.getBs_id()), strValueOf, strS, (SeriesCombineInfo) obj));
                i2 = i4;
                i3 = i5;
            }
            zq2Var.f = arrayList2;
            arrayList = arrayList2;
        }
        if (hya.r0(observableListMultiTypeAdapter, arrayList)) {
            return;
        }
        ArrayList arrayListE2 = zq2Var.e();
        ArrayList arrayList3 = new ArrayList();
        int size2 = arrayListE2.size();
        int i6 = 0;
        while (i6 < size2) {
            Object obj2 = arrayListE2.get(i6);
            i6++;
            String id = ((SeriesCombineInfo) obj2).getId();
            if (id != null) {
                arrayList3.add(id);
            }
        }
        observableListMultiTypeAdapter.notifyItemRangeChanged(0, observableListMultiTypeAdapter.getItemCount(), new sr7(CollectionsKt.t0(arrayList3)));
    }

    public final void b(String str, hr7 hr7Var) {
        String id = hr7Var.f2952h.getId();
        if (id == null) {
            id = "";
        }
        String str2 = id;
        Integer num = hr7Var.d;
        int iIntValue = num != null ? num.intValue() : 0;
        int i2 = this.a.n;
        Integer num2 = hr7Var.e;
        ql4.K(str, 1, iIntValue, i2, num2 != null ? num2.intValue() : 0, "discover", str2, hr7Var.f2952h.getAuditStatus(), null, 528, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.newleaf.app.android.victor.base.multitype.ItemViewDelegate
    public final void onBindViewHolder(c0 c0Var, Object obj, List list) {
        QuickMultiTypeViewHolder2.Holder holder = (QuickMultiTypeViewHolder2.Holder) c0Var;
        zq2 zq2Var = (zq2) obj;
        holder.getClass();
        zq2Var.getClass();
        list.getClass();
        if (!list.isEmpty()) {
            List list2 = list;
            if (!(list2 instanceof Collection) || !list2.isEmpty()) {
                Iterator it = list2.iterator();
                while (it.hasNext()) {
                    if (!(it.next() instanceof sr7)) {
                    }
                }
            }
            ArrayList arrayList = new ArrayList();
            for (Object obj2 : list2) {
                if (obj2 instanceof sr7) {
                    arrayList.add(obj2);
                }
            }
            ArrayList arrayList2 = new ArrayList();
            int size = arrayList.size();
            int i2 = 0;
            int i3 = 0;
            while (i3 < size) {
                Object obj3 = arrayList.get(i3);
                i3++;
                hd1.s(((sr7) obj3).a, arrayList2);
            }
            Set setT0 = CollectionsKt.t0(arrayList2);
            q adapter = ((w9b) holder.getDataBinding()).s.getAdapter();
            ObservableListMultiTypeAdapter observableListMultiTypeAdapter = adapter instanceof ObservableListMultiTypeAdapter ? (ObservableListMultiTypeAdapter) adapter : null;
            if (observableListMultiTypeAdapter == null) {
                return;
            }
            for (Object obj4 : observableListMultiTypeAdapter.getItems()) {
                int i4 = i2 + 1;
                if (i2 < 0) {
                    cd1.n();
                    throw null;
                }
                hr7 hr7Var = obj4 instanceof hr7 ? (hr7) obj4 : null;
                if (hr7Var != null && CollectionsKt.H(setT0, hr7Var.f2952h.getId())) {
                    observableListMultiTypeAdapter.notifyItemChanged(i2, new sr7(setT0));
                }
                i2 = i4;
            }
            return;
        }
        onBindViewHolder(holder, zq2Var);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder2, com.newleaf.app.android.victor.base.multitype.ItemViewBinder
    public final QuickMultiTypeViewHolder2.Holder onCreateViewHolder(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        layoutInflater.getClass();
        viewGroup.getClass();
        QuickMultiTypeViewHolder2.Holder holderOnCreateViewHolder = super.onCreateViewHolder(layoutInflater, viewGroup);
        View view = ((w9b) holderOnCreateViewHolder.getDataBinding()).d;
        view.getClass();
        u8b.t(view);
        ((w9b) holderOnCreateViewHolder.getDataBinding()).q.setImageResource(R.drawable.ic_chevron_right_16);
        ((w9b) holderOnCreateViewHolder.getDataBinding()).q.setScaleX(ji1.x() ? -1.0f : 1.0f);
        RecyclerView recyclerView = ((w9b) holderOnCreateViewHolder.getDataBinding()).s;
        recyclerView.getClass();
        final int i2 = 0;
        final int i3 = 1;
        yr7 yr7VarL = ql4.L(getMLifecycleOwner(), 0, null, new Function1(this) { // from class: xq2
            public final /* synthetic */ yq2 b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i4 = i2;
                yq2 yq2Var = this.b;
                hr7 hr7Var = (hr7) obj;
                switch (i4) {
                    case 0:
                        hr7Var.getClass();
                        String id = hr7Var.f2952h.getId();
                        if (id == null) {
                            id = "";
                        }
                        String str = hr7Var.e + SubSlotAdStatusManager.SPLIT_S + id;
                        if (id.length() > 0 && yq2Var.a.p.add(str)) {
                            yq2Var.b("show", hr7Var);
                        }
                        break;
                    default:
                        hr7Var.getClass();
                        yq2Var.b("click", hr7Var);
                        break;
                }
                return Unit.a;
            }
        }, new Function1(this) { // from class: xq2
            public final /* synthetic */ yq2 b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i4 = i3;
                yq2 yq2Var = this.b;
                hr7 hr7Var = (hr7) obj;
                switch (i4) {
                    case 0:
                        hr7Var.getClass();
                        String id = hr7Var.f2952h.getId();
                        if (id == null) {
                            id = "";
                        }
                        String str = hr7Var.e + SubSlotAdStatusManager.SPLIT_S + id;
                        if (id.length() > 0 && yq2Var.a.p.add(str)) {
                            yq2Var.b("show", hr7Var);
                        }
                        break;
                    default:
                        hr7Var.getClass();
                        yq2Var.b("click", hr7Var);
                        break;
                }
                return Unit.a;
            }
        }, 78);
        recyclerView.setItemAnimator(null);
        recyclerView.setNestedScrollingEnabled(false);
        recyclerView.setLayoutManager(new LinearLayoutManager(recyclerView.getContext()));
        ObservableListMultiTypeAdapter observableListMultiTypeAdapter = new ObservableListMultiTypeAdapter();
        observableListMultiTypeAdapter.register(hr7.class, (ItemViewDelegate) yr7VarL);
        recyclerView.setAdapter(observableListMultiTypeAdapter);
        recyclerView.addItemDecoration(new ql9(0, goa.e(12.0f), 0, 0, 0, 0, cd1.e(0), 61));
        return holderOnCreateViewHolder;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.newleaf.app.android.victor.base.multitype.ItemViewDelegate
    public final void onViewRecycled(c0 c0Var) {
        QuickMultiTypeViewHolder2.Holder holder = (QuickMultiTypeViewHolder2.Holder) c0Var;
        holder.getClass();
        w9b w9bVar = (w9b) holder.getDataBinding();
        w9bVar.r.setOnClickListener(null);
        w9bVar.s.setTag(null);
        super.onViewRecycled(holder);
    }
}
