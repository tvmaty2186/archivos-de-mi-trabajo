package defpackage;

import android.content.Context;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import com.google.android.gms.appset.AppSetIdInfo;
import com.jeremyliao.liveeventbus.LiveEventBus;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.base.UIStatus;
import com.newleaf.app.android.victor.config.EventBusConfigKt;
import com.newleaf.app.android.victor.hall.discover.floating.BaseWebFloatingView;
import com.newleaf.app.android.victor.login.phone.dialog.AisVipActivateDialog;
import com.newleaf.app.android.victor.net.exception.ErrException;
import com.newleaf.app.android.victor.player.ad.view.BaseVideoCardView;
import com.newleaf.app.android.victor.profile.about.AboutUsActivity;
import com.newleaf.app.android.victor.profile.activateVip.AisDoubleVipDetailActivity;
import com.newleaf.app.android.victor.profile.autounlock.AutoUnlockListActivity;
import com.newleaf.app.android.victor.profile.autounlock.AutoUnlockListActivity$showLoadingDialog$$inlined$withOnResumedTryCatch$1;
import com.newleaf.app.android.victor.profile.message.common.a;
import com.newleaf.app.android.victor.profile.setting.deleteaccount.AffirmDeleteAccountActivity;
import com.newleaf.app.android.victor.profile.wallet.BonusValidityRecordActivity;
import com.newleaf.app.android.victor.profile.wallet.bill.dialog.BillRecordFilterDialog;
import com.newleaf.app.android.victor.rewards.bindemail.BindEmailSuccessActivity;
import com.newleaf.app.android.victor.view.MaxDialogHeightNestedScrollView;
import com.newleaf.app.android.victor.view.MaxHeightRecyclerView;
import com.newleaf.app.android.victor.webReward.EarnRewardWebView;
import com.unity3d.ads.adplayer.AndroidFullscreenWebViewAdPlayer;
import com.unity3d.ads.core.data.datasource.AndroidAppSetIdDataSource;
import com.unity3d.ads.core.domain.events.AdRevenueObserver;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.json.b;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class b0 implements Function1 {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ b0(Object obj, int i2) {
        this.a = i2;
        this.b = obj;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        MaxDialogHeightNestedScrollView maxDialogHeightNestedScrollView;
        View view;
        MaxDialogHeightNestedScrollView maxDialogHeightNestedScrollView2;
        MaxHeightRecyclerView maxHeightRecyclerView;
        MaxHeightRecyclerView maxHeightRecyclerView2;
        int i2 = this.a;
        Object obj2 = this.b;
        switch (i2) {
            case 0:
                AboutUsActivity aboutUsActivity = (AboutUsActivity) obj2;
                Lazy lazy = aboutUsActivity.G;
                Integer num = (Integer) obj;
                int i3 = AboutUsActivity.I;
                if (num != null && num.intValue() == 1) {
                    ((xw5) lazy.getValue()).show();
                } else if (num != null && num.intValue() == -1) {
                    ((xw5) lazy.getValue()).dismiss();
                    aboutUsActivity.L();
                } else if (num != null && num.intValue() == 11) {
                    ((xw5) lazy.getValue()).dismiss();
                    rea.i(aboutUsActivity, ji1.o(R.string.network_exception_des));
                }
                return Unit.a;
            case 1:
                ((ErrException) obj).getClass();
                ((g0) obj2).b.setValue(11);
                return Unit.a;
            case 2:
                return obj == ((j0) obj2) ? "(this Collection)" : String.valueOf(obj);
            case 3:
                lk5 lk5Var = (lk5) obj2;
                b bVar = (b) obj;
                bVar.getClass();
                lk5Var.N((String) CollectionsKt.V(lk5Var.a), bVar);
                return Unit.a;
            case 4:
                o1 o1Var = (o1) obj2;
                Map.Entry entry = (Map.Entry) obj;
                k1 k1Var = o1.c;
                entry.getClass();
                StringBuilder sb = new StringBuilder();
                Object key = entry.getKey();
                sb.append(key == o1Var ? "(this Map)" : String.valueOf(key));
                sb.append('=');
                Object value = entry.getValue();
                sb.append(value != o1Var ? String.valueOf(value) : "(this Map)");
                return sb.toString();
            case 5:
                ((xy3) obj2).H.setVisibility(((Boolean) obj).booleanValue() ? 0 : 8);
                return Unit.a;
            case 6:
                return AdRevenueObserver.invoke$lambda$1((AdRevenueObserver) obj2, (Throwable) obj);
            case 7:
                AffirmDeleteAccountActivity affirmDeleteAccountActivity = (AffirmDeleteAccountActivity) obj2;
                Integer num2 = (Integer) obj;
                int i4 = AffirmDeleteAccountActivity.H;
                String string = affirmDeleteAccountActivity.getString(R.string.confirm_deletion);
                string.getClass();
                if (num2.intValue() > 0) {
                    string = string + "（" + num2 + "s）";
                } else {
                    ((j6) affirmDeleteAccountActivity.C()).s.setEnabled(true);
                    ((j6) affirmDeleteAccountActivity.C()).s.setTextColor(ji1.g(R.color.color_white));
                }
                ((j6) affirmDeleteAccountActivity.C()).s.setText(string);
                return Unit.a;
            case 8:
                mh mhVar = (mh) obj2;
                ((ErrException) obj).getClass();
                mhVar.b.setValue(11);
                com.newleaf.app.android.victor.profile.setting.deleteaccount.b.k("delete_fail", "delete_double_check", mhVar.n);
                return Unit.a;
            case 9:
                AisDoubleVipDetailActivity aisDoubleVipDetailActivity = (AisDoubleVipDetailActivity) obj2;
                int i5 = AisDoubleVipDetailActivity.F;
                ((v69) obj).getClass();
                try {
                    View view2 = ((l6) aisDoubleVipDetailActivity.B()).C;
                    view2.getClass();
                    u8b.a(view2, Integer.valueOf(z69.i()), Integer.valueOf(z69.i()));
                    ((l6) aisDoubleVipDetailActivity.B()).C.setBackground(new oh(0));
                    break;
                } catch (Exception e) {
                    e.printStackTrace();
                }
                return Unit.a;
            case 10:
                AisVipActivateDialog aisVipActivateDialog = (AisVipActivateDialog) obj2;
                ((v69) obj).getClass();
                try {
                    FragmentActivity activity = aisVipActivateDialog.getActivity();
                    if (activity == null || !u8b.n(activity)) {
                        wi2 wi2Var = (wi2) aisVipActivateDialog.c;
                        if (wi2Var != null && (maxDialogHeightNestedScrollView = wi2Var.r) != null) {
                            int i6 = MaxDialogHeightNestedScrollView.G;
                            maxDialogHeightNestedScrollView.z(0.8f, 0);
                        }
                    } else {
                        wi2 wi2Var2 = (wi2) aisVipActivateDialog.c;
                        if (wi2Var2 != null && (maxDialogHeightNestedScrollView2 = wi2Var2.r) != null) {
                            int i7 = MaxDialogHeightNestedScrollView.G;
                            maxDialogHeightNestedScrollView2.z(0.9f, 0);
                        }
                    }
                    aisVipActivateDialog.m(true);
                    wi2 wi2Var3 = (wi2) aisVipActivateDialog.c;
                    if (wi2Var3 != null && (view = wi2Var3.w) != null) {
                        view.setBackground(new rh(goa.g(16.0f)));
                    }
                    aisVipActivateDialog.y();
                    break;
                } catch (Exception e2) {
                    e2.printStackTrace();
                }
                return Unit.a;
            case 11:
                return AndroidAppSetIdDataSource.invoke$lambda$1((AndroidAppSetIdDataSource) obj2, (AppSetIdInfo) obj);
            case 12:
                return AndroidFullscreenWebViewAdPlayer.show$lambda$7((AndroidFullscreenWebViewAdPlayer) obj2, (Throwable) obj);
            case 13:
                aq aqVar = (aq) obj2;
                as5 as5Var = (as5) obj;
                as5Var.getClass();
                Boolean bool = aqVar.f;
                boolean z = as5Var.a;
                if (!Intrinsics.b(bool, Boolean.valueOf(z))) {
                    aqVar.f = Boolean.valueOf(z);
                    kr.a().execute(new ae(6, aqVar, as5Var));
                }
                return Unit.a;
            case 14:
                ((of9) obj2).r = ((Boolean) obj).booleanValue();
                return Unit.a;
            case 15:
                mr mrVar = (mr) obj2;
                as5 as5Var2 = (as5) obj;
                as5Var2.getClass();
                if (!mrVar.d && as5Var2.a != mrVar.c) {
                    mrVar.c = as5Var2.a;
                    mrVar.a.invoke();
                }
                return Unit.a;
            case 16:
                ((ErrException) obj).getClass();
                ((com.newleaf.app.android.victor.appchannel.b) obj2).b.setValue(11);
                return Unit.a;
            case 17:
                s42 s42Var = (s42) obj;
                s42Var.getClass();
                com.newleaf.app.android.victor.deeplink.b bVar2 = ((ox) obj2).a;
                bVar2.J(s42Var);
                bVar2.o();
                return Unit.a;
            case 18:
                AutoUnlockListActivity autoUnlockListActivity = (AutoUnlockListActivity) obj2;
                Boolean bool2 = (Boolean) obj;
                int i8 = AutoUnlockListActivity.G;
                bool2.getClass();
                ki1.C(androidx.lifecycle.b.a(autoUnlockListActivity), null, null, new AutoUnlockListActivity$showLoadingDialog$$inlined$withOnResumedTryCatch$1(autoUnlockListActivity, null, bool2.booleanValue(), autoUnlockListActivity), 3);
                return Unit.a;
            case 19:
                ((ErrException) obj).getClass();
                ((r60) obj2).f4016h.setValue(UIStatus.STATE_REQUEST_ERROR);
                return Unit.a;
            case 20:
                ((Boolean) obj).booleanValue();
                ((com.newleaf.app.android.victor.profile.setting.deleteaccount.b) obj2).f2284h.postValue(1);
                LiveEventBus.get(EventBusConfigKt.EVENT_DELETE_ACCOUNT_SUCCESS).post(Boolean.TRUE);
                return Unit.a;
            case 21:
                ErrException errException = (ErrException) obj;
                errException.getClass();
                rv.C(((a) obj2).g, "markMessageRead error:" + errException);
                return Unit.a;
            case 22:
                BaseVideoCardView baseVideoCardView = (BaseVideoCardView) obj2;
                v69 v69Var = (v69) obj;
                int i9 = BaseVideoCardView.r;
                v69Var.getClass();
                boolean z2 = v69Var.a;
                boolean z3 = v69Var.d;
                if (baseVideoCardView.p == z2 && baseVideoCardView.q == z3) {
                    return Unit.a;
                }
                baseVideoCardView.p = z2;
                baseVideoCardView.q = z3;
                baseVideoCardView.f(v69Var);
                return Unit.a;
            case 23:
                String str = (String) obj;
                int i10 = BaseWebFloatingView.A;
                str.getClass();
                EarnRewardWebView webView = ((BaseWebFloatingView) obj2).getC();
                if (webView != null) {
                    webView.a(str);
                }
                return Unit.a;
            case 24:
                nj0 nj0Var = (nj0) obj2;
                Long l = (Long) obj;
                try {
                    com.newleaf.app.android.victor.interackPlayer.viewmodel.a aVar = nj0Var.b;
                    l.getClass();
                    nj0Var.a(aVar, l.longValue());
                    break;
                } catch (Exception e3) {
                    nj0.c(ji1.v() ? "-1" : "-2", "", e3.toString());
                }
                return Unit.a;
            case 25:
                BillRecordFilterDialog billRecordFilterDialog = (BillRecordFilterDialog) obj2;
                ((v69) obj).getClass();
                try {
                    billRecordFilterDialog.m(true);
                    Context context = billRecordFilterDialog.getContext();
                    if (context == null || !u8b.o(context)) {
                        yi2 yi2Var = (yi2) billRecordFilterDialog.c;
                        if (yi2Var != null && (maxHeightRecyclerView = yi2Var.r) != null) {
                            maxHeightRecyclerView.e(goa.e(124.0f));
                        }
                    } else {
                        yi2 yi2Var2 = (yi2) billRecordFilterDialog.c;
                        if (yi2Var2 != null && (maxHeightRecyclerView2 = yi2Var2.r) != null) {
                            maxHeightRecyclerView2.e(goa.e(124.0f));
                        }
                    }
                    break;
                } catch (Exception e4) {
                    e4.printStackTrace();
                }
                return Unit.a;
            case 26:
                int i11 = BindEmailSuccessActivity.H;
                ((v69) obj).getClass();
                ((s6) ((BindEmailSuccessActivity) obj2).C()).q.setBackground(BindEmailSuccessActivity.K());
                return Unit.a;
            case 27:
                ErrException errException2 = (ErrException) obj;
                errException2.getClass();
                ((com.newleaf.app.android.victor.rewards.a) obj2).g.setValue(UIStatus.STATE_REQUEST_ERROR);
                rea.j(errException2.getMsg());
                return Unit.a;
            case 28:
                BonusValidityRecordActivity bonusValidityRecordActivity = (BonusValidityRecordActivity) obj2;
                Integer num3 = (Integer) obj;
                int i12 = BonusValidityRecordActivity.H;
                if (num3 != null && num3.intValue() == 1) {
                    ((v6) bonusValidityRecordActivity.C()).q.k();
                } else if (num3 != null && num3.intValue() == -1) {
                    ((v6) bonusValidityRecordActivity.C()).q.f();
                } else if (num3 != null && num3.intValue() == 4) {
                    ((v6) bonusValidityRecordActivity.C()).q.h();
                } else if (num3 != null && num3.intValue() == 11) {
                    ((v6) bonusValidityRecordActivity.C()).q.i();
                }
                return Unit.a;
            default:
                ((ErrException) obj).getClass();
                ((vo0) obj2).b.setValue(11);
                return Unit.a;
        }
    }
}
