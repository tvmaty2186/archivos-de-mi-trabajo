package defpackage;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class mj4 extends s61 {
    public byte[] j;
    public volatile boolean k;
    public byte[] l;

    @Override // defpackage.nw5
    public final void cancelLoad() {
        this.k = true;
    }

    @Override // defpackage.nw5
    public final void load() {
        try {
            this.f4097i.j(this.b);
            int i2 = 0;
            int i3 = 0;
            while (i2 != -1 && !this.k) {
                byte[] bArr = this.j;
                if (bArr.length < i3 + 16384) {
                    this.j = Arrays.copyOf(bArr, bArr.length + 16384);
                }
                i2 = this.f4097i.read(this.j, i3, 16384);
                if (i2 != -1) {
                    i3 += i2;
                }
            }
            if (!this.k) {
                this.l = Arrays.copyOf(this.j, i3);
            }
        } finally {
            n39.e(this.f4097i);
        }
    }
}
