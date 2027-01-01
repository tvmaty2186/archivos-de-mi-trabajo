package defpackage;

import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.profile.message.common.BaseMessageFragment;
import com.newleaf.app.android.victor.profile.message.common.a;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class df0 implements Function0 {
    public final /* synthetic */ int a;
    public final /* synthetic */ BaseMessageFragment b;

    public /* synthetic */ df0(BaseMessageFragment baseMessageFragment, int i2) {
        this.a = i2;
        this.b = baseMessageFragment;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.a;
        BaseMessageFragment baseMessageFragment = this.b;
        switch (i2) {
            case 0:
                return new jf0(baseMessageFragment.getViewLifecycleOwner(), 4, R.layout.foot_view_no_more_data_layout);
            default:
                ((a) baseMessageFragment.l()).m(true);
                return Unit.a;
        }
    }
}
