package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class w74 {
    public final List a;

    public w74(List list) {
        list.getClass();
        this.a = list;
        if (list.isEmpty()) {
            zg0.p("credentialOptions should not be empty");
            throw null;
        }
    }
}
