package defpackage;

import android.os.SystemClock;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.fragment.app.w;
import androidx.lifecycle.Lifecycle$State;
import androidx.lifecycle.b;
import androidx.recyclerview.widget.q;
import com.google.android.gms.ads.AdLoader;
import com.google.android.gms.ads.AdRequest;
import com.google.firebase.crashlytics.FirebaseCrashlytics;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.actor.ActorDetailActivity;
import com.newleaf.app.android.victor.ad.mapleAd.MapleAdActivity;
import com.newleaf.app.android.victor.base.multitype.ObservableArrayList;
import com.newleaf.app.android.victor.common.BookDetailActivity;
import com.newleaf.app.android.victor.common.BookDetailActivity$observe$lambda$0$$inlined$withOnResumed$1;
import com.newleaf.app.android.victor.common.vote.EpisodeVoteActivity;
import com.newleaf.app.android.victor.config.WebLoadStatus;
import com.newleaf.app.android.victor.dialog.ScoringDialog;
import com.newleaf.app.android.victor.dialog.web.ComebackWebDialog;
import com.newleaf.app.android.victor.dialog.web.IAPGiftWebDialog;
import com.newleaf.app.android.victor.hall.MainFragment;
import com.newleaf.app.android.victor.hall.bean.ItemPageList;
import com.newleaf.app.android.victor.hall.bean.RankingPageResponse;
import com.newleaf.app.android.victor.hall.discover.floating.ComebackFloatingView;
import com.newleaf.app.android.victor.hall.discover.newhall.DiscoverFilterRankingFragment;
import com.newleaf.app.android.victor.hall.discover.newhall.DiscoverWebFragment;
import com.newleaf.app.android.victor.hall.discover.newhall.viewmodel.d;
import com.newleaf.app.android.victor.hall.discover.newhall.viewmodel.h;
import com.newleaf.app.android.victor.hall.foryou.bean.ForYouChannelInfo;
import com.newleaf.app.android.victor.hall.foryou.fragment.ForYouNewBookFragment;
import com.newleaf.app.android.victor.interackPlayer.newunlock.InteractNewAdAndSubUnlockDialog;
import com.newleaf.app.android.victor.interackPlayer.newunlock.InteractNewPlayerPanelView;
import com.newleaf.app.android.victor.interackPlayer.newunlock.InteractNewSubscribeUnlockDialog;
import com.newleaf.app.android.victor.interackPlayer.newunlock.InteractNewWatchAdDialog;
import com.newleaf.app.android.victor.library.activity.HistoryViewAllActivity;
import com.newleaf.app.android.victor.login.email.EmailLoginActivity;
import com.newleaf.app.android.victor.login.email.v2.EmailLoginActivityV2;
import com.newleaf.app.android.victor.player.ad.c;
import com.newleaf.app.android.victor.profile.activateVip.AisChangePhoneNumberActivity;
import com.newleaf.app.android.victor.profile.mylist.MyListActivity;
import com.newleaf.app.android.victor.profile.myprops.coupons.MyCouponsFragment;
import com.newleaf.app.android.victor.profile.myprops.coupons.a;
import com.newleaf.app.android.victor.profile.myprops.props.MyPropsFragment;
import com.newleaf.app.android.victor.profile.rewards.EarnRewardsActivity;
import com.newleaf.app.android.victor.profile.setting.deleteaccount.DeleteAccountActivity;
import com.newleaf.app.android.victor.profile.setting.deleteaccount.v2.DeleteAccountActivityV2;
import com.newleaf.app.android.victor.rewards.EarnRewardsWebFragment;
import com.newleaf.app.android.victor.rewards.bindemail.BindEmailV2Activity;
import com.newleaf.app.android.victor.view.CountDownText;
import com.newleaf.app.android.victor.view.LoadFailView;
import com.newleaf.app.android.victor.view.MaxHeightRecyclerView;
import com.newleaf.app.android.victor.webReward.fragment.WebFragment2;
import java.util.LinkedHashSet;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.text.Regex;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class xa implements jc7 {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ xa(Object obj, int i2) {
        this.a = i2;
        this.b = obj;
    }

    @Override // defpackage.jc7
    public final void onChanged(Object obj) {
        bt1 bt1Var;
        ItemPageList lists;
        CharSequence charSequence;
        MaxHeightRecyclerView maxHeightRecyclerView;
        q adapter;
        LoadFailView loadFailView;
        y47 y47Var;
        LoadFailView loadFailView2;
        bt1 bt1Var2;
        int i2 = this.a;
        List<Object> listRankingItems = null;
        int i3 = 0;
        Object obj2 = this.b;
        switch (i2) {
            case 0:
                int i4 = ActorDetailActivity.E;
                ((ActorDetailActivity) obj2).K();
                return;
            case 1:
                int i5 = AisChangePhoneNumberActivity.F;
                ((AisChangePhoneNumberActivity) obj2).H();
                return;
            case 2:
                td0 td0Var = (td0) obj2;
                v69 v69Var = (v69) obj;
                if (v69Var == null) {
                    return;
                }
                v69 v69Var2 = td0Var.g;
                if (v69Var2 == null) {
                    td0Var.g = v69Var;
                    td0Var.j();
                    return;
                } else {
                    if (v69Var2 != v69Var) {
                        td0Var.g = v69Var;
                        td0Var.j();
                        td0Var.h();
                        return;
                    }
                    return;
                }
            case 3:
                int i6 = BindEmailV2Activity.G;
                ((BindEmailV2Activity) obj2).finish();
                return;
            case 4:
                BookDetailActivity bookDetailActivity = (BookDetailActivity) obj2;
                String str = (String) obj;
                int i7 = BookDetailActivity.I;
                try {
                    yt9 yt9Var = bookDetailActivity.F;
                    if (yt9Var != null) {
                        yt9Var.h(null);
                    }
                    bookDetailActivity.F = ki1.C(b.a(bookDetailActivity), null, null, new BookDetailActivity$observe$lambda$0$$inlined$withOnResumed$1(bookDetailActivity, null, bookDetailActivity, str), 3);
                    return;
                } catch (Exception unused) {
                    return;
                }
            case 5:
                ComebackFloatingView comebackFloatingView = (ComebackFloatingView) obj2;
                String str2 = (String) obj;
                int i8 = ComebackFloatingView.E;
                str2.getClass();
                if (!str2.equals("close")) {
                    if (str2.equals("show")) {
                        comebackFloatingView.setVisibility(0);
                        return;
                    }
                    return;
                } else {
                    if (comebackFloatingView.getParent() instanceof ViewGroup) {
                        ViewParent parent = comebackFloatingView.getParent();
                        parent.getClass();
                        ((ViewGroup) parent).removeView(comebackFloatingView);
                        return;
                    }
                    return;
                }
            case 6:
                ComebackWebDialog comebackWebDialog = (ComebackWebDialog) obj2;
                try {
                    obj.getClass();
                    WebLoadStatus webLoadStatus = (WebLoadStatus) obj;
                    WebFragment2 webFragment2 = comebackWebDialog.s;
                    ai aiVar = comebackWebDialog.x;
                    if (webFragment2 != null && webFragment2.D(webLoadStatus)) {
                        int statusType = webLoadStatus.getStatusType();
                        if (statusType != 1) {
                            if (statusType == 2) {
                                comebackWebDialog.f1978h = true;
                            } else if (statusType == 3) {
                                comebackWebDialog.dismissAllowingStateLoss();
                                aiVar.removeCallbacksAndMessages(null);
                            }
                        } else if (!comebackWebDialog.f1978h) {
                            Object param = webLoadStatus.getParam();
                            param.getClass();
                            if (((Integer) param).intValue() < 100 && !comebackWebDialog.n) {
                                comebackWebDialog.n = true;
                                aiVar.sendEmptyMessageDelayed(91, 500L);
                            }
                        }
                    }
                    return;
                } catch (Exception e) {
                    e.printStackTrace();
                    return;
                }
            case 7:
                CountDownText countDownText = (CountDownText) obj2;
                ((Integer) obj).getClass();
                int i9 = countDownText.f2347i;
                if (i9 >= 0) {
                    countDownText.setText(mq5.f(i9));
                    countDownText.f2347i--;
                    return;
                }
                if (countDownText.f2346h != null) {
                    ab6 ab6Var = ct1.a;
                    if (ab6Var.B().containsKey(1000)) {
                        bt1Var = (bt1) js1.g(1000, ab6Var.B());
                    } else {
                        bt1Var = new bt1(1000);
                        ab6Var.B().put(1000, bt1Var);
                    }
                    xa xaVar = countDownText.f2346h;
                    xaVar.getClass();
                    bt1Var.d(xaVar);
                }
                countDownText.f2346h = null;
                Function0 function0 = countDownText.downOverAction;
                if (function0 != null) {
                    function0.invoke();
                    return;
                }
                return;
            case 8:
                int i10 = DeleteAccountActivity.H;
                ((DeleteAccountActivity) obj2).finish();
                return;
            case 9:
                int i11 = DeleteAccountActivityV2.E;
                ((DeleteAccountActivityV2) obj2).finish();
                return;
            case 10:
                DiscoverFilterRankingFragment discoverFilterRankingFragment = (DiscoverFilterRankingFragment) obj2;
                if (((qs7) obj).e) {
                    RankingPageResponse rankingPageResponse = (RankingPageResponse) ((d) discoverFilterRankingFragment.l()).t.getValue();
                    if (rankingPageResponse != null && (lists = rankingPageResponse.getLists()) != null) {
                        listRankingItems = lists.rankingItems();
                    }
                    List<Object> list = listRankingItems;
                    if (list == null || list.isEmpty()) {
                        return;
                    }
                    ((d) discoverFilterRankingFragment.l()).m = true;
                    return;
                }
                return;
            case 11:
                DiscoverWebFragment discoverWebFragment = (DiscoverWebFragment) obj2;
                if (!((qs7) obj).e || (charSequence = (CharSequence) ((h) discoverWebFragment.l()).n.getValue()) == null || charSequence.length() == 0) {
                    return;
                }
                ((h) discoverWebFragment.l()).k = true;
                return;
            case 12:
                int i12 = EarnRewardsActivity.H;
                ((EarnRewardsActivity) obj2).I();
                return;
            case 13:
                WebFragment2 webFragment3 = ((EarnRewardsWebFragment) obj2).j;
                if (webFragment3 != null) {
                    Regex regex = WebFragment2.M;
                    webFragment3.y(false);
                    return;
                }
                return;
            case 14:
                int i13 = EmailLoginActivity.F;
                ((EmailLoginActivity) obj2).finish();
                return;
            case 15:
                int i14 = EmailLoginActivityV2.F;
                os6.a.b("EnterEmailActivity");
                ((EmailLoginActivityV2) obj2).finish();
                return;
            case 16:
                EpisodeVoteActivity episodeVoteActivity = (EpisodeVoteActivity) obj2;
                String str3 = (String) obj;
                int i15 = EpisodeVoteActivity.E;
                if (episodeVoteActivity.getLifecycle().b() == Lifecycle$State.RESUMED) {
                    try {
                        ScoringDialog scoringDialog = new ScoringDialog();
                        scoringDialog.o = "main_scene";
                        scoringDialog.p = "ranking_vote_page";
                        str3.getClass();
                        scoringDialog.q = str3;
                        w supportFragmentManager = episodeVoteActivity.getSupportFragmentManager();
                        supportFragmentManager.getClass();
                        scoringDialog.x(supportFragmentManager);
                        return;
                    } catch (Exception e2) {
                        e2.printStackTrace();
                        return;
                    }
                }
                return;
            case 17:
                ForYouNewBookFragment forYouNewBookFragment = (ForYouNewBookFragment) obj2;
                if (!forYouNewBookFragment.isResumed()) {
                    forYouNewBookFragment.f2042h = true;
                    return;
                }
                ForYouChannelInfo forYouChannelInfo = ((com.newleaf.app.android.victor.hall.foryou.viewmodel.d) forYouNewBookFragment.l()).f2050i;
                if (forYouChannelInfo != null) {
                    ((com.newleaf.app.android.victor.hall.foryou.viewmodel.d) forYouNewBookFragment.l()).k(forYouChannelInfo, true);
                    return;
                }
                return;
            case 18:
                HistoryViewAllActivity historyViewAllActivity = (HistoryViewAllActivity) obj2;
                int i16 = HistoryViewAllActivity.F;
                ((p8) historyViewAllActivity.B()).s.setTextColor(((Boolean) obj).booleanValue() ? pq1.getColor(historyViewAllActivity, R.color.color_ffffff_alpha_90) : pq1.getColor(historyViewAllActivity, R.color.color_4e4e4e));
                return;
            case 19:
                IAPGiftWebDialog iAPGiftWebDialog = (IAPGiftWebDialog) obj2;
                try {
                    obj.getClass();
                    WebLoadStatus webLoadStatus2 = (WebLoadStatus) obj;
                    WebFragment2 webFragment4 = iAPGiftWebDialog.x;
                    ai aiVar2 = iAPGiftWebDialog.z;
                    if (webFragment4 != null && webFragment4.D(webLoadStatus2)) {
                        int statusType2 = webLoadStatus2.getStatusType();
                        if (statusType2 != 1) {
                            if (statusType2 == 2) {
                                iAPGiftWebDialog.g = true;
                            } else if (statusType2 == 3) {
                                iAPGiftWebDialog.dismissAllowingStateLoss();
                                aiVar2.removeCallbacksAndMessages(null);
                            }
                        } else if (!iAPGiftWebDialog.g) {
                            Object param2 = webLoadStatus2.getParam();
                            param2.getClass();
                            if (((Integer) param2).intValue() >= 100) {
                                aiVar2.removeCallbacksAndMessages(null);
                            } else if (!iAPGiftWebDialog.k) {
                                iAPGiftWebDialog.k = true;
                                aiVar2.sendEmptyMessageDelayed(91, 500L);
                            }
                        }
                    }
                    return;
                } catch (Exception e3) {
                    e3.printStackTrace();
                    return;
                }
            case 20:
                InteractNewAdAndSubUnlockDialog interactNewAdAndSubUnlockDialog = (InteractNewAdAndSubUnlockDialog) obj2;
                ObservableArrayList observableArrayList = interactNewAdAndSubUnlockDialog.o;
                int size = observableArrayList.size();
                int i17 = 0;
                while (true) {
                    if (i17 >= size) {
                        return;
                    }
                    T t = observableArrayList.get(i17);
                    i17++;
                    int i18 = i3 + 1;
                    if (i3 < 0) {
                        cd1.n();
                        throw null;
                    }
                    if (t instanceof bta) {
                        z37 z37Var = (z37) interactNewAdAndSubUnlockDialog.c;
                        if (z37Var == null || (maxHeightRecyclerView = z37Var.t) == null || (adapter = maxHeightRecyclerView.getAdapter()) == null) {
                            return;
                        }
                        adapter.notifyItemChanged(i3, 1);
                        return;
                    }
                    i3 = i18;
                }
                break;
            case 21:
                q adapter2 = ((InteractNewPlayerPanelView) obj2).f2088i.u.getAdapter();
                if (adapter2 != null) {
                    adapter2.notifyItemRangeChanged(0, adapter2.getItemCount(), 1);
                    return;
                }
                return;
            case 22:
                InteractNewSubscribeUnlockDialog interactNewSubscribeUnlockDialog = (InteractNewSubscribeUnlockDialog) obj2;
                if (interactNewSubscribeUnlockDialog.n) {
                    return;
                }
                y47 y47Var2 = (y47) interactNewSubscribeUnlockDialog.c;
                if (y47Var2 != null && (loadFailView = y47Var2.r) != null && goa.k(loadFailView) && (y47Var = (y47) interactNewSubscribeUnlockDialog.c) != null && (loadFailView2 = y47Var.r) != null) {
                    loadFailView2.f();
                }
                interactNewSubscribeUnlockDialog.z();
                return;
            case 23:
                ((InteractNewWatchAdDialog) obj2).J();
                return;
            case 24:
                View view = (View) obj2;
                Boolean bool = (Boolean) obj;
                LinkedHashSet linkedHashSet = MainFragment.L;
                bool.getClass();
                view.setVisibility(bool.booleanValue() ? 0 : 8);
                return;
            case 25:
                MapleAdActivity mapleAdActivity = (MapleAdActivity) obj2;
                ((Integer) obj).getClass();
                int i19 = MapleAdActivity.G;
                ((l8) mapleAdActivity.C()).r.setProgress(mapleAdActivity.E);
                ((l8) mapleAdActivity.C()).t.setText(String.valueOf(mapleAdActivity.E));
                int i20 = mapleAdActivity.E;
                if (i20 != 0) {
                    mapleAdActivity.E = i20 - 1;
                    return;
                }
                if (mapleAdActivity.F != null) {
                    ab6 ab6Var2 = ct1.a;
                    if (ab6Var2.B().containsKey(1000)) {
                        bt1Var2 = (bt1) js1.g(1000, ab6Var2.B());
                    } else {
                        bt1Var2 = new bt1(1000);
                        ab6Var2.B().put(1000, bt1Var2);
                    }
                    xa xaVar2 = mapleAdActivity.F;
                    xaVar2.getClass();
                    bt1Var2.d(xaVar2);
                }
                mapleAdActivity.F = null;
                mapleAdActivity.K(true);
                return;
            case 26:
                MyCouponsFragment myCouponsFragment = (MyCouponsFragment) obj2;
                try {
                    if (myCouponsFragment.isAdded()) {
                        if ((myCouponsFragment.e != null ? 1 : 0) != 0) {
                            ((a) myCouponsFragment.l()).f2266h = "";
                            ((a) myCouponsFragment.l()).j(((a) myCouponsFragment.l()).f2266h);
                            return;
                        }
                        return;
                    }
                    return;
                } catch (Exception e4) {
                    FirebaseCrashlytics firebaseCrashlyticsC = ap3.c();
                    if (firebaseCrashlyticsC != null) {
                        firebaseCrashlyticsC.recordException(e4);
                        return;
                    }
                    return;
                }
            case 27:
                int i21 = MyListActivity.E;
                ((MyListActivity) obj2).H();
                return;
            case 28:
                MyPropsFragment myPropsFragment = (MyPropsFragment) obj2;
                try {
                    if (myPropsFragment.isAdded()) {
                        if ((myPropsFragment.e != null ? 1 : 0) != 0) {
                            ((com.newleaf.app.android.victor.profile.myprops.props.a) myPropsFragment.l()).j(true);
                            return;
                        }
                        return;
                    }
                    return;
                } catch (Exception e5) {
                    FirebaseCrashlytics firebaseCrashlyticsC2 = ap3.c();
                    if (firebaseCrashlyticsC2 != null) {
                        firebaseCrashlyticsC2.recordException(e5);
                        return;
                    }
                    return;
                }
            default:
                c cVar = (c) obj2;
                ((Integer) obj).getClass();
                for (String str4 : cVar.e().keySet()) {
                    zu6 zu6Var = (zu6) cVar.d().get(str4);
                    if (zu6Var != null && zu6Var.e == null && SystemClock.elapsedRealtime() - zu6Var.d > 3600000) {
                        zu6Var.d = SystemClock.elapsedRealtime();
                        bv6 bv6Var = (bv6) cVar.e().get(str4);
                        if (bv6Var != null) {
                            AdLoader adLoader = bv6Var.a;
                            if (!adLoader.isLoading()) {
                                adLoader.loadAd(new AdRequest.Builder().build());
                            }
                        }
                    }
                }
                return;
        }
    }
}
