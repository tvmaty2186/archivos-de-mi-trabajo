package defpackage;

import android.content.Context;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.RecyclerView;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder2;
import com.newleaf.app.android.victor.interackPlayer.newunlock.InteractNewPlayerPanelView;
import com.newleaf.app.android.victor.interackPlayer.viewmodel.a;
import com.newleaf.app.android.victor.player.bean.ButtonBean;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class g15 extends QuickMultiTypeViewHolder2 {
    public final /* synthetic */ InteractNewPlayerPanelView a;
    public final /* synthetic */ RecyclerView b;
    public final /* synthetic */ a c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g15(InteractNewPlayerPanelView interactNewPlayerPanelView, RecyclerView recyclerView, a aVar, Context context) {
        super(context instanceof AppCompatActivity ? (AppCompatActivity) context : null, 0, R.layout.item_unlock_buffer_buttom);
        this.a = interactNewPlayerPanelView;
        this.b = recyclerView;
        this.c = aVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder2
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final void onBindViewHolder(QuickMultiTypeViewHolder2.Holder holder, f15 f15Var) {
        holder.getClass();
        f15Var.getClass();
        super.onBindViewHolder(holder, f15Var);
        TextView textView = ((ff5) holder.getDataBinding()).q;
        ButtonBean buttonBean = f15Var.a;
        String title = buttonBean.getTitle();
        if (title == null) {
            title = "";
        }
        textView.setText(title);
        goa.n(new pe(this.a, f15Var, this.b, this.c, 8), ((ff5) holder.getDataBinding()).d);
        if (buttonBean.getJumpType() == 2) {
            lt8.a.j1("appEntry_show", "unlock_panel", null);
        }
    }
}
