package defpackage;

import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.airbnb.lottie.LottieAnimationView;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder2;
import com.newleaf.app.android.victor.interackPlayer.view.InteractPlayerOptionsView;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class q25 extends QuickMultiTypeViewHolder2 {
    public final /* synthetic */ boolean a;
    public final /* synthetic */ int b;
    public final /* synthetic */ g25 c;
    public final /* synthetic */ InteractPlayerOptionsView d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q25(boolean z, int i2, g25 g25Var, InteractPlayerOptionsView interactPlayerOptionsView) {
        super(null, 4, R.layout.item_interact_player_option);
        this.a = z;
        this.b = i2;
        this.c = g25Var;
        this.d = interactPlayerOptionsView;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder2
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final void onBindViewHolder(QuickMultiTypeViewHolder2.Holder holder, n25 n25Var) {
        holder.getClass();
        n25Var.getClass();
        int i2 = n25Var.b;
        super.onBindViewHolder(holder, n25Var);
        if (this.a) {
            View view = holder.itemView;
            view.getClass();
            view.setVisibility(4);
        }
        int i3 = n25Var.g;
        int i4 = n25Var.c;
        int i5 = 0;
        if ((i2 == 0 && i4 == 0) || n25Var.f) {
            LinearLayout linearLayout = ((s95) holder.getDataBinding()).t;
            linearLayout.getClass();
            linearLayout.setVisibility(8);
            View view2 = ((s95) holder.getDataBinding()).x;
            view2.getClass();
            view2.setVisibility(8);
            TextView textView = ((s95) holder.getDataBinding()).v;
            textView.getClass();
            textView.setVisibility(8);
            ConstraintLayout constraintLayout = ((s95) holder.getDataBinding()).q;
            constraintLayout.getClass();
            constraintLayout.setVisibility(8);
        } else {
            int i6 = this.b;
            if (i6 <= 0 || i3 <= 0 || i6 < i3) {
                ConstraintLayout constraintLayout2 = ((s95) holder.getDataBinding()).q;
                constraintLayout2.getClass();
                constraintLayout2.setVisibility(8);
                if (i4 > 0) {
                    View view3 = ((s95) holder.getDataBinding()).x;
                    view3.getClass();
                    view3.setVisibility(0);
                    TextView textView2 = ((s95) holder.getDataBinding()).w;
                    textView2.getClass();
                    textView2.setVisibility(0);
                } else {
                    View view4 = ((s95) holder.getDataBinding()).x;
                    view4.getClass();
                    view4.setVisibility(8);
                    TextView textView3 = ((s95) holder.getDataBinding()).w;
                    textView3.getClass();
                    textView3.setVisibility(8);
                }
                LinearLayout linearLayout2 = ((s95) holder.getDataBinding()).t;
                linearLayout2.getClass();
                linearLayout2.setVisibility(0);
                TextView textView4 = ((s95) holder.getDataBinding()).v;
                textView4.getClass();
                textView4.setVisibility(0);
            } else {
                ConstraintLayout constraintLayout3 = ((s95) holder.getDataBinding()).q;
                constraintLayout3.getClass();
                constraintLayout3.setVisibility(0);
                ((s95) holder.getDataBinding()).u.setText(String.valueOf(i3));
                LinearLayout linearLayout3 = ((s95) holder.getDataBinding()).t;
                linearLayout3.getClass();
                linearLayout3.setVisibility(8);
                View view5 = ((s95) holder.getDataBinding()).x;
                view5.getClass();
                view5.setVisibility(8);
                TextView textView5 = ((s95) holder.getDataBinding()).v;
                textView5.getClass();
                textView5.setVisibility(8);
            }
        }
        if (i2 > 0 || i4 > 0) {
            ((s95) holder.getDataBinding()).s.d();
            ((s95) holder.getDataBinding()).s.setImageResource(R.drawable.bg_interact_player_options_button);
            Set set = x94.a;
            LottieAnimationView lottieAnimationView = ((s95) holder.getDataBinding()).s;
            lottieAnimationView.getClass();
            x94.d("interact_player_options_button.json", lottieAnimationView, null);
        } else {
            ((s95) holder.getDataBinding()).s.d();
            ((s95) holder.getDataBinding()).s.setImageDrawable(null);
            ((s95) holder.getDataBinding()).s.setImageResource(R.drawable.bg_99000000_storke_4dffffff_corners_6);
        }
        ((s95) holder.getDataBinding()).r.setOnClickListener(new p25(this.c, i5, n25Var, this.d));
    }
}
