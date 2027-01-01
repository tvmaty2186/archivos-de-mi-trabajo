package defpackage;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import com.newleaf.app.android.victor.R;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.a;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class ic8 extends td0 {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f3007h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final String f3008i;
    public final String j;
    public final String k;
    public final Integer l;
    public final String m;
    public final int n;
    public final Lazy o;
    public i7a p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ic8(Context context, String str, String str2, String str3, String str4, Integer num, String str5, int i2, int i3) {
        super(context, R.style.commonDialog);
        num = (i3 & 32) != 0 ? 1 : num;
        str5 = (i3 & 128) != 0 ? null : str5;
        i2 = (i3 & 256) != 0 ? 11 : i2;
        context.getClass();
        this.f3007h = str;
        this.f3008i = str2;
        this.j = str3;
        this.k = str4;
        this.l = num;
        this.m = str5;
        this.n = i2;
        this.o = a.b(new nw7(this, 4));
    }

    @Override // defpackage.td0
    public final void h() {
        Lazy lazy = this.o;
        n(((ul2) lazy.getValue()).r, ((ul2) lazy.getValue()).q, 60);
    }

    @Override // defpackage.td0, defpackage.pk1, android.app.Dialog
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        final int i2 = 0;
        setCanceledOnTouchOutside(false);
        Lazy lazy = this.o;
        ul2 ul2Var = (ul2) lazy.getValue();
        if (ul2Var != null) {
            goa.n(new Function0(this) { // from class: hc8
                public final /* synthetic */ ic8 b;

                {
                    this.b = this;
                }

                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    int i3 = i2;
                    ic8 ic8Var = this.b;
                    switch (i3) {
                        case 0:
                            String strJ = iw6.J("Purchase Failed", "", "", "", "");
                            if (strJ != null) {
                                Uri uri = Uri.parse(strJ);
                                Context context = ic8Var.d;
                                if (context != null) {
                                    try {
                                        context.startActivity(new Intent("android.intent.action.VIEW", uri));
                                    } catch (Exception unused) {
                                        rv.B("open feedback webView failed");
                                    }
                                }
                            }
                            ic8Var.dismiss();
                            ic8Var.p("feedback_click");
                            break;
                        default:
                            ic8Var.dismiss();
                            ic8Var.p("close");
                            break;
                    }
                    return Unit.a;
                }
            }, ul2Var.t);
            final int i3 = 1;
            goa.n(new Function0(this) { // from class: hc8
                public final /* synthetic */ ic8 b;

                {
                    this.b = this;
                }

                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    int i4 = i3;
                    ic8 ic8Var = this.b;
                    switch (i4) {
                        case 0:
                            String strJ = iw6.J("Purchase Failed", "", "", "", "");
                            if (strJ != null) {
                                Uri uri = Uri.parse(strJ);
                                Context context = ic8Var.d;
                                if (context != null) {
                                    try {
                                        context.startActivity(new Intent("android.intent.action.VIEW", uri));
                                    } catch (Exception unused) {
                                        rv.B("open feedback webView failed");
                                    }
                                }
                            }
                            ic8Var.dismiss();
                            ic8Var.p("feedback_click");
                            break;
                        default:
                            ic8Var.dismiss();
                            ic8Var.p("close");
                            break;
                    }
                    return Unit.a;
                }
            }, ul2Var.r);
            String str = this.m;
            if (!TextUtils.isEmpty(str)) {
                ul2Var.s.setText(str);
            }
            if (!TextUtils.isEmpty(null)) {
                ul2Var.u.setText((CharSequence) null);
            }
        }
        n(((ul2) lazy.getValue()).r, ((ul2) lazy.getValue()).q, 60);
        setOnDismissListener(new y4(this, 12));
    }

    public final void p(String str) {
        Context context = this.d;
        Activity activityD = context instanceof Activity ? (Activity) context : os6.a.d();
        lt8.a.M0(this.f3007h, this.f3008i, str, this.j, this.k, this.l, this.n == 13 ? 4 : 1, activityD != null ? u8b.e(activityD) : 1);
    }

    public final void q(Function0 function0) {
        this.p = (i7a) function0;
    }

    @Override // defpackage.td0, android.app.Dialog
    public final void show() {
        super.show();
        p("show");
    }
}
