package defpackage;

import android.net.Uri;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class cm9 extends kda {
    public static final Object g = new Object();
    public final long b;
    public final long c;
    public final boolean d;
    public final td6 e;
    public final md6 f;

    static {
        fd6 fd6Var = new fd6();
        ImmutableMap.of();
        ImmutableList.of();
        List list = Collections.EMPTY_LIST;
        ImmutableList immutableListOf = ImmutableList.of();
        qd6 qd6Var = qd6.c;
        Uri uri = Uri.EMPTY;
        if (uri != null) {
            new od6(uri, null, null, list, null, immutableListOf, null);
        }
        fd6Var.a();
        be6 be6Var = be6.G;
    }

    public cm9(long j, boolean z, boolean z2, td6 td6Var) {
        md6 md6Var = z2 ? td6Var.c : null;
        this.b = j;
        this.c = j;
        this.d = z;
        td6Var.getClass();
        this.e = td6Var;
        this.f = md6Var;
    }

    @Override // defpackage.kda
    public final int b(Object obj) {
        return g != obj ? -1 : 0;
    }

    @Override // defpackage.kda
    public final hda f(int i2, hda hdaVar, boolean z) {
        jna.f(i2, 1);
        Object obj = z ? g : null;
        hdaVar.getClass();
        hdaVar.h(null, obj, 0, this.b, 0L, sd.f, false);
        return hdaVar;
    }

    @Override // defpackage.kda
    public final int h() {
        return 1;
    }

    @Override // defpackage.kda
    public final Object l(int i2) {
        jna.f(i2, 1);
        return g;
    }

    @Override // defpackage.kda
    public final jda m(int i2, jda jdaVar, long j) {
        jna.f(i2, 1);
        jdaVar.b(jda.q, this.e, C.TIME_UNSET, C.TIME_UNSET, C.TIME_UNSET, this.d, false, this.f, 0L, this.c, 0, 0, 0L);
        return jdaVar;
    }

    @Override // defpackage.kda
    public final int o() {
        return 1;
    }
}
