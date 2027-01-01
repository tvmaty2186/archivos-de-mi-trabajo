package defpackage;

import androidx.appcompat.app.AppCompatActivity;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.player.ad.view.VipSubscribeVideoCardView;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class m15 implements Function0 {
    public final /* synthetic */ int a;
    public final /* synthetic */ AppCompatActivity b;

    public /* synthetic */ m15(AppCompatActivity appCompatActivity, int i2) {
        this.a = i2;
        this.b = appCompatActivity;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.a;
        AppCompatActivity appCompatActivity = this.b;
        switch (i2) {
            case 0:
                rea.h(appCompatActivity, R.string.pay_cancel);
                break;
            default:
                int i3 = VipSubscribeVideoCardView.C;
                rea.h(appCompatActivity, R.string.pay_cancel);
                break;
        }
        return Unit.a;
    }
}
