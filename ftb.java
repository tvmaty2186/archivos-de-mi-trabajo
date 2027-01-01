package defpackage;

import android.view.WindowInsets;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public class ftb extends etb {
    public ftb(@NonNull ktb ktbVar, @NonNull WindowInsets windowInsets) {
        super(ktbVar, windowInsets);
    }

    @Override // defpackage.itb
    @NonNull
    public ktb a() {
        return ktb.h(this.c.consumeDisplayCutout(), null);
    }

    @Override // defpackage.itb
    @Nullable
    public sw2 e() {
        return sw2.e(this.c.getDisplayCutout());
    }

    @Override // defpackage.dtb, defpackage.itb
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ftb)) {
            return false;
        }
        ftb ftbVar = (ftb) obj;
        return Objects.equals(this.c, ftbVar.c) && Objects.equals(this.g, ftbVar.g);
    }

    @Override // defpackage.itb
    public int hashCode() {
        return this.c.hashCode();
    }
}
