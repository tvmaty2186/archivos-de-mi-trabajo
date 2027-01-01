package defpackage;

import com.newleaf.app.android.victor.notice.c;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class q67 implements Function0 {
    public final /* synthetic */ int a;
    public final /* synthetic */ c b;
    public final /* synthetic */ String c;

    public /* synthetic */ q67(c cVar, String str, int i2) {
        this.a = i2;
        this.b = cVar;
        this.c = str;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.a;
        String str = this.c;
        c cVar = this.b;
        switch (i2) {
            case 0:
                cVar.c(str);
                break;
            case 1:
                cVar.n(str);
                wd0 wd0Var = cVar.c;
                if (wd0Var != null) {
                    wd0Var.invoke(Boolean.FALSE);
                }
                break;
            default:
                cVar.o(str);
                break;
        }
        return Unit.a;
    }
}
