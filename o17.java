package defpackage;

import android.content.Context;
import android.graphics.Color;
import android.os.Bundle;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.login.email.v2.BindEmailActivityV3;
import com.newleaf.app.android.victor.manager.l;
import com.newleaf.app.android.victor.report.kissreport.c;
import com.newleaf.app.android.victor.util.g;
import com.newleaf.app.android.victor.view.CustomBackgroundLinearDrawable$Angle;
import com.vungle.ads.internal.protos.Sdk;
import java.util.ArrayList;
import java.util.Arrays;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.a;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class o17 extends xe0 {
    public static final /* synthetic */ int n = 0;
    public final int l;
    public final Lazy m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o17(Context context, int i2) {
        super(context);
        context.getClass();
        this.l = i2;
        this.m = a.b(new xr2(this, 17));
    }

    public static xx1 r() {
        ArrayList arrayListK = cd1.k(new qx1(Color.parseColor("#00000000"), 1.0f));
        CustomBackgroundLinearDrawable$Angle customBackgroundLinearDrawable$Angle = CustomBackgroundLinearDrawable$Angle.TOP_BOTTOM;
        return new xx1(cd1.k(new rx1(arrayListK, customBackgroundLinearDrawable$Angle)), z69.a(16.0f), new rx1(cd1.k(new qx1(Color.parseColor("#FF8C8C"), 0.0f), new qx1(Color.parseColor("#33C76B6B"), 0.15f), new qx1(Color.parseColor("#33C76B6B"), 1.0f)), customBackgroundLinearDrawable$Angle), z69.a(1.0f), 0.0f, null, 0.0f, 0.0f, 496);
    }

    @Override // defpackage.qk2
    public final String b() {
        return null;
    }

    @Override // defpackage.td0
    public final void h() {
        s();
    }

    @Override // defpackage.xe0, defpackage.td0, defpackage.pk1, android.app.Dialog
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        wk2 wk2Var = (wk2) this.m.getValue();
        wk2Var.q.setBackground(r());
        ConstraintLayout constraintLayout = wk2Var.s;
        constraintLayout.getClass();
        jr0.O(constraintLayout, goa.g(16.0f));
        AppCompatTextView appCompatTextView = wk2Var.v;
        appCompatTextView.getClass();
        appCompatTextView.post(new iw9(9, appCompatTextView, new String[]{"#FFBD7A", "#FFF7F4", "#FFBD7A"}));
        AppCompatTextView appCompatTextView2 = wk2Var.u;
        String string = this.d.getString(R.string.new_bind_email_dialog_action);
        string.getClass();
        final int i2 = 1;
        appCompatTextView2.setText(String.format(string, Arrays.copyOf(new Object[]{String.valueOf(this.l)}, 1)));
        final int i3 = 0;
        goa.n(new Function0(this) { // from class: n17
            public final /* synthetic */ o17 b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i4 = i3;
                o17 o17Var = this.b;
                switch (i4) {
                    case 0:
                        c.i0(lt8.a, "confirm", "bind_email_reward_new", "main_scene", "profile_main", null, 48);
                        int i5 = BindEmailActivityV3.F;
                        Context context = o17Var.d;
                        context.getClass();
                        te6.o0(context, "bind_dialog", "profile_main");
                        o17Var.dismiss();
                        break;
                    default:
                        c.i0(lt8.a, "close", "bind_email_reward_new", "main_scene", "profile_main", null, 48);
                        o17Var.dismiss();
                        break;
                }
                return Unit.a;
            }
        }, wk2Var.r);
        goa.n(new Function0(this) { // from class: n17
            public final /* synthetic */ o17 b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i4 = i2;
                o17 o17Var = this.b;
                switch (i4) {
                    case 0:
                        c.i0(lt8.a, "confirm", "bind_email_reward_new", "main_scene", "profile_main", null, 48);
                        int i5 = BindEmailActivityV3.F;
                        Context context = o17Var.d;
                        context.getClass();
                        te6.o0(context, "bind_dialog", "profile_main");
                        o17Var.dismiss();
                        break;
                    default:
                        c.i0(lt8.a, "close", "bind_email_reward_new", "main_scene", "profile_main", null, 48);
                        o17Var.dismiss();
                        break;
                }
                return Unit.a;
            }
        }, wk2Var.t);
        s();
    }

    public final void s() {
        Lazy lazy = this.m;
        try {
            m(Sdk.SDKError.Reason.JSON_PARAMS_ENCODE_ERROR_VALUE, Sdk.SDKError.Reason.JSON_PARAMS_ENCODE_ERROR_VALUE, ((wk2) lazy.getValue()).t, ((wk2) lazy.getValue()).s);
            ((wk2) lazy.getValue()).q.setBackground(r());
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override // defpackage.xe0, defpackage.td0, android.app.Dialog
    public final void show() {
        super.show();
        g gVar = g.a;
        int iD = g.d() + 1;
        g58 g58Var = g.b;
        if (g58Var == null) {
            Intrinsics.h("preferences");
            throw null;
        }
        l lVar = xxa.a;
        g58Var.h(iD, lVar.A() + "#bind_dialog_popup_total_count");
        int iB = g.b() + 1;
        g58 g58Var2 = g.b;
        if (g58Var2 == null) {
            Intrinsics.h("preferences");
            throw null;
        }
        g58Var2.h(iB, lVar.A() + "#bind_dialog_popup_daily_count");
        c.i0(lt8.a, "show", "bind_email_reward_new", "main_scene", "profile_main", null, 48);
    }
}
