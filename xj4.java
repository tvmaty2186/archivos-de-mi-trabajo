package defpackage;

import com.google.common.collect.ImmutableList;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import io.bidmachine.media3.common.DrmInitData;
import java.util.Collection;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class xj4 extends yj4 {
    public final String l;
    public final ImmutableList m;

    public xj4(String str, xj4 xj4Var, String str2, long j, int i2, long j2, DrmInitData drmInitData, String str3, String str4, long j3, long j4, boolean z, List list) {
        super(str, xj4Var, j, i2, j2, drmInitData, str3, str4, j3, j4, z);
        this.l = str2;
        this.m = ImmutableList.copyOf((Collection) list);
    }

    public xj4(long j, long j2, String str, String str2, String str3) {
        this(str, null, "", 0L, -1, C.TIME_UNSET, null, str2, str3, j, j2, false, ImmutableList.of());
    }
}
