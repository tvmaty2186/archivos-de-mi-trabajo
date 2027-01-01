package defpackage;

import com.mbridge.msdk.playercommon.exoplayer2.C;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class cd4 {
    public final /* synthetic */ int a;
    public boolean b;
    public boolean c;
    public boolean d;
    public int e;
    public int f;
    public long g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public long f426h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Object f427i;

    public /* synthetic */ cd4(Object obj, int i2) {
        this.a = i2;
        this.f427i = obj;
    }

    public final void a(byte[] bArr, int i2, int i3) {
        switch (this.a) {
            case 0:
                if (this.c) {
                    int i4 = this.f;
                    int i5 = (i2 + 1) - i4;
                    if (i5 >= i3) {
                        this.f = (i3 - i2) + i4;
                    } else {
                        this.d = ((bArr[i5] & 192) >> 6) == 0;
                        this.c = false;
                    }
                }
                break;
            default:
                if (this.c) {
                    int i6 = this.f;
                    int i7 = (i2 + 1) - i6;
                    if (i7 >= i3) {
                        this.f = (i3 - i2) + i6;
                    } else {
                        this.d = ((bArr[i7] & 192) >> 6) == 0;
                        this.c = false;
                    }
                }
                break;
        }
    }

    public void b(int i2, long j, boolean z) {
        bxb.m(this.f426h != C.TIME_UNSET);
        if (this.e == 182 && z && this.b) {
            ((cha) this.f427i).c(this.f426h, this.d ? 1 : 0, (int) (j - this.g), i2, null);
        }
        if (this.e != 179) {
            this.g = j;
        }
    }
}
