package defpackage;

import android.animation.ObjectAnimator;
import android.graphics.PointF;
import android.os.Handler;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.w;
import com.crazymaple.common.base.AppConfig;
import com.crazymaple.reelshort.novel.bookdetails.viewmodel.a;
import com.crazymaple.reelshort.novel.unlock.NovelWatchAdDialog;
import com.facebook.react.animated.NativeAnimatedModule;
import com.facebook.react.bridge.ReadableArrayBuilder;
import com.jeremyliao.liveeventbus.LiveEventBus;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.base.UIStatus;
import com.newleaf.app.android.victor.bean.InterestDetail;
import com.newleaf.app.android.victor.bean.ReportBean;
import com.newleaf.app.android.victor.bean.SubScribeSuccessPopupInfo;
import com.newleaf.app.android.victor.bean.UserInfo;
import com.newleaf.app.android.victor.cmsrn.bridge.report.NativeTrackModule;
import com.newleaf.app.android.victor.common.vote.Arguments;
import com.newleaf.app.android.victor.config.EventBusConfigKt;
import com.newleaf.app.android.victor.dialog.PlantGrassSeriesCollectSuccessDialog;
import com.newleaf.app.android.victor.hall.discover.dialog.NegativeFeedBackDialog;
import com.newleaf.app.android.victor.library.bean.LibraryBookBean;
import com.newleaf.app.android.victor.library.fragment.MyListBooksFragment;
import com.newleaf.app.android.victor.library.viewmodel.d;
import com.newleaf.app.android.victor.library.widget.MyListBooksEditView;
import com.newleaf.app.android.victor.library.widget.NewMyListEditView;
import com.newleaf.app.android.victor.library.widget.NewMyListWatchListEditView;
import com.newleaf.app.android.victor.login.phone.PhoneLoginActivity;
import com.newleaf.app.android.victor.login.phone.viewmodel.c;
import com.newleaf.app.android.victor.net.exception.ErrException;
import com.newleaf.app.android.victor.paylib.dialog.PaymentProtectionDialog;
import com.newleaf.app.android.victor.player.dialog.PlayerAudioDialog;
import com.newleaf.app.android.victor.player.dialog.PlayerMoreDialog;
import com.newleaf.app.android.victor.player.dialog.PlayerQualityDialog;
import com.newleaf.app.android.victor.player.dialog.PlayerSpeedLandDialog;
import com.newleaf.app.android.victor.player.dialog.PlayerSpeedRateDialog;
import com.newleaf.app.android.victor.player.dialog.PlayerSubtitleDialog;
import com.newleaf.app.android.victor.player.newunlock.NewPlayerPanelView;
import com.newleaf.app.android.victor.player.statistics.PlayStatisticsFloatContainer;
import com.newleaf.app.android.victor.player.view.h;
import com.newleaf.app.android.victor.profile.actor.MyFollowedActorActivity;
import com.newleaf.app.android.victor.profile.myprops.PropsDetail;
import java.util.HashSet;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.EmptyList;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class ks6 implements Function1 {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ ks6(Object obj, int i2) {
        this.a = i2;
        this.b = obj;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        String message;
        View view;
        List<InterestDetail> benefitsList;
        FragmentActivity activity;
        int i2 = this.a;
        int i3 = 2;
        int i4 = 1;
        Object obj2 = this.b;
        switch (i2) {
            case 0:
                MyFollowedActorActivity myFollowedActorActivity = (MyFollowedActorActivity) obj2;
                UIStatus uIStatus = (UIStatus) obj;
                int i5 = MyFollowedActorActivity.G;
                int i6 = uIStatus == null ? -1 : ms6.$EnumSwitchMapping$0[uIStatus.ordinal()];
                if (i6 == 1) {
                    myFollowedActorActivity.F = true;
                    ((n8) myFollowedActorActivity.C()).s.A(true);
                } else if (i6 != 2) {
                    Unit unit = Unit.a;
                } else {
                    myFollowedActorActivity.F = false;
                    ((n8) myFollowedActorActivity.C()).s.A(false);
                }
                Handler mainHandler = AppConfig.INSTANCE.getMainHandler();
                if (mainHandler != null) {
                    mainHandler.postDelayed(new zo6(myFollowedActorActivity, 3), 200L);
                }
                return Unit.a;
            case 1:
                MyListBooksEditView myListBooksEditView = (MyListBooksEditView) obj2;
                LibraryBookBean libraryBookBean = (LibraryBookBean) obj;
                int i7 = MyListBooksEditView.C;
                libraryBookBean.getClass();
                return Boolean.valueOf(myListBooksEditView.x || myListBooksEditView.y.contains(libraryBookBean.getBook_id()));
            case 2:
                MyListBooksFragment myListBooksFragment = (MyListBooksFragment) obj2;
                if (Intrinsics.b((String) obj, myListBooksFragment.v())) {
                    myListBooksFragment.w();
                }
                return Unit.a;
            case 3:
                d dVar = (d) obj2;
                ((ErrException) obj).getClass();
                dVar.f2123i.setValue(12);
                dVar.j.setValue(Boolean.TRUE);
                dVar.c.setValue(new ErrException("", ji1.o(R.string.network_exception_des), null, 4, null));
                return Unit.a;
            case 4:
                Arguments arguments = (Arguments) obj;
                arguments.getClass();
                String vote_id = ((PropsDetail) obj2).getVote_id();
                if (vote_id == null) {
                    vote_id = "";
                }
                arguments.setVoteId(vote_id);
                arguments.setAppEntry("redemption");
                return Unit.a;
            case 5:
                return NativeAnimatedModule.userDrivenScrollEnded$lambda$2$lambda$1((HashSet) obj2, (ReadableArrayBuilder) obj);
            case 6:
                yz0.o(obj);
                return NativeTrackModule.reporter$lambda$1((NativeTrackModule) obj2, null);
            case 7:
                NegativeFeedBackDialog negativeFeedBackDialog = (NegativeFeedBackDialog) obj2;
                ((v69) obj).getClass();
                negativeFeedBackDialog.m(true);
                negativeFeedBackDialog.y();
                return Unit.a;
            case 8:
                v17 v17Var = (v17) obj;
                int i8 = NewMyListEditView.y;
                v17Var.getClass();
                v17Var.b = ji1.o(R.string.library_delete_dialog_tips1);
                v17Var.c = ji1.o(R.string.cancel);
                v17Var.d = ji1.o(R.string.remove);
                v17Var.g = new w27((NewMyListEditView) obj2, i4);
                return Unit.a;
            case 9:
                v17 v17Var2 = (v17) obj;
                int i9 = NewMyListWatchListEditView.z;
                v17Var2.getClass();
                v17Var2.b = ji1.o(R.string.new_my_list_watchlist_remove_tips);
                v17Var2.c = ji1.o(R.string.cancel);
                v17Var2.d = ji1.o(R.string.remove);
                v17Var2.g = new v37((NewMyListWatchListEditView) obj2, i4);
                return Unit.a;
            case 10:
                NewPlayerPanelView newPlayerPanelView = (NewPlayerPanelView) obj2;
                Throwable th = (Throwable) obj;
                xw5 xw5Var = newPlayerPanelView.loadingDialog;
                if (xw5Var != null) {
                    xw5Var.dismiss();
                }
                if (ji1.w(newPlayerPanelView.getContext())) {
                    if (th == null || (message = th.getMessage()) == null) {
                        message = "Service failed, please try again";
                    }
                    rea.j(message);
                } else {
                    rea.g(R.string.no_network_check_network);
                }
                return Unit.a;
            case 11:
                ((jg5) obj2).w.setText(mq5.f(((Integer) obj).intValue()));
                return Unit.a;
            case 12:
                ((ub5) obj2).z.setVisibility(((Boolean) obj).booleanValue() ? 0 : 8);
                return Unit.a;
            case 13:
                a aVar = (a) obj2;
                ((ErrException) obj).getClass();
                aVar.Z = false;
                boolean zIsEmpty = aVar.V.isEmpty();
                mr6 mr6Var = aVar.b;
                if (zIsEmpty) {
                    mr6Var.postValue(11);
                } else {
                    mr6Var.postValue(5);
                }
                return Unit.a;
            case 14:
                ErrException errException = (ErrException) obj;
                errException.getClass();
                ((t97) obj2).invoke(errException);
                return Unit.a;
            case 15:
                NovelWatchAdDialog novelWatchAdDialog = (NovelWatchAdDialog) obj2;
                if (Intrinsics.b((String) obj, "refresh_ad_num")) {
                    novelWatchAdDialog.J();
                }
                return Unit.a;
            case 16:
                d81 d81Var = (d81) obj;
                d81Var.getClass();
                EmptyList emptyList = (EmptyList) ((zq1) obj2).c;
                emptyList.getClass();
                d81Var.b = emptyList;
                return Unit.a;
            case 17:
                ll3 ll3Var = (ll3) obj2;
                ((e6) obj).getClass();
                return ll3Var;
            case 18:
                PaymentProtectionDialog paymentProtectionDialog = (PaymentProtectionDialog) obj2;
                ((v69) obj).getClass();
                if (!paymentProtectionDialog.j) {
                    paymentProtectionDialog.j = true;
                    return Unit.a;
                }
                w parentFragmentManager = paymentProtectionDialog.getParentFragmentManager();
                parentFragmentManager.getClass();
                String str = paymentProtectionDialog.f2157h;
                ReportBean reportBean = paymentProtectionDialog.f2158i;
                il2 il2Var = (il2) paymentProtectionDialog.c;
                if (il2Var != null && (view = il2Var.d) != null) {
                    view.post(new m91(paymentProtectionDialog, parentFragmentManager, str, reportBean));
                }
                return Unit.a;
            case 19:
                ObjectAnimator objectAnimator = (ObjectAnimator) obj;
                objectAnimator.getClass();
                ((nn7) obj2).c = objectAnimator;
                return Unit.a;
            case 20:
                PhoneLoginActivity phoneLoginActivity = (PhoneLoginActivity) obj2;
                UserInfo userInfo = (UserInfo) obj;
                int i10 = PhoneLoginActivity.J;
                SubScribeSuccessPopupInfo vip_activated = userInfo.getVip_activated();
                if (vip_activated == null || (benefitsList = vip_activated.getBenefitsList()) == null || !(!benefitsList.isEmpty())) {
                    LiveEventBus.get(EventBusConfigKt.EVENT_USER_LOGIN_SUCCESS).post(((c) phoneLoginActivity.D()).m);
                    LiveEventBus.get(EventBusConfigKt.EVENT_LOGIN_SUCCESS_TOAST).post("phone_login");
                    phoneLoginActivity.finish();
                } else {
                    t57.l(phoneLoginActivity, "chap_play_scene", "player", (56 & 8) != 0 ? "" : "123", (56 & 16) != 0 ? "" : "123333", (56 & 32) != 0 ? 0 : 1, "phone_login", (56 & 128) != 0 ? "" : null, userInfo.getVip_activated(), phoneLoginActivity.getSupportFragmentManager(), (56 & 1024) != 0 ? null : new y4(phoneLoginActivity, 10));
                }
                return Unit.a;
            case 21:
                ((v69) obj).getClass();
                ((PlantGrassSeriesCollectSuccessDialog) obj2).y(true);
                return Unit.a;
            case 22:
                return PlayStatisticsFloatContainer.q((PlayStatisticsFloatContainer) obj2, (PointF) obj);
            case 23:
                PlayerAudioDialog playerAudioDialog = (PlayerAudioDialog) obj2;
                ((v69) obj).getClass();
                try {
                    playerAudioDialog.l();
                    ((rl2) playerAudioDialog.o()).d.post(new zo6(playerAudioDialog, 24));
                    ((rl2) playerAudioDialog.o()).r.scrollTo(0, 0);
                    break;
                } catch (Exception e) {
                    e.printStackTrace();
                }
                return Unit.a;
            case 24:
                PlayerMoreDialog playerMoreDialog = (PlayerMoreDialog) obj2;
                ((v69) obj).getClass();
                playerMoreDialog.l();
                playerMoreDialog.y();
                return Unit.a;
            case 25:
                ((v69) obj).getClass();
                ((PlayerQualityDialog) obj2).l();
                return Unit.a;
            case 26:
                PlayerSpeedLandDialog playerSpeedLandDialog = (PlayerSpeedLandDialog) obj2;
                ((v69) obj).getClass();
                try {
                    FragmentActivity activity2 = playerSpeedLandDialog.getActivity();
                    if (activity2 == null || !u8b.n(activity2)) {
                        i3 = 1;
                    }
                    if (playerSpeedLandDialog.f2192i != i3 && i3 == 1) {
                        float f = playerSpeedLandDialog.d;
                        playerSpeedLandDialog.dismiss();
                        if (playerSpeedLandDialog.f2191h && (activity = playerSpeedLandDialog.getActivity()) != null) {
                            PlayerSpeedRateDialog playerSpeedRateDialog = new PlayerSpeedRateDialog();
                            playerSpeedRateDialog.f2194i = f;
                            playerSpeedRateDialog.j = 0;
                            playerSpeedRateDialog.g = playerSpeedLandDialog.f;
                            playerSpeedRateDialog.f2193h = playerSpeedLandDialog.g;
                            playerSpeedRateDialog.k = true;
                            playerSpeedRateDialog.show(activity.getSupportFragmentManager(), "PlayerSpeedRateDialog_Auto");
                        }
                    }
                    playerSpeedLandDialog.f2192i = i3;
                    break;
                } catch (Exception e2) {
                    e2.printStackTrace();
                }
                return Unit.a;
            case 27:
                PlayerSubtitleDialog playerSubtitleDialog = (PlayerSubtitleDialog) obj2;
                ((v69) obj).getClass();
                try {
                    playerSubtitleDialog.l();
                    playerSubtitleDialog.y();
                    ((rl2) playerSubtitleDialog.o()).r.scrollTo(0, 0);
                    break;
                } catch (Exception e3) {
                    e3.printStackTrace();
                }
                return Unit.a;
            case 28:
                ErrException errException2 = (ErrException) obj;
                mr6 mr6Var2 = h.h2;
                errException2.getClass();
                ((gd7) obj2).invoke(errException2);
                rv.C("PlayDate", "[AdPay] hdExperience error");
                return Unit.a;
            default:
                ErrException errException3 = (ErrException) obj;
                mr6 mr6Var3 = h.h2;
                errException3.getClass();
                ((ma3) obj2).invoke(errException3);
                return Unit.a;
        }
    }
}
