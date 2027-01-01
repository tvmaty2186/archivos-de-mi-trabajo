package defpackage;

import android.graphics.drawable.Drawable;
import android.widget.ImageView;
import com.airbnb.lottie.LottieAnimationView;
import com.bumptech.glide.a;
import com.newleaf.app.android.victor.bean.VipSkuDetail;
import com.newleaf.app.android.victor.util.g;
import com.newleaf.app.android.victor.view.ObliqueLineTextView;
import com.newleaf.app.android.victor.view.roundview.RoundConstraintLayout;
import jp.wasabeef.glide.transformations.CropTransformation;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class rn7 {
    /* JADX WARN: Code duplicated, block: B:20:0x0071  */
    /* JADX WARN: Code duplicated, block: B:22:0x0089  */
    /* JADX WARN: Code duplicated, block: B:25:0x009d  */
    /* JADX WARN: Code duplicated, block: B:27:0x00af  */
    /* JADX WARN: Code duplicated, block: B:29:0x00c2  */
    /* JADX WARN: Code duplicated, block: B:30:0x00d4  */
    /* JADX WARN: Code duplicated, block: B:31:0x00e5  */
    /* JADX WARN: Code duplicated, block: B:34:0x00fe  */
    /* JADX WARN: Code duplicated, block: B:36:0x010b  */
    /* JADX WARN: Code duplicated, block: B:38:0x010f  */
    /* JADX WARN: Code duplicated, block: B:40:0x0113  */
    /* JADX WARN: Code duplicated, block: B:42:0x0117  */
    public static final void a(nn7 nn7Var, VipSkuDetail vipSkuDetail) {
        int iOptInt;
        int gestureTimes;
        g58 g58Var;
        String strF;
        String strD0;
        g58 g58Var2;
        int iIntValue;
        g58 g58Var3;
        JSONObject jSONObject;
        String strOptString;
        int iOptInt2;
        if (nn7Var.e) {
            return;
        }
        int gestureTotal = vipSkuDetail.getGestureTotal();
        g gVar = g.a;
        g58 g58Var4 = g.b;
        if (g58Var4 == null) {
            Intrinsics.h("preferences");
            throw null;
        }
        if (gestureTotal > g58Var4.b(0, "vip_click_guide_show_total").intValue()) {
            int gestureDaily = vipSkuDetail.getGestureDaily();
            g58 g58Var5 = g.b;
            if (g58Var5 == null) {
                Intrinsics.h("preferences");
                throw null;
            }
            String strF2 = g58Var5.f("vip_click_guide_show_time_daily", "");
            if (strF2.length() > 0) {
                JSONObject jSONObject2 = new JSONObject(strF2);
                String strOptString2 = jSONObject2.optString("time");
                iOptInt = jSONObject2.optInt("count");
                if (Intrinsics.b(strOptString2, mq5.d0(System.currentTimeMillis()))) {
                    js1.q(iOptInt, "getClickGideShowTimeDaily count=", "PaywallVipUIHelper");
                } else {
                    rv.S("PaywallVipUIHelper", "getClickGideShowTimeDaily 本地文件有数据 json=".concat(strF2));
                }
                if (gestureDaily > iOptInt) {
                    nn7Var.e = true;
                    kg5 kg5Var = (kg5) nn7Var.getDataBinding();
                    LottieAnimationView lottieAnimationView = kg5Var.D;
                    lottieAnimationView.getClass();
                    lottieAnimationView.setVisibility(0);
                    gestureTimes = vipSkuDetail.getGestureTimes() - 1;
                    if (gestureTimes < 0) {
                        gestureTimes = 0;
                    }
                    lottieAnimationView.setRepeatCount(gestureTimes);
                    lottieAnimationView.i();
                    lottieAnimationView.c(new qf1(kg5Var, 4));
                    g58Var = g.b;
                    if (g58Var != null) {
                        Intrinsics.h("preferences");
                        throw null;
                    }
                    strF = g58Var.f("vip_click_guide_show_time_daily", "");
                    strD0 = mq5.d0(System.currentTimeMillis());
                    if (strF.length() > 0) {
                        jSONObject = new JSONObject(strF);
                        strOptString = jSONObject.optString("time");
                        iOptInt2 = jSONObject.optInt("count");
                        if (Intrinsics.b(strD0, strOptString)) {
                            jSONObject.put("time", strOptString);
                            jSONObject.put("count", iOptInt2 + 1);
                            String string = jSONObject.toString();
                            string.getClass();
                            g.x0(string);
                        } else {
                            jSONObject.put("time", strD0);
                            jSONObject.put("count", 1);
                            String string2 = jSONObject.toString();
                            string2.getClass();
                            g.x0(string2);
                        }
                    } else {
                        JSONObject jSONObject3 = new JSONObject();
                        jSONObject3.put("time", strD0);
                        jSONObject3.put("count", 1);
                        String string3 = jSONObject3.toString();
                        string3.getClass();
                        g.x0(string3);
                    }
                    g58Var2 = g.b;
                    if (g58Var2 != null) {
                        Intrinsics.h("preferences");
                        throw null;
                    }
                    iIntValue = g58Var2.b(0, "vip_click_guide_show_total").intValue() + 1;
                    g58Var3 = g.b;
                    if (g58Var3 != null) {
                        g58Var3.h(iIntValue, "vip_click_guide_show_total");
                        return;
                    } else {
                        Intrinsics.h("preferences");
                        throw null;
                    }
                }
            } else {
                rv.S("PaywallVipUIHelper", "getClickGideShowTimeDaily 当天没有显示过强引导");
            }
            iOptInt = 0;
            if (gestureDaily > iOptInt) {
                nn7Var.e = true;
                kg5 kg5Var2 = (kg5) nn7Var.getDataBinding();
                LottieAnimationView lottieAnimationView2 = kg5Var2.D;
                lottieAnimationView2.getClass();
                lottieAnimationView2.setVisibility(0);
                gestureTimes = vipSkuDetail.getGestureTimes() - 1;
                if (gestureTimes < 0) {
                    gestureTimes = 0;
                }
                lottieAnimationView2.setRepeatCount(gestureTimes);
                lottieAnimationView2.i();
                lottieAnimationView2.c(new qf1(kg5Var2, 4));
                g58Var = g.b;
                if (g58Var != null) {
                    Intrinsics.h("preferences");
                    throw null;
                }
                strF = g58Var.f("vip_click_guide_show_time_daily", "");
                strD0 = mq5.d0(System.currentTimeMillis());
                if (strF.length() > 0) {
                    jSONObject = new JSONObject(strF);
                    strOptString = jSONObject.optString("time");
                    iOptInt2 = jSONObject.optInt("count");
                    if (Intrinsics.b(strD0, strOptString)) {
                        jSONObject.put("time", strOptString);
                        jSONObject.put("count", iOptInt2 + 1);
                        String string4 = jSONObject.toString();
                        string4.getClass();
                        g.x0(string4);
                    } else {
                        jSONObject.put("time", strD0);
                        jSONObject.put("count", 1);
                        String string5 = jSONObject.toString();
                        string5.getClass();
                        g.x0(string5);
                    }
                } else {
                    JSONObject jSONObject4 = new JSONObject();
                    jSONObject4.put("time", strD0);
                    jSONObject4.put("count", 1);
                    String string6 = jSONObject4.toString();
                    string6.getClass();
                    g.x0(string6);
                }
                g58Var2 = g.b;
                if (g58Var2 != null) {
                    Intrinsics.h("preferences");
                    throw null;
                }
                iIntValue = g58Var2.b(0, "vip_click_guide_show_total").intValue() + 1;
                g58Var3 = g.b;
                if (g58Var3 != null) {
                    g58Var3.h(iIntValue, "vip_click_guide_show_total");
                    return;
                } else {
                    Intrinsics.h("preferences");
                    throw null;
                }
            }
        }
        ((kg5) nn7Var.getDataBinding()).D.d();
        LottieAnimationView lottieAnimationView3 = ((kg5) nn7Var.getDataBinding()).D;
        lottieAnimationView3.getClass();
        lottieAnimationView3.setVisibility(8);
    }

    public static final void b(kg5 kg5Var, sq4 sq4Var) {
        RoundConstraintLayout roundConstraintLayout = kg5Var.r;
        ObliqueLineTextView obliqueLineTextView = kg5Var.z;
        roundConstraintLayout.setBackground(sq4Var.B());
        ImageView imageView = kg5Var.s;
        imageView.getClass();
        if (!imageView.isLaidOut() || imageView.isLayoutRequested()) {
            imageView.addOnLayoutChangeListener(new qn7(kg5Var, sq4Var, 0));
        } else {
            int measuredWidth = imageView.getMeasuredWidth();
            int measuredHeight = imageView.getMeasuredHeight();
            Drawable drawableI = sq4Var.i();
            int intrinsicWidth = drawableI.getIntrinsicWidth();
            ((wu8) a.e(imageView).n(drawableI).B(new CropTransformation(intrinsicWidth, (measuredHeight * intrinsicWidth) / measuredWidth, CropTransformation.CropType.TOP))).M(imageView);
        }
        kg5Var.y.setTextColor(sq4Var.k());
        kg5Var.A.setTextColor(sq4Var.k());
        obliqueLineTextView.setTextColor(sq4Var.r());
        obliqueLineTextView.setLineColor(sq4Var.r());
        kg5Var.w.setTextColor(sq4Var.r());
    }
}
