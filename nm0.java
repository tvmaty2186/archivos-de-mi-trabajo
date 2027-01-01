package defpackage;

import android.view.View;
import android.view.ViewStub;
import android.widget.TextView;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.bean.InterestDetail;
import com.newleaf.app.android.victor.bean.SubScribeSuccessPopupInfo;
import com.newleaf.app.android.victor.bean.UserInfo;
import com.newleaf.app.android.victor.bean.UserInfoDetail;
import com.newleaf.app.android.victor.login.phone.BindPhoneActivity;
import com.newleaf.app.android.victor.login.phone.dialog.BindPhoneErrorDialog$State;
import com.newleaf.app.android.victor.login.phone.viewmodel.b;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class nm0 implements Function1 {
    public final /* synthetic */ int a;
    public final /* synthetic */ BindPhoneActivity b;

    public /* synthetic */ nm0(BindPhoneActivity bindPhoneActivity, int i2) {
        this.a = i2;
        this.b = bindPhoneActivity;
    }

    /* JADX WARN: Code duplicated, block: B:43:0x00c6  */
    /* JADX WARN: Code duplicated, block: B:45:0x00cc  */
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        View viewInflate;
        String strS;
        UserInfoDetail user_info;
        List<InterestDetail> benefitsList;
        int i2 = this.a;
        BindPhoneActivity bindPhoneActivity = this.b;
        switch (i2) {
            case 0:
                SubScribeSuccessPopupInfo subScribeSuccessPopupInfo = (SubScribeSuccessPopupInfo) obj;
                int i3 = BindPhoneActivity.I;
                int i4 = 2;
                BindPhoneActivity bindPhoneActivity2 = this.b;
                if (subScribeSuccessPopupInfo != null && (benefitsList = subScribeSuccessPopupInfo.getBenefitsList()) != null && (!benefitsList.isEmpty())) {
                    t57.l(bindPhoneActivity2, "chap_play_scene", "player", (56 & 8) != 0 ? "" : "123", (56 & 16) != 0 ? "" : "123333", (56 & 32) != 0 ? 0 : 1, ((b) bindPhoneActivity2.D()).t == 2 ? "phone_change" : "phone_binding", (56 & 128) != 0 ? "" : null, subScribeSuccessPopupInfo, bindPhoneActivity2.getSupportFragmentManager(), (56 & 1024) != 0 ? null : new y4(bindPhoneActivity2, i4));
                } else if (((b) bindPhoneActivity2.D()).t == 2) {
                    ViewStub viewStub = (ViewStub) ((u6) bindPhoneActivity2.C()).I.a;
                    if (viewStub != null && (viewInflate = viewStub.inflate()) != null) {
                        UserInfo userInfoB = xxa.a.B();
                        if (userInfoB == null || (user_info = userInfoB.getUser_info()) == null || (strS = user_info.getBindPhone()) == null) {
                            strS = bindPhoneActivity2.S();
                            if (strS == null) {
                                strS = "";
                            }
                        } else {
                            if (strS.length() <= 0) {
                                strS = null;
                            }
                            if (strS == null) {
                                strS = bindPhoneActivity2.S();
                                if (strS == null) {
                                    strS = "";
                                }
                            }
                        }
                        TextView textView = (TextView) viewInflate.findViewById(R.id.tv_success_desc);
                        if (textView != null) {
                            textView.setText(bindPhoneActivity2.getString(R.string.phone_number_change_success_tips, strS));
                        }
                        View viewFindViewById = viewInflate.findViewById(R.id.tv_back);
                        if (viewFindViewById != null) {
                            goa.n(new mm0(bindPhoneActivity2, 1), viewFindViewById);
                        }
                    }
                } else {
                    int i5 = pm0.m;
                    String string = bindPhoneActivity2.getString(R.string.link_phone_number_success);
                    String string2 = bindPhoneActivity2.getString(R.string.i_know);
                    nm0 nm0Var = new nm0(bindPhoneActivity2, i4);
                    pm0 pm0Var = new pm0(bindPhoneActivity2, BindPhoneErrorDialog$State.SUCCESS, string, string2);
                    pm0Var.k = nm0Var;
                    pm0Var.show();
                }
                break;
            case 1:
                Integer num = (Integer) obj;
                int i6 = BindPhoneActivity.I;
                if (num != null && num.intValue() == 20012) {
                    int i7 = pm0.m;
                    String string3 = bindPhoneActivity.getString(R.string.already_linked_phone_number_des);
                    String string4 = bindPhoneActivity.getString(R.string.use_another_number);
                    cb cbVar = new cb(29);
                    pm0 pm0Var2 = new pm0(bindPhoneActivity, BindPhoneErrorDialog$State.ERROR, string3, string4);
                    pm0Var2.k = cbVar;
                    pm0Var2.show();
                }
                break;
            default:
                int i8 = BindPhoneActivity.I;
                ((pm0) obj).getClass();
                bindPhoneActivity.finish();
                break;
        }
        return Unit.a;
    }
}
