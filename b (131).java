package androidx.compose.ui.text.input;

import defpackage.cd1;
import defpackage.ee6;
import defpackage.jg8;
import defpackage.lu0;
import defpackage.saa;
import defpackage.so;
import defpackage.u59;
import defpackage.y02;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class b {
    public final so a;
    public final long b;
    public final saa c;

    static {
        TextFieldValue$Companion$Saver$1 textFieldValue$Companion$Saver$1 = new Function2<u59, b, Object>() { // from class: androidx.compose.ui.text.input.TextFieldValue$Companion$Saver$1
            @Override // kotlin.jvm.functions.Function2
            @Nullable
            public final Object invoke(@NotNull u59 u59Var, @NotNull b bVar) {
                u59Var.getClass();
                bVar.getClass();
                return cd1.e(androidx.compose.ui.text.d.a(bVar.a, androidx.compose.ui.text.d.a, u59Var), androidx.compose.ui.text.d.a(new saa(bVar.b), androidx.compose.ui.text.d.l, u59Var));
            }
        };
        TextFieldValue$Companion$Saver$2 textFieldValue$Companion$Saver$2 = new Function1<Object, b>() { // from class: androidx.compose.ui.text.input.TextFieldValue$Companion$Saver$2
            @Override // kotlin.jvm.functions.Function1
            @Nullable
            public final b invoke(@NotNull Object obj) {
                obj.getClass();
                List list = (List) obj;
                Object obj2 = list.get(0);
                ee6 ee6Var = androidx.compose.ui.text.d.a;
                Boolean bool = Boolean.FALSE;
                saa saaVar = null;
                so soVar = (Intrinsics.b(obj2, bool) || obj2 == null) ? null : (so) ((Function1) ee6Var.c).invoke(obj2);
                soVar.getClass();
                Object obj3 = list.get(1);
                int i2 = saa.c;
                ee6 ee6Var2 = androidx.compose.ui.text.d.l;
                if (!Intrinsics.b(obj3, bool) && obj3 != null) {
                    saaVar = (saa) ((Function1) ee6Var2.c).invoke(obj3);
                }
                saaVar.getClass();
                return new b(soVar, saaVar.a);
            }
        };
        ee6 ee6Var = androidx.compose.runtime.saveable.d.a;
    }

    public b(so soVar, long j) {
        this.a = soVar;
        int length = soVar.a.length();
        int i2 = saa.c;
        int i3 = (int) (j >> 32);
        int iD = jg8.d(i3, 0, length);
        int i4 = (int) (4294967295L & j);
        int iD2 = jg8.d(i4, 0, length);
        this.b = (iD == i3 && iD2 == i4) ? j : lu0.d(iD, iD2);
        this.c = null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        long j = bVar.b;
        int i2 = saa.c;
        return this.b == j && Intrinsics.b(this.c, bVar.c) && this.a.equals(bVar.a);
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        int i2 = saa.c;
        int iC = y02.c(iHashCode, 31, this.b);
        saa saaVar = this.c;
        return iC + (saaVar != null ? Long.hashCode(saaVar.a) : 0);
    }

    public final String toString() {
        return "TextFieldValue(text='" + ((Object) this.a) + "', selection=" + ((Object) saa.a(this.b)) + ", composition=" + this.c + ')';
    }
}
