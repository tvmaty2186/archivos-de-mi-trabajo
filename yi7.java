package defpackage;

import androidx.paging.LoadType;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.collections.a;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class yi7 extends aj7 {
    public final LoadType a;
    public final List b;
    public final int c;
    public final int d;
    public final jw5 e;
    public final jw5 f;

    static {
        List listB = a.b(tia.c);
        iw5 iw5Var = iw5.b;
        jw5 jw5Var = new jw5(iw5Var, iw5Var);
        listB.getClass();
        new yi7(LoadType.REFRESH, listB, 0, 0, jw5Var, null);
    }

    public yi7(LoadType loadType, List list, int i2, int i3, jw5 jw5Var, jw5 jw5Var2) {
        this.a = loadType;
        this.b = list;
        this.c = i2;
        this.d = i3;
        this.e = jw5Var;
        this.f = jw5Var2;
        if (loadType != LoadType.APPEND && i2 < 0) {
            gha.i(dv9.h("Prepend insert defining placeholdersBefore must be > 0, but was ", i2));
            throw null;
        }
        if (loadType != LoadType.PREPEND && i3 < 0) {
            gha.i(dv9.h("Append insert defining placeholdersAfter must be > 0, but was ", i3));
            throw null;
        }
        if (loadType == LoadType.REFRESH && list.isEmpty()) {
            zg0.p("Cannot create a REFRESH Insert event with no TransformablePages as this could permanently stall pagination. Note that this check does not prevent empty LoadResults and is instead usually an indication of an internal error in Paging itself.");
            throw null;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof yi7)) {
            return false;
        }
        yi7 yi7Var = (yi7) obj;
        return this.a == yi7Var.a && Intrinsics.b(this.b, yi7Var.b) && this.c == yi7Var.c && this.d == yi7Var.d && this.e.equals(yi7Var.e) && Intrinsics.b(this.f, yi7Var.f);
    }

    public final int hashCode() {
        int iHashCode = (this.e.hashCode() + ij6.d(this.d, ij6.d(this.c, dv9.a(this.a.hashCode() * 31, 31, this.b), 31), 31)) * 31;
        jw5 jw5Var = this.f;
        return iHashCode + (jw5Var == null ? 0 : jw5Var.hashCode());
    }

    public final String toString() {
        List list;
        List list2;
        List list3 = this.b;
        Iterator it = list3.iterator();
        int size = 0;
        while (it.hasNext()) {
            size += ((tia) it.next()).b.size();
        }
        int i2 = this.c;
        String strValueOf = i2 != -1 ? String.valueOf(i2) : "none";
        int i3 = this.d;
        String strValueOf2 = i3 != -1 ? String.valueOf(i3) : "none";
        StringBuilder sb = new StringBuilder("PageEvent.Insert for ");
        sb.append(this.a);
        sb.append(", with ");
        sb.append(size);
        sb.append(" items (\n                    |   first item: ");
        tia tiaVar = (tia) CollectionsKt.firstOrNull(list3);
        Object objW = null;
        sb.append((tiaVar == null || (list2 = tiaVar.b) == null) ? null : CollectionsKt.firstOrNull(list2));
        sb.append("\n                    |   last item: ");
        tia tiaVar2 = (tia) CollectionsKt.W(list3);
        if (tiaVar2 != null && (list = tiaVar2.b) != null) {
            objW = CollectionsKt.W(list);
        }
        sb.append(objW);
        sb.append("\n                    |   placeholdersBefore: ");
        sb.append(strValueOf);
        sb.append("\n                    |   placeholdersAfter: ");
        sb.append(strValueOf2);
        sb.append("\n                    |   sourceLoadStates: ");
        sb.append(this.e);
        sb.append("\n                    ");
        String string = sb.toString();
        jw5 jw5Var = this.f;
        if (jw5Var != null) {
            string = string + "|   mediatorLoadStates: " + jw5Var + '\n';
        }
        return zy9.d(string.concat("|)"));
    }
}
