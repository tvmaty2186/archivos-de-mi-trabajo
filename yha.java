package defpackage;

import com.google.common.collect.ImmutableList;
import java.util.Collection;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class yha implements ku0 {
    public static final yha b = new yha(ImmutableList.of());
    public final ImmutableList a;

    public yha(ImmutableList immutableList) {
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
            xha xhaVar = (xha) immutableList.get(i3);
            for (boolean z : xhaVar.e) {
                if (z) {
                    if (xhaVar.b.c != i2) {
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
        if (obj == null || yha.class != obj.getClass()) {
            return false;
        }
        return this.a.equals(((yha) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }
}
