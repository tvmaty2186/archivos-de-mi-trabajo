package defpackage;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.FragmentActivity;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.ad.PurchaseFailReportInfo;
import com.newleaf.app.android.victor.bean.PurchaseItem;
import com.newleaf.app.android.victor.bean.ReportBean;
import com.newleaf.app.android.victor.paylib.a;
import com.newleaf.app.android.victor.paylib.webpay.WebPayConfig;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class kc8 extends td0 {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final PurchaseFailReportInfo f3476h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final WebPayConfig f3477i;
    public final int j;
    public final nc8 k;
    public vl2 l;
    public int m;
    public int n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kc8(Context context, PurchaseFailReportInfo purchaseFailReportInfo, WebPayConfig webPayConfig, int i2, nc8 nc8Var) {
        super(context, R.style.commonDialog);
        context.getClass();
        this.f3476h = purchaseFailReportInfo;
        this.f3477i = webPayConfig;
        this.j = i2;
        this.k = nc8Var;
        this.m = 2;
        this.n = 7;
    }

    @Override // defpackage.td0
    public final void h() {
        View view;
        try {
            vl2 vl2Var = (vl2) z02.c(getLayoutInflater(), R.layout.dialog_purchase_failed_type_layout, null, false);
            this.l = vl2Var;
            if (vl2Var != null && (view = vl2Var.d) != null) {
                setContentView(view);
            }
            p();
            o(0, 0);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* JADX WARN: Code duplicated, block: B:22:0x003c  */
    @Override // defpackage.td0, defpackage.pk1, android.app.Dialog
    public final void onCreate(Bundle bundle) {
        int i2;
        View view;
        super.onCreate(bundle);
        vl2 vl2Var = (vl2) z02.c(getLayoutInflater(), R.layout.dialog_purchase_failed_type_layout, null, false);
        this.l = vl2Var;
        if (vl2Var != null && (view = vl2Var.d) != null) {
            setContentView(view);
        }
        setCanceledOnTouchOutside(false);
        int i3 = this.j;
        if (i3 == -3 || i3 == -2 || i3 == -1) {
            i2 = 1;
        } else {
            i2 = 2;
            if (i3 != 2) {
                if (i3 == 3) {
                    i2 = 1;
                } else if (i3 == 4) {
                    i2 = 3;
                } else if (i3 == 6) {
                    i2 = 1;
                }
            }
        }
        this.m = i2;
        p();
        o(0, 0);
        setOnDismissListener(new v71(this, 4));
    }

    public final void p() {
        Resources resources;
        Configuration configuration;
        vl2 vl2Var = this.l;
        if (vl2Var != null) {
            TextView textView = vl2Var.t;
            TextView textView2 = vl2Var.w;
            TextView textView3 = vl2Var.s;
            TextView textView4 = vl2Var.v;
            TextView textView5 = vl2Var.u;
            Context context = this.d;
            Activity activityD = context instanceof Activity ? (Activity) context : os6.a.d();
            int i2 = this.m;
            final int i3 = 1;
            final int i4 = 0;
            final int i5 = 2;
            if (i2 == 1) {
                this.n = 7;
                textView4.setVisibility(0);
                textView2.setText(ji1.o(R.string.pay_error_title));
                textView.setText(ji1.o(R.string.pay_error_desc));
            } else if (i2 == 2) {
                this.n = 9;
                textView4.setVisibility(8);
                textView5.setVisibility(8);
                ViewGroup.LayoutParams layoutParams = vl2Var.x.getLayoutParams();
                layoutParams.getClass();
                ((ViewGroup.MarginLayoutParams) ((ConstraintLayout.LayoutParams) layoutParams)).topMargin = z69.a(60.0f);
                ImageView imageView = vl2Var.q;
                if (imageView != null) {
                    imageView.setVisibility(0);
                }
                vl2Var.r.setVisibility(8);
                ViewGroup.LayoutParams layoutParams2 = textView3.getLayoutParams();
                layoutParams2.getClass();
                ((ViewGroup.MarginLayoutParams) ((ConstraintLayout.LayoutParams) layoutParams2)).topMargin = z69.a(24.0f);
                textView3.setBackgroundResource(R.drawable.bg_button_brand_normal_r4);
                textView3.setText(ji1.o(R.string.close));
                textView2.setText(ji1.o(R.string.pay_network_title));
                textView.setText(ji1.o(R.string.common_load_fail_network_error));
            } else if (i2 == 3) {
                this.n = 8;
                textView4.setVisibility(8);
                if (activityD == null || (resources = activityD.getResources()) == null || (configuration = resources.getConfiguration()) == null || configuration.orientation != 2) {
                    ViewGroup.LayoutParams layoutParams3 = textView5.getLayoutParams();
                    layoutParams3.getClass();
                    ((ViewGroup.MarginLayoutParams) ((ConstraintLayout.LayoutParams) layoutParams3)).topMargin = z69.a(24.0f);
                } else {
                    ViewGroup.LayoutParams layoutParams4 = textView5.getLayoutParams();
                    layoutParams4.getClass();
                    ((ViewGroup.MarginLayoutParams) ((ConstraintLayout.LayoutParams) layoutParams4)).topMargin = z69.a(16.0f);
                }
                textView5.setBackgroundResource(R.drawable.bg_button_brand_normal_r4);
                textView2.setText(ji1.o(R.string.pay_error_title));
                textView.setText(ji1.o(R.string.pay_item_invalid_desc));
            }
            goa.n(new Function0(this) { // from class: jc8
                public final /* synthetic */ kc8 b;

                {
                    this.b = this;
                }

                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    FragmentActivity fragmentActivity;
                    PurchaseItem purchaseItem;
                    ReportBean reportConfig;
                    int i6 = i4;
                    kc8 kc8Var = this.b;
                    switch (i6) {
                        case 0:
                            kc8Var.q("third_pay_click");
                            WebPayConfig webPayConfig = kc8Var.f3477i;
                            if (webPayConfig != null) {
                                try {
                                    ReportBean reportConfig2 = webPayConfig.getReportConfig();
                                    if (reportConfig2 != null) {
                                        reportConfig2.setOrderSrc("payment_err_popup");
                                    }
                                } catch (Exception e) {
                                    e.printStackTrace();
                                }
                            }
                            if (webPayConfig != null && (reportConfig = webPayConfig.getReportConfig()) != null) {
                                reportConfig.setTraceId(ji1.r());
                            }
                            if (webPayConfig != null && (purchaseItem = webPayConfig.getPurchaseItem()) != null) {
                                purchaseItem.setReport_channel(0);
                            }
                            Context context2 = kc8Var.d;
                            if (context2 instanceof FragmentActivity) {
                                fragmentActivity = (FragmentActivity) context2;
                            } else {
                                Activity activityD2 = os6.a.d();
                                activityD2.getClass();
                                fragmentActivity = (FragmentActivity) activityD2;
                            }
                            a aVar = a.l;
                            webPayConfig.getClass();
                            aVar.i(fragmentActivity, webPayConfig, kc8Var.k);
                            kc8Var.dismiss();
                            break;
                        case 1:
                            String strJ = iw6.J("Purchase Failed", "", "", "", "");
                            if (strJ != null) {
                                Uri uri = Uri.parse(strJ);
                                Context context3 = kc8Var.d;
                                if (context3 != null) {
                                    try {
                                        context3.startActivity(new Intent("android.intent.action.VIEW", uri));
                                    } catch (Exception unused) {
                                        rv.B("open feedback webView failed");
                                    }
                                }
                            }
                            kc8Var.dismiss();
                            na4.a.c = null;
                            kc8Var.q("feedback_click");
                            break;
                        default:
                            kc8Var.dismiss();
                            na4.a.c = null;
                            kc8Var.q("close");
                            break;
                    }
                    return Unit.a;
                }
            }, textView4);
            goa.n(new Function0(this) { // from class: jc8
                public final /* synthetic */ kc8 b;

                {
                    this.b = this;
                }

                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    FragmentActivity fragmentActivity;
                    PurchaseItem purchaseItem;
                    ReportBean reportConfig;
                    int i6 = i3;
                    kc8 kc8Var = this.b;
                    switch (i6) {
                        case 0:
                            kc8Var.q("third_pay_click");
                            WebPayConfig webPayConfig = kc8Var.f3477i;
                            if (webPayConfig != null) {
                                try {
                                    ReportBean reportConfig2 = webPayConfig.getReportConfig();
                                    if (reportConfig2 != null) {
                                        reportConfig2.setOrderSrc("payment_err_popup");
                                    }
                                } catch (Exception e) {
                                    e.printStackTrace();
                                }
                            }
                            if (webPayConfig != null && (reportConfig = webPayConfig.getReportConfig()) != null) {
                                reportConfig.setTraceId(ji1.r());
                            }
                            if (webPayConfig != null && (purchaseItem = webPayConfig.getPurchaseItem()) != null) {
                                purchaseItem.setReport_channel(0);
                            }
                            Context context2 = kc8Var.d;
                            if (context2 instanceof FragmentActivity) {
                                fragmentActivity = (FragmentActivity) context2;
                            } else {
                                Activity activityD2 = os6.a.d();
                                activityD2.getClass();
                                fragmentActivity = (FragmentActivity) activityD2;
                            }
                            a aVar = a.l;
                            webPayConfig.getClass();
                            aVar.i(fragmentActivity, webPayConfig, kc8Var.k);
                            kc8Var.dismiss();
                            break;
                        case 1:
                            String strJ = iw6.J("Purchase Failed", "", "", "", "");
                            if (strJ != null) {
                                Uri uri = Uri.parse(strJ);
                                Context context3 = kc8Var.d;
                                if (context3 != null) {
                                    try {
                                        context3.startActivity(new Intent("android.intent.action.VIEW", uri));
                                    } catch (Exception unused) {
                                        rv.B("open feedback webView failed");
                                    }
                                }
                            }
                            kc8Var.dismiss();
                            na4.a.c = null;
                            kc8Var.q("feedback_click");
                            break;
                        default:
                            kc8Var.dismiss();
                            na4.a.c = null;
                            kc8Var.q("close");
                            break;
                    }
                    return Unit.a;
                }
            }, textView5);
            goa.n(new Function0(this) { // from class: jc8
                public final /* synthetic */ kc8 b;

                {
                    this.b = this;
                }

                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    FragmentActivity fragmentActivity;
                    PurchaseItem purchaseItem;
                    ReportBean reportConfig;
                    int i6 = i5;
                    kc8 kc8Var = this.b;
                    switch (i6) {
                        case 0:
                            kc8Var.q("third_pay_click");
                            WebPayConfig webPayConfig = kc8Var.f3477i;
                            if (webPayConfig != null) {
                                try {
                                    ReportBean reportConfig2 = webPayConfig.getReportConfig();
                                    if (reportConfig2 != null) {
                                        reportConfig2.setOrderSrc("payment_err_popup");
                                    }
                                } catch (Exception e) {
                                    e.printStackTrace();
                                }
                            }
                            if (webPayConfig != null && (reportConfig = webPayConfig.getReportConfig()) != null) {
                                reportConfig.setTraceId(ji1.r());
                            }
                            if (webPayConfig != null && (purchaseItem = webPayConfig.getPurchaseItem()) != null) {
                                purchaseItem.setReport_channel(0);
                            }
                            Context context2 = kc8Var.d;
                            if (context2 instanceof FragmentActivity) {
                                fragmentActivity = (FragmentActivity) context2;
                            } else {
                                Activity activityD2 = os6.a.d();
                                activityD2.getClass();
                                fragmentActivity = (FragmentActivity) activityD2;
                            }
                            a aVar = a.l;
                            webPayConfig.getClass();
                            aVar.i(fragmentActivity, webPayConfig, kc8Var.k);
                            kc8Var.dismiss();
                            break;
                        case 1:
                            String strJ = iw6.J("Purchase Failed", "", "", "", "");
                            if (strJ != null) {
                                Uri uri = Uri.parse(strJ);
                                Context context3 = kc8Var.d;
                                if (context3 != null) {
                                    try {
                                        context3.startActivity(new Intent("android.intent.action.VIEW", uri));
                                    } catch (Exception unused) {
                                        rv.B("open feedback webView failed");
                                    }
                                }
                            }
                            kc8Var.dismiss();
                            na4.a.c = null;
                            kc8Var.q("feedback_click");
                            break;
                        default:
                            kc8Var.dismiss();
                            na4.a.c = null;
                            kc8Var.q("close");
                            break;
                    }
                    return Unit.a;
                }
            }, textView3);
        }
    }

    public final void q(String str) {
        Context context = this.d;
        Activity activityD = context instanceof Activity ? (Activity) context : os6.a.d();
        PurchaseFailReportInfo purchaseFailReportInfo = this.f3476h;
        if (purchaseFailReportInfo != null) {
            lt8.a.M0(purchaseFailReportInfo.getSceneName(), purchaseFailReportInfo.getPageName(), str, purchaseFailReportInfo.getBookId(), purchaseFailReportInfo.getChapterId(), purchaseFailReportInfo.getChapterOrderId(), this.n, activityD != null ? u8b.e(activityD) : 1);
        }
    }

    @Override // defpackage.td0, android.app.Dialog
    public final void show() {
        super.show();
        q("show");
    }
}
