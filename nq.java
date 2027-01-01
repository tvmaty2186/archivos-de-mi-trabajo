package defpackage;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$ObjectRef;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class nq implements Function0 {
    public final /* synthetic */ int a;
    public final /* synthetic */ Ref$ObjectRef b;

    public /* synthetic */ nq(int i2, Ref$ObjectRef ref$ObjectRef) {
        this.a = i2;
        this.b = ref$ObjectRef;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        boolean z;
        int i2 = this.a;
        Ref$ObjectRef ref$ObjectRef = this.b;
        switch (i2) {
            case 0:
                T t = ref$ObjectRef.element;
                if (t == 0) {
                    Intrinsics.h("stability");
                    throw null;
                }
                z = ((nt9) t).f;
                break;
                break;
            case 1:
                T t2 = ref$ObjectRef.element;
                if (t2 == 0) {
                    Intrinsics.h("stability");
                    throw null;
                }
                z = ((nt9) t2).f;
                break;
                break;
            default:
                dn5 dn5Var = (dn5) ref$ObjectRef.element;
                return Boolean.valueOf(dn5Var != null && Intrinsics.b(dn5Var.b(), Boolean.TRUE) && dn5Var.c());
        }
        return Boolean.valueOf(z);
    }
}
