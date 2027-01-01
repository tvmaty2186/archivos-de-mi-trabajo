package defpackage;

import com.cicada.player.utils.webVtt.VttCssStyle;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public final class vz {
    public final /* synthetic */ int a;
    public int b;
    public int c;

    public vz() {
        this.a = 2;
        this.b = 65536;
        this.c = VttCssStyle.STYLE_HAS_SHADOW_WIDTH;
    }

    public void a(int i2) {
        int i3;
        int i4 = this.c;
        if (i4 < i2 || (i3 = this.b) <= 0) {
            xi3.q("com.facebook.imagepipeline.memory.BasePool.Counter", "Unexpected decrement of %d. Current numBytes = %d, count = %d", Integer.valueOf(i2), Integer.valueOf(this.c), Integer.valueOf(this.b));
        } else {
            this.b = i3 - 1;
            this.c = i4 - i2;
        }
    }

    public int b() {
        switch (this.a) {
            case 6:
                int i2 = this.c;
                if (i2 == 2) {
                    return 10;
                }
                if (i2 == 5) {
                    return 11;
                }
                if (i2 == 29) {
                    return 12;
                }
                if (i2 == 42) {
                    return 16;
                }
                if (i2 != 22) {
                    return i2 != 23 ? 0 : 15;
                }
                return 1073741824;
            default:
                int i3 = this.c;
                if (i3 == 2) {
                    return 10;
                }
                if (i3 == 5) {
                    return 11;
                }
                if (i3 == 29) {
                    return 12;
                }
                if (i3 == 42) {
                    return 16;
                }
                if (i3 != 22) {
                    return i3 != 23 ? 0 : 15;
                }
                return 1073741824;
        }
    }

    public int c() {
        return this.c | this.b;
    }

    public int d() {
        return this.c;
    }

    public void e(int i2) {
        this.c = i2;
    }

    public String f(int i2, String str) {
        str.getClass();
        String strK = ez9.K(Math.min(i2, this.b), str);
        this.b -= strK.length();
        return strK;
    }

    public /* synthetic */ vz(int i2, int i3, int i4) {
        this.a = i4;
        this.b = i2;
        this.c = i3;
    }
}
