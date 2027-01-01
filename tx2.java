package defpackage;

import android.os.Handler;
import android.os.HandlerThread;
import com.google.android.gms.internal.playcore_hsdp.zzg;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class tx2 implements zzg {
    public final String a;

    public /* synthetic */ tx2(String str) {
        this.a = str;
    }

    public static tx2 a(gl7 gl7Var) {
        String str;
        gl7Var.G(2);
        int iT = gl7Var.t();
        int i2 = iT >> 1;
        int iT2 = ((gl7Var.t() >> 3) & 31) | ((iT & 1) << 5);
        if (i2 == 4 || i2 == 5 || i2 == 7 || i2 == 8) {
            str = "dvhe";
        } else if (i2 == 9) {
            str = "dvav";
        } else {
            if (i2 != 10) {
                return null;
            }
            str = "dav1";
        }
        StringBuilder sbN = js1.n(str);
        sbN.append(i2 < 10 ? ".0" : ".");
        sbN.append(i2);
        return new tx2(jl5.j(sbN, iT2 < 10 ? ".0" : ".", iT2));
    }

    @Override // com.google.android.gms.internal.playcore_hsdp.zzg
    public Object zza() {
        HandlerThread handlerThread = new HandlerThread(this.a, 10);
        handlerThread.start();
        return new Handler(handlerThread.getLooper());
    }
}
