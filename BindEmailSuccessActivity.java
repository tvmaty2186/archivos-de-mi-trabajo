package com.newleaf.app.android.victor.rewards.bindemail;

import android.content.Intent;
import android.graphics.Color;
import android.widget.TextView;
import com.jeremyliao.liveeventbus.LiveEventBus;
import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.base.mvvm.BaseVMActivity;
import com.newleaf.app.android.victor.config.EventBusConfigKt;
import com.newleaf.app.android.victor.rewards.bindemail.BindEmailSuccessActivity;
import com.newleaf.app.android.victor.view.CustomBackgroundLinearDrawable$Angle;
import defpackage.b0;
import defpackage.cd1;
import defpackage.goa;
import defpackage.lt8;
import defpackage.qx1;
import defpackage.rx1;
import defpackage.s6;
import defpackage.v10;
import defpackage.w69;
import defpackage.x57;
import defpackage.xx1;
import io.bidmachine.protobuf.EventTypeExtended;
import java.util.LinkedHashMap;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/newleaf/app/android/victor/rewards/bindemail/BindEmailSuccessActivity;", "Lcom/newleaf/app/android/victor/base/mvvm/BaseVMActivity;", "Ls6;", "Lx57;", "<init>", "()V", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class BindEmailSuccessActivity extends BaseVMActivity<s6, x57> {
    public static final /* synthetic */ int H = 0;
    public String E;
    public int F;
    public String G;

    public BindEmailSuccessActivity() {
        super(0);
        this.E = "";
        this.G = "reward";
    }

    public static xx1 K() {
        return new xx1(cd1.k(new rx1(cd1.k(new qx1(Color.parseColor("#00000000"), 0.75f), new qx1(Color.parseColor("#280202"), 0.9f), new qx1(Color.parseColor("#610000"), 1.0f)), CustomBackgroundLinearDrawable$Angle.LEFT_BOTTOM_TO_RIGHT_TOP)), 0.0f, null, 0.0f, 0.0f, null, 0.0f, 0.0f, EventTypeExtended.EVENT_TYPE_EXTENDED_REQUEST_DESTROYED_VALUE);
    }

    public static void L(String str, String str2) {
        LinkedHashMap linkedHashMapN = v10.n("_scene_name", "main_scene", "_page_name", "bind_email");
        linkedHashMapN.put("_action", str);
        linkedHashMapN.put("email_info", str2);
        lt8.a.I("m_custom_event", "bind_email_page_cilck_v2", linkedHashMapN);
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMActivity
    public final int B() {
        return 0;
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMActivity
    public final int E() {
        return R.layout.activity_bind_email_success;
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMActivity
    public final void F() {
        Intent intent = getIntent();
        if (intent != null) {
            String stringExtra = intent.getStringExtra("email");
            if (stringExtra == null) {
                stringExtra = "";
            }
            this.E = stringExtra;
            String stringExtra2 = intent.getStringExtra("scene");
            this.G = stringExtra2 != null ? stringExtra2 : "";
            this.F = intent.getIntExtra("rewardBonus", 0);
        }
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMActivity
    public final void G() {
        new w69(this, new b0(this, 26));
        s6 s6Var = (s6) C();
        s6Var.q.setBackground(K());
        boolean zB = Intrinsics.b(this.G, "reward");
        TextView textView = s6Var.u;
        if (zB) {
            textView.setText(getString(R.string.bind_email_success_sub_title_with_reward));
        } else {
            textView.setText(getString(R.string.bind_email_success_sub_title));
        }
        final int i2 = 0;
        goa.n(new Function0(this) { // from class: gm0
            public final /* synthetic */ BindEmailSuccessActivity b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i3 = i2;
                BindEmailSuccessActivity bindEmailSuccessActivity = this.b;
                switch (i3) {
                    case 0:
                        BindEmailSuccessActivity.L("success_page_back", bindEmailSuccessActivity.E);
                        bindEmailSuccessActivity.finish();
                        break;
                    default:
                        BindEmailSuccessActivity.L("success_page_confirm", bindEmailSuccessActivity.E);
                        bindEmailSuccessActivity.finish();
                        break;
                }
                return Unit.a;
            }
        }, s6Var.r);
        final int i3 = 1;
        goa.n(new Function0(this) { // from class: gm0
            public final /* synthetic */ BindEmailSuccessActivity b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i4 = i3;
                BindEmailSuccessActivity bindEmailSuccessActivity = this.b;
                switch (i4) {
                    case 0:
                        BindEmailSuccessActivity.L("success_page_back", bindEmailSuccessActivity.E);
                        bindEmailSuccessActivity.finish();
                        break;
                    default:
                        BindEmailSuccessActivity.L("success_page_confirm", bindEmailSuccessActivity.E);
                        bindEmailSuccessActivity.finish();
                        break;
                }
                return Unit.a;
            }
        }, s6Var.t);
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMActivity
    public final Class H() {
        return x57.class;
    }

    @Override // android.app.Activity
    public final void finish() {
        super.finish();
        if (this.F != -1) {
            LiveEventBus.get(EventBusConfigKt.EVENT_BIND_EMAIL_SUCCESS_AND_BACK, Integer.TYPE).post(Integer.valueOf(this.F));
        }
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.CommonActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onResume() {
        super.onResume();
        L("success_page_show", this.E);
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMActivity
    public final void J() {
    }
}
