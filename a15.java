package defpackage;

import android.util.SparseArray;
import androidx.fragment.app.FragmentActivity;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.webReward.fragment.WebFragment2;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.text.Regex;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class a15 implements Function0 {
    public final /* synthetic */ int a;
    public final /* synthetic */ FragmentActivity b;

    public /* synthetic */ a15(FragmentActivity fragmentActivity, int i2) {
        this.a = i2;
        this.b = fragmentActivity;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.a;
        FragmentActivity fragmentActivity = this.b;
        switch (i2) {
            case 0:
                rea.h(fragmentActivity, R.string.pay_cancel);
                break;
            case 1:
                rea.h(fragmentActivity, R.string.pay_cancel);
                break;
            case 2:
                rea.h(fragmentActivity, R.string.pay_cancel);
                break;
            case 3:
                rea.h(fragmentActivity, R.string.pay_cancel);
                break;
            case 4:
                rea.h(fragmentActivity, R.string.pay_cancel);
                break;
            case 5:
                rea.h(fragmentActivity, R.string.pay_cancel);
                break;
            case 6:
                rea.h(fragmentActivity, R.string.pay_cancel);
                break;
            default:
                Regex regex = WebFragment2.M;
                SparseArray sparseArray = rc7.a;
                rc7.a(fragmentActivity);
                break;
        }
        return Unit.a;
    }
}
