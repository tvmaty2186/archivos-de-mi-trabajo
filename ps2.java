package defpackage;

import android.graphics.Color;
import android.widget.ImageView;
import androidx.appcompat.widget.AppCompatTextView;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder2;
import com.newleaf.app.android.victor.hall.bean.HallActorRankBean;
import kotlin.Pair;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class ps2 extends QuickMultiTypeViewHolder2 {
    public final os2 a;

    public ps2(ds5 ds5Var, os2 os2Var) {
        super(ds5Var, 0, R.layout.item_discover_staggered_actor_ranking_child);
        this.a = os2Var;
    }

    /* JADX WARN: Code duplicated, block: B:19:0x00a1  */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder2
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final void onBindViewHolder(QuickMultiTypeViewHolder2.Holder holder, HallActorRankBean hallActorRankBean) {
        int[] iArr;
        holder.getClass();
        hallActorRankBean.getClass();
        d85 d85Var = (d85) holder.getDataBinding();
        AppCompatTextView appCompatTextView = d85Var.r;
        String actor_name = hallActorRankBean.getActor_name();
        if (actor_name == null) {
            actor_name = "";
        }
        appCompatTextView.setText(actor_name);
        d85Var.t.setText(ji1.p(R.string.d_series, String.valueOf(hallActorRankBean.getBook_num())));
        AppCompatTextView appCompatTextView2 = d85Var.s;
        appCompatTextView2.getClass();
        int rank = hallActorRankBean.getRank();
        String strValueOf = String.valueOf(rank);
        appCompatTextView2.setText(strValueOf);
        appCompatTextView2.getPaint().setShader(null);
        if (rank == 1) {
            iArr = new int[]{Color.parseColor("#FFE1B8"), Color.parseColor("#DBA254")};
        } else {
            if (rank != 2) {
                if (rank == 3) {
                    iArr = new int[]{Color.parseColor("#FFC6B8"), Color.parseColor("#DB6D54")};
                }
                ImageView imageView = d85Var.q;
                String actor_name2 = hallActorRankBean.getActor_name();
                imageView.setContentDescription(actor_name2 != null ? actor_name2 : "");
                f6c.A(d85Var.q, hallActorRankBean.getActor_pic(), Integer.valueOf(R.drawable.icon_default_head), null, null, new Pair(Integer.valueOf(goa.e(48.0f)), Integer.valueOf(goa.e(48.0f))), false, Integer.valueOf(goa.e(48.0f)), 5784);
                d85Var.d.setOnClickListener(new kg(this, 27));
            }
            iArr = new int[]{Color.parseColor("#D9D9D9"), Color.parseColor("#A4A4A4")};
        }
        appCompatTextView2.post(new rb(appCompatTextView2, strValueOf, rank, iArr, 2));
        ImageView imageView2 = d85Var.q;
        String actor_name3 = hallActorRankBean.getActor_name();
        imageView2.setContentDescription(actor_name3 != null ? actor_name3 : "");
        f6c.A(d85Var.q, hallActorRankBean.getActor_pic(), Integer.valueOf(R.drawable.icon_default_head), null, null, new Pair(Integer.valueOf(goa.e(48.0f)), Integer.valueOf(goa.e(48.0f))), false, Integer.valueOf(goa.e(48.0f)), 5784);
        d85Var.d.setOnClickListener(new kg(this, 27));
    }
}
