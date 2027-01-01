package defpackage;

import android.net.Uri;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public final class tp6 implements px0 {
    public final ArrayList a;

    public tp6(ArrayList arrayList) {
        this.a = arrayList;
    }

    @Override // defpackage.px0
    public final String a() {
        return ((px0) this.a.get(0)).a();
    }

    @Override // defpackage.px0
    public final boolean b() {
        return false;
    }

    @Override // defpackage.px0
    public final boolean c(Uri uri) {
        int i2 = 0;
        while (true) {
            ArrayList arrayList = this.a;
            if (i2 >= arrayList.size()) {
                return false;
            }
            if (((px0) arrayList.get(i2)).c(uri)) {
                return true;
            }
            i2++;
        }
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof tp6) {
            return this.a.equals(((tp6) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "MultiCacheKey:" + this.a.toString();
    }
}
