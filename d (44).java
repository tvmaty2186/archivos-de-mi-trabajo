package io.bidmachine.iab.mraid;

import android.app.Activity;
import android.view.ViewGroup;
import defpackage.dp6;
import defpackage.fp6;
import defpackage.fra;
import defpackage.l92;
import defpackage.lp;
import defpackage.si5;
import defpackage.sya;
import defpackage.yna;
import defpackage.yq4;
import java.util.Arrays;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class d {
    public static final AtomicInteger l = new AtomicInteger(0);
    public MraidView e;
    public dp6 f;
    public final int a = l.getAndIncrement();
    public final AtomicBoolean c = new AtomicBoolean(false);
    public boolean g = false;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f3165h = false;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f3166i = false;
    public boolean j = true;
    public boolean k = false;
    public final AtomicBoolean b = new AtomicBoolean(false);
    public final si5 d = new si5(this, 6);

    public static void b(d dVar) {
        MraidView mraidView;
        Activity activityQ;
        if (!dVar.k || (mraidView = dVar.e) == null || (activityQ = mraidView.q()) == null) {
            return;
        }
        yna ynaVar = fra.a;
        lp.e(activityQ);
    }

    public final void a(MraidActivity mraidActivity, ViewGroup viewGroup, boolean z) {
        MraidView mraidView;
        if (this.g && (mraidView = this.e) != null) {
            this.j = false;
            this.k = z;
            sya.h(mraidView);
            viewGroup.addView(this.e, new ViewGroup.LayoutParams(-1, -1));
            this.e.r(mraidActivity);
            return;
        }
        if (mraidActivity != null && z) {
            yna ynaVar = fra.a;
            lp.e(mraidActivity);
        }
        c(new yq4(4, "Interstitial is not ready"));
        final Object[] objArr = new Object[0];
        final String str = "Show failed: interstitial is not ready";
        Function0 function0 = new Function0() { // from class: io.bidmachine.iab.mraid.MraidLog$c
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final String invoke() {
                String str2 = str;
                if (str2 == null) {
                    str2 = "";
                }
                Object[] objArr2 = objArr;
                Object[] objArrCopyOf = Arrays.copyOf(objArr2, objArr2.length);
                return String.format(str2, Arrays.copyOf(objArrCopyOf, objArrCopyOf.length));
            }
        };
        fp6 fp6Var = e.a;
        fp6Var.getClass();
        l92.f(fp6Var, 5, "MraidInterstitial", function0, null, 8);
    }

    public final void c(yq4 yq4Var) {
        dp6 dp6Var = this.f;
        if (dp6Var != null) {
            dp6Var.o(this, yq4Var);
        }
    }

    public final void d() {
        e.a("MraidInterstitial", "destroy", new Object[0]);
        this.g = false;
        this.f = null;
        MraidView mraidView = this.e;
        if (mraidView != null) {
            mraidView.l();
            this.e = null;
        }
    }
}
