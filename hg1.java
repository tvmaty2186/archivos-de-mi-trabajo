package defpackage;

import com.newleaf.app.android.victor.R;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class hg1 implements Function0 {
    public final /* synthetic */ int a;
    public final /* synthetic */ fr8 b;

    public /* synthetic */ hg1(fr8 fr8Var, int i2) {
        this.a = i2;
        this.b = fr8Var;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.a;
        fr8 fr8Var = this.b;
        switch (i2) {
            case 0:
                rea.g(R.string.network_exception_des);
                ((SmartRefreshLayout) fr8Var).s();
                break;
            case 1:
                ((SmartRefreshLayout) fr8Var).t(0, true, Boolean.FALSE);
                break;
            case 2:
                rea.g(R.string.network_exception_des);
                ((SmartRefreshLayout) fr8Var).r(true);
                break;
            case 3:
                ((SmartRefreshLayout) fr8Var).p(0);
                break;
            case 4:
                rea.g(R.string.network_exception_des);
                ((SmartRefreshLayout) fr8Var).s();
                break;
            case 5:
                ((SmartRefreshLayout) fr8Var).t(0, true, Boolean.FALSE);
                break;
            case 6:
                rea.g(R.string.network_exception_des);
                ((SmartRefreshLayout) fr8Var).r(true);
                break;
            default:
                ((SmartRefreshLayout) fr8Var).p(0);
                break;
        }
        return Unit.a;
    }
}
