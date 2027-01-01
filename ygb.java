package defpackage;

import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.bean.ReportBean;
import com.newleaf.app.android.victor.bean.SubscriptionCouponInfo;
import com.newleaf.app.android.victor.bean.VipSkuDetail;
import com.newleaf.app.android.victor.paylib.resume.b;
import com.newleaf.app.android.victor.player.report.PopPosition;
import com.newleaf.app.android.victor.profile.rewards.EarnRewardsActivity;
import com.newleaf.app.android.victor.vip.v2.VipMainActivityV2;
import com.newleaf.app.android.victor.vip.v2.a;
import java.math.BigDecimal;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class ygb implements Function0 {
    public final /* synthetic */ int a;
    public final /* synthetic */ VipMainActivityV2 b;

    public /* synthetic */ ygb(VipMainActivityV2 vipMainActivityV2, int i2) {
        this.a = i2;
        this.b = vipMainActivityV2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        Double dValueOf;
        int i2 = this.a;
        int iDoubleValue = 0;
        VipMainActivityV2 vipMainActivityV2 = this.b;
        switch (i2) {
            case 0:
                int i3 = VipMainActivityV2.W;
                a.l((a) vipMainActivityV2.D(), "nover_vip_activity_ok", null, null, null, null, null, 62);
                return Unit.a;
            case 1:
                int i4 = VipMainActivityV2.W;
                a.l((a) vipMainActivityV2.D(), "nover_vip_activity_close", null, null, null, null, null, 62);
                return Unit.a;
            case 2:
                VipMainActivityV2 vipMainActivityV3 = this.b;
                Lazy lazy = vipMainActivityV3.U;
                SubscriptionCouponInfo subscriptionCouponInfo = vipMainActivityV3.Q;
                if (subscriptionCouponInfo == null) {
                    VipSkuDetail selectedVipItem = vipMainActivityV3.R;
                    if (selectedVipItem == null) {
                        selectedVipItem = ((ta) vipMainActivityV3.C()).x.getSelectedVipItem();
                    }
                    if (selectedVipItem != null) {
                        vipMainActivityV3.J = false;
                        vipMainActivityV3.K = false;
                        vipMainActivityV3.H = selectedVipItem;
                        vipMainActivityV3.F = ji1.r();
                        vipMainActivityV3.P().setTraceId(vipMainActivityV3.F);
                        com.newleaf.app.android.victor.paylib.a.l.h(vipMainActivityV3, selectedVipItem, vipMainActivityV3.P(), (dhb) lazy.getValue());
                        a aVar = (a) vipMainActivityV3.D();
                        Integer numValueOf = Integer.valueOf(selectedVipItem.getGid());
                        String product_id = selectedVipItem.getProduct_id();
                        String promotion_price = selectedVipItem.getPromotion_price();
                        if (promotion_price == null || promotion_price.length() <= 0) {
                            dValueOf = Double.valueOf(Double.parseDouble(selectedVipItem.getPrice()));
                        } else {
                            String promotion_price2 = selectedVipItem.getPromotion_price();
                            dValueOf = promotion_price2 != null ? Double.valueOf(Double.parseDouble(promotion_price2)) : null;
                        }
                        Double d = dValueOf;
                        if (d != null) {
                            try {
                                iDoubleValue = new BigDecimal(String.valueOf(d.doubleValue())).multiply(new BigDecimal(100)).setScale(0, 1).intValue();
                            } catch (Exception e) {
                                iDoubleValue = (int) (d.doubleValue() * 100.0d);
                                e.printStackTrace();
                            }
                        }
                        a.l(aVar, "subscribe_click", numValueOf, product_id, Integer.valueOf(iDoubleValue), vipMainActivityV3.F, null, 32);
                    }
                    break;
                } else {
                    a.l((a) vipMainActivityV3.D(), "early_restore_click", null, null, null, null, null, 62);
                    b.b(vipMainActivityV3, subscriptionCouponInfo, vipMainActivityV3.P(), xxa.a.p0() ? 8 : 9, (dhb) lazy.getValue(), 224);
                }
                return Unit.a;
            case 3:
                int i5 = VipMainActivityV2.W;
                a.l((a) vipMainActivityV2.D(), "earn_click", null, null, null, null, null, 62);
                int i6 = EarnRewardsActivity.H;
                mf9.m(vipMainActivityV2, "my_vip", new p2b(17), 4);
                return Unit.a;
            case 4:
                int i7 = VipMainActivityV2.W;
                rea.h(vipMainActivityV2, R.string.pay_cancel);
                return Unit.a;
            case 5:
                int i8 = VipMainActivityV2.W;
                ((a) vipMainActivityV2.D()).j(true);
                return Boolean.TRUE;
            case 6:
                int i9 = VipMainActivityV2.W;
                ((a) vipMainActivityV2.D()).j(true);
                return Unit.a;
            case 7:
                int i10 = VipMainActivityV2.W;
                return new xw5(vipMainActivityV2);
            case 8:
                int i11 = VipMainActivityV2.W;
                return new dhb(vipMainActivityV2);
            case 9:
                int i12 = VipMainActivityV2.W;
                ReportBean reportBean = new ReportBean();
                reportBean.setBookId(((a) vipMainActivityV2.D()).k);
                reportBean.setChapterId(((a) vipMainActivityV2.D()).l);
                int i13 = ((a) vipMainActivityV2.D()).m;
                if (i13 == null) {
                    i13 = 0;
                }
                reportBean.setChapterOrderId(i13);
                reportBean.setPlayTraceId(((a) vipMainActivityV2.D()).j);
                reportBean.setReportInfo(((a) vipMainActivityV2.D()).o);
                reportBean.setPageName("my_vip");
                reportBean.setPrePage(vipMainActivityV2.D);
                reportBean.setSceneName("main_scene");
                reportBean.setOrderSrc("my_vip");
                reportBean.setPayMode(Integer.valueOf(((a) vipMainActivityV2.D()).p));
                reportBean.setPopPosition(PopPosition.MY_VIP.getValue());
                return reportBean;
            case 10:
                int i14 = VipMainActivityV2.W;
                vipMainActivityV2.N().dismiss();
                return Unit.a;
            case 11:
                int i15 = VipMainActivityV2.W;
                if (vipMainActivityV2.R() || ((a) vipMainActivityV2.D()).n == 110) {
                    vipMainActivityV2.T(true);
                    vipMainActivityV2.setResult(106);
                    vipMainActivityV2.finish();
                } else {
                    ((a) vipMainActivityV2.D()).j(true);
                }
                return Unit.a;
            default:
                int i16 = VipMainActivityV2.W;
                vipMainActivityV2.N().dismiss();
                return Unit.a;
        }
    }
}
