package defpackage;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class q62 implements qu0 {
    public final long a;
    public final long b;
    public final long c;
    public final long d;

    public q62(long j, long j2, long j3, long j4) {
        this.a = j;
        this.b = j2;
        this.c = j3;
        this.d = j4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !wq8.a(q62.class).equals(wq8.a(obj.getClass()))) {
            return false;
        }
        q62 q62Var = (q62) obj;
        return kd1.b(this.a, q62Var.a) && kd1.b(this.b, q62Var.b) && kd1.b(this.c, q62Var.c) && kd1.b(this.d, q62Var.d);
    }

    public final int hashCode() {
        int i2 = kd1.j;
        ipa ipaVar = jpa.b;
        return Long.hashCode(this.d) + y02.c(y02.c(Long.hashCode(this.a) * 31, 31, this.b), 31, this.c);
    }
}
