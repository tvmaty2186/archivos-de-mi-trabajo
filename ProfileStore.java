package androidx.webkit;

import defpackage.h88;
import defpackage.pqb;
import defpackage.tqb;
import defpackage.x88;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public interface ProfileStore {
    static ProfileStore getInstance() {
        if (!pqb.j.b()) {
            throw pqb.a();
        }
        if (x88.b == null) {
            x88.b = new x88(tqb.a.getProfileStore());
        }
        return x88.b;
    }

    boolean deleteProfile(String str);

    List<String> getAllProfileNames();

    h88 getOrCreateProfile(String str);

    h88 getProfile(String str);
}
