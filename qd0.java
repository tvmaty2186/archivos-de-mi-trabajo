package defpackage;

import android.os.Bundle;
import android.os.CountDownTimer;
import android.widget.FrameLayout;
import androidx.fragment.app.w;
import com.airbnb.lottie.LottieAnimationView;
import com.crazymaple.reelshort.comic.bookdetails.ComicBookDetailFragment;
import com.crazymaple.reelshort.comic.bookdetails.viewmodel.a;
import com.crazymaple.reelshort.comic.read.activity.ComicActivity;
import com.crazymaple.reelshort.common.bean.CatalogOpenType;
import com.crazymaple.reelshort.common.dialog.BookIntroductionDialog;
import com.newleaf.app.android.victor.bean.UpdateUidPopupInfo;
import com.newleaf.app.android.victor.cmsrn.CMSReactActivity;
import com.newleaf.app.android.victor.common.BookDetailActivity;
import com.newleaf.app.android.victor.config.MyWebViewClient;
import com.newleaf.app.android.victor.dialog.ChooseUidDialog;
import com.newleaf.app.android.victor.hall.discover.dialog.BookDetailDialog;
import com.newleaf.app.android.victor.hall.discover.floating.ComebackFloatingView;
import com.newleaf.app.android.victor.login.phone.dialog.CountryRegionDialog;
import com.newleaf.app.android.victor.manager.d;
import com.newleaf.app.android.victor.player.dialog.ContinueToWatchTopHintDialog;
import com.newleaf.app.android.victor.player.view.CatalogView;
import com.newleaf.app.android.victor.player.view.CompletePlayRewardView;
import com.newleaf.app.android.victor.profile.setting.deleteaccount.b;
import com.newleaf.app.android.victor.profile.wallet.bill.BillRecordActivity;
import com.newleaf.app.android.victor.report.kissreport.c;
import com.newleaf.app.android.victor.rewards.bindemail.BindEmailV2Activity;
import com.newleaf.app.android.victor.view.ContinueToWatchTopHintView;
import com.newleaf.app.android.victor.view.ExpandTextView2;
import com.newleaf.app.android.victor.webReward.BaseRewardWebView;
import com.newleaf.app.android.victor.webReward.EarnRewardWebView;
import com.unity3d.ads.core.data.repository.SessionRepository;
import com.unity3d.ads.core.domain.CommonInitAwaitingGetHeaderBiddingToken;
import java.io.Serializable;
import java.util.Stack;
import kotlin.Result;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class qd0 implements Function0 {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ qd0(BillRecordActivity billRecordActivity, o6 o6Var) {
        this.a = 2;
        this.b = o6Var;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        Unit unit;
        FrameLayout frameLayout;
        int i2 = this.a;
        Object obj = this.b;
        switch (i2) {
            case 0:
                b bVar = (b) obj;
                return new rd0(bVar, bVar.f2285i, bVar.j);
            case 1:
                int i3 = BaseRewardWebView.e;
                return new MyWebViewClient((BaseRewardWebView) obj);
            case 2:
                int i4 = BillRecordActivity.H;
                LottieAnimationView lottieAnimationView = ((o6) obj).q;
                if (lottieAnimationView != null) {
                    lottieAnimationView.setSpeed(-1.0f);
                    lottieAnimationView.i();
                }
                return Unit.a;
            case 3:
                Function2 function2 = (Function2) ((xl0) obj).f;
                if (function2 != null) {
                    function2.invoke(0, Boolean.FALSE);
                }
                return Unit.a;
            case 4:
                int i5 = BindEmailV2Activity.G;
                return new xw5((BindEmailV2Activity) obj);
            case 5:
                pm0 pm0Var = (pm0) obj;
                Function1 function1 = pm0Var.k;
                if (function1 != null) {
                    function1.invoke(pm0Var);
                }
                pm0Var.dismiss();
                return Unit.a;
            case 6:
                int i6 = BookDetailActivity.I;
                ((BookDetailActivity) obj).finish();
                return Unit.a;
            case 7:
                ((BookDetailDialog) obj).dismiss();
                return Unit.a;
            case 8:
                ((BookIntroductionDialog) obj).dismissAllowingStateLoss();
                return Unit.a;
            case 9:
                ((rp0) obj).invoke();
                return Unit.a;
            case 10:
                CMSReactActivity cMSReactActivity = (CMSReactActivity) obj;
                yw0 yw0Var = cMSReactActivity.B;
                if (yw0Var == null) {
                    cMSReactActivity.finish();
                } else if (cMSReactActivity.H == null) {
                    cMSReactActivity.recreate();
                } else {
                    cMSReactActivity.y(yw0Var, true);
                }
                return Unit.a;
            case 11:
                int i7 = CatalogView.j;
                return new com.newleaf.app.android.victor.player.view.b((CatalogView) obj);
            case 12:
                Bundle arguments = ((ChooseUidDialog) obj).getArguments();
                Serializable serializable = arguments != null ? arguments.getSerializable("key_popup_info") : null;
                if (serializable instanceof UpdateUidPopupInfo) {
                    return (UpdateUidPopupInfo) serializable;
                }
                return null;
            case 13:
                nc1 nc1Var = (nc1) obj;
                r55 r55Var = nc1Var.j;
                if (r55Var != null) {
                    r55Var.invoke();
                }
                CountDownTimer countDownTimer = nc1Var.k;
                if (countDownTimer != null) {
                    countDownTimer.cancel();
                }
                nc1Var.k = null;
                c.i0(lt8.a, "confirm", "unlock_reward_popup", "main_scene", "player", null, 48);
                return Unit.a;
            case 14:
                ComebackFloatingView comebackFloatingView = (ComebackFloatingView) obj;
                if (comebackFloatingView.C != null) {
                    try {
                        px8 px8Var = Result.Companion;
                        Result.m806constructorimpl(Unit.a);
                    } catch (Throwable th) {
                        px8 px8Var2 = Result.Companion;
                        js1.u(th);
                    }
                    try {
                        EarnRewardWebView earnRewardWebView = comebackFloatingView.C;
                        if (earnRewardWebView != null) {
                            earnRewardWebView.setOnReceiveJsMsg(null);
                        }
                        Result.m806constructorimpl(Unit.a);
                    } catch (Throwable th2) {
                        px8 px8Var3 = Result.Companion;
                        js1.u(th2);
                    }
                    try {
                        ndb ndbVar = comebackFloatingView.B;
                        if (ndbVar == null || (frameLayout = ndbVar.q) == null) {
                            unit = null;
                        } else {
                            frameLayout.removeView(comebackFloatingView.C);
                            unit = Unit.a;
                        }
                        Result.m806constructorimpl(unit);
                    } catch (Throwable th3) {
                        px8 px8Var4 = Result.Companion;
                        js1.u(th3);
                    }
                    try {
                        Stack stack = kqb.a;
                        EarnRewardWebView earnRewardWebView2 = comebackFloatingView.C;
                        earnRewardWebView2.getClass();
                        kqb.a(earnRewardWebView2);
                        break;
                    } catch (Throwable unused) {
                    }
                    comebackFloatingView.C = null;
                    break;
                }
                return Unit.a;
            case 15:
                ComicActivity comicActivity = (ComicActivity) obj;
                int i8 = ComicActivity.E;
                com.crazymaple.reelshort.comic.read.activity.c cVar = (com.crazymaple.reelshort.comic.read.activity.c) comicActivity.D();
                String str = ((com.crazymaple.reelshort.comic.read.activity.c) comicActivity.D()).g;
                String strT = ((com.crazymaple.reelshort.comic.read.activity.c) comicActivity.D()).T();
                if (strT.length() == 0) {
                    strT = ((com.crazymaple.reelshort.comic.read.activity.c) comicActivity.D()).f808h;
                }
                cVar.b0(str, strT);
                return Unit.a;
            case 16:
                ExpandTextView2 expandTextView2 = ((i75) obj).v;
                mg3 clickableSpan = expandTextView2.getClickableSpan();
                if (clickableSpan != null) {
                    expandTextView2.getClass();
                    clickableSpan.b.invoke();
                }
                return Unit.a;
            case 17:
                ComicBookDetailFragment comicBookDetailFragment = (ComicBookDetailFragment) ((cf1) obj).c.b;
                ds5 viewLifecycleOwner = comicBookDetailFragment.getViewLifecycleOwner();
                viewLifecycleOwner.getClass();
                w childFragmentManager = comicBookDetailFragment.getChildFragmentManager();
                childFragmentManager.getClass();
                yzb.L(viewLifecycleOwner, childFragmentManager, ((a) comicBookDetailFragment.l()).g, ((a) comicBookDetailFragment.l()).F(), CatalogOpenType.DETAIL);
                c.J0(lt8.a, "main_scene", "story_detail", "list_click", ((a) comicBookDetailFragment.l()).g, "-1", -1, -1, ((a) comicBookDetailFragment.l()).F(), "comic_detail_chap_list", null, 0, null, 0, null, 0, 32256);
                return Unit.a;
            case 18:
                ((com.crazymaple.reelshort.comic.read.activity.c) obj).r().setValue(Boolean.TRUE);
                return Unit.a;
            case 19:
                return CommonInitAwaitingGetHeaderBiddingToken.tokenFailure$lambda$4((CommonInitAwaitingGetHeaderBiddingToken) obj);
            case 20:
                return Integer.valueOf(((SessionRepository) obj).getHeaderBiddingTokenCounter());
            case 21:
                CompletePlayRewardView completePlayRewardView = (CompletePlayRewardView) obj;
                int i9 = CompletePlayRewardView.x;
                completePlayRewardView.setVisibility(8);
                Function0 function0 = completePlayRewardView.onComplete;
                if (function0 != null) {
                    function0.invoke();
                }
                return Unit.a;
            case 22:
                tj1 tj1Var = (tj1) obj;
                tj1Var.dismiss();
                lt8.a.U("close", tj1Var.l.getBookId());
                return Unit.a;
            case 23:
                return ((j8c) obj).open(":memory:");
            case 24:
                ContinueToWatchTopHintDialog continueToWatchTopHintDialog = (ContinueToWatchTopHintDialog) obj;
                continueToWatchTopHintDialog.dismissAllowingStateLoss();
                Function0 function3 = continueToWatchTopHintDialog.f2179h;
                if (function3 != null) {
                    function3.invoke();
                }
                return Unit.a;
            case 25:
                int i10 = ContinueToWatchTopHintView.f;
                ((qd0) obj).invoke();
                return Unit.a;
            case 26:
                return new d((bt1) obj);
            case 27:
                ((CountryRegionDialog) obj).dismissAllowingStateLoss();
                return Unit.a;
            case 28:
                com.crazymaple.apm.runtime.capability.b bVar2 = (com.crazymaple.apm.runtime.capability.b) obj;
                if (bVar2.b != null) {
                    kr.b().execute(new u81(bVar2, 10));
                    return Unit.a;
                }
                Intrinsics.h("context");
                throw null;
            default:
                kr.b().execute(new u81(((ot1) obj).d, 11));
                return Unit.a;
        }
    }

    public /* synthetic */ qd0(Object obj, int i2) {
        this.a = i2;
        this.b = obj;
    }
}
