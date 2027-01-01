package defpackage;

import com.google.common.collect.ImmutableList;
import java.util.Collection;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zha {
    public static final zha b = new zha(ImmutableList.of());
    public final ImmutableList a;

    static {
        jya.J(0);
    }

    public zha(ImmutableList immutableList) {
        this.a = ImmutableList.copyOf((Collection) immutableList);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean a(int i2) {
        int i3 = 0;
        while (true) {
            ImmutableList immutableList = this.a;
            if (i3 >= immutableList.size()) {
                return false;
            }
            wha whaVar = (wha) immutableList.get(i3);
            for (boolean z : whaVar.e) {
                if (z) {
                    if (whaVar.b.c != i2) {
                        break;
                    }
                    return true;
                }
            }
            i3++;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || zha.class != obj.getClass()) {
            return false;
        }
        return this.a.equals(((zha) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }
}
