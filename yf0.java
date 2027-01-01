package defpackage;

import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.base.UIStatus;
import com.newleaf.app.android.victor.login.phone.bean.InputState;
import com.newleaf.app.android.victor.login.phone.bean.PhoneLoginState;
import com.newleaf.app.android.victor.login.phone.common.BasePhoneLoginActivity;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class yf0 implements Function1 {
    public final /* synthetic */ int a;
    public final /* synthetic */ BasePhoneLoginActivity b;

    public /* synthetic */ yf0(BasePhoneLoginActivity basePhoneLoginActivity, int i2) {
        this.a = i2;
        this.b = basePhoneLoginActivity;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i2;
        int i3 = this.a;
        BasePhoneLoginActivity basePhoneLoginActivity = this.b;
        switch (i3) {
            case 0:
                Lazy lazy = basePhoneLoginActivity.E;
                UIStatus uIStatus = (UIStatus) obj;
                int i4 = BasePhoneLoginActivity.G;
                i2 = uIStatus != null ? bg0.$EnumSwitchMapping$0[uIStatus.ordinal()] : -1;
                if (i2 == 1) {
                    ((xw5) lazy.getValue()).show();
                } else if (i2 != 2) {
                    ((xw5) lazy.getValue()).dismiss();
                } else {
                    ((xw5) lazy.getValue()).dismiss();
                }
                break;
            case 1:
                int i5 = BasePhoneLoginActivity.G;
                ConstraintLayout constraintLayoutX = basePhoneLoginActivity.X();
                if (constraintLayoutX != null) {
                    BasePhoneLoginActivity.c0(constraintLayoutX, InputState.FOCUSED);
                }
                TextView textViewZ = basePhoneLoginActivity.Z();
                if (textViewZ != null) {
                    textViewZ.setVisibility(8);
                }
                TextView textViewK = basePhoneLoginActivity.K();
                if (textViewK != null) {
                    basePhoneLoginActivity.L(textViewK);
                }
                break;
            case 2:
                int i6 = BasePhoneLoginActivity.G;
                ConstraintLayout constraintLayoutV = basePhoneLoginActivity.V();
                if (constraintLayoutV != null) {
                    BasePhoneLoginActivity.c0(constraintLayoutV, InputState.FOCUSED);
                }
                TextView textViewK2 = basePhoneLoginActivity.K();
                if (textViewK2 != null) {
                    basePhoneLoginActivity.L(textViewK2);
                }
                break;
            case 3:
                Integer num = (Integer) obj;
                int i7 = BasePhoneLoginActivity.G;
                if (num.intValue() > 0) {
                    TextView textViewA0 = basePhoneLoginActivity.a0();
                    if (textViewA0 != null) {
                        textViewA0.setEnabled(false);
                    }
                    TextView textViewA1 = basePhoneLoginActivity.a0();
                    if (textViewA1 != null) {
                        textViewA1.setText(num + "s");
                    }
                } else {
                    TextView textViewA2 = basePhoneLoginActivity.a0();
                    if (textViewA2 != null) {
                        textViewA2.setEnabled(true);
                    }
                    TextView textViewA3 = basePhoneLoginActivity.a0();
                    if (textViewA3 != null) {
                        textViewA3.setText(basePhoneLoginActivity.getString(R.string.get_sms_code));
                    }
                }
                break;
            default:
                PhoneLoginState phoneLoginState = (PhoneLoginState) obj;
                int i8 = BasePhoneLoginActivity.G;
                i2 = phoneLoginState != null ? bg0.$EnumSwitchMapping$1[phoneLoginState.ordinal()] : -1;
                if (i2 == 1) {
                    ConstraintLayout constraintLayoutX2 = basePhoneLoginActivity.X();
                    if (constraintLayoutX2 != null) {
                        BasePhoneLoginActivity.c0(constraintLayoutX2, InputState.ERROR);
                    }
                    TextView textViewZ2 = basePhoneLoginActivity.Z();
                    if (textViewZ2 != null) {
                        textViewZ2.setTextColor(pq1.getColor(basePhoneLoginActivity, R.color.texticon_brand_normal));
                    }
                    TextView textViewZ3 = basePhoneLoginActivity.Z();
                    if (textViewZ3 != null) {
                        textViewZ3.setText(basePhoneLoginActivity.getString(R.string.enter_invalid_phone_number_des));
                    }
                    TextView textViewZ4 = basePhoneLoginActivity.Z();
                    if (textViewZ4 != null) {
                        textViewZ4.setVisibility(0);
                    }
                } else if (i2 == 2) {
                    ConstraintLayout constraintLayoutV2 = basePhoneLoginActivity.V();
                    if (constraintLayoutV2 != null) {
                        BasePhoneLoginActivity.c0(constraintLayoutV2, InputState.NORMAL);
                    }
                    TextView textViewM = basePhoneLoginActivity.M();
                    if (textViewM != null) {
                        textViewM.setTextColor(pq1.getColor(basePhoneLoginActivity, R.color.texticon_quaternary));
                    }
                    TextView textViewM2 = basePhoneLoginActivity.M();
                    if (textViewM2 != null) {
                        textViewM2.setText(basePhoneLoginActivity.getString(R.string.already_send_code_des));
                    }
                    TextView textViewM3 = basePhoneLoginActivity.M();
                    if (textViewM3 != null) {
                        textViewM3.setVisibility(0);
                    }
                } else if (i2 == 3) {
                    ConstraintLayout constraintLayoutV3 = basePhoneLoginActivity.V();
                    if (constraintLayoutV3 != null) {
                        BasePhoneLoginActivity.c0(constraintLayoutV3, InputState.ERROR);
                    }
                    TextView textViewM4 = basePhoneLoginActivity.M();
                    if (textViewM4 != null) {
                        textViewM4.setTextColor(pq1.getColor(basePhoneLoginActivity, R.color.texticon_brand_normal));
                    }
                    TextView textViewM5 = basePhoneLoginActivity.M();
                    if (textViewM5 != null) {
                        textViewM5.setText(basePhoneLoginActivity.getString(R.string.invalid_sms_code));
                    }
                    TextView textViewM6 = basePhoneLoginActivity.M();
                    if (textViewM6 != null) {
                        textViewM6.setVisibility(0);
                    }
                }
                break;
        }
        return Unit.a;
    }
}
