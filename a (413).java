package com.newleaf.app.android.victor.login.email.v2;

import android.widget.TextView;
import androidx.appcompat.widget.AppCompatEditText;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.base.mvvm.BaseVMActivity;
import defpackage.ji1;
import defpackage.ki1;
import defpackage.lt8;
import defpackage.u93;
import defpackage.v10;
import defpackage.w7;
import defpackage.y02;
import java.util.LinkedHashMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class a implements Function0 {
    public final /* synthetic */ int a;
    public final /* synthetic */ w7 b;
    public final /* synthetic */ BaseVMActivity c;

    public /* synthetic */ a(w7 w7Var, BaseVMActivity baseVMActivity, int i2) {
        this.a = i2;
        this.b = w7Var;
        this.c = baseVMActivity;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:27:0x00cd  */
    /* JADX WARN: Code duplicated, block: B:28:0x00d0  */
    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        String str;
        int i2 = this.a;
        BaseVMActivity baseVMActivity = this.c;
        w7 w7Var = this.b;
        switch (i2) {
            case 0:
                BindEmailActivityV3 bindEmailActivityV3 = (BindEmailActivityV3) baseVMActivity;
                int i3 = BindEmailActivityV3.F;
                AppCompatEditText appCompatEditText = w7Var.r;
                TextView textView = w7Var.v;
                String strJ = y02.j(appCompatEditText);
                String str2 = ((u93) bindEmailActivityV3.D()).j;
                switch (str2.hashCode()) {
                    case -934326481:
                        if (!str2.equals("reward")) {
                            str = "";
                        } else {
                            str = "bind_email_task";
                        }
                        break;
                    case -854390902:
                        if (!str2.equals("bind_dialog")) {
                            str = "";
                        } else {
                            str = "bind_email_reward_new";
                        }
                        break;
                    case 3169028:
                        if (!str2.equals("gems")) {
                            str = "";
                        } else {
                            str = "bind_email_task";
                        }
                        break;
                    case 1985941072:
                        str = "setting";
                        if (!str2.equals("setting")) {
                            str = "";
                        }
                        break;
                    default:
                        str = "";
                        break;
                }
                strJ.getClass();
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                linkedHashMap.put("_scene_name", "main_scene");
                linkedHashMap.put("_page_name", "email_bind");
                linkedHashMap.put("_action", "continue_click");
                linkedHashMap.put("sub_page", "email_login");
                linkedHashMap.put("email", strJ);
                linkedHashMap.put("entry", str);
                lt8.a.I("m_custom_event", "email_bind_page_click", linkedHashMap);
                if (strJ.length() <= 254) {
                    if (!ji1.z(strJ)) {
                        textView.getClass();
                        textView.setVisibility(0);
                        textView.setText(bindEmailActivityV3.getString(R.string.bind_email_input_valid_email));
                        appCompatEditText.setSelected(false);
                        appCompatEditText.setActivated(true);
                    } else {
                        ki1.C(androidx.lifecycle.b.a(bindEmailActivityV3), null, null, new BindEmailActivityV3$initView$2$3$1(bindEmailActivityV3, strJ, null), 3);
                    }
                }
                break;
            default:
                EnterEmailActivity enterEmailActivity = (EnterEmailActivity) baseVMActivity;
                int i4 = EnterEmailActivity.F;
                AppCompatEditText appCompatEditText2 = w7Var.r;
                TextView textView2 = w7Var.v;
                String string = StringsKt.x0(appCompatEditText2.getEditableText().toString()).toString();
                string.getClass();
                LinkedHashMap linkedHashMapN = v10.n("_scene_name", "main_scene", "_page_name", "email_login");
                linkedHashMapN.put("_action", "continue_click");
                linkedHashMapN.put("sub_page", "email_login");
                linkedHashMapN.put("email", string);
                lt8.a.I("m_custom_event", "email_login_page_click", linkedHashMapN);
                if (string.length() <= 254) {
                    if (!ji1.z(string)) {
                        textView2.getClass();
                        textView2.setVisibility(0);
                        textView2.setText(enterEmailActivity.getString(R.string.invalid_email_format_tips));
                        appCompatEditText2.setSelected(false);
                        appCompatEditText2.setActivated(true);
                    } else {
                        ki1.C(androidx.lifecycle.b.a(enterEmailActivity), null, null, new EnterEmailActivity$initView$2$3$1(enterEmailActivity, string, null), 3);
                    }
                }
                break;
        }
        return Unit.a;
    }
}
