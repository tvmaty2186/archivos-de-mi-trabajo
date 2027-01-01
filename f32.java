package defpackage;

import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public final class f32 implements Comparable {
    public q22 a;
    public int b;
    public String c;
    public Locale d;

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        q22 q22Var = ((f32) obj).a;
        int iA = h32.a(this.a.getRangeDurationField(), q22Var.getRangeDurationField());
        return iA != 0 ? iA : h32.a(this.a.getDurationField(), q22Var.getDurationField());
    }
}
