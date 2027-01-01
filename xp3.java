package defpackage;

import android.util.SparseBooleanArray;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class xp3 {
    public final /* synthetic */ int a;
    public final SparseBooleanArray b;
    public boolean c;

    public xp3(int i2) {
        this.a = i2;
        switch (i2) {
            case 1:
                this.b = new SparseBooleanArray();
                break;
            default:
                this.b = new SparseBooleanArray();
                break;
        }
    }

    public final void a(int i2) {
        switch (this.a) {
            case 0:
                bxb.m(!this.c);
                this.b.append(i2, true);
                break;
            default:
                jna.h(!this.c);
                this.b.append(i2, true);
                break;
        }
    }

    public yp3 b() {
        bxb.m(!this.c);
        this.c = true;
        return new yp3(this.b);
    }

    public zp3 c() {
        jna.h(!this.c);
        this.c = true;
        return new zp3(this.b);
    }
}
