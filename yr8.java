package defpackage;

import android.app.RemoteInput;
import android.os.Build;
import android.os.Bundle;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class yr8 {
    public final String a;
    public final CharSequence b;
    public final CharSequence[] c;
    public final boolean d;
    public final int e;
    public final Bundle f;
    public final Set g;

    public yr8(String str, CharSequence charSequence, CharSequence[] charSequenceArr, boolean z, int i2, Bundle bundle, HashSet hashSet) {
        this.a = str;
        this.b = charSequence;
        this.c = charSequenceArr;
        this.d = z;
        this.e = i2;
        this.f = bundle;
        this.g = hashSet;
        if (i2 != 2 || z) {
            return;
        }
        zg0.p("setEditChoicesBeforeSending requires setAllowFreeFormInput");
        throw null;
    }

    public static RemoteInput a(yr8 yr8Var) {
        Set set;
        RemoteInput.Builder builderAddExtras = new RemoteInput.Builder(yr8Var.a).setLabel(yr8Var.b).setChoices(yr8Var.c).setAllowFreeFormInput(yr8Var.d).addExtras(yr8Var.f);
        if (Build.VERSION.SDK_INT >= 26 && (set = yr8Var.g) != null) {
            Iterator it = set.iterator();
            while (it.hasNext()) {
                wr8.d(builderAddExtras, (String) it.next(), true);
            }
        }
        if (Build.VERSION.SDK_INT >= 29) {
            xr8.b(builderAddExtras, yr8Var.e);
        }
        return builderAddExtras.build();
    }
}
