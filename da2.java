package defpackage;

import android.util.Base64;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class da2 implements k2a {
    public final /* synthetic */ int a;

    public /* synthetic */ da2(int i2) {
        this.a = i2;
    }

    @Override // defpackage.k2a
    public final Object get() {
        switch (this.a) {
            case 0:
                byte[] bArr = new byte[12];
                ga2.f2847i.nextBytes(bArr);
                return Base64.encodeToString(bArr, 10);
            case 1:
                byte[] bArr2 = new byte[12];
                ha2.f2925h.nextBytes(bArr2);
                return Base64.encodeToString(bArr2, 10);
            case 2:
                return new j92();
            case 3:
                return new k92();
            case 4:
                try {
                    Class<?> cls = Class.forName("io.bidmachine.media3.effect.DefaultVideoFrameProcessor$Factory$Builder");
                    Object objInvoke = cls.getMethod("build", null).invoke(cls.getConstructor(null).newInstance(null), null);
                    objInvoke.getClass();
                    return (fu7) objInvoke;
                } catch (Exception e) {
                    gha.q(e);
                    return null;
                }
            default:
                throw new IllegalStateException();
        }
    }
}
