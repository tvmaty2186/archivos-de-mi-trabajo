package com.newleaf.app.android.victor.login.email.v2;

import android.graphics.Rect;
import android.view.MotionEvent;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import androidx.appcompat.widget.AppCompatEditText;
import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.base.mvvm.BaseVMActivity;
import defpackage.f0;
import defpackage.goa;
import defpackage.h63;
import defpackage.ld2;
import defpackage.lt8;
import defpackage.r93;
import defpackage.s93;
import defpackage.u93;
import defpackage.ul0;
import defpackage.w34;
import defpackage.w69;
import defpackage.w7;
import defpackage.yzb;
import kotlin.Lazy;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/newleaf/app/android/victor/login/email/v2/EnterEmailActivity;", "Lcom/newleaf/app/android/victor/base/mvvm/BaseVMActivity;", "Lw7;", "Lu93;", "<init>", "()V", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class EnterEmailActivity extends BaseVMActivity<w7, u93> {
    public static final /* synthetic */ int F = 0;
    public final Lazy E;

    public EnterEmailActivity() {
        super(0);
        this.E = kotlin.a.b(new r93(this, 0));
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMActivity
    public final int B() {
        return 0;
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMActivity
    public final int E() {
        return R.layout.activity_enter_email_layout;
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMActivity
    public final void G() {
        new w69(this, new s93(this, 0));
        w7 w7Var = (w7) C();
        AppCompatEditText appCompatEditText = w7Var.r;
        appCompatEditText.postDelayed(new ld2(7, w7Var, this), 200L);
        View view = w7Var.q;
        view.getClass();
        yzb.J(view);
        w34.l(appCompatEditText);
        w34.m(appCompatEditText);
        goa.n(new r93(this, 1), w7Var.s);
        goa.n(new a(w7Var, this, 1), w7Var.w);
        appCompatEditText.setOnFocusChangeListener(new ul0(w7Var, 1));
        goa.a(appCompatEditText, new h63(3, w7Var, this));
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMActivity
    public final Class H() {
        return u93.class;
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMActivity
    public final void J() {
        ((u93) D()).g.observe(this, new f0(24, new s93(this, 1)));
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
        ((u93) D()).g("main_scene", "email_login");
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.CommonActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onResume() {
        super.onResume();
        com.newleaf.app.android.victor.base.mvvm.a.f(D(), "main_scene", "email_login", this.D, null, false, null, null, 120);
        lt8.a.s1("email_login");
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMActivity
    public final void F() {
    }
}
