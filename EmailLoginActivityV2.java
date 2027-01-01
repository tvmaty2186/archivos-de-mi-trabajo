package com.newleaf.app.android.victor.login.email.v2;

import android.graphics.Color;
import android.graphics.Rect;
import android.view.MotionEvent;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatEditText;
import com.jeremyliao.liveeventbus.LiveEventBus;
import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.base.mvvm.BaseVMActivity;
import com.newleaf.app.android.victor.config.EventBusConfigKt;
import com.newleaf.app.android.victor.login.email.FieldState;
import defpackage.de2;
import defpackage.fb;
import defpackage.goa;
import defpackage.gr1;
import defpackage.l2c;
import defpackage.ld2;
import defpackage.lt8;
import defpackage.pq1;
import defpackage.q63;
import defpackage.r63;
import defpackage.r7;
import defpackage.s63;
import defpackage.t63;
import defpackage.w34;
import defpackage.w69;
import defpackage.xa;
import defpackage.yzb;
import java.util.Arrays;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.ranges.IntRange;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/newleaf/app/android/victor/login/email/v2/EmailLoginActivityV2;", "Lcom/newleaf/app/android/victor/base/mvvm/BaseVMActivity;", "Lr7;", "Lcom/newleaf/app/android/victor/login/email/e;", "<init>", "()V", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class EmailLoginActivityV2 extends BaseVMActivity<r7, com.newleaf.app.android.victor.login.email.e> {
    public static final /* synthetic */ int F = 0;
    public final Lazy E;

    public EmailLoginActivityV2() {
        super(0);
        this.E = kotlin.a.b(new q63(this, 0));
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMActivity
    public final int B() {
        return 0;
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMActivity
    public final int E() {
        return R.layout.activity_email_login_v2;
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMActivity
    public final void F() {
        com.newleaf.app.android.victor.login.email.e eVar = (com.newleaf.app.android.victor.login.email.e) D();
        String str = this.D;
        str.getClass();
        eVar.f2128h = str;
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMActivity
    public final void G() {
        new w69(this, new r63(this, 0));
        r7 r7Var = (r7) C();
        AppCompatEditText appCompatEditText = r7Var.s;
        appCompatEditText.postDelayed(new ld2(5, r7Var, this), 200L);
        View view = r7Var.q;
        view.getClass();
        yzb.J(view);
        w34.l(appCompatEditText);
        w34.m(appCompatEditText);
        String string = getString(R.string.email_create_account_subtitle);
        string.getClass();
        int i2 = 1;
        String str = String.format(string, Arrays.copyOf(new Object[]{((com.newleaf.app.android.victor.login.email.e) D()).k}, 1));
        int iT = StringsKt.T(str, ((com.newleaf.app.android.victor.login.email.e) D()).k, 0, false, 6);
        int length = ((com.newleaf.app.android.victor.login.email.e) D()).k.length() + iT;
        TextView textView = r7Var.A;
        CharSequence charSequenceV = str;
        if (iT != -1) {
            charSequenceV = w34.V(str, new IntRange(iT, length, 1), Color.parseColor("#FFB629"));
        }
        textView.setText(charSequenceV);
        goa.n(new q63(this, 1), r7Var.t);
        goa.n(new c(this, i2), r7Var.w);
        goa.n(new q63(this, 2), r7Var.z);
        goa.n(new gr1(20, r7Var, this), r7Var.u);
        appCompatEditText.setOnFocusChangeListener(new s63(0, this, r7Var));
        appCompatEditText.addTextChangedListener(new de2(3, this, r7Var));
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMActivity
    public final Class H() {
        return com.newleaf.app.android.victor.login.email.e.class;
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMActivity
    public final void J() {
        ((com.newleaf.app.android.victor.login.email.e) D()).g.observe(this, new fb(29, new r63(this, 1)));
        ((com.newleaf.app.android.victor.login.email.e) D()).m.observe(this, new fb(29, new r63(this, 2)));
        LiveEventBus.get(EventBusConfigKt.EVENT_USER_LOGIN_SUCCESS).observe(this, new xa(this, 15));
    }

    public final void K(View view, TextView textView, FieldState fieldState) {
        int i2 = t63.$EnumSwitchMapping$1[fieldState.ordinal()];
        if (i2 == 1) {
            view.setSelected(false);
            view.setPressed(false);
            textView.setText(getString(R.string.email_password_rules));
            textView.setTextColor(pq1.getColor(this, R.color.texticon_tertiary));
            textView.setVisibility(8);
            return;
        }
        if (i2 == 2) {
            view.setPressed(false);
            view.setSelected(true);
            textView.setText(getString(R.string.email_password_rules));
            textView.setTextColor(pq1.getColor(this, R.color.texticon_tertiary));
            textView.setVisibility(8);
            return;
        }
        if (i2 != 3) {
            l2c.g();
            return;
        }
        view.setSelected(false);
        view.setPressed(true);
        textView.setText(getString(R.string.email_password_rules));
        textView.setTextColor(pq1.getColor(this, R.color.texticon_brand_normal));
        textView.setVisibility(0);
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (motionEvent != null && motionEvent.getAction() == 0) {
            View currentFocus = getCurrentFocus();
            if (currentFocus instanceof EditText) {
                Rect rect = new Rect();
                EditText editText = (EditText) currentFocus;
                editText.getGlobalVisibleRect(rect);
                if (!rect.contains((int) motionEvent.getRawX(), (int) motionEvent.getRawY())) {
                    editText.clearFocus();
                    Object systemService = getSystemService("input_method");
                    InputMethodManager inputMethodManager = systemService instanceof InputMethodManager ? (InputMethodManager) systemService : null;
                    if (inputMethodManager != null) {
                        inputMethodManager.hideSoftInputFromWindow(editText.getWindowToken(), 0);
                    }
                }
            }
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.CommonActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onPause() {
        super.onPause();
        ((com.newleaf.app.android.victor.login.email.e) D()).g("main_scene", ((com.newleaf.app.android.victor.login.email.e) D()).l);
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.CommonActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onResume() {
        super.onResume();
        com.newleaf.app.android.victor.base.mvvm.a.f(D(), "main_scene", ((com.newleaf.app.android.victor.login.email.e) D()).l, this.D, null, false, null, null, 120);
        lt8.a.s1(((com.newleaf.app.android.victor.login.email.e) D()).l);
    }
}
