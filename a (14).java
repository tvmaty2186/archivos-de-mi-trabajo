package kotlin.sequences;

import defpackage.aq3;
import defpackage.bg9;
import defpackage.cja;
import defpackage.gha;
import defpackage.ij6;
import defpackage.it8;
import defpackage.jx2;
import defpackage.l23;
import defpackage.m83;
import defpackage.nz;
import defpackage.q23;
import defpackage.qn3;
import defpackage.rb9;
import defpackage.ub9;
import defpackage.xo;
import defpackage.yy9;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.Pair;
import kotlin.collections.EmptyList;
import kotlin.collections.EmptySet;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public class a extends ub9 {
    /* JADX WARN: Multi-variable type inference failed */
    public static Sequence e(nz nzVar, int i2) {
        if (i2 < 0) {
            gha.i(ij6.k(i2, "Requested element count ", " is less than zero."));
            return null;
        }
        if (i2 == 0) {
            return nzVar;
        }
        return nzVar instanceof q23 ? ((q23) nzVar).a(i2) : new l23(nzVar, i2, 0);
    }

    public static qn3 f(Sequence sequence) {
        sequence.getClass();
        return new qn3(sequence, false, new it8(14));
    }

    public static Object g(Sequence sequence) {
        Iterator it = sequence.iterator();
        if (it.hasNext()) {
            return it.next();
        }
        return null;
    }

    public static aq3 h(Sequence sequence, Function1 function1) {
        sequence.getClass();
        function1.getClass();
        return new aq3(sequence, function1, SequencesKt___SequencesKt$flatMap$2.INSTANCE);
    }

    public static String i(String str, Sequence sequence) {
        sequence.getClass();
        StringBuilder sb = new StringBuilder();
        sb.append((CharSequence) "");
        int i2 = 0;
        for (Object obj : sequence) {
            i2++;
            if (i2 > 1) {
                sb.append((CharSequence) str);
            }
            yy9.a(sb, obj, null);
        }
        sb.append((CharSequence) "");
        return sb.toString();
    }

    public static cja j(Sequence sequence, Function1 function1) {
        sequence.getClass();
        function1.getClass();
        return new cja(sequence, function1);
    }

    public static qn3 k(Sequence sequence, Function1 function1) {
        function1.getClass();
        return f(new cja(sequence, function1));
    }

    public static nz l(jx2 jx2Var, Pair pair, xo xoVar) {
        return rb9.b(new SequencesKt___SequencesKt$runningFold$1(pair, jx2Var, xoVar, null));
    }

    public static Sequence m(Sequence sequence, int i2) {
        sequence.getClass();
        if (i2 < 0) {
            gha.i(ij6.k(i2, "Requested element count ", " is less than zero."));
            return null;
        }
        if (i2 == 0) {
            return m83.a;
        }
        return sequence instanceof q23 ? ((q23) sequence).b(i2) : new l23(sequence, i2, 1);
    }

    public static List n(Sequence sequence) {
        sequence.getClass();
        Iterator it = sequence.iterator();
        if (!it.hasNext()) {
            return EmptyList.INSTANCE;
        }
        Object next = it.next();
        if (!it.hasNext()) {
            return kotlin.collections.a.b(next);
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(next);
        while (it.hasNext()) {
            arrayList.add(it.next());
        }
        return arrayList;
    }

    public static Set o(Sequence sequence) {
        Iterator it = sequence.iterator();
        if (!it.hasNext()) {
            return EmptySet.INSTANCE;
        }
        Object next = it.next();
        if (!it.hasNext()) {
            return bg9.a(next);
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        linkedHashSet.add(next);
        while (it.hasNext()) {
            linkedHashSet.add(it.next());
        }
        return linkedHashSet;
    }
}
