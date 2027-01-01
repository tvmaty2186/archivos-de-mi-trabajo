package defpackage;

import com.mbridge.msdk.playercommon.exoplayer2.C;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class id4 {
    public long a;
    public boolean b;
    public int c;
    public long d;
    public boolean e;
    public boolean f;
    public boolean g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f3010h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f3011i;
    public long j;
    public long k;
    public boolean l;
    public final Object m;

    public void a(int i2) {
        long j = this.k;
        if (j != C.TIME_UNSET) {
            long j2 = this.a;
            long j3 = this.j;
            if (j2 == j3) {
                return;
            }
            int i3 = (int) (j2 - j3);
            ((cha) this.m).c(j, this.l ? 1 : 0, i3, i2, null);
        }
    }
}
