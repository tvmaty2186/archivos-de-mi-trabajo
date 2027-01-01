package defpackage;

import com.newleaf.app.android.victor.util.p;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref$BooleanRef;
import kotlin.jvm.internal.Ref$IntRef;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class fza implements Function0 {
    public final /* synthetic */ int a;
    public final /* synthetic */ Ref$IntRef b;
    public final /* synthetic */ p c;
    public final /* synthetic */ int d;
    public final /* synthetic */ Ref$IntRef e;
    public final /* synthetic */ Ref$BooleanRef f;

    public /* synthetic */ fza(Ref$IntRef ref$IntRef, p pVar, int i2, gza gzaVar, Ref$IntRef ref$IntRef2, Ref$BooleanRef ref$BooleanRef, int i3) {
        this.a = i3;
        this.b = ref$IntRef;
        this.c = pVar;
        this.d = i2;
        this.e = ref$IntRef2;
        this.f = ref$BooleanRef;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.a;
        Ref$BooleanRef ref$BooleanRef = this.f;
        Ref$IntRef ref$IntRef = this.e;
        int i3 = this.d;
        p pVar = this.c;
        Ref$IntRef ref$IntRef2 = this.b;
        switch (i2) {
            case 0:
                ref$IntRef2.element++;
                Function1 function1 = pVar.k;
                if (function1 != null) {
                    function1.invoke(Integer.valueOf(i3));
                }
                int i4 = ref$IntRef2.element;
                int i5 = ref$IntRef.element;
                boolean z = ref$BooleanRef.element;
                if (i4 >= i5 && !z) {
                    pVar.c();
                }
                break;
            default:
                ref$IntRef2.element++;
                Function1 function2 = pVar.k;
                if (function2 != null) {
                    function2.invoke(Integer.valueOf(i3));
                }
                int i6 = ref$IntRef2.element;
                int i7 = ref$IntRef.element;
                boolean z2 = ref$BooleanRef.element;
                if (i6 >= i7 && !z2) {
                    pVar.c();
                }
                break;
        }
        return Unit.a;
    }
}
