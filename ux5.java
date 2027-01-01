package defpackage;

import android.os.LocaleList;
import android.text.style.LocaleSpan;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Locale;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class ux5 {
    public static final ux5 a = new ux5();

    @NotNull
    public final Object a(@NotNull qx5 qx5Var) {
        qx5Var.getClass();
        ArrayList arrayList = new ArrayList(dd1.o(qx5Var, 10));
        ArrayList arrayList2 = qx5Var.a;
        int size = arrayList2.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList2.get(i2);
            i2++;
            ox5 ox5Var = (ox5) obj;
            ox5Var.getClass();
            arrayList.add(ox5Var.a.a);
        }
        Object[] array = arrayList.toArray(new Locale[0]);
        if (array != null) {
            Locale[] localeArr = (Locale[]) array;
            return new LocaleSpan(new LocaleList((Locale[]) Arrays.copyOf(localeArr, localeArr.length)));
        }
        j2b.o("null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.toTypedArray>");
        return null;
    }

    public final void b(@NotNull hm hmVar, @NotNull qx5 qx5Var) {
        hmVar.getClass();
        qx5Var.getClass();
        ArrayList arrayList = new ArrayList(dd1.o(qx5Var, 10));
        ArrayList arrayList2 = qx5Var.a;
        int size = arrayList2.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList2.get(i2);
            i2++;
            ox5 ox5Var = (ox5) obj;
            ox5Var.getClass();
            arrayList.add(ox5Var.a.a);
        }
        Object[] array = arrayList.toArray(new Locale[0]);
        if (array == null) {
            j2b.o("null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.toTypedArray>");
        } else {
            Locale[] localeArr = (Locale[]) array;
            hmVar.setTextLocales(new LocaleList((Locale[]) Arrays.copyOf(localeArr, localeArr.length)));
        }
    }
}
