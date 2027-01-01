package defpackage;

import com.newleaf.app.android.victor.library.bean.LibraryBookBean;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class rs6 implements us6 {
    public final LibraryBookBean a;

    public rs6(LibraryBookBean libraryBookBean) {
        libraryBookBean.getClass();
        this.a = libraryBookBean;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof rs6) && Intrinsics.b(this.a, ((rs6) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "MyListGridEntry(data=" + this.a + ")";
    }
}
