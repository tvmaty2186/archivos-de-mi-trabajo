package com.newleaf.app.android.victor.login.phone;

import android.content.Intent;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatEditText;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.login.phone.common.BasePhoneLoginActivity;
import com.newleaf.app.android.victor.login.phone.viewmodel.b;
import defpackage.fb;
import defpackage.goa;
import defpackage.mm0;
import defpackage.nm0;
import defpackage.u6;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/newleaf/app/android/victor/login/phone/BindPhoneActivity;", "Lcom/newleaf/app/android/victor/login/phone/common/BasePhoneLoginActivity;", "Lu6;", "Lcom/newleaf/app/android/victor/login/phone/viewmodel/b;", "<init>", "()V", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class BindPhoneActivity extends BasePhoneLoginActivity<u6, b> {
    public static final /* synthetic */ int I = 0;
    public final String H = "phone_setting";

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMActivity
    public final int B() {
        return 0;
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMActivity
    public final int E() {
        return R.layout.activity_bind_phone;
    }

    @Override // com.newleaf.app.android.victor.login.phone.common.BasePhoneLoginActivity, com.newleaf.app.android.victor.base.mvvm.BaseVMActivity
    public final void F() {
        super.F();
        b bVar = (b) D();
        Intent intent = getIntent();
        bVar.t = intent != null ? intent.getIntExtra("page_type", 1) : 1;
    }

    @Override // com.newleaf.app.android.victor.login.phone.common.BasePhoneLoginActivity, com.newleaf.app.android.victor.base.mvvm.BaseVMActivity
    public final void G() {
        super.G();
        u6 u6Var = (u6) C();
        if (((b) D()).t == 2) {
            ((u6) C()).E.setText(getString(R.string.change_phone_number));
        } else {
            ((u6) C()).E.setText(getString(R.string.link_phone_number));
        }
        goa.n(new mm0(this, 0), u6Var.y);
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMActivity
    public final Class H() {
        return b.class;
    }

    @Override // com.newleaf.app.android.victor.login.phone.common.BasePhoneLoginActivity, com.newleaf.app.android.victor.base.mvvm.BaseVMActivity
    public final void J() {
        super.J();
        ((b) D()).s.observe(this, new fb(9, new nm0(this, 0)));
        ((b) D()).f2135i.observe(this, new fb(9, new nm0(this, 1)));
    }

    @Override // com.newleaf.app.android.victor.login.phone.common.BasePhoneLoginActivity
    public final TextView K() {
        TextView textView = ((u6) C()).y;
        textView.getClass();
        return textView;
    }

    @Override // com.newleaf.app.android.victor.login.phone.common.BasePhoneLoginActivity
    public final TextView M() {
        TextView textView = ((u6) C()).x;
        textView.getClass();
        return textView;
    }

    @Override // com.newleaf.app.android.victor.login.phone.common.BasePhoneLoginActivity
    public final ImageView N() {
        ImageView imageView = ((u6) C()).u;
        imageView.getClass();
        return imageView;
    }

    @Override // com.newleaf.app.android.victor.login.phone.common.BasePhoneLoginActivity
    public final TextView O() {
        TextView textView = ((u6) C()).z;
        textView.getClass();
        return textView;
    }

    @Override // com.newleaf.app.android.victor.login.phone.common.BasePhoneLoginActivity
    public final ImageView P() {
        ImageView imageView = ((u6) C()).v;
        imageView.getClass();
        return imageView;
    }

    @Override // com.newleaf.app.android.victor.login.phone.common.BasePhoneLoginActivity
    /* JADX INFO: renamed from: R, reason: from getter */
    public final String getH() {
        return this.H;
    }

    @Override // com.newleaf.app.android.victor.login.phone.common.BasePhoneLoginActivity
    public final String T() {
        return ((b) D()).t == 2 ? "change_phone" : "binding";
    }

    @Override // com.newleaf.app.android.victor.login.phone.common.BasePhoneLoginActivity
    public final ConstraintLayout V() {
        ConstraintLayout constraintLayout = ((u6) C()).q;
        constraintLayout.getClass();
        return constraintLayout;
    }

    @Override // com.newleaf.app.android.victor.login.phone.common.BasePhoneLoginActivity
    public final AppCompatEditText W() {
        AppCompatEditText appCompatEditText = ((u6) C()).s;
        appCompatEditText.getClass();
        return appCompatEditText;
    }

    @Override // com.newleaf.app.android.victor.login.phone.common.BasePhoneLoginActivity
    public final ConstraintLayout X() {
        ConstraintLayout constraintLayout = ((u6) C()).r;
        constraintLayout.getClass();
        return constraintLayout;
    }

    @Override // com.newleaf.app.android.victor.login.phone.common.BasePhoneLoginActivity
    public final AppCompatEditText Y() {
        AppCompatEditText appCompatEditText = ((u6) C()).t;
        appCompatEditText.getClass();
        return appCompatEditText;
    }

    @Override // com.newleaf.app.android.victor.login.phone.common.BasePhoneLoginActivity
    public final TextView Z() {
        TextView textView = ((u6) C()).A;
        textView.getClass();
        return textView;
    }

    @Override // com.newleaf.app.android.victor.login.phone.common.BasePhoneLoginActivity
    public final TextView a0() {
        TextView textView = ((u6) C()).C;
        textView.getClass();
        return textView;
    }
}
