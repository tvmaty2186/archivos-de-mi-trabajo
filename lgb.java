package defpackage;

import androidx.appcompat.app.AppCompatActivity;
import com.newleaf.app.android.victor.manager.p;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class lgb implements Function0 {
    public final /* synthetic */ int a;
    public final /* synthetic */ xw5 b;
    public final /* synthetic */ AppCompatActivity c;

    public /* synthetic */ lgb(xw5 xw5Var, AppCompatActivity appCompatActivity, int i2) {
        this.a = i2;
        this.b = xw5Var;
        this.c = appCompatActivity;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.a;
        AppCompatActivity appCompatActivity = this.c;
        xw5 xw5Var = this.b;
        switch (i2) {
            case 0:
                p pVar = p.a;
                p.h(xw5Var, appCompatActivity);
                break;
            default:
                p pVar2 = p.a;
                p.h(xw5Var, appCompatActivity);
                break;
        }
        return Unit.a;
    }
}
