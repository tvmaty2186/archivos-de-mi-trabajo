package defpackage;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import kotlin.jvm.functions.Function1;
import kotlin.sequences.Sequence;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public final class jx2 implements Sequence {
    public final /* synthetic */ int a;
    public final Sequence b;
    public final Object c;

    public jx2(Sequence sequence, Function1 function1) {
        this.a = 3;
        sequence.getClass();
        function1.getClass();
        this.b = sequence;
        this.c = function1;
    }

    @Override // kotlin.sequences.Sequence
    public final Iterator iterator() {
        int i2 = this.a;
        Object obj = this.c;
        Sequence sequence = this.b;
        switch (i2) {
            case 0:
                return new ix2(new bja((cja) sequence), (it8) obj);
            case 1:
                return new r23(this);
            case 2:
                ArrayList arrayList = new ArrayList();
                Iterator it = sequence.iterator();
                while (it.hasNext()) {
                    arrayList.add(it.next());
                }
                gd1.r(arrayList, (Comparator) obj);
                return arrayList.iterator();
            default:
                return new r23(this, (byte) 0);
        }
    }

    public /* synthetic */ jx2(Sequence sequence, Object obj, int i2) {
        this.a = i2;
        this.b = sequence;
        this.c = obj;
    }

    public jx2(lt5 lt5Var, Function1 function1) {
        this.a = 1;
        function1.getClass();
        this.b = lt5Var;
        this.c = function1;
    }
}
