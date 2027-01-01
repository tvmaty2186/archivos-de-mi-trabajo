package com.newleaf.app.android.victor.rewards.bindemail;

import android.graphics.Color;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatEditText;
import com.jeremyliao.liveeventbus.LiveEventBus;
import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.base.mvvm.BaseVMActivity;
import com.newleaf.app.android.victor.config.EventBusConfigKt;
import com.newleaf.app.android.victor.view.CustomBackgroundLinearDrawable$Angle;
import defpackage.c0;
import defpackage.cd1;
import defpackage.f0;
import defpackage.goa;
import defpackage.hb;
import defpackage.hm0;
import defpackage.im0;
import defpackage.ji1;
import defpackage.jm0;
import defpackage.ki1;
import defpackage.lm0;
import defpackage.qd0;
import defpackage.qx1;
import defpackage.rx1;
import defpackage.t6;
import defpackage.w34;
import defpackage.w69;
import defpackage.xa;
import defpackage.xx1;
import defpackage.y02;
import io.bidmachine.protobuf.EventTypeExtended;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/newleaf/app/android/victor/rewards/bindemail/BindEmailV2Activity;", "Lcom/newleaf/app/android/victor/base/mvvm/BaseVMActivity;", "Lt6;", "Llm0;", "<init>", "()V", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class BindEmailV2Activity extends BaseVMActivity<t6, lm0> {
    public static final /* synthetic */ int G = 0;
    public final Lazy E;
    public boolean F;

    public BindEmailV2Activity() {
        super(0);
        this.E = kotlin.a.b(new qd0(this, 4));
    }

    public static xx1 K() {
        return new xx1(cd1.k(new rx1(cd1.k(new qx1(Color.parseColor("#00000000"), 0.75f), new qx1(Color.parseColor("#280202"), 0.9f), new qx1(Color.parseColor("#610000"), 1.0f)), CustomBackgroundLinearDrawable$Angle.LEFT_BOTTOM_TO_RIGHT_TOP)), 0.0f, null, 0.0f, 0.0f, null, 0.0f, 0.0f, EventTypeExtended.EVENT_TYPE_EXTENDED_REQUEST_DESTROYED_VALUE);
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMActivity
    public final int B() {
        return 0;
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMActivity
    public final int E() {
        return R.layout.activity_bind_email_v2;
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMActivity
    public final void F() {
        this.D.getClass();
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMActivity
    public final void G() {
        new w69(this, new hm0(this, 0));
        final t6 t6Var = (t6) C();
        AppCompatEditText appCompatEditText = t6Var.r;
        appCompatEditText.postDelayed(new im0(0, t6Var, this), 200L);
        w34.l(appCompatEditText);
        w34.m(appCompatEditText);
        t6Var.q.setBackground(K());
        goa.n(new c0(15, this, t6Var), t6Var.s);
        goa.n(new Function0() { // from class: com.newleaf.app.android.victor.rewards.bindemail.e
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i2 = BindEmailV2Activity.G;
                t6 t6Var2 = t6Var;
                AppCompatEditText appCompatEditText2 = t6Var2.r;
                TextView textView = t6Var2.v;
                String strJ = y02.j(appCompatEditText2);
                BindEmailV2Activity bindEmailV2Activity = this;
                ((lm0) bindEmailV2Activity.D()).j((12 & 4) != 0 ? -1 : 1, "bind_page_verify", strJ, "");
                if (strJ.length() > 254) {
                    ((lm0) bindEmailV2Activity.D()).j(0, "bind_page_verify_complete", strJ, "6200200");
                    return Unit.a;
                }
                if (ji1.z(strJ)) {
                    ki1.C(androidx.lifecycle.b.a(bindEmailV2Activity), null, null, new BindEmailV2Activity$initView$2$3$1(bindEmailV2Activity, strJ, null), 3);
                    return Unit.a;
                }
                textView.getClass();
                textView.setVisibility(0);
                textView.setText(bindEmailV2Activity.getString(R.string.bind_email_input_valid_email));
                appCompatEditText2.setSelected(false);
                appCompatEditText2.setActivated(true);
                ((lm0) bindEmailV2Activity.D()).j(0, "bind_page_verify_complete", strJ, "6200201");
                return Unit.a;
            }
        }, t6Var.w);
        appCompatEditText.setOnFocusChangeListener(new jm0(t6Var, 0));
        goa.a(appCompatEditText, new hb(9, this, t6Var));
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMActivity
    public final Class H() {
        return lm0.class;
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMActivity
    public final void J() {
        ((lm0) D()).g.observe(this, new f0(7, new hm0(this, 1)));
        LiveEventBus.get(EventBusConfigKt.EVENT_BIND_EMAIL_ACTIVITY_FINISH).observe(this, new xa(this, 3));
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.CommonActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onResume() {
        super.onResume();
        ((lm0) D()).j((12 & 4) != 0 ? -1 : 1, "bind_page_show", StringsKt.x0(((t6) C()).r.getEditableText().toString()).toString(), "");
    }
}
