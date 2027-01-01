package defpackage;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.q;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.base.multitype.ItemViewDelegate;
import com.newleaf.app.android.victor.base.multitype.ObservableArrayList;
import com.newleaf.app.android.victor.base.multitype.ObservableListMultiTypeAdapter;
import com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder2;
import com.newleaf.app.android.victor.hall.PlayingDetailFragment;
import com.newleaf.app.android.victor.hall.discover.HalfScreenExtraLayoutManager;
import com.newleaf.app.android.victor.player.bean.BookDetailSeriesItem;
import java.util.LinkedHashSet;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class y08 extends QuickMultiTypeViewHolder2 {
    public final uz7 a;
    public final uz7 b;
    public final fe c;
    public final uz7 d;
    public final uz7 e;
    public final qv7 f;
    public final uz7 g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final LinkedHashSet f4603h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final LinkedHashSet f4604i;
    public int j;

    public y08(PlayingDetailFragment playingDetailFragment, uz7 uz7Var, uz7 uz7Var2, fe feVar, uz7 uz7Var3, uz7 uz7Var4, qv7 qv7Var, uz7 uz7Var5) {
        super(playingDetailFragment, 0, R.layout.item_playing_detail_series_book_all);
        this.a = uz7Var;
        this.b = uz7Var2;
        this.c = feVar;
        this.d = uz7Var3;
        this.e = uz7Var4;
        this.f = qv7Var;
        this.g = uz7Var5;
        this.f4603h = new LinkedHashSet();
        this.f4604i = new LinkedHashSet();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder2
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final void onBindViewHolder(QuickMultiTypeViewHolder2.Holder holder, x08 x08Var) {
        uz7 uz7Var;
        holder.getClass();
        x08Var.getClass();
        yc5 yc5Var = (yc5) holder.getDataBinding();
        uz7 uz7Var2 = this.b;
        String str = uz7Var2 != null ? (String) uz7Var2.invoke() : null;
        if (str == null) {
            str = "";
        }
        if (str.length() > 0 && this.f4603h.add(str) && (uz7Var = this.g) != null) {
            uz7Var.invoke();
        }
        int i2 = x08Var.n;
        ObservableArrayList observableArrayList = x08Var.m;
        int i3 = 0;
        if (i2 > 3) {
            LinearLayout linearLayout = yc5Var.q;
            linearLayout.getClass();
            linearLayout.setVisibility(0);
        } else {
            LinearLayout linearLayout2 = yc5Var.q;
            linearLayout2.getClass();
            linearLayout2.setVisibility(8);
        }
        TextView textView = yc5Var.s;
        RecyclerView recyclerView = yc5Var.r;
        textView.setTextSize(2, 16.0f);
        yc5Var.t.setTextSize(2, 12.0f);
        String str2 = x08Var.o;
        if (str2 == null) {
            str2 = "";
        }
        String string = StringsKt.x0(str2).toString();
        if (string.length() == 0) {
            string = textView.getContext().getString(R.string.series_book_collection_title);
            string.getClass();
        }
        textView.setText(string);
        q adapter = recyclerView.getAdapter();
        ObservableListMultiTypeAdapter observableListMultiTypeAdapter = adapter instanceof ObservableListMultiTypeAdapter ? (ObservableListMultiTypeAdapter) adapter : null;
        if (observableListMultiTypeAdapter != null) {
            observableListMultiTypeAdapter.setItems(observableArrayList);
            observableListMultiTypeAdapter.notifyDataSetChanged();
        }
        if (!recyclerView.isLaidOut() || recyclerView.isLayoutRequested()) {
            recyclerView.addOnLayoutChangeListener(new gb(2, recyclerView, this));
        } else {
            int width = recyclerView.getWidth();
            if (width > 0) {
                int i4 = this.j;
                if (i4 == 0) {
                    this.j = width;
                } else if (i4 != width) {
                    this.j = width;
                    recyclerView.post(new gi5(recyclerView, 13));
                }
            }
        }
        uz7 uz7Var3 = this.a;
        String str3 = uz7Var3 != null ? (String) uz7Var3.invoke() : null;
        String str4 = str3 != null ? str3 : "";
        if (str4.length() == 0) {
            return;
        }
        LinkedHashSet linkedHashSet = this.f4604i;
        if (linkedHashSet.contains(str4)) {
            return;
        }
        int size = observableArrayList.size();
        int i5 = 0;
        while (true) {
            if (i5 >= size) {
                i3 = -1;
                break;
            }
            T t = observableArrayList.get(i5);
            i5++;
            if ((t instanceof BookDetailSeriesItem) && Intrinsics.b(te6.B0((BookDetailSeriesItem) t), str4)) {
                break;
            } else {
                i3++;
            }
        }
        if (i3 < 0) {
            return;
        }
        linkedHashSet.add(str4);
        recyclerView.post(new s20(recyclerView, i3, 18));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder2, com.newleaf.app.android.victor.base.multitype.ItemViewBinder
    public final QuickMultiTypeViewHolder2.Holder onCreateViewHolder(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        layoutInflater.getClass();
        viewGroup.getClass();
        QuickMultiTypeViewHolder2.Holder holderOnCreateViewHolder = super.onCreateViewHolder(layoutInflater, viewGroup);
        yc5 yc5Var = (yc5) holderOnCreateViewHolder.getDataBinding();
        RecyclerView recyclerView = yc5Var.r;
        recyclerView.getClass();
        recyclerView.setLayoutManager(new HalfScreenExtraLayoutManager(recyclerView));
        recyclerView.setItemAnimator(null);
        rl9 rl9Var = new rl9(0, goa.e(8.0f), 0, true);
        u8b.b(rl9Var);
        recyclerView.addItemDecoration(rl9Var);
        ObservableListMultiTypeAdapter observableListMultiTypeAdapter = new ObservableListMultiTypeAdapter();
        observableListMultiTypeAdapter.register(BookDetailSeriesItem.class, (ItemViewDelegate) new z08(getMLifecycleOwner(), this.a, this.c, this.d, this.e));
        recyclerView.setAdapter(observableListMultiTypeAdapter);
        goa.n(new l25(this, 26), yc5Var.q);
        return holderOnCreateViewHolder;
    }
}
