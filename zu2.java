package defpackage;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.recyclerview.widget.c0;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder2;
import com.newleaf.app.android.victor.hall.bean.HallBookShelf;
import kotlin.Pair;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class zu2 extends QuickMultiTypeViewHolder2 {
    /* JADX WARN: Multi-variable type inference failed */
    public static void a(QuickMultiTypeViewHolder2.Holder holder, rg4 rg4Var) {
        holder.getClass();
        rg4Var.getClass();
        ofb ofbVar = (ofb) holder.getDataBinding();
        AppCompatTextView appCompatTextView = ofbVar.r;
        HallBookShelf hallBookShelf = rg4Var.b;
        String bookshelf_name = hallBookShelf.getBookshelf_name();
        if (bookshelf_name == null) {
            bookshelf_name = "";
        }
        appCompatTextView.setText(bookshelf_name);
        f6c.A(ofbVar.q, hallBookShelf.getIconPic(), Integer.valueOf(R.drawable.icon_bell), null, null, new Pair(Integer.valueOf(z69.a(24.0f)), Integer.valueOf(z69.a(24.0f))), false, null, 8120);
    }

    @Override // com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder2, com.newleaf.app.android.victor.base.multitype.ItemViewDelegate
    public final /* bridge */ /* synthetic */ void onBindViewHolder(c0 c0Var, Object obj) {
        a((QuickMultiTypeViewHolder2.Holder) c0Var, (rg4) obj);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder2, com.newleaf.app.android.victor.base.multitype.ItemViewBinder
    public final QuickMultiTypeViewHolder2.Holder onCreateViewHolder(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        layoutInflater.getClass();
        viewGroup.getClass();
        QuickMultiTypeViewHolder2.Holder holderOnCreateViewHolder = super.onCreateViewHolder(layoutInflater, viewGroup);
        View view = ((ofb) holderOnCreateViewHolder.getDataBinding()).d;
        view.getClass();
        u8b.t(view);
        LinearLayout linearLayout = ((ofb) holderOnCreateViewHolder.getDataBinding()).s;
        linearLayout.getClass();
        u8b.r(goa.e(4.0f), linearLayout);
        LinearLayout linearLayout2 = ((ofb) holderOnCreateViewHolder.getDataBinding()).s;
        linearLayout2.getClass();
        goa.r(linearLayout2, Integer.valueOf(goa.e(16.0f)), null, Integer.valueOf(goa.e(16.0f)), null, 10);
        return holderOnCreateViewHolder;
    }

    @Override // com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder2
    public final /* bridge */ /* synthetic */ void onBindViewHolder(QuickMultiTypeViewHolder2.Holder holder, Object obj) {
        a(holder, (rg4) obj);
    }
}
