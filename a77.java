package defpackage;

import android.app.PendingIntent;
import android.os.Bundle;
import androidx.core.graphics.drawable.IconCompat;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class a77 {
    public final Bundle a;
    public IconCompat b;
    public final yr8[] c;
    public final boolean d;
    public final boolean e;
    public final int f;
    public final boolean g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f38h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final CharSequence f39i;
    public final PendingIntent j;
    public final boolean k;

    public a77(IconCompat iconCompat, CharSequence charSequence, PendingIntent pendingIntent, Bundle bundle, yr8[] yr8VarArr, boolean z, int i2, boolean z2, boolean z3, boolean z4) {
        this.e = true;
        this.b = iconCompat;
        if (iconCompat != null) {
            int i3 = iconCompat.a;
            if ((i3 == -1 ? dr4.d(iconCompat.b) : i3) == 2) {
                this.f38h = iconCompat.d();
            }
        }
        this.f39i = r77.c(charSequence);
        this.j = pendingIntent;
        this.a = bundle == null ? new Bundle() : bundle;
        this.c = yr8VarArr;
        this.d = z;
        this.f = i2;
        this.e = z2;
        this.g = z3;
        this.k = z4;
    }

    public a77(int i2, CharSequence charSequence, PendingIntent pendingIntent, Bundle bundle, yr8[] yr8VarArr, boolean z, int i3, boolean z2, boolean z3, boolean z4) {
        this(i2 != 0 ? IconCompat.c(null, "", i2) : null, charSequence, pendingIntent, bundle, yr8VarArr, z, i3, z2, z3, z4);
    }
}
