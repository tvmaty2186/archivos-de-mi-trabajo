package defpackage;

import android.content.Context;
import android.view.View;
import androidx.appcompat.widget.AppCompatTextView;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder2;
import com.newleaf.app.android.victor.bean.SubscriptionCouponInfo;
import com.newleaf.app.android.victor.hall.bean.HallBookBean;
import com.newleaf.app.android.victor.hall.bean.RankTag;
import com.newleaf.app.android.victor.hall.foryou.adapterMul.a;
import com.newleaf.app.android.victor.hall.ranking.FilterRankingBookActivity;
import com.newleaf.app.android.victor.interackPlayer.view.InteractPlayerOptionsView;
import com.newleaf.app.android.victor.library.bean.LibraryBookBean;
import com.newleaf.app.android.victor.vip.v2.ResumeSubscriptionModuleView;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class p25 implements View.OnClickListener {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ p25(Object obj, int i2, Object obj2, Object obj3) {
        this.a = i2;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i2 = this.a;
        Object obj = this.d;
        Object obj2 = this.c;
        Object obj3 = this.b;
        switch (i2) {
            case 0:
                g25 g25Var = (g25) obj3;
                n25 n25Var = (n25) obj2;
                InteractPlayerOptionsView interactPlayerOptionsView = (InteractPlayerOptionsView) obj;
                if (!ji1.u(1000)) {
                    g25Var.invoke(n25Var);
                    int i3 = InteractPlayerOptionsView.D;
                    interactPlayerOptionsView.z();
                    break;
                }
                break;
            case 1:
                ws6 ws6Var = (ws6) obj3;
                ws6Var.d.invoke((LibraryBookBean) obj2, Integer.valueOf(ws6Var.getPosition((QuickMultiTypeViewHolder2.Holder) obj)));
                break;
            case 2:
                r58 r58Var = (r58) obj2;
                AppCompatTextView appCompatTextView = (AppCompatTextView) obj;
                ((Function1) obj3).invoke(r58Var);
                appCompatTextView.getClass();
                if (!r58Var.c.isSelected()) {
                    appCompatTextView.setBackgroundResource(R.drawable.bg_button_secondary_normal_r4);
                    appCompatTextView.setTextColor(pq1.getColor(appCompatTextView.getContext(), R.color.texticon_tertiary));
                } else {
                    appCompatTextView.setBackgroundResource(R.drawable.bg_profile_preference_option_selected);
                    appCompatTextView.setTextColor(pq1.getColor(appCompatTextView.getContext(), R.color.texticon_primary));
                }
                break;
            case 3:
                SubscriptionCouponInfo subscriptionCouponInfo = (SubscriptionCouponInfo) obj2;
                int i4 = ResumeSubscriptionModuleView.d;
                ((ResumeSubscriptionModuleView) obj3).d(subscriptionCouponInfo);
                ((Function1) obj).invoke(subscriptionCouponInfo);
                break;
            default:
                a aVar = (a) obj3;
                RankTag rankTag = (RankTag) obj2;
                HallBookBean hallBookBean = (HallBookBean) obj;
                int i5 = FilterRankingBookActivity.G;
                Context context = aVar.itemView.getContext();
                context.getClass();
                p57.k(context, "for_you", rankTag.getBsId(), 0, -1, 5, -1, rankTag.getRankingPeriod(), 0, null, null, 1792);
                lt8.a.e0((128 & 128) != 0 ? 0 : 3, Integer.valueOf(hallBookBean.getSerial_number()), "tag_click", "main_play_scene", "for_you", hallBookBean.getBook_id(), hallBookBean.getChapter_id(), aVar.f3402h, (128 & 256) != 0 ? "" : "foryou");
                break;
        }
    }
}
