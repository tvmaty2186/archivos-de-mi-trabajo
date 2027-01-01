package defpackage;

import android.content.Intent;
import android.net.Uri;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.lifecycle.b;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.q;
import androidx.recyclerview.widget.v;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.bean.SubscriptionCouponInfo;
import com.newleaf.app.android.victor.bean.VipSkuDetail;
import com.newleaf.app.android.victor.vip.VipBenefitDialogConfig;
import com.newleaf.app.android.victor.vip.VipMainInfoResp;
import com.newleaf.app.android.victor.vip.v2.VipMainActivityV2;
import com.newleaf.app.android.victor.vip.v2.VipMainActivityV2$observe$lambda$3$1$$inlined$withOnResumed$1;
import com.newleaf.app.android.victor.vip.v2.a;
import java.math.BigDecimal;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class xgb implements Function1 {
    public final /* synthetic */ int a;
    public final /* synthetic */ VipMainActivityV2 b;

    public /* synthetic */ xgb(VipMainActivityV2 vipMainActivityV2, int i2) {
        this.a = i2;
        this.b = vipMainActivityV2;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i2 = this.a;
        Double dValueOf = null;
        int iDoubleValue = 0;
        VipMainActivityV2 vipMainActivityV2 = this.b;
        switch (i2) {
            case 0:
                int i3 = VipMainActivityV2.W;
                ((v69) obj).getClass();
                try {
                    ((ta) vipMainActivityV2.C()).x.post(new rz9(vipMainActivityV2, 28));
                    q adapter = ((ta) vipMainActivityV2.C()).w.getAdapter();
                    try {
                        ((ta) vipMainActivityV2.C()).w.setAdapter(null);
                        ((ta) vipMainActivityV2.C()).w.getRecycledViewPool().a();
                    } finally {
                        ((ta) vipMainActivityV2.C()).w.setAdapter(adapter);
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                }
                return Unit.a;
            case 1:
                Integer num = (Integer) obj;
                int i4 = VipMainActivityV2.W;
                if (num != null && num.intValue() == 1) {
                    ((ta) vipMainActivityV2.C()).u.k();
                } else if ((num != null && num.intValue() == 2) || num == null || num.intValue() != 11) {
                    ((ta) vipMainActivityV2.C()).u.f();
                } else {
                    ((ta) vipMainActivityV2.C()).u.i();
                }
                return Unit.a;
            case 2:
                VipMainInfoResp vipMainInfoResp = (VipMainInfoResp) obj;
                int i5 = VipMainActivityV2.W;
                String page_name = vipMainInfoResp.getPage_name();
                if (page_name != null && page_name.length() > 0) {
                    ((ta) vipMainActivityV2.C()).y.w.setText(vipMainInfoResp.getPage_name());
                }
                ImageView imageView = ((ta) vipMainActivityV2.C()).t;
                imageView.getClass();
                imageView.setVisibility(0);
                v layoutManager = ((ta) vipMainActivityV2.C()).w.getLayoutManager();
                LinearLayoutManager linearLayoutManager = layoutManager instanceof LinearLayoutManager ? (LinearLayoutManager) layoutManager : null;
                if (linearLayoutManager != null && linearLayoutManager.findFirstCompletelyVisibleItemPosition() == 0 && ((ta) vipMainActivityV2.C()).t.getTranslationY() != 0.0f) {
                    ((ta) vipMainActivityV2.C()).t.setTranslationY(0.0f);
                }
                VipBenefitDialogConfig novelVipBenefitPopup = vipMainInfoResp.getNovelVipBenefitPopup();
                if (novelVipBenefitPopup != null) {
                    ki1.C(b.a(vipMainActivityV2), null, null, new VipMainActivityV2$observe$lambda$3$1$$inlined$withOnResumed$1(vipMainActivityV2, null, vipMainActivityV2, novelVipBenefitPopup), 3);
                }
                return Unit.a;
            case 3:
                int i6 = VipMainActivityV2.W;
                rea.i(vipMainActivityV2, vipMainActivityV2.getString(R.string.discount_has_expired));
                return Unit.a;
            case 4:
                VipSkuDetail vipSkuDetail = (VipSkuDetail) obj;
                int i7 = VipMainActivityV2.W;
                vipSkuDetail.getClass();
                if (vipSkuDetail.getVipCategory() != ((a) vipMainActivityV2.D()).s) {
                    ((a) vipMainActivityV2.D()).s = vipSkuDetail.getVipCategory();
                    vipMainActivityV2.X(vipSkuDetail.getVipCategory());
                }
                a aVar = (a) vipMainActivityV2.D();
                Integer numValueOf = Integer.valueOf(vipSkuDetail.getGid());
                String product_id = vipSkuDetail.getProduct_id();
                String promotion_price = vipSkuDetail.getPromotion_price();
                if (promotion_price == null || promotion_price.length() <= 0) {
                    dValueOf = Double.valueOf(Double.parseDouble(vipSkuDetail.getPrice()));
                } else {
                    String promotion_price2 = vipSkuDetail.getPromotion_price();
                    if (promotion_price2 != null) {
                        dValueOf = Double.valueOf(Double.parseDouble(promotion_price2));
                    }
                }
                if (dValueOf != null) {
                    try {
                        iDoubleValue = new BigDecimal(String.valueOf(dValueOf.doubleValue())).multiply(new BigDecimal(100)).setScale(0, 1).intValue();
                    } catch (Exception e2) {
                        iDoubleValue = (int) (dValueOf.doubleValue() * 100.0d);
                        e2.printStackTrace();
                    }
                    break;
                }
                a.l(aVar, "sku_selected", numValueOf, product_id, Integer.valueOf(iDoubleValue), null, String.valueOf(vipSkuDetail.getRealRate()), 16);
                return Unit.a;
            case 5:
                SubscriptionCouponInfo subscriptionCouponInfo = (SubscriptionCouponInfo) obj;
                int i8 = VipMainActivityV2.W;
                subscriptionCouponInfo.getClass();
                vipMainActivityV2.V(subscriptionCouponInfo);
                return Unit.a;
            case 6:
                SubscriptionCouponInfo subscriptionCouponInfo2 = (SubscriptionCouponInfo) obj;
                int i9 = VipMainActivityV2.W;
                VipMainActivityV2 vipMainActivityV3 = this.b;
                a.l((a) vipMainActivityV3.D(), "early_restore_click", null, null, null, null, null, 62);
                if (subscriptionCouponInfo2 == null) {
                    Uri uri = Uri.parse("https://play.google.com/store/account/subscriptions?package=" + vipMainActivityV3.getPackageName());
                    vipMainActivityV3.O = true;
                    try {
                        try {
                            Intent intent = new Intent("android.intent.action.VIEW", uri);
                            intent.setPackage("com.android.vending");
                            vipMainActivityV3.startActivity(intent);
                        } catch (Exception e3) {
                            vipMainActivityV3.O = false;
                            e3.printStackTrace();
                        }
                    } catch (Exception unused) {
                        vipMainActivityV3.startActivity(new Intent("android.intent.action.VIEW", uri));
                    }
                    break;
                } else {
                    dhb dhbVar = (dhb) vipMainActivityV3.U.getValue();
                    com.newleaf.app.android.victor.paylib.resume.b.b(vipMainActivityV3, subscriptionCouponInfo2, vipMainActivityV3.P(), xxa.a.p0() ? 8 : 9, dhbVar, 224);
                }
                return Unit.a;
            case 7:
                SubscriptionCouponInfo subscriptionCouponInfo3 = (SubscriptionCouponInfo) obj;
                int i10 = VipMainActivityV2.W;
                subscriptionCouponInfo3.getClass();
                vipMainActivityV2.Q = subscriptionCouponInfo3;
                ((ta) vipMainActivityV2.C()).x.f();
                ((ta) vipMainActivityV2.C()).A.setText(R.string.vip_subscription_resume);
                String strO = VipMainActivityV2.O(subscriptionCouponInfo3);
                ((ta) vipMainActivityV2.C()).z.setText(strO);
                TextView textView = ((ta) vipMainActivityV2.C()).z;
                textView.getClass();
                textView.setVisibility(StringsKt.V(strO) ? 8 : 0);
                return Unit.a;
            default:
                VipSkuDetail vipSkuDetail2 = (VipSkuDetail) obj;
                vipMainActivityV2.Q = null;
                ((ta) vipMainActivityV2.C()).v.d(null);
                ((ta) vipMainActivityV2.C()).A.setText(R.string.vip_list_title);
                vipMainActivityV2.Q(vipSkuDetail2);
                if (vipSkuDetail2.getVipCategory() != ((a) vipMainActivityV2.D()).s) {
                    ((a) vipMainActivityV2.D()).s = vipSkuDetail2.getVipCategory();
                    vipMainActivityV2.X(vipSkuDetail2.getVipCategory());
                }
                a aVar2 = (a) vipMainActivityV2.D();
                Integer numValueOf2 = Integer.valueOf(vipSkuDetail2.getGid());
                String product_id2 = vipSkuDetail2.getProduct_id();
                String promotion_price3 = vipSkuDetail2.getPromotion_price();
                if (promotion_price3 == null || promotion_price3.length() <= 0) {
                    dValueOf = Double.valueOf(Double.parseDouble(vipSkuDetail2.getPrice()));
                } else {
                    String promotion_price4 = vipSkuDetail2.getPromotion_price();
                    if (promotion_price4 != null) {
                        dValueOf = Double.valueOf(Double.parseDouble(promotion_price4));
                    }
                }
                if (dValueOf != null) {
                    try {
                        iDoubleValue = new BigDecimal(String.valueOf(dValueOf.doubleValue())).multiply(new BigDecimal(100)).setScale(0, 1).intValue();
                    } catch (Exception e4) {
                        iDoubleValue = (int) (dValueOf.doubleValue() * 100.0d);
                        e4.printStackTrace();
                    }
                    break;
                }
                a.l(aVar2, "sku_selected", numValueOf2, product_id2, Integer.valueOf(iDoubleValue), null, String.valueOf(vipSkuDetail2.getRealRate()), 16);
                return Unit.a;
        }
    }
}
