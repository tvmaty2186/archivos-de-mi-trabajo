package defpackage;

import android.content.Context;
import android.os.Bundle;
import android.text.SpannableStringBuilder;
import android.text.style.ForegroundColorSpan;
import android.view.View;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.bean.UserInfo;
import com.newleaf.app.android.victor.login.LoginNewActivity;
import java.io.IOException;
import java.security.NoSuchAlgorithmException;
import kotlin.Lazy;
import kotlin.Result;
import kotlin.Unit;
import kotlin.a;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class rm0 extends td0 {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f4060h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final String f4061i;
    public final String j;
    public final Lazy k;
    public c0 l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rm0(Context context, String str, String str2, String str3) {
        super(context, R.style.commonDialog);
        context.getClass();
        this.f4060h = str;
        this.f4061i = str2;
        this.j = str3;
        this.k = a.b(new a5(this, 3));
    }

    @Override // defpackage.td0
    public final void h() {
        Lazy lazy = this.k;
        n(((bj2) lazy.getValue()).q, ((bj2) lazy.getValue()).r, 0);
    }

    @Override // defpackage.td0
    public final void k() throws NoSuchAlgorithmException, IOException {
        super.k();
        c0 c0Var = this.l;
        if (c0Var != null) {
            c0Var.invoke();
        }
    }

    @Override // defpackage.td0, defpackage.pk1, android.app.Dialog
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Lazy lazy = this.k;
        bj2 bj2Var = (bj2) lazy.getValue();
        final int i2 = 0;
        if (bj2Var != null) {
            try {
                px8 px8Var = Result.Companion;
                String string = getContext().getString(R.string.binding_tips);
                string.getClass();
                String string2 = getContext().getString(R.string.binding_tips_highline);
                string2.getClass();
                int iT = StringsKt.T(string, string2, 0, false, 6);
                int length = string2.length() + iT;
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(string);
                spannableStringBuilder.setSpan(new ForegroundColorSpan(ji1.g(R.color.color_ff3d5d)), iT, length, 17);
                bj2Var.t.setText(spannableStringBuilder);
                Result.m806constructorimpl(Unit.a);
            } catch (Throwable th) {
                px8 px8Var2 = Result.Companion;
                js1.u(th);
            }
            bj2Var.q.setOnClickListener(new View.OnClickListener(this) { // from class: qm0
                public final /* synthetic */ rm0 b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) throws NoSuchAlgorithmException, IOException {
                    int i3 = i2;
                    rm0 rm0Var = this.b;
                    switch (i3) {
                        case 0:
                            c0 c0Var = rm0Var.l;
                            if (c0Var != null) {
                                c0Var.invoke();
                            }
                            lt8.a.A("close", rm0Var.f4060h, rm0Var.f4061i, rm0Var.j);
                            rm0Var.dismiss();
                            break;
                        default:
                            String str = rm0Var.f4060h;
                            int i4 = LoginNewActivity.L;
                            Context context = rm0Var.d;
                            context.getClass();
                            String str2 = rm0Var.f4061i;
                            String str3 = rm0Var.j;
                            String str4 = Intrinsics.b(str3, "ad_unlock") ? "ad_unlock" : "guide_popup";
                            UserInfo userInfoB = xxa.a.B();
                            t57.e(context, str2, str4, str, userInfoB != null ? userInfoB.getThirdLoginPopupSwitch() : false);
                            lt8.a.A("guide_click", str, str2, str3);
                            rm0Var.dismiss();
                            break;
                    }
                }
            });
            final int i3 = 1;
            bj2Var.s.setOnClickListener(new View.OnClickListener(this) { // from class: qm0
                public final /* synthetic */ rm0 b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) throws NoSuchAlgorithmException, IOException {
                    int i4 = i3;
                    rm0 rm0Var = this.b;
                    switch (i4) {
                        case 0:
                            c0 c0Var = rm0Var.l;
                            if (c0Var != null) {
                                c0Var.invoke();
                            }
                            lt8.a.A("close", rm0Var.f4060h, rm0Var.f4061i, rm0Var.j);
                            rm0Var.dismiss();
                            break;
                        default:
                            String str = rm0Var.f4060h;
                            int i5 = LoginNewActivity.L;
                            Context context = rm0Var.d;
                            context.getClass();
                            String str2 = rm0Var.f4061i;
                            String str3 = rm0Var.j;
                            String str4 = Intrinsics.b(str3, "ad_unlock") ? "ad_unlock" : "guide_popup";
                            UserInfo userInfoB = xxa.a.B();
                            t57.e(context, str2, str4, str, userInfoB != null ? userInfoB.getThirdLoginPopupSwitch() : false);
                            lt8.a.A("guide_click", str, str2, str3);
                            rm0Var.dismiss();
                            break;
                    }
                }
            });
        }
        n(((bj2) lazy.getValue()).q, ((bj2) lazy.getValue()).r, 0);
    }

    @Override // defpackage.td0, android.app.Dialog
    public final void show() {
        super.show();
        lt8.a.A("show", this.f4060h, this.f4061i, this.j);
    }

    public /* synthetic */ rm0(Context context) {
        this(context, "main_scene", "store", "pay_login_popup");
    }
}
