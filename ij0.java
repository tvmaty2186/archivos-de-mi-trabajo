package defpackage;

import com.newleaf.app.android.victor.interackPlayer.bgm.a;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class ij0 implements Function0 {
    public final /* synthetic */ int a;
    public final /* synthetic */ a b;

    public /* synthetic */ ij0(a aVar, int i2) {
        this.a = i2;
        this.b = aVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.a;
        a aVar = this.b;
        switch (i2) {
            case 0:
                aVar.c = false;
                aVar.release();
                break;
            case 1:
                aVar.c = false;
                break;
            default:
                aVar.start();
                break;
        }
        return Unit.a;
    }
}
