package com.newleaf.app.android.victor.rewards;

import android.content.Context;
import android.os.Bundle;
import android.view.Window;
import android.view.WindowManager;
import androidx.lifecycle.Lifecycle$State;
import com.newleaf.app.android.victor.R;
import defpackage.ds5;
import defpackage.iea;
import defpackage.ji1;
import defpackage.ki1;
import defpackage.td0;
import defpackage.xr2;
import defpackage.xxa;
import kotlin.Lazy;
import org.slf4j.Marker;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class b extends td0 {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final ds5 f2318h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final String f2319i;
    public final Lazy j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(Context context, ds5 ds5Var, String str) {
        super(context, R.style.commonDialog);
        context.getClass();
        ds5Var.getClass();
        str.getClass();
        this.f2318h = ds5Var;
        this.f2319i = str;
        this.j = kotlin.a.b(new xr2(this, 2));
    }

    @Override // defpackage.td0, defpackage.pk1, android.app.Dialog
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Window window = getWindow();
        WindowManager.LayoutParams attributes = window != null ? window.getAttributes() : null;
        if (attributes != null) {
            attributes.width = -2;
        }
        if (attributes != null) {
            attributes.height = -2;
        }
        if (attributes != null) {
            attributes.gravity = 17;
        }
        Window window2 = getWindow();
        if (window2 != null) {
            window2.setAttributes(attributes);
        }
        Lazy lazy = this.j;
        ((iea) lazy.getValue()).s.setText(Marker.ANY_NON_NULL_MARKER + this.f2319i);
        if (xxa.a.n0()) {
            ((iea) lazy.getValue()).q.setImageResource(R.drawable.icon_bonus_16);
            ((iea) lazy.getValue()).r.setText(ji1.o(R.string.bonus_v2));
        } else {
            ((iea) lazy.getValue()).q.setImageResource(R.drawable.icon_new_coin_40);
            ((iea) lazy.getValue()).r.setText(ji1.o(R.string.coins));
        }
        ds5 ds5Var = this.f2318h;
        if (ds5Var.getLifecycle().b() == Lifecycle$State.RESUMED) {
            ki1.C(androidx.lifecycle.b.a(ds5Var), null, null, new EarnRewardsTimingDialog$onCreate$1(this, null), 3);
        } else {
            ki1.C(androidx.lifecycle.b.a(ds5Var), null, null, new EarnRewardsTimingDialog$onCreate$2(this, null), 3);
        }
    }
}
