package defpackage;

import android.os.Bundle;
import com.applovin.shadow.okhttp3.HttpUrl;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.measurement.internal.zzbg;
import com.google.android.gms.measurement.internal.zzbl;
import java.util.ArrayList;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class ldc {
    public static final AtomicReference b = new AtomicReference();
    public static final AtomicReference c = new AtomicReference();
    public static final AtomicReference d = new AtomicReference();
    public final cfc a;

    public ldc(cfc cfcVar) {
        this.a = cfcVar;
    }

    public static String d(String str, String[] strArr, String[] strArr2, AtomicReference atomicReference) {
        String str2;
        Preconditions.checkNotNull(strArr);
        Preconditions.checkNotNull(strArr2);
        Preconditions.checkNotNull(atomicReference);
        Preconditions.checkArgument(strArr.length == strArr2.length);
        for (int i2 = 0; i2 < strArr.length; i2++) {
            if (Objects.equals(str, strArr[i2])) {
                synchronized (atomicReference) {
                    try {
                        String[] strArr3 = (String[]) atomicReference.get();
                        if (strArr3 == null) {
                            strArr3 = new String[strArr2.length];
                            atomicReference.set(strArr3);
                        }
                        if (strArr3[i2] == null) {
                            strArr3[i2] = strArr2[i2] + "(" + strArr[i2] + ")";
                        }
                        str2 = strArr3[i2];
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                return str2;
            }
        }
        return str;
    }

    public final String a(Bundle bundle) {
        String strE;
        if (bundle == null) {
            return null;
        }
        if (!this.a.b()) {
            return bundle.toString();
        }
        StringBuilder sbN = js1.n("Bundle[{");
        for (String str : bundle.keySet()) {
            if (sbN.length() != 8) {
                sbN.append(", ");
            }
            sbN.append(f(str));
            sbN.append("=");
            Object obj = bundle.get(str);
            if (obj instanceof Bundle) {
                strE = e(new Object[]{obj});
            } else if (obj instanceof Object[]) {
                strE = e((Object[]) obj);
            } else {
                strE = obj instanceof ArrayList ? e(((ArrayList) obj).toArray()) : String.valueOf(obj);
            }
            sbN.append(strE);
        }
        sbN.append("}]");
        return sbN.toString();
    }

    public final String b(zzbl zzblVar) {
        String string;
        cfc cfcVar = this.a;
        if (!cfcVar.b()) {
            return zzblVar.toString();
        }
        StringBuilder sb = new StringBuilder("origin=");
        sb.append(zzblVar.zzc);
        sb.append(",name=");
        sb.append(c(zzblVar.zza));
        sb.append(",params=");
        zzbg zzbgVar = zzblVar.zzb;
        if (zzbgVar == null) {
            string = null;
        } else {
            string = !cfcVar.b() ? zzbgVar.toString() : a(zzbgVar.zzb());
        }
        sb.append(string);
        return sb.toString();
    }

    public final String c(String str) {
        if (str == null) {
            return null;
        }
        return !this.a.b() ? str : d(str, c94.o, c94.m, b);
    }

    public final String e(Object[] objArr) {
        if (objArr == null) {
            return HttpUrl.PATH_SEGMENT_ENCODE_SET_URI;
        }
        StringBuilder sbN = js1.n("[");
        for (Object obj : objArr) {
            String strA = obj instanceof Bundle ? a((Bundle) obj) : String.valueOf(obj);
            if (strA != null) {
                if (sbN.length() != 1) {
                    sbN.append(", ");
                }
                sbN.append(strA);
            }
        }
        sbN.append("]");
        return sbN.toString();
    }

    public final String f(String str) {
        if (str == null) {
            return null;
        }
        return !this.a.b() ? str : d(str, w34.j, w34.f4450i, c);
    }

    public final String g(String str) {
        if (str == null) {
            return null;
        }
        if (this.a.b()) {
            return str.startsWith("_exp_") ? yz0.h("experiment_id(", str, ")") : d(str, ki1.l, ki1.k, d);
        }
        return str;
    }
}
