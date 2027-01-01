package defpackage;

import android.widget.TextView;
import androidx.recyclerview.widget.c0;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.base.multitype.ObservableArrayList;
import com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder2;
import com.newleaf.app.android.victor.dialog.e;
import com.newleaf.app.android.victor.hall.bean.BookSortInfo;
import defpackage.b46;
import defpackage.ow2;
import defpackage.pa2;
import defpackage.tr2;
import defpackage.zr2;
import java.util.List;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class tr2 extends QuickMultiTypeViewHolder2 {
    public final /* synthetic */ e a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tr2(e eVar) {
        super(null, 0, R.layout.item_discover_sort_option_layout);
        this.a = eVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder2
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final void onBindViewHolder(QuickMultiTypeViewHolder2.Holder holder, final BookSortInfo bookSortInfo) {
        holder.getClass();
        bookSortInfo.getClass();
        ((b85) holder.getDataBinding()).r.setText(bookSortInfo.getTitle());
        TextView textView = ((b85) holder.getDataBinding()).r;
        textView.getClass();
        boolean zIsSelect = bookSortInfo.isSelect();
        final e eVar = this.a;
        e.a(eVar, textView, zIsSelect);
        ((b85) holder.getDataBinding()).q.setVisibility(bookSortInfo.isSelect() ? 0 : 8);
        goa.n(new Function0() { // from class: com.newleaf.app.android.victor.dialog.d
            /* JADX WARN: Multi-variable type inference failed */
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                BookSortInfo bookSortInfo2;
                e eVar2 = eVar;
                ObservableArrayList observableArrayList = eVar2.c;
                int size = observableArrayList.size();
                int i2 = 0;
                while (true) {
                    bookSortInfo2 = bookSortInfo;
                    if (i2 >= size) {
                        break;
                    }
                    T t = observableArrayList.get(i2);
                    i2++;
                    BookSortInfo bookSortInfo3 = (BookSortInfo) t;
                    bookSortInfo3.setSelect(Intrinsics.b(bookSortInfo3, bookSortInfo2));
                }
                tr2 tr2Var = this;
                tr2Var.getAdapter().notifyItemRangeChanged(0, tr2Var.getAdapter().getItemCount(), Boolean.TRUE);
                zr2 zr2Var = eVar2.d;
                if (zr2Var != null) {
                    zr2Var.invoke(bookSortInfo2);
                }
                Lazy lazy = com.newleaf.app.android.victor.util.c.a;
                pa2 pa2Var = ow2.a;
                com.newleaf.app.android.victor.util.c.b(b46.a, null, new DiscoverPullDownSortPopup$closePopup$1(eVar2, null), 5);
                return Unit.a;
            }
        }, ((b85) holder.getDataBinding()).d);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.newleaf.app.android.victor.base.multitype.ItemViewDelegate
    public final void onBindViewHolder(c0 c0Var, Object obj, List list) {
        QuickMultiTypeViewHolder2.Holder holder = (QuickMultiTypeViewHolder2.Holder) c0Var;
        BookSortInfo bookSortInfo = (BookSortInfo) obj;
        holder.getClass();
        bookSortInfo.getClass();
        list.getClass();
        if (list.isEmpty()) {
            super.onBindViewHolder(holder, bookSortInfo, list);
            return;
        }
        TextView textView = ((b85) holder.getDataBinding()).r;
        textView.getClass();
        e.a(this.a, textView, bookSortInfo.isSelect());
        ((b85) holder.getDataBinding()).q.setVisibility(bookSortInfo.isSelect() ? 0 : 8);
    }
}
