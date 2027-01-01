package defpackage;

import com.explorestack.protobuf.b3;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class p64 implements dj6 {
    public static final p64 b = new p64(0);
    public final /* synthetic */ int a;

    public /* synthetic */ p64(int i2) {
        this.a = i2;
    }

    @Override // defpackage.dj6
    public final oz9 a(Class cls) {
        switch (this.a) {
            case 0:
                if (!b3.class.isAssignableFrom(cls)) {
                    throw new IllegalArgumentException("Unsupported message type: ".concat(cls.getName()));
                }
                try {
                    b3.b(cls.asSubclass(b3.class));
                    throw null;
                } catch (Exception e) {
                    throw new RuntimeException("Unable to get message info for ".concat(cls.getName()), e);
                }
            default:
                throw new IllegalStateException("This should never be called.");
        }
    }

    @Override // defpackage.dj6
    public final boolean b(Class cls) {
        switch (this.a) {
            case 0:
                return b3.class.isAssignableFrom(cls);
            default:
                return false;
        }
    }
}
