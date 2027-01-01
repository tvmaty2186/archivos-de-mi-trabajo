package defpackage;

import android.content.Context;
import android.content.Intent;
import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder2;
import com.newleaf.app.android.victor.bean.Account;
import com.newleaf.app.android.victor.bean.UserInfo;
import com.newleaf.app.android.victor.bean.UserInfoDetail;
import com.newleaf.app.android.victor.manager.l;
import com.newleaf.app.android.victor.profile.activateVip.AisDoubleVipDetailActivity;
import com.newleaf.app.android.victor.profile.rewards.EarnRewardsActivity;
import com.newleaf.app.android.victor.vip.VipInfo;
import com.newleaf.app.android.victor.vip.v2.VipMainActivityV2;
import com.newleaf.app.android.victor.vip.v2.a;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class rh4 extends QuickMultiTypeViewHolder2 {
    public final a a;
    public TextView b;

    public rh4(VipMainActivityV2 vipMainActivityV2, a aVar) {
        super(vipMainActivityV2, 0, R.layout.view_have_vip_head_layout);
        this.a = aVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder2
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final void onBindViewHolder(QuickMultiTypeViewHolder2.Holder holder, o0a o0aVar) {
        String vip_name;
        UserInfoDetail user_info;
        Account account;
        String subtitle;
        holder.getClass();
        o0aVar.getClass();
        super.onBindViewHolder(holder, o0aVar);
        TextView textView = ((l9b) holder.getDataBinding()).z;
        VipInfo vipInfo = o0aVar.a;
        boolean z = o0aVar.d;
        String str = "";
        if (vipInfo == null || (vip_name = vipInfo.getVip_name()) == null) {
            vip_name = "";
        }
        textView.setText(vip_name);
        TextView textView2 = ((l9b) holder.getDataBinding()).z;
        textView2.getClass();
        final int i2 = 0;
        w34.J(textView2, new String[]{"#F2CA91", "#FFF0DC", "#F2CA91"}, 0);
        TextView textView3 = ((l9b) holder.getDataBinding()).w;
        if (vipInfo != null && (subtitle = vipInfo.getSubtitle()) != null) {
            str = subtitle;
        }
        textView3.setText(str);
        l lVar = xxa.a;
        UserInfo userInfoB = lVar.B();
        long vip_expire = (userInfoB == null || (user_info = userInfoB.getUser_info()) == null || (account = user_info.getAccount()) == null) ? 0 : account.getVip_expire();
        Account account2 = o0aVar.b;
        long paused_auto_resume_time = account2 != null ? account2.getPaused_auto_resume_time() : 0L;
        final l9b l9bVar = (l9b) holder.getDataBinding();
        ImageView imageView = l9bVar.u;
        TextView textView4 = l9bVar.y;
        TextView textView5 = l9bVar.x;
        vf5 vf5Var = l9bVar.q;
        imageView.setImageResource(z ? R.drawable.img_crown_no_vip : R.drawable.img_vip_crown_large);
        if (ji1.x()) {
            l9bVar.t.setScaleX(-1.0f);
        }
        textView4.setText(String.valueOf(lVar.H()));
        this.b = textView4;
        goa.n(new Function0(this) { // from class: qh4
            public final /* synthetic */ rh4 b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i3 = i2;
                l9b l9bVar2 = l9bVar;
                rh4 rh4Var = this.b;
                switch (i3) {
                    case 0:
                        a.l(rh4Var.a, "earn_click", null, null, null, null, null, 62);
                        int i4 = EarnRewardsActivity.H;
                        Context context = l9bVar2.s.getContext();
                        context.getClass();
                        mf9.m(context, "my_vip", null, 20);
                        break;
                    default:
                        a.l(rh4Var.a, "click_double_vip_button", null, null, null, null, null, 62);
                        int i5 = AisDoubleVipDetailActivity.F;
                        Context context2 = l9bVar2.q.q.getContext();
                        context2.getClass();
                        Intent intent = new Intent(context2, (Class<?>) AisDoubleVipDetailActivity.class);
                        intent.putExtra("_pre_page_name", "my_vip");
                        context2.startActivity(intent);
                        break;
                }
                return Unit.a;
            }
        }, l9bVar.s);
        int iJ = lVar.J();
        int iP = lVar.p();
        if (z && paused_auto_resume_time > 0) {
            textView5.getClass();
            textView5.setVisibility(0);
            textView5.setText(ji1.p(R.string.vip_subscription_resume_on, mq5.e0(paused_auto_resume_time * 1000)));
        } else if (vip_expire <= 0) {
            textView5.getClass();
            textView5.setVisibility(8);
        } else {
            textView5.getClass();
            textView5.setVisibility(0);
            textView5.setText(ji1.p(R.string.v_vip_valid_title, mq5.e0(vip_expire * 1000)));
        }
        if (iJ > 0) {
            final int i3 = 1;
            if (iP == 1) {
                ConstraintLayout constraintLayout = vf5Var.q;
                ConstraintLayout constraintLayout2 = vf5Var.q;
                constraintLayout.getClass();
                constraintLayout.setVisibility(0);
                ImageView imageView2 = vf5Var.r;
                imageView2.getClass();
                imageView2.setVisibility(0);
                vf5Var.s.setText(ji1.o(R.string.ais_double_vip_des));
                GradientDrawable gradientDrawable = new GradientDrawable();
                gradientDrawable.setCornerRadius(goa.e(4.0f));
                gradientDrawable.setColor(Color.parseColor("#1B120C"));
                constraintLayout2.setBackground(gradientDrawable);
                goa.n(new Function0(this) { // from class: qh4
                    public final /* synthetic */ rh4 b;

                    {
                        this.b = this;
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        int i4 = i3;
                        l9b l9bVar2 = l9bVar;
                        rh4 rh4Var = this.b;
                        switch (i4) {
                            case 0:
                                a.l(rh4Var.a, "earn_click", null, null, null, null, null, 62);
                                int i5 = EarnRewardsActivity.H;
                                Context context = l9bVar2.s.getContext();
                                context.getClass();
                                mf9.m(context, "my_vip", null, 20);
                                break;
                            default:
                                a.l(rh4Var.a, "click_double_vip_button", null, null, null, null, null, 62);
                                int i6 = AisDoubleVipDetailActivity.F;
                                Context context2 = l9bVar2.q.q.getContext();
                                context2.getClass();
                                Intent intent = new Intent(context2, (Class<?>) AisDoubleVipDetailActivity.class);
                                intent.putExtra("_pre_page_name", "my_vip");
                                context2.startActivity(intent);
                                break;
                        }
                        return Unit.a;
                    }
                }, constraintLayout2);
                return;
            }
        }
        ConstraintLayout constraintLayout3 = vf5Var.q;
        constraintLayout3.getClass();
        constraintLayout3.setVisibility(8);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder2, com.newleaf.app.android.victor.base.multitype.ItemViewBinder
    public final QuickMultiTypeViewHolder2.Holder onCreateViewHolder(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        layoutInflater.getClass();
        viewGroup.getClass();
        QuickMultiTypeViewHolder2.Holder holderOnCreateViewHolder = super.onCreateViewHolder(layoutInflater, viewGroup);
        ConstraintLayout constraintLayout = ((l9b) holderOnCreateViewHolder.getDataBinding()).r;
        constraintLayout.getClass();
        goa.u(goa.e(96.0f) + z69.b, constraintLayout);
        ConstraintLayout constraintLayout2 = ((l9b) holderOnCreateViewHolder.getDataBinding()).s;
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setCornerRadius(goa.e(4.0f));
        gradientDrawable.setColor(Color.parseColor("#1B120C"));
        constraintLayout2.setBackground(gradientDrawable);
        ConstraintLayout constraintLayout3 = ((l9b) holderOnCreateViewHolder.getDataBinding()).s;
        constraintLayout3.getClass();
        goa.s(constraintLayout3);
        return holderOnCreateViewHolder;
    }
}
