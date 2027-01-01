package defpackage;

import android.os.Parcelable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.c0;
import androidx.recyclerview.widget.q;
import androidx.recyclerview.widget.v;
import com.bumptech.glide.a;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.base.multitype.BaseRecyclerViewRootViewHolder;
import com.newleaf.app.android.victor.base.multitype.ItemViewDelegate;
import com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolderNoBinding;
import com.newleaf.app.android.victor.hall.bean.HallBookBean;
import com.newleaf.app.android.victor.hall.discover.PvPage;
import com.newleaf.app.android.victor.hall.discover.newhall.viewmodel.c;
import com.newleaf.app.android.victor.util.ImageProcessOptions;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Set;
import java.util.concurrent.ExecutorService;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class td9 extends QuickMultiTypeViewHolderNoBinding {
    public final ds5 a;
    public final c b;
    public final LinkedHashMap c;
    public final int d;

    public td9(ds5 ds5Var, c cVar) {
        super(ds5Var, R.layout.item_series_season_shelf);
        this.a = ds5Var;
        this.b = cVar;
        this.c = new LinkedHashMap();
        this.d = z69.a(5.0f);
    }

    public static void a(BaseRecyclerViewRootViewHolder baseRecyclerViewRootViewHolder, pd9 pd9Var) {
        boolean zV = StringsKt.V(pd9Var.e);
        TextView textView = (TextView) baseRecyclerViewRootViewHolder.view(R.id.tv_shelf_name);
        textView.setText(pd9Var.e);
        textView.setVisibility(!zV ? 0 : 8);
        List list = pd9Var.f;
        boolean zIsEmpty = list.isEmpty();
        View view = baseRecyclerViewRootViewHolder.view(R.id.series_tags);
        view.setVisibility(!zIsEmpty ? 0 : 8);
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams == null) {
            j2b.o("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
            return;
        }
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        marginLayoutParams.topMargin = z69.a((zV || zIsEmpty) ? 0.0f : 8.0f);
        view.setLayoutParams(marginLayoutParams);
        View view2 = baseRecyclerViewRootViewHolder.view(R.id.rv_books);
        ViewGroup.LayoutParams layoutParams2 = view2.getLayoutParams();
        if (layoutParams2 == null) {
            j2b.o("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
            return;
        }
        ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams2;
        marginLayoutParams2.topMargin = z69.a((zV && zIsEmpty) ? 0.0f : 12.0f);
        view2.setLayoutParams(marginLayoutParams2);
        int i2 = 0;
        for (Object obj : cd1.i(Integer.valueOf(R.id.series_tag_first), Integer.valueOf(R.id.series_tag_second))) {
            int i3 = i2 + 1;
            if (i2 < 0) {
                cd1.n();
                throw null;
            }
            TextView textView2 = (TextView) baseRecyclerViewRootViewHolder.view(((Number) obj).intValue());
            String str = (String) CollectionsKt.R(i2, list);
            if (str == null) {
                str = "";
            }
            textView2.setText(str);
            textView2.setVisibility(i2 < list.size() ? 0 : 8);
            i2 = i3;
        }
        View view3 = baseRecyclerViewRootViewHolder.itemView;
        view3.getClass();
        b(view3, pd9Var);
    }

    public static void b(View view, pd9 pd9Var) {
        List list = pd9Var != null ? pd9Var.f : null;
        if (list == null) {
            list = EmptyList.INSTANCE;
        }
        int width = view.getWidth() - z69.a(32.0f);
        if (width <= 0) {
            return;
        }
        if (list.size() == 2) {
            width = (width - z69.a(4.0f)) / 2;
        }
        TextView textView = (TextView) view.findViewById(R.id.series_tag_first);
        if (textView.getMaxWidth() != width) {
            textView.setMaxWidth(width);
        }
        TextView textView2 = (TextView) view.findViewById(R.id.series_tag_second);
        if (textView2.getMaxWidth() != width) {
            textView2.setMaxWidth(width);
        }
    }

    public static void c(sd9 sd9Var, boolean z) {
        Integer numValueOf = Integer.valueOf(R.drawable.icon_poster_default);
        od9 od9Var = sd9Var.c;
        if (od9Var == null) {
            return;
        }
        String str = od9Var.c;
        ImageView imageView = (ImageView) sd9Var.view(R.id.iv_book_cover);
        if (imageView.getWidth() <= 0 || imageView.getHeight() <= 0) {
            return;
        }
        boolean zContains = false;
        boolean z2 = sd9Var.d && Intrinsics.b(sd9Var.e, str) && sd9Var.g == imageView.getWidth() && sd9Var.f4122h == imageView.getHeight();
        if (!z2 || z) {
            if (z2) {
                Set set = x94.a;
                if (!((str == null || str.length() == 0) ? false : x94.a.contains(str))) {
                    String str2 = sd9Var.f;
                    if (str2 != null && str2.length() != 0) {
                        zContains = x94.a.contains(str2);
                    }
                    if (!zContains) {
                        return;
                    }
                }
            }
            ImageProcessOptions imageProcessOptions = new ImageProcessOptions(Integer.valueOf(imageView.getWidth()), null, null, 6, null);
            sd9Var.d = true;
            sd9Var.e = str;
            sd9Var.f = qt4.a(str, imageProcessOptions);
            sd9Var.g = imageView.getWidth();
            sd9Var.f4122h = imageView.getHeight();
            if (str != null && !StringsKt.V(str)) {
                Set set2 = x94.a;
                x94.g(od9Var.c, imageView, numValueOf, numValueOf, null, new Pair(Integer.valueOf(imageView.getWidth()), Integer.valueOf(imageView.getHeight())), false, false, false, imageProcessOptions, 3920);
            } else {
                mv8 mv8VarE = a.e(imageView);
                mv8VarE.getClass();
                mv8VarE.l(new kv8(imageView));
                imageView.setImageResource(R.drawable.icon_poster_default);
            }
        }
    }

    @Override // com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolderNoBinding
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public final void onBindViewHolder(BaseRecyclerViewRootViewHolder baseRecyclerViewRootViewHolder, pd9 pd9Var) {
        baseRecyclerViewRootViewHolder.getClass();
        pd9Var.getClass();
        a(baseRecyclerViewRootViewHolder, pd9Var);
        String str = pd9Var.a;
        RecyclerView recyclerView = (RecyclerView) baseRecyclerViewRootViewHolder.view(R.id.rv_books);
        q adapter = recyclerView.getAdapter();
        adapter.getClass();
        rd9 rd9Var = (rd9) adapter;
        v layoutManager = recyclerView.getLayoutManager();
        layoutManager.getClass();
        LinearLayoutManager linearLayoutManager = (LinearLayoutManager) layoutManager;
        pd9 pd9Var2 = rd9Var.f4036i;
        boolean zB = Intrinsics.b(pd9Var2 != null ? pd9Var2.a : null, str);
        if (!zB) {
            f(recyclerView);
            recyclerView.stopScroll();
        }
        rd9Var.f4036i = pd9Var;
        rd9Var.l++;
        boolean zG = g(recyclerView);
        hya.r0(rd9Var, pd9Var.g);
        if (zG) {
            rd9Var.notifyItemRangeChanged(0, rd9Var.getItemCount(), k05.f3449h);
        }
        if (!zB) {
            Parcelable parcelable = (Parcelable) this.c.get(str);
            if (parcelable != null) {
                linearLayoutManager.onRestoreInstanceState(parcelable);
            } else {
                linearLayoutManager.scrollToPositionWithOffset(0, 0);
            }
        }
        q adapter2 = recyclerView.getAdapter();
        adapter2.getClass();
        rd9 rd9Var2 = (rd9) adapter2;
        int childCount = recyclerView.getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = recyclerView.getChildAt(i2);
            c0 childViewHolder = recyclerView.getChildViewHolder(childAt);
            sd9 sd9Var = childViewHolder instanceof sd9 ? (sd9) childViewHolder : null;
            if (sd9Var != null) {
                int childAdapterPosition = recyclerView.getChildAdapterPosition(childAt);
                Object objR = CollectionsKt.R(childAdapterPosition, rd9Var2.getItems());
                od9 od9Var = objR instanceof od9 ? (od9) objR : null;
                if (od9Var != null) {
                    od9 od9Var2 = sd9Var.c;
                    if (Intrinsics.b(od9Var2 != null ? od9Var2.b.getBook_id() : null, od9Var.b.getBook_id())) {
                        sd9Var.c = od9Var;
                        if (((ImageView) sd9Var.view(R.id.iv_book_cover)).isLayoutRequested()) {
                            sd9Var.f4123i = true;
                        } else {
                            sd9Var.f4123i = false;
                            c(sd9Var, true);
                        }
                        e(sd9Var, rd9Var2, od9Var, childAdapterPosition);
                    }
                }
            }
        }
    }

    public final void e(sd9 sd9Var, rd9 rd9Var, od9 od9Var, int i2) {
        pd9 pd9Var = rd9Var.f4036i;
        if (pd9Var != null && i2 >= 0) {
            String book_id = od9Var.b.getBook_id();
            if (sd9Var.j == rd9Var.l && Intrinsics.b(sd9Var.k, book_id) && sd9Var.l == i2) {
                return;
            }
            sd9Var.j = rd9Var.l;
            sd9Var.k = book_id;
            sd9Var.l = i2;
            HallBookBean hallBookBean = od9Var.b;
            String book_id2 = hallBookBean.getBook_id();
            if (book_id2 == null || StringsKt.V(book_id2) || i2 < 0) {
                return;
            }
            c cVar = this.b;
            int i3 = cVar.n;
            String strS = cVar.s();
            Integer numQ = cVar.q();
            ExecutorService executorService = od8.a;
            od8.b(PvPage.Discover, i3, strS, this.a, new xd0(i2, hallBookBean, pd9Var, i3, numQ, strS, 5), 16);
        }
    }

    public final void f(RecyclerView recyclerView) {
        pd9 pd9Var;
        Parcelable parcelableOnSaveInstanceState;
        q adapter = recyclerView.getAdapter();
        rd9 rd9Var = adapter instanceof rd9 ? (rd9) adapter : null;
        if (rd9Var == null || (pd9Var = rd9Var.f4036i) == null) {
            return;
        }
        String str = pd9Var.a;
        v layoutManager = recyclerView.getLayoutManager();
        if (layoutManager == null || (parcelableOnSaveInstanceState = layoutManager.onSaveInstanceState()) == null) {
            return;
        }
        this.c.put(str, parcelableOnSaveInstanceState);
    }

    public final boolean g(RecyclerView recyclerView) {
        q adapter = recyclerView.getAdapter();
        adapter.getClass();
        rd9 rd9Var = (rd9) adapter;
        int iE = hf4.e();
        int width = (((recyclerView.getWidth() - recyclerView.getPaddingStart()) - recyclerView.getPaddingEnd()) - ((iE - 1) * this.d)) / iE;
        if (width <= 0 || width == rd9Var.j) {
            return false;
        }
        rd9Var.j = width;
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0051  */
    @Override // com.newleaf.app.android.victor.base.multitype.ItemViewDelegate
    public final void onBindViewHolder(c0 c0Var, Object obj, List list) {
        BaseRecyclerViewRootViewHolder baseRecyclerViewRootViewHolder = (BaseRecyclerViewRootViewHolder) c0Var;
        pd9 pd9Var = (pd9) obj;
        baseRecyclerViewRootViewHolder.getClass();
        pd9Var.getClass();
        list.getClass();
        q adapter = ((RecyclerView) baseRecyclerViewRootViewHolder.view(R.id.rv_books)).getAdapter();
        adapter.getClass();
        rd9 rd9Var = (rd9) adapter;
        if (!list.isEmpty()) {
            List list2 = list;
            if (!(list2 instanceof Collection) || !list2.isEmpty()) {
                Iterator it = list2.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    } else if (!Intrinsics.b(it.next(), Boolean.TRUE)) {
                    }
                }
                if (rd9Var.f4036i == pd9Var) {
                    a(baseRecyclerViewRootViewHolder, pd9Var);
                    hya.r0(rd9Var, pd9Var.g);
                    return;
                }
            } else if (rd9Var.f4036i == pd9Var) {
                a(baseRecyclerViewRootViewHolder, pd9Var);
                hya.r0(rd9Var, pd9Var.g);
                return;
            }
        }
        onBindViewHolder(baseRecyclerViewRootViewHolder, pd9Var);
    }

    @Override // com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolderNoBinding, com.newleaf.app.android.victor.base.multitype.ItemViewBinder
    public final BaseRecyclerViewRootViewHolder onCreateViewHolder(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        layoutInflater.getClass();
        viewGroup.getClass();
        final BaseRecyclerViewRootViewHolder baseRecyclerViewRootViewHolderOnCreateViewHolder = super.onCreateViewHolder(layoutInflater, viewGroup);
        View view = baseRecyclerViewRootViewHolderOnCreateViewHolder.itemView;
        view.getClass();
        u8b.t(view);
        final RecyclerView recyclerView = (RecyclerView) baseRecyclerViewRootViewHolderOnCreateViewHolder.view(R.id.rv_books);
        final rd9 rd9Var = new rd9();
        rd9Var.j = hf4.b();
        rd9Var.register(od9.class, (ItemViewDelegate) new p11(this));
        recyclerView.setAdapter(rd9Var);
        recyclerView.setLayoutManager(new LinearLayoutManager(viewGroup.getContext(), 0, false));
        recyclerView.setItemAnimator(null);
        recyclerView.setNestedScrollingEnabled(false);
        recyclerView.addItemDecoration(new bl0(this, 1));
        recyclerView.addOnScrollListener(new qo8(this, 4));
        recyclerView.addOnLayoutChangeListener(new View.OnLayoutChangeListener() { // from class: qd9
            @Override // android.view.View.OnLayoutChangeListener
            public final void onLayoutChange(View view2, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9) {
                if (i4 - i2 != i8 - i6) {
                    rd9 rd9Var2 = rd9Var;
                    if (rd9Var2.k) {
                        return;
                    }
                    rd9Var2.k = true;
                    td9 td9Var = this;
                    RecyclerView recyclerView2 = recyclerView;
                    recyclerView2.post(new m91(rd9Var2, td9Var, recyclerView2, baseRecyclerViewRootViewHolderOnCreateViewHolder, 19));
                }
            }
        });
        return baseRecyclerViewRootViewHolderOnCreateViewHolder;
    }

    @Override // com.newleaf.app.android.victor.base.multitype.ItemViewDelegate
    public final void onViewRecycled(c0 c0Var) {
        BaseRecyclerViewRootViewHolder baseRecyclerViewRootViewHolder = (BaseRecyclerViewRootViewHolder) c0Var;
        baseRecyclerViewRootViewHolder.getClass();
        RecyclerView recyclerView = (RecyclerView) baseRecyclerViewRootViewHolder.view(R.id.rv_books);
        q adapter = recyclerView.getAdapter();
        adapter.getClass();
        f(recyclerView);
        recyclerView.stopScroll();
        ((rd9) adapter).f4036i = null;
        super.onViewRecycled(baseRecyclerViewRootViewHolder);
    }
}
