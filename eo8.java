package defpackage;

import android.text.TextUtils;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.FragmentActivity;
import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder;
import com.newleaf.app.android.victor.bean.PayPromotionItem;
import com.newleaf.app.android.victor.bean.PurchaseButtonStyle;
import com.newleaf.app.android.victor.bean.PurchaseItem;
import com.newleaf.app.android.victor.bean.SkuDetail;
import com.newleaf.app.android.victor.paylib.dialog.RechargeMethodV2Dialog;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.slf4j.Marker;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class eo8 extends QuickMultiTypeViewHolder {
    public final /* synthetic */ RechargeMethodV2Dialog a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public eo8(RechargeMethodV2Dialog rechargeMethodV2Dialog, FragmentActivity fragmentActivity) {
        super(fragmentActivity, 0, R.layout.dialog_recharge_method_v2_item_layout);
        this.a = rechargeMethodV2Dialog;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:101:0x01f6  */
    /* JADX WARN: Code duplicated, block: B:104:0x01fe  */
    /* JADX WARN: Code duplicated, block: B:107:0x0206  */
    /* JADX WARN: Code duplicated, block: B:109:0x020a  */
    /* JADX WARN: Code duplicated, block: B:116:0x021d  */
    /* JADX WARN: Code duplicated, block: B:118:0x0221  */
    /* JADX WARN: Code duplicated, block: B:124:0x0234  */
    /* JADX WARN: Code duplicated, block: B:126:0x0238  */
    /* JADX WARN: Code duplicated, block: B:127:0x023d  */
    /* JADX WARN: Code duplicated, block: B:130:0x0242  */
    /* JADX WARN: Code duplicated, block: B:131:0x0247  */
    /* JADX WARN: Code duplicated, block: B:134:0x0255  */
    /* JADX WARN: Code duplicated, block: B:137:0x025c  */
    /* JADX WARN: Code duplicated, block: B:140:0x0267  */
    /* JADX WARN: Code duplicated, block: B:141:0x026f  */
    /* JADX WARN: Code duplicated, block: B:144:0x0276  */
    /* JADX WARN: Code duplicated, block: B:151:0x028c  */
    /* JADX WARN: Code duplicated, block: B:156:0x029c  */
    /* JADX WARN: Code duplicated, block: B:157:0x02a3  */
    /* JADX WARN: Code duplicated, block: B:193:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:194:? A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:195:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:196:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:197:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:198:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:90:0x01c9  */
    /* JADX WARN: Code duplicated, block: B:93:0x01d3  */
    /* JADX WARN: Code duplicated, block: B:97:0x01e0  */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final void onBindViewHolder(QuickMultiTypeViewHolder.Holder holder, PurchaseItem purchaseItem) {
        PayPromotionItem payPromotionItemY;
        int i2;
        int i3;
        String type;
        String lowerCase;
        String strH;
        SkuDetail skuDetail;
        SkuDetail skuDetail2;
        SkuDetail skuDetail3;
        int coins;
        SkuDetail skuDetail4;
        int bonus;
        int coins2;
        SkuDetail skuDetail5;
        Long end_time;
        long jLongValue;
        bt1 bt1Var;
        holder.getClass();
        purchaseItem.getClass();
        super.onBindViewHolder(holder, purchaseItem);
        w7b dataBinding = holder.getDataBinding();
        dataBinding.getClass();
        zl2 zl2Var = (zl2) dataBinding;
        ConstraintLayout constraintLayout = zl2Var.q;
        TextView textView = zl2Var.y;
        ImageView imageView = zl2Var.u;
        ConstraintLayout constraintLayout2 = zl2Var.r;
        int bindingAdapterPosition = holder.getBindingAdapterPosition();
        RechargeMethodV2Dialog rechargeMethodV2Dialog = this.a;
        constraintLayout2.setSelected(bindingAdapterPosition == rechargeMethodV2Dialog.s);
        int bindingAdapterPosition2 = holder.getBindingAdapterPosition();
        ViewGroup.LayoutParams layoutParams = constraintLayout2.getLayoutParams();
        co8 co8Var = null;
        ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
        if (marginLayoutParams != null) {
            marginLayoutParams.bottomMargin = bindingAdapterPosition2 == cd1.h(rechargeMethodV2Dialog.m) ? 0 : z69.a(4.0f);
            constraintLayout2.setLayoutParams(marginLayoutParams);
        }
        zl2Var.z.setText(purchaseItem.getName());
        PurchaseButtonStyle button_style = purchaseItem.getButton_style();
        String left_icon = button_style != null ? button_style.getLeft_icon() : null;
        ImageView imageView2 = zl2Var.t;
        imageView2.getClass();
        RechargeMethodV2Dialog.D(imageView2, left_icon);
        String icon = purchaseItem.getIcon();
        boolean z = icon != null && (StringsKt.V(icon) ^ true);
        String text = purchaseItem.getText();
        boolean z2 = text != null && (StringsKt.V(text) ^ true);
        if (z || z2) {
            constraintLayout.getClass();
            constraintLayout.setVisibility(0);
        } else {
            constraintLayout.getClass();
            constraintLayout.setVisibility(8);
        }
        if (z) {
            imageView.getClass();
            imageView.setVisibility(0);
            RechargeMethodV2Dialog.D(imageView, purchaseItem.getIcon());
        } else {
            imageView.getClass();
            imageView.setVisibility(8);
            imageView.setImageDrawable(null);
        }
        if (z2) {
            textView.getClass();
            textView.setVisibility(0);
            textView.setText(purchaseItem.getText());
        } else {
            textView.getClass();
            textView.setVisibility(8);
            textView.setText("");
        }
        LinkedHashMap linkedHashMap = rechargeMethodV2Dialog.v;
        LinkedHashMap linkedHashMap2 = rechargeMethodV2Dialog.u;
        w7b dataBinding2 = holder.getDataBinding();
        dataBinding2.getClass();
        zl2 zl2Var2 = (zl2) dataBinding2;
        LinearLayout linearLayout = zl2Var2.v;
        AppCompatTextView appCompatTextView = zl2Var2.x;
        if (rechargeMethodV2Dialog.f2161h != null) {
            LinkedHashMap linkedHashMap3 = new LinkedHashMap();
            for (Map.Entry entry : linkedHashMap2.entrySet()) {
                if (Intrinsics.b((zl2) entry.getValue(), zl2Var2)) {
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
                rechargeMethodV2Dialog.M();
            }
            linearLayout.getClass();
            linearLayout.setVisibility(8);
            appCompatTextView.getClass();
            appCompatTextView.setVisibility(8);
            SkuDetail skuDetail6 = rechargeMethodV2Dialog.f2161h;
            if ((skuDetail6 == null || skuDetail6.getDiscount_off() != 100) && (payPromotionItemY = rechargeMethodV2Dialog.y(purchaseItem)) != null) {
                String type2 = payPromotionItemY.getType();
                String str = type2 == null ? "" : type2;
                Locale locale = Locale.ROOT;
                String lowerCase2 = str.toLowerCase(locale);
                lowerCase2.getClass();
                switch (lowerCase2.hashCode()) {
                    case -982754077:
                        if (lowerCase2.equals("points")) {
                            i2 = R.drawable.icon_vip_gems;
                            i3 = i2;
                            type = payPromotionItemY.getType();
                            if (type == null) {
                                type = "";
                            }
                            lowerCase = type.toLowerCase(locale);
                            lowerCase.getClass();
                            switch (lowerCase.hashCode()) {
                                case -982754077:
                                    strH = (lowerCase.equals("points") || payPromotionItemY.getDiscount_nums() == 0) ? MBridgeConstans.ENDCARD_URL_TYPE_PL : dv9.h(Marker.ANY_NON_NULL_MARKER, payPromotionItemY.getDiscount_nums());
                                    break;
                                case -387393040:
                                    if (!lowerCase.equals("first_discount")) {
                                        strH = MBridgeConstans.ENDCARD_URL_TYPE_PL;
                                    } else if (TextUtils.isEmpty(payPromotionItemY.getDiscount_text())) {
                                        strH = MBridgeConstans.ENDCARD_URL_TYPE_PL;
                                    } else {
                                        strH = payPromotionItemY.getDiscount_text();
                                        strH.getClass();
                                    }
                                    break;
                                case 93921311:
                                    if (lowerCase.equals("bonus")) {
                                        skuDetail = rechargeMethodV2Dialog.f2161h;
                                        if (skuDetail == null && skuDetail.getCoins() == 0 && (skuDetail5 = rechargeMethodV2Dialog.f2161h) != null && skuDetail5.getBonus() == 0) {
                                            strH = MBridgeConstans.ENDCARD_URL_TYPE_PL;
                                        } else {
                                            skuDetail2 = rechargeMethodV2Dialog.f2161h;
                                            if (skuDetail2 == null && skuDetail2.getType() == 19) {
                                                SkuDetail skuDetail7 = rechargeMethodV2Dialog.f2161h;
                                                coins2 = skuDetail7 != null ? skuDetail7.getCoins() : 0;
                                            } else {
                                                skuDetail3 = rechargeMethodV2Dialog.f2161h;
                                                if (skuDetail3 != null) {
                                                    coins = skuDetail3.getCoins();
                                                } else {
                                                    coins = 0;
                                                }
                                                skuDetail4 = rechargeMethodV2Dialog.f2161h;
                                                if (skuDetail4 != null) {
                                                    bonus = skuDetail4.getBonus();
                                                } else {
                                                    bonus = 0;
                                                }
                                                coins2 = coins + bonus;
                                            }
                                            strH = dv9.h(Marker.ANY_NON_NULL_MARKER, (int) (payPromotionItemY.getDiscount_rate() * coins2));
                                        }
                                    } else {
                                        strH = MBridgeConstans.ENDCARD_URL_TYPE_PL;
                                    }
                                    break;
                                case 273184065:
                                    if (!lowerCase.equals("discount")) {
                                        strH = MBridgeConstans.ENDCARD_URL_TYPE_PL;
                                    } else if (TextUtils.isEmpty(payPromotionItemY.getDiscount_text())) {
                                        strH = MBridgeConstans.ENDCARD_URL_TYPE_PL;
                                    } else {
                                        strH = payPromotionItemY.getDiscount_text();
                                        strH.getClass();
                                    }
                                    break;
                                default:
                                    strH = MBridgeConstans.ENDCARD_URL_TYPE_PL;
                                    break;
                            }
                            if (strH.length() == 0 && !strH.equals(MBridgeConstans.ENDCARD_URL_TYPE_PL)) {
                                end_time = payPromotionItemY.getEnd_time();
                                if (end_time != null) {
                                    jLongValue = end_time.longValue();
                                } else {
                                    jLongValue = 0;
                                }
                                co8Var = new co8(i3, jLongValue, strH, payPromotionItemY.getCountdown_des());
                            } else {
                                co8Var = null;
                            }
                        } else {
                            co8Var = null;
                        }
                        break;
                    case -387393040:
                        if (lowerCase2.equals("first_discount")) {
                            i2 = R.drawable.icon_discount_off;
                            i3 = i2;
                            type = payPromotionItemY.getType();
                            if (type == null) {
                                type = "";
                            }
                            lowerCase = type.toLowerCase(locale);
                            lowerCase.getClass();
                            switch (lowerCase.hashCode()) {
                                case -982754077:
                                    if (lowerCase.equals("points")) {
                                    }
                                    break;
                                case -387393040:
                                    if (!lowerCase.equals("first_discount")) {
                                        strH = MBridgeConstans.ENDCARD_URL_TYPE_PL;
                                    } else if (TextUtils.isEmpty(payPromotionItemY.getDiscount_text())) {
                                        strH = MBridgeConstans.ENDCARD_URL_TYPE_PL;
                                    } else {
                                        strH = payPromotionItemY.getDiscount_text();
                                        strH.getClass();
                                    }
                                    break;
                                case 93921311:
                                    if (lowerCase.equals("bonus")) {
                                        strH = MBridgeConstans.ENDCARD_URL_TYPE_PL;
                                    } else {
                                        skuDetail = rechargeMethodV2Dialog.f2161h;
                                        if (skuDetail == null) {
                                            skuDetail2 = rechargeMethodV2Dialog.f2161h;
                                            if (skuDetail2 == null) {
                                                skuDetail3 = rechargeMethodV2Dialog.f2161h;
                                                if (skuDetail3 != null) {
                                                    coins = skuDetail3.getCoins();
                                                } else {
                                                    coins = 0;
                                                }
                                                skuDetail4 = rechargeMethodV2Dialog.f2161h;
                                                if (skuDetail4 != null) {
                                                    bonus = skuDetail4.getBonus();
                                                } else {
                                                    bonus = 0;
                                                }
                                                coins2 = coins + bonus;
                                            } else {
                                                skuDetail3 = rechargeMethodV2Dialog.f2161h;
                                                if (skuDetail3 != null) {
                                                    coins = skuDetail3.getCoins();
                                                } else {
                                                    coins = 0;
                                                }
                                                skuDetail4 = rechargeMethodV2Dialog.f2161h;
                                                if (skuDetail4 != null) {
                                                    bonus = skuDetail4.getBonus();
                                                } else {
                                                    bonus = 0;
                                                }
                                                coins2 = coins + bonus;
                                            }
                                            strH = dv9.h(Marker.ANY_NON_NULL_MARKER, (int) (payPromotionItemY.getDiscount_rate() * coins2));
                                        } else {
                                            skuDetail2 = rechargeMethodV2Dialog.f2161h;
                                            if (skuDetail2 == null) {
                                                skuDetail3 = rechargeMethodV2Dialog.f2161h;
                                                if (skuDetail3 != null) {
                                                    coins = skuDetail3.getCoins();
                                                } else {
                                                    coins = 0;
                                                }
                                                skuDetail4 = rechargeMethodV2Dialog.f2161h;
                                                if (skuDetail4 != null) {
                                                    bonus = skuDetail4.getBonus();
                                                } else {
                                                    bonus = 0;
                                                }
                                                coins2 = coins + bonus;
                                            } else {
                                                skuDetail3 = rechargeMethodV2Dialog.f2161h;
                                                if (skuDetail3 != null) {
                                                    coins = skuDetail3.getCoins();
                                                } else {
                                                    coins = 0;
                                                }
                                                skuDetail4 = rechargeMethodV2Dialog.f2161h;
                                                if (skuDetail4 != null) {
                                                    bonus = skuDetail4.getBonus();
                                                } else {
                                                    bonus = 0;
                                                }
                                                coins2 = coins + bonus;
                                            }
                                            strH = dv9.h(Marker.ANY_NON_NULL_MARKER, (int) (payPromotionItemY.getDiscount_rate() * coins2));
                                        }
                                    }
                                    break;
                                case 273184065:
                                    if (!lowerCase.equals("discount")) {
                                        strH = MBridgeConstans.ENDCARD_URL_TYPE_PL;
                                    } else if (TextUtils.isEmpty(payPromotionItemY.getDiscount_text())) {
                                        strH = MBridgeConstans.ENDCARD_URL_TYPE_PL;
                                    } else {
                                        strH = payPromotionItemY.getDiscount_text();
                                        strH.getClass();
                                    }
                                    break;
                                default:
                                    strH = MBridgeConstans.ENDCARD_URL_TYPE_PL;
                                    break;
                            }
                            if (strH.length() == 0) {
                                co8Var = null;
                            } else {
                                end_time = payPromotionItemY.getEnd_time();
                                if (end_time != null) {
                                    jLongValue = end_time.longValue();
                                } else {
                                    jLongValue = 0;
                                }
                                co8Var = new co8(i3, jLongValue, strH, payPromotionItemY.getCountdown_des());
                            }
                        } else {
                            co8Var = null;
                        }
                        break;
                    case 93921311:
                        if (lowerCase2.equals("bonus")) {
                            i2 = xxa.a.n0() ? R.drawable.icon_bonus_16 : R.drawable.icon_coins_24;
                            i3 = i2;
                            type = payPromotionItemY.getType();
                            if (type == null) {
                                type = "";
                            }
                            lowerCase = type.toLowerCase(locale);
                            lowerCase.getClass();
                            switch (lowerCase.hashCode()) {
                                case -982754077:
                                    if (lowerCase.equals("points")) {
                                    }
                                    break;
                                case -387393040:
                                    if (!lowerCase.equals("first_discount")) {
                                        strH = MBridgeConstans.ENDCARD_URL_TYPE_PL;
                                    } else if (TextUtils.isEmpty(payPromotionItemY.getDiscount_text())) {
                                        strH = MBridgeConstans.ENDCARD_URL_TYPE_PL;
                                    } else {
                                        strH = payPromotionItemY.getDiscount_text();
                                        strH.getClass();
                                    }
                                    break;
                                case 93921311:
                                    if (lowerCase.equals("bonus")) {
                                        strH = MBridgeConstans.ENDCARD_URL_TYPE_PL;
                                    } else {
                                        skuDetail = rechargeMethodV2Dialog.f2161h;
                                        if (skuDetail == null) {
                                            skuDetail2 = rechargeMethodV2Dialog.f2161h;
                                            if (skuDetail2 == null) {
                                                skuDetail3 = rechargeMethodV2Dialog.f2161h;
                                                if (skuDetail3 != null) {
                                                    coins = skuDetail3.getCoins();
                                                } else {
                                                    coins = 0;
                                                }
                                                skuDetail4 = rechargeMethodV2Dialog.f2161h;
                                                if (skuDetail4 != null) {
                                                    bonus = skuDetail4.getBonus();
                                                } else {
                                                    bonus = 0;
                                                }
                                                coins2 = coins + bonus;
                                            } else {
                                                skuDetail3 = rechargeMethodV2Dialog.f2161h;
                                                if (skuDetail3 != null) {
                                                    coins = skuDetail3.getCoins();
                                                } else {
                                                    coins = 0;
                                                }
                                                skuDetail4 = rechargeMethodV2Dialog.f2161h;
                                                if (skuDetail4 != null) {
                                                    bonus = skuDetail4.getBonus();
                                                } else {
                                                    bonus = 0;
                                                }
                                                coins2 = coins + bonus;
                                            }
                                            strH = dv9.h(Marker.ANY_NON_NULL_MARKER, (int) (payPromotionItemY.getDiscount_rate() * coins2));
                                        } else {
                                            skuDetail2 = rechargeMethodV2Dialog.f2161h;
                                            if (skuDetail2 == null) {
                                                skuDetail3 = rechargeMethodV2Dialog.f2161h;
                                                if (skuDetail3 != null) {
                                                    coins = skuDetail3.getCoins();
                                                } else {
                                                    coins = 0;
                                                }
                                                skuDetail4 = rechargeMethodV2Dialog.f2161h;
                                                if (skuDetail4 != null) {
                                                    bonus = skuDetail4.getBonus();
                                                } else {
                                                    bonus = 0;
                                                }
                                                coins2 = coins + bonus;
                                            } else {
                                                skuDetail3 = rechargeMethodV2Dialog.f2161h;
                                                if (skuDetail3 != null) {
                                                    coins = skuDetail3.getCoins();
                                                } else {
                                                    coins = 0;
                                                }
                                                skuDetail4 = rechargeMethodV2Dialog.f2161h;
                                                if (skuDetail4 != null) {
                                                    bonus = skuDetail4.getBonus();
                                                } else {
                                                    bonus = 0;
                                                }
                                                coins2 = coins + bonus;
                                            }
                                            strH = dv9.h(Marker.ANY_NON_NULL_MARKER, (int) (payPromotionItemY.getDiscount_rate() * coins2));
                                        }
                                    }
                                    break;
                                case 273184065:
                                    if (!lowerCase.equals("discount")) {
                                        strH = MBridgeConstans.ENDCARD_URL_TYPE_PL;
                                    } else if (TextUtils.isEmpty(payPromotionItemY.getDiscount_text())) {
                                        strH = MBridgeConstans.ENDCARD_URL_TYPE_PL;
                                    } else {
                                        strH = payPromotionItemY.getDiscount_text();
                                        strH.getClass();
                                    }
                                    break;
                                default:
                                    strH = MBridgeConstans.ENDCARD_URL_TYPE_PL;
                                    break;
                            }
                            if (strH.length() == 0) {
                                co8Var = null;
                            } else {
                                end_time = payPromotionItemY.getEnd_time();
                                if (end_time != null) {
                                    jLongValue = end_time.longValue();
                                } else {
                                    jLongValue = 0;
                                }
                                co8Var = new co8(i3, jLongValue, strH, payPromotionItemY.getCountdown_des());
                            }
                        } else {
                            co8Var = null;
                        }
                        break;
                    case 273184065:
                        if (lowerCase2.equals("discount")) {
                            i2 = R.drawable.icon_discount_off;
                            i3 = i2;
                            type = payPromotionItemY.getType();
                            if (type == null) {
                                type = "";
                            }
                            lowerCase = type.toLowerCase(locale);
                            lowerCase.getClass();
                            switch (lowerCase.hashCode()) {
                                case -982754077:
                                    if (lowerCase.equals("points")) {
                                    }
                                    break;
                                case -387393040:
                                    if (!lowerCase.equals("first_discount")) {
                                        strH = MBridgeConstans.ENDCARD_URL_TYPE_PL;
                                    } else if (TextUtils.isEmpty(payPromotionItemY.getDiscount_text())) {
                                        strH = MBridgeConstans.ENDCARD_URL_TYPE_PL;
                                    } else {
                                        strH = payPromotionItemY.getDiscount_text();
                                        strH.getClass();
                                    }
                                    break;
                                case 93921311:
                                    if (lowerCase.equals("bonus")) {
                                        strH = MBridgeConstans.ENDCARD_URL_TYPE_PL;
                                    } else {
                                        skuDetail = rechargeMethodV2Dialog.f2161h;
                                        if (skuDetail == null) {
                                            skuDetail2 = rechargeMethodV2Dialog.f2161h;
                                            if (skuDetail2 == null) {
                                                skuDetail3 = rechargeMethodV2Dialog.f2161h;
                                                if (skuDetail3 != null) {
                                                    coins = skuDetail3.getCoins();
                                                } else {
                                                    coins = 0;
                                                }
                                                skuDetail4 = rechargeMethodV2Dialog.f2161h;
                                                if (skuDetail4 != null) {
                                                    bonus = skuDetail4.getBonus();
                                                } else {
                                                    bonus = 0;
                                                }
                                                coins2 = coins + bonus;
                                            } else {
                                                skuDetail3 = rechargeMethodV2Dialog.f2161h;
                                                if (skuDetail3 != null) {
                                                    coins = skuDetail3.getCoins();
                                                } else {
                                                    coins = 0;
                                                }
                                                skuDetail4 = rechargeMethodV2Dialog.f2161h;
                                                if (skuDetail4 != null) {
                                                    bonus = skuDetail4.getBonus();
                                                } else {
                                                    bonus = 0;
                                                }
                                                coins2 = coins + bonus;
                                            }
                                            strH = dv9.h(Marker.ANY_NON_NULL_MARKER, (int) (payPromotionItemY.getDiscount_rate() * coins2));
                                        } else {
                                            skuDetail2 = rechargeMethodV2Dialog.f2161h;
                                            if (skuDetail2 == null) {
                                                skuDetail3 = rechargeMethodV2Dialog.f2161h;
                                                if (skuDetail3 != null) {
                                                    coins = skuDetail3.getCoins();
                                                } else {
                                                    coins = 0;
                                                }
                                                skuDetail4 = rechargeMethodV2Dialog.f2161h;
                                                if (skuDetail4 != null) {
                                                    bonus = skuDetail4.getBonus();
                                                } else {
                                                    bonus = 0;
                                                }
                                                coins2 = coins + bonus;
                                            } else {
                                                skuDetail3 = rechargeMethodV2Dialog.f2161h;
                                                if (skuDetail3 != null) {
                                                    coins = skuDetail3.getCoins();
                                                } else {
                                                    coins = 0;
                                                }
                                                skuDetail4 = rechargeMethodV2Dialog.f2161h;
                                                if (skuDetail4 != null) {
                                                    bonus = skuDetail4.getBonus();
                                                } else {
                                                    bonus = 0;
                                                }
                                                coins2 = coins + bonus;
                                            }
                                            strH = dv9.h(Marker.ANY_NON_NULL_MARKER, (int) (payPromotionItemY.getDiscount_rate() * coins2));
                                        }
                                    }
                                    break;
                                case 273184065:
                                    if (!lowerCase.equals("discount")) {
                                        strH = MBridgeConstans.ENDCARD_URL_TYPE_PL;
                                    } else if (TextUtils.isEmpty(payPromotionItemY.getDiscount_text())) {
                                        strH = MBridgeConstans.ENDCARD_URL_TYPE_PL;
                                    } else {
                                        strH = payPromotionItemY.getDiscount_text();
                                        strH.getClass();
                                    }
                                    break;
                                default:
                                    strH = MBridgeConstans.ENDCARD_URL_TYPE_PL;
                                    break;
                            }
                            if (strH.length() == 0) {
                                co8Var = null;
                            } else {
                                end_time = payPromotionItemY.getEnd_time();
                                if (end_time != null) {
                                    jLongValue = end_time.longValue();
                                } else {
                                    jLongValue = 0;
                                }
                                co8Var = new co8(i3, jLongValue, strH, payPromotionItemY.getCountdown_des());
                            }
                        } else {
                            co8Var = null;
                        }
                        break;
                    default:
                        co8Var = null;
                        break;
                }
            }
            if (co8Var != null) {
                linearLayout.setVisibility(0);
                zl2Var2.s.setImageResource(co8Var.a);
                zl2Var2.w.setText(co8Var.b);
                String strA = RechargeMethodV2Dialog.A(co8Var);
                if (strA == null || strA.length() == 0) {
                    appCompatTextView.setVisibility(8);
                } else {
                    int report_channel = purchaseItem.getReport_channel();
                    Integer numValueOf = report_channel > 0 ? Integer.valueOf(report_channel) : null;
                    int iIntValue2 = numValueOf != null ? numValueOf.intValue() : purchaseItem.getReport_channel();
                    linkedHashMap2.put(Integer.valueOf(iIntValue2), zl2Var2);
                    linkedHashMap.put(Integer.valueOf(iIntValue2), co8Var);
                    appCompatTextView.setVisibility(0);
                    appCompatTextView.setText(strA);
                    RechargeMethodV2Dialog.E(appCompatTextView, strA);
                    if (rechargeMethodV2Dialog.t == null && rechargeMethodV2Dialog.isAdded() && !linkedHashMap.isEmpty()) {
                        k17 k17Var = new k17(rechargeMethodV2Dialog, 6);
                        ab6 ab6Var = ct1.a;
                        if (ab6Var.B().containsKey(1000)) {
                            bt1Var = (bt1) js1.g(1000, ab6Var.B());
                        } else {
                            bt1Var = new bt1(1000);
                            ab6Var.B().put(1000, bt1Var);
                        }
                        ds5 viewLifecycleOwner = rechargeMethodV2Dialog.getViewLifecycleOwner();
                        viewLifecycleOwner.getClass();
                        bt1Var.b(viewLifecycleOwner, 0L, k17Var);
                        rechargeMethodV2Dialog.t = k17Var;
                    }
                }
            }
        }
        goa.n(new pe(holder, rechargeMethodV2Dialog, this, purchaseItem, 18), constraintLayout2);
    }
}
