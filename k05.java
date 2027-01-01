package defpackage;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.media.MediaCodec;
import android.os.Build;
import com.facebook.appevents.ml.ModelManager$Task;
import com.google.android.gms.internal.measurement.zznu;
import com.google.android.gms.internal.measurement.zznv;
import java.io.ByteArrayOutputStream;
import java.io.Closeable;
import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.nio.ByteBuffer;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.b;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class k05 implements t83, fw1, tw8, x35, ww8, uj3, qb6, ycc {
    public static boolean c;
    public static boolean d;
    public static volatile xc0 f;
    public static volatile cj5 g;
    public final /* synthetic */ int a;
    public static final k05 b = new k05(0);
    public static final k05 e = new k05(2);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final k05 f3449h = new k05(3);

    public /* synthetic */ k05(int i2) {
        this.a = i2;
    }

    public static MediaCodec a(ob6 ob6Var) throws IOException {
        ob6Var.a.getClass();
        String str = ob6Var.a.a;
        iw6.i("createCodec:" + str);
        MediaCodec mediaCodecCreateByCodecName = MediaCodec.createByCodecName(str);
        iw6.t();
        return mediaCodecCreateByCodecName;
    }

    public static int b(double d2, double[] dArr) {
        int i2 = 1;
        while (i2 < dArr.length - 1 && dArr[i2] < d2) {
            i2++;
        }
        return i2 - 1;
    }

    public static final Map c(Context context) {
        String string;
        String packageName;
        if (context != null) {
            ApplicationInfo applicationInfo = context.getApplicationInfo();
            int i2 = applicationInfo.labelRes;
            packageName = context.getPackageName();
            if (i2 == 0) {
                string = applicationInfo.nonLocalizedLabel.toString();
            } else {
                string = context.getString(i2);
                string.getClass();
            }
        } else {
            string = null;
            packageName = null;
        }
        Pair pair = new Pair("appDisplayName", string);
        Pair pair2 = new Pair("appIdentifier", packageName);
        Pair pair3 = new Pair("platform", "android");
        Pair pair4 = new Pair("deviceName", Build.MODEL);
        Map map = vj8.a;
        Object obj = map.get("major");
        Object obj2 = map.get("minor");
        Object obj3 = map.get("patch");
        Object obj4 = map.get("prerelease");
        String strM = obj4 != null ? y02.m(obj4, "-") : null;
        if (strM == null) {
            strM = "";
        }
        return b.h(pair, pair2, pair3, pair4, new Pair("reactNativeVersion", obj + "." + obj2 + "." + obj3 + strM));
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x003a, code lost:
    
        if (r23.equals("extend") != false) goto L20;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x006b, code lost:
    
        if (r24.equals("extend") != false) goto L38;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static double e(double r13, double r15, double r17, double r19, double r21, java.lang.String r23, java.lang.String r24) {
        /*
            r0 = r23
            r1 = r24
            int r2 = (r13 > r15 ? 1 : (r13 == r15 ? 0 : -1))
            r3 = 0
            java.lang.String r5 = "Invalid extrapolation type "
            java.lang.String r6 = "extend"
            java.lang.String r7 = "identity"
            java.lang.String r8 = "clamp"
            r9 = 94742715(0x5a5a8bb, float:1.5578507E-35)
            r10 = -135761730(0xfffffffff7e870be, float:-9.428903E33)
            r11 = -1289044198(0xffffffffb32abf1a, float:-3.9755015E-8)
            if (r2 >= 0) goto L47
            if (r0 == 0) goto L3d
            int r12 = r0.hashCode()
            if (r12 == r11) goto L36
            if (r12 == r10) goto L2f
            if (r12 != r9) goto L3d
            boolean r13 = r0.equals(r8)
            if (r13 == 0) goto L3d
            r13 = r15
            goto L47
        L2f:
            boolean r1 = r0.equals(r7)
            if (r1 == 0) goto L3d
            return r13
        L36:
            boolean r12 = r0.equals(r6)
            if (r12 == 0) goto L3d
            goto L47
        L3d:
            java.lang.String r13 = "for left extrapolation"
            java.lang.String r13 = defpackage.yz0.h(r5, r0, r13)
            defpackage.l57.y(r13)
            return r3
        L47:
            int r0 = (r13 > r17 ? 1 : (r13 == r17 ? 0 : -1))
            if (r0 <= 0) goto L78
            if (r1 == 0) goto L6e
            int r0 = r1.hashCode()
            if (r0 == r11) goto L67
            if (r0 == r10) goto L60
            if (r0 != r9) goto L6e
            boolean r13 = r1.equals(r8)
            if (r13 == 0) goto L6e
            r13 = r17
            goto L78
        L60:
            boolean r0 = r1.equals(r7)
            if (r0 == 0) goto L6e
            return r13
        L67:
            boolean r0 = r1.equals(r6)
            if (r0 == 0) goto L6e
            goto L78
        L6e:
            java.lang.String r13 = "for right extrapolation"
            java.lang.String r13 = defpackage.yz0.h(r5, r1, r13)
            defpackage.l57.y(r13)
            return r3
        L78:
            int r0 = (r19 > r21 ? 1 : (r19 == r21 ? 0 : -1))
            if (r0 != 0) goto L7d
            goto L83
        L7d:
            int r0 = (r15 > r17 ? 1 : (r15 == r17 ? 0 : -1))
            if (r0 != 0) goto L85
            if (r2 > 0) goto L84
        L83:
            return r19
        L84:
            return r21
        L85:
            double r0 = r21 - r19
            double r13 = r13 - r15
            double r13 = r13 * r0
            double r0 = r17 - r15
            double r13 = r13 / r0
            double r13 = r13 + r19
            return r13
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.k05.e(double, double, double, double, double, java.lang.String, java.lang.String):double");
    }

    @Override // defpackage.uj3
    public Object create() {
        try {
            return new d49(MessageDigest.getInstance("SHA-256"));
        } catch (NoSuchAlgorithmException e2) {
            kd4.k(e2);
            return null;
        }
    }

    @Override // defpackage.tw8
    public void d(Object obj) {
        try {
            eb1.a((Closeable) obj);
        } catch (IOException unused) {
        }
    }

    public String f(HttpURLConnection httpURLConnection) throws Throwable {
        ByteArrayOutputStream byteArrayOutputStream;
        InputStream inputStream = null;
        try {
            InputStream inputStream2 = httpURLConnection.getInputStream();
            try {
                byteArrayOutputStream = new ByteArrayOutputStream();
                try {
                    byte[] bArr = new byte[1024];
                    while (true) {
                        int i2 = inputStream2.read(bArr);
                        if (i2 <= 0) {
                            break;
                        }
                        byteArrayOutputStream.write(bArr, 0, i2);
                    }
                    String str = new String(byteArrayOutputStream.toByteArray(), StandardCharsets.UTF_8);
                    try {
                        byteArrayOutputStream.flush();
                        Unit unit = Unit.a;
                    } catch (Throwable unused) {
                    }
                    try {
                        byteArrayOutputStream.close();
                        Unit unit2 = Unit.a;
                    } catch (Throwable unused2) {
                    }
                    try {
                        inputStream2.close();
                        Unit unit3 = Unit.a;
                    } catch (Throwable unused3) {
                    }
                    return str;
                } catch (Throwable th) {
                    th = th;
                    inputStream = inputStream2;
                    if (byteArrayOutputStream != null) {
                        try {
                            byteArrayOutputStream.flush();
                            Unit unit4 = Unit.a;
                        } catch (Throwable unused4) {
                        }
                    }
                    if (byteArrayOutputStream != null) {
                        try {
                            byteArrayOutputStream.close();
                            Unit unit5 = Unit.a;
                        } catch (Throwable unused5) {
                        }
                    }
                    if (inputStream == null) {
                        throw th;
                    }
                    try {
                        inputStream.close();
                        Unit unit6 = Unit.a;
                        throw th;
                    } catch (Throwable unused6) {
                        throw th;
                    }
                }
            } catch (Throwable th2) {
                byteArrayOutputStream = null;
                inputStream = inputStream2;
                th = th2;
            }
        } catch (Throwable th3) {
            th = th3;
            byteArrayOutputStream = null;
        }
    }

    @Override // defpackage.qb6
    public sb6 g(ob6 ob6Var) {
        MediaCodec mediaCodecA = null;
        try {
            mediaCodecA = a(ob6Var);
            iw6.i("configureCodec");
            mediaCodecA.configure(ob6Var.b, ob6Var.d, ob6Var.e, 0);
            iw6.t();
            iw6.i("startCodec");
            mediaCodecA.start();
            iw6.t();
            return new rl7(mediaCodecA);
        } catch (IOException | RuntimeException e2) {
            if (mediaCodecA != null) {
                mediaCodecA.release();
            }
            throw e2;
        }
    }

    public boolean h(String str) {
        Set set = st1.a;
        if (set.contains(this)) {
            return false;
        }
        try {
            String str2 = null;
            if (!set.contains(this)) {
                try {
                    float[] fArr = new float[30];
                    for (int i2 = 0; i2 < 30; i2++) {
                        fArr[i2] = 0.0f;
                    }
                    String[] strArrF = wl6.f(ModelManager$Task.MTML_INTEGRITY_DETECT, new float[][]{fArr}, new String[]{str});
                    if (strArrF == null || (str2 = strArrF[0]) == null) {
                        str2 = "none";
                    }
                } catch (Throwable th) {
                    st1.a(this, th);
                }
            }
            return !"none".equals(str2);
        } catch (Throwable th2) {
            st1.a(this, th2);
            return false;
        }
    }

    @Override // defpackage.t83
    public void k(w83 w83Var) {
        int i2;
        String str = w83Var.d;
        int i3 = w83Var.a;
        int length = str.length();
        if (i3 < length) {
            char cCharAt = str.charAt(i3);
            i2 = 0;
            while (lu0.U(cCharAt) && i3 < length) {
                i2++;
                i3++;
                if (i3 < length) {
                    cCharAt = str.charAt(i3);
                }
            }
        } else {
            i2 = 0;
        }
        if (i2 >= 2) {
            char cCharAt2 = str.charAt(w83Var.a);
            char cCharAt3 = str.charAt(w83Var.a + 1);
            if (lu0.U(cCharAt2) && lu0.U(cCharAt3)) {
                w83Var.e((char) ((cCharAt3 - '0') + ((cCharAt2 - '0') * 10) + 130));
                w83Var.a += 2;
                return;
            } else {
                throw new IllegalArgumentException("not digits: " + cCharAt2 + cCharAt3);
            }
        }
        char cA = w83Var.a();
        int iY = lu0.Y(str, w83Var.a, 0);
        if (iY == 0) {
            if (!lu0.V(cA)) {
                w83Var.e((char) (cA + 1));
                w83Var.a++;
                return;
            } else {
                w83Var.e((char) 235);
                w83Var.e((char) (cA - 127));
                w83Var.a++;
                return;
            }
        }
        if (iY == 1) {
            w83Var.e((char) 230);
            w83Var.b = 1;
            return;
        }
        if (iY == 2) {
            w83Var.e((char) 239);
            w83Var.b = 2;
            return;
        }
        if (iY == 3) {
            w83Var.e((char) 238);
            w83Var.b = 3;
        } else if (iY == 4) {
            w83Var.e((char) 240);
            w83Var.b = 4;
        } else if (iY != 5) {
            j2b.h("Illegal mode: ".concat(String.valueOf(iY)));
        } else {
            w83Var.e((char) 231);
            w83Var.b = 5;
        }
    }

    @Override // defpackage.ww8
    public fw8 m(fw8 fw8Var, ih7 ih7Var) {
        byte[] bArrArray;
        ByteBuffer byteBufferAsReadOnlyBuffer = ((w84) ((q84) fw8Var.get()).a.b).a.d.asReadOnlyBuffer();
        AtomicReference atomicReference = hv0.a;
        oza ozaVar = (byteBufferAsReadOnlyBuffer.isReadOnly() || !byteBufferAsReadOnlyBuffer.hasArray()) ? null : new oza(byteBufferAsReadOnlyBuffer.array(), byteBufferAsReadOnlyBuffer.arrayOffset(), byteBufferAsReadOnlyBuffer.limit());
        if (ozaVar != null && ozaVar.b == 0 && ozaVar.c == ozaVar.a.length) {
            bArrArray = byteBufferAsReadOnlyBuffer.array();
        } else {
            ByteBuffer byteBufferAsReadOnlyBuffer2 = byteBufferAsReadOnlyBuffer.asReadOnlyBuffer();
            byte[] bArr = new byte[byteBufferAsReadOnlyBuffer2.limit()];
            byteBufferAsReadOnlyBuffer2.get(bArr);
            bArrArray = bArr;
        }
        return new ew0(bArrArray);
    }

    @Override // defpackage.ycc
    public Object zza() {
        switch (this.a) {
            case 19:
                return Long.valueOf(zznu.zza());
            case 20:
                return Long.valueOf(zznu.zzad());
            case 21:
                return Long.valueOf(zznu.zzg());
            case 22:
                return zznu.zzbi();
            default:
                return Integer.valueOf((int) zznv.zza());
        }
    }
}
