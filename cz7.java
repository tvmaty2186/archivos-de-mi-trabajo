package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.c0;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.base.multitype.ObservableListMultiTypeAdapter;
import com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder2;
import com.newleaf.app.android.victor.player.dialog.PlayerSubtitleDialog;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class cz7 extends QuickMultiTypeViewHolder2 {
    public final /* synthetic */ Integer a;
    public final /* synthetic */ Context b;
    public final /* synthetic */ PlayerSubtitleDialog c;
    public final /* synthetic */ ObservableListMultiTypeAdapter d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cz7(Integer num, Context context, PlayerSubtitleDialog playerSubtitleDialog, ObservableListMultiTypeAdapter observableListMultiTypeAdapter) {
        super(null, 4, R.layout.item_player_subtitle_option_layout, 1, null);
        this.a = num;
        this.b = context;
        this.c = playerSubtitleDialog;
        this.d = observableListMultiTypeAdapter;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void a(QuickMultiTypeViewHolder2.Holder holder, int i2) {
        holder.getClass();
        super.onBindViewHolder(holder, Integer.valueOf(i2));
        mc5 mc5Var = (mc5) holder.getDataBinding();
        Integer num = this.a;
        int iIntValue = num.intValue();
        Context context = this.b;
        if (iIntValue == i2) {
            mc5Var.s.setTextColor(pq1.getColor(context, R.color.texticon_primary));
            TextView textView = mc5Var.s;
            textView.getClass();
            w34.N(textView, null);
            ImageView imageView = mc5Var.r;
            imageView.getClass();
            imageView.setVisibility(0);
        } else {
            mc5Var.s.setTextColor(pq1.getColor(context, R.color.texticon_secondary));
            TextView textView2 = mc5Var.s;
            textView2.getClass();
            w34.P(textView2, null);
            ImageView imageView2 = mc5Var.r;
            imageView2.getClass();
            imageView2.setVisibility(8);
        }
        TextView textView3 = mc5Var.s;
        PlayerSubtitleDialog playerSubtitleDialog = this.c;
        textView3.setText(playerSubtitleDialog.getString(i2));
        goa.n(new vb(i2, num, playerSubtitleDialog, 12), mc5Var.d);
        if (getPosition(holder) == this.d.getItems().size() - 1) {
            View view = mc5Var.q;
            view.getClass();
            view.setVisibility(8);
        }
    }

    @Override // com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder2, com.newleaf.app.android.victor.base.multitype.ItemViewDelegate
    public final /* bridge */ /* synthetic */ void onBindViewHolder(c0 c0Var, Object obj) {
        a((QuickMultiTypeViewHolder2.Holder) c0Var, ((Number) obj).intValue());
    }

    @Override // com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder2
    public final /* bridge */ /* synthetic */ void onBindViewHolder(QuickMultiTypeViewHolder2.Holder holder, Object obj) {
        a(holder, ((Number) obj).intValue());
    }
}
