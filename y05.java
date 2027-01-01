package defpackage;

import android.content.Context;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.FragmentActivity;
import com.cicada.player.utils.webVtt.VttCssStyle;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.ad.AdReportInfo;
import com.newleaf.app.android.victor.interackPlayer.bean.InteractEntity;
import com.newleaf.app.android.victor.interackPlayer.newunlock.InteractNewAdAndSubUnlockDialog;
import com.newleaf.app.android.victor.player.bean.AdvUnlockEntity;
import com.newleaf.app.android.victor.player.bean.ButtonBean;
import com.newleaf.app.android.victor.player.bean.UnlockPanelBean;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class y05 implements Function0 {
    public final /* synthetic */ int a;
    public final /* synthetic */ InteractNewAdAndSubUnlockDialog b;

    public /* synthetic */ y05(InteractNewAdAndSubUnlockDialog interactNewAdAndSubUnlockDialog, int i2) {
        this.a = i2;
        this.b = interactNewAdAndSubUnlockDialog;
    }

    /* JADX WARN: Code duplicated, block: B:58:0x00e1  */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        ButtonBean buttonBean;
        String autoUnlockTitle;
        Object next;
        AdReportInfo adReportInfoConvertToAdReportInfo;
        AdvUnlockEntity advUnlock;
        int i2 = this.a;
        InteractNewAdAndSubUnlockDialog interactNewAdAndSubUnlockDialog = this.b;
        switch (i2) {
            case 0:
                return new xc(interactNewAdAndSubUnlockDialog.getViewLifecycleOwner());
            case 1:
                interactNewAdAndSubUnlockDialog.dismissAllowingStateLoss();
                return Unit.a;
            case 2:
                InteractEntity interactEntity = interactNewAdAndSubUnlockDialog.y().s;
                if (interactEntity != null) {
                    Context context = interactNewAdAndSubUnlockDialog.getContext();
                    context.getClass();
                    ql4.E((AppCompatActivity) context, "player", interactEntity.getT_book_id(), interactEntity.getBook_id(), interactEntity.getChapter_id(), Integer.valueOf(interactEntity.getSerial_number()), 111, interactNewAdAndSubUnlockDialog.y().w, interactEntity.getReport(), interactNewAdAndSubUnlockDialog.y().R.getPay_mode(), "interact", VttCssStyle.STYLE_HAS_SHADOW_WIDTH);
                }
                return Unit.a;
            case 3:
                List<ButtonBean> buttons = interactNewAdAndSubUnlockDialog.y().R.getUnlockPanel().getButtons();
                if (buttons != null) {
                    Iterator<T> it = buttons.iterator();
                    do {
                        if (!it.hasNext()) {
                            next = null;
                            break;
                        }
                        next = it.next();
                    } while (((ButtonBean) next).getType() != 1);
                    buttonBean = (ButtonBean) next;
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
                ds5 viewLifecycleOwner = interactNewAdAndSubUnlockDialog.getViewLifecycleOwner();
                viewLifecycleOwner.getClass();
                InteractEntity interactEntity2 = interactNewAdAndSubUnlockDialog.y().s;
                int iIs_auto = interactEntity2 != null ? interactEntity2.is_auto() : 0;
                UnlockPanelBean unlockPanel = interactNewAdAndSubUnlockDialog.y().R.getUnlockPanel();
                if (unlockPanel == null || (autoUnlockTitle = unlockPanel.getAutoUnlockTitle()) == null) {
                    autoUnlockTitle = "";
                }
                String str = autoUnlockTitle;
                InteractEntity interactEntity3 = interactNewAdAndSubUnlockDialog.y().s;
                boolean autoUnlockSwitch = interactEntity3 != null ? interactEntity3.getAutoUnlockSwitch() : false;
                ArrayList arrayListK = cd1.k(buttonBean);
                y05 y05Var = interactNewAdAndSubUnlockDialog.u;
                InteractEntity interactEntity4 = interactNewAdAndSubUnlockDialog.y().s;
                int unlock_cost = interactEntity4 != null ? interactEntity4.getUnlock_cost() : 0;
                y05 y05Var2 = new y05(interactNewAdAndSubUnlockDialog, 6);
                uo4 uo4Var = new uo4(5);
                uo4 uo4Var2 = new uo4(6);
                z05 z05Var = new z05(interactNewAdAndSubUnlockDialog, 3);
                y05Var.getClass();
                return new sua(viewLifecycleOwner, arrayListK, iIs_auto, str, autoUnlockSwitch, y05Var2, unlock_cost, y05Var, uo4Var, uo4Var2, z05Var);
            case 4:
                if (ji1.t()) {
                    return Unit.a;
                }
                interactNewAdAndSubUnlockDialog.y();
                FragmentActivity activity = interactNewAdAndSubUnlockDialog.getActivity();
                if (activity != 0) {
                    InteractEntity interactEntity5 = interactNewAdAndSubUnlockDialog.y().s;
                    List<Integer> adPriority = (interactEntity5 == null || (advUnlock = interactEntity5.getAdvUnlock()) == null) ? null : advUnlock.getAdPriority();
                    InteractEntity interactEntity6 = interactNewAdAndSubUnlockDialog.y().s;
                    xc xcVar = (xc) interactNewAdAndSubUnlockDialog.r.getValue();
                    String str2 = interactNewAdAndSubUnlockDialog.y().w;
                    AdReportInfo adReportInfo = null;
                    List<Integer> list = adPriority;
                    uc ucVar = (uc) activity;
                    InteractEntity interactEntity7 = interactNewAdAndSubUnlockDialog.y().s;
                    if (interactEntity7 != null && (adReportInfoConvertToAdReportInfo = interactEntity7.convertToAdReportInfo()) != null) {
                        adReportInfoConvertToAdReportInfo.setBookType(2);
                        adReportInfoConvertToAdReportInfo.setLocation(20002);
                        adReportInfoConvertToAdReportInfo.setPlayTraceId(interactNewAdAndSubUnlockDialog.y().w);
                        adReportInfo = adReportInfoConvertToAdReportInfo;
                    }
                    gc1.l(activity, list, interactEntity6, str2, xcVar, ucVar, adReportInfo, null);
                }
                if (interactNewAdAndSubUnlockDialog.y().s != null) {
                    interactNewAdAndSubUnlockDialog.z("ad_unlock_click");
                }
                return Unit.a;
            case 5:
                return new c15(interactNewAdAndSubUnlockDialog);
            case 6:
                InteractEntity interactEntity8 = interactNewAdAndSubUnlockDialog.y().s;
                if (interactEntity8 != null) {
                    return interactEntity8.getAdvUnlock();
                }
                return null;
            case 7:
                xw5 xw5Var = interactNewAdAndSubUnlockDialog.j;
                if (xw5Var != null) {
                    xw5Var.dismiss();
                }
                return Unit.a;
            case 8:
                t25 t25Var = interactNewAdAndSubUnlockDialog.f2086i;
                if (t25Var != null) {
                    t25Var.invoke();
                }
                return Unit.a;
            default:
                xw5 xw5Var2 = interactNewAdAndSubUnlockDialog.j;
                if (xw5Var2 != null) {
                    xw5Var2.dismiss();
                }
                return Unit.a;
        }
    }
}
