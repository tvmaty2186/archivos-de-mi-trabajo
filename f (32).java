package io.bidmachine.analytics.internal.p002a;

import defpackage.ij6;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlin.text.StringsKt__StringsKt;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class f implements Comparable {
    public static final a d = new a(null);
    private final int a;
    private final int b;
    private final int c;

    public f(int i2, int i3, int i4) {
        this.a = i2;
        this.b = i3;
        this.c = i4;
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compareTo(f fVar) {
        int iC = Intrinsics.c(this.a, fVar.a);
        if (iC != 0) {
            return iC;
        }
        int iC2 = Intrinsics.c(this.b, fVar.b);
        return iC2 != 0 ? iC2 : Intrinsics.c(this.c, fVar.c);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        return this.a == fVar.a && this.b == fVar.b && this.c == fVar.c;
    }

    public int hashCode() {
        return Integer.hashCode(this.c) + ij6.d(this.b, Integer.hashCode(this.a) * 31, 31);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.a);
        sb.append('.');
        sb.append(this.b);
        sb.append('.');
        sb.append(this.c);
        return sb.toString();
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final f a(String str) {
            try {
                if (StringsKt.V(str)) {
                    return null;
                }
                List listSplit$default = StringsKt__StringsKt.split$default(str, new String[]{"."}, false, 0, 6, null);
                if (listSplit$default.isEmpty()) {
                    return null;
                }
                int size = listSplit$default.size();
                int i2 = 0;
                int i3 = 0;
                int i4 = 0;
                int i5 = 0;
                while (i2 < size && i2 <= 6) {
                    if (i2 == 0) {
                        i3 = Integer.parseInt((String) listSplit$default.get(0));
                    } else if (i2 != 1) {
                        i5 = i2 != 2 ? (i5 * 100) + Integer.parseInt((String) listSplit$default.get(i2)) : Integer.parseInt((String) listSplit$default.get(2));
                    } else {
                        i4 = Integer.parseInt((String) listSplit$default.get(1));
                    }
                    i2++;
                }
                return new f(i3, i4, i5);
            } catch (Throwable unused) {
                return null;
            }
        }

        private a() {
        }
    }
}
