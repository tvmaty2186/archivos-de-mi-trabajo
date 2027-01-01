package defpackage;

import android.app.PendingIntent;
import android.os.Bundle;
import androidx.core.graphics.drawable.IconCompat;
import java.util.ArrayList;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class z67 {
    public final IconCompat a;
    public final CharSequence b;
    public final PendingIntent c;
    public boolean d;
    public final Bundle e;
    public ArrayList f;
    public int g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f4701h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f4702i;
    public boolean j;

    public z67(IconCompat iconCompat, CharSequence charSequence, PendingIntent pendingIntent, Bundle bundle) {
        this.d = true;
        this.f4701h = true;
        this.a = iconCompat;
        this.b = r77.c(charSequence);
        this.c = pendingIntent;
        this.e = bundle;
        this.f = null;
        this.d = true;
        this.g = 0;
        this.f4701h = true;
        this.f4702i = false;
        this.j = false;
    }

    public final a77 a() {
        CharSequence[] charSequenceArr;
        Set set;
        if (this.f4702i && this.c == null) {
            j2b.o("Contextual Actions must contain a valid PendingIntent");
            return null;
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = this.f;
        if (arrayList3 != null) {
            int size = arrayList3.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList3.get(i2);
                i2++;
                yr8 yr8Var = (yr8) obj;
                if (yr8Var.d || (!((charSequenceArr = yr8Var.c) == null || charSequenceArr.length == 0) || (set = yr8Var.g) == null || set.isEmpty())) {
                    arrayList2.add(yr8Var);
                } else {
                    arrayList.add(yr8Var);
                }
            }
        }
        if (!arrayList.isEmpty()) {
        }
        return new a77(this.a, this.b, this.c, this.e, arrayList2.isEmpty() ? null : (yr8[]) arrayList2.toArray(new yr8[arrayList2.size()]), this.d, this.g, this.f4701h, this.f4702i, this.j);
    }

    public z67(IconCompat iconCompat, CharSequence charSequence, PendingIntent pendingIntent) {
        this(iconCompat, charSequence, pendingIntent, new Bundle());
    }
}
