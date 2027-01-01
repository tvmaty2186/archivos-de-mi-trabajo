package defpackage;

import android.widget.FrameLayout;
import androidx.recyclerview.widget.c0;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder2;
import com.newleaf.app.android.victor.profile.ugcPlayList.bean.UgcDraftBook;
import com.newleaf.app.android.victor.profile.ugcPlayList.select.UgcSelectedPanelView;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class zqa extends QuickMultiTypeViewHolder2 {
    public final /* synthetic */ UgcSelectedPanelView a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zqa(UgcSelectedPanelView ugcSelectedPanelView, ds5 ds5Var) {
        super(ds5Var, 0, R.layout.item_ugc_selected_book);
        this.a = ugcSelectedPanelView;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder2
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final void onBindViewHolder(QuickMultiTypeViewHolder2.Holder holder, UgcDraftBook ugcDraftBook) {
        holder.getClass();
        ugcDraftBook.getClass();
        ef5 ef5Var = (ef5) holder.getDataBinding();
        FrameLayout frameLayout = ef5Var.q;
        frameLayout.getClass();
        u8b.r(goa.e(8.0f), frameLayout);
        ef5Var.s.setText(String.valueOf(getPosition(holder) + 1));
        f6c.A(ef5Var.r, ugcDraftBook.getPic(), Integer.valueOf(R.drawable.icon_poster_default), null, null, new Pair(Integer.valueOf(goa.e(60.0f)), Integer.valueOf(goa.e(80.0f))), false, Integer.valueOf(goa.e(60.0f)), 6072);
        goa.n(new vr9(7, this.a, ugcDraftBook), ef5Var.q);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.newleaf.app.android.victor.base.multitype.ItemViewDelegate
    public final void onBindViewHolder(c0 c0Var, Object obj, List list) {
        QuickMultiTypeViewHolder2.Holder holder = (QuickMultiTypeViewHolder2.Holder) c0Var;
        UgcDraftBook ugcDraftBook = (UgcDraftBook) obj;
        holder.getClass();
        ugcDraftBook.getClass();
        list.getClass();
        List list2 = list;
        if (!(list2 instanceof Collection) || !list2.isEmpty()) {
            Iterator it = list2.iterator();
            while (it.hasNext()) {
                if (it.next() == mk3.v) {
                    ((ef5) holder.getDataBinding()).s.setText(String.valueOf(getPosition(holder) + 1));
                    return;
                }
            }
        }
        super.onBindViewHolder(holder, ugcDraftBook, list);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.newleaf.app.android.victor.base.multitype.ItemViewDelegate
    public final void onViewRecycled(c0 c0Var) {
        QuickMultiTypeViewHolder2.Holder holder = (QuickMultiTypeViewHolder2.Holder) c0Var;
        holder.getClass();
        ((ef5) holder.getDataBinding()).q.setOnClickListener(null);
        super.onViewRecycled(holder);
    }
}
