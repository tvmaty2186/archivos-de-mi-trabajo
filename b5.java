package defpackage;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.text.method.ScrollingMovementMethod;
import android.view.View;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.base.BaseBean;
import com.newleaf.app.android.victor.base.multitype.ItemViewDelegate;
import com.newleaf.app.android.victor.base.multitype.ObservableListMultiTypeAdapter;
import com.newleaf.app.android.victor.bean.AccountBannedInfo;
import com.newleaf.app.android.victor.bean.NewVipBenefitsDesc;
import com.newleaf.app.android.victor.common.i;
import com.newleaf.app.android.victor.report.kissreport.c;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.a;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class b5 extends xe0 {
    public final /* synthetic */ int l = 0;
    public final Lazy m;
    public final BaseBean n;
    public Object o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b5(FragmentActivity fragmentActivity, NewVipBenefitsDesc newVipBenefitsDesc) {
        super(fragmentActivity);
        fragmentActivity.getClass();
        this.n = newVipBenefitsDesc;
        this.m = a.b(new xr2(this, 22));
        this.o = a.b(new xt6(22));
    }

    public static Unit r(b5 b5Var) {
        i.a(((NewVipBenefitsDesc) b5Var.n).getMNoticeDetail(), 0, null, null, 0, 0, 0, null, null, "vip_interest_ad", null, 0, 0, null, null, null, 130046);
        c cVar = lt8.a;
        c.i0(cVar, "confirm", "vip_interest_ad", "main_scene", "discover", null, 48);
        cVar.j1("appEntry_click", "vip_interest_ad", null);
        super.dismiss();
        return Unit.a;
    }

    public static Unit s(b5 b5Var) {
        c.i0(lt8.a, "close", "vip_interest_ad", "main_scene", "discover", null, 48);
        super.dismiss();
        return Unit.a;
    }

    @Override // defpackage.qk2
    public final String b() {
        switch (this.l) {
            case 0:
                return "account_banned";
            default:
                return null;
        }
    }

    @Override // defpackage.td0
    public final void h() {
        switch (this.l) {
            case 0:
                u();
                break;
            default:
                n(t().s, t().r, 60);
                break;
        }
    }

    @Override // defpackage.xe0, defpackage.td0, defpackage.pk1, android.app.Dialog
    public final void onCreate(Bundle bundle) {
        int i2 = this.l;
        final int i3 = 1;
        BaseBean baseBean = this.n;
        final int i4 = 0;
        switch (i2) {
            case 0:
                AccountBannedInfo accountBannedInfo = (AccountBannedInfo) baseBean;
                super.onCreate(bundle);
                setCanceledOnTouchOutside(false);
                si2 si2Var = (si2) this.m.getValue();
                if (si2Var != null) {
                    AppCompatTextView appCompatTextView = si2Var.r;
                    AppCompatTextView appCompatTextView2 = si2Var.t;
                    AppCompatTextView appCompatTextView3 = si2Var.s;
                    appCompatTextView3.setPaintFlags(8);
                    goa.n(new Function0(this) { // from class: x4
                        public final /* synthetic */ b5 b;

                        {
                            this.b = this;
                        }

                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            int i5 = i4;
                            b5 b5Var = this.b;
                            switch (i5) {
                                case 0:
                                    String strJ = iw6.J("Purchase Failed", "", "", "", "");
                                    if (strJ != null) {
                                        Uri uri = Uri.parse(strJ);
                                        Context context = b5Var.d;
                                        if (context != null) {
                                            try {
                                                context.startActivity(new Intent("android.intent.action.VIEW", uri));
                                            } catch (Exception unused) {
                                                rv.B("open feedback webView failed");
                                            }
                                        }
                                    }
                                    b5Var.dismiss();
                                    break;
                                default:
                                    b5Var.dismiss();
                                    break;
                            }
                            return Unit.a;
                        }
                    }, appCompatTextView3);
                    goa.n(new Function0(this) { // from class: x4
                        public final /* synthetic */ b5 b;

                        {
                            this.b = this;
                        }

                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            int i5 = i3;
                            b5 b5Var = this.b;
                            switch (i5) {
                                case 0:
                                    String strJ = iw6.J("Purchase Failed", "", "", "", "");
                                    if (strJ != null) {
                                        Uri uri = Uri.parse(strJ);
                                        Context context = b5Var.d;
                                        if (context != null) {
                                            try {
                                                context.startActivity(new Intent("android.intent.action.VIEW", uri));
                                            } catch (Exception unused) {
                                                rv.B("open feedback webView failed");
                                            }
                                        }
                                    }
                                    b5Var.dismiss();
                                    break;
                                default:
                                    b5Var.dismiss();
                                    break;
                            }
                            return Unit.a;
                        }
                    }, appCompatTextView2);
                    if (!TextUtils.isEmpty(accountBannedInfo != null ? accountBannedInfo.getContent() : null)) {
                        appCompatTextView.setText(accountBannedInfo != null ? accountBannedInfo.getContent() : null);
                        appCompatTextView.setMovementMethod(ScrollingMovementMethod.getInstance());
                    }
                    if (!TextUtils.isEmpty(accountBannedInfo != null ? accountBannedInfo.getTitle() : null)) {
                        si2Var.u.setText(accountBannedInfo != null ? accountBannedInfo.getTitle() : null);
                    }
                    if (!TextUtils.isEmpty(accountBannedInfo != null ? accountBannedInfo.getOk_button_text() : null)) {
                        appCompatTextView2.setText(accountBannedInfo != null ? accountBannedInfo.getOk_button_text() : null);
                    }
                }
                u();
                setOnDismissListener(new y4(this, i4));
                break;
            default:
                super.onCreate(bundle);
                goa.n(new Function0(this) { // from class: b57
                    public final /* synthetic */ b5 b;

                    {
                        this.b = this;
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        int i5 = i4;
                        b5 b5Var = this.b;
                        switch (i5) {
                            case 0:
                                return b5.s(b5Var);
                            default:
                                return b5.r(b5Var);
                        }
                    }
                }, t().s);
                NewVipBenefitsDesc newVipBenefitsDesc = (NewVipBenefitsDesc) baseBean;
                xk2 xk2VarT = t();
                if (xk2VarT != null) {
                    TextView textView = xk2VarT.u;
                    RecyclerView recyclerView = xk2VarT.t;
                    ConstraintLayout constraintLayout = xk2VarT.q;
                    constraintLayout.getClass();
                    jr0.O(constraintLayout, goa.e(12.0f));
                    textView.getClass();
                    jr0.O(textView, goa.e(4.0f));
                    xk2VarT.v.setText(newVipBenefitsDesc.getPopTitle());
                    recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));
                    recyclerView.addItemDecoration(new rl9(0, goa.e(8.0f), 0, 0));
                    ObservableListMultiTypeAdapter observableListMultiTypeAdapter = new ObservableListMultiTypeAdapter(newVipBenefitsDesc.getBenefitsList());
                    observableListMultiTypeAdapter.register(String.class, (ItemViewDelegate) new c57(xk2VarT.j, 4, R.layout.item_vip_new_benefits_layout));
                    recyclerView.setAdapter(observableListMultiTypeAdapter);
                    xk2VarT.x.setBackground((xx1) ((Lazy) this.o).getValue());
                    recyclerView.post(new zo6(xk2VarT, 15));
                    goa.n(new Function0(this) { // from class: b57
                        public final /* synthetic */ b5 b;

                        {
                            this.b = this;
                        }

                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            int i5 = i3;
                            b5 b5Var = this.b;
                            switch (i5) {
                                case 0:
                                    return b5.s(b5Var);
                                default:
                                    return b5.r(b5Var);
                            }
                        }
                    }, textView);
                }
                n(t().s, t().r, 60);
                break;
        }
    }

    @Override // defpackage.xe0, defpackage.td0, android.app.Dialog
    public void show() {
        switch (this.l) {
            case 1:
                try {
                    super.show();
                    c cVar = lt8.a;
                    c.i0(cVar, "show", "vip_interest_ad", "main_scene", "discover", null, 48);
                    cVar.j1("appEntry_show", "vip_interest_ad", null);
                } catch (Exception e) {
                    e.printStackTrace();
                    return;
                }
                break;
            default:
                super.show();
                break;
        }
    }

    public xk2 t() {
        return (xk2) this.m.getValue();
    }

    public void u() {
        View view;
        Lazy lazy = this.m;
        try {
            Activity activityD = os6.a.d();
            if (activityD == null) {
                return;
            }
            o(0, 0);
            si2 si2Var = (si2) lazy.getValue();
            int iE = goa.e(32.0f) + goa.e(16.0f) + goa.e(24.0f) + goa.e(32.0f) + goa.e(20.0f) + goa.e(51.0f) + goa.e(30.0f);
            if (u8b.n(activityD)) {
                si2Var.q.z(0.8f, iE);
            } else {
                si2Var.q.z(0.7f, iE);
            }
            si2 si2Var2 = (si2) lazy.getValue();
            if (si2Var2 == null || (view = si2Var2.d) == null) {
                return;
            }
            view.post(new z4(this, 0));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void v(Function0 function0) {
        this.o = (i7a) function0;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b5(Context context, AccountBannedInfo accountBannedInfo) {
        super(context);
        context.getClass();
        this.n = accountBannedInfo;
        this.m = a.b(new a5(this, 0));
    }
}
