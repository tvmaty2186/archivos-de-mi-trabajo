package defpackage;

import com.facebook.yoga.YogaNative;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class sp3 {
    public final /* synthetic */ int a;
    public long b;

    public sp3() {
        this.a = 2;
        this.b = Long.MIN_VALUE;
    }

    public id6 a() {
        return new id6(this);
    }

    public void finalize() throws Throwable {
        switch (this.a) {
            case 5:
                try {
                    long j = this.b;
                    if (j != 0) {
                        this.b = 0L;
                        YogaNative.jni_YGConfigFreeJNI(j);
                        break;
                    }
                    return;
                } finally {
                    super.finalize();
                }
            default:
                super.finalize();
                return;
        }
    }
}
