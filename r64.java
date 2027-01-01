package defpackage;

import androidx.datastore.preferences.protobuf.GeneratedMessageLite$MethodToInvoke;
import androidx.datastore.preferences.protobuf.n;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public final class r64 implements fj6 {
    public static final r64 b = new r64(0);
    public final /* synthetic */ int a;

    public /* synthetic */ r64(int i2) {
        this.a = i2;
    }

    @Override // defpackage.fj6
    public final og8 a(Class cls) {
        switch (this.a) {
            case 0:
                if (!n.class.isAssignableFrom(cls)) {
                    zg0.p("Unsupported message type: ".concat(cls.getName()));
                    return null;
                }
                try {
                    return (og8) n.c(cls.asSubclass(n.class)).b(GeneratedMessageLite$MethodToInvoke.BUILD_MESSAGE_INFO);
                } catch (Exception e) {
                    x7c.o("Unable to get message info for ".concat(cls.getName()), e);
                    return null;
                }
            default:
                throw new IllegalStateException("This should never be called.");
        }
    }

    @Override // defpackage.fj6
    public final boolean b(Class cls) {
        switch (this.a) {
            case 0:
                return n.class.isAssignableFrom(cls);
            default:
                return false;
        }
    }
}
