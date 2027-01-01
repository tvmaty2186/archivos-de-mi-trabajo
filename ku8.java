package defpackage;

import com.google.common.collect.ImmutableList;
import io.bidmachine.media3.common.b;
import java.math.RoundingMode;
import java.util.Collection;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public abstract class ku8 {
    public final b a;
    public final ImmutableList b;
    public final long c;
    public final List d;
    public final List e;
    public final List f;
    public final hg8 g;

    public ku8(b bVar, List list, ia9 ia9Var, List list2, List list3, List list4) {
        bxb.h(!list.isEmpty());
        this.a = bVar;
        this.b = ImmutableList.copyOf((Collection) list);
        this.d = list2 == null ? Collections.EMPTY_LIST : Collections.unmodifiableList(list2);
        this.e = list3;
        this.f = list4;
        this.g = ia9Var.a(this);
        long j = ia9Var.c;
        long j2 = ia9Var.b;
        int i2 = jya.a;
        this.c = jya.W(j, 1000000L, j2, RoundingMode.DOWN);
    }

    public abstract String a();

    public abstract k02 b();

    public abstract hg8 d();
}
