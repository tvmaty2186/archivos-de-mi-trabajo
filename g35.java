package defpackage;

import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.profile.myprops.interactivelist.InteractiveListActivity;
import com.newleaf.app.android.victor.profile.myprops.interactivelist.a;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class g35 implements Function0 {
    public final /* synthetic */ int a;
    public final /* synthetic */ InteractiveListActivity b;

    public /* synthetic */ g35(InteractiveListActivity interactiveListActivity, int i2) {
        this.a = i2;
        this.b = interactiveListActivity;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.a;
        InteractiveListActivity interactiveListActivity = this.b;
        switch (i2) {
            case 0:
                int i3 = InteractiveListActivity.G;
                interactiveListActivity.finish();
                return Unit.a;
            case 1:
                int i4 = InteractiveListActivity.G;
                ((a) interactiveListActivity.D()).j(true);
                return Unit.a;
            default:
                int i5 = InteractiveListActivity.G;
                return new i35(interactiveListActivity, 4, R.layout.foot_view_no_more_data_layout);
        }
    }
}
