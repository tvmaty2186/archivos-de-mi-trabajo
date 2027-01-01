package defpackage;

import com.newleaf.app.android.victor.manager.c;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Ref$ObjectRef;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class ne1 implements Function0 {
    public final /* synthetic */ int a;
    public final /* synthetic */ Ref$ObjectRef b;

    public /* synthetic */ ne1(int i2, Ref$ObjectRef ref$ObjectRef) {
        this.a = i2;
        this.b = ref$ObjectRef;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.a;
        Ref$ObjectRef ref$ObjectRef = this.b;
        switch (i2) {
            case 0:
                c cVar = c.a;
                c.b((xw5) ref$ObjectRef.element);
                break;
            default:
                c cVar2 = c.a;
                c.b((xw5) ref$ObjectRef.element);
                break;
        }
        return Unit.a;
    }
}
