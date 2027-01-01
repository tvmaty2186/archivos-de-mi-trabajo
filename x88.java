package defpackage;

import androidx.webkit.ProfileStore;
import java.lang.reflect.InvocationHandler;
import java.util.List;
import org.chromium.support_lib_boundary.ProfileBoundaryInterface;
import org.chromium.support_lib_boundary.ProfileStoreBoundaryInterface;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class x88 implements ProfileStore {
    public static x88 b;
    public final ProfileStoreBoundaryInterface a;

    public x88(ProfileStoreBoundaryInterface profileStoreBoundaryInterface) {
        this.a = profileStoreBoundaryInterface;
    }

    @Override // androidx.webkit.ProfileStore
    public final boolean deleteProfile(String str) {
        if (pqb.j.b()) {
            return this.a.deleteProfile(str);
        }
        throw pqb.a();
    }

    @Override // androidx.webkit.ProfileStore
    public final List getAllProfileNames() {
        if (pqb.j.b()) {
            return this.a.getAllProfileNames();
        }
        throw pqb.a();
    }

    @Override // androidx.webkit.ProfileStore
    public final h88 getOrCreateProfile(String str) {
        if (pqb.j.b()) {
            return new gb6((ProfileBoundaryInterface) jr0.e(ProfileBoundaryInterface.class, this.a.getOrCreateProfile(str)));
        }
        throw pqb.a();
    }

    @Override // androidx.webkit.ProfileStore
    public final h88 getProfile(String str) {
        if (!pqb.j.b()) {
            throw pqb.a();
        }
        InvocationHandler profile = this.a.getProfile(str);
        if (profile != null) {
            return new gb6((ProfileBoundaryInterface) jr0.e(ProfileBoundaryInterface.class, profile));
        }
        return null;
    }
}
