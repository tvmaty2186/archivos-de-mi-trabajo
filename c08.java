package defpackage;

import com.newleaf.app.android.victor.base.multitype.ObservableArrayList;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class c08 extends r34 {
    public final ObservableArrayList m;

    public c08(ObservableArrayList observableArrayList) {
        this.m = observableArrayList;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof c08) && this.m.equals(((c08) obj).m);
    }

    public final int hashCode() {
        return this.m.hashCode();
    }

    public final String toString() {
        return "PlayingDetailMoreLikeModel(list=" + this.m + ")";
    }
}
