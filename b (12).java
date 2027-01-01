package okio.internal;

import defpackage.bt0;
import defpackage.c79;
import defpackage.dv9;
import defpackage.ef2;
import defpackage.ho3;
import defpackage.in8;
import defpackage.j2b;
import defpackage.lt0;
import defpackage.nl4;
import defpackage.twb;
import defpackage.ul7;
import java.io.IOException;
import java.util.ArrayList;
import java.util.GregorianCalendar;
import java.util.LinkedHashMap;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref$BooleanRef;
import kotlin.jvm.internal.Ref$LongRef;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlin.text.CharsKt;
import kotlin.text.StringsKt;
import kotlin.text.d;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public abstract class b {
    public static final LinkedHashMap a(ArrayList arrayList) {
        String str = ul7.b;
        ul7 ul7VarX = nl4.x("/");
        LinkedHashMap linkedHashMapI = kotlin.collections.b.i(new Pair(ul7VarX, new twb(ul7VarX)));
        for (twb twbVar : CollectionsKt.i0(arrayList, new c79(6))) {
            if (((twb) linkedHashMapI.put(twbVar.a, twbVar)) == null) {
                while (true) {
                    ul7 ul7Var = twbVar.a;
                    ul7 ul7VarB = ul7Var.b();
                    if (ul7VarB == null) {
                        break;
                    }
                    twb twbVar2 = (twb) linkedHashMapI.get(ul7VarB);
                    if (twbVar2 != null) {
                        twbVar2.f4239h.add(ul7Var);
                        break;
                    }
                    twb twbVar3 = new twb(ul7VarB);
                    linkedHashMapI.put(ul7VarB, twbVar3);
                    twbVar3.f4239h.add(ul7Var);
                    twbVar = twbVar3;
                }
            }
        }
        return linkedHashMapI;
    }

    public static final String b(int i2) {
        StringBuilder sb = new StringBuilder("0x");
        String string = Integer.toString(i2, CharsKt.checkRadix(16));
        string.getClass();
        sb.append(string);
        return sb.toString();
    }

    public static final twb c(final in8 in8Var) throws IOException {
        Long lValueOf;
        int intLe = in8Var.readIntLe();
        if (intLe != 33639248) {
            j2b.j("bad zip: expected ", b(33639248), " but was ", b(intLe));
            return null;
        }
        in8Var.skip(4L);
        short shortLe = in8Var.readShortLe();
        int i2 = shortLe & 65535;
        if ((shortLe & 1) != 0) {
            ho3.h("unsupported zip: general purpose bit flag=".concat(b(i2)));
            return null;
        }
        int shortLe2 = in8Var.readShortLe() & 65535;
        short shortLe3 = in8Var.readShortLe();
        int i3 = shortLe3 & 65535;
        short shortLe4 = in8Var.readShortLe();
        int i4 = shortLe4 & 65535;
        if (i3 == -1) {
            lValueOf = null;
        } else {
            GregorianCalendar gregorianCalendar = new GregorianCalendar();
            gregorianCalendar.set(14, 0);
            gregorianCalendar.set(((i4 >> 9) & 127) + 1980, ((i4 >> 5) & 15) - 1, shortLe4 & 31, (i3 >> 11) & 31, (i3 >> 5) & 63, (shortLe3 & 31) << 1);
            lValueOf = Long.valueOf(gregorianCalendar.getTime().getTime());
        }
        in8Var.readIntLe();
        final Ref$LongRef ref$LongRef = new Ref$LongRef();
        ref$LongRef.element = ((long) in8Var.readIntLe()) & 4294967295L;
        final Ref$LongRef ref$LongRef2 = new Ref$LongRef();
        ref$LongRef2.element = ((long) in8Var.readIntLe()) & 4294967295L;
        int shortLe5 = in8Var.readShortLe() & 65535;
        int shortLe6 = in8Var.readShortLe() & 65535;
        int shortLe7 = in8Var.readShortLe() & 65535;
        in8Var.skip(8L);
        final Ref$LongRef ref$LongRef3 = new Ref$LongRef();
        ref$LongRef3.element = ((long) in8Var.readIntLe()) & 4294967295L;
        String utf8 = in8Var.readUtf8(shortLe5);
        if (StringsKt.N(utf8, (char) 0)) {
            ho3.h("bad zip: filename contains 0x00");
            return null;
        }
        long j = ref$LongRef2.element == 4294967295L ? 8L : 0L;
        if (ref$LongRef.element == 4294967295L) {
            j += 8;
        }
        if (ref$LongRef3.element == 4294967295L) {
            j += 8;
        }
        final long j2 = j;
        final Ref$BooleanRef ref$BooleanRef = new Ref$BooleanRef();
        d(in8Var, shortLe6, new Function2<Integer, Long, Unit>() { // from class: okio.internal.ZipFilesKt$readEntry$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(2);
            }

            public final void invoke(int i5, long j3) throws IOException {
                if (i5 == 1) {
                    Ref$BooleanRef ref$BooleanRef2 = ref$BooleanRef;
                    if (ref$BooleanRef2.element) {
                        ho3.h("bad zip: zip64 extra repeated");
                        return;
                    }
                    ref$BooleanRef2.element = true;
                    if (j3 < j2) {
                        ho3.h("bad zip: zip64 extra too short");
                        return;
                    }
                    Ref$LongRef ref$LongRef4 = ref$LongRef2;
                    long longLe = ref$LongRef4.element;
                    if (longLe == 4294967295L) {
                        longLe = in8Var.readLongLe();
                    }
                    ref$LongRef4.element = longLe;
                    Ref$LongRef ref$LongRef5 = ref$LongRef;
                    ref$LongRef5.element = ref$LongRef5.element == 4294967295L ? in8Var.readLongLe() : 0L;
                    Ref$LongRef ref$LongRef6 = ref$LongRef3;
                    ref$LongRef6.element = ref$LongRef6.element == 4294967295L ? in8Var.readLongLe() : 0L;
                }
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) throws IOException {
                invoke(((Number) obj).intValue(), ((Number) obj2).longValue());
                return Unit.a;
            }
        });
        if (j2 > 0 && !ref$BooleanRef.element) {
            ho3.h("bad zip: zip64 extra required but absent");
            return null;
        }
        String utf9 = in8Var.readUtf8(shortLe7);
        String str = ul7.b;
        return new twb(nl4.x("/").e(utf8), d.o(utf8, "/", false), utf9, ref$LongRef.element, ref$LongRef2.element, shortLe2, lValueOf, ref$LongRef3.element);
    }

    public static final void d(in8 in8Var, int i2, Function2 function2) throws IOException {
        bt0 bt0Var = in8Var.b;
        long j = i2;
        while (j != 0) {
            if (j < 4) {
                ho3.h("bad zip: truncated header in extra field");
                return;
            }
            int shortLe = in8Var.readShortLe() & 65535;
            long shortLe2 = ((long) in8Var.readShortLe()) & 65535;
            long j2 = j - 4;
            if (j2 < shortLe2) {
                ho3.h("bad zip: truncated value in extra field");
                return;
            }
            in8Var.require(shortLe2);
            long j3 = bt0Var.b;
            function2.invoke(Integer.valueOf(shortLe), Long.valueOf(shortLe2));
            long j4 = (bt0Var.b + shortLe2) - j3;
            if (j4 < 0) {
                ho3.h(dv9.h("unsupported zip: too many bytes processed for ", shortLe));
                return;
            } else {
                if (j4 > 0) {
                    bt0Var.skip(j4);
                }
                j = j2 - shortLe2;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final ef2 e(final in8 in8Var, ef2 ef2Var) throws IOException {
        final Ref$ObjectRef ref$ObjectRef = new Ref$ObjectRef();
        ref$ObjectRef.element = ef2Var != null ? (Long) ef2Var.g : 0;
        final Ref$ObjectRef ref$ObjectRef2 = new Ref$ObjectRef();
        final Ref$ObjectRef ref$ObjectRef3 = new Ref$ObjectRef();
        int intLe = in8Var.readIntLe();
        if (intLe != 67324752) {
            j2b.j("bad zip: expected ", b(67324752), " but was ", b(intLe));
            return null;
        }
        in8Var.skip(2L);
        short shortLe = in8Var.readShortLe();
        int i2 = shortLe & 65535;
        if ((shortLe & 1) != 0) {
            ho3.h("unsupported zip: general purpose bit flag=".concat(b(i2)));
            return null;
        }
        in8Var.skip(18L);
        long shortLe2 = ((long) in8Var.readShortLe()) & 65535;
        int shortLe3 = in8Var.readShortLe() & 65535;
        in8Var.skip(shortLe2);
        if (ef2Var == null) {
            in8Var.skip(shortLe3);
            return null;
        }
        d(in8Var, shortLe3, new Function2<Integer, Long, Unit>() { // from class: okio.internal.ZipFilesKt$readOrSkipLocalHeader$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(2);
            }

            /* JADX WARN: Type inference failed for: r0v11, types: [T, java.lang.Long] */
            /* JADX WARN: Type inference failed for: r10v9, types: [T, java.lang.Long] */
            /* JADX WARN: Type inference failed for: r9v3, types: [T, java.lang.Long] */
            public final void invoke(int i3, long j) throws IOException {
                if (i3 == 21589) {
                    if (j < 1) {
                        ho3.h("bad zip: extended timestamp extra too short");
                        return;
                    }
                    byte b = in8Var.readByte();
                    boolean z = (b & 1) == 1;
                    boolean z2 = (b & 2) == 2;
                    boolean z3 = (b & 4) == 4;
                    lt0 lt0Var = in8Var;
                    long j2 = z ? 5L : 1L;
                    if (z2) {
                        j2 += 4;
                    }
                    if (z3) {
                        j2 += 4;
                    }
                    if (j < j2) {
                        ho3.h("bad zip: extended timestamp extra too short");
                        return;
                    }
                    if (z) {
                        ref$ObjectRef.element = Long.valueOf(((long) lt0Var.readIntLe()) * 1000);
                    }
                    if (z2) {
                        ref$ObjectRef2.element = Long.valueOf(((long) in8Var.readIntLe()) * 1000);
                    }
                    if (z3) {
                        ref$ObjectRef3.element = Long.valueOf(((long) in8Var.readIntLe()) * 1000);
                    }
                }
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) throws IOException {
                invoke(((Number) obj).intValue(), ((Number) obj2).longValue());
                return Unit.a;
            }
        });
        return new ef2(ef2Var.b, ef2Var.c, null, (Long) ef2Var.e, (Long) ref$ObjectRef3.element, (Long) ref$ObjectRef.element, (Long) ref$ObjectRef2.element);
    }
}
