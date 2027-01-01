package defpackage;

import android.text.TextUtils;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.fragment.app.FragmentActivity;
import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder;
import com.newleaf.app.android.victor.bean.PayPromotionItem;
import com.newleaf.app.android.victor.bean.PayWays;
import com.newleaf.app.android.victor.bean.PurchaseItem;
import com.newleaf.app.android.victor.bean.SkuDetail;
import com.newleaf.app.android.victor.paylib.dialog.RechargeMethodDialog;
import com.newleaf.app.android.victor.paylib.webpay.WebPayConfig;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.slf4j.Marker;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class zn8 extends QuickMultiTypeViewHolder {
    public final /* synthetic */ RechargeMethodDialog a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zn8(RechargeMethodDialog rechargeMethodDialog, FragmentActivity fragmentActivity) {
        super(fragmentActivity, 0, R.layout.dialog_pay_item_layout);
        this.a = rechargeMethodDialog;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:101:0x01ef  */
    /* JADX WARN: Code duplicated, block: B:104:0x01fa  */
    /* JADX WARN: Code duplicated, block: B:107:0x0201  */
    /* JADX WARN: Code duplicated, block: B:110:0x0208  */
    /* JADX WARN: Code duplicated, block: B:113:0x020f  */
    /* JADX WARN: Code duplicated, block: B:117:0x021f  */
    /* JADX WARN: Code duplicated, block: B:122:0x0238  */
    /* JADX WARN: Code duplicated, block: B:126:0x025e  */
    /* JADX WARN: Code duplicated, block: B:152:0x02fa  */
    /* JADX WARN: Code duplicated, block: B:178:0x0368  */
    /* JADX WARN: Code duplicated, block: B:50:0x014e  */
    /* JADX WARN: Code duplicated, block: B:57:0x0163  */
    /* JADX WARN: Code duplicated, block: B:61:0x017b  */
    /* JADX WARN: Code duplicated, block: B:64:0x0183  */
    /* JADX WARN: Code duplicated, block: B:67:0x018b  */
    /* JADX WARN: Code duplicated, block: B:69:0x018f  */
    /* JADX WARN: Code duplicated, block: B:75:0x019f  */
    /* JADX WARN: Code duplicated, block: B:76:0x01a2  */
    /* JADX WARN: Code duplicated, block: B:78:0x01a6  */
    /* JADX WARN: Code duplicated, block: B:84:0x01b9  */
    /* JADX WARN: Code duplicated, block: B:86:0x01bd  */
    /* JADX WARN: Code duplicated, block: B:87:0x01c2  */
    /* JADX WARN: Code duplicated, block: B:90:0x01c7  */
    /* JADX WARN: Code duplicated, block: B:91:0x01cc  */
    /* JADX WARN: Code duplicated, block: B:96:0x01db  */
    /* JADX WARN: Code duplicated, block: B:97:0x01e5 A[PHI: r16
      0x01e5: PHI (r16v1 java.lang.String) = 
      (r16v0 java.lang.String)
      (r16v0 java.lang.String)
      (r16v2 java.lang.String)
      (r16v0 java.lang.String)
      (r16v0 java.lang.String)
      (r16v3 java.lang.String)
      (r16v0 java.lang.String)
      (r16v0 java.lang.String)
     binds: [B:59:0x0176, B:108:0x0205, B:113:0x020f, B:99:0x01ec, B:65:0x0187, B:96:0x01db, B:105:0x01fe, B:62:0x017f] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:98:0x01e8  */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final void onBindViewHolder(QuickMultiTypeViewHolder.Holder holder, PurchaseItem purchaseItem) {
        PayPromotionItem payPromotionItemY;
        SkuDetail skuDetail;
        int i2;
        String type;
        String lowerCase;
        String discount_text;
        SkuDetail skuDetail2;
        SkuDetail skuDetail3;
        SkuDetail skuDetail4;
        int coins;
        SkuDetail skuDetail5;
        int bonus;
        int coins2;
        float f;
        SkuDetail skuDetail6;
        wn8 wn8Var;
        PayWays payWays;
        WebPayConfig.WebSkuDetail webSkuDetail;
        WebPayConfig.WebSkuDetail webSkuDetail2;
        WebPayConfig.WebSkuDetail webSkuDetail3;
        String strZ;
        WebPayConfig webPayConfig;
        WebPayConfig.WebSkuDetail webSkuDetail4;
        bt1 bt1Var;
        holder.getClass();
        purchaseItem.getClass();
        super.onBindViewHolder(holder, purchaseItem);
        w7b dataBinding = holder.getDataBinding();
        dataBinding.getClass();
        dl2 dl2Var = (dl2) dataBinding;
        dl2Var.w.setText(purchaseItem.getName());
        Set set = x94.a;
        String icon = purchaseItem.getIcon();
        ImageView imageView = dl2Var.r;
        imageView.getClass();
        x94.g(icon, imageView, null, null, null, new Pair(0, 0), false, false, false, null, 8156);
        dl2Var.v.setText(purchaseItem.getText());
        RechargeMethodDialog rechargeMethodDialog = this.a;
        LinkedHashMap linkedHashMap = rechargeMethodDialog.w;
        LinkedHashMap linkedHashMap2 = rechargeMethodDialog.v;
        w7b dataBinding2 = holder.getDataBinding();
        dataBinding2.getClass();
        dl2 dl2Var2 = (dl2) dataBinding2;
        LinearLayout linearLayout = dl2Var2.s;
        AppCompatTextView appCompatTextView = dl2Var2.u;
        TextView textView = dl2Var2.x;
        SkuDetail skuDetail7 = rechargeMethodDialog.f2159h;
        if (skuDetail7 != null) {
            LinkedHashMap linkedHashMap3 = new LinkedHashMap();
            for (Map.Entry entry : linkedHashMap2.entrySet()) {
                if (Intrinsics.b((dl2) entry.getValue(), dl2Var2)) {
                    linkedHashMap3.put(entry.getKey(), entry.getValue());
                }
            }
            Iterator it = CollectionsKt.q0(linkedHashMap3.keySet()).iterator();
            while (it.hasNext()) {
                int iIntValue = ((Number) it.next()).intValue();
                linkedHashMap2.remove(Integer.valueOf(iIntValue));
                linkedHashMap.remove(Integer.valueOf(iIntValue));
            }
            if (linkedHashMap2.isEmpty()) {
                rechargeMethodDialog.H();
            }
            linearLayout.getClass();
            linearLayout.setVisibility(8);
            appCompatTextView.getClass();
            appCompatTextView.setVisibility(8);
            SkuDetail skuDetail8 = rechargeMethodDialog.f2159h;
            if ((skuDetail8 == null || skuDetail8.getDiscount_off() != 100) && (payPromotionItemY = rechargeMethodDialog.y(purchaseItem)) != null) {
                String type2 = payPromotionItemY.getType();
                String strH = "";
                if (type2 == null) {
                    type2 = "";
                }
                Locale locale = Locale.ROOT;
                String lowerCase2 = type2.toLowerCase(locale);
                lowerCase2.getClass();
                Long end_time = payPromotionItemY.getEnd_time();
                long jLongValue = end_time != null ? end_time.longValue() : 0L;
                skuDetail = skuDetail7;
                switch (lowerCase2.hashCode()) {
                    case -982754077:
                        if (lowerCase2.equals("points")) {
                            i2 = R.drawable.icon_vip_gems;
                            int i3 = i2;
                            type = payPromotionItemY.getType();
                            if (type == null) {
                                type = "";
                            }
                            lowerCase = type.toLowerCase(locale);
                            lowerCase.getClass();
                            switch (lowerCase.hashCode()) {
                                case -982754077:
                                    if (lowerCase.equals("points")) {
                                        if (payPromotionItemY.getDiscount_nums() == 0) {
                                            discount_text = MBridgeConstans.ENDCARD_URL_TYPE_PL;
                                        } else {
                                            strH = dv9.h(Marker.ANY_NON_NULL_MARKER, payPromotionItemY.getDiscount_nums());
                                        }
                                    }
                                    discount_text = strH;
                                    break;
                                case -387393040:
                                    if (!lowerCase.equals("first_discount")) {
                                        discount_text = strH;
                                    } else if (TextUtils.isEmpty(payPromotionItemY.getDiscount_text())) {
                                        discount_text = MBridgeConstans.ENDCARD_URL_TYPE_PL;
                                    } else {
                                        discount_text = payPromotionItemY.getDiscount_text();
                                        if (discount_text == null) {
                                            discount_text = strH;
                                        }
                                    }
                                    break;
                                case 93921311:
                                    if (lowerCase.equals("bonus")) {
                                        skuDetail2 = rechargeMethodDialog.f2159h;
                                        if (skuDetail2 != null || skuDetail2.getCoins() != 0 || (skuDetail6 = rechargeMethodDialog.f2159h) == null || skuDetail6.getBonus() != 0) {
                                            skuDetail3 = rechargeMethodDialog.f2159h;
                                            if (skuDetail3 == null && skuDetail3.getType() == 19) {
                                                SkuDetail skuDetail9 = rechargeMethodDialog.f2159h;
                                                coins2 = skuDetail9 != null ? skuDetail9.getCoins() : 0;
                                            } else {
                                                skuDetail4 = rechargeMethodDialog.f2159h;
                                                if (skuDetail4 != null) {
                                                    coins = skuDetail4.getCoins();
                                                } else {
                                                    coins = 0;
                                                }
                                                skuDetail5 = rechargeMethodDialog.f2159h;
                                                if (skuDetail5 != null) {
                                                    bonus = skuDetail5.getBonus();
                                                } else {
                                                    bonus = 0;
                                                }
                                                coins2 = coins + bonus;
                                            }
                                            f = coins2;
                                            if (payPromotionItemY.getDiscount_rate() * f >= 1.0f) {
                                                strH = dv9.h(Marker.ANY_NON_NULL_MARKER, (int) (payPromotionItemY.getDiscount_rate() * f));
                                            }
                                        }
                                        discount_text = MBridgeConstans.ENDCARD_URL_TYPE_PL;
                                    }
                                    discount_text = strH;
                                    break;
                                case 273184065:
                                    if (!lowerCase.equals("discount")) {
                                        discount_text = strH;
                                    } else if (TextUtils.isEmpty(payPromotionItemY.getDiscount_text())) {
                                        discount_text = MBridgeConstans.ENDCARD_URL_TYPE_PL;
                                    } else {
                                        discount_text = payPromotionItemY.getDiscount_text();
                                        if (discount_text == null) {
                                            discount_text = strH;
                                        }
                                    }
                                    break;
                                default:
                                    discount_text = strH;
                                    break;
                            }
                            wn8Var = (discount_text.length() == 0 || discount_text.equals(MBridgeConstans.ENDCARD_URL_TYPE_PL)) ? null : new wn8(i3, jLongValue, discount_text, payPromotionItemY.getCountdown_des());
                            break;
                        }
                        break;
                    case -387393040:
                        if (lowerCase2.equals("first_discount")) {
                            i2 = R.drawable.icon_discount_off;
                            int i4 = i2;
                            type = payPromotionItemY.getType();
                            if (type == null) {
                                type = "";
                            }
                            lowerCase = type.toLowerCase(locale);
                            lowerCase.getClass();
                            switch (lowerCase.hashCode()) {
                                case -982754077:
                                    if (lowerCase.equals("points")) {
                                        if (payPromotionItemY.getDiscount_nums() == 0) {
                                            discount_text = MBridgeConstans.ENDCARD_URL_TYPE_PL;
                                        } else {
                                            strH = dv9.h(Marker.ANY_NON_NULL_MARKER, payPromotionItemY.getDiscount_nums());
                                        }
                                    }
                                    discount_text = strH;
                                    break;
                                case -387393040:
                                    if (!lowerCase.equals("first_discount")) {
                                        discount_text = strH;
                                    } else if (TextUtils.isEmpty(payPromotionItemY.getDiscount_text())) {
                                        discount_text = MBridgeConstans.ENDCARD_URL_TYPE_PL;
                                    } else {
                                        discount_text = payPromotionItemY.getDiscount_text();
                                        if (discount_text == null) {
                                            discount_text = strH;
                                        }
                                    }
                                    break;
                                case 93921311:
                                    if (lowerCase.equals("bonus")) {
                                        skuDetail2 = rechargeMethodDialog.f2159h;
                                        if (skuDetail2 != null) {
                                            skuDetail3 = rechargeMethodDialog.f2159h;
                                            if (skuDetail3 == null) {
                                                skuDetail4 = rechargeMethodDialog.f2159h;
                                                if (skuDetail4 != null) {
                                                    coins = skuDetail4.getCoins();
                                                } else {
                                                    coins = 0;
                                                }
                                                skuDetail5 = rechargeMethodDialog.f2159h;
                                                if (skuDetail5 != null) {
                                                    bonus = skuDetail5.getBonus();
                                                } else {
                                                    bonus = 0;
                                                }
                                                coins2 = coins + bonus;
                                            } else {
                                                skuDetail4 = rechargeMethodDialog.f2159h;
                                                if (skuDetail4 != null) {
                                                    coins = skuDetail4.getCoins();
                                                } else {
                                                    coins = 0;
                                                }
                                                skuDetail5 = rechargeMethodDialog.f2159h;
                                                if (skuDetail5 != null) {
                                                    bonus = skuDetail5.getBonus();
                                                } else {
                                                    bonus = 0;
                                                }
                                                coins2 = coins + bonus;
                                            }
                                            f = coins2;
                                            if (payPromotionItemY.getDiscount_rate() * f >= 1.0f) {
                                                strH = dv9.h(Marker.ANY_NON_NULL_MARKER, (int) (payPromotionItemY.getDiscount_rate() * f));
                                            }
                                        } else {
                                            skuDetail3 = rechargeMethodDialog.f2159h;
                                            if (skuDetail3 == null) {
                                                skuDetail4 = rechargeMethodDialog.f2159h;
                                                if (skuDetail4 != null) {
                                                    coins = skuDetail4.getCoins();
                                                } else {
                                                    coins = 0;
                                                }
                                                skuDetail5 = rechargeMethodDialog.f2159h;
                                                if (skuDetail5 != null) {
                                                    bonus = skuDetail5.getBonus();
                                                } else {
                                                    bonus = 0;
                                                }
                                                coins2 = coins + bonus;
                                            } else {
                                                skuDetail4 = rechargeMethodDialog.f2159h;
                                                if (skuDetail4 != null) {
                                                    coins = skuDetail4.getCoins();
                                                } else {
                                                    coins = 0;
                                                }
                                                skuDetail5 = rechargeMethodDialog.f2159h;
                                                if (skuDetail5 != null) {
                                                    bonus = skuDetail5.getBonus();
                                                } else {
                                                    bonus = 0;
                                                }
                                                coins2 = coins + bonus;
                                            }
                                            f = coins2;
                                            if (payPromotionItemY.getDiscount_rate() * f >= 1.0f) {
                                                strH = dv9.h(Marker.ANY_NON_NULL_MARKER, (int) (payPromotionItemY.getDiscount_rate() * f));
                                            }
                                        }
                                        discount_text = MBridgeConstans.ENDCARD_URL_TYPE_PL;
                                    }
                                    discount_text = strH;
                                    break;
                                case 273184065:
                                    if (!lowerCase.equals("discount")) {
                                        discount_text = strH;
                                    } else if (TextUtils.isEmpty(payPromotionItemY.getDiscount_text())) {
                                        discount_text = MBridgeConstans.ENDCARD_URL_TYPE_PL;
                                    } else {
                                        discount_text = payPromotionItemY.getDiscount_text();
                                        if (discount_text == null) {
                                            discount_text = strH;
                                        }
                                    }
                                    break;
                                default:
                                    discount_text = strH;
                                    break;
                            }
                            if (discount_text.length() == 0) {
                                break;
                            }
                        }
                        break;
                    case 93921311:
                        if (lowerCase2.equals("bonus")) {
                            i2 = xxa.a.n0() ? R.drawable.icon_bonus_16 : R.drawable.icon_coins_24;
                            int i5 = i2;
                            type = payPromotionItemY.getType();
                            if (type == null) {
                                type = "";
                            }
                            lowerCase = type.toLowerCase(locale);
                            lowerCase.getClass();
                            switch (lowerCase.hashCode()) {
                                case -982754077:
                                    if (lowerCase.equals("points")) {
                                        if (payPromotionItemY.getDiscount_nums() == 0) {
                                            discount_text = MBridgeConstans.ENDCARD_URL_TYPE_PL;
                                        } else {
                                            strH = dv9.h(Marker.ANY_NON_NULL_MARKER, payPromotionItemY.getDiscount_nums());
                                        }
                                    }
                                    discount_text = strH;
                                    break;
                                case -387393040:
                                    if (!lowerCase.equals("first_discount")) {
                                        discount_text = strH;
                                    } else if (TextUtils.isEmpty(payPromotionItemY.getDiscount_text())) {
                                        discount_text = MBridgeConstans.ENDCARD_URL_TYPE_PL;
                                    } else {
                                        discount_text = payPromotionItemY.getDiscount_text();
                                        if (discount_text == null) {
                                            discount_text = strH;
                                        }
                                    }
                                    break;
                                case 93921311:
                                    if (lowerCase.equals("bonus")) {
                                        skuDetail2 = rechargeMethodDialog.f2159h;
                                        if (skuDetail2 != null) {
                                            skuDetail3 = rechargeMethodDialog.f2159h;
                                            if (skuDetail3 == null) {
                                                skuDetail4 = rechargeMethodDialog.f2159h;
                                                if (skuDetail4 != null) {
                                                    coins = skuDetail4.getCoins();
                                                } else {
                                                    coins = 0;
                                                }
                                                skuDetail5 = rechargeMethodDialog.f2159h;
                                                if (skuDetail5 != null) {
                                                    bonus = skuDetail5.getBonus();
                                                } else {
                                                    bonus = 0;
                                                }
                                                coins2 = coins + bonus;
                                            } else {
                                                skuDetail4 = rechargeMethodDialog.f2159h;
                                                if (skuDetail4 != null) {
                                                    coins = skuDetail4.getCoins();
                                                } else {
                                                    coins = 0;
                                                }
                                                skuDetail5 = rechargeMethodDialog.f2159h;
                                                if (skuDetail5 != null) {
                                                    bonus = skuDetail5.getBonus();
                                                } else {
                                                    bonus = 0;
                                                }
                                                coins2 = coins + bonus;
                                            }
                                            f = coins2;
                                            if (payPromotionItemY.getDiscount_rate() * f >= 1.0f) {
                                                strH = dv9.h(Marker.ANY_NON_NULL_MARKER, (int) (payPromotionItemY.getDiscount_rate() * f));
                                            }
                                        } else {
                                            skuDetail3 = rechargeMethodDialog.f2159h;
                                            if (skuDetail3 == null) {
                                                skuDetail4 = rechargeMethodDialog.f2159h;
                                                if (skuDetail4 != null) {
                                                    coins = skuDetail4.getCoins();
                                                } else {
                                                    coins = 0;
                                                }
                                                skuDetail5 = rechargeMethodDialog.f2159h;
                                                if (skuDetail5 != null) {
                                                    bonus = skuDetail5.getBonus();
                                                } else {
                                                    bonus = 0;
                                                }
                                                coins2 = coins + bonus;
                                            } else {
                                                skuDetail4 = rechargeMethodDialog.f2159h;
                                                if (skuDetail4 != null) {
                                                    coins = skuDetail4.getCoins();
                                                } else {
                                                    coins = 0;
                                                }
                                                skuDetail5 = rechargeMethodDialog.f2159h;
                                                if (skuDetail5 != null) {
                                                    bonus = skuDetail5.getBonus();
                                                } else {
                                                    bonus = 0;
                                                }
                                                coins2 = coins + bonus;
                                            }
                                            f = coins2;
                                            if (payPromotionItemY.getDiscount_rate() * f >= 1.0f) {
                                                strH = dv9.h(Marker.ANY_NON_NULL_MARKER, (int) (payPromotionItemY.getDiscount_rate() * f));
                                            }
                                        }
                                        discount_text = MBridgeConstans.ENDCARD_URL_TYPE_PL;
                                    }
                                    discount_text = strH;
                                    break;
                                case 273184065:
                                    if (!lowerCase.equals("discount")) {
                                        discount_text = strH;
                                    } else if (TextUtils.isEmpty(payPromotionItemY.getDiscount_text())) {
                                        discount_text = MBridgeConstans.ENDCARD_URL_TYPE_PL;
                                    } else {
                                        discount_text = payPromotionItemY.getDiscount_text();
                                        if (discount_text == null) {
                                            discount_text = strH;
                                        }
                                    }
                                    break;
                                default:
                                    discount_text = strH;
                                    break;
                            }
                            if (discount_text.length() == 0) {
                                break;
                            }
                        }
                        break;
                    case 273184065:
                        if (lowerCase2.equals("discount")) {
                            i2 = R.drawable.icon_discount_off;
                            int i6 = i2;
                            type = payPromotionItemY.getType();
                            if (type == null) {
                                type = "";
                            }
                            lowerCase = type.toLowerCase(locale);
                            lowerCase.getClass();
                            switch (lowerCase.hashCode()) {
                                case -982754077:
                                    if (lowerCase.equals("points")) {
                                        if (payPromotionItemY.getDiscount_nums() == 0) {
                                            discount_text = MBridgeConstans.ENDCARD_URL_TYPE_PL;
                                        } else {
                                            strH = dv9.h(Marker.ANY_NON_NULL_MARKER, payPromotionItemY.getDiscount_nums());
                                        }
                                    }
                                    discount_text = strH;
                                    break;
                                case -387393040:
                                    if (!lowerCase.equals("first_discount")) {
                                        discount_text = strH;
                                    } else if (TextUtils.isEmpty(payPromotionItemY.getDiscount_text())) {
                                        discount_text = MBridgeConstans.ENDCARD_URL_TYPE_PL;
                                    } else {
                                        discount_text = payPromotionItemY.getDiscount_text();
                                        if (discount_text == null) {
                                            discount_text = strH;
                                        }
                                    }
                                    break;
                                case 93921311:
                                    if (lowerCase.equals("bonus")) {
                                        skuDetail2 = rechargeMethodDialog.f2159h;
                                        if (skuDetail2 != null) {
                                            skuDetail3 = rechargeMethodDialog.f2159h;
                                            if (skuDetail3 == null) {
                                                skuDetail4 = rechargeMethodDialog.f2159h;
                                                if (skuDetail4 != null) {
                                                    coins = skuDetail4.getCoins();
                                                } else {
                                                    coins = 0;
                                                }
                                                skuDetail5 = rechargeMethodDialog.f2159h;
                                                if (skuDetail5 != null) {
                                                    bonus = skuDetail5.getBonus();
                                                } else {
                                                    bonus = 0;
                                                }
                                                coins2 = coins + bonus;
                                            } else {
                                                skuDetail4 = rechargeMethodDialog.f2159h;
                                                if (skuDetail4 != null) {
                                                    coins = skuDetail4.getCoins();
                                                } else {
                                                    coins = 0;
                                                }
                                                skuDetail5 = rechargeMethodDialog.f2159h;
                                                if (skuDetail5 != null) {
                                                    bonus = skuDetail5.getBonus();
                                                } else {
                                                    bonus = 0;
                                                }
                                                coins2 = coins + bonus;
                                            }
                                            f = coins2;
                                            if (payPromotionItemY.getDiscount_rate() * f >= 1.0f) {
                                                strH = dv9.h(Marker.ANY_NON_NULL_MARKER, (int) (payPromotionItemY.getDiscount_rate() * f));
                                            }
                                        } else {
                                            skuDetail3 = rechargeMethodDialog.f2159h;
                                            if (skuDetail3 == null) {
                                                skuDetail4 = rechargeMethodDialog.f2159h;
                                                if (skuDetail4 != null) {
                                                    coins = skuDetail4.getCoins();
                                                } else {
                                                    coins = 0;
                                                }
                                                skuDetail5 = rechargeMethodDialog.f2159h;
                                                if (skuDetail5 != null) {
                                                    bonus = skuDetail5.getBonus();
                                                } else {
                                                    bonus = 0;
                                                }
                                                coins2 = coins + bonus;
                                            } else {
                                                skuDetail4 = rechargeMethodDialog.f2159h;
                                                if (skuDetail4 != null) {
                                                    coins = skuDetail4.getCoins();
                                                } else {
                                                    coins = 0;
                                                }
                                                skuDetail5 = rechargeMethodDialog.f2159h;
                                                if (skuDetail5 != null) {
                                                    bonus = skuDetail5.getBonus();
                                                } else {
                                                    bonus = 0;
                                                }
                                                coins2 = coins + bonus;
                                            }
                                            f = coins2;
                                            if (payPromotionItemY.getDiscount_rate() * f >= 1.0f) {
                                                strH = dv9.h(Marker.ANY_NON_NULL_MARKER, (int) (payPromotionItemY.getDiscount_rate() * f));
                                            }
                                        }
                                        discount_text = MBridgeConstans.ENDCARD_URL_TYPE_PL;
                                    }
                                    discount_text = strH;
                                    break;
                                case 273184065:
                                    if (!lowerCase.equals("discount")) {
                                        discount_text = strH;
                                    } else if (TextUtils.isEmpty(payPromotionItemY.getDiscount_text())) {
                                        discount_text = MBridgeConstans.ENDCARD_URL_TYPE_PL;
                                    } else {
                                        discount_text = payPromotionItemY.getDiscount_text();
                                        if (discount_text == null) {
                                            discount_text = strH;
                                        }
                                    }
                                    break;
                                default:
                                    discount_text = strH;
                                    break;
                            }
                            if (discount_text.length() == 0) {
                                break;
                            }
                        }
                        break;
                }
                if (wn8Var != null) {
                    textView.getClass();
                    textView.setVisibility(8);
                    linearLayout.setVisibility(0);
                    dl2Var2.q.setImageResource(wn8Var.a);
                    dl2Var2.t.setText(wn8Var.b);
                    strZ = RechargeMethodDialog.z(wn8Var);
                    if (strZ != null || strZ.length() == 0) {
                        appCompatTextView.setVisibility(8);
                    } else {
                        int report_channel = purchaseItem.getReport_channel();
                        Integer numValueOf = report_channel > 0 ? Integer.valueOf(report_channel) : null;
                        int iIntValue2 = numValueOf != null ? numValueOf.intValue() : purchaseItem.getReport_channel();
                        linkedHashMap2.put(Integer.valueOf(iIntValue2), dl2Var2);
                        linkedHashMap.put(Integer.valueOf(iIntValue2), wn8Var);
                        appCompatTextView.setVisibility(0);
                        appCompatTextView.setText(strZ);
                        RechargeMethodDialog.C(appCompatTextView, strZ);
                        if (rechargeMethodDialog.u == null && rechargeMethodDialog.isAdded() && !linkedHashMap.isEmpty()) {
                            k17 k17Var = new k17(rechargeMethodDialog, 5);
                            ab6 ab6Var = ct1.a;
                            if (ab6Var.B().containsKey(1000)) {
                                bt1Var = (bt1) js1.g(1000, ab6Var.B());
                            } else {
                                bt1Var = new bt1(1000);
                                ab6Var.B().put(1000, bt1Var);
                            }
                            ds5 viewLifecycleOwner = rechargeMethodDialog.getViewLifecycleOwner();
                            viewLifecycleOwner.getClass();
                            bt1Var.b(viewLifecycleOwner, 0L, k17Var);
                            rechargeMethodDialog.u = k17Var;
                        }
                    }
                    webPayConfig = rechargeMethodDialog.f2160i;
                    if (webPayConfig != null && (webSkuDetail4 = webPayConfig.getWebSkuDetail()) != null) {
                        webSkuDetail4.setShowPrice(rechargeMethodDialog.m);
                    }
                } else {
                    payWays = rechargeMethodDialog.n;
                    if (payWays == null && payWays.getShow_price() == 1) {
                        textView.setVisibility(0);
                        if (skuDetail.getVip_type() <= 0 || skuDetail.getDiscount_off() <= 0) {
                            textView.setText(rechargeMethodDialog.m);
                            WebPayConfig webPayConfig2 = rechargeMethodDialog.f2160i;
                            if (webPayConfig2 != null && (webSkuDetail = webPayConfig2.getWebSkuDetail()) != null) {
                                webSkuDetail.setShowPrice(rechargeMethodDialog.m);
                            }
                        } else {
                            String strM = na4.a.m(skuDetail.getProduct_id(), skuDetail.getBasePlanId(), skuDetail.getIdentifier(), false);
                            if (strM == null) {
                                strM = jl5.h("$", skuDetail.getPromotion_price());
                            }
                            textView.setText(strM);
                            WebPayConfig webPayConfig3 = rechargeMethodDialog.f2160i;
                            if (webPayConfig3 != null && (webSkuDetail3 = webPayConfig3.getWebSkuDetail()) != null) {
                                webSkuDetail3.setShowPrice(rechargeMethodDialog.m);
                            }
                            WebPayConfig webPayConfig4 = rechargeMethodDialog.f2160i;
                            if (webPayConfig4 != null && (webSkuDetail2 = webPayConfig4.getWebSkuDetail()) != null) {
                                webSkuDetail2.setDiscountPrice(strM);
                            }
                        }
                    } else {
                        textView.setVisibility(8);
                    }
                }
            } else {
                skuDetail = skuDetail7;
            }
            if (wn8Var != null) {
                textView.getClass();
                textView.setVisibility(8);
                linearLayout.setVisibility(0);
                dl2Var2.q.setImageResource(wn8Var.a);
                dl2Var2.t.setText(wn8Var.b);
                strZ = RechargeMethodDialog.z(wn8Var);
                if (strZ != null) {
                    appCompatTextView.setVisibility(8);
                } else {
                    appCompatTextView.setVisibility(8);
                }
                webPayConfig = rechargeMethodDialog.f2160i;
                if (webPayConfig != null) {
                    webSkuDetail4.setShowPrice(rechargeMethodDialog.m);
                }
            } else {
                payWays = rechargeMethodDialog.n;
                if (payWays == null) {
                    textView.setVisibility(8);
                } else {
                    textView.setVisibility(8);
                }
            }
        }
        goa.n(new qv7(15, rechargeMethodDialog, purchaseItem), dl2Var.d);
    }
}
