package defpackage;

import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.hall.TabType;
import com.newleaf.app.android.victor.hall.bean.VipRewardCoinsInfo;
import com.newleaf.app.android.victor.report.kissreport.c;
import java.util.HashMap;
import java.util.Set;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.a;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class lhb extends td0 implements qk2 {
    public static final /* synthetic */ int n = 0;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final VipRewardCoinsInfo f3563h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public ym2 f3564i;
    public TabType j;
    public long k;
    public long l;
    public final Lazy m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lhb(FragmentActivity fragmentActivity, VipRewardCoinsInfo vipRewardCoinsInfo) {
        super(fragmentActivity, R.style.commonDialog);
        fragmentActivity.getClass();
        this.f3563h = vipRewardCoinsInfo;
        this.j = TabType.HOME;
        this.m = a.b(new ehb(1));
    }

    @Override // defpackage.qk2
    public final String b() {
        return "";
    }

    @Override // defpackage.qk2
    /* JADX INFO: renamed from: d */
    public final long getG() {
        return this.k;
    }

    @Override // defpackage.td0, android.app.Dialog, android.content.DialogInterface
    public final void dismiss() {
        super.dismiss();
        try {
            HashMap map = nk2.a;
            nk2.e(wq8.a(lhb.class));
            this.l = System.currentTimeMillis();
            nk2.a(this.j).o();
            nk2.a(this.j).s();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override // defpackage.qk2
    public final void e(TabType tabType) {
        tabType.getClass();
        this.j = tabType;
        this.k = System.currentTimeMillis();
        show();
    }

    @Override // defpackage.qk2
    /* JADX INFO: renamed from: getCloseTime */
    public final long getF1986h() {
        return this.l;
    }

    @Override // defpackage.td0
    public final void h() {
        o(0, 0);
    }

    @Override // defpackage.td0, defpackage.pk1, android.app.Dialog
    public final void onCreate(Bundle bundle) {
        View view;
        super.onCreate(bundle);
        ym2 ym2Var = (ym2) z02.c(getLayoutInflater(), R.layout.dialog_vip_reward_coins_layout, null, false);
        this.f3564i = ym2Var;
        if (ym2Var != null && (view = ym2Var.d) != null) {
            setContentView(view);
        }
        setCanceledOnTouchOutside(false);
        ym2 ym2Var2 = this.f3564i;
        if (ym2Var2 != null) {
            TextView textView = ym2Var2.u;
            ym2Var2.q.setBackground((xx1) this.m.getValue());
            ImageView imageView = ym2Var2.s;
            imageView.getClass();
            u8b.s(goa.e(16.0f), imageView);
            TextView textView2 = ym2Var2.w;
            textView2.getClass();
            w34.J(textView2, new String[]{"#F2CA91", "#FFF0DC", "#F2CA91"}, 0);
            TextView textView3 = ym2Var2.v;
            textView3.getClass();
            w34.J(textView3, new String[]{"#F2CA91", "#FFF0DC", "#F2CA91"}, 0);
            textView.getClass();
            u8b.r(goa.e(4.0f), textView);
            textView.setOnClickListener(new sz9(this, 10));
        }
        o(0, 0);
    }

    public final void p() {
        ym2 ym2Var = this.f3564i;
        if (ym2Var != null) {
            ImageView imageView = ym2Var.t;
            ImageView imageView2 = ym2Var.r;
            VipRewardCoinsInfo vipRewardCoinsInfo = this.f3563h;
            String rewardIcon = vipRewardCoinsInfo.getRewardIcon();
            if (rewardIcon == null || rewardIcon.length() <= 0) {
                imageView2.setImageResource(R.drawable.icon_reward_coins_second_issue);
            } else {
                Set set = x94.a;
                String rewardIcon2 = vipRewardCoinsInfo.getRewardIcon();
                imageView2.getClass();
                x94.g(rewardIcon2, imageView2, Integer.valueOf(R.drawable.icon_reward_coins_second_issue), null, null, new Pair(Integer.valueOf(z69.a(120.0f)), Integer.valueOf(z69.a(120.0f))), false, false, false, null, 8152);
            }
            String vipIcon = vipRewardCoinsInfo.getVipIcon();
            if (vipIcon == null || vipIcon.length() <= 0) {
                imageView.setImageResource(R.drawable.bg_hd_crown);
            } else {
                Set set2 = x94.a;
                String vipIcon2 = vipRewardCoinsInfo.getVipIcon();
                imageView.getClass();
                x94.g(vipIcon2, imageView, Integer.valueOf(R.drawable.bg_hd_crown), null, null, new Pair(Integer.valueOf(z69.a(16.0f)), Integer.valueOf(z69.a(16.0f))), false, false, false, null, 8152);
            }
            TextView textView = ym2Var.w;
            String title = vipRewardCoinsInfo.getTitle();
            if (title == null) {
                title = "";
            }
            textView.setText(title);
            TextView textView2 = ym2Var.v;
            String content = vipRewardCoinsInfo.getContent();
            textView2.setText(content != null ? content : "");
            TextView textView3 = ym2Var.u;
            String confirmBtnText = vipRewardCoinsInfo.getConfirmBtnText();
            if (confirmBtnText == null) {
                confirmBtnText = ji1.o(R.string.ok);
            }
            textView3.setText(confirmBtnText);
        }
    }

    @Override // defpackage.td0, android.app.Dialog
    public final void show() {
        super.show();
        try {
            p();
            c.i0(lt8.a, "show", "vip_extra_coins", "main_scene", "discover", null, 48);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
