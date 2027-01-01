package defpackage;

import android.app.Activity;
import android.content.Context;
import androidx.appcompat.app.AppCompatActivity;
import com.crazymaple.common.base.AppConfig;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.view.LoadFailView;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class iu2 implements Function0 {
    public final /* synthetic */ int a;
    public final /* synthetic */ LoadFailView b;

    public /* synthetic */ iu2(LoadFailView loadFailView, int i2) {
        this.a = i2;
        this.b = loadFailView;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.a;
        LoadFailView loadFailView = this.b;
        switch (i2) {
            case 0:
                loadFailView.k();
                return Unit.a;
            case 1:
                int i3 = LoadFailView.z;
                if (loadFailView.getContext() instanceof Activity) {
                    Context context = loadFailView.getContext();
                    context.getClass();
                    ((AppCompatActivity) context).finish();
                }
                return Unit.a;
            case 2:
                int i4 = LoadFailView.z;
                if (ji1.w(AppConfig.INSTANCE.getApplication())) {
                    if (loadFailView.androidx.core.app.NotificationCompat.CATEGORY_STATUS java.lang.String == LoadFailView.Status.FAIL) {
                        loadFailView.k();
                    }
                    Function0 function0 = loadFailView.onClickRefresh;
                    if (function0 != null) {
                        function0.invoke();
                    }
                } else {
                    rea.j(ji1.o(R.string.common_load_fail_network_error));
                }
                return Unit.a;
            case 3:
                int i5 = LoadFailView.z;
                return new kr1(loadFailView, 1);
            default:
                int i6 = LoadFailView.z;
                loadFailView.e();
                return Unit.a;
        }
    }
}
