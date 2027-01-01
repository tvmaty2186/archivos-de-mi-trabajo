package com.newleaf.app.android.victor.login.phone.common;

import android.content.Intent;
import android.graphics.Rect;
import android.os.Bundle;
import android.text.Editable;
import android.text.InputFilter;
import android.view.MotionEvent;
import android.view.View;
import android.view.Window;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatEditText;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.base.mvvm.BaseVMActivity;
import com.newleaf.app.android.victor.bean.OtpPhoneLoginConfig;
import com.newleaf.app.android.victor.login.phone.bean.InputState;
import com.newleaf.app.android.victor.login.phone.bean.PhoneLoginState;
import com.newleaf.app.android.victor.login.phone.common.BasePhoneLoginActivity;
import com.newleaf.app.android.victor.login.phone.viewmodel.a;
import com.newleaf.app.android.victor.manager.k;
import defpackage.bg0;
import defpackage.d7b;
import defpackage.ez9;
import defpackage.fb;
import defpackage.goa;
import defpackage.ktb;
import defpackage.lt8;
import defpackage.mo9;
import defpackage.rv;
import defpackage.s6b;
import defpackage.w7b;
import defpackage.yf0;
import defpackage.z4;
import defpackage.zf0;
import java.util.WeakHashMap;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b&\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u0001*\b\b\u0001\u0010\u0004*\u00020\u00032\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0005B\u0007¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/newleaf/app/android/victor/login/phone/common/BasePhoneLoginActivity;", "Lw7b;", "B", "Lcom/newleaf/app/android/victor/login/phone/viewmodel/a;", "VM", "Lcom/newleaf/app/android/victor/base/mvvm/BaseVMActivity;", "<init>", "()V", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class BasePhoneLoginActivity<B extends w7b, VM extends a> extends BaseVMActivity<B, VM> {
    public static final /* synthetic */ int G = 0;
    public final Lazy E;
    public final Lazy F;

    public BasePhoneLoginActivity() {
        super(0);
        this.E = kotlin.a.b(new zf0(this, 0));
        this.F = kotlin.a.b(new zf0(this, 1));
    }

    public static void c0(View view, InputState inputState) {
        inputState.getClass();
        int i2 = bg0.$EnumSwitchMapping$2[inputState.ordinal()];
        if (i2 == 1) {
            view.setSelected(true);
            view.setActivated(false);
        } else if (i2 != 2) {
            view.setSelected(false);
            view.setActivated(false);
        } else {
            view.setSelected(false);
            view.setActivated(true);
        }
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMActivity
    public void F() {
        String stringExtra;
        String stringExtra2;
        ((a) D()).p = k.k.j;
        a aVar = (a) D();
        String str = this.D;
        str.getClass();
        aVar.m = str;
        a aVar2 = (a) D();
        Intent intent = getIntent();
        if (intent == null || (stringExtra = intent.getStringExtra("userScene")) == null) {
            stringExtra = "other";
        }
        aVar2.o = stringExtra;
        a aVar3 = (a) D();
        Intent intent2 = getIntent();
        if (intent2 == null || (stringExtra2 = intent2.getStringExtra("sceneName")) == null) {
            stringExtra2 = "main_scene";
        }
        aVar3.n = stringExtra2;
    }

    /* JADX WARN: Code duplicated, block: B:33:0x0070  */
    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMActivity
    public void G() {
        int iIntValue;
        Integer phone_number_length;
        String phone_dial_code;
        TextView textViewO = O();
        if (textViewO != null) {
            OtpPhoneLoginConfig otpPhoneLoginConfig = ((a) D()).p;
            String string = (otpPhoneLoginConfig == null || (phone_dial_code = otpPhoneLoginConfig.getPhone_dial_code()) == null) ? null : StringsKt.x0(phone_dial_code).toString();
            if (string == null) {
                string = "";
            }
            textViewO.setText(string);
        }
        ImageView imageViewN = N();
        if (imageViewN != null) {
            imageViewN.setVisibility(8);
        }
        AppCompatEditText appCompatEditTextY = Y();
        final int i2 = 0;
        if (appCompatEditTextY != null) {
            a aVar = (a) D();
            String strQ = Q();
            OtpPhoneLoginConfig otpPhoneLoginConfig2 = aVar.p;
            if (otpPhoneLoginConfig2 == null || (phone_number_length = otpPhoneLoginConfig2.getPhone_number_length()) == null) {
                iIntValue = 0;
            } else {
                String phone_dial_code2 = otpPhoneLoginConfig2.getPhone_dial_code();
                if (!Intrinsics.b(strQ, phone_dial_code2 != null ? StringsKt.x0(phone_dial_code2).toString() : null)) {
                    phone_number_length = null;
                }
                if (phone_number_length != null) {
                    iIntValue = phone_number_length.intValue();
                } else {
                    iIntValue = 0;
                }
            }
            appCompatEditTextY.setFilters(iIntValue > 0 ? new InputFilter.LengthFilter[]{new InputFilter.LengthFilter(iIntValue)} : new InputFilter[0]);
            Editable text = appCompatEditTextY.getText();
            String string2 = text != null ? text.toString() : null;
            String str = string2 != null ? string2 : "";
            if (iIntValue > 0 && str.length() > iIntValue) {
                appCompatEditTextY.setText(ez9.K(iIntValue, str));
                Editable text2 = appCompatEditTextY.getText();
                appCompatEditTextY.setSelection(text2 != null ? text2.length() : 0);
            }
        }
        ImageView imageViewP = P();
        if (imageViewP != null) {
            goa.n(new zf0(this, 2), imageViewP);
        }
        AppCompatEditText appCompatEditTextY2 = Y();
        if (appCompatEditTextY2 != null) {
            appCompatEditTextY2.postDelayed(new z4(this, 22), 200L);
        }
        ConstraintLayout constraintLayoutX = X();
        if (constraintLayoutX != null) {
            goa.n(new zf0(this, 3), constraintLayoutX);
        }
        ConstraintLayout constraintLayoutV = V();
        if (constraintLayoutV != null) {
            goa.n(new zf0(this, 4), constraintLayoutV);
        }
        TextView textViewA0 = a0();
        if (textViewA0 != null) {
            goa.n(new zf0(this, 5), textViewA0);
        }
        AppCompatEditText appCompatEditTextY3 = Y();
        if (appCompatEditTextY3 != null) {
            appCompatEditTextY3.setOnFocusChangeListener(new View.OnFocusChangeListener(this) { // from class: ag0
                public final /* synthetic */ BasePhoneLoginActivity b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnFocusChangeListener
                public final void onFocusChange(View view, boolean z) {
                    int i3 = i2;
                    BasePhoneLoginActivity basePhoneLoginActivity = this.b;
                    switch (i3) {
                        case 0:
                            int i4 = BasePhoneLoginActivity.G;
                            if (!z) {
                                String strS = basePhoneLoginActivity.S();
                                if (strS == null || strS.length() <= 0 || ((a) basePhoneLoginActivity.D()).m(basePhoneLoginActivity.Q(), strS)) {
                                    ConstraintLayout constraintLayoutX2 = basePhoneLoginActivity.X();
                                    if (constraintLayoutX2 != null) {
                                        BasePhoneLoginActivity.c0(constraintLayoutX2, InputState.NORMAL);
                                    }
                                } else {
                                    ((a) basePhoneLoginActivity.D()).k.setValue(PhoneLoginState.PHONE_ERROR);
                                }
                            } else {
                                ConstraintLayout constraintLayoutX3 = basePhoneLoginActivity.X();
                                if (constraintLayoutX3 != null) {
                                    BasePhoneLoginActivity.c0(constraintLayoutX3, InputState.FOCUSED);
                                }
                            }
                            break;
                        default:
                            int i5 = BasePhoneLoginActivity.G;
                            ConstraintLayout constraintLayoutV2 = basePhoneLoginActivity.V();
                            if (constraintLayoutV2 != null) {
                                BasePhoneLoginActivity.c0(constraintLayoutV2, z ? InputState.FOCUSED : InputState.NORMAL);
                            }
                            break;
                    }
                }
            });
        }
        AppCompatEditText appCompatEditTextW = W();
        final int i3 = 1;
        if (appCompatEditTextW != null) {
            appCompatEditTextW.setOnFocusChangeListener(new View.OnFocusChangeListener(this) { // from class: ag0
                public final /* synthetic */ BasePhoneLoginActivity b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnFocusChangeListener
                public final void onFocusChange(View view, boolean z) {
                    int i4 = i3;
                    BasePhoneLoginActivity basePhoneLoginActivity = this.b;
                    switch (i4) {
                        case 0:
                            int i5 = BasePhoneLoginActivity.G;
                            if (!z) {
                                String strS = basePhoneLoginActivity.S();
                                if (strS == null || strS.length() <= 0 || ((a) basePhoneLoginActivity.D()).m(basePhoneLoginActivity.Q(), strS)) {
                                    ConstraintLayout constraintLayoutX2 = basePhoneLoginActivity.X();
                                    if (constraintLayoutX2 != null) {
                                        BasePhoneLoginActivity.c0(constraintLayoutX2, InputState.NORMAL);
                                    }
                                } else {
                                    ((a) basePhoneLoginActivity.D()).k.setValue(PhoneLoginState.PHONE_ERROR);
                                }
                            } else {
                                ConstraintLayout constraintLayoutX3 = basePhoneLoginActivity.X();
                                if (constraintLayoutX3 != null) {
                                    BasePhoneLoginActivity.c0(constraintLayoutX3, InputState.FOCUSED);
                                }
                            }
                            break;
                        default:
                            int i6 = BasePhoneLoginActivity.G;
                            ConstraintLayout constraintLayoutV2 = basePhoneLoginActivity.V();
                            if (constraintLayoutV2 != null) {
                                BasePhoneLoginActivity.c0(constraintLayoutV2, z ? InputState.FOCUSED : InputState.NORMAL);
                            }
                            break;
                    }
                }
            });
        }
        AppCompatEditText appCompatEditTextY4 = Y();
        if (appCompatEditTextY4 != null) {
            goa.a(appCompatEditTextY4, new yf0(this, 1));
        }
        AppCompatEditText appCompatEditTextW2 = W();
        if (appCompatEditTextW2 != null) {
            goa.a(appCompatEditTextW2, new yf0(this, 2));
        }
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMActivity
    public void J() {
        ((a) D()).l.observe(this, new fb(5, new yf0(this, 0)));
        ((a) D()).j.observe(this, new fb(5, new yf0(this, 3)));
        ((a) D()).k.observe(this, new fb(5, new yf0(this, 4)));
    }

    public abstract TextView K();

    /* JADX WARN: Code duplicated, block: B:14:0x002f  */
    public final void L(TextView textView) {
        boolean z;
        a aVar = (a) D();
        String strQ = Q();
        String strS = S();
        if (strS == null) {
            strS = "";
        }
        if (aVar.m(strQ, strS)) {
            String strU = U();
            if (a.l(strU != null ? strU : "")) {
                z = true;
            } else {
                z = false;
            }
        } else {
            z = false;
        }
        textView.setEnabled(z);
    }

    public abstract TextView M();

    public abstract ImageView N();

    public abstract TextView O();

    public abstract ImageView P();

    public final String Q() {
        TextView textViewO;
        CharSequence text;
        CharSequence charSequenceX0;
        if (this.C == null || (textViewO = O()) == null || (text = textViewO.getText()) == null || (charSequenceX0 = StringsKt.x0(text)) == null) {
            return null;
        }
        return charSequenceX0.toString();
    }

    /* JADX INFO: renamed from: R */
    public abstract String getH();

    public final String S() {
        AppCompatEditText appCompatEditTextY;
        Editable text;
        CharSequence charSequenceX0;
        String string;
        if (this.C == null || (appCompatEditTextY = Y()) == null || (text = appCompatEditTextY.getText()) == null || (charSequenceX0 = StringsKt.x0(text)) == null || (string = charSequenceX0.toString()) == null) {
            return null;
        }
        return Intrinsics.b(Q(), "+62") ? StringsKt.a0(string, MBridgeConstans.ENDCARD_URL_TYPE_PL) : string;
    }

    public abstract String T();

    public final String U() {
        AppCompatEditText appCompatEditTextW;
        Editable text;
        CharSequence charSequenceX0;
        if (this.C == null || (appCompatEditTextW = W()) == null || (text = appCompatEditTextW.getText()) == null || (charSequenceX0 = StringsKt.x0(text)) == null) {
            return null;
        }
        return charSequenceX0.toString();
    }

    public abstract ConstraintLayout V();

    public abstract AppCompatEditText W();

    public abstract ConstraintLayout X();

    public abstract AppCompatEditText Y();

    public abstract TextView Z();

    public abstract TextView a0();

    public final void b0(EditText editText) {
        View decorView;
        editText.requestFocus();
        Window window = getWindow();
        boolean zP = false;
        if (window != null && (decorView = window.getDecorView()) != null) {
            WeakHashMap weakHashMap = d7b.a;
            ktb ktbVarA = s6b.a(decorView);
            if (ktbVarA != null) {
                zP = ktbVarA.a.p(8);
            } else {
                Rect rect = new Rect();
                decorView.getWindowVisibleDisplayFrame(rect);
                if (decorView.getRootView().getHeight() - rect.height() > decorView.getRootView().getHeight() * 0.15f) {
                    zP = true;
                }
            }
        }
        if (zP) {
            return;
        }
        Object systemService = editText.getContext().getSystemService("input_method");
        InputMethodManager inputMethodManager = systemService instanceof InputMethodManager ? (InputMethodManager) systemService : null;
        if (inputMethodManager != null) {
            inputMethodManager.showSoftInput(editText, 1);
        }
    }

    public final boolean d0() {
        a aVar = (a) D();
        String strQ = Q();
        String strS = S();
        if (strS == null) {
            strS = "";
        }
        boolean zM = aVar.m(strQ, strS);
        if (!zM) {
            aVar.k.setValue(PhoneLoginState.PHONE_ERROR);
        }
        if (!zM) {
            return false;
        }
        a aVar2 = (a) D();
        String strU = U();
        boolean zL = a.l(strU != null ? strU : "");
        if (!zL) {
            aVar2.k.setValue(PhoneLoginState.CODE_ERROR);
        }
        return zL;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0031  */
    /* JADX WARN: Code duplicated, block: B:15:0x0037  */
    /* JADX WARN: Code duplicated, block: B:18:0x0050  */
    /* JADX WARN: Code duplicated, block: B:20:0x005f  */
    /* JADX WARN: Code duplicated, block: B:21:0x0062  */
    /* JADX WARN: Code duplicated, block: B:23:0x0065  */
    @Override // android.app.Activity, android.view.Window.Callback
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        ConstraintLayout constraintLayoutV;
        EditText editText;
        Object systemService;
        InputMethodManager inputMethodManager;
        Rect rect;
        if (motionEvent != null && motionEvent.getAction() == 0) {
            View currentFocus = getCurrentFocus();
            if (currentFocus instanceof EditText) {
                ConstraintLayout constraintLayoutX = X();
                if (constraintLayoutX != null) {
                    Rect rect2 = new Rect();
                    constraintLayoutX.getGlobalVisibleRect(rect2);
                    if (!rect2.contains((int) motionEvent.getRawX(), (int) motionEvent.getRawY())) {
                        constraintLayoutV = V();
                        if (constraintLayoutV != null) {
                            rect = new Rect();
                            constraintLayoutV.getGlobalVisibleRect(rect);
                            if (!rect.contains((int) motionEvent.getRawX(), (int) motionEvent.getRawY())) {
                                editText = (EditText) currentFocus;
                                editText.clearFocus();
                                systemService = getSystemService("input_method");
                                if (systemService instanceof InputMethodManager) {
                                    inputMethodManager = (InputMethodManager) systemService;
                                } else {
                                    inputMethodManager = null;
                                }
                                if (inputMethodManager != null) {
                                    inputMethodManager.hideSoftInputFromWindow(editText.getWindowToken(), 0);
                                }
                            }
                        } else {
                            editText = (EditText) currentFocus;
                            editText.clearFocus();
                            systemService = getSystemService("input_method");
                            if (systemService instanceof InputMethodManager) {
                                inputMethodManager = (InputMethodManager) systemService;
                            } else {
                                inputMethodManager = null;
                            }
                            if (inputMethodManager != null) {
                                inputMethodManager.hideSoftInputFromWindow(editText.getWindowToken(), 0);
                            }
                        }
                    }
                } else {
                    constraintLayoutV = V();
                    if (constraintLayoutV != null) {
                        rect = new Rect();
                        constraintLayoutV.getGlobalVisibleRect(rect);
                        if (!rect.contains((int) motionEvent.getRawX(), (int) motionEvent.getRawY())) {
                            editText = (EditText) currentFocus;
                            editText.clearFocus();
                            systemService = getSystemService("input_method");
                            if (systemService instanceof InputMethodManager) {
                                inputMethodManager = (InputMethodManager) systemService;
                            } else {
                                inputMethodManager = null;
                            }
                            if (inputMethodManager != null) {
                                inputMethodManager.hideSoftInputFromWindow(editText.getWindowToken(), 0);
                            }
                        }
                    } else {
                        editText = (EditText) currentFocus;
                        editText.clearFocus();
                        systemService = getSystemService("input_method");
                        if (systemService instanceof InputMethodManager) {
                            inputMethodManager = (InputMethodManager) systemService;
                        } else {
                            inputMethodManager = null;
                        }
                        if (inputMethodManager != null) {
                            inputMethodManager.hideSoftInputFromWindow(editText.getWindowToken(), 0);
                        }
                    }
                }
            }
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public final void onActivityResult(int i2, int i3, Intent intent) {
        super.onActivityResult(i2, i3, intent);
        ((mo9) this.F.getValue()).getClass();
        if (i2 == 1001 && i3 == -1 && intent != null) {
            String stringExtra = intent.getStringExtra("com.google.android.gms.auth.api.phone.EXTRA_SMS_MESSAGE");
            String strGroup = null;
            if (stringExtra != null) {
                Matcher matcher = Pattern.compile("\\d{6}").matcher(stringExtra);
                if (matcher.find()) {
                    strGroup = matcher.group(0);
                }
            }
            rv.S("SmsCodeHelper", "handleActivityResult code=" + strGroup);
            AppCompatEditText appCompatEditTextW = W();
            if (appCompatEditTextW != null) {
                if (strGroup == null) {
                    strGroup = "";
                }
                appCompatEditTextW.setText(strGroup);
            }
            Unit unit = Unit.a;
        }
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.CommonActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        ((mo9) this.F.getValue()).a();
        a.o((a) D(), "show", ((a) D()).n, T(), null, 56);
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.CommonActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() {
        super.onDestroy();
        mo9 mo9Var = (mo9) this.F.getValue();
        mo9Var.getClass();
        rv.S("SmsCodeHelper", "stopSmsListener");
        SmsCodeHelper$startSmsListener$1 smsCodeHelper$startSmsListener$1 = mo9Var.b;
        if (smsCodeHelper$startSmsListener$1 != null) {
            try {
                mo9Var.a.unregisterReceiver(smsCodeHelper$startSmsListener$1);
            } catch (IllegalArgumentException unused) {
                rv.C("SmsCodeHelper", "stopSmsListener unregister error");
            }
        }
        mo9Var.b = null;
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.CommonActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onPause() {
        super.onPause();
        D().g(((a) D()).n, getH());
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.CommonActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onResume() {
        super.onResume();
        com.newleaf.app.android.victor.base.mvvm.a.f(D(), ((a) D()).n, getH(), this.D, null, false, null, null, 120);
        lt8.a.s1(getH());
    }
}
