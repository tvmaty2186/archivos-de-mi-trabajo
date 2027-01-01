package defpackage;

import androidx.transition.Transition;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public interface mja {
    void a();

    default void b(Transition transition) {
        e(transition);
    }

    void c();

    default void d(Transition transition) {
        f(transition);
    }

    void e(Transition transition);

    void f(Transition transition);

    void g(Transition transition);
}
