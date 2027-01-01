package defpackage;

import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.b;
import com.newleaf.app.android.victor.base.BaseBean;
import com.newleaf.app.android.victor.bean.ReportBean;
import com.newleaf.app.android.victor.bean.VipDialogBean;
import com.newleaf.app.android.victor.hall.bean.VipLimitTimeDiscountInfo;
import com.newleaf.app.android.victor.manager.VipLimitTimeDiscountManager$DialogShowScene;
import com.newleaf.app.android.victor.marketing.DiscountCandidate$show$$inlined$withOnResumed$1;
import com.newleaf.app.android.victor.marketing.RetainCandidate$show$$inlined$withOnResumed$1;
import com.newleaf.app.android.victor.marketing.bean.DiscountSceneEntry;
import com.newleaf.app.android.victor.marketing.bean.PopupStrategy;
import com.newleaf.app.android.victor.marketing.bean.RetainSceneEntry;
import com.newleaf.app.android.victor.player.report.PopPosition;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Set;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class ao2 implements y76 {
    public final /* synthetic */ int a = 0;
    public final String b;
    public final String c;
    public final int d;
    public final BaseBean e;

    public ao2(DiscountSceneEntry discountSceneEntry, String str) {
        discountSceneEntry.getClass();
        this.e = discountSceneEntry;
        this.b = str;
        this.c = discountSceneEntry.getConfig_id();
        this.d = discountSceneEntry.getDisplay_order();
    }

    @Override // defpackage.y76
    public final String a() {
        switch (this.a) {
            case 0:
                break;
        }
        return this.c;
    }

    @Override // defpackage.y76
    public final void b(uka ukaVar, jk9 jk9Var) {
        String value;
        int i2 = this.a;
        BaseBean baseBean = this.e;
        switch (i2) {
            case 0:
                z76 z76Var = jk9Var.a;
                DiscountSceneEntry discountSceneEntry = (DiscountSceneEntry) baseBean;
                String config_id = discountSceneEntry.getConfig_id();
                VipLimitTimeDiscountInfo popupInfo = discountSceneEntry.getPopupInfo();
                if (config_id == null || config_id.length() == 0 || popupInfo == null) {
                    z76Var.invoke();
                } else {
                    VipLimitTimeDiscountManager$DialogShowScene[] vipLimitTimeDiscountManager$DialogShowSceneArr = ukaVar.d;
                    VipLimitTimeDiscountManager$DialogShowScene vipLimitTimeDiscountManager$DialogShowScene = vipLimitTimeDiscountManager$DialogShowSceneArr.length == 0 ? null : vipLimitTimeDiscountManager$DialogShowSceneArr[0];
                    if (vipLimitTimeDiscountManager$DialogShowScene == null) {
                        vipLimitTimeDiscountManager$DialogShowScene = VipLimitTimeDiscountManager$DialogShowScene.DISCOVER;
                    }
                    VipLimitTimeDiscountManager$DialogShowScene vipLimitTimeDiscountManager$DialogShowScene2 = vipLimitTimeDiscountManager$DialogShowScene;
                    if (!igb.d.a(vipLimitTimeDiscountManager$DialogShowScene2)) {
                        ReportBean reportBean = ukaVar.k;
                        Set set = hu0.a;
                        switch (ukaVar.b) {
                            case 101:
                                value = PopPosition.DISCOVER.getValue();
                                break;
                            case 102:
                                value = PopPosition.FAST_PAY.getValue();
                                break;
                            case 103:
                                value = PopPosition.STORE.getValue();
                                break;
                            case 104:
                                value = PopPosition.MY_VIP.getValue();
                                break;
                            case 105:
                                value = PopPosition.FAST_PAY_CLOSE.getValue();
                                break;
                            default:
                                value = PopPosition.DEFAULT.getValue();
                                break;
                        }
                        reportBean.setPopPosition(value);
                        AppCompatActivity appCompatActivity = ukaVar.a;
                        ki1.C(b.a(appCompatActivity), null, null, new DiscountCandidate$show$$inlined$withOnResumed$1(appCompatActivity, null, ukaVar, popupInfo, vipLimitTimeDiscountManager$DialogShowScene2, config_id, jk9Var), 3);
                    } else {
                        z76Var.invoke();
                    }
                }
                break;
            default:
                RetainSceneEntry retainSceneEntry = (RetainSceneEntry) baseBean;
                String config_id2 = retainSceneEntry.getConfig_id();
                VipDialogBean retainPop = retainSceneEntry.getRetainPop();
                if (config_id2 == null || config_id2.length() == 0 || retainPop == null) {
                    jk9Var.a.invoke();
                } else {
                    AppCompatActivity appCompatActivity2 = ukaVar.a;
                    ki1.C(b.a(appCompatActivity2), null, null, new RetainCandidate$show$$inlined$withOnResumed$1(appCompatActivity2, null, ukaVar, retainPop, jk9Var, config_id2), 3);
                }
                break;
        }
    }

    @Override // defpackage.y76
    public final boolean c(uka ukaVar) {
        int iIntValue;
        Integer num;
        int iIntValue2;
        Integer num2;
        boolean z = true;
        switch (this.a) {
            case 0:
                String config_id = ((DiscountSceneEntry) this.e).getConfig_id();
                PopupStrategy strategy = ((DiscountSceneEntry) this.e).getStrategy();
                VipLimitTimeDiscountInfo popupInfo = ((DiscountSceneEntry) this.e).getPopupInfo();
                VipDialogBean popConfig = popupInfo != null ? popupInfo.getPopConfig() : null;
                if (config_id == null || config_id.length() == 0 || strategy == null || popConfig == null) {
                    return false;
                }
                if ((ukaVar.b == 101 && ((DiscountSceneEntry) this.e).isShow() != 1) || popConfig.getApp_type() != 1 || popConfig.getProduct() == null) {
                    return false;
                }
                Integer num3 = ukaVar.f4298h;
                if (num3 != null && num3.intValue() == 3) {
                    return false;
                }
                if (ukaVar.b == 101 && ukaVar.n) {
                    return false;
                }
                int trigger_condition = strategy.getTrigger_condition();
                fu0 fu0Var = fu0.a;
                String str = this.b;
                synchronized (fu0Var) {
                    if (trigger_condition != 1) {
                        if (str.length() == 0) {
                            z = false;
                        } else {
                            mna mnaVarD = fu0.d();
                            z = Intrinsics.b((String) mnaVarD.b, str) && ((HashSet) mnaVarD.c).contains(Integer.valueOf(trigger_condition));
                        }
                    }
                }
                if (!z) {
                    return false;
                }
                String str2 = this.b;
                int scene = ((DiscountSceneEntry) this.e).getScene();
                synchronized (fu0Var) {
                    if (str2.length() != 0) {
                        mna mnaVarD2 = fu0.d();
                        if (Intrinsics.b((String) mnaVarD2.b, str2)) {
                            HashMap map = (HashMap) ((HashMap) mnaVarD2.d).get(Integer.valueOf(scene));
                            iIntValue = (map != null && (num = (Integer) map.get(Integer.valueOf(trigger_condition))) != null) ? num.intValue() : 0;
                            break;
                        }
                    }
                    iIntValue = 0;
                }
                if (iIntValue < strategy.getPopup_order()) {
                    return false;
                }
                return fu0Var.a(strategy.getTrigger_frequency(), strategy.getTrigger_count(), config_id);
            default:
                String config_id2 = ((RetainSceneEntry) this.e).getConfig_id();
                PopupStrategy strategy2 = ((RetainSceneEntry) this.e).getStrategy();
                VipDialogBean retainPop = ((RetainSceneEntry) this.e).getRetainPop();
                if (config_id2 == null || config_id2.length() == 0 || strategy2 == null || retainPop == null) {
                    return false;
                }
                int vip_type = strategy2.getVip_type();
                Integer num4 = ukaVar.j;
                if (num4 == null || vip_type != num4.intValue() || retainPop.getApp_type() != 1 || retainPop.getProduct() == null) {
                    return false;
                }
                fu0 fu0Var2 = fu0.a;
                String str3 = this.b;
                int vip_type2 = strategy2.getVip_type();
                synchronized (fu0Var2) {
                    if (str3.length() != 0) {
                        Pair pairE = fu0.e();
                        iIntValue2 = (Intrinsics.b((String) pairE.component1(), str3) && (num2 = (Integer) ((HashMap) pairE.component2()).get(Integer.valueOf(vip_type2))) != null) ? num2.intValue() : 0;
                    } else {
                        iIntValue2 = 0;
                    }
                    break;
                }
                if (iIntValue2 < strategy2.getPopup_order()) {
                    return false;
                }
                return fu0Var2.a(strategy2.getTrigger_frequency(), strategy2.getTrigger_count(), config_id2);
        }
    }

    @Override // defpackage.y76
    public final int d() {
        switch (this.a) {
            case 0:
                break;
        }
        return this.d;
    }

    public ao2(RetainSceneEntry retainSceneEntry, String str) {
        retainSceneEntry.getClass();
        this.e = retainSceneEntry;
        this.b = str;
        this.c = retainSceneEntry.getConfig_id();
        this.d = retainSceneEntry.getDisplay_order();
    }
}
