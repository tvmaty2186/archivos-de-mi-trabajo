package com.newleaf.app.android.victor.profile.redeemcode;

import android.content.Intent;
import android.text.Editable;
import android.view.MotionEvent;
import android.widget.EditText;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.base.UIStatus;
import com.newleaf.app.android.victor.base.mvvm.BaseVMActivity;
import com.newleaf.app.android.victor.bean.SubScribeSuccessPopupInfo;
import com.newleaf.app.android.victor.profile.redeemcode.ExchangeCodeRewards;
import com.newleaf.app.android.victor.profile.redeemcode.RedeemCodeActivity;
import com.newleaf.app.android.victor.report.kissreport.c;
import com.newleaf.app.android.victor.util.e;
import defpackage.d7b;
import defpackage.e59;
import defpackage.goa;
import defpackage.gq8;
import defpackage.ie;
import defpackage.ji1;
import defpackage.lt8;
import defpackage.mq8;
import defpackage.p6b;
import defpackage.r6b;
import defpackage.rea;
import defpackage.rz7;
import defpackage.u8b;
import defpackage.u9;
import defpackage.va3;
import defpackage.w34;
import defpackage.ww4;
import java.util.WeakHashMap;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001\u0006B\u0007¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0007"}, d2 = {"Lcom/newleaf/app/android/victor/profile/redeemcode/RedeemCodeActivity;", "Lcom/newleaf/app/android/victor/base/mvvm/BaseVMActivity;", "Lu9;", "Lmq8;", "<init>", "()V", "mq5", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class RedeemCodeActivity extends BaseVMActivity<u9, mq8> {
    public static final /* synthetic */ int H = 0;
    public final Lazy E;
    public final Lazy F;
    public final Lazy G;

    public RedeemCodeActivity() {
        super(0);
        this.E = kotlin.a.b(new gq8(this, 0));
        this.F = kotlin.a.b(new gq8(this, 1));
        this.G = kotlin.a.b(new gq8(this, 2));
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMActivity
    public final int B() {
        return 8;
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMActivity
    public final int E() {
        return R.layout.activity_redeem_code;
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMActivity
    public final void G() {
        getWindow().setSoftInputMode(16);
        int paddingBottom = ((u9) C()).s.getPaddingBottom();
        ConstraintLayout constraintLayout = ((u9) C()).q;
        ie ieVar = new ie(this, paddingBottom, 5);
        WeakHashMap weakHashMap = d7b.a;
        r6b.u(constraintLayout, ieVar);
        p6b.c(((u9) C()).q);
        final u9 u9Var = (u9) C();
        ww4 ww4Var = u9Var.t;
        ww4Var.w.setText("");
        goa.n(new gq8(this, 3), ww4Var.q);
        ww4Var.r.setVisibility(4);
        u9Var.v.getClass();
        goa.n(new Function0() { // from class: com.newleaf.app.android.victor.profile.redeemcode.a
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                String string;
                String string2;
                int i2 = RedeemCodeActivity.H;
                RedeemCodeActivity redeemCodeActivity = this.a;
                if (ji1.w(redeemCodeActivity)) {
                    Editable text = u9Var.r.getText();
                    if (text != null && (string = text.toString()) != null && (string2 = StringsKt.x0(string).toString()) != null) {
                        mq8 mq8Var = (mq8) redeemCodeActivity.D();
                        mq8Var.j.setValue(UIStatus.STATE_SHOW_LOADING);
                        mq8Var.h("api/video/user/exchange", new rz7(mq8Var, 13), new RedeemCodeViewModel$exchangeCode$2(mq8Var, string2, null));
                    }
                } else {
                    rea.j(ji1.o(R.string.common_load_fail_network_error));
                }
                return Unit.a;
            }
        }, u9Var.u);
        EditText editText = u9Var.r;
        editText.getClass();
        w34.l(editText);
        w34.m(editText);
        goa.a(editText, new rz7(u9Var, 12));
        editText.setText(((mq8) D()).f3667h);
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMActivity
    public final Class H() {
        return mq8.class;
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMActivity
    public final void J() {
        final int i2 = 0;
        ((mq8) D()).j.observe(this, new va3(24, new Function1(this) { // from class: iq8
            public final /* synthetic */ RedeemCodeActivity b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i3 = i2;
                RedeemCodeActivity redeemCodeActivity = this.b;
                int i4 = 1;
                switch (i3) {
                    case 0:
                        Lazy lazy = redeemCodeActivity.E;
                        UIStatus uIStatus = (UIStatus) obj;
                        int i5 = RedeemCodeActivity.H;
                        int i6 = uIStatus == null ? -1 : jq8.$EnumSwitchMapping$0[uIStatus.ordinal()];
                        if (i6 == 1) {
                            ((xw5) lazy.getValue()).show();
                        } else if (i6 == 2 || i6 != 3) {
                            ((xw5) lazy.getValue()).dismiss();
                        } else {
                            ((xw5) lazy.getValue()).dismiss();
                        }
                        break;
                    case 1:
                        ExchangeCodeRewards exchangeCodeRewards = (ExchangeCodeRewards) obj;
                        qd3 qd3Var = (qd3) redeemCodeActivity.F.getValue();
                        int bonus = exchangeCodeRewards.getBonus();
                        int bonus_expire_day = exchangeCodeRewards.getBonus_expire_day();
                        qd3Var.f3956i = bonus;
                        qd3Var.j = bonus_expire_day;
                        qd3Var.show();
                        break;
                    case 2:
                        Integer num = (Integer) obj;
                        int i7 = RedeemCodeActivity.H;
                        e.a(((u9) redeemCodeActivity.C()).r);
                        Lazy lazy2 = redeemCodeActivity.G;
                        ((lq8) lazy2.getValue()).setOnDismissListener(new jg(num, redeemCodeActivity, i4));
                        lq8 lq8Var = (lq8) lazy2.getValue();
                        num.getClass();
                        int iIntValue = num.intValue();
                        long j = ((mq8) redeemCodeActivity.D()).n;
                        long j2 = ((mq8) redeemCodeActivity.D()).o;
                        lq8Var.f3593i = iIntValue;
                        lq8Var.j = j;
                        lq8Var.k = j2;
                        lq8Var.show();
                        break;
                    default:
                        SubScribeSuccessPopupInfo subScribeSuccessPopupInfo = (SubScribeSuccessPopupInfo) obj;
                        int i8 = RedeemCodeActivity.H;
                        RedeemCodeActivity redeemCodeActivity2 = this.b;
                        t57.l(redeemCodeActivity2, "main_scene", "redemption_code", (56 & 8) != 0 ? "" : "123", (56 & 16) != 0 ? "" : "123333", (56 & 32) != 0 ? 0 : 1, "redemption_code", (56 & 128) != 0 ? "" : null, subScribeSuccessPopupInfo, redeemCodeActivity2.getSupportFragmentManager(), (56 & 1024) != 0 ? null : new hq8(redeemCodeActivity2, 1));
                        break;
                }
                return Unit.a;
            }
        }));
        final int i3 = 1;
        ((mq8) D()).k.observe(this, new va3(24, new Function1(this) { // from class: iq8
            public final /* synthetic */ RedeemCodeActivity b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i4 = i3;
                RedeemCodeActivity redeemCodeActivity = this.b;
                int i5 = 1;
                switch (i4) {
                    case 0:
                        Lazy lazy = redeemCodeActivity.E;
                        UIStatus uIStatus = (UIStatus) obj;
                        int i6 = RedeemCodeActivity.H;
                        int i7 = uIStatus == null ? -1 : jq8.$EnumSwitchMapping$0[uIStatus.ordinal()];
                        if (i7 == 1) {
                            ((xw5) lazy.getValue()).show();
                        } else if (i7 == 2 || i7 != 3) {
                            ((xw5) lazy.getValue()).dismiss();
                        } else {
                            ((xw5) lazy.getValue()).dismiss();
                        }
                        break;
                    case 1:
                        ExchangeCodeRewards exchangeCodeRewards = (ExchangeCodeRewards) obj;
                        qd3 qd3Var = (qd3) redeemCodeActivity.F.getValue();
                        int bonus = exchangeCodeRewards.getBonus();
                        int bonus_expire_day = exchangeCodeRewards.getBonus_expire_day();
                        qd3Var.f3956i = bonus;
                        qd3Var.j = bonus_expire_day;
                        qd3Var.show();
                        break;
                    case 2:
                        Integer num = (Integer) obj;
                        int i8 = RedeemCodeActivity.H;
                        e.a(((u9) redeemCodeActivity.C()).r);
                        Lazy lazy2 = redeemCodeActivity.G;
                        ((lq8) lazy2.getValue()).setOnDismissListener(new jg(num, redeemCodeActivity, i5));
                        lq8 lq8Var = (lq8) lazy2.getValue();
                        num.getClass();
                        int iIntValue = num.intValue();
                        long j = ((mq8) redeemCodeActivity.D()).n;
                        long j2 = ((mq8) redeemCodeActivity.D()).o;
                        lq8Var.f3593i = iIntValue;
                        lq8Var.j = j;
                        lq8Var.k = j2;
                        lq8Var.show();
                        break;
                    default:
                        SubScribeSuccessPopupInfo subScribeSuccessPopupInfo = (SubScribeSuccessPopupInfo) obj;
                        int i9 = RedeemCodeActivity.H;
                        RedeemCodeActivity redeemCodeActivity2 = this.b;
                        t57.l(redeemCodeActivity2, "main_scene", "redemption_code", (56 & 8) != 0 ? "" : "123", (56 & 16) != 0 ? "" : "123333", (56 & 32) != 0 ? 0 : 1, "redemption_code", (56 & 128) != 0 ? "" : null, subScribeSuccessPopupInfo, redeemCodeActivity2.getSupportFragmentManager(), (56 & 1024) != 0 ? null : new hq8(redeemCodeActivity2, 1));
                        break;
                }
                return Unit.a;
            }
        }));
        final int i4 = 2;
        ((mq8) D()).l.observe(this, new va3(24, new Function1(this) { // from class: iq8
            public final /* synthetic */ RedeemCodeActivity b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i5 = i4;
                RedeemCodeActivity redeemCodeActivity = this.b;
                int i6 = 1;
                switch (i5) {
                    case 0:
                        Lazy lazy = redeemCodeActivity.E;
                        UIStatus uIStatus = (UIStatus) obj;
                        int i7 = RedeemCodeActivity.H;
                        int i8 = uIStatus == null ? -1 : jq8.$EnumSwitchMapping$0[uIStatus.ordinal()];
                        if (i8 == 1) {
                            ((xw5) lazy.getValue()).show();
                        } else if (i8 == 2 || i8 != 3) {
                            ((xw5) lazy.getValue()).dismiss();
                        } else {
                            ((xw5) lazy.getValue()).dismiss();
                        }
                        break;
                    case 1:
                        ExchangeCodeRewards exchangeCodeRewards = (ExchangeCodeRewards) obj;
                        qd3 qd3Var = (qd3) redeemCodeActivity.F.getValue();
                        int bonus = exchangeCodeRewards.getBonus();
                        int bonus_expire_day = exchangeCodeRewards.getBonus_expire_day();
                        qd3Var.f3956i = bonus;
                        qd3Var.j = bonus_expire_day;
                        qd3Var.show();
                        break;
                    case 2:
                        Integer num = (Integer) obj;
                        int i9 = RedeemCodeActivity.H;
                        e.a(((u9) redeemCodeActivity.C()).r);
                        Lazy lazy2 = redeemCodeActivity.G;
                        ((lq8) lazy2.getValue()).setOnDismissListener(new jg(num, redeemCodeActivity, i6));
                        lq8 lq8Var = (lq8) lazy2.getValue();
                        num.getClass();
                        int iIntValue = num.intValue();
                        long j = ((mq8) redeemCodeActivity.D()).n;
                        long j2 = ((mq8) redeemCodeActivity.D()).o;
                        lq8Var.f3593i = iIntValue;
                        lq8Var.j = j;
                        lq8Var.k = j2;
                        lq8Var.show();
                        break;
                    default:
                        SubScribeSuccessPopupInfo subScribeSuccessPopupInfo = (SubScribeSuccessPopupInfo) obj;
                        int i10 = RedeemCodeActivity.H;
                        RedeemCodeActivity redeemCodeActivity2 = this.b;
                        t57.l(redeemCodeActivity2, "main_scene", "redemption_code", (56 & 8) != 0 ? "" : "123", (56 & 16) != 0 ? "" : "123333", (56 & 32) != 0 ? 0 : 1, "redemption_code", (56 & 128) != 0 ? "" : null, subScribeSuccessPopupInfo, redeemCodeActivity2.getSupportFragmentManager(), (56 & 1024) != 0 ? null : new hq8(redeemCodeActivity2, 1));
                        break;
                }
                return Unit.a;
            }
        }));
        final int i5 = 3;
        ((mq8) D()).m.observe(this, new va3(24, new Function1(this) { // from class: iq8
            public final /* synthetic */ RedeemCodeActivity b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i6 = i5;
                RedeemCodeActivity redeemCodeActivity = this.b;
                int i7 = 1;
                switch (i6) {
                    case 0:
                        Lazy lazy = redeemCodeActivity.E;
                        UIStatus uIStatus = (UIStatus) obj;
                        int i8 = RedeemCodeActivity.H;
                        int i9 = uIStatus == null ? -1 : jq8.$EnumSwitchMapping$0[uIStatus.ordinal()];
                        if (i9 == 1) {
                            ((xw5) lazy.getValue()).show();
                        } else if (i9 == 2 || i9 != 3) {
                            ((xw5) lazy.getValue()).dismiss();
                        } else {
                            ((xw5) lazy.getValue()).dismiss();
                        }
                        break;
                    case 1:
                        ExchangeCodeRewards exchangeCodeRewards = (ExchangeCodeRewards) obj;
                        qd3 qd3Var = (qd3) redeemCodeActivity.F.getValue();
                        int bonus = exchangeCodeRewards.getBonus();
                        int bonus_expire_day = exchangeCodeRewards.getBonus_expire_day();
                        qd3Var.f3956i = bonus;
                        qd3Var.j = bonus_expire_day;
                        qd3Var.show();
                        break;
                    case 2:
                        Integer num = (Integer) obj;
                        int i10 = RedeemCodeActivity.H;
                        e.a(((u9) redeemCodeActivity.C()).r);
                        Lazy lazy2 = redeemCodeActivity.G;
                        ((lq8) lazy2.getValue()).setOnDismissListener(new jg(num, redeemCodeActivity, i7));
                        lq8 lq8Var = (lq8) lazy2.getValue();
                        num.getClass();
                        int iIntValue = num.intValue();
                        long j = ((mq8) redeemCodeActivity.D()).n;
                        long j2 = ((mq8) redeemCodeActivity.D()).o;
                        lq8Var.f3593i = iIntValue;
                        lq8Var.j = j;
                        lq8Var.k = j2;
                        lq8Var.show();
                        break;
                    default:
                        SubScribeSuccessPopupInfo subScribeSuccessPopupInfo = (SubScribeSuccessPopupInfo) obj;
                        int i11 = RedeemCodeActivity.H;
                        RedeemCodeActivity redeemCodeActivity2 = this.b;
                        t57.l(redeemCodeActivity2, "main_scene", "redemption_code", (56 & 8) != 0 ? "" : "123", (56 & 16) != 0 ? "" : "123333", (56 & 32) != 0 ? 0 : 1, "redemption_code", (56 & 128) != 0 ? "" : null, subScribeSuccessPopupInfo, redeemCodeActivity2.getSupportFragmentManager(), (56 & 1024) != 0 ? null : new hq8(redeemCodeActivity2, 1));
                        break;
                }
                return Unit.a;
            }
        }));
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (motionEvent != null && motionEvent.getAction() == 0) {
            EditText editText = ((u9) C()).r;
            editText.getClass();
            int rawX = (int) motionEvent.getRawX();
            int rawY = (int) motionEvent.getRawY();
            Lazy lazy = u8b.a;
            editText.getClass();
            int[] iArr = new int[2];
            editText.getLocationInWindow(iArr);
            int i2 = iArr[0];
            int width = editText.getWidth() + i2;
            int i3 = iArr[1];
            int height = editText.getHeight() + i3;
            if (i2 > rawX || rawX > width || i3 > rawY || rawY > height) {
                e.a(((u9) C()).r);
            }
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public final void onNewIntent(Intent intent) {
        intent.getClass();
        super.onNewIntent(intent);
        setIntent(intent);
        String stringExtra = intent.getStringExtra("_pre_page_name");
        if (stringExtra == null) {
            stringExtra = "";
        }
        String stringExtra2 = intent.getStringExtra("cdKey");
        String str = stringExtra2 != null ? stringExtra2 : "";
        this.D = stringExtra;
        mq8 mq8Var = (mq8) D();
        mq8Var.f3667h = str;
        mq8Var.f3668i = stringExtra;
        e59 e59Var = mq8Var.g;
        e59Var.c("cdKey", str);
        e59Var.c("_pre_page_name", stringExtra);
        mq8Var.p = false;
        ((u9) C()).r.setText(str);
        EditText editText = ((u9) C()).r;
        Editable text = ((u9) C()).r.getText();
        editText.setSelection(text != null ? text.length() : 0);
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.CommonActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onPause() {
        super.onPause();
        ((mq8) D()).g("main_scene", "redemption_code");
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.CommonActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onResume() {
        super.onResume();
        com.newleaf.app.android.victor.base.mvvm.a.f(D(), "main_scene", "redemption_code", this.D, null, false, null, null, 120);
        c cVar = lt8.a;
        cVar.s1("redemption_code");
        if (!((mq8) D()).p) {
            c.S0(0, 10, cVar, StringsKt.x0(((u9) C()).r.getText().toString()).toString(), null, this.D);
        }
        ((mq8) D()).p = true;
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMActivity
    public final void F() {
    }
}
