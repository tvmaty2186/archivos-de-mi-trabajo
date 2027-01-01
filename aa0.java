package defpackage;

import android.view.ViewStructure;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class aa0 {
    public static final aa0 a = new aa0();

    public final int a(@NotNull ViewStructure viewStructure, int i2) {
        viewStructure.getClass();
        return viewStructure.addChildCount(i2);
    }

    @Nullable
    public final ViewStructure b(@NotNull ViewStructure viewStructure, int i2) {
        viewStructure.getClass();
        return viewStructure.newChild(i2);
    }

    public final void c(@NotNull ViewStructure viewStructure, int i2, int i3, int i4, int i5, int i6, int i7) {
        viewStructure.getClass();
        viewStructure.setDimens(i2, i3, i4, i5, i6, i7);
    }

    public final void d(@NotNull ViewStructure viewStructure, int i2, @Nullable String str, @Nullable String str2, @Nullable String str3) {
        viewStructure.getClass();
        viewStructure.setId(i2, str, str2, str3);
    }
}
