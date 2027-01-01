package defpackage;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.w;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.q;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.base.multitype.ItemViewDelegate;
import com.newleaf.app.android.victor.base.multitype.ObservableListMultiTypeAdapter;
import com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder2;
import com.newleaf.app.android.victor.hall.bean.HallBookBean;
import com.newleaf.app.android.victor.hall.bean.HallBookSeries;
import com.newleaf.app.android.victor.hall.discover.HallItemChange;
import com.newleaf.app.android.victor.hall.discover.viewmodel.c;
import com.newleaf.app.android.victor.hall.discover.viewmodel.f;
import com.newleaf.app.android.victor.player.bean.BookDetailSeriesItem;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.a;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class zs2 extends QuickMultiTypeViewHolder2 {
    public final c a;
    public final Lazy b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zs2(ds5 ds5Var, c cVar) {
        super(ds5Var, 0, R.layout.item_discover_staggered_grid_series_list_v2_layout);
        cVar.getClass();
        this.a = cVar;
        this.b = a.b(new b52(27));
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0048  */
    /* JADX WARN: Code duplicated, block: B:19:0x004e  */
    /* JADX WARN: Code duplicated, block: B:20:0x0053  */
    /* JADX WARN: Code duplicated, block: B:34:0x0073  */
    /* JADX WARN: Code duplicated, block: B:91:0x0120  */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder2
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final void onBindViewHolder(final QuickMultiTypeViewHolder2.Holder holder, f fVar) {
        String book_pic;
        HallBookBean book_info;
        String book_pic2;
        Object next;
        HallBookBean book_info2;
        String book_id;
        HallBookBean book_info3;
        holder.getClass();
        fVar.getClass();
        super.onBindViewHolder(holder, fVar);
        m85 m85Var = (m85) holder.getDataBinding();
        List listC = fVar.c();
        HallBookBean hallBookBean = fVar.b;
        String book_id2 = hallBookBean.getBook_id();
        if (book_id2.length() <= 0) {
            book_id2 = null;
        }
        if (book_id2 != null) {
            Iterator it = listC.iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                BookDetailSeriesItem bookDetailSeriesItem = (BookDetailSeriesItem) next;
                book_id = bookDetailSeriesItem.getBook_id();
                if (book_id == null) {
                    book_info3 = bookDetailSeriesItem.getBook_info();
                    if (book_info3 != null) {
                        book_id = book_info3.getBook_id();
                    } else {
                        book_id = null;
                    }
                } else {
                    if (book_id.length() <= 0) {
                        book_id = null;
                    }
                    if (book_id == null) {
                        book_info3 = bookDetailSeriesItem.getBook_info();
                        if (book_info3 != null) {
                            book_id = book_info3.getBook_id();
                        } else {
                            book_id = null;
                        }
                    }
                }
            } while (!Intrinsics.b(book_id, book_id2));
            BookDetailSeriesItem bookDetailSeriesItem2 = (BookDetailSeriesItem) next;
            if (bookDetailSeriesItem2 == null || (book_info2 = bookDetailSeriesItem2.getBook_info()) == null || (book_pic = book_info2.getBook_pic()) == null || book_pic.length() <= 0) {
                book_pic = null;
            }
        } else {
            book_pic = null;
        }
        if (book_pic == null) {
            BookDetailSeriesItem bookDetailSeriesItem3 = (BookDetailSeriesItem) CollectionsKt.firstOrNull(listC);
            if (bookDetailSeriesItem3 == null || (book_info = bookDetailSeriesItem3.getBook_info()) == null || (book_pic2 = book_info.getBook_pic()) == null) {
                book_pic = null;
            } else {
                if (book_pic2.length() <= 0) {
                    book_pic2 = null;
                }
                book_pic = book_pic2;
            }
            if (book_pic == null && ((book_pic = hallBookBean.getBook_pic()) == null || book_pic.length() <= 0)) {
                book_pic = null;
            }
        }
        hw6.L(m85Var, book_pic);
        RecyclerView recyclerView = m85Var.s;
        AppCompatTextView appCompatTextView = m85Var.u;
        HallBookSeries series = hallBookBean.getSeries();
        String name = series != null ? series.getName() : null;
        if (name == null) {
            name = "";
        }
        appCompatTextView.setText(name);
        final int i2 = 0;
        goa.n(new Function0(this) { // from class: xs2
            public final /* synthetic */ zs2 b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i3 = i2;
                QuickMultiTypeViewHolder2.Holder holder2 = holder;
                zs2 zs2Var = this.b;
                switch (i3) {
                    case 0:
                        zs2Var.c(holder2);
                        zs2Var.b(holder2);
                        break;
                    default:
                        zs2Var.c(holder2);
                        zs2Var.b(holder2);
                        break;
                }
                return Unit.a;
            }
        }, appCompatTextView);
        AppCompatTextView appCompatTextView2 = m85Var.t;
        appCompatTextView2.getClass();
        HallBookSeries series2 = hallBookBean.getSeries();
        appCompatTextView2.setVisibility((series2 != null ? series2.getCount() : 0) > 3 ? 0 : 8);
        final int i3 = 1;
        goa.n(new Function0(this) { // from class: xs2
            public final /* synthetic */ zs2 b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i4 = i3;
                QuickMultiTypeViewHolder2.Holder holder2 = holder;
                zs2 zs2Var = this.b;
                switch (i4) {
                    case 0:
                        zs2Var.c(holder2);
                        zs2Var.b(holder2);
                        break;
                    default:
                        zs2Var.c(holder2);
                        zs2Var.b(holder2);
                        break;
                }
                return Unit.a;
            }
        }, appCompatTextView2);
        Object tag = recyclerView.getTag(R.id.key_tag_series_book_list_child_binder);
        ys2 ys2Var = tag instanceof ys2 ? (ys2) tag : null;
        if (ys2Var != null) {
            HallBookSeries series3 = hallBookBean.getSeries();
            String sort_name = series3 != null ? series3.getSort_name() : null;
            String str = sort_name != null ? sort_name : "";
            String str2 = ys2Var.b;
            boolean z = (str2 == null || str2.equals(str)) ? false : true;
            ys2Var.b = str;
            i3 = !z ? 0 : 1;
        }
        if (ys2Var != null) {
            ys2Var.a = fVar;
        }
        q adapter = recyclerView.getAdapter();
        ObservableListMultiTypeAdapter observableListMultiTypeAdapter = adapter instanceof ObservableListMultiTypeAdapter ? (ObservableListMultiTypeAdapter) adapter : null;
        if (observableListMultiTypeAdapter != null) {
            hya.r0(observableListMultiTypeAdapter, fVar.c());
        }
        if (i3 != 0 && observableListMultiTypeAdapter != null) {
            ObservableListMultiTypeAdapter observableListMultiTypeAdapter2 = observableListMultiTypeAdapter.getItemCount() > 0 ? observableListMultiTypeAdapter : null;
            if (observableListMultiTypeAdapter2 != null) {
                observableListMultiTypeAdapter2.notifyItemRangeChanged(0, observableListMultiTypeAdapter2.getItemCount(), new kf4(bg9.a(HallItemChange.TITLE)));
            }
        }
        c cVar = this.a;
        fVar.a(cVar.n, cVar.s(), getMLifecycleOwner());
    }

    /* JADX WARN: Code duplicated, block: B:4:0x0008  */
    public final void b(QuickMultiTypeViewHolder2.Holder holder) {
        f fVar;
        w wVar;
        w wVarH;
        int position = getPosition(holder);
        if (position == -1) {
            fVar = null;
        } else {
            Object objR = CollectionsKt.R(position, getAdapter().getItems());
            if (objR instanceof f) {
                fVar = (f) objR;
            } else {
                fVar = null;
            }
        }
        if (fVar == null) {
            return;
        }
        ds5 mLifecycleOwner = getMLifecycleOwner();
        if (mLifecycleOwner == null || (wVarH = goa.h(mLifecycleOwner)) == null) {
            Context context = holder.itemView.getContext();
            context.getClass();
            FragmentActivity fragmentActivityC = goa.c(context);
            w supportFragmentManager = fragmentActivityC != null ? fragmentActivityC.getSupportFragmentManager() : null;
            if (supportFragmentManager == null) {
                return;
            } else {
                wVar = supportFragmentManager;
            }
        } else {
            wVar = wVarH;
        }
        ds5 mLifecycleOwner2 = getMLifecycleOwner();
        if (mLifecycleOwner2 == null) {
            Context context2 = holder.itemView.getContext();
            context2.getClass();
            mLifecycleOwner2 = goa.c(context2);
            if (mLifecycleOwner2 == null) {
                return;
            }
        }
        ds5 ds5Var = mLifecycleOwner2;
        c cVar = this.a;
        int i2 = cVar.n;
        Context context3 = holder.itemView.getContext();
        context3.getClass();
        com.newleaf.app.android.victor.hall.series.a.a(context3, wVar, ds5Var, fVar.c, fVar.d, i2, cVar.s(), fVar.b());
    }

    /* JADX WARN: Code duplicated, block: B:4:0x0008  */
    public final void c(QuickMultiTypeViewHolder2.Holder holder) {
        f fVar;
        HallBookBean hallBookBean;
        int position = getPosition(holder);
        String book_id = null;
        if (position == -1) {
            fVar = null;
        } else {
            Object objR = CollectionsKt.R(position, getAdapter().getItems());
            if (objR instanceof f) {
                fVar = (f) objR;
            } else {
                fVar = null;
            }
        }
        LinkedHashMap linkedHashMapN = v10.n("_scene_name", "main_scene", "_page_name", "discover");
        linkedHashMapN.put("_element_name", "explore_more");
        if (fVar != null && (hallBookBean = fVar.b) != null) {
            book_id = hallBookBean.getBook_id();
        }
        if (book_id == null) {
            book_id = "";
        }
        linkedHashMapN.put("_story_id", book_id);
        linkedHashMapN.put("shelf_id", Integer.valueOf(fVar != null ? fVar.c : 0));
        linkedHashMapN.put("sort_type", 0);
        com.newleaf.app.android.victor.report.kissreport.c cVar = lt8.a;
        cVar.getClass();
        cVar.I("m_widget_click", "", linkedHashMapN);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder2, com.newleaf.app.android.victor.base.multitype.ItemViewBinder
    public final QuickMultiTypeViewHolder2.Holder onCreateViewHolder(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        layoutInflater.getClass();
        viewGroup.getClass();
        QuickMultiTypeViewHolder2.Holder holderOnCreateViewHolder = super.onCreateViewHolder(layoutInflater, viewGroup);
        ys2 ys2Var = new ys2(this, getMLifecycleOwner());
        ConstraintLayout constraintLayout = ((m85) holderOnCreateViewHolder.getDataBinding()).q;
        constraintLayout.getClass();
        u8b.r(goa.e(12.0f), constraintLayout);
        RecyclerView recyclerView = ((m85) holderOnCreateViewHolder.getDataBinding()).s;
        recyclerView.setItemAnimator(null);
        recyclerView.setNestedScrollingEnabled(false);
        recyclerView.setRecycledViewPool((tp8) this.b.getValue());
        recyclerView.setLayoutManager(new LinearLayoutManager(viewGroup.getContext()));
        lb0.Y(recyclerView, new ql9(0, goa.e(4.0f), 0, 0, 0, 0, cd1.e(0), 61));
        ObservableListMultiTypeAdapter observableListMultiTypeAdapter = new ObservableListMultiTypeAdapter();
        observableListMultiTypeAdapter.register(BookDetailSeriesItem.class, (ItemViewDelegate) ys2Var);
        recyclerView.setAdapter(observableListMultiTypeAdapter);
        recyclerView.setTag(R.id.key_tag_series_book_list_child_binder, ys2Var);
        return holderOnCreateViewHolder;
    }
}
