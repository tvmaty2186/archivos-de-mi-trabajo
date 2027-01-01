package defpackage;

import java.util.ArrayList;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$ObjectRef;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class mq implements Function0 {
    public final /* synthetic */ int a;
    public final /* synthetic */ Ref$ObjectRef b;
    public final /* synthetic */ Ref$ObjectRef c;

    public /* synthetic */ mq(Ref$ObjectRef ref$ObjectRef, Ref$ObjectRef ref$ObjectRef2, int i2) {
        this.a = i2;
        this.b = ref$ObjectRef;
        this.c = ref$ObjectRef2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.a) {
            case 0:
                Ref$ObjectRef ref$ObjectRef = this.b;
                Ref$ObjectRef ref$ObjectRef2 = this.c;
                T t = ref$ObjectRef.element;
                if (t == 0) {
                    Intrinsics.h("stability");
                    throw null;
                }
                if (((nt9) t).f) {
                    T t2 = ref$ObjectRef2.element;
                    if (t2 == 0) {
                        Intrinsics.h("delivery");
                        throw null;
                    }
                    ((jw4) t2).a();
                }
                return Unit.a;
            default:
                Ref$ObjectRef ref$ObjectRef3 = this.b;
                Ref$ObjectRef ref$ObjectRef4 = this.c;
                T t3 = ref$ObjectRef3.element;
                if (t3 == 0) {
                    Intrinsics.h("registry");
                    throw null;
                }
                aq aqVar = (aq) t3;
                ArrayList arrayList = aqVar.c;
                int size = arrayList.size();
                int i2 = 0;
                while (i2 < size) {
                    Object obj = arrayList.get(i2);
                    i2++;
                    ((zp) obj).d(aqVar.a.l.g.a);
                }
                T t4 = ref$ObjectRef4.element;
                if (t4 != 0) {
                    ((jw4) t4).a();
                    return Unit.a;
                }
                Intrinsics.h("delivery");
                throw null;
        }
    }
}
