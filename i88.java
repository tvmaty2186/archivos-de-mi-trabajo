package defpackage;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.q;
import androidx.recyclerview.widget.v;
import com.newleaf.app.android.victor.bean.EmailBindDialogConfig;
import com.newleaf.app.android.victor.bean.EmailBindTaskConfig;
import com.newleaf.app.android.victor.bean.SubscribeInfoText;
import com.newleaf.app.android.victor.bean.SubscriptionCouponInfo;
import com.newleaf.app.android.victor.bean.UserInfo;
import com.newleaf.app.android.victor.bean.VipSkuDetail;
import com.newleaf.app.android.victor.common.b;
import com.newleaf.app.android.victor.hall.TabType;
import com.newleaf.app.android.victor.manager.k;
import com.newleaf.app.android.victor.profile.ProfileFragment;
import com.newleaf.app.android.victor.profile.activateVip.AisDoubleVipDetailActivity;
import com.newleaf.app.android.victor.report.kissreport.c;
import com.newleaf.app.android.victor.upload.StsInfoBean;
import com.newleaf.app.android.victor.util.g;
import java.util.HashMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class i88 implements Function1 {
    public final /* synthetic */ int a;
    public final /* synthetic */ ProfileFragment b;

    public /* synthetic */ i88(ProfileFragment profileFragment, int i2) {
        this.a = i2;
        this.b = profileFragment;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        EmailBindTaskConfig email_bind_task_cfg;
        EmailBindDialogConfig emailBindDialogConfig;
        ProfileFragment profileFragment;
        RecyclerView recyclerView;
        SubscribeInfoText vipEntrance;
        VipSkuDetail good;
        int i2 = this.a;
        ProfileFragment profileFragment2 = this.b;
        switch (i2) {
            case 0:
                EmailBindDialogConfig emailBindDialogConfig2 = (EmailBindDialogConfig) obj;
                if (emailBindDialogConfig2.getShow_bind_email_toast() && (email_bind_task_cfg = k.k.r().getEmail_bind_task_cfg()) != null) {
                    int daily_num = email_bind_task_cfg.getDaily_num();
                    int gap_day = email_bind_task_cfg.getGap_day();
                    int max_num = email_bind_task_cfg.getMax_num();
                    try {
                        g gVar = g.a;
                        int iD = g.d();
                        profileFragment = profileFragment2;
                        try {
                            long jC = g.c();
                            int iB = g.b();
                            zy5 zy5Var = zy5.a;
                            emailBindDialogConfig = emailBindDialogConfig2;
                            try {
                                zy5Var.f("BindDialogControlHelper", "totalCount: " + iD + ", lastShowTime: " + jC + ", dailyCount: " + iB);
                                if (iD >= max_num) {
                                    zy5Var.f("BindDialogControlHelper", "Limit reached: totalCount(" + iD + ") >= m(" + max_num + ")");
                                } else {
                                    int iA = ji1.a(jC);
                                    zy5Var.f("BindDialogControlHelper", "offsetDay: " + iA + ", lastShowTime: " + jC);
                                    if (gap_day <= 0 || jC <= 0 || iA >= gap_day + 1 || iA < 0) {
                                        if (jC != 0 && iA != 0) {
                                            zy5Var.f("BindDialogControlHelper", "is not same day, allow to show. and reset daily count");
                                            g58 g58Var = g.b;
                                            if (g58Var == null) {
                                                Intrinsics.h("preferences");
                                                throw null;
                                            }
                                            g58Var.h(0, xxa.a.A() + "#bind_dialog_popup_daily_count");
                                        } else if (iB >= daily_num) {
                                            zy5Var.f("BindDialogControlHelper", "Limit reached: dailyCount(" + iB + ") >= x" + daily_num);
                                            g58 g58Var2 = g.b;
                                            if (g58Var2 == null) {
                                                Intrinsics.h("preferences");
                                                throw null;
                                            }
                                            g58Var2.i(System.currentTimeMillis(), do3.i(xxa.a.A(), "#bind_dialog_popup_last_show_time"));
                                        }
                                        Context context = profileFragment.getContext();
                                        if (context != null) {
                                            HashMap map = nk2.a;
                                            b bVarA = nk2.a(TabType.PROFILE);
                                            int i3 = o17.n;
                                            bVarA.a(new o17(context, emailBindDialogConfig.getReward_coin()));
                                        }
                                    } else {
                                        zy5Var.f("BindDialogControlHelper", "Limit reached: intervalDays not met. offsetDay(" + iA + ") <= n(" + gap_day + ")");
                                    }
                                }
                            } catch (Exception e) {
                                e = e;
                                zy5.a.e("BindDialogControlHelper", "Check popup error: " + e);
                            }
                        } catch (Exception e2) {
                            e = e2;
                            emailBindDialogConfig = emailBindDialogConfig2;
                        }
                    } catch (Exception e3) {
                        e = e3;
                        emailBindDialogConfig = emailBindDialogConfig2;
                        profileFragment = profileFragment2;
                    }
                }
                return Unit.a;
            case 1:
                profileFragment2.y();
                return Unit.a;
            case 2:
                profileFragment2.y();
                return Unit.a;
            case 3:
                ((v69) obj).getClass();
                int i4 = z69.i();
                kp5 kp5Var = profileFragment2.f2259h;
                if (kp5Var != null && (recyclerView = kp5Var.y) != null) {
                    q adapter = recyclerView.getAdapter();
                    e98 e98Var = adapter instanceof e98 ? (e98) adapter : null;
                    if (e98Var != null && e98Var.getItemCount() != 0) {
                        int iV = ProfileFragment.v(i4, e98Var.getItemCount());
                        if (e98Var.j != iV) {
                            e98Var.j = iV;
                            e98Var.notifyItemRangeChanged(0, e98Var.getItemCount());
                        }
                        v layoutManager = recyclerView.getLayoutManager();
                        LinearLayoutManager linearLayoutManager = layoutManager instanceof LinearLayoutManager ? (LinearLayoutManager) layoutManager : null;
                        if (linearLayoutManager != null) {
                            linearLayoutManager.scrollToPositionWithOffset(0, 0);
                        }
                    }
                }
                return Unit.a;
            case 4:
                StsInfoBean stsInfoBean = (StsInfoBean) obj;
                if (profileFragment2.x().b == null) {
                    com.newleaf.app.android.victor.upload.b bVarX = profileFragment2.x();
                    stsInfoBean.getClass();
                    bVarX.c(stsInfoBean);
                } else {
                    com.newleaf.app.android.victor.upload.b bVarX2 = profileFragment2.x();
                    stsInfoBean.getClass();
                    bVarX2.getClass();
                    bVarX2.c(stsInfoBean);
                }
                return Unit.a;
            case 5:
                int iIntValue = ((Integer) obj).intValue();
                if (iIntValue == 1) {
                    Context contextRequireContext = profileFragment2.requireContext();
                    contextRequireContext.getClass();
                    new th(contextRequireContext).show();
                } else if (iIntValue == 2) {
                    SubscriptionCouponInfo subscriptionCouponInfo = ((a98) profileFragment2.l()).n;
                    if (subscriptionCouponInfo == null) {
                        Uri uri = Uri.parse("https://play.google.com/store/account/subscriptions?package=" + profileFragment2.requireContext().getPackageName());
                        try {
                            try {
                                Intent intent = new Intent("android.intent.action.VIEW", uri);
                                intent.setPackage("com.android.vending");
                                profileFragment2.startActivity(intent);
                            } catch (Exception unused) {
                                profileFragment2.startActivity(new Intent("android.intent.action.VIEW", uri));
                            }
                        } catch (Exception e4) {
                            e4.printStackTrace();
                        }
                    } else {
                        FragmentActivity fragmentActivityRequireActivity = profileFragment2.requireActivity();
                        fragmentActivityRequireActivity.getClass();
                        com.newleaf.app.android.victor.paylib.resume.b.a(fragmentActivityRequireActivity, subscriptionCouponInfo, null, 10, (com.newleaf.app.android.victor.profile.b) profileFragment2.j.getValue(), "main_scene", "profile_main", 0);
                    }
                    break;
                } else if (iIntValue != 3) {
                    FragmentActivity activity = profileFragment2.getActivity();
                    if (activity != null) {
                        ProfileFragment.w("my_vip_click");
                        ql4.D(activity, "profile_main", null, null, null, null, null, 0, "profile", null, 1532);
                        c cVar = lt8.a;
                        UserInfo userInfoB = xxa.a.B();
                        cVar.j1("appEntry_click", "profile", (userInfoB == null || (vipEntrance = userInfoB.getVipEntrance()) == null || (good = vipEntrance.getGood()) == null) ? null : String.valueOf(good.getRealRate()));
                    }
                } else {
                    ProfileFragment.w("click_double_vip_button");
                    int i5 = AisDoubleVipDetailActivity.F;
                    Context contextRequireContext2 = profileFragment2.requireContext();
                    contextRequireContext2.getClass();
                    Intent intent2 = new Intent(contextRequireContext2, (Class<?>) AisDoubleVipDetailActivity.class);
                    intent2.putExtra("_pre_page_name", "profile_main");
                    contextRequireContext2.startActivity(intent2);
                }
                return Unit.a;
            case 6:
                profileFragment2.z();
                ProfileFragment.w("show");
                return Unit.a;
            default:
                profileFragment2.y();
                return Unit.a;
        }
    }
}
