package defpackage;

import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KClass;
import kotlin.reflect.KClassifier;
import kotlin.reflect.KType;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public final class ema implements KType {

    @NotNull
    public static final cma e = new cma(null);
    public final KClassifier a;
    public final List b;
    public final KType c;
    public final int d;

    public ema(KClassifier kClassifier, List list, KType kType, int i2) {
        kClassifier.getClass();
        list.getClass();
        this.a = kClassifier;
        this.b = list;
        this.c = kType;
        this.d = i2;
    }

    public final String a(boolean z) {
        String name;
        KClassifier kClassifier = this.a;
        KClass kClass = kClassifier instanceof KClass ? (KClass) kClassifier : null;
        Class clsH = kClass != null ? rv.H(kClass) : null;
        if (clsH == null) {
            name = kClassifier.toString();
        } else if ((this.d & 4) != 0) {
            name = "kotlin.Nothing";
        } else if (!clsH.isArray()) {
            name = (z && clsH.isPrimitive()) ? rv.I((KClass) kClassifier).getName() : clsH.getName();
        } else if (clsH.equals(boolean[].class)) {
            name = "kotlin.BooleanArray";
        } else if (clsH.equals(char[].class)) {
            name = "kotlin.CharArray";
        } else if (clsH.equals(byte[].class)) {
            name = "kotlin.ByteArray";
        } else if (clsH.equals(short[].class)) {
            name = "kotlin.ShortArray";
        } else if (clsH.equals(int[].class)) {
            name = "kotlin.IntArray";
        } else if (clsH.equals(float[].class)) {
            name = "kotlin.FloatArray";
        } else if (clsH.equals(long[].class)) {
            name = "kotlin.LongArray";
        } else {
            name = clsH.equals(double[].class) ? "kotlin.DoubleArray" : "kotlin.Array";
        }
        List list = this.b;
        String strI = js1.i(name, list.isEmpty() ? "" : CollectionsKt.U(list, ", ", "<", ">", new s8a(this), 24), isMarkedNullable() ? "?" : "");
        KType kType = this.c;
        if (kType instanceof ema) {
            String strA = ((ema) kType).a(true);
            if (!strA.equals(strI)) {
                if (strA.equals(strI.concat("?"))) {
                    return strI.concat("!");
                }
                return "(" + strI + ".." + strA + ')';
            }
        }
        return strI;
    }

    public final int b() {
        return this.d;
    }

    public final KType c() {
        return this.c;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof ema)) {
            return false;
        }
        ema emaVar = (ema) obj;
        return Intrinsics.b(this.a, emaVar.a) && Intrinsics.b(this.b, emaVar.b) && Intrinsics.b(this.c, emaVar.c) && this.d == emaVar.d;
    }

    @Override // kotlin.reflect.KAnnotatedElement
    public final List getAnnotations() {
        return EmptyList.INSTANCE;
    }

    @Override // kotlin.reflect.KType
    public final List getArguments() {
        return this.b;
    }

    @Override // kotlin.reflect.KType
    public final KClassifier getClassifier() {
        return this.a;
    }

    public final int hashCode() {
        return Integer.hashCode(this.d) + dv9.a(this.a.hashCode() * 31, 31, this.b);
    }

    @Override // kotlin.reflect.KType
    public final boolean isMarkedNullable() {
        return (this.d & 1) != 0;
    }

    public final String toString() {
        return a(false).concat(" (Kotlin reflection is not available)");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ema(KClassifier kClassifier, List list, boolean z) {
        this(kClassifier, list, null, z ? 1 : 0);
        list.getClass();
    }
}
