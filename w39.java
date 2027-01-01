package defpackage;

import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public interface w39 extends ud3 {
    void P(t78 t78Var);

    @Override // defpackage.ud3
    default void d(t78 t78Var) {
        try {
            P(t78Var);
        } catch (Throwable th) {
            try {
                b(th);
                Unit unit = Unit.a;
            } catch (Throwable unused) {
            }
        }
    }

    default void b(Throwable th) {
    }
}
