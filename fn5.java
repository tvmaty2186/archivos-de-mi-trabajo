package defpackage;

import com.crazymaple.apm.stability.a;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class fn5 implements Function0 {
    public final /* synthetic */ int a;
    public final /* synthetic */ a b;

    public /* synthetic */ fn5(a aVar, int i2) {
        this.a = i2;
        this.b = aVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.a;
        a aVar = this.b;
        switch (i2) {
            case 0:
                return Boolean.valueOf(((in5) aVar.a.invoke()).a && ((Boolean) aVar.b.invoke()).booleanValue());
            default:
                return Long.valueOf(((in5) aVar.a.invoke()).f().b / 2);
        }
    }
}
