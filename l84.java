package defpackage;

import com.google.android.gms.internal.ads.zzgzb;
import java.util.HashSet;
import java.util.List;
import java.util.Objects;
import kotlin.collections.EmptyList;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class l84 {
    public final List a;
    public final List b;

    public l84(zzgzb zzgzbVar) {
        zzgzbVar.getClass();
        EmptyList emptyList = EmptyList.INSTANCE;
        emptyList.getClass();
        this.a = zzgzbVar;
        this.b = emptyList;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof l84)) {
            return false;
        }
        List list = this.a;
        int size = list.size();
        l84 l84Var = (l84) obj;
        List list2 = l84Var.b;
        List list3 = l84Var.a;
        if (size == list3.size()) {
            List list4 = this.b;
            if (list4.size() == list2.size() && new HashSet(list).equals(new HashSet(list3)) && new HashSet(list4).equals(new HashSet(list2))) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(this.a, this.b);
    }

    public final String toString() {
        return "GetTopicsResponse: Topics=" + this.a + ", EncryptedTopics=" + this.b;
    }
}
