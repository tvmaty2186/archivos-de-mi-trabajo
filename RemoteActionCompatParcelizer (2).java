package androidx.core.app;

import android.app.PendingIntent;
import android.os.Parcel;
import android.text.TextUtils;
import androidx.core.graphics.drawable.IconCompat;
import defpackage.c2b;
import defpackage.d2b;
import defpackage.e2b;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public class RemoteActionCompatParcelizer {
    public static RemoteActionCompat read(c2b c2bVar) {
        RemoteActionCompat remoteActionCompat = new RemoteActionCompat();
        e2b e2bVarH = remoteActionCompat.a;
        boolean z = true;
        if (c2bVar.e(1)) {
            e2bVarH = c2bVar.h();
        }
        remoteActionCompat.a = (IconCompat) e2bVarH;
        CharSequence charSequence = remoteActionCompat.b;
        if (c2bVar.e(2)) {
            charSequence = (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(((d2b) c2bVar).e);
        }
        remoteActionCompat.b = charSequence;
        CharSequence charSequence2 = remoteActionCompat.c;
        if (c2bVar.e(3)) {
            charSequence2 = (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(((d2b) c2bVar).e);
        }
        remoteActionCompat.c = charSequence2;
        remoteActionCompat.d = (PendingIntent) c2bVar.g(remoteActionCompat.d, 4);
        boolean z2 = remoteActionCompat.e;
        if (c2bVar.e(5)) {
            z2 = ((d2b) c2bVar).e.readInt() != 0;
        }
        remoteActionCompat.e = z2;
        boolean z3 = remoteActionCompat.f;
        if (!c2bVar.e(6)) {
            z = z3;
        } else if (((d2b) c2bVar).e.readInt() == 0) {
            z = false;
        }
        remoteActionCompat.f = z;
        return remoteActionCompat;
    }

    public static void write(RemoteActionCompat remoteActionCompat, c2b c2bVar) {
        c2bVar.getClass();
        IconCompat iconCompat = remoteActionCompat.a;
        c2bVar.i(1);
        c2bVar.l(iconCompat);
        CharSequence charSequence = remoteActionCompat.b;
        c2bVar.i(2);
        Parcel parcel = ((d2b) c2bVar).e;
        TextUtils.writeToParcel(charSequence, parcel, 0);
        CharSequence charSequence2 = remoteActionCompat.c;
        c2bVar.i(3);
        TextUtils.writeToParcel(charSequence2, parcel, 0);
        c2bVar.k(remoteActionCompat.d, 4);
        boolean z = remoteActionCompat.e;
        c2bVar.i(5);
        parcel.writeInt(z ? 1 : 0);
        boolean z2 = remoteActionCompat.f;
        c2bVar.i(6);
        parcel.writeInt(z2 ? 1 : 0);
    }
}
