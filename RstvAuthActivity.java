package com.newleaf.app.android.victor.login.rstvauth;

import android.content.ActivityNotFoundException;
import android.content.Intent;
import android.content.res.Configuration;
import android.net.Uri;
import android.os.Build;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.ScrollView;
import android.widget.TextView;
import androidx.lifecycle.Lifecycle$State;
import com.google.android.gms.auth.api.identity.SaveAccountLinkingTokenRequest;
import com.jeremyliao.liveeventbus.LiveEventBus;
import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.base.mvvm.BaseVMActivity;
import com.newleaf.app.android.victor.config.EventBusConfigKt;
import com.newleaf.app.android.victor.dialog.g;
import com.newleaf.app.android.victor.login.rstvauth.RstvAuthActivity;
import com.newleaf.app.android.victor.login.rstvauth.RstvAuthViewModel;
import com.newleaf.app.android.victor.login.rstvauth.RstvPanelProfile;
import com.newleaf.app.android.victor.login.rstvauth.a;
import com.newleaf.app.android.victor.login.rstvauth.c;
import com.newleaf.app.android.victor.login.rstvauth.d;
import defpackage.abc;
import defpackage.d7b;
import defpackage.da8;
import defpackage.goa;
import defpackage.jm2;
import defpackage.jna;
import defpackage.k17;
import defpackage.lt8;
import defpackage.ltb;
import defpackage.mtb;
import defpackage.ntb;
import defpackage.p6b;
import defpackage.qp9;
import defpackage.r6b;
import defpackage.rv;
import defpackage.s19;
import defpackage.sd0;
import defpackage.u19;
import defpackage.u58;
import defpackage.va3;
import defpackage.xw5;
import java.lang.ref.WeakReference;
import java.util.Set;
import java.util.WeakHashMap;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/newleaf/app/android/victor/login/rstvauth/RstvAuthActivity;", "Lcom/newleaf/app/android/victor/base/mvvm/BaseVMActivity;", "Ljm2;", "Lcom/newleaf/app/android/victor/login/rstvauth/RstvAuthViewModel;", "<init>", "()V", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class RstvAuthActivity extends BaseVMActivity<jm2, RstvAuthViewModel> {
    public static final /* synthetic */ int I = 0;
    public xw5 E;
    public boolean F;
    public Pair G;
    public String H;

    public RstvAuthActivity() {
        super(0);
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMActivity
    public final int B() {
        return 0;
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMActivity
    public final int E() {
        return R.layout.dialog_rstv_auth;
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMActivity
    public final void F() {
        WeakReference weakReference = g.q;
        if (jna.I()) {
            finish();
        } else {
            ((RstvAuthViewModel) D()).o(getIntent().getStringExtra("rstv_authorization_request"));
        }
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMActivity
    public final void G() {
        final int i2 = 0;
        ((jm2) C()).w.setOnClickListener(new View.OnClickListener(this) { // from class: r19
            public final /* synthetic */ RstvAuthActivity b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i3 = i2;
                RstvAuthActivity rstvAuthActivity = this.b;
                switch (i3) {
                    case 0:
                        int i4 = RstvAuthActivity.I;
                        RstvAuthViewModel rstvAuthViewModel = (RstvAuthViewModel) rstvAuthActivity.D();
                        c cVar = (c) rstvAuthViewModel.g.getValue();
                        RstvAuthViewModel.Phase phase = cVar != null ? cVar.a : null;
                        int i5 = phase == null ? -1 : d.$EnumSwitchMapping$0[phase.ordinal()];
                        if (i5 == 1 || i5 == 2) {
                            rstvAuthViewModel.n(true);
                        } else if (i5 == 3) {
                            rstvAuthViewModel.k();
                        }
                        rstvAuthViewModel.q(null, "confirm", null);
                        break;
                    default:
                        int i6 = RstvAuthActivity.I;
                        ((RstvAuthViewModel) rstvAuthActivity.D()).l();
                        break;
                }
            }
        });
        final int i3 = 1;
        ((jm2) C()).v.setOnClickListener(new View.OnClickListener(this) { // from class: r19
            public final /* synthetic */ RstvAuthActivity b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i4 = i3;
                RstvAuthActivity rstvAuthActivity = this.b;
                switch (i4) {
                    case 0:
                        int i5 = RstvAuthActivity.I;
                        RstvAuthViewModel rstvAuthViewModel = (RstvAuthViewModel) rstvAuthActivity.D();
                        c cVar = (c) rstvAuthViewModel.g.getValue();
                        RstvAuthViewModel.Phase phase = cVar != null ? cVar.a : null;
                        int i6 = phase == null ? -1 : d.$EnumSwitchMapping$0[phase.ordinal()];
                        if (i6 == 1 || i6 == 2) {
                            rstvAuthViewModel.n(true);
                        } else if (i6 == 3) {
                            rstvAuthViewModel.k();
                        }
                        rstvAuthViewModel.q(null, "confirm", null);
                        break;
                    default:
                        int i7 = RstvAuthActivity.I;
                        ((RstvAuthViewModel) rstvAuthActivity.D()).l();
                        break;
                }
            }
        });
        O();
        View view = ((jm2) C()).d;
        da8 da8Var = new da8(this, 10);
        WeakHashMap weakHashMap = d7b.a;
        r6b.u(view, da8Var);
        p6b.c(((jm2) C()).d);
        getOnBackPressedDispatcher().a(this, new sd0(this, 9));
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMActivity
    public final Class H() {
        return RstvAuthViewModel.class;
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMActivity
    public final void J() {
        LiveEventBus.get(EventBusConfigKt.EVENT_USER_LOGIN_SUCCESS).observe(this, new k17(this, 10));
        final int i2 = 0;
        ((RstvAuthViewModel) D()).f2136h.observe(this, new va3(26, new Function1(this) { // from class: t19
            public final /* synthetic */ RstvAuthActivity b;

            {
                this.b = this;
            }

            /* JADX WARN: Code duplicated, block: B:33:0x00cc  */
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                boolean z;
                int i3 = i2;
                RstvAuthActivity rstvAuthActivity = this.b;
                switch (i3) {
                    case 0:
                        Integer num = (Integer) obj;
                        int i4 = RstvAuthActivity.I;
                        if (num != null) {
                            ((RstvAuthViewModel) rstvAuthActivity.D()).f2136h.setValue(null);
                            rea.j(rstvAuthActivity.getString(num.intValue()));
                        }
                        break;
                    default:
                        c cVar = (c) obj;
                        int i5 = RstvAuthActivity.I;
                        rstvAuthActivity.N(cVar.f);
                        RstvAuthViewModel.Phase phase = cVar.a;
                        int i6 = a.$EnumSwitchMapping$0[phase.ordinal()];
                        if (i6 == 1) {
                            rstvAuthActivity.finish();
                        } else if (i6 != 2) {
                            u19 u19Var = ((RstvAuthViewModel) rstvAuthActivity.D()).j;
                            String str = u19Var != null ? u19Var.e : null;
                            if (!Intrinsics.b(rstvAuthActivity.H, str)) {
                                rstvAuthActivity.H = str;
                                mv8 mv8VarF = com.bumptech.glide.a.c(rstvAuthActivity).f(rstvAuthActivity);
                                ImageView imageView = ((jm2) rstvAuthActivity.C()).I;
                                mv8VarF.getClass();
                                mv8VarF.l(new kv8(imageView));
                                ((jm2) rstvAuthActivity.C()).I.setImageResource(2131232355);
                                if (str != null) {
                                    Set set = x94.a;
                                    ImageView imageView2 = ((jm2) rstvAuthActivity.C()).I;
                                    imageView2.getClass();
                                    x94.m(str, imageView2, goa.e(12.0f), 2131232355, 2131232355, null, null, new Pair(Integer.valueOf(goa.e(48.0f)), Integer.valueOf(goa.e(48.0f))), false, false, false, null, 16224);
                                }
                            }
                            RstvPanelProfile rstvPanelProfile = cVar.e;
                            boolean z2 = cVar.g;
                            int i7 = cVar.d;
                            boolean z3 = cVar.c;
                            boolean z4 = rstvPanelProfile != null;
                            if (!z4 || z3) {
                                z = false;
                            } else {
                                String avatar = rstvPanelProfile != null ? rstvPanelProfile.getAvatar() : null;
                                if (avatar == null || StringsKt.V(avatar)) {
                                    z = false;
                                } else {
                                    z = true;
                                }
                            }
                            ProgressBar progressBar = ((jm2) rstvAuthActivity.C()).F;
                            progressBar.getClass();
                            progressBar.setVisibility(8);
                            LinearLayout linearLayout = ((jm2) rstvAuthActivity.C()).s;
                            linearLayout.getClass();
                            linearLayout.setVisibility(z4 ? 0 : 8);
                            ImageView imageView3 = ((jm2) rstvAuthActivity.C()).t;
                            imageView3.getClass();
                            imageView3.setVisibility(!z ? 4 : 0);
                            View view = ((jm2) rstvAuthActivity.C()).u;
                            view.getClass();
                            view.setVisibility(!z ? 0 : 8);
                            View view2 = ((jm2) rstvAuthActivity.C()).D;
                            view2.getClass();
                            view2.setVisibility(!z4 ? 0 : 8);
                            LinearLayout linearLayout2 = ((jm2) rstvAuthActivity.C()).r;
                            linearLayout2.getClass();
                            RstvAuthViewModel.Phase phase2 = RstvAuthViewModel.Phase.INVALID;
                            linearLayout2.setVisibility(phase != phase2 ? 0 : 8);
                            TextView textView = ((jm2) rstvAuthActivity.C()).E;
                            textView.getClass();
                            textView.setVisibility(z4 ? 0 : 8);
                            boolean z5 = phase == RstvAuthViewModel.Phase.LOADING;
                            View view3 = ((jm2) rstvAuthActivity.C()).H;
                            view3.getClass();
                            view3.setVisibility(z5 ? 0 : 8);
                            View view4 = ((jm2) rstvAuthActivity.C()).z;
                            view4.getClass();
                            view4.setVisibility(z5 ? 0 : 8);
                            TextView textView2 = ((jm2) rstvAuthActivity.C()).y;
                            textView2.getClass();
                            textView2.setVisibility(!z5 ? 0 : 8);
                            ((jm2) rstvAuthActivity.C()).E.setText(rstvPanelProfile != null ? rstvPanelProfile.getTitle() : null);
                            ((jm2) rstvAuthActivity.C()).y.setText(rstvPanelProfile != null ? rstvPanelProfile.getDescription() : null);
                            ((jm2) rstvAuthActivity.C()).q.setText(rstvPanelProfile != null ? rstvPanelProfile.getName() : null);
                            Pair pair = new Pair(cVar.b, rstvPanelProfile != null ? rstvPanelProfile.getAvatar() : null);
                            if (z && !Intrinsics.b(rstvAuthActivity.G, pair)) {
                                rstvAuthActivity.G = pair;
                                Set set2 = x94.a;
                                String avatar2 = rstvPanelProfile != null ? rstvPanelProfile.getAvatar() : null;
                                ImageView imageView4 = ((jm2) rstvAuthActivity.C()).t;
                                imageView4.getClass();
                                x94.c(avatar2, imageView4, null, null, null, false, false, false, null, 8188);
                            } else if (!z && rstvAuthActivity.G != null) {
                                rstvAuthActivity.G = null;
                                mv8 mv8VarF2 = com.bumptech.glide.a.c(rstvAuthActivity).f(rstvAuthActivity);
                                ImageView imageView5 = ((jm2) rstvAuthActivity.C()).t;
                                mv8VarF2.getClass();
                                mv8VarF2.l(new kv8(imageView5));
                                ((jm2) rstvAuthActivity.C()).t.setImageDrawable(null);
                            }
                            ((jm2) rstvAuthActivity.C()).K.setText(rstvPanelProfile != null ? rstvPanelProfile.getVipTitle() : null);
                            LinearLayout linearLayout3 = ((jm2) rstvAuthActivity.C()).J;
                            linearLayout3.getClass();
                            CharSequence text = ((jm2) rstvAuthActivity.C()).K.getText();
                            text.getClass();
                            linearLayout3.setVisibility(!StringsKt.V(text) ? 0 : 8);
                            TextView textView3 = ((jm2) rstvAuthActivity.C()).A;
                            textView3.getClass();
                            textView3.setVisibility(z3 ? 0 : 8);
                            View view5 = ((jm2) rstvAuthActivity.C()).B;
                            view5.getClass();
                            view5.setVisibility(z3 ? 0 : 8);
                            TextView textView4 = ((jm2) rstvAuthActivity.C()).C;
                            textView4.getClass();
                            textView4.setVisibility(i7 != 0 ? 0 : 8);
                            if (i7 != 0) {
                                ((jm2) rstvAuthActivity.C()).C.setText(i7);
                            }
                            FrameLayout frameLayout = ((jm2) rstvAuthActivity.C()).x;
                            frameLayout.getClass();
                            frameLayout.setVisibility(phase == phase2 ? 8 : 0);
                            ((jm2) rstvAuthActivity.C()).w.setContentDescription(rstvAuthActivity.getString(R.string.rstv_auth_confirm));
                            ((jm2) rstvAuthActivity.C()).w.setEnabled(!z2);
                            ((jm2) rstvAuthActivity.C()).x.setBackgroundResource(z2 ? R.drawable.bg_rs_fills_brand_disabled_corner24 : R.drawable.bg_rs_fills_brand_default_corner24);
                            ((jm2) rstvAuthActivity.C()).w.setTextColor(pq1.getColor(rstvAuthActivity, z2 ? R.color.rs_texticon_fixed_disabled : R.color.rs_texticon_fixed_primary));
                            ((jm2) rstvAuthActivity.C()).w.setText(rstvAuthActivity.getString(R.string.rstv_auth_confirm));
                        } else {
                            rstvAuthActivity.K();
                        }
                        break;
                }
                return Unit.a;
            }
        }));
        final int i3 = 1;
        ((RstvAuthViewModel) D()).g.observe(this, new va3(26, new Function1(this) { // from class: t19
            public final /* synthetic */ RstvAuthActivity b;

            {
                this.b = this;
            }

            /* JADX WARN: Code duplicated, block: B:33:0x00cc  */
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                boolean z;
                int i4 = i3;
                RstvAuthActivity rstvAuthActivity = this.b;
                switch (i4) {
                    case 0:
                        Integer num = (Integer) obj;
                        int i5 = RstvAuthActivity.I;
                        if (num != null) {
                            ((RstvAuthViewModel) rstvAuthActivity.D()).f2136h.setValue(null);
                            rea.j(rstvAuthActivity.getString(num.intValue()));
                        }
                        break;
                    default:
                        c cVar = (c) obj;
                        int i6 = RstvAuthActivity.I;
                        rstvAuthActivity.N(cVar.f);
                        RstvAuthViewModel.Phase phase = cVar.a;
                        int i7 = a.$EnumSwitchMapping$0[phase.ordinal()];
                        if (i7 == 1) {
                            rstvAuthActivity.finish();
                        } else if (i7 != 2) {
                            u19 u19Var = ((RstvAuthViewModel) rstvAuthActivity.D()).j;
                            String str = u19Var != null ? u19Var.e : null;
                            if (!Intrinsics.b(rstvAuthActivity.H, str)) {
                                rstvAuthActivity.H = str;
                                mv8 mv8VarF = com.bumptech.glide.a.c(rstvAuthActivity).f(rstvAuthActivity);
                                ImageView imageView = ((jm2) rstvAuthActivity.C()).I;
                                mv8VarF.getClass();
                                mv8VarF.l(new kv8(imageView));
                                ((jm2) rstvAuthActivity.C()).I.setImageResource(2131232355);
                                if (str != null) {
                                    Set set = x94.a;
                                    ImageView imageView2 = ((jm2) rstvAuthActivity.C()).I;
                                    imageView2.getClass();
                                    x94.m(str, imageView2, goa.e(12.0f), 2131232355, 2131232355, null, null, new Pair(Integer.valueOf(goa.e(48.0f)), Integer.valueOf(goa.e(48.0f))), false, false, false, null, 16224);
                                }
                            }
                            RstvPanelProfile rstvPanelProfile = cVar.e;
                            boolean z2 = cVar.g;
                            int i8 = cVar.d;
                            boolean z3 = cVar.c;
                            boolean z4 = rstvPanelProfile != null;
                            if (!z4 || z3) {
                                z = false;
                            } else {
                                String avatar = rstvPanelProfile != null ? rstvPanelProfile.getAvatar() : null;
                                if (avatar == null || StringsKt.V(avatar)) {
                                    z = false;
                                } else {
                                    z = true;
                                }
                            }
                            ProgressBar progressBar = ((jm2) rstvAuthActivity.C()).F;
                            progressBar.getClass();
                            progressBar.setVisibility(8);
                            LinearLayout linearLayout = ((jm2) rstvAuthActivity.C()).s;
                            linearLayout.getClass();
                            linearLayout.setVisibility(z4 ? 0 : 8);
                            ImageView imageView3 = ((jm2) rstvAuthActivity.C()).t;
                            imageView3.getClass();
                            imageView3.setVisibility(!z ? 4 : 0);
                            View view = ((jm2) rstvAuthActivity.C()).u;
                            view.getClass();
                            view.setVisibility(!z ? 0 : 8);
                            View view2 = ((jm2) rstvAuthActivity.C()).D;
                            view2.getClass();
                            view2.setVisibility(!z4 ? 0 : 8);
                            LinearLayout linearLayout2 = ((jm2) rstvAuthActivity.C()).r;
                            linearLayout2.getClass();
                            RstvAuthViewModel.Phase phase2 = RstvAuthViewModel.Phase.INVALID;
                            linearLayout2.setVisibility(phase != phase2 ? 0 : 8);
                            TextView textView = ((jm2) rstvAuthActivity.C()).E;
                            textView.getClass();
                            textView.setVisibility(z4 ? 0 : 8);
                            boolean z5 = phase == RstvAuthViewModel.Phase.LOADING;
                            View view3 = ((jm2) rstvAuthActivity.C()).H;
                            view3.getClass();
                            view3.setVisibility(z5 ? 0 : 8);
                            View view4 = ((jm2) rstvAuthActivity.C()).z;
                            view4.getClass();
                            view4.setVisibility(z5 ? 0 : 8);
                            TextView textView2 = ((jm2) rstvAuthActivity.C()).y;
                            textView2.getClass();
                            textView2.setVisibility(!z5 ? 0 : 8);
                            ((jm2) rstvAuthActivity.C()).E.setText(rstvPanelProfile != null ? rstvPanelProfile.getTitle() : null);
                            ((jm2) rstvAuthActivity.C()).y.setText(rstvPanelProfile != null ? rstvPanelProfile.getDescription() : null);
                            ((jm2) rstvAuthActivity.C()).q.setText(rstvPanelProfile != null ? rstvPanelProfile.getName() : null);
                            Pair pair = new Pair(cVar.b, rstvPanelProfile != null ? rstvPanelProfile.getAvatar() : null);
                            if (z && !Intrinsics.b(rstvAuthActivity.G, pair)) {
                                rstvAuthActivity.G = pair;
                                Set set2 = x94.a;
                                String avatar2 = rstvPanelProfile != null ? rstvPanelProfile.getAvatar() : null;
                                ImageView imageView4 = ((jm2) rstvAuthActivity.C()).t;
                                imageView4.getClass();
                                x94.c(avatar2, imageView4, null, null, null, false, false, false, null, 8188);
                            } else if (!z && rstvAuthActivity.G != null) {
                                rstvAuthActivity.G = null;
                                mv8 mv8VarF2 = com.bumptech.glide.a.c(rstvAuthActivity).f(rstvAuthActivity);
                                ImageView imageView5 = ((jm2) rstvAuthActivity.C()).t;
                                mv8VarF2.getClass();
                                mv8VarF2.l(new kv8(imageView5));
                                ((jm2) rstvAuthActivity.C()).t.setImageDrawable(null);
                            }
                            ((jm2) rstvAuthActivity.C()).K.setText(rstvPanelProfile != null ? rstvPanelProfile.getVipTitle() : null);
                            LinearLayout linearLayout3 = ((jm2) rstvAuthActivity.C()).J;
                            linearLayout3.getClass();
                            CharSequence text = ((jm2) rstvAuthActivity.C()).K.getText();
                            text.getClass();
                            linearLayout3.setVisibility(!StringsKt.V(text) ? 0 : 8);
                            TextView textView3 = ((jm2) rstvAuthActivity.C()).A;
                            textView3.getClass();
                            textView3.setVisibility(z3 ? 0 : 8);
                            View view5 = ((jm2) rstvAuthActivity.C()).B;
                            view5.getClass();
                            view5.setVisibility(z3 ? 0 : 8);
                            TextView textView4 = ((jm2) rstvAuthActivity.C()).C;
                            textView4.getClass();
                            textView4.setVisibility(i8 != 0 ? 0 : 8);
                            if (i8 != 0) {
                                ((jm2) rstvAuthActivity.C()).C.setText(i8);
                            }
                            FrameLayout frameLayout = ((jm2) rstvAuthActivity.C()).x;
                            frameLayout.getClass();
                            frameLayout.setVisibility(phase == phase2 ? 8 : 0);
                            ((jm2) rstvAuthActivity.C()).w.setContentDescription(rstvAuthActivity.getString(R.string.rstv_auth_confirm));
                            ((jm2) rstvAuthActivity.C()).w.setEnabled(!z2);
                            ((jm2) rstvAuthActivity.C()).x.setBackgroundResource(z2 ? R.drawable.bg_rs_fills_brand_disabled_corner24 : R.drawable.bg_rs_fills_brand_default_corner24);
                            ((jm2) rstvAuthActivity.C()).w.setTextColor(pq1.getColor(rstvAuthActivity, z2 ? R.color.rs_texticon_fixed_disabled : R.color.rs_texticon_fixed_primary));
                            ((jm2) rstvAuthActivity.C()).w.setText(rstvAuthActivity.getString(R.string.rstv_auth_confirm));
                        } else {
                            rstvAuthActivity.K();
                        }
                        break;
                }
                return Unit.a;
            }
        }));
    }

    /* JADX WARN: Code duplicated, block: B:28:0x005e  */
    public final void K() {
        u19 u19Var;
        if (this.F || isFinishing() || isDestroyed() || !getLifecycle().b().isAtLeast(Lifecycle$State.RESUMED)) {
            return;
        }
        WeakReference weakReference = g.q;
        if (jna.I()) {
            return;
        }
        RstvAuthViewModel rstvAuthViewModel = (RstvAuthViewModel) D();
        c cVar = (c) rstvAuthViewModel.g.getValue();
        Uri uriBuild = null;
        if ((cVar != null ? cVar.a : null) == RstvAuthViewModel.Phase.RETURNING && (u19Var = rstvAuthViewModel.j) != null) {
            rstvAuthViewModel.r(rstvAuthViewModel.q, rstvAuthViewModel.p);
            String str = rstvAuthViewModel.p;
            int i2 = rstvAuthViewModel.q;
            if (i2 != 0) {
                if (i2 != 1 && i2 != 3) {
                    i2 = 2;
                }
            } else if (str == null || StringsKt.V(str)) {
                i2 = 2;
            } else {
                i2 = 0;
            }
            Uri.Builder builderAppendQueryParameter = Uri.parse(u19Var.d).buildUpon().appendQueryParameter("state", u19Var.a).appendQueryParameter("code", String.valueOf(i2));
            if (i2 == 0) {
                builderAppendQueryParameter.appendQueryParameter(SaveAccountLinkingTokenRequest.TOKEN_TYPE_AUTH_CODE, str);
            }
            uriBuild = builderAppendQueryParameter.build();
            uriBuild.getClass();
        }
        if (uriBuild == null) {
            return;
        }
        this.F = true;
        try {
            Intent intent = new Intent("android.intent.action.VIEW", uriBuild);
            intent.setPackage("com.reelshortllc.app.android.victor");
            startActivity(intent);
        } catch (SecurityException unused) {
            L();
        } catch (ActivityNotFoundException unused2) {
            L();
        } finally {
            ((RstvAuthViewModel) D()).m();
            finish();
            this.F = false;
        }
    }

    public final void L() {
        try {
            try {
                startActivity(new Intent("android.intent.action.VIEW", Uri.parse("market://details?id=com.reelshortllc.app.android.victor")).setPackage("com.android.vending"));
            } catch (ActivityNotFoundException | SecurityException unused) {
                startActivity(new Intent("android.intent.action.VIEW", Uri.parse("https://play.google.com/store/apps/details?id=com.reelshortllc.app.android.victor")));
            }
        } catch (ActivityNotFoundException | SecurityException unused2) {
        }
    }

    public final void M() {
        if (isFinishing() || isDestroyed() || !hasWindowFocus() || !getLifecycle().b().isAtLeast(Lifecycle$State.RESUMED)) {
            return;
        }
        WeakReference weakReference = g.q;
        if (jna.I()) {
            return;
        }
        RstvAuthViewModel rstvAuthViewModel = (RstvAuthViewModel) D();
        if (!rstvAuthViewModel.l || rstvAuthViewModel.s) {
            return;
        }
        c cVar = (c) rstvAuthViewModel.g.getValue();
        if ((cVar != null ? cVar.a : null) == RstvAuthViewModel.Phase.FINISHED) {
            return;
        }
        rstvAuthViewModel.s = true;
        rstvAuthViewModel.q(null, "show", null);
    }

    public final void N(boolean z) {
        if (z && !isFinishing() && !isDestroyed() && getLifecycle().b().isAtLeast(Lifecycle$State.RESUMED)) {
            WeakReference weakReference = g.q;
            if (!jna.I()) {
                xw5 xw5Var = this.E;
                if (xw5Var == null) {
                    xw5Var = new xw5(this);
                    xw5Var.f4597i = new u58(this, 14);
                    this.E = xw5Var;
                }
                if (xw5Var.isShowing()) {
                    return;
                }
                xw5Var.show();
                return;
            }
        }
        xw5 xw5Var2 = this.E;
        if (xw5Var2 != null) {
            xw5Var2.dismiss();
        }
    }

    public final void O() {
        ScrollView scrollView = ((jm2) C()).G;
        ViewGroup.LayoutParams layoutParams = ((jm2) C()).G.getLayoutParams();
        int i2 = getResources().getDisplayMetrics().widthPixels;
        int iE = goa.e(480.0f);
        if (i2 > iE) {
            i2 = iE;
        }
        layoutParams.width = i2;
        scrollView.setLayoutParams(layoutParams);
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.CommonActivity, androidx.appcompat.app.AppCompatActivity, androidx.activity.ComponentActivity, android.app.Activity, android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) {
        configuration.getClass();
        super.onConfigurationChanged(configuration);
        O();
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.CommonActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() {
        xw5 xw5Var = this.E;
        if (xw5Var != null) {
            xw5Var.dismiss();
        }
        this.E = null;
        super.onDestroy();
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public final void onNewIntent(Intent intent) {
        intent.getClass();
        super.onNewIntent(intent);
        String stringExtra = intent.getStringExtra("rstv_authorization_request");
        if (stringExtra == null) {
            return;
        }
        setIntent(intent);
        ((RstvAuthViewModel) D()).o(stringExtra);
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.CommonActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onPause() {
        xw5 xw5Var = this.E;
        if (xw5Var != null) {
            xw5Var.dismiss();
        }
        super.onPause();
        ((RstvAuthViewModel) D()).g("main_scene", "signin_rstv");
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onPostResume() {
        super.onPostResume();
        ((RstvAuthViewModel) D()).p();
        getWindow().getDecorView().post(new s19(this, 0));
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.CommonActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onResume() {
        super.onResume();
        com.newleaf.app.android.victor.base.mvvm.a.f(D(), "main_scene", "signin_rstv", this.D, null, false, null, null, 120);
        lt8.a.s1("signin_rstv");
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onStop() {
        super.onStop();
        getWindow().getDecorView().post(new s19(this, 1));
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public final void onWindowFocusChanged(boolean z) {
        super.onWindowFocusChanged(z);
        if (z) {
            M();
        }
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.CommonActivity
    public final void w() {
        rv mtbVar;
        abc.H(getWindow(), false);
        Window window = getWindow();
        qp9 qp9Var = new qp9(getWindow().getDecorView());
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 30) {
            mtbVar = new ntb(window, qp9Var);
        } else {
            mtbVar = i2 >= 26 ? new mtb(window, qp9Var) : new ltb(window, qp9Var);
        }
        mtbVar.k0(false);
        mtbVar.j0(false);
    }
}
