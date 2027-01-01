package defpackage;

import androidx.appcompat.app.AppCompatActivity;
import com.newleaf.app.android.victor.player.ad.view.CommonVideoCardView;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class li1 implements Function0 {
    public final /* synthetic */ int a;
    public final /* synthetic */ CommonVideoCardView b;

    public /* synthetic */ li1(CommonVideoCardView commonVideoCardView, int i2) {
        this.a = i2;
        this.b = commonVideoCardView;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.a;
        CommonVideoCardView commonVideoCardView = this.b;
        switch (i2) {
            case 0:
                int i3 = CommonVideoCardView.v;
                AppCompatActivity activity = commonVideoCardView.getActivity();
                if (activity != null) {
                    activity.finish();
                }
                break;
            default:
                int i4 = CommonVideoCardView.v;
                commonVideoCardView.l();
                Function0<Unit> onError = commonVideoCardView.getOnError();
                if (onError != null) {
                    onError.invoke();
                }
                break;
        }
        return Unit.a;
    }
}
