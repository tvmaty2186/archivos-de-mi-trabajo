package io.bidmachine.iab.mraid;

import defpackage.f6c;
import defpackage.fp6;
import defpackage.h78;
import defpackage.l92;
import defpackage.yq4;
import kotlin.jvm.functions.Function0;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public abstract class c {
    public final /* synthetic */ MraidAdView a;

    public c(MraidAdView mraidAdView) {
        this.a = mraidAdView;
    }

    public void a(final yq4 yq4Var) {
        Function0<String> function0 = new Function0<String>() { // from class: io.bidmachine.iab.mraid.MraidAdView$MraidWebViewControllerCallback$onError$1
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final String invoke() {
                return "Callback - onError: " + yq4Var;
            }
        };
        fp6 fp6Var = e.a;
        fp6Var.getClass();
        l92.f(fp6Var, 3, "MraidAdView", function0, null, 8);
        int i2 = MraidAdView.z;
        this.a.a(yq4Var);
    }

    public final void b(final String str) {
        Function0<String> function0 = new Function0<String>() { // from class: io.bidmachine.iab.mraid.MraidAdView$MraidWebViewControllerCallback$onOpenPrivacySheet$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final String invoke() {
                return "Callback - onOpenPrivacySheet: " + str;
            }
        };
        fp6 fp6Var = e.a;
        fp6Var.getClass();
        l92.f(fp6Var, 3, "MraidAdView", function0, null, 8);
        int i2 = MraidAdView.z;
        h78 h78VarH = f6c.H(str);
        if (h78VarH != null) {
            MraidAdView mraidAdView = this.a;
            mraidAdView.f.p(mraidAdView, h78VarH);
        } else {
            MraidAdView$handleOpenPrivacySheet$1 mraidAdView$handleOpenPrivacySheet$1 = new Function0<String>() { // from class: io.bidmachine.iab.mraid.MraidAdView$handleOpenPrivacySheet$1
                @Override // kotlin.jvm.functions.Function0
                @NotNull
                public final String invoke() {
                    return "Callback - can't parse privacy sheet";
                }
            };
            mraidAdView$handleOpenPrivacySheet$1.getClass();
            fp6Var.getClass();
            l92.f(fp6Var, 6, "MraidAdView", mraidAdView$handleOpenPrivacySheet$1, null, 8);
        }
    }

    public abstract void c();

    public abstract void d(String str);

    public abstract void e();

    public abstract void f();
}
