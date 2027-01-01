package io.bidmachine.iab.mraid;

import android.R;
import android.os.Bundle;
import android.util.SparseArray;
import android.view.ViewGroup;
import defpackage.dp6;
import defpackage.fp6;
import defpackage.fra;
import defpackage.l25;
import defpackage.l92;
import defpackage.lp;
import defpackage.sya;
import defpackage.vo6;
import defpackage.yna;
import defpackage.yq4;
import io.bidmachine.rendering.internal.AdActivity;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public class MraidActivity extends AdActivity {
    public static final SparseArray e = new SparseArray();
    public Integer b;
    public d c;
    public boolean d = false;

    @Override // io.bidmachine.rendering.internal.AdActivity
    public final void a() {
        if (this.d) {
            d dVar = this.c;
            if (dVar == null) {
                yna ynaVar = fra.a;
                lp.e(this);
                return;
            }
            MraidView mraidView = dVar.e;
            if (mraidView != null) {
                if (mraidView.f() || dVar.f3166i) {
                    dVar.e.m();
                }
            }
        }
    }

    @Override // io.bidmachine.rendering.internal.AdActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (!getIntent().hasExtra("InterstitialId")) {
            e.c("MraidActivity", "Mraid display cache id not provided", new Object[0]);
            yna ynaVar = fra.a;
            lp.e(this);
            return;
        }
        int intExtra = getIntent().getIntExtra("InterstitialId", 0);
        this.b = Integer.valueOf(intExtra);
        SparseArray sparseArray = e;
        d dVar = (d) sparseArray.get(intExtra);
        this.c = dVar;
        if (dVar == null) {
            e.c("MraidActivity", "Mraid interstitial not found in display cache, id=%s", this.b);
            yna ynaVar2 = fra.a;
            lp.e(this);
            return;
        }
        MraidType mraidType = (MraidType) getIntent().getSerializableExtra("InterstitialType");
        if (mraidType == null) {
            e.c("MraidActivity", "MraidType is null", new Object[0]);
            yna ynaVar3 = fra.a;
            lp.e(this);
            this.c.c(yq4.a("MraidType is null"));
            return;
        }
        yna ynaVar4 = fra.a;
        lp.g(this);
        int i2 = vo6.a[mraidType.ordinal()];
        if (i2 == 1 || i2 == 2) {
            this.d = true;
        } else if (i2 == 3) {
            this.d = false;
        }
        try {
            d dVar2 = this.c;
            dVar2.getClass();
            dVar2.a(this, (ViewGroup) findViewById(R.id.content), true);
        } catch (Exception e2) {
            l25 l25Var = new l25(e2, 4);
            fp6 fp6Var = e.a;
            fp6Var.getClass();
            l92.f(fp6Var, 6, "MraidActivity", l25Var, null, 8);
            lp.e(this);
            this.c.c(yq4.b("Exception during showing MraidInterstitial in MraidActivity", e2));
            Integer num = this.b;
            if (num != null) {
                sparseArray.remove(num.intValue());
            }
        }
        lp.a(this);
        sya.a(this);
    }

    @Override // android.app.Activity
    public final void onDestroy() {
        super.onDestroy();
        if (this.c == null || isChangingConfigurations()) {
            return;
        }
        d dVar = this.c;
        if (!dVar.f3165h) {
            dVar.f3165h = true;
            dp6 dp6Var = dVar.f;
            if (dp6Var != null) {
                dp6Var.m(dVar);
            }
            if (dVar.j) {
                dVar.d();
            }
        }
        Integer num = this.b;
        if (num == null) {
            return;
        }
        e.remove(num.intValue());
    }
}
