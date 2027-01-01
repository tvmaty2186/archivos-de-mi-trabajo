package defpackage;

import android.content.Context;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.RecyclerView;
import com.crazymaple.reelshort.common.bean.BookChapterEntity;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder2;
import com.newleaf.app.android.victor.player.bean.ButtonBean;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public final class dh1 extends QuickMultiTypeViewHolder2 {
    public final /* synthetic */ eh1 a;
    public final /* synthetic */ BookChapterEntity b;
    public final /* synthetic */ RecyclerView c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dh1(eh1 eh1Var, BookChapterEntity bookChapterEntity, RecyclerView recyclerView, Context context) {
        super(context instanceof AppCompatActivity ? (AppCompatActivity) context : null, 0, R.layout.item_unlock_buffer_buttom);
        this.a = eh1Var;
        this.b = bookChapterEntity;
        this.c = recyclerView;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder2
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final void onBindViewHolder(QuickMultiTypeViewHolder2.Holder holder, ch1 ch1Var) {
        holder.getClass();
        ch1Var.getClass();
        super.onBindViewHolder(holder, ch1Var);
        TextView textView = ((ff5) holder.getDataBinding()).q;
        ButtonBean buttonBean = ch1Var.a;
        textView.setText(buttonBean.getTitle());
        goa.n(new pe(this.a, this.b, ch1Var, this.c, 1), ((ff5) holder.getDataBinding()).d);
        if (buttonBean.getJumpType() == 2) {
            lt8.a.j1("appEntry_show", "unlock_panel", null);
        }
    }
}
