package defpackage;

import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.util.Log;
import com.facebook.AuthenticationTokenClaims;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public final class qzb {
    public final s6c a;
    public final String b;
    public final Context c;
    public final b4a d;
    public final mzb e;

    public qzb(Context context, s6c s6cVar, b4a b4aVar) {
        this.b = context.getPackageName();
        this.a = s6cVar;
        this.d = b4aVar;
        this.c = context;
        s6c s6cVar2 = ozb.a;
        try {
            if (context.getPackageManager().getApplicationInfo("com.android.vending", 0).enabled) {
                try {
                    if (ozb.b(context.getPackageManager().getPackageInfo("com.android.vending", 64).signatures)) {
                        this.e = new mzb(context, s6cVar, "IntegrityService", rzb.a, new a4a(7));
                        return;
                    }
                } catch (PackageManager.NameNotFoundException unused) {
                    s6cVar2.c("Play Store package is not found.", new Object[0]);
                }
            } else {
                s6cVar2.c("Play Store package is disabled.", new Object[0]);
            }
        } catch (PackageManager.NameNotFoundException unused2) {
            s6cVar2.c("Play Store package is not found.", new Object[0]);
        }
        Object[] objArr = new Object[0];
        if (Log.isLoggable("PlayCore", 6)) {
            Log.e("PlayCore", s6c.d(s6cVar.a, "Phonesky is not installed.", objArr));
        } else {
            s6cVar.getClass();
        }
        this.e = null;
    }

    public static /* bridge */ /* synthetic */ Bundle a(qzb qzbVar, byte[] bArr, Long l) {
        Bundle bundle = new Bundle();
        bundle.putString("package.name", qzbVar.b);
        bundle.putByteArray(AuthenticationTokenClaims.JSON_KEY_NONCE, bArr);
        bundle.putInt("playcore.integrity.version.major", 1);
        bundle.putInt("playcore.integrity.version.minor", 4);
        bundle.putInt("playcore.integrity.version.patch", 0);
        if (l != null) {
            bundle.putLong("cloud.prj", l.longValue());
        }
        ArrayList arrayList = new ArrayList();
        iw6.g(3, arrayList);
        bundle.putParcelableArrayList("event_timestamps", new ArrayList<>(iw6.b(arrayList)));
        return bundle;
    }
}
