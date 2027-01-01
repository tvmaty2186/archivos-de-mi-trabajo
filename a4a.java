package defpackage;

import android.content.Context;
import android.os.Bundle;
import android.os.IBinder;
import com.google.firebase.analytics.connector.internal.AnalyticsConnectorRegistrar;
import kotlin.coroutines.g;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public final class a4a implements g, yj, ra1, i8c, zzb, sk1, q43 {
    public static a4a b;
    public final /* synthetic */ int a;

    public a4a(xz1 xz1Var, zzb zzbVar) {
        this.a = 8;
    }

    @Override // defpackage.i1c
    public Object a() {
        switch (this.a) {
            case 8:
                break;
        }
        return new b4a();
    }

    @Override // defpackage.i8c
    public Object b(IBinder iBinder) {
        return r5c.G(iBinder);
    }

    @Override // defpackage.sk1
    public Object c(tr trVar) {
        return AnalyticsConnectorRegistrar.lambda$getComponents$0(trVar);
    }

    @Override // defpackage.q43
    public p43 d(Context context, String str, o43 o43Var) {
        int iB;
        int i2 = -1;
        switch (this.a) {
            case 11:
                p43 p43Var = new p43();
                int iB2 = o43Var.b(context, str, true);
                p43Var.b = iB2;
                if (iB2 != 0) {
                    p43Var.c = 1;
                } else {
                    int iA = o43Var.a(context, str);
                    p43Var.a = iA;
                    if (iA != 0) {
                        p43Var.c = -1;
                    }
                }
                return p43Var;
            default:
                p43 p43Var2 = new p43();
                int iA2 = o43Var.a(context, str);
                p43Var2.a = iA2;
                int i3 = 0;
                if (iA2 != 0) {
                    iB = o43Var.b(context, str, false);
                    p43Var2.b = iB;
                } else {
                    iB = o43Var.b(context, str, true);
                    p43Var2.b = iB;
                }
                int i4 = p43Var2.a;
                if (i4 == 0) {
                    if (iB == 0) {
                        i2 = 0;
                    }
                    p43Var2.c = i2;
                    return p43Var2;
                }
                i3 = i4;
                if (i3 < iB) {
                    i2 = 1;
                }
                p43Var2.c = i2;
                return p43Var2;
        }
    }

    @Override // defpackage.ra1
    public long getTime() {
        return System.currentTimeMillis();
    }

    public /* synthetic */ a4a(int i2) {
        this.a = i2;
    }

    @Override // defpackage.yj
    public void e(Bundle bundle) {
    }
}
