package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.c0;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.base.multitype.ObservableListMultiTypeAdapter;
import com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder2;
import com.newleaf.app.android.victor.player.dialog.PlayerSpeedLandDialog;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class az7 extends QuickMultiTypeViewHolder2 {
    public final /* synthetic */ PlayerSpeedLandDialog a;
    public final /* synthetic */ Context b;
    public final /* synthetic */ ObservableListMultiTypeAdapter c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public az7(PlayerSpeedLandDialog playerSpeedLandDialog, Context context, ObservableListMultiTypeAdapter observableListMultiTypeAdapter) {
        super(null, 4, R.layout.item_player_speed_option_layout, 1, null);
        this.a = playerSpeedLandDialog;
        this.b = context;
        this.c = observableListMultiTypeAdapter;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void a(QuickMultiTypeViewHolder2.Holder holder, float f) {
        holder.getClass();
        super.onBindViewHolder(holder, Float.valueOf(f));
        lc5 lc5Var = (lc5) holder.getDataBinding();
        PlayerSpeedLandDialog playerSpeedLandDialog = this.a;
        float f2 = playerSpeedLandDialog.d;
        Context context = this.b;
        if (f2 == f) {
            lc5Var.s.setTextColor(pq1.getColor(context, R.color.texticon_primary));
            TextView textView = lc5Var.s;
            textView.getClass();
            w34.N(textView, null);
            ImageView imageView = lc5Var.r;
            imageView.getClass();
            imageView.setVisibility(0);
        } else {
            lc5Var.s.setTextColor(pq1.getColor(context, R.color.texticon_secondary));
            TextView textView2 = lc5Var.s;
            textView2.getClass();
            w34.P(textView2, null);
            ImageView imageView2 = lc5Var.r;
            imageView2.getClass();
            imageView2.setVisibility(8);
        }
        lc5Var.s.setText(f + "x");
        goa.n(new lj0(f, playerSpeedLandDialog), lc5Var.d);
        if (getPosition(holder) == this.c.getItems().size() - 1) {
            View view = lc5Var.q;
            view.getClass();
            view.setVisibility(8);
        }
    }

    @Override // com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder2, com.newleaf.app.android.victor.base.multitype.ItemViewDelegate
    public final /* bridge */ /* synthetic */ void onBindViewHolder(c0 c0Var, Object obj) {
        a((QuickMultiTypeViewHolder2.Holder) c0Var, ((Number) obj).floatValue());
    }

    @Override // com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder2
    public final /* bridge */ /* synthetic */ void onBindViewHolder(QuickMultiTypeViewHolder2.Holder holder, Object obj) {
        a(holder, ((Number) obj).floatValue());
    }
}
