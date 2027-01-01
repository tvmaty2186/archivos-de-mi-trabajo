package defpackage;

import android.os.RemoteException;
import androidx.room.e;
import java.util.Collection;
import java.util.Set;
import kotlin.collections.EmptySet;
import kotlin.collections.builders.SetBuilder;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class lc7 {
    public final ah6 a;
    public final int[] b;
    public final String[] c;
    public final Set d;

    public lc7(ah6 ah6Var, int[] iArr, String[] strArr) {
        ah6Var.getClass();
        iArr.getClass();
        strArr.getClass();
        this.a = ah6Var;
        this.b = iArr;
        this.c = strArr;
        if (iArr.length == strArr.length) {
            this.d = !(strArr.length == 0) ? bg9.a(strArr[0]) : EmptySet.INSTANCE;
        } else {
            j2b.h("Check failed.");
            throw null;
        }
    }

    public final void a(Set set) {
        Collection collectionBuild;
        set.getClass();
        int[] iArr = this.b;
        int length = iArr.length;
        if (length == 0) {
            collectionBuild = EmptySet.INSTANCE;
        } else if (length != 1) {
            SetBuilder setBuilder = new SetBuilder();
            int length2 = iArr.length;
            int i2 = 0;
            int i3 = 0;
            while (i2 < length2) {
                int i4 = i3 + 1;
                if (set.contains(Integer.valueOf(iArr[i2]))) {
                    setBuilder.add(this.c[i3]);
                }
                i2++;
                i3 = i4;
            }
            collectionBuild = setBuilder.build();
        } else {
            collectionBuild = set.contains(Integer.valueOf(iArr[0])) ? this.d : EmptySet.INSTANCE;
        }
        if (collectionBuild.isEmpty()) {
            return;
        }
        ah6 ah6Var = this.a;
        ah6Var.getClass();
        collectionBuild.getClass();
        e eVar = (e) ah6Var.c;
        if (eVar.e.get()) {
            return;
        }
        try {
            dp4 dp4Var = eVar.g;
            if (dp4Var != null) {
                dp4Var.o(eVar.f, (String[]) collectionBuild.toArray(new String[0]));
            }
        } catch (RemoteException unused) {
        }
    }
}
