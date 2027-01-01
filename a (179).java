package androidx.window.core;

import defpackage.jl5;
import defpackage.js1;
import java.math.BigInteger;
import kotlin.Lazy;
import kotlin.jvm.functions.Function0;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class a implements Comparable {
    public static final a f;
    public final int a;
    public final int b;
    public final int c;
    public final String d;
    public final Lazy e = kotlin.a.b(new Function0<BigInteger>() { // from class: androidx.window.core.Version$bigInteger$2
        {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final BigInteger invoke() {
            return BigInteger.valueOf(this.this$0.a).shiftLeft(32).or(BigInteger.valueOf(this.this$0.b)).shiftLeft(32).or(BigInteger.valueOf(this.this$0.c));
        }
    });

    static {
        new a(0, 0, 0, "");
        f = new a(0, 1, 0, "");
        new a(1, 0, 0, "");
    }

    public a(int i2, int i3, int i4, String str) {
        this.a = i2;
        this.b = i3;
        this.c = i4;
        this.d = str;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        a aVar = (a) obj;
        aVar.getClass();
        Object value = this.e.getValue();
        value.getClass();
        Object value2 = aVar.e.getValue();
        value2.getClass();
        return ((BigInteger) value).compareTo((BigInteger) value2);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return this.a == aVar.a && this.b == aVar.b && this.c == aVar.c;
    }

    public final int hashCode() {
        return ((((527 + this.a) * 31) + this.b) * 31) + this.c;
    }

    public final String toString() {
        String str = this.d;
        String strH = !StringsKt.V(str) ? jl5.h("-", str) : "";
        StringBuilder sb = new StringBuilder();
        sb.append(this.a);
        sb.append('.');
        sb.append(this.b);
        sb.append('.');
        return js1.k(sb, strH, this.c);
    }
}
