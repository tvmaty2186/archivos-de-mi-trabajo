package defpackage;

import com.newleaf.app.android.victor.library.bean.LibraryBookBean;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class ss6 implements us6 {
    public final LibraryBookBean a;

    public ss6(LibraryBookBean libraryBookBean) {
        libraryBookBean.getClass();
        this.a = libraryBookBean;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof ss6) && Intrinsics.b(this.a, ((ss6) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "MyListRecommendEntry(data=" + this.a + ")";
    }
}
