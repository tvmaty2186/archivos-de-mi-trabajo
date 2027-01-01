package defpackage;

import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.recyclerview.widget.q;
import com.cms.ad.sdk.cache.SubSlotAdStatusManager;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.base.multitype.ObservableArrayList;
import com.newleaf.app.android.victor.base.multitype.ObservableListMultiTypeAdapter;
import com.newleaf.app.android.victor.config.WebLoadStatus;
import com.newleaf.app.android.victor.config.WebPageParams;
import com.newleaf.app.android.victor.dialog.VictorNoticeDialog;
import com.newleaf.app.android.victor.dialog.web.WebCustomDialog;
import com.newleaf.app.android.victor.hall.bean.RewardWebFloatingInfo;
import com.newleaf.app.android.victor.hall.discover.floating.RewardFloatingView;
import com.newleaf.app.android.victor.library.activity.NewHistoryViewAllActivity;
import com.newleaf.app.android.victor.login.rstvauth.RstvAuthActivity;
import com.newleaf.app.android.victor.login.rstvauth.RstvAuthViewModel;
import com.newleaf.app.android.victor.paylib.dialog.RechargeMethodDialog;
import com.newleaf.app.android.victor.paylib.dialog.RechargeMethodV2Dialog;
import com.newleaf.app.android.victor.player.newunlock.NewAdAndSubUnlockDialog;
import com.newleaf.app.android.victor.player.newunlock.NewPlayerPanelView;
import com.newleaf.app.android.victor.player.newunlock.NewSubscribeUnlockDialog;
import com.newleaf.app.android.victor.player.newunlock.NewWatchAdDialog;
import com.newleaf.app.android.victor.profile.setting.v2.SettingActivityV2;
import com.newleaf.app.android.victor.profile.setting.v2.SettingGroupActivityV2;
import com.newleaf.app.android.victor.util.g;
import com.newleaf.app.android.victor.view.LoadFailView;
import com.newleaf.app.android.victor.view.MaxHeightRecyclerView;
import com.newleaf.app.android.victor.view.RewardCoinsCountDownText;
import com.newleaf.app.android.victor.view.VerticalRollingView;
import com.newleaf.app.android.victor.webReward.RewardWebActivity;
import com.newleaf.app.android.victor.webReward.fragment.WebFragment2;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.collections.b;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class k17 implements jc7 {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ k17(Object obj, int i2) {
        this.a = i2;
        this.b = obj;
    }

    @Override // defpackage.jc7
    public final void onChanged(Object obj) {
        MaxHeightRecyclerView maxHeightRecyclerView;
        q adapter;
        LoadFailView loadFailView;
        y47 y47Var;
        LoadFailView loadFailView2;
        ObservableListMultiTypeAdapter observableListMultiTypeAdapter;
        ObservableListMultiTypeAdapter observableListMultiTypeAdapter2;
        bt1 bt1Var;
        String h5Id;
        WebPageParams webPageParams;
        int i2 = this.a;
        int i3 = 0;
        Object obj2 = this.b;
        switch (i2) {
            case 0:
                NewAdAndSubUnlockDialog newAdAndSubUnlockDialog = (NewAdAndSubUnlockDialog) obj2;
                ObservableArrayList observableArrayList = newAdAndSubUnlockDialog.q;
                int size = observableArrayList.size();
                int i4 = 0;
                while (true) {
                    if (i4 >= size) {
                        return;
                    }
                    T t = observableArrayList.get(i4);
                    i4++;
                    int i5 = i3 + 1;
                    if (i3 < 0) {
                        cd1.n();
                        throw null;
                    }
                    if (t instanceof bta) {
                        z37 z37Var = (z37) newAdAndSubUnlockDialog.c;
                        if (z37Var == null || (maxHeightRecyclerView = z37Var.t) == null || (adapter = maxHeightRecyclerView.getAdapter()) == null) {
                            return;
                        }
                        adapter.notifyItemChanged(i3, 1);
                        return;
                    }
                    i3 = i5;
                }
                break;
            case 1:
                int i6 = NewHistoryViewAllActivity.F;
                ((q8) ((NewHistoryViewAllActivity) obj2).B()).r.setImageResource(((Boolean) obj).booleanValue() ? R.drawable.ic_rs_texticon_default_primary_mylist_edit_24 : R.drawable.icon_mylist_edit_unvalid);
                return;
            case 2:
                q adapter2 = ((NewPlayerPanelView) obj2).w.u.getAdapter();
                if (adapter2 != null) {
                    adapter2.notifyItemRangeChanged(0, adapter2.getItemCount(), 1);
                    return;
                }
                return;
            case 3:
                NewSubscribeUnlockDialog newSubscribeUnlockDialog = (NewSubscribeUnlockDialog) obj2;
                if (newSubscribeUnlockDialog.o) {
                    return;
                }
                y47 y47Var2 = (y47) newSubscribeUnlockDialog.c;
                if (y47Var2 != null && (loadFailView = y47Var2.r) != null && goa.k(loadFailView) && (y47Var = (y47) newSubscribeUnlockDialog.c) != null && (loadFailView2 = y47Var.r) != null) {
                    loadFailView2.f();
                }
                newSubscribeUnlockDialog.z();
                return;
            case 4:
                ((NewWatchAdDialog) obj2).I();
                return;
            case 5:
                RechargeMethodDialog rechargeMethodDialog = (RechargeMethodDialog) obj2;
                ((Integer) obj).getClass();
                LinkedHashMap linkedHashMap = rechargeMethodDialog.w;
                LinkedHashMap linkedHashMap2 = rechargeMethodDialog.v;
                if (linkedHashMap2.isEmpty()) {
                    rechargeMethodDialog.H();
                    return;
                }
                boolean z = false;
                boolean z2 = false;
                for (Map.Entry entry : b.p(linkedHashMap2).entrySet()) {
                    int iIntValue = ((Number) entry.getKey()).intValue();
                    dl2 dl2Var = (dl2) entry.getValue();
                    wn8 wn8Var = (wn8) linkedHashMap.get(Integer.valueOf(iIntValue));
                    String strZ = wn8Var != null ? RechargeMethodDialog.z(wn8Var) : null;
                    if (strZ == null || strZ.length() == 0) {
                        AppCompatTextView appCompatTextView = dl2Var.u;
                        appCompatTextView.getClass();
                        appCompatTextView.setVisibility(8);
                        linkedHashMap2.remove(Integer.valueOf(iIntValue));
                        linkedHashMap.remove(Integer.valueOf(iIntValue));
                        z2 = true;
                    } else {
                        AppCompatTextView appCompatTextView2 = dl2Var.u;
                        appCompatTextView2.getClass();
                        appCompatTextView2.setVisibility(0);
                        appCompatTextView2.setText(strZ);
                        RechargeMethodDialog.C(appCompatTextView2, strZ);
                        z = true;
                    }
                }
                if (!z) {
                    rechargeMethodDialog.H();
                }
                if (!z2 || (observableListMultiTypeAdapter = rechargeMethodDialog.q) == null) {
                    return;
                }
                observableListMultiTypeAdapter.notifyDataSetChanged();
                return;
            case 6:
                RechargeMethodV2Dialog rechargeMethodV2Dialog = (RechargeMethodV2Dialog) obj2;
                ((Integer) obj).getClass();
                LinkedHashMap linkedHashMap3 = rechargeMethodV2Dialog.v;
                LinkedHashMap linkedHashMap4 = rechargeMethodV2Dialog.u;
                if (linkedHashMap4.isEmpty()) {
                    rechargeMethodV2Dialog.M();
                    return;
                }
                boolean z3 = false;
                boolean z4 = false;
                for (Map.Entry entry2 : b.p(linkedHashMap4).entrySet()) {
                    int iIntValue2 = ((Number) entry2.getKey()).intValue();
                    zl2 zl2Var = (zl2) entry2.getValue();
                    co8 co8Var = (co8) linkedHashMap3.get(Integer.valueOf(iIntValue2));
                    String strA = co8Var != null ? RechargeMethodV2Dialog.A(co8Var) : null;
                    if (strA == null || strA.length() == 0) {
                        AppCompatTextView appCompatTextView3 = zl2Var.x;
                        appCompatTextView3.getClass();
                        appCompatTextView3.setVisibility(8);
                        linkedHashMap4.remove(Integer.valueOf(iIntValue2));
                        linkedHashMap3.remove(Integer.valueOf(iIntValue2));
                        z4 = true;
                    } else {
                        AppCompatTextView appCompatTextView4 = zl2Var.x;
                        appCompatTextView4.getClass();
                        appCompatTextView4.setVisibility(0);
                        appCompatTextView4.setText(strA);
                        RechargeMethodV2Dialog.E(appCompatTextView4, strA);
                        z3 = true;
                    }
                }
                if (!z3) {
                    rechargeMethodV2Dialog.M();
                }
                if (!z4 || (observableListMultiTypeAdapter2 = rechargeMethodV2Dialog.n) == null) {
                    return;
                }
                observableListMultiTypeAdapter2.notifyDataSetChanged();
                return;
            case 7:
                RewardCoinsCountDownText rewardCoinsCountDownText = (RewardCoinsCountDownText) obj2;
                ((Integer) obj).getClass();
                long j = rewardCoinsCountDownText.f2380i;
                if (j >= 0) {
                    rewardCoinsCountDownText.setText(rewardCoinsCountDownText.h(j));
                    rewardCoinsCountDownText.f2380i--;
                    return;
                }
                if (rewardCoinsCountDownText.f2379h != null) {
                    ab6 ab6Var = ct1.a;
                    if (ab6Var.B().containsKey(1000)) {
                        bt1Var = (bt1) js1.g(1000, ab6Var.B());
                    } else {
                        bt1Var = new bt1(1000);
                        ab6Var.B().put(1000, bt1Var);
                    }
                    k17 k17Var = rewardCoinsCountDownText.f2379h;
                    k17Var.getClass();
                    bt1Var.d(k17Var);
                }
                rewardCoinsCountDownText.f2379h = null;
                Function0 function0 = rewardCoinsCountDownText.downOverAction;
                if (function0 != null) {
                    function0.invoke();
                    return;
                }
                return;
            case 8:
                RewardFloatingView rewardFloatingView = (RewardFloatingView) obj2;
                String str = (String) obj;
                int i7 = RewardFloatingView.F;
                str.getClass();
                if (!str.equals("close")) {
                    if (str.equals("show")) {
                        rewardFloatingView.setVisibility(0);
                        return;
                    }
                    return;
                }
                if (rewardFloatingView.getParent() instanceof ViewGroup) {
                    ViewParent parent = rewardFloatingView.getParent();
                    parent.getClass();
                    ((ViewGroup) parent).removeView(rewardFloatingView);
                }
                g gVar = g.a;
                RewardWebFloatingInfo rewardWebFloatingInfo = rewardFloatingView.B;
                if (rewardWebFloatingInfo == null || (h5Id = rewardWebFloatingInfo.getH5Id()) == null) {
                    h5Id = "";
                }
                int iG = g.g(h5Id);
                g58 g58Var = g.b;
                if (g58Var != null) {
                    g58Var.h(iG + 1, dv9.k(h5Id, SubSlotAdStatusManager.SPLIT_S, xxa.a.A(), "#discover_h5_floating_manual_close_count"));
                    return;
                } else {
                    Intrinsics.h("preferences");
                    throw null;
                }
            case 9:
                RewardWebActivity rewardWebActivity = (RewardWebActivity) obj2;
                int i8 = RewardWebActivity.H;
                try {
                    obj.getClass();
                    WebLoadStatus webLoadStatus = (WebLoadStatus) obj;
                    WebFragment2 webFragment2 = rewardWebActivity.G;
                    if (webFragment2 != null && webFragment2.D(webLoadStatus) && webLoadStatus.getStatusType() == 2 && (webPageParams = rewardWebActivity.E) != null && rewardWebActivity.F && Intrinsics.b(webPageParams.getAppEntry(), "deeplink")) {
                        rewardWebActivity.F = false;
                        return;
                    }
                    return;
                } catch (Exception e) {
                    e.printStackTrace();
                    return;
                }
            case 10:
                int i9 = RstvAuthActivity.I;
                ((RstvAuthViewModel) ((RstvAuthActivity) obj2).D()).p();
                return;
            case 11:
                w69 w69Var = (w69) obj2;
                v69 v69Var = (v69) obj;
                v69Var.getClass();
                v69 v69Var2 = w69Var.c;
                if (v69Var2 == null) {
                    w69Var.c = v69Var;
                    return;
                } else {
                    if (v69Var2.equals(v69Var)) {
                        return;
                    }
                    w69Var.c = v69Var;
                    w69Var.b.invoke(v69Var);
                    return;
                }
            case 12:
                int i10 = SettingActivityV2.J;
                ((SettingActivityV2) obj2).finish();
                return;
            case 13:
                int i11 = SettingGroupActivityV2.H;
                ((SettingGroupActivityV2) obj2).finish();
                return;
            case 14:
                ((Integer) obj).getClass();
                VerticalRollingView.a((VerticalRollingView) obj2);
                return;
            case 15:
                VictorNoticeDialog victorNoticeDialog = (VictorNoticeDialog) obj2;
                victorNoticeDialog.o = true;
                victorNoticeDialog.dismissAllowingStateLoss();
                return;
            default:
                WebCustomDialog webCustomDialog = (WebCustomDialog) obj2;
                try {
                    obj.getClass();
                    WebLoadStatus webLoadStatus2 = (WebLoadStatus) obj;
                    WebFragment2 webFragment3 = webCustomDialog.v;
                    ai aiVar = webCustomDialog.C;
                    if (webFragment3 != null && webFragment3.D(webLoadStatus2)) {
                        int statusType = webLoadStatus2.getStatusType();
                        if (statusType != 1) {
                            if (statusType == 2) {
                                webCustomDialog.f1988h = true;
                            } else if (statusType == 3) {
                                webCustomDialog.dismissAllowingStateLoss();
                                aiVar.removeCallbacksAndMessages(null);
                            }
                        } else if (!webCustomDialog.f1988h) {
                            Object param = webLoadStatus2.getParam();
                            param.getClass();
                            if (((Integer) param).intValue() < 100 && !webCustomDialog.f1989i) {
                                webCustomDialog.f1989i = true;
                                aiVar.sendEmptyMessageDelayed(91, 500L);
                            }
                        }
                    }
                    return;
                } catch (Exception e2) {
                    e2.printStackTrace();
                    return;
                }
        }
    }
}
