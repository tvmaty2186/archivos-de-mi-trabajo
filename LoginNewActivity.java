package com.newleaf.app.android.victor.login;

import android.content.Intent;
import android.content.res.Configuration;
import android.graphics.Color;
import android.net.Uri;
import android.os.Bundle;
import android.os.SystemClock;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Group;
import androidx.fragment.app.w;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.q;
import androidx.recyclerview.widget.v;
import com.crazymaple.common.base.AppConfig;
import com.facebook.internal.CallbackManagerImpl$RequestCodeOffset;
import com.facebook.internal.h;
import com.facebook.j0;
import com.facebook.login.i0;
import com.jeremyliao.liveeventbus.LiveEventBus;
import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.MainActivity;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.base.UIStatus;
import com.newleaf.app.android.victor.base.multitype.ItemViewDelegate;
import com.newleaf.app.android.victor.base.multitype.ObservableListMultiTypeAdapter;
import com.newleaf.app.android.victor.base.mvvm.BaseVMActivity;
import com.newleaf.app.android.victor.bean.UpdateUidPopupInfo;
import com.newleaf.app.android.victor.bean.UserInfo;
import com.newleaf.app.android.victor.bean.UserTestGroupInfo;
import com.newleaf.app.android.victor.config.AppConstants;
import com.newleaf.app.android.victor.config.EventBusConfigKt;
import com.newleaf.app.android.victor.dialog.ChooseUidDialog;
import com.newleaf.app.android.victor.login.LoginNewActivity;
import com.newleaf.app.android.victor.login.email.v2.EnterEmailActivity;
import com.newleaf.app.android.victor.login.phone.PhoneLoginActivity;
import com.newleaf.app.android.victor.manager.k;
import com.newleaf.app.android.victor.manager.l;
import com.newleaf.app.android.victor.report.kissreport.c;
import com.newleaf.app.android.victor.util.g;
import com.newleaf.app.android.victor.view.CustomBackgroundLinearDrawable$Angle;
import com.tiktok.open.sdk.auth.AuthApi;
import com.tiktok.open.sdk.auth.AuthRequest;
import com.tiktok.open.sdk.auth.AuthResponse;
import com.tiktok.open.sdk.auth.constants.Keys;
import defpackage.bh7;
import defpackage.c06;
import defpackage.cd1;
import defpackage.d06;
import defpackage.dd1;
import defpackage.dd8;
import defpackage.dv9;
import defpackage.goa;
import defpackage.gy1;
import defpackage.h63;
import defpackage.jc7;
import defpackage.ji1;
import defpackage.jx5;
import defpackage.lb0;
import defpackage.lg3;
import defpackage.lt8;
import defpackage.os6;
import defpackage.pz5;
import defpackage.ql9;
import defpackage.qx1;
import defpackage.qz5;
import defpackage.r34;
import defpackage.rea;
import defpackage.rx1;
import defpackage.rz5;
import defpackage.sa;
import defpackage.tz5;
import defpackage.uz5;
import defpackage.va3;
import defpackage.vz5;
import defpackage.xx1;
import defpackage.xxa;
import defpackage.yz5;
import defpackage.z02;
import defpackage.z69;
import defpackage.zy5;
import defpackage.zz5;
import io.bidmachine.protobuf.EventTypeExtended;
import java.util.ArrayList;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0002\u0006\u0007B\u0007¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\b"}, d2 = {"Lcom/newleaf/app/android/victor/login/LoginNewActivity;", "Lcom/newleaf/app/android/victor/base/mvvm/BaseVMActivity;", "Lsa;", "Lcom/newleaf/app/android/victor/login/a;", "<init>", "()V", "t57", "df", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class LoginNewActivity extends BaseVMActivity<sa, a> {
    public static final /* synthetic */ int L = 0;
    public h E;
    public final Lazy F;
    public final Lazy G;
    public UpdateUidPopupInfo H;
    public c06 I;
    public d06 J;
    public final Lazy K;

    public LoginNewActivity() {
        super(0);
        this.F = kotlin.a.b(new tz5(this, 3));
        this.G = kotlin.a.b(new tz5(this, 4));
        this.K = kotlin.a.b(new jx5(1));
    }

    public static final void K(LoginNewActivity loginNewActivity, int i2) {
        if (i2 == 2) {
            loginNewActivity.P();
            return;
        }
        if (i2 == 3) {
            loginNewActivity.Q();
            return;
        }
        if (i2 == 4) {
            loginNewActivity.O();
        } else if (i2 == 5) {
            loginNewActivity.S();
        } else {
            if (i2 != 7) {
                return;
            }
            loginNewActivity.R();
        }
    }

    public static xx1 L() {
        return new xx1(cd1.k(new rx1(cd1.k(new qx1(Color.parseColor("#00000000"), 0.75f), new qx1(Color.parseColor("#CC3E0909"), 0.9f), new qx1(Color.parseColor("#CC810000"), 1.0f)), CustomBackgroundLinearDrawable$Angle.LEFT_BOTTOM_TO_RIGHT_TOP)), 0.0f, null, 0.0f, 0.0f, null, 0.0f, 0.0f, EventTypeExtended.EVENT_TYPE_EXTENDED_REQUEST_DESTROYED_VALUE);
    }

    public static xx1 M() {
        return new xx1(cd1.k(new rx1(cd1.k(new qx1(Color.parseColor("#E52E2E"), 0.45f), new qx1(Color.parseColor("#FF5757"), 1.0f)), ji1.x() ? CustomBackgroundLinearDrawable$Angle.RIGHT_TOP_TO_LEFT_BOTTOM : CustomBackgroundLinearDrawable$Angle.LEFT_TOP_TO_RIGHT_BOTTOM)), z69.b(10.0f), null, 0.0f, 0.0f, null, 0.0f, 0.0f, 508);
    }

    public static boolean N() {
        UserTestGroupInfo userTestGroupInfo;
        ArrayList<UserTestGroupInfo> test_group;
        UserTestGroupInfo userTestGroupInfo2;
        UserInfo userInfoB = xxa.a.B();
        if (userInfoB == null || (test_group = userInfoB.getTest_group()) == null) {
            userTestGroupInfo = null;
        } else {
            int size = test_group.size();
            int i2 = 0;
            do {
                if (i2 >= size) {
                    userTestGroupInfo2 = null;
                    break;
                }
                userTestGroupInfo2 = test_group.get(i2);
                i2++;
            } while (!TextUtils.equals(userTestGroupInfo2.getName(), "LoginTypeForUI"));
            userTestGroupInfo = userTestGroupInfo2;
        }
        return Intrinsics.b(userTestGroupInfo != null ? userTestGroupInfo.getGroup() : null, "new_ui");
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMActivity
    public final int B() {
        return 0;
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMActivity
    public final int E() {
        return R.layout.activity_user_login_new;
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMActivity
    public final void F() {
        a aVar = (a) D();
        String str = this.D;
        str.getClass();
        aVar.j = str;
        ((a) D()).k = String.valueOf(getIntent().getStringExtra("userScene"));
        a aVar2 = (a) D();
        String stringExtra = getIntent().getStringExtra("sceneName");
        if (stringExtra == null) {
            stringExtra = "main_scene";
        }
        aVar2.l = stringExtra;
        ((a) D()).s = false;
        ((a) D()).v = getIntent().getBooleanExtra("needCheckPreLogin", false);
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMActivity
    public final void G() {
        boolean z;
        sa saVar = (sa) C();
        saVar.v.setBackground(L());
        goa.n(new tz5(this, 5), saVar.q);
        int i2 = 7;
        int i3 = 6;
        int i4 = 0;
        d06 d06Var = null;
        c06 c06Var = null;
        if (N()) {
            ViewStub viewStub = (ViewStub) saVar.x.a;
            View viewInflate = viewStub != null ? viewStub.inflate() : null;
            ConstraintLayout constraintLayout = viewInflate instanceof ConstraintLayout ? (ConstraintLayout) viewInflate : null;
            if (constraintLayout != null) {
                d06 d06Var2 = (d06) z02.a(constraintLayout);
                if (d06Var2 != null) {
                    ConstraintLayout constraintLayout2 = d06Var2.r;
                    RecyclerView recyclerView = d06Var2.q;
                    if (ji1.y(this)) {
                        constraintLayout2.getClass();
                        goa.u(goa.e(100.0f), constraintLayout2);
                        goa.e(100.0f);
                    }
                    if (((sa) C()).s.getLayoutParams() instanceof ConstraintLayout.LayoutParams) {
                        TextView textView = ((sa) C()).s;
                        ViewGroup.LayoutParams layoutParams = ((sa) C()).s.getLayoutParams();
                        layoutParams.getClass();
                        ConstraintLayout.LayoutParams layoutParams2 = (ConstraintLayout.LayoutParams) layoutParams;
                        layoutParams2.j = constraintLayout2.getId();
                        textView.setLayoutParams(layoutParams2);
                    }
                    TextView textView2 = ((sa) C()).s;
                    textView2.getClass();
                    goa.u(goa.e(20.0f), textView2);
                    yz5 yz5Var = new yz5(this);
                    zz5 zz5Var = new zz5(this);
                    v linearLayoutManager = new LinearLayoutManager(this);
                    recyclerView.getClass();
                    lb0.Y(recyclerView, (ql9) this.K.getValue());
                    recyclerView.setLayoutManager(linearLayoutManager);
                    ObservableListMultiTypeAdapter observableListMultiTypeAdapter = new ObservableListMultiTypeAdapter(((a) D()).r);
                    observableListMultiTypeAdapter.register(qz5.class, (ItemViewDelegate) yz5Var);
                    observableListMultiTypeAdapter.register(rz5.class, (ItemViewDelegate) zz5Var);
                    recyclerView.setAdapter(observableListMultiTypeAdapter);
                    a aVar = (a) D();
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(2);
                    arrayList.add(3);
                    k kVar = k.k;
                    if (kVar.r().getTiktok_login_switch()) {
                        arrayList.add(5);
                    }
                    if (kVar.r().getEmail_login_switch()) {
                        arrayList.add(4);
                    }
                    UserInfo userInfoB = xxa.a.B();
                    if ((userInfoB != null ? userInfoB.getPhone_login_switch() : false) && kVar.m()) {
                        arrayList.add(7);
                    }
                    g gVar = g.a;
                    int iM = g.m();
                    if (!arrayList.contains(Integer.valueOf(iM))) {
                        iM = 2;
                    }
                    arrayList.remove(Integer.valueOf(iM));
                    ArrayList arrayList2 = new ArrayList(dd1.o(arrayList, 10));
                    int size = arrayList.size();
                    int i5 = 0;
                    while (i5 < size) {
                        Object obj = arrayList.get(i5);
                        i5++;
                        int iIntValue = ((Number) obj).intValue();
                        arrayList2.add(new pz5(iIntValue, a.o(iIntValue), a.n(iIntValue)));
                    }
                    ArrayList arrayList3 = new ArrayList();
                    arrayList3.add(0, new qz5(iM, a.o(iM), (iM == 2 || !(iM == 3 || iM == 4 || iM == 5 || iM == 7)) ? R.drawable.bg_3e67b5_corner_4 : R.drawable.bg_ffffff_corner_4, (iM == 2 || !(iM == 3 || iM == 4 || iM == 5 || iM == 7)) ? R.color.white : R.color.black, a.n(iM)));
                    if (!arrayList2.isEmpty()) {
                        arrayList3.add(new rz5(arrayList2));
                    }
                    aVar.r.setNewData(arrayList3);
                    d06Var = d06Var2;
                }
                this.J = d06Var;
            }
        } else {
            ViewStub viewStub2 = (ViewStub) saVar.w.a;
            View viewInflate2 = viewStub2 != null ? viewStub2.inflate() : null;
            ConstraintLayout constraintLayout3 = viewInflate2 instanceof ConstraintLayout ? (ConstraintLayout) viewInflate2 : null;
            if (constraintLayout3 != null) {
                c06 c06Var2 = (c06) z02.a(constraintLayout3);
                if (c06Var2 != null) {
                    Group group = c06Var2.r;
                    View view = c06Var2.B;
                    ConstraintLayout constraintLayout4 = c06Var2.F;
                    TextView textView3 = c06Var2.y;
                    View view2 = c06Var2.D;
                    View view3 = c06Var2.A;
                    View view4 = c06Var2.E;
                    View view5 = c06Var2.C;
                    if (ji1.y(this)) {
                        constraintLayout4.getClass();
                        goa.u(goa.e(29.0f), constraintLayout4);
                        ViewGroup.LayoutParams layoutParams3 = view.getLayoutParams();
                        layoutParams3.height = goa.e(40.0f);
                        view.setLayoutParams(layoutParams3);
                        ViewGroup.LayoutParams layoutParams4 = view5.getLayoutParams();
                        layoutParams4.height = goa.e(40.0f);
                        view5.setLayoutParams(layoutParams4);
                        goa.u(goa.e(12.0f), view5);
                        ViewGroup.LayoutParams layoutParams5 = view4.getLayoutParams();
                        layoutParams5.height = goa.e(40.0f);
                        view4.setLayoutParams(layoutParams5);
                        goa.u(goa.e(12.0f), view4);
                        ViewGroup.LayoutParams layoutParams6 = view3.getLayoutParams();
                        layoutParams6.height = goa.e(40.0f);
                        view3.setLayoutParams(layoutParams6);
                        goa.u(goa.e(12.0f), view3);
                        ViewGroup.LayoutParams layoutParams7 = view2.getLayoutParams();
                        layoutParams7.height = goa.e(40.0f);
                        view2.setLayoutParams(layoutParams7);
                        goa.u(goa.e(12.0f), view2);
                    }
                    if (((sa) C()).s.getLayoutParams() instanceof ConstraintLayout.LayoutParams) {
                        TextView textView4 = ((sa) C()).s;
                        ViewGroup.LayoutParams layoutParams8 = ((sa) C()).s.getLayoutParams();
                        layoutParams8.getClass();
                        ConstraintLayout.LayoutParams layoutParams9 = (ConstraintLayout.LayoutParams) layoutParams8;
                        layoutParams9.j = constraintLayout4.getId();
                        textView4.setLayoutParams(layoutParams9);
                    }
                    TextView textView5 = ((sa) C()).s;
                    textView5.getClass();
                    goa.u(goa.e(40.0f), textView5);
                    textView3.setBackground(M());
                    textView3.setPadding(ji1.x() ? z69.a(29.0f) : z69.a(10.0f), z69.a(1.0f), ji1.x() ? z69.a(10.0f) : z69.a(29.0f), 0);
                    goa.n(new tz5(this, i3), view5);
                    goa.n(new tz5(this, i2), view);
                    k kVar2 = k.k;
                    boolean tiktok_login_switch = kVar2.r().getTiktok_login_switch();
                    Group group2 = c06Var2.t;
                    int i6 = 8;
                    if (tiktok_login_switch) {
                        group2.setVisibility(0);
                        goa.n(new tz5(this, i6), view4);
                    } else {
                        group2.setVisibility(8);
                    }
                    boolean email_login_switch = kVar2.r().getEmail_login_switch();
                    Group group3 = c06Var2.q;
                    if (email_login_switch) {
                        group3.setVisibility(0);
                        goa.n(new tz5(this, 9), view3);
                    } else {
                        group3.setVisibility(8);
                    }
                    l lVar = xxa.a;
                    UserInfo userInfoB2 = lVar.B();
                    if ((userInfoB2 != null ? userInfoB2.getPhone_login_switch() : false) && kVar2.m()) {
                        group.getClass();
                        group.setVisibility(0);
                        goa.n(new tz5(this, i4), view2);
                    } else {
                        group.getClass();
                        group.setVisibility(8);
                    }
                    AppCompatTextView appCompatTextView = c06Var2.v;
                    g gVar2 = g.a;
                    appCompatTextView.setText(getString(g.N() ? R.string.continue_with_facebook : R.string.sign_in_with_facebook));
                    c06Var2.w.setText(getString(g.O() ? R.string.continue_with_google : R.string.sign_in_with_google));
                    c06Var2.z.setText(getString(g.Q() ? R.string.continue_with_tiktok : R.string.sign_in_with_tiktok));
                    c06Var2.u.setText(getString(g.M() ? R.string.continue_with_email : R.string.sign_in_with_mailbox));
                    c06Var2.x.setText(getString(g.P() ? R.string.continue_with_phone : R.string.sign_in_with_phone));
                    UserInfo userInfoB3 = lVar.B();
                    int welcome_bonus = userInfoB3 != null ? userInfoB3.getWelcome_bonus() : 0;
                    Group group4 = c06Var2.s;
                    if (welcome_bonus > 0) {
                        group4.getClass();
                        group4.setVisibility(0);
                        textView3.setText(getString(R.string.get_coins_for_first_login, Integer.valueOf(welcome_bonus)));
                    } else {
                        group4.getClass();
                        group4.setVisibility(8);
                    }
                    c06Var = c06Var2;
                }
                this.I = c06Var;
            }
        }
        int iG = ji1.g(R.color.color_6ea2f8);
        String string = getString(R.string.login_bottom_text);
        string.getClass();
        String string2 = getString(R.string.user_protocol1);
        string2.getClass();
        String string3 = getString(R.string.user_protocol2);
        string3.getClass();
        int iT = StringsKt.T(string, string2, 0, false, 6);
        int iT2 = StringsKt.T(string, string3, 0, false, 6);
        TextView textView6 = saVar.s;
        gy1 gy1Var = gy1.b;
        textView6.setMovementMethod(bh7.t());
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(string);
        if (iT != -1) {
            z = false;
            spannableStringBuilder.setSpan(new lg3(iG, new tz5(this, 1), false), iT, string2.length() + iT, 33);
        } else {
            z = false;
        }
        if (iT2 != -1) {
            spannableStringBuilder.setSpan(new lg3(iG, new tz5(this, 2), z), iT2, string3.length() + iT2, 33);
        }
        textView6.setText(spannableStringBuilder);
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMActivity
    public final Class H() {
        return a.class;
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMActivity
    public final void J() {
        final int i2 = 0;
        LiveEventBus.get(EventBusConfigKt.EVENT_USER_LOGIN_SUCCESS).observe(this, new jc7(this) { // from class: sz5
            public final /* synthetic */ LoginNewActivity b;

            {
                this.b = this;
            }

            @Override // defpackage.jc7
            public final void onChanged(Object obj) {
                int i3 = i2;
                LoginNewActivity loginNewActivity = this.b;
                switch (i3) {
                    case 0:
                        int i4 = LoginNewActivity.L;
                        UserInfo userInfoB = xxa.a.B();
                        if ((userInfoB != null ? userInfoB.getAdd_welcome_bonus_success() : 0) > 0) {
                            rea.i(os6.a.e(), loginNewActivity.getString(R.string.receive_login_reward_success));
                            eq9.c("rs_audio_getGold.mp3");
                        }
                        loginNewActivity.setResult(AppConstants.LOGIN_ACTIVITY_RESULT_CODE);
                        loginNewActivity.finish();
                        break;
                    default:
                        UpdateUidPopupInfo updateUidPopupInfo = (UpdateUidPopupInfo) obj;
                        loginNewActivity.H = updateUidPopupInfo;
                        updateUidPopupInfo.getClass();
                        ChooseUidDialog chooseUidDialog = new ChooseUidDialog();
                        Bundle bundle = new Bundle();
                        bundle.putSerializable("key_popup_info", updateUidPopupInfo);
                        chooseUidDialog.setArguments(bundle);
                        w supportFragmentManager = loginNewActivity.getSupportFragmentManager();
                        supportFragmentManager.getClass();
                        chooseUidDialog.x(supportFragmentManager);
                        break;
                }
            }
        });
        final int i3 = 1;
        LiveEventBus.get(EventBusConfigKt.EVENT_LOGIN_NEED_SHOW_CHOOSE_DIALOG, UpdateUidPopupInfo.class).observe(this, new jc7(this) { // from class: sz5
            public final /* synthetic */ LoginNewActivity b;

            {
                this.b = this;
            }

            @Override // defpackage.jc7
            public final void onChanged(Object obj) {
                int i4 = i3;
                LoginNewActivity loginNewActivity = this.b;
                switch (i4) {
                    case 0:
                        int i5 = LoginNewActivity.L;
                        UserInfo userInfoB = xxa.a.B();
                        if ((userInfoB != null ? userInfoB.getAdd_welcome_bonus_success() : 0) > 0) {
                            rea.i(os6.a.e(), loginNewActivity.getString(R.string.receive_login_reward_success));
                            eq9.c("rs_audio_getGold.mp3");
                        }
                        loginNewActivity.setResult(AppConstants.LOGIN_ACTIVITY_RESULT_CODE);
                        loginNewActivity.finish();
                        break;
                    default:
                        UpdateUidPopupInfo updateUidPopupInfo = (UpdateUidPopupInfo) obj;
                        loginNewActivity.H = updateUidPopupInfo;
                        updateUidPopupInfo.getClass();
                        ChooseUidDialog chooseUidDialog = new ChooseUidDialog();
                        Bundle bundle = new Bundle();
                        bundle.putSerializable("key_popup_info", updateUidPopupInfo);
                        chooseUidDialog.setArguments(bundle);
                        w supportFragmentManager = loginNewActivity.getSupportFragmentManager();
                        supportFragmentManager.getClass();
                        chooseUidDialog.x(supportFragmentManager);
                        break;
                }
            }
        });
        getSupportFragmentManager().c0(this, new vz5(this));
        ((a) D()).f2126h.observe(this, new va3(7, new uz5(this, i3)));
        ((a) D()).f2127i.observe(this, new va3(7, new uz5(this, 2)));
    }

    public final void O() {
        String str = ((a) D()).k;
        String str2 = ((a) D()).l;
        str.getClass();
        str2.getClass();
        Intent intent = new Intent(this, (Class<?>) EnterEmailActivity.class);
        intent.putExtra("_pre_page_name", "singin");
        intent.putExtra("userScene", str);
        intent.putExtra("sceneName", str2);
        startActivity(intent);
        lt8.a.d("start", "email", ((a) D()).l, "singin", ((a) D()).k);
    }

    public final void P() {
        zy5 zy5Var = zy5.a;
        zy5.a.h("reelshort", "FacebookSdk isInitialized-->" + j0.p.get());
        CopyOnWriteArrayList copyOnWriteArrayList = dd8.a;
        dd8.d = SystemClock.elapsedRealtime();
        j0.l(AppConfig.INSTANCE.getApplication(), new vz5(this));
        lt8.a.d("start", "fb", ((a) D()).l, "singin", ((a) D()).k);
    }

    public final void Q() {
        if (((a) D()).s) {
            ((a) D()).s(this);
            return;
        }
        a aVar = (a) D();
        aVar.f2126h.setValue(UIStatus.STATE_SHOW_LOADING);
        aVar.i(new h63(16, aVar, this), new LoginViewModel$newGoogleLogin$2(aVar, this, null));
        lt8.a.d("start", "gp", aVar.l, "singin", aVar.k);
    }

    public final void R() {
        String str = ((a) D()).k;
        String str2 = ((a) D()).l;
        str.getClass();
        str2.getClass();
        Intent intent = new Intent(this, (Class<?>) PhoneLoginActivity.class);
        intent.putExtra("_pre_page_name", "singin");
        intent.putExtra("userScene", str);
        intent.putExtra("sceneName", str2);
        startActivity(intent);
        lt8.a.d("start", "phone", ((a) D()).l, "singin", ((a) D()).k);
    }

    public final void S() {
        UserInfo userInfoB = xxa.a.B();
        if (userInfoB != null ? userInfoB.getTkIfAvailable() : false) {
            rea.j(getString(R.string.tiktok_login_not_available));
            return;
        }
        CopyOnWriteArrayList copyOnWriteArrayList = dd8.a;
        dd8.d = SystemClock.elapsedRealtime();
        try {
            ((AuthApi) this.G.getValue()).authorize(new AuthRequest(((a) D()).n, "user.info.basic", ((a) D()).o, (String) ((a) D()).p.getValue(), false, null, null, 112, null), AuthApi.AuthMethod.TikTokApp);
        } catch (Exception e) {
            e.printStackTrace();
        }
        lt8.a.d("start", "tk", ((a) D()).l, "singin", ((a) D()).k);
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public final void onActivityResult(int i2, int i3, Intent intent) {
        super.onActivityResult(i2, i3, intent);
        try {
            if (i2 == 1) {
                ((a) D()).p(intent);
                Unit unit = Unit.a;
            } else {
                h hVar = this.E;
                if (hVar != null) {
                    hVar.a(i2, i3, intent);
                }
            }
        } catch (Throwable th) {
            th.printStackTrace();
            rea.i(this, ji1.o(R.string.login_fail));
            c cVar = lt8.a;
            String message = th.getMessage();
            if (message == null) {
                message = "LoginActivity onActivityResult Exception";
            }
            c.r(cVar, "", message, "binding", null, null, 120);
            Unit unit2 = Unit.a;
        }
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.CommonActivity, androidx.appcompat.app.AppCompatActivity, androidx.activity.ComponentActivity, android.app.Activity, android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) {
        q adapter;
        configuration.getClass();
        super.onConfigurationChanged(configuration);
        ((sa) C()).v.setBackground(L());
        int iA = z69.a(300.0f);
        if (N()) {
            d06 d06Var = this.J;
            if (d06Var == null || (adapter = d06Var.q.getAdapter()) == null) {
                return;
            }
            adapter.notifyDataSetChanged();
            return;
        }
        c06 c06Var = this.I;
        if (c06Var != null) {
            View view = c06Var.C;
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            layoutParams.width = iA;
            view.setLayoutParams(layoutParams);
            View view2 = c06Var.B;
            ViewGroup.LayoutParams layoutParams2 = view2.getLayoutParams();
            layoutParams2.width = iA;
            view2.setLayoutParams(layoutParams2);
            View view3 = c06Var.E;
            ViewGroup.LayoutParams layoutParams3 = view3.getLayoutParams();
            layoutParams3.width = iA;
            view3.setLayoutParams(layoutParams3);
            View view4 = c06Var.A;
            ViewGroup.LayoutParams layoutParams4 = view4.getLayoutParams();
            layoutParams4.width = iA;
            view4.setLayoutParams(layoutParams4);
        }
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.CommonActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        String str = this.D;
        if ((str != null && str.length() != 0) || (os6.a.e() != null && !xxa.a.Q())) {
            r34.g(getOnBackPressedDispatcher(), this, new uz5(this, 0));
            return;
        }
        com.newleaf.app.android.victor.common.h hVar = com.newleaf.app.android.victor.common.h.a;
        com.newleaf.app.android.victor.common.h.b("LoginNewActivity MainActivity.jump(this)");
        boolean z = MainActivity.P;
        Intent intent = new Intent(this, (Class<?>) MainActivity.class);
        intent.addFlags(67108864);
        startActivity(intent);
        finish();
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.CommonActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() {
        super.onDestroy();
        h hVar = this.E;
        if (hVar != null) {
            i0.f924i.a();
            hVar.a.remove(Integer.valueOf(CallbackManagerImpl$RequestCodeOffset.Login.toRequestCode()));
        }
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public final void onNewIntent(Intent intent) {
        intent.getClass();
        super.onNewIntent(intent);
        Uri data = intent.getData();
        if (data != null) {
            String queryParameter = data.getQueryParameter(Keys.WebAuth.REDIRECT_QUERY_ERROR_CODE);
            String queryParameter2 = data.getQueryParameter(Keys.WebAuth.REDIRECT_QUERY_ERROR_DESCRIPTION);
            zy5.a.e("--000--", "-- \n uri=" + data + "  \n errCode=" + queryParameter + "  \n description=" + queryParameter2 + " --");
        }
        AuthResponse authResponseFromIntent = ((AuthApi) this.G.getValue()).getAuthResponseFromIntent(intent, ((a) D()).o);
        if (authResponseFromIntent != null) {
            String authCode = authResponseFromIntent.getAuthCode();
            zy5 zy5Var = zy5.a;
            String authErrorDescription = authResponseFromIntent.getAuthErrorDescription();
            String state = authResponseFromIntent.getState();
            StringBuilder sbO = dv9.o("-- onNewIntent code=", authCode, "   ErrorDescription=", authErrorDescription, " state=");
            sbO.append(state);
            sbO.append(" --");
            zy5Var.f("--000--", sbO.toString());
            if (authCode != null && authCode.length() != 0) {
                a aVar = (a) D();
                String authCode2 = authResponseFromIntent.getAuthCode();
                authCode2.getClass();
                aVar.f2126h.setValue(UIStatus.STATE_SHOW_LOADING);
                Lazy lazy = com.newleaf.app.android.victor.util.c.a;
                com.newleaf.app.android.victor.util.c.c(null, "open.tiktokapis.com/v2/oauth/token/,open.tiktokapis.com/v2/user/info/", new LoginViewModel$queryToken$1(aVar, null), new LoginViewModel$queryToken$2(aVar, authCode2, null));
                return;
            }
            rea.j(ji1.o(R.string.login_fail));
            a.l(String.valueOf(authResponseFromIntent.getErrorCode()), "tiktok login failed: " + authResponseFromIntent.getAuthError());
        }
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.CommonActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onPause() {
        super.onPause();
        ((a) D()).g("main_scene", "singin");
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.CommonActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onResume() {
        super.onResume();
        com.newleaf.app.android.victor.base.mvvm.a.f(D(), "main_scene", "singin", this.D, null, false, null, null, 120);
        lt8.a.s1("singin");
    }
}
