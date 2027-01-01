package defpackage;

import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.a;
import androidx.fragment.app.w;
import com.crazymaple.common.base.AppConfig;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.base.UIStatus;
import com.newleaf.app.android.victor.bean.SkinConfig;
import com.newleaf.app.android.victor.common.WebPerformanceReport$WebActionInfo;
import com.newleaf.app.android.victor.common.vote.EpisodeVoteActivity;
import com.newleaf.app.android.victor.common.vote.EpisodeVoteDialog;
import com.newleaf.app.android.victor.common.vote.v2.EpisodeVoteChannelFragment;
import com.newleaf.app.android.victor.config.CommonWebViewConfigKt;
import com.newleaf.app.android.victor.config.WebPageParams;
import com.newleaf.app.android.victor.dialog.web.H5PopupDialog;
import com.newleaf.app.android.victor.hall.discover.newhall.DiscoverFilterRankingBookFragment;
import com.newleaf.app.android.victor.hall.discover.newhall.DiscoverWebFragment;
import com.newleaf.app.android.victor.hall.discover.newhall.viewmodel.d;
import com.newleaf.app.android.victor.hall.discover.newhall.viewmodel.h;
import com.newleaf.app.android.victor.hall.discover.viewmodel.c;
import com.newleaf.app.android.victor.hall.foryou.bean.ForYouChannelInfo;
import com.newleaf.app.android.victor.hall.foryou.bean.ForYouChannelResp;
import com.newleaf.app.android.victor.hall.ranking.FilterRankingBookFragment;
import com.newleaf.app.android.victor.hall.tag.FilterTagBookActivity;
import com.newleaf.app.android.victor.login.email.EmailCodeVerifyActivity;
import com.newleaf.app.android.victor.login.email.EmailOperateSuccessActivity;
import com.newleaf.app.android.victor.login.email.EmailSignUpActivity;
import com.newleaf.app.android.victor.login.email.ForgetEmailPasswordActivity;
import com.newleaf.app.android.victor.login.email.e;
import com.newleaf.app.android.victor.login.email.v2.EmailSuccessActivity;
import com.newleaf.app.android.victor.manager.k;
import com.newleaf.app.android.victor.net.exception.ErrException;
import com.newleaf.app.android.victor.player.exitRecommend.ExitPlayRetainDialog;
import com.newleaf.app.android.victor.player.exitRecommend.ExitRetainRewardDialog;
import com.newleaf.app.android.victor.rewards.EarnRewardsWebFragment;
import com.newleaf.app.android.victor.skin.b;
import com.newleaf.app.android.victor.util.g;
import com.newleaf.app.android.victor.view.LoadFailView;
import com.newleaf.app.android.victor.webReward.WebPerformanceData;
import com.newleaf.app.android.victor.webReward.WebPerformanceParams;
import com.newleaf.app.android.victor.webReward.fragment.WebFragment2;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class kp2 implements Function1 {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ kp2(u7 u7Var, EmailSignUpActivity emailSignUpActivity) {
        this.a = 13;
        this.b = u7Var;
    }

    /* JADX WARN: Code duplicated, block: B:158:0x0305  */
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i2;
        String action;
        String string;
        kx8 kx8Var;
        lt0 lt0VarSource;
        String version;
        int i3 = this.a;
        String str = "";
        int i4 = 2;
        int i5 = 1;
        Object obj2 = this.b;
        switch (i3) {
            case 0:
                DiscoverFilterRankingBookFragment discoverFilterRankingBookFragment = (DiscoverFilterRankingBookFragment) obj2;
                UIStatus uIStatus = (UIStatus) obj;
                i2 = uIStatus != null ? lp2.$EnumSwitchMapping$0[uIStatus.ordinal()] : -1;
                if (i2 == 1) {
                    ((d) discoverFilterRankingBookFragment.l()).w = true;
                    ((lz3) discoverFilterRankingBookFragment.k()).s.A(true);
                } else if (i2 != 2) {
                    Unit unit = Unit.a;
                } else {
                    ((d) discoverFilterRankingBookFragment.l()).w = false;
                    ((lz3) discoverFilterRankingBookFragment.k()).s.A(false);
                }
                Handler mainHandler = AppConfig.INSTANCE.getMainHandler();
                if (mainHandler != null) {
                    mainHandler.postDelayed(new qo2(discoverFilterRankingBookFragment, i4), 200L);
                }
                return Unit.a;
            case 1:
                qq2 qq2Var = (qq2) obj2;
                Integer num = (Integer) obj;
                if (num != null && num.intValue() == 2) {
                    qq2Var.c.clear();
                }
                return Unit.a;
            case 2:
                uq2 uq2Var = (uq2) obj2;
                Integer num2 = (Integer) obj;
                if (num2 != null && num2.intValue() == 2) {
                    uq2Var.c.clear();
                }
                return Unit.a;
            case 3:
                vq2 vq2Var = (vq2) obj2;
                Integer num3 = (Integer) obj;
                if (num3 != null && num3.intValue() == 2) {
                    vq2Var.c.clear();
                }
                return Unit.a;
            case 4:
                ((Throwable) obj).getClass();
                ((LoadFailView) obj2).i();
                return Unit.a;
            case 5:
                ErrException errException = (ErrException) obj;
                HashMap map = c.z;
                errException.getClass();
                ((kp2) obj2).invoke(errException);
                rv.B("DiscoverViewModel requestRankBooks Exception=" + errException);
                return Unit.a;
            case 6:
                DiscoverWebFragment discoverWebFragment = (DiscoverWebFragment) obj2;
                String strE = do3.e((int) z69.o(z69.b + discoverWebFragment.A()), (String) obj, "&statusBarHeight=");
                Context context = discoverWebFragment.getContext();
                if (context != null) {
                    strE = yk7.f(context, strE);
                }
                zy5 zy5Var = zy5.a;
                zy5.a.f("reelshort", "HallWebFragment(),load url --> ".concat(strE));
                WebFragment2 webFragment2 = new WebFragment2();
                Bundle bundle = new Bundle();
                bundle.putParcelable(CommonWebViewConfigKt.WEBPAGE_CONFIG, new WebPageParams(null, strE, "discover", "main_scene", null, false, 0, "DiscoverWebFragment", null, null, null, null, null, null, null, null, null, false, null, false, 1048433, null));
                webFragment2.setArguments(bundle);
                w childFragmentManager = discoverWebFragment.getChildFragmentManager();
                childFragmentManager.getClass();
                a aVar = new a(childFragmentManager);
                aVar.d(R.id.web_container, webFragment2, "WebFragment");
                aVar.f(false);
                return Unit.a;
            case 7:
                ErrException errException2 = (ErrException) obj;
                errException2.getClass();
                ((h) obj2).l.setValue(UIStatus.STATE_REQUEST_ERROR);
                rv.C("DiscoverWebViewModel", "--getFirstNetData exception=" + errException2 + " --");
                return Unit.a;
            case 8:
                EarnRewardsWebFragment earnRewardsWebFragment = (EarnRewardsWebFragment) obj2;
                WebPerformanceParams webPerformanceParams = (WebPerformanceParams) obj;
                webPerformanceParams.getClass();
                WebPerformanceData data = webPerformanceParams.getData();
                if (data != null && (action = data.getAction()) != null) {
                    str = action;
                }
                WebPerformanceData data2 = webPerformanceParams.getData();
                long timestamp = data2 != null ? data2.getTimestamp() : 0L;
                WebPerformanceData data3 = webPerformanceParams.getData();
                WebPerformanceReport$WebActionInfo webPerformanceReport$WebActionInfo = new WebPerformanceReport$WebActionInfo(str, timestamp, data3 != null ? data3.is_offline_pack() : 0);
                ArrayList arrayList = earnRewardsWebFragment.n;
                arrayList.add(webPerformanceReport$WebActionInfo);
                if (webPerformanceParams.getComplete()) {
                    zy5 zy5Var2 = zy5.a;
                    zy5.a.f("reelshort", "WebView trace complete, action report");
                    List listQ0 = CollectionsKt.q0(arrayList);
                    arrayList.clear();
                    q57.h(earnRewardsWebFragment.m, earnRewardsWebFragment.l, listQ0);
                }
                return Unit.a;
            case 9:
                int i6 = EmailCodeVerifyActivity.F;
                ((String) obj).getClass();
                ((p7) obj2).z.setEnabled(true);
                return Unit.a;
            case 10:
                e eVar = (e) obj2;
                ErrException errException3 = (ErrException) obj;
                if (Intrinsics.b(errException3.getCode(), "20007") || Intrinsics.b(errException3.getCode(), "20008")) {
                    mr6 mr6Var = eVar.m;
                    String code = errException3.getCode();
                    code.getClass();
                    if (code.equals("20007")) {
                        string = os6.a.d().getString(R.string.email_err_or_password_err);
                        string.getClass();
                    } else if (code.equals("20008")) {
                        string = os6.a.d().getString(R.string.too_frequent_operatio);
                        string.getClass();
                    } else {
                        string = "";
                    }
                    mr6Var.setValue(string);
                } else {
                    eVar.m.setValue("");
                    bxb.E(errException3);
                }
                com.newleaf.app.android.victor.report.kissreport.c cVar = lt8.a;
                String code2 = errException3.getCode();
                String str2 = code2 == null ? "" : code2;
                String message = errException3.getMessage();
                com.newleaf.app.android.victor.report.kissreport.c.r(cVar, str2, message == null ? "" : message, "binding", null, null, 120);
                return Unit.a;
            case 11:
                int i7 = EmailOperateSuccessActivity.F;
                ((v69) obj).getClass();
                ((s7) ((EmailOperateSuccessActivity) obj2).C()).q.setBackground(EmailOperateSuccessActivity.K());
                return Unit.a;
            case 12:
                Lazy lazy = ((EmailSignUpActivity) obj2).E;
                UIStatus uIStatus2 = (UIStatus) obj;
                int i8 = EmailSignUpActivity.F;
                i2 = uIStatus2 != null ? e73.$EnumSwitchMapping$0[uIStatus2.ordinal()] : -1;
                if (i2 == 1) {
                    ((xw5) lazy.getValue()).show();
                } else if (i2 == 2) {
                    ((xw5) lazy.getValue()).dismiss();
                }
                return Unit.a;
            case 13:
                u7 u7Var = (u7) obj2;
                int i9 = EmailSignUpActivity.F;
                ((v69) obj).getClass();
                try {
                    u7Var.q.setBackground(EmailSignUpActivity.K());
                    break;
                } catch (Exception e) {
                    e.printStackTrace();
                }
                return Unit.a;
            case 14:
                EmailSuccessActivity emailSuccessActivity = (EmailSuccessActivity) obj2;
                int i10 = EmailSuccessActivity.E;
                ((v69) obj).getClass();
                try {
                    View view = ((v7) emailSuccessActivity.C()).q;
                    view.getClass();
                    yzb.J(view);
                    break;
                } catch (Exception e2) {
                    e2.printStackTrace();
                }
                return Unit.a;
            case 15:
                EpisodeVoteActivity episodeVoteActivity = (EpisodeVoteActivity) obj2;
                int i11 = EpisodeVoteActivity.E;
                ((vd7) obj).getClass();
                Fragment fragmentD = episodeVoteActivity.getSupportFragmentManager().D("VoteFragment");
                if (fragmentD == null) {
                    episodeVoteActivity.finish();
                } else {
                    EpisodeVoteChannelFragment episodeVoteChannelFragment = fragmentD instanceof EpisodeVoteChannelFragment ? (EpisodeVoteChannelFragment) fragmentD : null;
                    if (episodeVoteChannelFragment == null || !episodeVoteChannelFragment.L()) {
                        episodeVoteActivity.finish();
                    }
                }
                return Unit.a;
            case 16:
                com.newleaf.app.android.victor.common.vote.v2.c cVar2 = (com.newleaf.app.android.victor.common.vote.v2.c) obj2;
                ErrException errException4 = (ErrException) obj;
                String code3 = errException4.getCode();
                int iHashCode = code3.hashCode();
                if (iHashCode != 1445) {
                    if (iHashCode != 1448) {
                        if (iHashCode == 1449 && code3.equals("-6")) {
                            cVar2.g.setValue(UIStatus.STATE_REQUEST_ERROR);
                        }
                    } else if (code3.equals("-5")) {
                        cVar2.g.setValue(UIStatus.STATE_REQUEST_ERROR);
                    }
                } else if (code3.equals("-2")) {
                    cVar2.g.setValue(UIStatus.STATE_NET_ERROR);
                }
                String message2 = errException4.getMessage();
                if (message2 != null && message2.length() > 0) {
                    rea.j(message2);
                }
                return Unit.a;
            case 17:
                ((v69) obj).getClass();
                ((EpisodeVoteDialog) obj2).j();
                return Unit.a;
            case 18:
                com.newleaf.app.android.victor.common.vote.v2.d dVar = (com.newleaf.app.android.victor.common.vote.v2.d) obj2;
                ErrException errException5 = (ErrException) obj;
                String code4 = errException5.getCode();
                int iHashCode2 = code4.hashCode();
                if (iHashCode2 != 1445) {
                    if (iHashCode2 != 1448) {
                        if (iHashCode2 == 1449 && code4.equals("-6")) {
                            dVar.g.setValue(UIStatus.STATE_REQUEST_ERROR);
                        }
                    } else if (code4.equals("-5")) {
                        dVar.g.setValue(UIStatus.STATE_REQUEST_ERROR);
                    }
                } else if (code4.equals("-2")) {
                    dVar.g.setValue(UIStatus.STATE_NET_ERROR);
                }
                String message3 = errException5.getMessage();
                if (message3 != null && message3.length() > 0) {
                    rea.j(message3);
                }
                return Unit.a;
            case 19:
                ExitPlayRetainDialog exitPlayRetainDialog = (ExitPlayRetainDialog) obj2;
                ((v69) obj).getClass();
                try {
                    exitPlayRetainDialog.m(true);
                    exitPlayRetainDialog.D();
                    exitPlayRetainDialog.A();
                    break;
                } catch (Exception e3) {
                    e3.printStackTrace();
                }
                return Unit.a;
            case 20:
                ((v69) obj).getClass();
                ((ExitRetainRewardDialog) obj2).m(true);
                return Unit.a;
            case 21:
                b bVar = (b) obj2;
                fx8 fx8Var = (fx8) obj;
                if (fx8Var.d == 200 && (kx8Var = fx8Var.g) != null && (lt0VarSource = kx8Var.getSource()) != null) {
                    InputStream inputStream = lt0VarSource.inputStream();
                    String str3 = b.c + ".zip";
                    ex0.k(inputStream, str3);
                    bVar.getClass();
                    try {
                        rv.s0(str3, b.b);
                        g gVar = g.a;
                        SkinConfig skin_cfg = k.k.r().getSkin_cfg();
                        if (skin_cfg != null && (version = skin_cfg.getVersion()) != null) {
                            str = version;
                        }
                        g58 g58Var = g.b;
                        if (g58Var == null) {
                            Intrinsics.h("preferences");
                            throw null;
                        }
                        g58Var.j("festival_skin_version", str);
                        bVar.b();
                    } catch (Exception e4) {
                        e4.printStackTrace();
                    }
                }
                return Unit.a;
            case 22:
                FilterRankingBookFragment filterRankingBookFragment = (FilterRankingBookFragment) obj2;
                UIStatus uIStatus3 = (UIStatus) obj;
                i2 = uIStatus3 != null ? dn3.$EnumSwitchMapping$0[uIStatus3.ordinal()] : -1;
                if (i2 == 1) {
                    ((com.newleaf.app.android.victor.hall.ranking.b) filterRankingBookFragment.l()).r = true;
                    ((qz3) filterRankingBookFragment.k()).s.A(true);
                } else if (i2 != 2) {
                    Unit unit2 = Unit.a;
                } else {
                    ((com.newleaf.app.android.victor.hall.ranking.b) filterRankingBookFragment.l()).r = false;
                    ((qz3) filterRankingBookFragment.k()).s.A(false);
                }
                Handler mainHandler2 = AppConfig.INSTANCE.getMainHandler();
                if (mainHandler2 != null) {
                    mainHandler2.postDelayed(new qo2(filterRankingBookFragment, 25), 200L);
                }
                return Unit.a;
            case 23:
                com.newleaf.app.android.victor.hall.ranking.b bVar2 = (com.newleaf.app.android.victor.hall.ranking.b) obj2;
                ((ErrException) obj).getClass();
                bVar2.g.clear();
                bVar2.j.setValue(UIStatus.STATE_REQUEST_ERROR);
                return Unit.a;
            case 24:
                FilterTagBookActivity filterTagBookActivity = (FilterTagBookActivity) obj2;
                UIStatus uIStatus4 = (UIStatus) obj;
                int i12 = FilterTagBookActivity.H;
                i2 = uIStatus4 != null ? ln3.$EnumSwitchMapping$0[uIStatus4.ordinal()] : -1;
                if (i2 == 1) {
                    ((com.newleaf.app.android.victor.hall.tag.a) filterTagBookActivity.D()).r = true;
                    ((a8) filterTagBookActivity.C()).s.A(true);
                } else if (i2 != 2) {
                    Unit unit3 = Unit.a;
                } else {
                    ((com.newleaf.app.android.victor.hall.tag.a) filterTagBookActivity.D()).r = false;
                    ((a8) filterTagBookActivity.C()).s.A(false);
                }
                Handler mainHandler3 = AppConfig.INSTANCE.getMainHandler();
                if (mainHandler3 != null) {
                    mainHandler3.postDelayed(new in3(filterTagBookActivity, i5), 200L);
                }
                return Unit.a;
            case 25:
                ArrayList arrayList2 = new ArrayList();
                arrayList2.add(new ForYouChannelInfo(1, 100, ""));
                ((com.newleaf.app.android.victor.hall.foryou.viewmodel.a) obj2).f2047h.setValue(new ForYouChannelResp(1, arrayList2, null, 4, null));
                return Unit.a;
            case 26:
                com.newleaf.app.android.victor.hall.foryou.manage.a aVar2 = (com.newleaf.app.android.victor.hall.foryou.manage.a) obj2;
                boolean zBooleanValue = ((Boolean) obj).booleanValue();
                j8c j8cVarI = aVar2.i(aVar2.m);
                if (j8cVarI != null && zBooleanValue) {
                    rf5 rf5Var = (rf5) j8cVarI.b;
                    ConstraintLayout constraintLayout = rf5Var != null ? rf5Var.q.u : null;
                    if (constraintLayout != null) {
                        constraintLayout.setVisibility(8);
                    }
                }
                aVar2.m(zBooleanValue ? 2 : 1, "show");
                return Unit.a;
            case 27:
                com.newleaf.app.android.victor.hall.foryou.viewmodel.e eVar2 = (com.newleaf.app.android.victor.hall.foryou.viewmodel.e) obj2;
                ((ErrException) obj).getClass();
                eVar2.m = false;
                eVar2.f2051h.setValue(eVar2.g.isEmpty() ? UIStatus.STATE_REQUEST_ERROR : UIStatus.STATE_HIDE_LOADING);
                eVar2.f2052i.setValue(Boolean.FALSE);
                return Unit.a;
            case 28:
                Lazy lazy2 = ((ForgetEmailPasswordActivity) obj2).E;
                UIStatus uIStatus5 = (UIStatus) obj;
                int i13 = ForgetEmailPasswordActivity.F;
                i2 = uIStatus5 != null ? hx3.$EnumSwitchMapping$0[uIStatus5.ordinal()] : -1;
                if (i2 == 1) {
                    ((xw5) lazy2.getValue()).show();
                } else if (i2 == 2) {
                    ((xw5) lazy2.getValue()).dismiss();
                }
                return Unit.a;
            default:
                ((H5PopupDialog) obj2).H();
                return Unit.a;
        }
    }

    public /* synthetic */ kp2(Object obj, int i2) {
        this.a = i2;
        this.b = obj;
    }

    public /* synthetic */ kp2(String str, b bVar) {
        this.a = 21;
        this.b = bVar;
    }
}
