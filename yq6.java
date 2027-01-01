package defpackage;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public abstract class yq6 implements wq6 {
    public boolean equals(Object obj) {
        if (obj instanceof wq6) {
            wq6 wq6Var = (wq6) obj;
            if (getCount() == wq6Var.getCount() && hya.y(getElement(), wq6Var.getElement())) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        Object element = getElement();
        return getCount() ^ (element == null ? 0 : element.hashCode());
    }

    @Override // defpackage.wq6
    public String toString() {
        String strValueOf = String.valueOf(getElement());
        int count = getCount();
        return count == 1 ? strValueOf : do3.e(count, strValueOf, " x ");
    }
}
