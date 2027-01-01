package defpackage;

import com.android.billingclient.api.ProductDetails;
import com.newleaf.app.android.victor.bean.VipSkuDetail;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public abstract class fl0 {
    public static String a(VipSkuDetail vipSkuDetail) {
        if (!f(vipSkuDetail)) {
            return "";
        }
        String strM = na4.a.m(vipSkuDetail.getProduct_id(), vipSkuDetail.getBasePlanId(), vipSkuDetail.getIdentifier(), false);
        return strM == null ? jl5.h("$ ", vipSkuDetail.getPromotion_price()) : strM;
    }

    public static long b(VipSkuDetail vipSkuDetail) {
        if (f(vipSkuDetail)) {
            try {
                ProductDetails.PricingPhase pricingPhaseO = na4.a.o(vipSkuDetail.getProduct_id(), vipSkuDetail.getIdentifier(), vipSkuDetail.getBasePlanId());
                Long lValueOf = pricingPhaseO != null ? Long.valueOf(pricingPhaseO.getPriceAmountMicros()) : null;
                if (lValueOf != null) {
                    return lValueOf.longValue();
                }
                String promotion_price = vipSkuDetail.getPromotion_price();
                return (long) ((promotion_price != null ? Float.parseFloat(promotion_price) : 0.0f) * 1000000.0f);
            } catch (Exception e) {
                zy5 zy5Var = zy5.a;
                yz0.D("BillingPriceFormatHelper(),getDisPriceNum==>", e);
            }
        }
        return 0L;
    }

    public static int c(VipSkuDetail vipSkuDetail) {
        if (f(vipSkuDetail)) {
            return vipSkuDetail.getRealRate();
        }
        return 0;
    }

    public static String d(VipSkuDetail vipSkuDetail) {
        String strM = na4.a.m(vipSkuDetail.getProduct_id(), vipSkuDetail.getBasePlanId(), vipSkuDetail.getIdentifier(), true);
        return strM == null ? jl5.h("$ ", vipSkuDetail.getPrice()) : strM;
    }

    public static long e(VipSkuDetail vipSkuDetail) {
        try {
            ProductDetails.PricingPhase pricingPhaseO = na4.a.o(vipSkuDetail.getProduct_id(), null, vipSkuDetail.getBasePlanId());
            Long lValueOf = pricingPhaseO != null ? Long.valueOf(pricingPhaseO.getPriceAmountMicros()) : null;
            return lValueOf != null ? lValueOf.longValue() : (long) (Float.parseFloat(vipSkuDetail.getPrice()) * 1000000.0f);
        } catch (Exception e) {
            zy5 zy5Var = zy5.a;
            yz0.D("BillingPriceFormatHelper(),getPriceNum==>", e);
            return 0L;
        }
    }

    public static boolean f(VipSkuDetail vipSkuDetail) {
        String identifier = vipSkuDetail.getIdentifier();
        return (identifier == null || identifier.length() == 0 || vipSkuDetail.getDiscount_off() <= 0) ? false : true;
    }

    public static boolean g(VipSkuDetail vipSkuDetail) {
        return vipSkuDetail.getVip_type() > 0;
    }
}
