package defpackage;

import android.app.Activity;
import android.app.Application;
import android.content.res.Resources;
import android.graphics.Shader;
import android.net.Uri;
import android.os.Handler;
import android.os.HandlerThread;
import android.text.TextUtils;
import android.view.View;
import android.view.Window;
import android.webkit.WebView;
import android.widget.TextView;
import androidx.credentials.exceptions.GetCredentialException;
import androidx.drawerlayout.widget.DrawerLayout;
import com.alibaba.sdk.android.oss.common.RequestParameters;
import com.android.billingclient.api.AccountIdentifiers;
import com.android.billingclient.api.BillingClient;
import com.android.billingclient.api.ProductDetails;
import com.android.billingclient.api.Purchase;
import com.cicada.player.utils.webVtt.VttSubtitleView;
import com.crazymaple.common.base.AppConfig;
import com.google.ads.interactivemedia.v3.api.AdPodInfo;
import com.google.ads.interactivemedia.v3.api.player.AdMediaInfo;
import com.google.android.exoplayer2.drm.a;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.bean.ReportBean;
import com.newleaf.app.android.victor.bean.SkuDetail;
import com.newleaf.app.android.victor.config.ModuleConfig;
import com.newleaf.app.android.victor.hall.discover.ContinuousWatchFloatView2;
import com.newleaf.app.android.victor.hall.discover.newhall.DiscoverContentFragment;
import com.newleaf.app.android.victor.paylib.iap.PendingPurchase;
import com.newleaf.app.android.victor.paylib.iap.b;
import com.newleaf.app.android.victor.paylib.webpay.WebPayConfig;
import com.newleaf.app.android.victor.player.realPlayer.c;
import com.newleaf.app.android.victor.player.view.PlayerContainerView2;
import io.bidmachine.protobuf.rendering.Rendering;
import io.bidmachine.protobuf.rendering.RenderingTaskPermission;
import java.lang.reflect.InvocationHandler;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Result;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.chromium.support_lib_boundary.JsReplyProxyBoundaryInterface;
import org.chromium.support_lib_boundary.WebMessageBoundaryInterface;
import org.chromium.support_lib_boundary.WebMessageListenerBoundaryInterface;
import org.chromium.support_lib_boundary.WebMessagePayloadBoundaryInterface;
import org.chromium.support_lib_boundary.WebMessagePortBoundaryInterface;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class opb implements WebMessageListenerBoundaryInterface, km4, b07, bi6, xp4, ud7, ww8, oj0, ee0, iw1, tg9, f79, w4, d54, b94, bo4 {
    public static opb c;
    public final /* synthetic */ int a;
    public Object b;

    public opb(int i2) {
        this.a = i2;
        switch (i2) {
            case 12:
                break;
            case 17:
                this.b = new Object();
                break;
            case 20:
                this.b = new ArrayDeque();
                break;
            case 24:
                this.b = new y49();
                break;
            case 28:
                HandlerThread handlerThread = new HandlerThread("jserror-report");
                handlerThread.start();
                this.b = new Handler(handlerThread.getLooper());
                break;
            default:
                this.b = new CopyOnWriteArrayList();
                break;
        }
    }

    public static a d(yk7 yk7Var) {
        new b72(20);
        yk7Var.getClass();
        new HashMap();
        throw null;
    }

    public static opb e() {
        if (c == null) {
            c = new opb(12);
        }
        return c;
    }

    @Override // defpackage.f79
    public boolean D(View view) {
        view.getClass();
        return false;
    }

    @Override // defpackage.xp4
    public void E(int i2, String str, String str2) {
        str2.getClass();
        hd0 hd0Var = (hd0) this.b;
        if (hd0Var.f2930h == null) {
            rv.C("PlayView", "[Subtitle] subtitleView null");
        }
        js1.q(i2, "[Subtitle] header trackIndex=", "PlayView");
        VttSubtitleView vttSubtitleView = hd0Var.f2930h;
        if (vttSubtitleView != null) {
            vttSubtitleView.setVttHeader(str);
        }
        c cVar = hd0Var.f2931i;
        if (cVar != null) {
            cVar.a(str2);
        }
    }

    @Override // defpackage.bi6
    public boolean I(hh6 hh6Var) {
        Window.Callback callback;
        du duVar = (du) this.b;
        if (hh6Var != hh6Var.l() || !duVar.F || (callback = duVar.l.getCallback()) == null || duVar.Q) {
            return true;
        }
        callback.onMenuOpened(108, hh6Var);
        return true;
    }

    @Override // defpackage.b07
    public void a(mz6 mz6Var) {
        ((k16) this.b).invoke(null);
    }

    @Override // defpackage.d54
    public Object apply(Object obj) {
        return (androidx.activity.result.a) this.b;
    }

    @Override // defpackage.bi6
    public void b(hh6 hh6Var, boolean z) {
        cu cuVar;
        du duVar = (du) this.b;
        hh6 hh6VarL = hh6Var.l();
        int i2 = 0;
        boolean z2 = hh6VarL != hh6Var;
        if (z2) {
            hh6Var = hh6VarL;
        }
        cu[] cuVarArr = duVar.L;
        int length = cuVarArr != null ? cuVarArr.length : 0;
        while (true) {
            if (i2 < length) {
                cuVar = cuVarArr[i2];
                if (cuVar != null && cuVar.f2572h == hh6Var) {
                    break;
                } else {
                    i2++;
                }
            } else {
                cuVar = null;
                break;
            }
        }
        if (cuVar != null) {
            if (!z2) {
                duVar.s(cuVar, z);
            } else {
                duVar.q(cuVar.a, cuVar, hh6VarL);
                duVar.s(cuVar, true);
            }
        }
    }

    @Override // defpackage.b94
    public rv8 build() {
        rv8 rv8Var = (rv8) this.b;
        return rv8Var != null ? rv8Var : new rv8();
    }

    @Override // defpackage.tg9
    public Shader c(boolean z) {
        return (Shader) this.b;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:100:0x0205 A[Catch: Exception -> 0x0178, TRY_ENTER, TryCatch #4 {Exception -> 0x0178, blocks: (B:62:0x016a, B:66:0x0171, B:69:0x017b, B:79:0x018d, B:81:0x0195, B:83:0x019d, B:85:0x01b9, B:87:0x01c2, B:89:0x01c6, B:90:0x01ca, B:93:0x01e2, B:95:0x01ea, B:96:0x01f1, B:97:0x01ff, B:100:0x0205, B:105:0x0274, B:101:0x0245, B:103:0x024f, B:104:0x0253), top: B:248:0x016a }] */
    /* JADX WARN: Code duplicated, block: B:101:0x0245 A[Catch: Exception -> 0x0178, TryCatch #4 {Exception -> 0x0178, blocks: (B:62:0x016a, B:66:0x0171, B:69:0x017b, B:79:0x018d, B:81:0x0195, B:83:0x019d, B:85:0x01b9, B:87:0x01c2, B:89:0x01c6, B:90:0x01ca, B:93:0x01e2, B:95:0x01ea, B:96:0x01f1, B:97:0x01ff, B:100:0x0205, B:105:0x0274, B:101:0x0245, B:103:0x024f, B:104:0x0253), top: B:248:0x016a }] */
    /* JADX WARN: Code duplicated, block: B:103:0x024f A[Catch: Exception -> 0x0178, TryCatch #4 {Exception -> 0x0178, blocks: (B:62:0x016a, B:66:0x0171, B:69:0x017b, B:79:0x018d, B:81:0x0195, B:83:0x019d, B:85:0x01b9, B:87:0x01c2, B:89:0x01c6, B:90:0x01ca, B:93:0x01e2, B:95:0x01ea, B:96:0x01f1, B:97:0x01ff, B:100:0x0205, B:105:0x0274, B:101:0x0245, B:103:0x024f, B:104:0x0253), top: B:248:0x016a }] */
    /* JADX WARN: Code duplicated, block: B:16:0x0043  */
    /* JADX WARN: Code duplicated, block: B:91:0x01df  */
    /* JADX WARN: Code duplicated, block: B:93:0x01e2 A[Catch: Exception -> 0x0178, TryCatch #4 {Exception -> 0x0178, blocks: (B:62:0x016a, B:66:0x0171, B:69:0x017b, B:79:0x018d, B:81:0x0195, B:83:0x019d, B:85:0x01b9, B:87:0x01c2, B:89:0x01c6, B:90:0x01ca, B:93:0x01e2, B:95:0x01ea, B:96:0x01f1, B:97:0x01ff, B:100:0x0205, B:105:0x0274, B:101:0x0245, B:103:0x024f, B:104:0x0253), top: B:248:0x016a }] */
    /* JADX WARN: Code duplicated, block: B:95:0x01ea A[Catch: Exception -> 0x0178, TryCatch #4 {Exception -> 0x0178, blocks: (B:62:0x016a, B:66:0x0171, B:69:0x017b, B:79:0x018d, B:81:0x0195, B:83:0x019d, B:85:0x01b9, B:87:0x01c2, B:89:0x01c6, B:90:0x01ca, B:93:0x01e2, B:95:0x01ea, B:96:0x01f1, B:97:0x01ff, B:100:0x0205, B:105:0x0274, B:101:0x0245, B:103:0x024f, B:104:0x0253), top: B:248:0x016a }] */
    /* JADX WARN: Code duplicated, block: B:96:0x01f1 A[Catch: Exception -> 0x0178, TryCatch #4 {Exception -> 0x0178, blocks: (B:62:0x016a, B:66:0x0171, B:69:0x017b, B:79:0x018d, B:81:0x0195, B:83:0x019d, B:85:0x01b9, B:87:0x01c2, B:89:0x01c6, B:90:0x01ca, B:93:0x01e2, B:95:0x01ea, B:96:0x01f1, B:97:0x01ff, B:100:0x0205, B:105:0x0274, B:101:0x0245, B:103:0x024f, B:104:0x0253), top: B:248:0x016a }] */
    /* JADX WARN: Code duplicated, block: B:97:0x01ff A[Catch: Exception -> 0x0178, TRY_LEAVE, TryCatch #4 {Exception -> 0x0178, blocks: (B:62:0x016a, B:66:0x0171, B:69:0x017b, B:79:0x018d, B:81:0x0195, B:83:0x019d, B:85:0x01b9, B:87:0x01c2, B:89:0x01c6, B:90:0x01ca, B:93:0x01e2, B:95:0x01ea, B:96:0x01f1, B:97:0x01ff, B:100:0x0205, B:105:0x0274, B:101:0x0245, B:103:0x024f, B:104:0x0253), top: B:248:0x016a }] */
    /* JADX WARN: Instruction removed from duplicated block: B:100:0x0205, please report this as an issue */
    public void g(String str, b17 b17Var) {
        String product_id;
        String strValueOf;
        String product_id2;
        String strValueOf2;
        String str2;
        int i2;
        Integer numValueOf = Integer.valueOf(ModuleConfig.THIRD_PAY_DO_NOTHING_BACK);
        int i3 = b17Var.b;
        HashSet hashSet = (HashSet) this.b;
        if (hashSet == null || hashSet.isEmpty()) {
            return;
        }
        Iterator it = ((HashSet) this.b).iterator();
        while (it.hasNext()) {
            pw0 pw0Var = (pw0) it.next();
            String str3 = pw0Var.a;
            if (str3.equals("allEvent") || str3.equals(str)) {
                b bVar = (b) pw0Var;
                Purchase purchase = (Purchase) b17Var.d;
                String str4 = (String) b17Var.e;
                int i4 = 1;
                String orderSrc = null;
                switch (str.hashCode()) {
                    case -2117532146:
                        it = it;
                        if (str.equals("alternativeBilling")) {
                            String str5 = bVar.b;
                            SkuDetail skuDetail = bVar.o;
                            String str6 = (skuDetail == null || (strValueOf = String.valueOf(skuDetail.getGid())) == null) ? "" : strValueOf;
                            SkuDetail skuDetail2 = bVar.o;
                            if (skuDetail2 == null || (product_id = skuDetail2.getProduct_id()) == null) {
                                product_id = "";
                            }
                            b.u(bVar, "3rd_pay_alternatives_click", str5, "", str6, product_id, null, null, null, null, 0, null, null, 8160);
                            WebPayConfig webPayConfig = bVar.k;
                            if (webPayConfig != null) {
                                webPayConfig.setExternalTransactionToken((String) b17Var.c);
                                webPayConfig.setOrderId(bVar.b);
                                WebPayConfig.WebSkuDetail webSkuDetail = webPayConfig.getWebSkuDetail();
                                if (webSkuDetail != null) {
                                    webSkuDetail.setSub(bVar.g);
                                    Unit unit = Unit.a;
                                }
                            } else {
                                webPayConfig = null;
                            }
                            nc8 nc8Var = bVar.c;
                            if (nc8Var != null) {
                                nc8Var.G(webPayConfig);
                                Unit unit2 = Unit.a;
                            }
                            com.newleaf.app.android.victor.paylib.webpay.a aVar = com.newleaf.app.android.victor.paylib.webpay.a.f;
                            webPayConfig.getClass();
                            nc8 nc8Var2 = bVar.c;
                            nc8Var2.getClass();
                            aVar.d(webPayConfig, nc8Var2);
                        }
                        break;
                    case -2100804610:
                        it = it;
                        if (str.equals("OnPayCanceledV2")) {
                            try {
                                bVar.f2163h = 0;
                                if (purchase != null) {
                                    AccountIdentifiers accountIdentifiers = purchase.getAccountIdentifiers();
                                    accountIdentifiers.getClass();
                                    String obfuscatedProfileId = accountIdentifiers.getObfuscatedProfileId();
                                    String orderId = purchase.getOrderId();
                                    List<String> products = purchase.getProducts();
                                    products.getClass();
                                    b.u(bVar, "pay_cancel", obfuscatedProfileId, orderId, null, (String) CollectionsKt.firstOrNull(products), null, null, null, null, 0, null, null, 8168);
                                } else {
                                    String str7 = bVar.b;
                                    SkuDetail skuDetail3 = bVar.o;
                                    b.u(bVar, "pay_cancel", str7, "", null, skuDetail3 != null ? skuDetail3.getProduct_id() : null, null, null, null, null, 0, null, null, 8168);
                                }
                                bVar.h(102, ji1.o(R.string.purchase_failed), numValueOf);
                            } catch (Exception e) {
                                e.printStackTrace();
                            }
                        }
                        break;
                    case -1732324478:
                        it = it;
                        if (str.equals("onAcknowledgeFailBack")) {
                            com.newleaf.app.android.victor.report.kissreport.c cVar = lt8.a;
                            String strH = dv9.h("3008  code=", i3);
                            String str8 = (String) b17Var.c;
                            cVar.getClass();
                            com.newleaf.app.android.victor.report.kissreport.c.s(cVar, strH, str8, "pay", "", "", 0, 0, "", "", null, 512);
                        }
                        break;
                    case -1012289788:
                        it = it;
                        if (str.equals("developerProvideBilling")) {
                            String str9 = bVar.b;
                            SkuDetail skuDetail4 = bVar.o;
                            String str10 = (skuDetail4 == null || (strValueOf2 = String.valueOf(skuDetail4.getGid())) == null) ? "" : strValueOf2;
                            SkuDetail skuDetail5 = bVar.o;
                            if (skuDetail5 == null || (product_id2 = skuDetail5.getProduct_id()) == null) {
                                product_id2 = "";
                            }
                            b.u(bVar, "3rd_pay_compliance_click", str9, "", str10, product_id2, null, null, null, null, 0, null, null, 8160);
                            nc8 nc8Var3 = bVar.c;
                            if (nc8Var3 != null) {
                                nc8Var3.G(bVar.k);
                                Unit unit3 = Unit.a;
                            }
                            com.newleaf.app.android.victor.paylib.webpay.a aVar2 = com.newleaf.app.android.victor.paylib.webpay.a.f;
                            WebPayConfig webPayConfig2 = bVar.k;
                            webPayConfig2.getClass();
                            nc8 nc8Var4 = bVar.c;
                            nc8Var4.getClass();
                            aVar2.d(webPayConfig2, nc8Var4);
                        }
                        break;
                    case -731595320:
                        str2 = "onAcknowledgeSucessBack";
                        str.equals(str2);
                        break;
                    case -688906520:
                        it = it;
                        if (str.equals("onSkuQueryFail")) {
                            com.newleaf.app.android.victor.report.kissreport.c cVar2 = lt8.a;
                            String strH2 = dv9.h("3005  code=", i3);
                            String str11 = (String) b17Var.c;
                            cVar2.getClass();
                            com.newleaf.app.android.victor.report.kissreport.c.s(cVar2, strH2, str11, "pay", "", "", 0, 0, "", "", null, 512);
                        }
                        break;
                    case -115338312:
                        str2 = "OnGetSubScribeCallback";
                        str.equals(str2);
                        break;
                    case 98403682:
                        it = it;
                        if (str.equals("onConsumeFailBack")) {
                            com.newleaf.app.android.victor.report.kissreport.c cVar3 = lt8.a;
                            String strH3 = dv9.h("3002  code=", i3);
                            String str12 = (String) b17Var.c;
                            cVar3.getClass();
                            com.newleaf.app.android.victor.report.kissreport.c.s(cVar3, strH3, str12, "pay", "", "", 0, 0, "", "", null, 512);
                        }
                        break;
                    case 678910390:
                        if (!str.equals("OnPaySuccessV2")) {
                            it = it;
                        } else {
                            if (purchase != null) {
                                if (purchase.getPurchaseState() != 1 && purchase.getPurchaseState() != 0) {
                                    if (purchase.getPurchaseState() == 2) {
                                        try {
                                            AccountIdentifiers accountIdentifiers2 = purchase.getAccountIdentifiers();
                                            accountIdentifiers2.getClass();
                                            String obfuscatedProfileId2 = accountIdentifiers2.getObfuscatedProfileId();
                                            String orderId2 = purchase.getOrderId();
                                            List<String> products2 = purchase.getProducts();
                                            products2.getClass();
                                            it = it;
                                            i2 = 0;
                                            try {
                                                b.u(bVar, "pay_pending", obfuscatedProfileId2, orderId2, null, (String) CollectionsKt.firstOrNull(products2), null, null, null, null, 0, null, null, 8168);
                                                PendingPurchase pendingPurchase = new PendingPurchase();
                                                pendingPurchase.setPendingPurchase(purchase);
                                                pendingPurchase.setPendingProductType(bVar.d);
                                                bVar.j = pendingPurchase;
                                                bVar.h(105, "", numValueOf);
                                            } catch (Exception e2) {
                                                e = e2;
                                                e.printStackTrace();
                                            }
                                        } catch (Exception e3) {
                                            e = e3;
                                            it = it;
                                            i2 = 0;
                                        }
                                    } else {
                                        it = it;
                                        i2 = 0;
                                        com.newleaf.app.android.victor.report.kissreport.c cVar4 = lt8.a;
                                        cVar4.getClass();
                                        com.newleaf.app.android.victor.report.kissreport.c.s(cVar4, "3010", "purchase state is UNKNOW_STATE,default action", "pay", "", "", 0, 0, "", "", null, 512);
                                        bVar.h(110, "", numValueOf);
                                    }
                                    break;
                                } else {
                                    it = it;
                                    i2 = 0;
                                    if (purchase.getPurchaseState() == 0) {
                                        com.newleaf.app.android.victor.report.kissreport.c cVar5 = lt8.a;
                                        cVar5.getClass();
                                        com.newleaf.app.android.victor.report.kissreport.c.s(cVar5, "3010", "purchase state is UNSPECIFIED_STATE", "pay", "", "", 0, 0, "", "", null, 512);
                                    }
                                    try {
                                        PendingPurchase pendingPurchase2 = bVar.j;
                                        if (pendingPurchase2 != null) {
                                            Purchase pendingPurchase3 = pendingPurchase2.getPendingPurchase();
                                            pendingPurchase3.getClass();
                                            List<String> products3 = pendingPurchase3.getProducts();
                                            products3.getClass();
                                            Object objFirstOrNull = CollectionsKt.firstOrNull(products3);
                                            List<String> products4 = purchase.getProducts();
                                            products4.getClass();
                                            if (Intrinsics.b(objFirstOrNull, CollectionsKt.firstOrNull(products4))) {
                                                bVar.j = null;
                                            }
                                        }
                                        AccountIdentifiers accountIdentifiers3 = purchase.getAccountIdentifiers();
                                        accountIdentifiers3.getClass();
                                        String obfuscatedProfileId3 = accountIdentifiers3.getObfuscatedProfileId();
                                        String orderId3 = purchase.getOrderId();
                                        List<String> products5 = purchase.getProducts();
                                        products5.getClass();
                                        String str13 = (String) CollectionsKt.firstOrNull(products5);
                                        ReportBean reportBean = bVar.p;
                                        String orderSrc2 = reportBean != null ? reportBean.getOrderSrc() : null;
                                        if (orderSrc2 == null || orderSrc2.length() == 0) {
                                            orderSrc = RequestParameters.X_OSS_RESTORE;
                                        } else {
                                            ReportBean reportBean2 = bVar.p;
                                            if (reportBean2 != null) {
                                                orderSrc = reportBean2.getOrderSrc();
                                            }
                                        }
                                        b.u(bVar, "pay_end", obfuscatedProfileId3, orderId3, null, str13, orderSrc, null, null, null, 0, null, null, 8136);
                                        Unit unit4 = Unit.a;
                                    } catch (Throwable th) {
                                        th.printStackTrace();
                                        com.newleaf.app.android.victor.report.kissreport.c cVar6 = lt8.a;
                                        cVar6.getClass();
                                        com.newleaf.app.android.victor.report.kissreport.c.s(cVar6, "3011", "report pay_end error", "pay", "", "", 0, 0, "", "", null, 512);
                                        Unit unit5 = Unit.a;
                                    }
                                    AccountIdentifiers accountIdentifiers4 = purchase.getAccountIdentifiers();
                                    accountIdentifiers4.getClass();
                                    if (TextUtils.isEmpty(accountIdentifiers4.getObfuscatedProfileId()) && !TextUtils.isEmpty(bVar.b)) {
                                        bVar.c(purchase, bVar.b);
                                    } else {
                                        bVar.d(purchase);
                                    }
                                }
                            } else {
                                it = it;
                                i2 = 0;
                            }
                            bVar.f2163h = i2;
                        }
                        break;
                    case 1082468578:
                        if (str.equals("OnPayFailedV2")) {
                            try {
                                if (bVar.j == null || i3 != 5) {
                                    int i5 = bVar.f2163h;
                                    if (i5 == 0) {
                                        if (i3 == 2 || i3 == 6 || i3 == 12) {
                                            bVar.f2163h = i5 + 1;
                                            if (bVar.f2164i != null && !TextUtils.isEmpty(bVar.b)) {
                                                BillingClient billingClient = com.newleaf.app.android.victor.paylib.iap.a.a;
                                                Activity activityK = b.k();
                                                String str14 = bVar.d;
                                                String strA = xxa.a.A();
                                                String str15 = bVar.b;
                                                str15.getClass();
                                                ProductDetails productDetails = bVar.f2164i;
                                                productDetails.getClass();
                                                SkuDetail skuDetail6 = bVar.o;
                                                String identifier = skuDetail6 != null ? skuDetail6.getIdentifier() : null;
                                                SkuDetail skuDetail7 = bVar.o;
                                                com.newleaf.app.android.victor.paylib.iap.a.c(activityK, str14, strA, str15, productDetails, identifier, null, null, 0, skuDetail7 != null ? skuDetail7.getBasePlanId() : null, 3520);
                                            }
                                        } else if (i3 == 7) {
                                            bVar.f2163h = 0;
                                            if (purchase != null) {
                                                AccountIdentifiers accountIdentifiers5 = purchase.getAccountIdentifiers();
                                                accountIdentifiers5.getClass();
                                                String obfuscatedProfileId4 = accountIdentifiers5.getObfuscatedProfileId();
                                                String orderId4 = purchase.getOrderId();
                                                List<String> products6 = purchase.getProducts();
                                                products6.getClass();
                                                b.u(bVar, "pay_failed", obfuscatedProfileId4, orderId4, null, (String) CollectionsKt.firstOrNull(products6), null, null, "3003  code=" + i3, (String) b17Var.c, 0, null, null, 7784);
                                            } else {
                                                String str16 = bVar.b;
                                                SkuDetail skuDetail8 = bVar.o;
                                                if (skuDetail8 != null) {
                                                }
                                                b.u(bVar, "pay_failed", str16, "", null, skuDetail8 != null ? skuDetail8.getProduct_id() : null, null, null, "3003  code=" + i3, (String) b17Var.c, 0, null, null, 7784);
                                            }
                                            com.newleaf.app.android.victor.report.kissreport.c cVar7 = lt8.a;
                                            String str17 = (String) b17Var.c;
                                            cVar7.getClass();
                                            com.newleaf.app.android.victor.report.kissreport.c.s(cVar7, "3003  code=" + i3, str17, "pay", "", "", 0, 0, "", "", null, 512);
                                            bVar.h(101, ji1.o(R.string.purchase_failed), Integer.valueOf(i3));
                                        } else if (Intrinsics.b(bVar.d, "subs")) {
                                            bVar.h(108, "", numValueOf);
                                        } else {
                                            BillingClient billingClient2 = com.newleaf.app.android.victor.paylib.iap.a.a;
                                            com.newleaf.app.android.victor.paylib.iap.a.k(bVar.g, new oa4(bVar, i4));
                                        }
                                    } else if (i3 == 7) {
                                        bVar.f2163h = 0;
                                        if (purchase != null) {
                                            AccountIdentifiers accountIdentifiers6 = purchase.getAccountIdentifiers();
                                            accountIdentifiers6.getClass();
                                            String obfuscatedProfileId5 = accountIdentifiers6.getObfuscatedProfileId();
                                            String orderId5 = purchase.getOrderId();
                                            List<String> products7 = purchase.getProducts();
                                            products7.getClass();
                                            b.u(bVar, "pay_failed", obfuscatedProfileId5, orderId5, null, (String) CollectionsKt.firstOrNull(products7), null, null, "3003  code=" + i3, (String) b17Var.c, 0, null, null, 7784);
                                        } else {
                                            String str18 = bVar.b;
                                            SkuDetail skuDetail9 = bVar.o;
                                            b.u(bVar, "pay_failed", str18, "", null, skuDetail9 != null ? skuDetail9.getProduct_id() : null, null, null, "3003  code=" + i3, (String) b17Var.c, 0, null, null, 7784);
                                        }
                                        com.newleaf.app.android.victor.report.kissreport.c cVar8 = lt8.a;
                                        String str19 = (String) b17Var.c;
                                        cVar8.getClass();
                                        com.newleaf.app.android.victor.report.kissreport.c.s(cVar8, "3003  code=" + i3, str19, "pay", "", "", 0, 0, "", "", null, 512);
                                        bVar.h(101, ji1.o(R.string.purchase_failed), Integer.valueOf(i3));
                                    } else if (Intrinsics.b(bVar.d, "subs")) {
                                        bVar.h(108, "", numValueOf);
                                    } else {
                                        BillingClient billingClient3 = com.newleaf.app.android.victor.paylib.iap.a.a;
                                        com.newleaf.app.android.victor.paylib.iap.a.k(bVar.g, new oa4(bVar, i4));
                                    }
                                } else {
                                    bVar.h(106, "", numValueOf);
                                }
                            } catch (Exception e4) {
                                e4.printStackTrace();
                            }
                        }
                        it = it;
                        break;
                    case 1654090745:
                        if (str.equals("onSkuQuerySuccess")) {
                            if (purchase != null) {
                                try {
                                    if (purchase.getPurchaseState() == 1) {
                                        try {
                                            PendingPurchase pendingPurchase4 = bVar.j;
                                            if (pendingPurchase4 != null) {
                                                Purchase pendingPurchase5 = pendingPurchase4.getPendingPurchase();
                                                pendingPurchase5.getClass();
                                                List<String> products8 = pendingPurchase5.getProducts();
                                                products8.getClass();
                                                Object objFirstOrNull2 = CollectionsKt.firstOrNull(products8);
                                                List<String> products9 = purchase.getProducts();
                                                products9.getClass();
                                                if (Intrinsics.b(objFirstOrNull2, CollectionsKt.firstOrNull(products9))) {
                                                    bVar.j = null;
                                                }
                                            }
                                        } catch (Exception e5) {
                                            e5.printStackTrace();
                                        }
                                        bVar.f = true;
                                        str4.getClass();
                                        bVar.d = str4;
                                        if (str4.equals("inapp")) {
                                            bVar.d(purchase);
                                        } else if (Intrinsics.b(bVar.d, "subs") && !purchase.isAcknowledged()) {
                                            bVar.d(purchase);
                                        }
                                    } else if (purchase.getPurchaseState() == 2) {
                                        com.newleaf.app.android.victor.report.kissreport.c cVar9 = lt8.a;
                                        AccountIdentifiers accountIdentifiers7 = purchase.getAccountIdentifiers();
                                        orderSrc = accountIdentifiers7 != null ? accountIdentifiers7.getObfuscatedProfileId() : null;
                                        List<String> products10 = purchase.getProducts();
                                        products10.getClass();
                                        com.newleaf.app.android.victor.report.kissreport.c.F(cVar9, "pay_pending", null, null, null, orderSrc, null, null, (String) CollectionsKt.firstOrNull(products10), null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 0, null, null, null, -146);
                                        if (bVar.j == null) {
                                            PendingPurchase pendingPurchase6 = new PendingPurchase();
                                            pendingPurchase6.setPendingPurchase(purchase);
                                            str4.getClass();
                                            pendingPurchase6.setPendingProductType(str4);
                                            bVar.j = pendingPurchase6;
                                        }
                                    }
                                } catch (Exception e6) {
                                    e6.printStackTrace();
                                }
                            } else {
                                bVar.j = null;
                            }
                        }
                        it = it;
                        break;
                    case 1956542376:
                        if (str.equals("onConsumeSucessBack")) {
                            BillingClient billingClient4 = com.newleaf.app.android.victor.paylib.iap.a.a;
                            com.newleaf.app.android.victor.paylib.iap.a.k(false, null);
                        }
                        it = it;
                        break;
                    default:
                        it = it;
                        break;
                }
            } else {
                it = it;
            }
            it = it;
        }
    }

    @Override // org.chromium.support_lib_boundary.FeatureFlagHolderBoundaryInterface
    public String[] getSupportedFeatures() {
        return new String[]{"WEB_MESSAGE_LISTENER", "WEB_MESSAGE_ARRAY_BUFFER"};
    }

    @Override // defpackage.w4
    public boolean i(View view) {
        DrawerLayout drawerLayout = (DrawerLayout) this.b;
        if (!DrawerLayout.k(view) || drawerLayout.g(view) == 2) {
            return false;
        }
        drawerLayout.c(view, true);
        return true;
    }

    @Override // defpackage.km4
    public void initialize(jm4 jm4Var) {
        km4 km4Var = ((uea) this.b).requestInitializer;
        if (km4Var != null) {
            km4Var.initialize(jm4Var);
        }
        jm4Var.a = new j8c(this, jm4Var.a);
    }

    @Override // defpackage.bo4
    public void k(AdMediaInfo adMediaInfo, AdPodInfo adPodInfo) {
        adMediaInfo.getClass();
        wo4 wo4Var = (wo4) this.b;
        wo4Var.k = 0;
        Application application = AppConfig.INSTANCE.getApplication();
        String url = adMediaInfo.getUrl();
        url.getClass();
        application.getClass();
        ex0.a(tv.w(application).getPath());
        pz2 pz2Var = wo4Var.c;
        if (pz2Var != null) {
            wo4Var.f().getClass();
            kl3.a(pz2Var);
            wo4Var.c = null;
        }
        kl3 kl3VarF = wo4Var.f();
        String path = tv.w(application).getPath();
        path.getClass();
        pz2 pz2VarB = kl3.b(kl3VarF, url, path, tv.t(url));
        wo4Var.c = pz2VarB;
        if (pz2VarB != null) {
            kl3 kl3VarF2 = wo4Var.f();
            vo4 vo4Var = new vo4(wo4Var);
            kl3VarF2.getClass();
            pz2VarB.h(vo4Var);
        }
    }

    @Override // defpackage.bo4
    public boolean l() {
        return true;
    }

    @Override // defpackage.ww8
    public fw8 m(fw8 fw8Var, ih7 ih7Var) {
        Resources resources = (Resources) this.b;
        if (fw8Var == null) {
            return null;
        }
        return new nn0(resources, fw8Var);
    }

    @Override // defpackage.xp4
    public void n(long j) {
        VttSubtitleView vttSubtitleView = ((hd0) this.b).f2930h;
        if (vttSubtitleView != null) {
            vttSubtitleView.dismiss(j);
        }
    }

    @Override // defpackage.ee0
    public void onClick(View view) {
        view.getClass();
        ((ContinuousWatchFloatView2) this.b).B.invoke();
    }

    @Override // defpackage.iw1
    public void onError(Object obj) {
        GetCredentialException getCredentialException = (GetCredentialException) obj;
        getCredentialException.getClass();
        zz0 zz0Var = (zz0) this.b;
        if (zz0Var.t() instanceof g67) {
            px8 px8Var = Result.Companion;
            zz0Var.resumeWith(Result.m806constructorimpl(new Result.Failure(getCredentialException)));
        }
    }

    /* JADX WARN: Code duplicated, block: B:18:0x006a  */
    /* JADX WARN: Code duplicated, block: B:21:? A[RETURN, SYNTHETIC] */
    @Override // org.chromium.support_lib_boundary.WebMessageListenerBoundaryInterface
    public void onPostMessage(WebView webView, InvocationHandler invocationHandler, Uri uri, boolean z, InvocationHandler invocationHandler2) {
        npb npbVar;
        npb npbVar2;
        WebMessageBoundaryInterface webMessageBoundaryInterface = (WebMessageBoundaryInterface) jr0.e(WebMessageBoundaryInterface.class, invocationHandler);
        InvocationHandler[] ports = webMessageBoundaryInterface.getPorts();
        ppb[] ppbVarArr = new ppb[ports.length];
        for (int i2 = 0; i2 < ports.length; i2++) {
            InvocationHandler invocationHandler3 = ports[i2];
            ppb ppbVar = new ppb();
            ppbVar.a = (WebMessagePortBoundaryInterface) jr0.e(WebMessagePortBoundaryInterface.class, invocationHandler3);
            ppbVarArr[i2] = ppbVar;
        }
        if (pqb.d.b()) {
            WebMessagePayloadBoundaryInterface webMessagePayloadBoundaryInterface = (WebMessagePayloadBoundaryInterface) jr0.e(WebMessagePayloadBoundaryInterface.class, webMessageBoundaryInterface.getMessagePayload());
            int type = webMessagePayloadBoundaryInterface.getType();
            if (type != 0) {
                if (type != 1) {
                    npbVar2 = null;
                } else {
                    npbVar = new npb(webMessagePayloadBoundaryInterface.getAsArrayBuffer());
                }
                if (npbVar2 != null) {
                    JsReplyProxyBoundaryInterface jsReplyProxyBoundaryInterface = (JsReplyProxyBoundaryInterface) jr0.e(JsReplyProxyBoundaryInterface.class, invocationHandler2);
                    ((lqb) this.b).onPostMessage(webView, npbVar2, uri, z, (sh5) jsReplyProxyBoundaryInterface.getOrCreatePeer(new ht0(jsReplyProxyBoundaryInterface, 3)));
                }
            }
            npbVar = new npb(webMessagePayloadBoundaryInterface.getAsString());
        } else {
            npbVar = new npb(webMessageBoundaryInterface.getData());
        }
        npbVar2 = npbVar;
        if (npbVar2 != null) {
            JsReplyProxyBoundaryInterface jsReplyProxyBoundaryInterface2 = (JsReplyProxyBoundaryInterface) jr0.e(JsReplyProxyBoundaryInterface.class, invocationHandler2);
            ((lqb) this.b).onPostMessage(webView, npbVar2, uri, z, (sh5) jsReplyProxyBoundaryInterface2.getOrCreatePeer(new ht0(jsReplyProxyBoundaryInterface2, 3)));
        }
    }

    @Override // defpackage.iw1
    public void onResult(Object obj) {
        x74 x74Var = (x74) obj;
        x74Var.getClass();
        zz0 zz0Var = (zz0) this.b;
        if (zz0Var.t() instanceof g67) {
            zz0Var.resumeWith(Result.m806constructorimpl(x74Var));
        }
    }

    @Override // defpackage.xp4
    public void onSubtitleShow(int i2, long j, String str) {
        hd0 hd0Var = (hd0) this.b;
        if (hd0Var.j) {
            VttSubtitleView vttSubtitleView = hd0Var.f2930h;
            Object parent = vttSubtitleView != null ? vttSubtitleView.getParent() : null;
            View view = parent instanceof View ? (View) parent : null;
            rv.S("PlayView", "[Subtitle] state trackIndex=" + i2 + ",id=" + j + ",viewNull=" + (vttSubtitleView == null) + ",viewVisibility=" + (vttSubtitleView != null ? Integer.valueOf(vttSubtitleView.getVisibility()) : null) + ",viewWidth=" + (vttSubtitleView != null ? Integer.valueOf(vttSubtitleView.getWidth()) : null) + ",viewHeight=" + (vttSubtitleView != null ? Integer.valueOf(vttSubtitleView.getHeight()) : null) + ",viewAlpha=" + (vttSubtitleView != null ? Float.valueOf(vttSubtitleView.getAlpha()) : null) + ",parentVisibility=" + (view != null ? Integer.valueOf(view.getVisibility()) : null) + ",parentWidth=" + (view != null ? Integer.valueOf(view.getWidth()) : null) + ",parentHeight=" + (view != null ? Integer.valueOf(view.getHeight()) : null) + ",data=" + str);
            hd0Var.j = false;
        }
        VttSubtitleView vttSubtitleView2 = hd0Var.f2930h;
        if (vttSubtitleView2 != null) {
            vttSubtitleView2.show(Long.valueOf(j), str);
        }
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0015  */
    @Override // defpackage.b07
    public void onSuccess(Object obj) {
        List<Rendering.Phase.Event.TaskBucket> taskBucketsList;
        ArrayList arrayListF;
        RenderingTaskPermission renderingTaskPermission = (RenderingTaskPermission) obj;
        if (renderingTaskPermission != null) {
            try {
                RenderingTaskPermission.Response response = renderingTaskPermission.getResponse();
                if (response == null || (taskBucketsList = response.getTaskBucketsList()) == null) {
                    arrayListF = null;
                } else {
                    arrayListF = bh7.f(taskBucketsList);
                }
            } catch (Throwable unused) {
            }
        } else {
            arrayListF = null;
        }
        ((k16) this.b).invoke(arrayListF);
    }

    @Override // defpackage.f79
    public boolean p(View view) {
        view.getClass();
        return !((xz3) ((DiscoverContentFragment) this.b).k()).s.canScrollVertically(1);
    }

    @Override // defpackage.bo4
    public void r() {
        iw7 iw7Var = ((wo4) this.b).g;
        if (iw7Var != null) {
            PlayerContainerView2 playerContainerView2 = iw7Var.a;
            playerContainerView2.O = true;
            playerContainerView2.getActionHandler().removeMessages(1021);
            PlayerContainerView2.D(playerContainerView2);
        }
    }

    @Override // defpackage.bo4
    public void skip() {
        to4 to4Var = ((wo4) this.b).j;
        if (to4Var != null) {
            to4Var.f();
        }
    }

    @Override // defpackage.ud7
    public ktb w(View view, ktb ktbVar) {
        switch (this.a) {
            case 9:
                mh0 mh0Var = (mh0) this.b;
                mh0Var.n = ktbVar.a();
                mh0Var.o = ktbVar.b();
                mh0Var.p = ktbVar.c();
                mh0Var.f();
                break;
            default:
                hr0 hr0Var = (hr0) this.b;
                gr0 gr0Var = hr0Var.n;
                if (gr0Var != null) {
                    hr0Var.f.X.remove(gr0Var);
                }
                gr0 gr0Var2 = new gr0(hr0Var.f2951i, ktbVar);
                hr0Var.n = gr0Var2;
                gr0Var2.e(hr0Var.getWindow());
                hr0Var.f.w(hr0Var.n);
                break;
        }
        return ktbVar;
    }

    @Override // defpackage.bo4
    public void u() {
    }

    @Override // defpackage.bo4
    public void h(int i2) {
    }

    @Override // defpackage.bo4
    public void f(AdMediaInfo adMediaInfo, AdPodInfo adPodInfo) {
    }

    public opb(ck6 ck6Var) {
        this.a = 13;
        this.b = new wt9(ck6Var, 13);
    }

    public /* synthetic */ opb(Object obj, int i2) {
        this.a = i2;
        this.b = obj;
    }

    public opb(TextView textView) {
        this.a = 22;
        this.b = new a83(textView);
    }
}
