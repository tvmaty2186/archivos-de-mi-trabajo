package defpackage;

import android.graphics.Bitmap;
import android.graphics.Color;
import android.text.method.PasswordTransformationMethod;
import android.util.Patterns;
import android.view.View;
import android.widget.TextView;
import androidx.compose.ui.node.e;
import com.airbnb.lottie.parser.moshi.JsonReader$Token;
import com.airbnb.lottie.parser.moshi.a;
import com.google.android.gms.internal.measurement.zznu;
import com.google.android.gms.internal.measurement.zzot;
import com.google.android.gms.internal.measurement.zzoy;
import com.google.android.gms.internal.measurement.zzpl;
import com.tapjoy.TJAdUnitConstants;
import java.util.Map;
import java.util.Set;
import java.util.WeakHashMap;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.g;
import kotlin.text.Regex;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class ib9 implements nza, g, afb, xp1, hk4, x35, fi3, b94, gp5, w35, tw8, ep6, ycc {
    public static final ib9 b = new ib9(0);
    public static final ib9 c = new ib9(1);
    public static final /* synthetic */ ib9 d = new ib9(2);
    public static final ib9 e = new ib9(3);
    public static ib9 f;
    public final /* synthetic */ int a;

    public /* synthetic */ ib9(int i2) {
        this.a = i2;
    }

    /* JADX WARN: Code duplicated, block: B:30:0x005a A[Catch: all -> 0x00c1, TRY_LEAVE, TryCatch #1 {all -> 0x00c1, blocks: (B:5:0x000f, B:7:0x0013, B:19:0x0037, B:21:0x0040, B:30:0x005a, B:39:0x0073, B:48:0x008b, B:62:0x00ba, B:47:0x0088, B:38:0x0070, B:29:0x0057, B:17:0x0031, B:11:0x001f, B:14:0x0029, B:24:0x004c, B:42:0x007f, B:51:0x0097, B:54:0x00a1, B:56:0x00a7, B:59:0x00ae, B:33:0x0066), top: B:74:0x000f, inners: #0, #2, #3, #4, #5 }] */
    /* JADX WARN: Code duplicated, block: B:39:0x0073 A[Catch: all -> 0x00c1, TRY_LEAVE, TryCatch #1 {all -> 0x00c1, blocks: (B:5:0x000f, B:7:0x0013, B:19:0x0037, B:21:0x0040, B:30:0x005a, B:39:0x0073, B:48:0x008b, B:62:0x00ba, B:47:0x0088, B:38:0x0070, B:29:0x0057, B:17:0x0031, B:11:0x001f, B:14:0x0029, B:24:0x004c, B:42:0x007f, B:51:0x0097, B:54:0x00a1, B:56:0x00a7, B:59:0x00ae, B:33:0x0066), top: B:74:0x000f, inners: #0, #2, #3, #4, #5 }] */
    /* JADX WARN: Code duplicated, block: B:48:0x008b A[Catch: all -> 0x00c1, TRY_LEAVE, TryCatch #1 {all -> 0x00c1, blocks: (B:5:0x000f, B:7:0x0013, B:19:0x0037, B:21:0x0040, B:30:0x005a, B:39:0x0073, B:48:0x008b, B:62:0x00ba, B:47:0x0088, B:38:0x0070, B:29:0x0057, B:17:0x0031, B:11:0x001f, B:14:0x0029, B:24:0x004c, B:42:0x007f, B:51:0x0097, B:54:0x00a1, B:56:0x00a7, B:59:0x00ae, B:33:0x0066), top: B:74:0x000f, inners: #0, #2, #3, #4, #5 }] */
    /* JADX WARN: Code duplicated, block: B:50:0x0095  */
    /* JADX WARN: Code duplicated, block: B:53:0x009f  */
    /* JADX WARN: Code duplicated, block: B:54:0x00a1 A[Catch: all -> 0x00b9, TryCatch #4 {all -> 0x00b9, blocks: (B:51:0x0097, B:54:0x00a1, B:56:0x00a7, B:59:0x00ae), top: B:79:0x0097, outer: #1 }] */
    /* JADX WARN: Code duplicated, block: B:56:0x00a7 A[Catch: all -> 0x00b9, TryCatch #4 {all -> 0x00b9, blocks: (B:51:0x0097, B:54:0x00a1, B:56:0x00a7, B:59:0x00ae), top: B:79:0x0097, outer: #1 }] */
    /* JADX WARN: Code duplicated, block: B:77:0x007f A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:79:0x0097 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:81:0x0066 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:84:? A[RETURN, SYNTHETIC] */
    public static final boolean p(View view) {
        boolean z;
        TextView textView;
        TextView textView2;
        TextView textView3;
        String strJ;
        boolean zMatches;
        ib9 ib9Var = b;
        Set set = st1.a;
        if (set.contains(ib9.class)) {
            return false;
        }
        try {
            if (!(view instanceof TextView)) {
                return false;
            }
            TextView textView4 = (TextView) view;
            if (set.contains(ib9Var)) {
                z = false;
            } else {
                try {
                    z = textView4.getInputType() == 128 ? true : textView4.getTransformationMethod() instanceof PasswordTransformationMethod;
                } catch (Throwable th) {
                    st1.a(ib9Var, th);
                    z = false;
                }
            }
            if (!z && !ib9Var.o((TextView) view)) {
                TextView textView5 = (TextView) view;
                if (st1.a.contains(ib9Var)) {
                    textView = (TextView) view;
                    if (st1.a.contains(ib9Var)) {
                        textView2 = (TextView) view;
                        if (st1.a.contains(ib9Var)) {
                            textView3 = (TextView) view;
                            if (st1.a.contains(ib9Var)) {
                                zMatches = false;
                            } else {
                                try {
                                    if (textView3.getInputType() == 32) {
                                        zMatches = true;
                                    } else {
                                        strJ = m9b.j(textView3);
                                        if (strJ != null || strJ.length() == 0) {
                                            zMatches = false;
                                        } else {
                                            zMatches = Patterns.EMAIL_ADDRESS.matcher(strJ).matches();
                                        }
                                    }
                                } catch (Throwable th2) {
                                    st1.a(ib9Var, th2);
                                }
                            }
                            if (!zMatches) {
                                return false;
                            }
                        } else {
                            try {
                                if (textView2.getInputType() != 3) {
                                    textView3 = (TextView) view;
                                    if (st1.a.contains(ib9Var)) {
                                        zMatches = false;
                                    } else if (textView3.getInputType() == 32) {
                                        zMatches = true;
                                    } else {
                                        strJ = m9b.j(textView3);
                                        if (strJ != null) {
                                            zMatches = false;
                                        } else {
                                            zMatches = false;
                                        }
                                    }
                                    if (!zMatches) {
                                        return false;
                                    }
                                }
                            } catch (Throwable th3) {
                                st1.a(ib9Var, th3);
                            }
                        }
                    } else {
                        try {
                            if (textView.getInputType() != 112) {
                                textView2 = (TextView) view;
                                if (st1.a.contains(ib9Var)) {
                                    textView3 = (TextView) view;
                                    if (st1.a.contains(ib9Var)) {
                                        zMatches = false;
                                    } else if (textView3.getInputType() == 32) {
                                        zMatches = true;
                                    } else {
                                        strJ = m9b.j(textView3);
                                        if (strJ != null) {
                                            zMatches = false;
                                        } else {
                                            zMatches = false;
                                        }
                                    }
                                    if (!zMatches) {
                                        return false;
                                    }
                                } else if (textView2.getInputType() != 3) {
                                    textView3 = (TextView) view;
                                    if (st1.a.contains(ib9Var)) {
                                        zMatches = false;
                                    } else if (textView3.getInputType() == 32) {
                                        zMatches = true;
                                    } else {
                                        strJ = m9b.j(textView3);
                                        if (strJ != null) {
                                            zMatches = false;
                                        } else {
                                            zMatches = false;
                                        }
                                    }
                                    if (!zMatches) {
                                        return false;
                                    }
                                }
                            }
                        } catch (Throwable th4) {
                            st1.a(ib9Var, th4);
                        }
                    }
                } else {
                    try {
                        if (textView5.getInputType() != 96) {
                            textView = (TextView) view;
                            if (st1.a.contains(ib9Var)) {
                                textView2 = (TextView) view;
                                if (st1.a.contains(ib9Var)) {
                                    textView3 = (TextView) view;
                                    if (st1.a.contains(ib9Var)) {
                                        zMatches = false;
                                    } else if (textView3.getInputType() == 32) {
                                        zMatches = true;
                                    } else {
                                        strJ = m9b.j(textView3);
                                        if (strJ != null) {
                                            zMatches = false;
                                        } else {
                                            zMatches = false;
                                        }
                                    }
                                    if (!zMatches) {
                                        return false;
                                    }
                                } else if (textView2.getInputType() != 3) {
                                    textView3 = (TextView) view;
                                    if (st1.a.contains(ib9Var)) {
                                        zMatches = false;
                                    } else if (textView3.getInputType() == 32) {
                                        zMatches = true;
                                    } else {
                                        strJ = m9b.j(textView3);
                                        if (strJ != null) {
                                            zMatches = false;
                                        } else {
                                            zMatches = false;
                                        }
                                    }
                                    if (!zMatches) {
                                        return false;
                                    }
                                }
                            } else if (textView.getInputType() != 112) {
                                textView2 = (TextView) view;
                                if (st1.a.contains(ib9Var)) {
                                    textView3 = (TextView) view;
                                    if (st1.a.contains(ib9Var)) {
                                        zMatches = false;
                                    } else if (textView3.getInputType() == 32) {
                                        zMatches = true;
                                    } else {
                                        strJ = m9b.j(textView3);
                                        if (strJ != null) {
                                            zMatches = false;
                                        } else {
                                            zMatches = false;
                                        }
                                    }
                                    if (!zMatches) {
                                        return false;
                                    }
                                } else if (textView2.getInputType() != 3) {
                                    textView3 = (TextView) view;
                                    if (st1.a.contains(ib9Var)) {
                                        zMatches = false;
                                    } else if (textView3.getInputType() == 32) {
                                        zMatches = true;
                                    } else {
                                        strJ = m9b.j(textView3);
                                        if (strJ != null) {
                                            zMatches = false;
                                        } else {
                                            zMatches = false;
                                        }
                                    }
                                    if (!zMatches) {
                                        return false;
                                    }
                                }
                            }
                        }
                    } catch (Throwable th5) {
                        st1.a(ib9Var, th5);
                    }
                }
            }
            return true;
        } catch (Throwable th6) {
            st1.a(ib9.class, th6);
            return false;
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // defpackage.ep6
    public boolean a(String str, Map map) {
        map.getClass();
        switch (str.hashCode()) {
            case -1886160473:
                if (!str.equals("playVideo")) {
                    return true;
                }
                break;
            case -1700226527:
                if (str.equals("openPrivacySheet")) {
                    return map.containsKey("data");
                }
                return true;
            case -733616544:
                if (str.equals("createCalendarEvent")) {
                    return map.containsKey("eventJSON");
                }
                return true;
            case 3417674:
                if (!str.equals("open")) {
                    return true;
                }
                break;
            case 133423073:
                if (str.equals("setOrientationProperties")) {
                    return map.containsKey("allowOrientationChange") && map.containsKey("forceOrientation");
                }
                return true;
            case 459238621:
                if (!str.equals("storePicture")) {
                    return true;
                }
                break;
            case 624734601:
                if (str.equals("setResizeProperties")) {
                    return map.containsKey(TJAdUnitConstants.String.WIDTH) && map.containsKey(TJAdUnitConstants.String.HEIGHT) && map.containsKey("offsetX") && map.containsKey("offsetY") && map.containsKey("customClosePosition") && map.containsKey("allowOffscreen");
                }
                return true;
            case 1614272768:
                if (str.equals("useCustomClose")) {
                    return map.containsKey("useCustomClose");
                }
                return true;
            default:
                return true;
        }
        return map.containsKey("url");
    }

    @Override // defpackage.gp5
    public int b() {
        return 1;
    }

    @Override // defpackage.b94
    public rv8 build() {
        return new rv8();
    }

    @Override // defpackage.gp5
    public void c(e eVar, long j, lj4 lj4Var, boolean z, boolean z2) {
        lj4Var.getClass();
        eVar.m(j, lj4Var, z, z2);
    }

    @Override // defpackage.tw8
    public void d(Object obj) {
        ((Bitmap) obj).recycle();
    }

    @Override // defpackage.ep6
    public String e(String str) {
        return str.substring(8);
    }

    @Override // defpackage.fi3
    public void endTracks() {
        throw new UnsupportedOperationException();
    }

    @Override // defpackage.fi3
    public void f(m99 m99Var) {
        throw new UnsupportedOperationException();
    }

    @Override // defpackage.xp1
    public long g(long j, long j2) {
        float fMax = Math.max(mm9.d(j2) / mm9.d(j), mm9.b(j2) / mm9.b(j));
        return bxb.a(fMax, fMax);
    }

    @Override // defpackage.hk4
    public kl7 h(ek4 ek4Var, ak4 ak4Var) {
        return new gk4(ek4Var, ak4Var);
    }

    @Override // defpackage.gp5
    public void i(fp5 fp5Var) {
        e28 e28Var = (e28) fp5Var;
        e28Var.getClass();
        ((h28) e28Var.b).E().getClass();
    }

    @Override // defpackage.hk4
    public kl7 j() {
        return new gk4(ek4.n, null);
    }

    @Override // defpackage.nza
    public Object k(a aVar, float f2) {
        boolean z = aVar.Z() == JsonReader$Token.BEGIN_ARRAY;
        if (z) {
            aVar.d();
        }
        double dS = aVar.s();
        double dS2 = aVar.s();
        double dS3 = aVar.s();
        double dS4 = aVar.Z() == JsonReader$Token.NUMBER ? aVar.s() : 1.0d;
        if (z) {
            aVar.k();
        }
        if (dS <= 1.0d && dS2 <= 1.0d && dS3 <= 1.0d) {
            dS *= 255.0d;
            dS2 *= 255.0d;
            dS3 *= 255.0d;
            if (dS4 <= 1.0d) {
                dS4 *= 255.0d;
            }
        }
        return Integer.valueOf(Color.argb((int) dS4, (int) dS, (int) dS2, (int) dS3));
    }

    @Override // defpackage.gp5
    public Object l(fp5 fp5Var) {
        e28 e28Var = (e28) fp5Var;
        e28Var.getClass();
        return ((h28) e28Var.b).E();
    }

    @Override // defpackage.ep6
    public boolean m(String str) {
        return CollectionsKt.H(kp6.c, str);
    }

    @Override // defpackage.gp5
    public boolean n(e eVar) {
        eVar.getClass();
        return true;
    }

    public boolean o(TextView textView) {
        if (st1.a.contains(this)) {
            return false;
        }
        try {
            String strReplace = new Regex("\\s").replace(m9b.j(textView), "");
            int length = strReplace.length();
            if (length >= 12 && length <= 19) {
                int i2 = 0;
                boolean z = false;
                for (int i3 = length - 1; -1 < i3; i3--) {
                    char cCharAt = strReplace.charAt(i3);
                    if (!Character.isDigit(cCharAt)) {
                        return false;
                    }
                    int iDigit = Character.digit((int) cCharAt, 10);
                    if (iDigit < 0) {
                        throw new IllegalArgumentException("Char " + cCharAt + " is not a decimal digit");
                    }
                    if (z && (iDigit = iDigit * 2) > 9) {
                        iDigit = (iDigit % 10) + 1;
                    }
                    i2 += iDigit;
                    z = !z;
                }
                if (i2 % 10 == 0) {
                    return true;
                }
            }
            return false;
        } catch (Throwable th) {
            st1.a(this, th);
            return false;
        }
    }

    @Override // defpackage.afb
    public ktb r(View view, ktb ktbVar, cw5 cw5Var) {
        cw5Var.d = ktbVar.a() + cw5Var.d;
        WeakHashMap weakHashMap = d7b.a;
        boolean z = view.getLayoutDirection() == 1;
        int iB = ktbVar.b();
        int iC = ktbVar.c();
        int i2 = cw5Var.a + (z ? iC : iB);
        cw5Var.a = i2;
        int i3 = cw5Var.c;
        if (!z) {
            iB = iC;
        }
        int i4 = i3 + iB;
        cw5Var.c = i4;
        view.setPaddingRelative(i2, cw5Var.b, i4, cw5Var.d);
        return ktbVar;
    }

    @Override // defpackage.fi3
    public cha track(int i2, int i3) {
        throw new UnsupportedOperationException();
    }

    @Override // defpackage.ycc
    public Object zza() {
        switch (this.a) {
            case 19:
                return Boolean.valueOf(zzoy.zzj());
            case 20:
                return Long.valueOf(zznu.zzab());
            case 21:
                return zzot.zze();
            case 22:
                return zznu.zzbd();
            default:
                return Boolean.valueOf(zzpl.zzg());
        }
    }
}
