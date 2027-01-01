package defpackage;

import com.newleaf.app.android.victor.database.PushIndexEntity;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class wc8 {
    public final ArrayList a;
    public final PushIndexEntity b;

    public /* synthetic */ wc8(PushIndexEntity pushIndexEntity) {
        this(new ArrayList(), pushIndexEntity);
    }

    public final PushIndexEntity a() {
        return this.b;
    }

    public final List b() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof wc8)) {
            return false;
        }
        wc8 wc8Var = (wc8) obj;
        return Intrinsics.b(this.a, wc8Var.a) && Intrinsics.b(this.b, wc8Var.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "PushDBAndNetData(netData=" + this.a + ", dbData=" + this.b + ")";
    }

    public wc8(ArrayList arrayList, PushIndexEntity pushIndexEntity) {
        this.a = arrayList;
        this.b = pushIndexEntity;
    }
}
