package defpackage;

import android.database.Observable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class hp8 extends Observable {
    public final boolean a() {
        return !((Observable) this).mObservers.isEmpty();
    }

    public final void b() {
        for (int size = ((Observable) this).mObservers.size() - 1; size >= 0; size--) {
            ((ip8) ((Observable) this).mObservers.get(size)).onChanged();
        }
    }

    public final void c(int i2, int i3) {
        for (int size = ((Observable) this).mObservers.size() - 1; size >= 0; size--) {
            ((ip8) ((Observable) this).mObservers.get(size)).onItemRangeMoved(i2, i3, 1);
        }
    }

    public final void d(int i2, int i3, Object obj) {
        for (int size = ((Observable) this).mObservers.size() - 1; size >= 0; size--) {
            ((ip8) ((Observable) this).mObservers.get(size)).onItemRangeChanged(i2, i3, obj);
        }
    }

    public final void e(int i2, int i3) {
        for (int size = ((Observable) this).mObservers.size() - 1; size >= 0; size--) {
            ((ip8) ((Observable) this).mObservers.get(size)).onItemRangeInserted(i2, i3);
        }
    }

    public final void f(int i2, int i3) {
        for (int size = ((Observable) this).mObservers.size() - 1; size >= 0; size--) {
            ((ip8) ((Observable) this).mObservers.get(size)).onItemRangeRemoved(i2, i3);
        }
    }

    public final void g() {
        for (int size = ((Observable) this).mObservers.size() - 1; size >= 0; size--) {
            ((ip8) ((Observable) this).mObservers.get(size)).onStateRestorationPolicyChanged();
        }
    }
}
