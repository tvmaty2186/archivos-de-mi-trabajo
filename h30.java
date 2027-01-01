package defpackage;

import com.bytedance.sdk.openadsdk.TTAdConstant;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class h30 implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ k30 b;

    public /* synthetic */ h30(k30 k30Var, int i2, long j, long j2) {
        this.a = 1;
        this.b = k30Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i2 = this.a;
        k30 k30Var = this.b;
        switch (i2) {
            case 0:
                mf3 mf3Var = k30Var.b;
                int i3 = iya.a;
                r52 r52Var = mf3Var.a.r;
                r52Var.I(r52Var.H(), TTAdConstant.IMAGE_MODE_1012, new h52(8));
                break;
            case 1:
                mf3 mf3Var2 = k30Var.b;
                int i4 = iya.a;
                r52 r52Var2 = mf3Var2.a.r;
                r52Var2.I(r52Var2.H(), TTAdConstant.IMAGE_MODE_1011, new o52(2));
                break;
            case 2:
                mf3 mf3Var3 = k30Var.b;
                int i5 = iya.a;
                r52 r52Var3 = mf3Var3.a.r;
                r52Var3.I(r52Var3.H(), 1008, new qh1(29));
                break;
            case 3:
                mf3 mf3Var4 = k30Var.b;
                int i6 = iya.a;
                r52 r52Var4 = mf3Var4.a.r;
                r52Var4.I(r52Var4.H(), 1029, new j52(27));
                break;
            case 4:
                mf3 mf3Var5 = k30Var.b;
                int i7 = iya.a;
                r52 r52Var5 = mf3Var5.a.r;
                r52Var5.I(r52Var5.H(), TTAdConstant.IMAGE_MODE_1010, new h52(13));
                break;
            case 5:
                mf3 mf3Var6 = k30Var.b;
                int i8 = iya.a;
                r52 r52Var6 = mf3Var6.a.r;
                r52Var6.I(r52Var6.H(), 1007, new h52(29));
                break;
            case 6:
                mf3 mf3Var7 = k30Var.b;
                int i9 = iya.a;
                r52 r52Var7 = mf3Var7.a.r;
                r52Var7.I(r52Var7.H(), 1009, new o52(1));
                break;
            default:
                mf3 mf3Var8 = k30Var.b;
                int i10 = iya.a;
                r52 r52Var8 = mf3Var8.a.r;
                r52Var8.I(r52Var8.H(), 1014, new h52(24));
                break;
        }
    }

    public /* synthetic */ h30(k30 k30Var, long j) {
        this.a = 4;
        this.b = k30Var;
    }

    public /* synthetic */ h30(k30 k30Var, ox3 ox3Var, o42 o42Var) {
        this.a = 6;
        this.b = k30Var;
    }

    public /* synthetic */ h30(k30 k30Var, Object obj, int i2) {
        this.a = i2;
        this.b = k30Var;
    }

    public /* synthetic */ h30(k30 k30Var, String str, long j, long j2) {
        this.a = 2;
        this.b = k30Var;
    }
}
