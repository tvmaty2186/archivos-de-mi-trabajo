package defpackage;

import android.text.TextUtils;
import android.util.Log;
import com.google.android.gms.common.internal.Preconditions;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class odc extends wec {
    public char d;
    public long e;
    public String f;
    public final pdc g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final pdc f3792h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final pdc f3793i;
    public final pdc j;
    public final pdc k;
    public final pdc l;
    public final pdc m;
    public final pdc n;
    public final pdc o;

    public odc(oec oecVar) {
        super(oecVar);
        this.d = (char) 0;
        this.e = -1L;
        this.g = new pdc(this, 6, false, false);
        this.f3792h = new pdc(this, 6, true, false);
        this.f3793i = new pdc(this, 6, false, true);
        this.j = new pdc(this, 5, false, false);
        this.k = new pdc(this, 5, true, false);
        this.l = new pdc(this, 5, false, true);
        this.m = new pdc(this, 4, false, false);
        this.n = new pdc(this, 3, false, false);
        this.o = new pdc(this, 2, false, false);
    }

    public static String M(Object obj, boolean z) {
        int iLastIndexOf;
        String className;
        int iLastIndexOf2;
        if (obj == null) {
            return "";
        }
        if (obj instanceof Integer) {
            obj = Long.valueOf(((Integer) obj).intValue());
        }
        if (obj instanceof Long) {
            if (!z) {
                return String.valueOf(obj);
            }
            Long l = (Long) obj;
            if (Math.abs(l.longValue()) < 100) {
                return String.valueOf(obj);
            }
            String str = String.valueOf(obj).charAt(0) == '-' ? "-" : "";
            String strValueOf = String.valueOf(Math.abs(l.longValue()));
            return str + Math.round(Math.pow(10.0d, strValueOf.length() - 1)) + "..." + str + Math.round(Math.pow(10.0d, strValueOf.length()) - 1.0d);
        }
        if (obj instanceof Boolean) {
            return String.valueOf(obj);
        }
        if (!(obj instanceof Throwable)) {
            if (obj instanceof qdc) {
                return ((qdc) obj).a;
            }
            return z ? "-" : String.valueOf(obj);
        }
        Throwable th = (Throwable) obj;
        StringBuilder sb = new StringBuilder(z ? th.getClass().getName() : th.toString());
        String canonicalName = oec.class.getCanonicalName();
        String strSubstring = (TextUtils.isEmpty(canonicalName) || (iLastIndexOf = canonicalName.lastIndexOf(46)) == -1) ? "" : canonicalName.substring(0, iLastIndexOf);
        for (StackTraceElement stackTraceElement : th.getStackTrace()) {
            if (!stackTraceElement.isNativeMethod() && (className = stackTraceElement.getClassName()) != null) {
                if (((TextUtils.isEmpty(className) || (iLastIndexOf2 = className.lastIndexOf(46)) == -1) ? "" : className.substring(0, iLastIndexOf2)).equals(strSubstring)) {
                    sb.append(": ");
                    sb.append(stackTraceElement);
                    break;
                }
            }
        }
        return sb.toString();
    }

    public static String N(boolean z, String str, Object obj, Object obj2, Object obj3) {
        String str2 = "";
        if (str == null) {
            str = "";
        }
        String strM = M(obj, z);
        String strM2 = M(obj2, z);
        String strM3 = M(obj3, z);
        StringBuilder sb = new StringBuilder();
        if (!TextUtils.isEmpty(str)) {
            sb.append(str);
            str2 = ": ";
        }
        String str3 = ", ";
        if (!TextUtils.isEmpty(strM)) {
            sb.append(str2);
            sb.append(strM);
            str2 = ", ";
        }
        if (TextUtils.isEmpty(strM2)) {
            str3 = str2;
        } else {
            sb.append(str2);
            sb.append(strM2);
        }
        if (!TextUtils.isEmpty(strM3)) {
            sb.append(str3);
            sb.append(strM3);
        }
        return sb.toString();
    }

    public static qdc O(String str) {
        if (str == null) {
            return null;
        }
        return new qdc(str);
    }

    @Override // defpackage.wec
    public final boolean L() {
        return false;
    }

    public final void P(int i2, boolean z, boolean z2, String str, Object obj, Object obj2, Object obj3) {
        if (!z && Q(i2)) {
            Log.println(i2, V(), N(false, str, obj, obj2, obj3));
        }
        if (z2 || i2 < 5) {
            return;
        }
        Preconditions.checkNotNull(str);
        gec gecVar = ((oec) this.b).j;
        if (gecVar == null) {
            Log.println(6, V(), "Scheduler not set. Not logging error/warn");
            return;
        }
        if (!gecVar.c) {
            Log.println(6, V(), "Scheduler not initialized. Not logging error/warn");
            return;
        }
        if (i2 < 0) {
            i2 = 0;
        }
        if (i2 >= 9) {
            i2 = 8;
        }
        gecVar.R(new tp2(this, i2, str, obj, obj2, obj3));
    }

    public final boolean Q(int i2) {
        return Log.isLoggable(V(), i2);
    }

    public final pdc R() {
        return this.n;
    }

    public final pdc S() {
        return this.g;
    }

    public final pdc T() {
        return this.o;
    }

    public final pdc U() {
        return this.j;
    }

    public final String V() {
        String str;
        synchronized (this) {
            try {
                if (this.f == null) {
                    String str2 = ((oec) this.b).d;
                    if (str2 == null) {
                        str2 = "FA";
                    }
                    this.f = str2;
                }
                Preconditions.checkNotNull(this.f);
                str = this.f;
            } catch (Throwable th) {
                throw th;
            }
        }
        return str;
    }
}
