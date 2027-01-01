package com.newleaf.app.android.victor.dialog.web;

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.Configuration;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.os.Looper;
import android.util.DisplayMetrics;
import android.view.Display;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.FrameLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.w;
import androidx.lifecycle.b;
import com.alibaba.sdk.android.oss.common.RequestParameters;
import com.jeremyliao.liveeventbus.LiveEventBus;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.ad.PurchaseFailReportInfo;
import com.newleaf.app.android.victor.base.mvvm.BaseVMDialogFragment;
import com.newleaf.app.android.victor.bean.CancelRetainPopupConfig;
import com.newleaf.app.android.victor.bean.ReportBean;
import com.newleaf.app.android.victor.bean.UserInfo;
import com.newleaf.app.android.victor.bean.VipDialogBean;
import com.newleaf.app.android.victor.bean.VipLimitTimePopupConfig;
import com.newleaf.app.android.victor.bean.VipSkuDetail;
import com.newleaf.app.android.victor.config.CommonWebViewConfigKt;
import com.newleaf.app.android.victor.hall.TabType;
import com.newleaf.app.android.victor.hall.bean.VipLimitTimeDiscountInfo;
import com.newleaf.app.android.victor.manager.VipLimitTimeDiscountManager$DialogShowScene;
import com.newleaf.app.android.victor.manager.p;
import com.newleaf.app.android.victor.marketing.BundleDialogArgs;
import com.newleaf.app.android.victor.marketing.a;
import com.newleaf.app.android.victor.paylib.webpay.WebPayConfig;
import com.newleaf.app.android.victor.profile.store.EnterStoreBookData;
import com.newleaf.app.android.victor.webReward.fragment.WebFragment2;
import com.vungle.ads.internal.protos.Sdk;
import defpackage.ai;
import defpackage.ds5;
import defpackage.goa;
import defpackage.igb;
import defpackage.ji1;
import defpackage.k17;
import defpackage.ki1;
import defpackage.lt8;
import defpackage.na4;
import defpackage.nc8;
import defpackage.oc2;
import defpackage.os6;
import defpackage.qk2;
import defpackage.qn4;
import defpackage.rea;
import defpackage.s2b;
import defpackage.sc8;
import defpackage.u8b;
import defpackage.v10;
import defpackage.x57;
import defpackage.xmb;
import defpackage.xw5;
import defpackage.xxa;
import defpackage.y0a;
import defpackage.yt9;
import defpackage.yz0;
import java.io.Serializable;
import java.math.BigDecimal;
import java.util.HashMap;
import java.util.LinkedHashMap;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.d;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u00012\u00020\u00042\u00020\u00052\u00020\u00062\u00020\u0007B\u0007¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lcom/newleaf/app/android/victor/dialog/web/WebCustomDialog;", "Lcom/newleaf/app/android/victor/base/mvvm/BaseVMDialogFragment;", "Ly0a;", "Lx57;", "", "Lnc8;", "Lqk2;", "Lqn4;", "<init>", "()V", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class WebCustomDialog extends BaseVMDialogFragment<y0a, x57> implements nc8, qk2, qn4 {
    public BundleDialogArgs A;
    public boolean B;
    public xw5 g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f1988h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f1989i;
    public VipDialogBean j;
    public VipLimitTimeDiscountInfo k;
    public ReportBean l;
    public EnterStoreBookData m;
    public long n;
    public long o;
    public int q;
    public boolean s;
    public boolean t;
    public VipLimitTimeDiscountManager$DialogShowScene u;
    public WebFragment2 v;
    public Function2 w;
    public Function2 x;
    public Function0 y;
    public yt9 z;
    public String p = "";
    public boolean r = true;
    public final ai C = new ai(this, Looper.getMainLooper(), 15);

    /* JADX WARN: Code duplicated, block: B:56:0x0178  */
    /* JADX WARN: Code duplicated, block: B:8:0x001b  */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x0099, code lost:
    
        if (r1 == r2) goto L58;
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x01ae, code lost:
    
        if (defpackage.lb0.d0(r1, r4, r5, r6, r7, r8) == r2) goto L58;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object F(final com.newleaf.app.android.victor.dialog.web.WebCustomDialog r38, kotlin.coroutines.jvm.internal.ContinuationImpl r39) {
        /*
            Method dump skipped, instruction units count: 442
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.newleaf.app.android.victor.dialog.web.WebCustomDialog.F(com.newleaf.app.android.victor.dialog.web.WebCustomDialog, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMDialogFragment
    public final void C() {
        LiveEventBus.get(CommonWebViewConfigKt.WEBVIEW_PAGE_LOAD_STATUS).observe(this, new k17(this, 16));
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMDialogFragment
    public final void D(w wVar) {
        wVar.getClass();
        super.D(wVar);
        this.s = false;
        this.t = false;
        VipDialogBean vipDialogBean = this.j;
        if (vipDialogBean == null || vipDialogBean.getJump_type() != 3) {
            return;
        }
        lt8.a.j1("appEntry_show", "sub_retention_popup", null);
    }

    /* JADX WARN: Code duplicated, block: B:121:0x015c  */
    /* JADX WARN: Code duplicated, block: B:130:0x0174  */
    /* JADX WARN: Code duplicated, block: B:160:0x01cc  */
    /* JADX WARN: Code duplicated, block: B:163:0x01d7  */
    /* JADX WARN: Code duplicated, block: B:166:0x01dc  */
    /* JADX WARN: Code duplicated, block: B:172:0x01ec  */
    /* JADX WARN: Code duplicated, block: B:175:0x01f2  */
    /* JADX WARN: Code duplicated, block: B:177:0x01f8  */
    /* JADX WARN: Code duplicated, block: B:180:0x01ff  */
    /* JADX WARN: Code duplicated, block: B:181:0x020a  */
    /* JADX WARN: Code duplicated, block: B:184:0x0211  */
    /* JADX WARN: Code duplicated, block: B:186:0x0223  */
    /* JADX WARN: Code duplicated, block: B:188:0x0229  */
    /* JADX WARN: Code duplicated, block: B:191:0x0235  */
    /* JADX WARN: Code duplicated, block: B:192:0x023a  */
    /* JADX WARN: Code duplicated, block: B:195:0x023f  */
    /* JADX WARN: Code duplicated, block: B:198:0x0244  */
    /* JADX WARN: Code duplicated, block: B:200:0x024a  */
    /* JADX WARN: Code duplicated, block: B:96:0x00ff A[PHI: r21
      0x00ff: PHI (r21v8 double) = (r21v6 double), (r21v6 double), (r21v6 double), (r21v9 double), (r21v9 double), (r21v9 double) binds: [B:90:0x00ec, B:92:0x00f2, B:94:0x00f8, B:101:0x010a, B:103:0x0110, B:105:0x0116] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:99:0x0106  */
    public final void H(String str) {
        String str2;
        int i2;
        double d;
        int i3;
        VipDialogBean vipDialogBean;
        Integer numValueOf;
        VipDialogBean vipDialogBean2;
        String str3;
        int i4;
        String str4;
        int iIntValue;
        ReportBean reportBean;
        int iIntValue2;
        VipDialogBean vipDialogBean3;
        String promotion_id;
        VipDialogBean vipDialogBean4;
        String h5_url;
        FragmentActivity activity;
        int iE;
        Integer num;
        String str5;
        String str6;
        UserInfo userInfoB;
        int popupBundleSwitch;
        VipDialogBean vipDialogBean5;
        String pop_id;
        VipSkuDetail product;
        Integer payMode;
        VipDialogBean vipDialogBean6;
        VipSkuDetail product2;
        String price;
        VipSkuDetail product3;
        String product_id;
        VipSkuDetail product4;
        String promotion_price;
        VipSkuDetail product5;
        String promotion_price2;
        double d2;
        VipSkuDetail product6;
        VipSkuDetail product7;
        int iIntValue3;
        VipDialogBean vipDialogBean7;
        VipSkuDetail product8;
        String price2;
        VipSkuDetail product9;
        String product_id2;
        VipSkuDetail product10;
        Integer chapterOrderId;
        String chapterId;
        String bookId;
        ReportBean reportBean2 = this.l;
        String sceneName = reportBean2 != null ? reportBean2.getSceneName() : null;
        ReportBean reportBean3 = this.l;
        String pageName = reportBean3 != null ? reportBean3.getPageName() : null;
        try {
            str2 = this.q == 1 ? "vip_retain" : "vip_discount";
        } catch (Exception e) {
            e.printStackTrace();
            str2 = "-1";
        }
        String str7 = str2;
        ReportBean reportBean4 = this.l;
        String popPosition = reportBean4 != null ? reportBean4.getPopPosition() : null;
        ReportBean reportBean5 = this.l;
        String str8 = (reportBean5 == null || (bookId = reportBean5.getBookId()) == null) ? "" : bookId;
        ReportBean reportBean6 = this.l;
        String str9 = (reportBean6 == null || (chapterId = reportBean6.getChapterId()) == null) ? "" : chapterId;
        ReportBean reportBean7 = this.l;
        int iIntValue4 = (reportBean7 == null || (chapterOrderId = reportBean7.getChapterOrderId()) == null) ? -1 : chapterOrderId.intValue();
        VipDialogBean vipDialogBean8 = this.j;
        String strValueOf = String.valueOf((vipDialogBean8 == null || (product10 = vipDialogBean8.getProduct()) == null) ? null : Integer.valueOf(product10.getGid()));
        VipDialogBean vipDialogBean9 = this.j;
        String str10 = (vipDialogBean9 == null || (product9 = vipDialogBean9.getProduct()) == null || (product_id2 = product9.getProduct_id()) == null) ? "" : product_id2;
        double d3 = 0.0d;
        try {
            VipDialogBean vipDialogBean10 = this.j;
            if (vipDialogBean10 != null) {
                try {
                    VipSkuDetail product11 = vipDialogBean10.getProduct();
                    if (product11 == null || (promotion_price = product11.getPromotion_price()) == null || promotion_price.length() <= 0) {
                        d = 100.0d;
                    } else {
                        VipDialogBean vipDialogBean11 = this.j;
                        d = 100.0d;
                        try {
                            if (!d.q((vipDialogBean11 == null || (product7 = vipDialogBean11.getProduct()) == null) ? null : product7.getPromotion_price(), MBridgeConstans.ENDCARD_URL_TYPE_PL, false)) {
                                VipDialogBean vipDialogBean12 = this.j;
                                if (!d.q((vipDialogBean12 == null || (product6 = vipDialogBean12.getProduct()) == null) ? null : product6.getPromotion_price(), "null", false)) {
                                    VipDialogBean vipDialogBean13 = this.j;
                                    if (vipDialogBean13 == null || (product5 = vipDialogBean13.getProduct()) == null || (promotion_price2 = product5.getPromotion_price()) == null) {
                                        d2 = 0.0d;
                                    } else {
                                        d2 = Double.parseDouble(promotion_price2);
                                    }
                                }
                            }
                        } catch (Exception e2) {
                            e = e2;
                            i2 = iIntValue4;
                            e.printStackTrace();
                            i3 = -1;
                            vipDialogBean = this.j;
                            if (vipDialogBean != null) {
                                numValueOf = null;
                            } else {
                                numValueOf = null;
                            }
                            String strValueOf2 = String.valueOf(numValueOf);
                            vipDialogBean2 = this.j;
                            if (vipDialogBean2 != null) {
                                str3 = "";
                            } else {
                                str3 = "";
                            }
                            vipDialogBean6 = this.j;
                            if (vipDialogBean6 != null) {
                                d3 = Double.parseDouble(price);
                            }
                            i4 = i2;
                            iIntValue = new BigDecimal(String.valueOf(d3)).multiply(new BigDecimal(100)).setScale(0, 1).intValue();
                            str4 = sceneName;
                            reportBean = this.l;
                            if (reportBean != null) {
                                iIntValue2 = -1;
                            } else {
                                iIntValue2 = -1;
                            }
                            vipDialogBean3 = this.j;
                            if (vipDialogBean3 != null) {
                                promotion_id = "";
                            } else {
                                promotion_id = "";
                            }
                            int i5 = iIntValue2;
                            vipDialogBean4 = this.j;
                            if (vipDialogBean4 != null) {
                                h5_url = "";
                            } else {
                                h5_url = "";
                            }
                            activity = getActivity();
                            if (activity != null) {
                                iE = u8b.e(activity);
                            } else {
                                iE = 1;
                            }
                            num = a.d;
                            if (num != null) {
                                str6 = "";
                                str5 = promotion_id;
                                if (Intrinsics.b(a.c, xxa.a.A())) {
                                    popupBundleSwitch = num.intValue();
                                }
                                int i6 = popupBundleSwitch != 1 ? 0 : 1;
                                vipDialogBean5 = this.j;
                                if (vipDialogBean5 != null) {
                                    pop_id = str6;
                                } else {
                                    pop_id = str6;
                                }
                                String str11 = pop_id;
                                LinkedHashMap linkedHashMapN = v10.n("_scene_name", str4, "_page_name", pageName);
                                linkedHashMapN.put("_action", str);
                                linkedHashMapN.put("popup_type", str7);
                                linkedHashMapN.put(RequestParameters.POSITION, popPosition);
                                linkedHashMapN.put("_story_id", str8);
                                yz0.t(linkedHashMapN, "_chap_id", str9, i4, "_chap_order_id");
                                linkedHashMapN.put("_app_sku", strValueOf);
                                yz0.t(linkedHashMapN, "_channel_sku", str10, i3, "_order_amount");
                                linkedHashMapN.put("_app_sku_original", strValueOf2);
                                yz0.t(linkedHashMapN, "_channel_sku_original", str3, iIntValue, "_order_amount_original");
                                linkedHashMapN.put("pay_mode", Integer.valueOf(i5));
                                linkedHashMapN.put("h5_url", h5_url);
                                yz0.t(linkedHashMapN, "discount_config_id", str5, iE, "screen_play_type");
                                linkedHashMapN.put("is_new_pay_popup", Integer.valueOf(i6));
                                linkedHashMapN.put("pay_popup_id", str11);
                                lt8.a.I("m_custom_event", "pay_popup", linkedHashMapN);
                            }
                            str5 = promotion_id;
                            str6 = "";
                            userInfoB = xxa.a.B();
                            if (userInfoB != null) {
                                popupBundleSwitch = userInfoB.getPopupBundleSwitch();
                            } else {
                                popupBundleSwitch = 0;
                            }
                            if (popupBundleSwitch != 1) {
                            }
                            vipDialogBean5 = this.j;
                            if (vipDialogBean5 != null) {
                                pop_id = str6;
                            } else {
                                pop_id = str6;
                            }
                            String str12 = pop_id;
                            LinkedHashMap linkedHashMapN2 = v10.n("_scene_name", str4, "_page_name", pageName);
                            linkedHashMapN2.put("_action", str);
                            linkedHashMapN2.put("popup_type", str7);
                            linkedHashMapN2.put(RequestParameters.POSITION, popPosition);
                            linkedHashMapN2.put("_story_id", str8);
                            yz0.t(linkedHashMapN2, "_chap_id", str9, i4, "_chap_order_id");
                            linkedHashMapN2.put("_app_sku", strValueOf);
                            yz0.t(linkedHashMapN2, "_channel_sku", str10, i3, "_order_amount");
                            linkedHashMapN2.put("_app_sku_original", strValueOf2);
                            yz0.t(linkedHashMapN2, "_channel_sku_original", str3, iIntValue, "_order_amount_original");
                            linkedHashMapN2.put("pay_mode", Integer.valueOf(i5));
                            linkedHashMapN2.put("h5_url", h5_url);
                            yz0.t(linkedHashMapN2, "discount_config_id", str5, iE, "screen_play_type");
                            linkedHashMapN2.put("is_new_pay_popup", Integer.valueOf(i6));
                            linkedHashMapN2.put("pay_popup_id", str12);
                            lt8.a.I("m_custom_event", "pay_popup", linkedHashMapN2);
                        }
                    }
                    vipDialogBean7 = this.j;
                    if (vipDialogBean7 != null || (product8 = vipDialogBean7.getProduct()) == null || (price2 = product8.getPrice()) == null) {
                        d2 = 0.0d;
                    } else {
                        d2 = Double.parseDouble(price2);
                    }
                } catch (Exception e3) {
                    e = e3;
                    d = 100.0d;
                }
            } else {
                d = 100.0d;
                vipDialogBean7 = this.j;
                if (vipDialogBean7 != null) {
                    d2 = 0.0d;
                } else {
                    d2 = 0.0d;
                }
            }
            try {
                iIntValue3 = new BigDecimal(String.valueOf(d2)).multiply(new BigDecimal(100)).setScale(0, 1).intValue();
                i2 = iIntValue4;
            } catch (Exception e4) {
                i2 = iIntValue4;
                int i7 = (int) (d2 * d);
                try {
                    e4.printStackTrace();
                    iIntValue3 = i7;
                } catch (Exception e5) {
                    e = e5;
                    e.printStackTrace();
                    i3 = -1;
                }
            }
            i3 = iIntValue3;
        } catch (Exception e6) {
            e = e6;
            i2 = iIntValue4;
            d = 100.0d;
        }
        vipDialogBean = this.j;
        if (vipDialogBean != null || (product4 = vipDialogBean.getProduct()) == null) {
            numValueOf = null;
        } else {
            numValueOf = Integer.valueOf(product4.getGid());
        }
        String strValueOf3 = String.valueOf(numValueOf);
        vipDialogBean2 = this.j;
        if (vipDialogBean2 != null || (product3 = vipDialogBean2.getProduct()) == null || (product_id = product3.getProduct_id()) == null) {
            str3 = "";
        } else {
            str3 = product_id;
        }
        try {
            vipDialogBean6 = this.j;
            if (vipDialogBean6 != null && (product2 = vipDialogBean6.getProduct()) != null && (price = product2.getPrice()) != null) {
                d3 = Double.parseDouble(price);
            }
            try {
                i4 = i2;
                try {
                    try {
                        iIntValue = new BigDecimal(String.valueOf(d3)).multiply(new BigDecimal(100)).setScale(0, 1).intValue();
                        str4 = sceneName;
                    } catch (Exception e7) {
                        e = e7;
                        str4 = sceneName;
                        int i8 = (int) (d3 * d);
                        try {
                            e.printStackTrace();
                            iIntValue = i8;
                        } catch (Exception e8) {
                            e = e8;
                            e.printStackTrace();
                            iIntValue = -1;
                        }
                    }
                } catch (Exception e9) {
                    e = e9;
                    str4 = sceneName;
                    int i9 = (int) (d3 * d);
                    e.printStackTrace();
                    iIntValue = i9;
                    reportBean = this.l;
                    if (reportBean != null) {
                        iIntValue2 = -1;
                    } else {
                        iIntValue2 = -1;
                    }
                    vipDialogBean3 = this.j;
                    if (vipDialogBean3 != null) {
                        promotion_id = "";
                    } else {
                        promotion_id = "";
                    }
                    int i10 = iIntValue2;
                    vipDialogBean4 = this.j;
                    if (vipDialogBean4 != null) {
                        h5_url = "";
                    } else {
                        h5_url = "";
                    }
                    activity = getActivity();
                    if (activity != null) {
                        iE = u8b.e(activity);
                    } else {
                        iE = 1;
                    }
                    num = a.d;
                    if (num != null) {
                        str6 = "";
                        str5 = promotion_id;
                        if (Intrinsics.b(a.c, xxa.a.A())) {
                            popupBundleSwitch = num.intValue();
                        }
                        if (popupBundleSwitch != 1) {
                        }
                        vipDialogBean5 = this.j;
                        if (vipDialogBean5 != null) {
                            pop_id = str6;
                        } else {
                            pop_id = str6;
                        }
                        String str13 = pop_id;
                        LinkedHashMap linkedHashMapN3 = v10.n("_scene_name", str4, "_page_name", pageName);
                        linkedHashMapN3.put("_action", str);
                        linkedHashMapN3.put("popup_type", str7);
                        linkedHashMapN3.put(RequestParameters.POSITION, popPosition);
                        linkedHashMapN3.put("_story_id", str8);
                        yz0.t(linkedHashMapN3, "_chap_id", str9, i4, "_chap_order_id");
                        linkedHashMapN3.put("_app_sku", strValueOf);
                        yz0.t(linkedHashMapN3, "_channel_sku", str10, i3, "_order_amount");
                        linkedHashMapN3.put("_app_sku_original", strValueOf3);
                        yz0.t(linkedHashMapN3, "_channel_sku_original", str3, iIntValue, "_order_amount_original");
                        linkedHashMapN3.put("pay_mode", Integer.valueOf(i10));
                        linkedHashMapN3.put("h5_url", h5_url);
                        yz0.t(linkedHashMapN3, "discount_config_id", str5, iE, "screen_play_type");
                        linkedHashMapN3.put("is_new_pay_popup", Integer.valueOf(i6));
                        linkedHashMapN3.put("pay_popup_id", str13);
                        lt8.a.I("m_custom_event", "pay_popup", linkedHashMapN3);
                    }
                    str5 = promotion_id;
                    str6 = "";
                    userInfoB = xxa.a.B();
                    if (userInfoB != null) {
                        popupBundleSwitch = userInfoB.getPopupBundleSwitch();
                    } else {
                        popupBundleSwitch = 0;
                    }
                    if (popupBundleSwitch != 1) {
                    }
                    vipDialogBean5 = this.j;
                    if (vipDialogBean5 != null) {
                        pop_id = str6;
                    } else {
                        pop_id = str6;
                    }
                    String str14 = pop_id;
                    LinkedHashMap linkedHashMapN4 = v10.n("_scene_name", str4, "_page_name", pageName);
                    linkedHashMapN4.put("_action", str);
                    linkedHashMapN4.put("popup_type", str7);
                    linkedHashMapN4.put(RequestParameters.POSITION, popPosition);
                    linkedHashMapN4.put("_story_id", str8);
                    yz0.t(linkedHashMapN4, "_chap_id", str9, i4, "_chap_order_id");
                    linkedHashMapN4.put("_app_sku", strValueOf);
                    yz0.t(linkedHashMapN4, "_channel_sku", str10, i3, "_order_amount");
                    linkedHashMapN4.put("_app_sku_original", strValueOf3);
                    yz0.t(linkedHashMapN4, "_channel_sku_original", str3, iIntValue, "_order_amount_original");
                    linkedHashMapN4.put("pay_mode", Integer.valueOf(i10));
                    linkedHashMapN4.put("h5_url", h5_url);
                    yz0.t(linkedHashMapN4, "discount_config_id", str5, iE, "screen_play_type");
                    linkedHashMapN4.put("is_new_pay_popup", Integer.valueOf(i6));
                    linkedHashMapN4.put("pay_popup_id", str14);
                    lt8.a.I("m_custom_event", "pay_popup", linkedHashMapN4);
                }
            } catch (Exception e10) {
                e = e10;
                i4 = i2;
            }
        } catch (Exception e11) {
            e = e11;
            i4 = i2;
            str4 = sceneName;
        }
        reportBean = this.l;
        if (reportBean != null || (payMode = reportBean.getPayMode()) == null) {
            iIntValue2 = -1;
        } else {
            iIntValue2 = payMode.intValue();
        }
        vipDialogBean3 = this.j;
        if (vipDialogBean3 != null || (product = vipDialogBean3.getProduct()) == null || (promotion_id = product.getPromotion_id()) == null) {
            promotion_id = "";
        }
        int i11 = iIntValue2;
        vipDialogBean4 = this.j;
        if (vipDialogBean4 != null || (h5_url = vipDialogBean4.getH5_url()) == null) {
            h5_url = "";
        }
        activity = getActivity();
        if (activity != null) {
            iE = u8b.e(activity);
        } else {
            iE = 1;
        }
        num = a.d;
        if (num != null) {
            str6 = "";
            str5 = promotion_id;
            if (Intrinsics.b(a.c, xxa.a.A())) {
                popupBundleSwitch = num.intValue();
            }
            if (popupBundleSwitch != 1) {
            }
            vipDialogBean5 = this.j;
            if (vipDialogBean5 != null || (pop_id = vipDialogBean5.getPop_id()) == null) {
                pop_id = str6;
            }
            String str15 = pop_id;
            LinkedHashMap linkedHashMapN5 = v10.n("_scene_name", str4, "_page_name", pageName);
            linkedHashMapN5.put("_action", str);
            linkedHashMapN5.put("popup_type", str7);
            linkedHashMapN5.put(RequestParameters.POSITION, popPosition);
            linkedHashMapN5.put("_story_id", str8);
            yz0.t(linkedHashMapN5, "_chap_id", str9, i4, "_chap_order_id");
            linkedHashMapN5.put("_app_sku", strValueOf);
            yz0.t(linkedHashMapN5, "_channel_sku", str10, i3, "_order_amount");
            linkedHashMapN5.put("_app_sku_original", strValueOf3);
            yz0.t(linkedHashMapN5, "_channel_sku_original", str3, iIntValue, "_order_amount_original");
            linkedHashMapN5.put("pay_mode", Integer.valueOf(i11));
            linkedHashMapN5.put("h5_url", h5_url);
            yz0.t(linkedHashMapN5, "discount_config_id", str5, iE, "screen_play_type");
            linkedHashMapN5.put("is_new_pay_popup", Integer.valueOf(i6));
            linkedHashMapN5.put("pay_popup_id", str15);
            lt8.a.I("m_custom_event", "pay_popup", linkedHashMapN5);
        }
        str5 = promotion_id;
        str6 = "";
        userInfoB = xxa.a.B();
        if (userInfoB != null) {
            popupBundleSwitch = userInfoB.getPopupBundleSwitch();
        } else {
            popupBundleSwitch = 0;
        }
        if (popupBundleSwitch != 1) {
        }
        vipDialogBean5 = this.j;
        if (vipDialogBean5 != null) {
            pop_id = str6;
        } else {
            pop_id = str6;
        }
        String str16 = pop_id;
        LinkedHashMap linkedHashMapN6 = v10.n("_scene_name", str4, "_page_name", pageName);
        linkedHashMapN6.put("_action", str);
        linkedHashMapN6.put("popup_type", str7);
        linkedHashMapN6.put(RequestParameters.POSITION, popPosition);
        linkedHashMapN6.put("_story_id", str8);
        yz0.t(linkedHashMapN6, "_chap_id", str9, i4, "_chap_order_id");
        linkedHashMapN6.put("_app_sku", strValueOf);
        yz0.t(linkedHashMapN6, "_channel_sku", str10, i3, "_order_amount");
        linkedHashMapN6.put("_app_sku_original", strValueOf3);
        yz0.t(linkedHashMapN6, "_channel_sku_original", str3, iIntValue, "_order_amount_original");
        linkedHashMapN6.put("pay_mode", Integer.valueOf(i11));
        linkedHashMapN6.put("h5_url", h5_url);
        yz0.t(linkedHashMapN6, "discount_config_id", str5, iE, "screen_play_type");
        linkedHashMapN6.put("is_new_pay_popup", Integer.valueOf(i6));
        linkedHashMapN6.put("pay_popup_id", str16);
        lt8.a.I("m_custom_event", "pay_popup", linkedHashMapN6);
    }

    public final void I(Function2 function2) {
        this.x = function2;
    }

    public final void J(Function0 function0) {
        this.y = function0;
    }

    public final void K() {
        this.q = 2;
    }

    public final void L(Function2 function2) {
        this.w = function2;
    }

    @Override // defpackage.nc8
    public final void N(int i2, String str, Integer num, WebPayConfig webPayConfig) {
        this.s = false;
        int i3 = 4;
        if (i2 == 4) {
            xw5 xw5Var = this.g;
            if (xw5Var != null) {
                xw5Var.dismiss();
            }
            rea.g(R.string.v_subscribe_restore_none);
            return;
        }
        if (i2 == 108) {
            p.f = true;
            FragmentActivity activity = getActivity();
            if (activity != null) {
                ReportBean reportBean = this.l;
                String sceneName = reportBean != null ? reportBean.getSceneName() : null;
                ReportBean reportBean2 = this.l;
                com.newleaf.app.android.victor.dialog.control.a.a(activity, sceneName, reportBean2 != null ? reportBean2.getPageName() : null, null, null, null, str, new xmb(this, i3), null, new xmb(this, 5), Sdk.SDKError.Reason.DEEPLINK_OPEN_FAILED_VALUE);
                return;
            }
            return;
        }
        if (i2 == 102) {
            p.f = true;
            xw5 xw5Var2 = this.g;
            if (xw5Var2 != null) {
                xw5Var2.dismiss();
            }
            rea.g(R.string.pay_cancel);
            return;
        }
        if (i2 == 103) {
            xw5 xw5Var3 = this.g;
            if (xw5Var3 != null) {
                xw5Var3.dismiss();
            }
            na4.a.c = null;
            rea.g(R.string.google_pay_not_available);
            return;
        }
        if (i2 == 105) {
            p.f = true;
            FragmentActivity activity2 = getActivity();
            if (activity2 != null) {
                ReportBean reportBean3 = this.l;
                String sceneName2 = reportBean3 != null ? reportBean3.getSceneName() : null;
                ReportBean reportBean4 = this.l;
                new sc8(activity2, sceneName2, reportBean4 != null ? reportBean4.getPageName() : null, (String) null, (String) null, (Integer) null, new xmb(this, 3), 120).show();
                return;
            }
            return;
        }
        if (i2 == 106) {
            p.f = true;
            xw5 xw5Var4 = this.g;
            if (xw5Var4 != null) {
                xw5Var4.dismiss();
                return;
            }
            return;
        }
        p.f = true;
        xw5 xw5Var5 = this.g;
        if (xw5Var5 != null) {
            xw5Var5.dismiss();
        }
        PurchaseFailReportInfo purchaseFailReportInfo = new PurchaseFailReportInfo();
        ReportBean reportBean5 = this.l;
        purchaseFailReportInfo.setSceneName(reportBean5 != null ? reportBean5.getSceneName() : null);
        ReportBean reportBean6 = this.l;
        purchaseFailReportInfo.setPageName(reportBean6 != null ? reportBean6.getPageName() : null);
        purchaseFailReportInfo.setSkuPayType(13);
        FragmentActivity activity3 = getActivity();
        if (activity3 != null) {
            new oc2(activity3, purchaseFailReportInfo, webPayConfig, num, this).s();
        }
    }

    @Override // defpackage.qn4
    public final boolean a() {
        return this.c;
    }

    @Override // defpackage.qk2
    public final String b() {
        return "";
    }

    @Override // defpackage.qn4
    public final void c(boolean z) {
        try {
            this.t = z;
            dismissAllowingStateLoss();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override // defpackage.qk2
    /* JADX INFO: renamed from: d, reason: from getter */
    public final long getK() {
        return this.n;
    }

    @Override // defpackage.qk2
    public final void e(TabType tabType) {
        tabType.getClass();
        try {
            this.n = System.currentTimeMillis();
            Activity activityE = os6.a.e();
            activityE.getClass();
            w supportFragmentManager = ((FragmentActivity) activityE).getSupportFragmentManager();
            supportFragmentManager.getClass();
            D(supportFragmentManager);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override // defpackage.qk2
    /* JADX INFO: renamed from: getCloseTime, reason: from getter */
    public final long getL() {
        return this.o;
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMDialogFragment
    public final int k() {
        return 0;
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMDialogFragment
    public final int m() {
        return 17;
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMDialogFragment
    public final int n() {
        WindowManager windowManager;
        Display defaultDisplay;
        FragmentActivity activity = getActivity();
        if (activity == null || (windowManager = activity.getWindowManager()) == null || (defaultDisplay = windowManager.getDefaultDisplay()) == null) {
            return -1;
        }
        DisplayMetrics displayMetrics = new DisplayMetrics();
        defaultDisplay.getRealMetrics(displayMetrics);
        return displayMetrics.heightPixels;
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMDialogFragment, androidx.fragment.app.Fragment, android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) {
        Window window;
        configuration.getClass();
        if (y()) {
            Dialog dialog = getDialog();
            if (dialog != null && (window = dialog.getWindow()) != null) {
                window.setLayout(-1, n());
                window.setGravity(17);
                FragmentActivity activity = getActivity();
                if (activity == null || !u8b.m(activity)) {
                    u8b.x(window);
                } else {
                    u8b.j(window, true);
                }
            }
            View view = ((y0a) o()).d;
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            layoutParams.getClass();
            FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) layoutParams;
            layoutParams2.width = -1;
            layoutParams2.height = -1;
            layoutParams2.gravity = 17;
            view.setLayoutParams(layoutParams);
        }
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public final void onDestroyView() {
        yt9 yt9Var = this.z;
        if (yt9Var != null) {
            yt9Var.h(null);
        }
        this.z = null;
        this.C.removeCallbacksAndMessages(null);
        this.v = null;
        super.onDestroyView();
    }

    @Override // androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        VipDialogBean popConfig;
        VipSkuDetail product;
        dialogInterface.getClass();
        yt9 yt9Var = this.z;
        VipSkuDetail product2 = null;
        if (yt9Var != null) {
            yt9Var.h(null);
        }
        this.z = null;
        this.C.removeCallbacksAndMessages(null);
        super.onDismiss(dialogInterface);
        igb igbVar = igb.d;
        VipLimitTimeDiscountManager$DialogShowScene vipLimitTimeDiscountManager$DialogShowScene = this.u;
        igbVar.getClass();
        if (vipLimitTimeDiscountManager$DialogShowScene != null) {
            try {
                igbVar.b.remove(vipLimitTimeDiscountManager$DialogShowScene.getValue());
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        Function0 function0 = this.y;
        if (function0 != null) {
            this.y = null;
            function0.invoke();
        }
        if (!this.s && !this.t) {
            if (this.q == 2) {
                VipDialogBean vipDialogBean = this.j;
                if (vipDialogBean != null && (product = vipDialogBean.getProduct()) != null) {
                    product2 = product.getValidSkuDetail();
                }
            } else {
                VipLimitTimeDiscountInfo vipLimitTimeDiscountInfo = this.k;
                if (vipLimitTimeDiscountInfo != null && (popConfig = vipLimitTimeDiscountInfo.getPopConfig()) != null) {
                    product2 = popConfig.getProduct();
                }
            }
            Function2 function2 = this.x;
            if (function2 != null) {
                function2.invoke(product2, Boolean.TRUE);
            }
        }
        this.o = System.currentTimeMillis();
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMDialogFragment
    public final int q() {
        return R.layout.subscribe_web_custom_layout;
    }

    @Override // defpackage.nc8
    public final void r(int i2, int i3, int i4, int i5, boolean z, Object obj, boolean z2, boolean z3) {
        this.s = true;
        xw5 xw5Var = this.g;
        if (xw5Var != null) {
            xw5Var.dismiss();
        }
        Function2 function2 = this.w;
        if (function2 != null) {
            VipDialogBean vipDialogBean = this.j;
            VipSkuDetail product = vipDialogBean != null ? vipDialogBean.getProduct() : null;
            ReportBean reportBean = this.l;
            function2.invoke(product, reportBean != null ? reportBean.getTraceId() : null);
        }
        if (isAdded()) {
            dismissAllowingStateLoss();
        }
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMDialogFragment
    public final int s() {
        return R.style.commonDialog;
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMDialogFragment
    public final int t() {
        return -1;
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMDialogFragment
    public final void u() {
        VipDialogBean vipDialogBeanCopy$default;
        VipDialogBean popConfig;
        Bundle arguments = getArguments();
        Serializable serializable = arguments != null ? arguments.getSerializable("vip_discount_dialog_info") : null;
        this.k = serializable instanceof VipLimitTimeDiscountInfo ? (VipLimitTimeDiscountInfo) serializable : null;
        Bundle arguments2 = getArguments();
        this.q = arguments2 != null ? arguments2.getInt(CampaignEx.KEY_SHOW_TYPE) : 0;
        Bundle arguments3 = getArguments();
        Serializable serializable2 = arguments3 != null ? arguments3.getSerializable("report_bean") : null;
        this.l = serializable2 instanceof ReportBean ? (ReportBean) serializable2 : null;
        Bundle arguments4 = getArguments();
        Serializable serializable3 = arguments4 != null ? arguments4.getSerializable("entity") : null;
        this.m = serializable3 instanceof EnterStoreBookData ? (EnterStoreBookData) serializable3 : null;
        Bundle arguments5 = getArguments();
        Serializable serializable4 = arguments5 != null ? arguments5.getSerializable("vip_sku_detail") : null;
        VipDialogBean vipDialogBean = serializable4 instanceof VipDialogBean ? (VipDialogBean) serializable4 : null;
        Bundle arguments6 = getArguments();
        this.r = arguments6 != null ? arguments6.getBoolean("is_record_show_count", true) : true;
        Bundle arguments7 = getArguments();
        Serializable serializable5 = arguments7 != null ? arguments7.getSerializable("trigger_scene") : null;
        this.u = serializable5 instanceof VipLimitTimeDiscountManager$DialogShowScene ? (VipLimitTimeDiscountManager$DialogShowScene) serializable5 : null;
        Bundle arguments8 = getArguments();
        Serializable serializable6 = arguments8 != null ? arguments8.getSerializable("bundle_args") : null;
        this.A = serializable6 instanceof BundleDialogArgs ? (BundleDialogArgs) serializable6 : null;
        int i2 = this.q;
        if (i2 == 1) {
            this.j = vipDialogBean;
        } else if (i2 == 2) {
            VipLimitTimeDiscountInfo vipLimitTimeDiscountInfo = this.k;
            if (vipLimitTimeDiscountInfo == null || (popConfig = vipLimitTimeDiscountInfo.getPopConfig()) == null) {
                vipDialogBeanCopy$default = null;
            } else {
                VipLimitTimeDiscountInfo vipLimitTimeDiscountInfo2 = this.k;
                vipDialogBeanCopy$default = VipDialogBean.copy$default(popConfig, 0, null, vipLimitTimeDiscountInfo2 != null ? vipLimitTimeDiscountInfo2.getCfgId() : null, null, null, 0, null, null, null, null, null, 0, 0, 0, 0, 0, null, 0, null, null, null, null, 4194299, null);
            }
            this.j = vipDialogBeanCopy$default;
        }
        yt9 yt9Var = this.z;
        if (yt9Var != null) {
            yt9Var.h(null);
        }
        ai aiVar = this.C;
        aiVar.removeCallbacksAndMessages(null);
        aiVar.sendEmptyMessageDelayed(91, 500L);
        ds5 viewLifecycleOwner = getViewLifecycleOwner();
        viewLifecycleOwner.getClass();
        this.z = ki1.C(b.a(viewLifecycleOwner), null, null, new WebCustomDialog$initData$2(this, null), 3);
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMDialogFragment
    public final void v() {
        VipLimitTimeDiscountInfo vipLimitTimeDiscountInfo;
        int countDown;
        long responseTime;
        Window window;
        WindowManager.LayoutParams attributes;
        Window window2;
        Window window3;
        WindowManager.LayoutParams attributes2;
        String configId;
        String configId2;
        int i2 = 2;
        if (this.A == null) {
            int i3 = this.q;
            String str = "";
            if (i3 == 1) {
                p pVar = p.a;
                try {
                    UserInfo userInfo = xxa.a.a;
                    CancelRetainPopupConfig retainPopup = userInfo != null ? userInfo.getRetainPopup() : null;
                    if (retainPopup != null && (configId2 = retainPopup.getConfigId()) != null && configId2.length() > 0) {
                        if (retainPopup.getTriggerFrequency() == 3) {
                            Lazy lazy = p.g;
                            HashMap map = (HashMap) lazy.getValue();
                            String configId3 = retainPopup.getConfigId();
                            if (configId3 != null) {
                                str = configId3;
                            }
                            p.v((HashMap) lazy.getValue(), retainPopup.getConfigId(), p.m(str, map) + 1);
                        } else {
                            Lazy lazy2 = s2b.a;
                            Pair pairO = s2b.o(retainPopup.getConfigId());
                            s2b.z((pairO != null ? ((Number) pairO.getSecond()).intValue() : 0) + 1, retainPopup.getConfigId());
                        }
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                }
            } else if (i3 == 2 && this.r) {
                p pVar2 = p.a;
                try {
                    VipLimitTimePopupConfig vipLimitTimePopupConfigG = xxa.a.G();
                    if (vipLimitTimePopupConfigG != null && (configId = vipLimitTimePopupConfigG.getConfigId()) != null && configId.length() > 0) {
                        if (vipLimitTimePopupConfigG.getTriggerFrequency() == 3) {
                            HashMap mapJ = p.j();
                            String configId4 = vipLimitTimePopupConfigG.getConfigId();
                            if (configId4 != null) {
                                str = configId4;
                            }
                            p.v(p.j(), vipLimitTimePopupConfigG.getConfigId(), p.m(str, mapJ) + 1);
                        } else {
                            Lazy lazy3 = s2b.a;
                            Pair pairM = s2b.m(vipLimitTimePopupConfigG.getConfigId());
                            s2b.x((pairM != null ? ((Number) pairM.getSecond()).intValue() : 0) + 1, vipLimitTimePopupConfigG.getConfigId());
                        }
                    }
                } catch (Exception e2) {
                    e2.printStackTrace();
                }
            }
        }
        Context contextRequireContext = requireContext();
        contextRequireContext.getClass();
        this.g = new xw5(contextRequireContext);
        Dialog dialog = getDialog();
        if (dialog != null && (window3 = dialog.getWindow()) != null && (attributes2 = window3.getAttributes()) != null) {
            attributes2.dimAmount = 0.8f;
        }
        Dialog dialog2 = getDialog();
        if (dialog2 != null && (window2 = dialog2.getWindow()) != null) {
            window2.setBackgroundDrawable(new ColorDrawable(0));
        }
        Dialog dialog3 = getDialog();
        if (dialog3 != null && (window = dialog3.getWindow()) != null && (attributes = window.getAttributes()) != null) {
            attributes.width = -1;
            attributes.height = -1;
        }
        goa.n(new xmb(this, i2), ((y0a) o()).r);
        this.p = ji1.r();
        if (this.q != 2 || (vipLimitTimeDiscountInfo = this.k) == null || this.A != null || (countDown = vipLimitTimeDiscountInfo.getCountDown()) <= 0) {
            return;
        }
        VipLimitTimeDiscountInfo vipLimitTimeDiscountInfo2 = this.k;
        vipLimitTimeDiscountInfo2.getClass();
        if (vipLimitTimeDiscountInfo2.getResponseTime() > 0) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            VipLimitTimeDiscountInfo vipLimitTimeDiscountInfo3 = this.k;
            vipLimitTimeDiscountInfo3.getClass();
            responseTime = (jCurrentTimeMillis - vipLimitTimeDiscountInfo3.getResponseTime()) / 1000;
        } else {
            responseTime = 0;
        }
        long j = ((long) countDown) - responseTime;
        p.a.A((int) (j >= 0 ? j : 0L));
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMDialogFragment
    public final Class w() {
        return x57.class;
    }

    @Override // defpackage.nc8
    public final void G(WebPayConfig webPayConfig) {
    }
}
