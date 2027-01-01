package defpackage;

import android.content.Context;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.FragmentActivity;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.ad.AdReportInfo;
import com.newleaf.app.android.victor.player.PlayBackStatistics$PopupTypes;
import com.newleaf.app.android.victor.player.bean.AdvUnlockEntity;
import com.newleaf.app.android.victor.player.bean.ButtonBean;
import com.newleaf.app.android.victor.player.bean.EpisodeEntity;
import com.newleaf.app.android.victor.player.bean.PlayletEntity;
import com.newleaf.app.android.victor.player.bean.UnlockPanelBean;
import com.newleaf.app.android.victor.player.newunlock.NewAdAndSubUnlockDialog;
import com.newleaf.app.android.victor.player.view.UnlockControlHelpView;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class i17 implements Function0 {
    public final /* synthetic */ int a;
    public final /* synthetic */ NewAdAndSubUnlockDialog b;

    public /* synthetic */ i17(NewAdAndSubUnlockDialog newAdAndSubUnlockDialog, int i2) {
        this.a = i2;
        this.b = newAdAndSubUnlockDialog;
    }

    /* JADX WARN: Code duplicated, block: B:69:0x0124  */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        ButtonBean buttonBean;
        String autoUnlockTitle;
        AdReportInfo adReportInfo;
        String str;
        AdReportInfo adReportInfoConvertToAdReportInfo;
        AdvUnlockEntity advUnlock;
        int i2 = this.a;
        int i3 = 0;
        Object obj = null;
        NewAdAndSubUnlockDialog newAdAndSubUnlockDialog = this.b;
        switch (i2) {
            case 0:
                return new xc(newAdAndSubUnlockDialog.getViewLifecycleOwner());
            case 1:
                newAdAndSubUnlockDialog.y().y1 = true;
                return Unit.a;
            case 2:
                cta ctaVar = newAdAndSubUnlockDialog.k;
                return Boolean.valueOf(ctaVar != null ? ((Boolean) ctaVar.invoke()).booleanValue() : false);
            case 3:
                EpisodeEntity episodeEntity = newAdAndSubUnlockDialog.y().F;
                if (episodeEntity != null) {
                    Context context = newAdAndSubUnlockDialog.getContext();
                    context.getClass();
                    ql4.E((AppCompatActivity) context, "player", episodeEntity.getT_book_id(), episodeEntity.getBook_id(), episodeEntity.getChapter_id(), Integer.valueOf(episodeEntity.getSerial_number()), 111, newAdAndSubUnlockDialog.y().R0, episodeEntity.getReport(), newAdAndSubUnlockDialog.y().l1.getPay_mode(), null, 3072);
                }
                return Unit.a;
            case 4:
                List<ButtonBean> buttons = newAdAndSubUnlockDialog.y().l1.getUnlockPanel().getButtons();
                if (buttons != null) {
                    for (Object obj2 : buttons) {
                        if (((ButtonBean) obj2).getType() == 1) {
                            obj = obj2;
                            break;
                        }
                    }
                    buttonBean = (ButtonBean) obj;
                    if (buttonBean == null) {
                        String strO = ji1.o(R.string.ad_unlock_title);
                        strO.getClass();
                        buttonBean = new ButtonBean(1, strO, null, false, 0, 0, 0, null, 252, null);
                    }
                } else {
                    String strO2 = ji1.o(R.string.ad_unlock_title);
                    strO2.getClass();
                    buttonBean = new ButtonBean(1, strO2, null, false, 0, 0, 0, null, 252, null);
                }
                ds5 viewLifecycleOwner = newAdAndSubUnlockDialog.getViewLifecycleOwner();
                viewLifecycleOwner.getClass();
                EpisodeEntity episodeEntity2 = newAdAndSubUnlockDialog.y().F;
                int iIs_auto = episodeEntity2 != null ? episodeEntity2.is_auto() : 0;
                UnlockPanelBean unlockPanel = newAdAndSubUnlockDialog.y().l1.getUnlockPanel();
                if (unlockPanel == null || (autoUnlockTitle = unlockPanel.getAutoUnlockTitle()) == null) {
                    autoUnlockTitle = "";
                }
                String str2 = autoUnlockTitle;
                EpisodeEntity episodeEntity3 = newAdAndSubUnlockDialog.y().F;
                boolean autoUnlockSwitch = episodeEntity3 != null ? episodeEntity3.getAutoUnlockSwitch() : false;
                ArrayList arrayListK = cd1.k(buttonBean);
                i17 i17Var = newAdAndSubUnlockDialog.u;
                EpisodeEntity episodeEntity4 = newAdAndSubUnlockDialog.y().F;
                int unlock_cost = episodeEntity4 != null ? episodeEntity4.getUnlock_cost() : 0;
                i17 i17Var2 = new i17(newAdAndSubUnlockDialog, 9);
                xt6 xt6Var = new xt6(9);
                xt6 xt6Var2 = new xt6(10);
                j17 j17Var = new j17(newAdAndSubUnlockDialog, i3);
                i17Var.getClass();
                return new sua(viewLifecycleOwner, arrayListK, iIs_auto, str2, autoUnlockSwitch, i17Var2, unlock_cost, i17Var, xt6Var, xt6Var2, j17Var);
            case 5:
                if (ji1.t()) {
                    return Unit.a;
                }
                newAdAndSubUnlockDialog.y();
                FragmentActivity activity = newAdAndSubUnlockDialog.getActivity();
                if (activity != 0) {
                    EpisodeEntity episodeEntity5 = newAdAndSubUnlockDialog.y().F;
                    List<Integer> adPriority = (episodeEntity5 == null || (advUnlock = episodeEntity5.getAdvUnlock()) == null) ? null : advUnlock.getAdPriority();
                    EpisodeEntity episodeEntity6 = newAdAndSubUnlockDialog.y().F;
                    xc xcVar = (xc) newAdAndSubUnlockDialog.s.getValue();
                    String str3 = newAdAndSubUnlockDialog.y().R0;
                    uc ucVar = (uc) activity;
                    ki kiVarE = newAdAndSubUnlockDialog.y().W().e();
                    EpisodeEntity episodeEntity7 = newAdAndSubUnlockDialog.y().F;
                    if (episodeEntity7 == null || (adReportInfoConvertToAdReportInfo = episodeEntity7.convertToAdReportInfo()) == null) {
                        adReportInfo = null;
                        str = str3;
                    } else {
                        adReportInfoConvertToAdReportInfo.setLocation(20002);
                        adReportInfoConvertToAdReportInfo.setPlayTraceId(newAdAndSubUnlockDialog.y().R0);
                        PlayletEntity playletEntity = newAdAndSubUnlockDialog.y().E;
                        adReportInfoConvertToAdReportInfo.setConvertFree(playletEntity != null ? playletEntity.getConvert_free() : 0);
                        str = str3;
                        adReportInfo = adReportInfoConvertToAdReportInfo;
                    }
                    gc1.l(activity, adPriority, episodeEntity6, str, xcVar, ucVar, adReportInfo, kiVarE);
                }
                if (newAdAndSubUnlockDialog.y().F != null) {
                    newAdAndSubUnlockDialog.z("ad_unlock_click");
                }
                newAdAndSubUnlockDialog.y().v1.n(PlayBackStatistics$PopupTypes.POPUP_LOCK_AD);
                return Unit.a;
            case 6:
                return new m17(newAdAndSubUnlockDialog);
            case 7:
                newAdAndSubUnlockDialog.dismissAllowingStateLoss();
                return Unit.a;
            case 8:
                newAdAndSubUnlockDialog.dismissAllowingStateLoss();
                return Unit.a;
            case 9:
                EpisodeEntity episodeEntity8 = newAdAndSubUnlockDialog.y().F;
                if (episodeEntity8 != null) {
                    return episodeEntity8.getAdvUnlock();
                }
                return null;
            case 10:
                xw5 xw5Var = newAdAndSubUnlockDialog.l;
                if (xw5Var != null) {
                    xw5Var.dismiss();
                }
                return Unit.a;
            case 11:
                hta htaVar = newAdAndSubUnlockDialog.j;
                if (htaVar != null) {
                    htaVar.invoke(Boolean.FALSE);
                }
                return Unit.a;
            case 12:
                xw5 xw5Var2 = newAdAndSubUnlockDialog.l;
                if (xw5Var2 != null) {
                    xw5Var2.dismiss();
                }
                return Unit.a;
            default:
                int i4 = UnlockControlHelpView.q;
                newAdAndSubUnlockDialog.g = null;
                a86.b();
                return Unit.a;
        }
    }
}
