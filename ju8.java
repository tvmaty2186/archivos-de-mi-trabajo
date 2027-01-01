package defpackage;

import android.net.Uri;
import com.google.common.collect.ImmutableList;
import io.bidmachine.media3.common.b;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class ju8 extends ku8 {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final hg8 f3430h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final iy4 f3431i;

    /* JADX WARN: Multi-variable type inference failed */
    public ju8(b bVar, ImmutableList immutableList, ha9 ha9Var, ArrayList arrayList, List list, List list2) {
        super(bVar, immutableList, ha9Var, arrayList, list, list2);
        Uri.parse(((nh0) immutableList.get(0)).a);
        long j = ha9Var.e;
        hg8 hg8Var = j <= 0 ? null : new hg8(null, ha9Var.d, j);
        this.f3430h = hg8Var;
        this.f3431i = hg8Var == null ? new iy4(new hg8(null, 0L, -1L)) : null;
    }

    @Override // defpackage.ku8
    public final String a() {
        return null;
    }

    @Override // defpackage.ku8
    public final k02 b() {
        return this.f3431i;
    }

    @Override // defpackage.ku8
    public final hg8 d() {
        return this.f3430h;
    }
}
