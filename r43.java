package defpackage;

import android.content.ContentProviderClient;
import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.ProviderInfo;
import android.database.Cursor;
import android.database.MatrixCursor;
import android.net.Uri;
import android.os.Build;
import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import android.os.SystemClock;
import android.util.Log;
import com.google.android.gms.common.GoogleApiAvailabilityLight;
import com.google.android.gms.common.internal.Objects;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.util.CrashUtils;
import com.google.android.gms.common.util.PlatformVersion;
import com.google.android.gms.dynamite.DynamiteModule$DynamiteLoaderClassLoader;
import com.google.android.gms.dynamite.DynamiteModule$LoadingException;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public final class r43 {
    public static Boolean e = null;
    public static String f = null;
    public static boolean g = false;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static int f4012h = -1;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static Boolean f4013i;
    public static ahc m;
    public static khc n;
    public final Context a;
    public static final ThreadLocal j = new ThreadLocal();
    public static final qcc k = new qcc();
    public static final b4a l = new b4a();
    public static final a4a b = new a4a(11);
    public static final b4a c = new b4a();
    public static final a4a d = new a4a(12);

    public r43(Context context) {
        Preconditions.checkNotNull(context);
        this.a = context;
    }

    public static int a(Context context, String str) {
        try {
            ClassLoader classLoader = context.getApplicationContext().getClassLoader();
            StringBuilder sb = new StringBuilder(str.length() + 61);
            sb.append("com.google.android.gms.dynamite.descriptors.");
            sb.append(str);
            sb.append(".ModuleDescriptor");
            Class<?> clsLoadClass = classLoader.loadClass(sb.toString());
            Field declaredField = clsLoadClass.getDeclaredField("MODULE_ID");
            Field declaredField2 = clsLoadClass.getDeclaredField("MODULE_VERSION");
            if (Objects.equal(declaredField.get(null), str)) {
                return declaredField2.getInt(null);
            }
            String strValueOf = String.valueOf(declaredField.get(null));
            StringBuilder sb2 = new StringBuilder(strValueOf.length() + 50 + str.length() + 1);
            sb2.append("Module descriptor id '");
            sb2.append(strValueOf);
            sb2.append("' didn't match expected id '");
            sb2.append(str);
            sb2.append("'");
            Log.e("DynamiteModule", sb2.toString());
            return 0;
        } catch (ClassNotFoundException unused) {
            new StringBuilder(str.length() + 45);
            return 0;
        } catch (Exception e2) {
            Log.e("DynamiteModule", "Failed to load module descriptor class: ".concat(String.valueOf(e2.getMessage())));
            return 0;
        }
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0221 A[Catch: all -> 0x020a, DynamiteModule$LoadingException -> 0x020c, RemoteException -> 0x020f, TryCatch #10 {RemoteException -> 0x020f, DynamiteModule$LoadingException -> 0x020c, all -> 0x020a, blocks: (B:89:0x01fb, B:102:0x0234, B:104:0x023a, B:105:0x0243, B:106:0x024b, B:96:0x0212, B:97:0x021c, B:100:0x0221, B:101:0x022b, B:107:0x024c, B:108:0x0256, B:109:0x0257, B:110:0x0261, B:118:0x0273), top: B:162:0x00ec }] */
    /* JADX WARN: Code duplicated, block: B:101:0x022b A[Catch: all -> 0x020a, DynamiteModule$LoadingException -> 0x020c, RemoteException -> 0x020f, TryCatch #10 {RemoteException -> 0x020f, DynamiteModule$LoadingException -> 0x020c, all -> 0x020a, blocks: (B:89:0x01fb, B:102:0x0234, B:104:0x023a, B:105:0x0243, B:106:0x024b, B:96:0x0212, B:97:0x021c, B:100:0x0221, B:101:0x022b, B:107:0x024c, B:108:0x0256, B:109:0x0257, B:110:0x0261, B:118:0x0273), top: B:162:0x00ec }] */
    /* JADX WARN: Code duplicated, block: B:104:0x023a A[Catch: all -> 0x020a, DynamiteModule$LoadingException -> 0x020c, RemoteException -> 0x020f, TryCatch #10 {RemoteException -> 0x020f, DynamiteModule$LoadingException -> 0x020c, all -> 0x020a, blocks: (B:89:0x01fb, B:102:0x0234, B:104:0x023a, B:105:0x0243, B:106:0x024b, B:96:0x0212, B:97:0x021c, B:100:0x0221, B:101:0x022b, B:107:0x024c, B:108:0x0256, B:109:0x0257, B:110:0x0261, B:118:0x0273), top: B:162:0x00ec }] */
    /* JADX WARN: Code duplicated, block: B:105:0x0243 A[Catch: all -> 0x020a, DynamiteModule$LoadingException -> 0x020c, RemoteException -> 0x020f, TryCatch #10 {RemoteException -> 0x020f, DynamiteModule$LoadingException -> 0x020c, all -> 0x020a, blocks: (B:89:0x01fb, B:102:0x0234, B:104:0x023a, B:105:0x0243, B:106:0x024b, B:96:0x0212, B:97:0x021c, B:100:0x0221, B:101:0x022b, B:107:0x024c, B:108:0x0256, B:109:0x0257, B:110:0x0261, B:118:0x0273), top: B:162:0x00ec }] */
    /* JADX WARN: Code duplicated, block: B:107:0x024c A[Catch: all -> 0x020a, DynamiteModule$LoadingException -> 0x020c, RemoteException -> 0x020f, TryCatch #10 {RemoteException -> 0x020f, DynamiteModule$LoadingException -> 0x020c, all -> 0x020a, blocks: (B:89:0x01fb, B:102:0x0234, B:104:0x023a, B:105:0x0243, B:106:0x024b, B:96:0x0212, B:97:0x021c, B:100:0x0221, B:101:0x022b, B:107:0x024c, B:108:0x0256, B:109:0x0257, B:110:0x0261, B:118:0x0273), top: B:162:0x00ec }] */
    /* JADX WARN: Code duplicated, block: B:109:0x0257 A[Catch: all -> 0x020a, DynamiteModule$LoadingException -> 0x020c, RemoteException -> 0x020f, TryCatch #10 {RemoteException -> 0x020f, DynamiteModule$LoadingException -> 0x020c, all -> 0x020a, blocks: (B:89:0x01fb, B:102:0x0234, B:104:0x023a, B:105:0x0243, B:106:0x024b, B:96:0x0212, B:97:0x021c, B:100:0x0221, B:101:0x022b, B:107:0x024c, B:108:0x0256, B:109:0x0257, B:110:0x0261, B:118:0x0273), top: B:162:0x00ec }] */
    /* JADX WARN: Code duplicated, block: B:113:0x0266  */
    /* JADX WARN: Code duplicated, block: B:135:0x02cb  */
    /* JADX WARN: Code duplicated, block: B:136:0x02d1  */
    /* JADX WARN: Code duplicated, block: B:139:0x02da  */
    /* JADX WARN: Code duplicated, block: B:144:0x02ec A[Catch: all -> 0x00b4, TryCatch #10 {all -> 0x00b4, blocks: (B:5:0x003e, B:9:0x00ad, B:16:0x00b9, B:19:0x00bf, B:31:0x00e8, B:119:0x0274, B:120:0x027f, B:128:0x028f, B:130:0x02a6, B:132:0x02b7, B:142:0x02e3, B:143:0x02eb, B:123:0x0282, B:124:0x0283, B:125:0x028b, B:144:0x02ec, B:145:0x030d, B:146:0x030e, B:147:0x035c), top: B:166:0x003e }] */
    /* JADX WARN: Code duplicated, block: B:159:0x00ed A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:161:0x00e8 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:163:0x012f A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:19:0x00bf A[Catch: all -> 0x00b4, TRY_LEAVE, TryCatch #10 {all -> 0x00b4, blocks: (B:5:0x003e, B:9:0x00ad, B:16:0x00b9, B:19:0x00bf, B:31:0x00e8, B:119:0x0274, B:120:0x027f, B:128:0x028f, B:130:0x02a6, B:132:0x02b7, B:142:0x02e3, B:143:0x02eb, B:123:0x0282, B:124:0x0283, B:125:0x028b, B:144:0x02ec, B:145:0x030d, B:146:0x030e, B:147:0x035c), top: B:166:0x003e }] */
    /* JADX WARN: Code duplicated, block: B:22:0x00d3  */
    /* JADX WARN: Code duplicated, block: B:23:0x00d7  */
    /* JADX WARN: Code duplicated, block: B:26:0x00de  */
    /* JADX WARN: Code duplicated, block: B:29:0x00e5  */
    /* JADX WARN: Code duplicated, block: B:36:0x00f3 A[Catch: all -> 0x0262, TryCatch #0 {all -> 0x0262, blocks: (B:34:0x00ed, B:36:0x00f3, B:37:0x00f5), top: B:159:0x00ed }] */
    /* JADX WARN: Code duplicated, block: B:39:0x00f8 A[Catch: all -> 0x0168, DynamiteModule$LoadingException -> 0x016d, RemoteException -> 0x0172, TRY_ENTER, TryCatch #11 {RemoteException -> 0x0172, DynamiteModule$LoadingException -> 0x016d, all -> 0x0168, blocks: (B:33:0x00ec, B:39:0x00f8, B:41:0x00ff, B:42:0x012e, B:46:0x0134, B:48:0x013c, B:50:0x0140, B:51:0x014e, B:58:0x0159, B:66:0x0185, B:68:0x018d, B:69:0x0194, B:70:0x019c, B:65:0x0177, B:73:0x019f, B:74:0x01a0, B:75:0x01a8, B:76:0x01a9, B:77:0x01b1, B:80:0x01b4, B:81:0x01b5, B:83:0x01e8, B:85:0x01ef, B:87:0x01f7), top: B:162:0x00ec }] */
    /* JADX WARN: Code duplicated, block: B:41:0x00ff A[Catch: all -> 0x0168, DynamiteModule$LoadingException -> 0x016d, RemoteException -> 0x0172, TryCatch #11 {RemoteException -> 0x0172, DynamiteModule$LoadingException -> 0x016d, all -> 0x0168, blocks: (B:33:0x00ec, B:39:0x00f8, B:41:0x00ff, B:42:0x012e, B:46:0x0134, B:48:0x013c, B:50:0x0140, B:51:0x014e, B:58:0x0159, B:66:0x0185, B:68:0x018d, B:69:0x0194, B:70:0x019c, B:65:0x0177, B:73:0x019f, B:74:0x01a0, B:75:0x01a8, B:76:0x01a9, B:77:0x01b1, B:80:0x01b4, B:81:0x01b5, B:83:0x01e8, B:85:0x01ef, B:87:0x01f7), top: B:162:0x00ec }] */
    /* JADX WARN: Code duplicated, block: B:46:0x0134 A[Catch: all -> 0x0168, DynamiteModule$LoadingException -> 0x016d, RemoteException -> 0x0172, TRY_ENTER, TryCatch #11 {RemoteException -> 0x0172, DynamiteModule$LoadingException -> 0x016d, all -> 0x0168, blocks: (B:33:0x00ec, B:39:0x00f8, B:41:0x00ff, B:42:0x012e, B:46:0x0134, B:48:0x013c, B:50:0x0140, B:51:0x014e, B:58:0x0159, B:66:0x0185, B:68:0x018d, B:69:0x0194, B:70:0x019c, B:65:0x0177, B:73:0x019f, B:74:0x01a0, B:75:0x01a8, B:76:0x01a9, B:77:0x01b1, B:80:0x01b4, B:81:0x01b5, B:83:0x01e8, B:85:0x01ef, B:87:0x01f7), top: B:162:0x00ec }] */
    /* JADX WARN: Code duplicated, block: B:76:0x01a9 A[Catch: all -> 0x0168, DynamiteModule$LoadingException -> 0x016d, RemoteException -> 0x0172, TryCatch #11 {RemoteException -> 0x0172, DynamiteModule$LoadingException -> 0x016d, all -> 0x0168, blocks: (B:33:0x00ec, B:39:0x00f8, B:41:0x00ff, B:42:0x012e, B:46:0x0134, B:48:0x013c, B:50:0x0140, B:51:0x014e, B:58:0x0159, B:66:0x0185, B:68:0x018d, B:69:0x0194, B:70:0x019c, B:65:0x0177, B:73:0x019f, B:74:0x01a0, B:75:0x01a8, B:76:0x01a9, B:77:0x01b1, B:80:0x01b4, B:81:0x01b5, B:83:0x01e8, B:85:0x01ef, B:87:0x01f7), top: B:162:0x00ec }] */
    /* JADX WARN: Code duplicated, block: B:81:0x01b5 A[Catch: all -> 0x0168, DynamiteModule$LoadingException -> 0x016d, RemoteException -> 0x0172, TryCatch #11 {RemoteException -> 0x0172, DynamiteModule$LoadingException -> 0x016d, all -> 0x0168, blocks: (B:33:0x00ec, B:39:0x00f8, B:41:0x00ff, B:42:0x012e, B:46:0x0134, B:48:0x013c, B:50:0x0140, B:51:0x014e, B:58:0x0159, B:66:0x0185, B:68:0x018d, B:69:0x0194, B:70:0x019c, B:65:0x0177, B:73:0x019f, B:74:0x01a0, B:75:0x01a8, B:76:0x01a9, B:77:0x01b1, B:80:0x01b4, B:81:0x01b5, B:83:0x01e8, B:85:0x01ef, B:87:0x01f7), top: B:162:0x00ec }] */
    /* JADX WARN: Code duplicated, block: B:83:0x01e8 A[Catch: all -> 0x0168, DynamiteModule$LoadingException -> 0x016d, RemoteException -> 0x0172, TryCatch #11 {RemoteException -> 0x0172, DynamiteModule$LoadingException -> 0x016d, all -> 0x0168, blocks: (B:33:0x00ec, B:39:0x00f8, B:41:0x00ff, B:42:0x012e, B:46:0x0134, B:48:0x013c, B:50:0x0140, B:51:0x014e, B:58:0x0159, B:66:0x0185, B:68:0x018d, B:69:0x0194, B:70:0x019c, B:65:0x0177, B:73:0x019f, B:74:0x01a0, B:75:0x01a8, B:76:0x01a9, B:77:0x01b1, B:80:0x01b4, B:81:0x01b5, B:83:0x01e8, B:85:0x01ef, B:87:0x01f7), top: B:162:0x00ec }] */
    /* JADX WARN: Code duplicated, block: B:85:0x01ef A[Catch: all -> 0x0168, DynamiteModule$LoadingException -> 0x016d, RemoteException -> 0x0172, TryCatch #11 {RemoteException -> 0x0172, DynamiteModule$LoadingException -> 0x016d, all -> 0x0168, blocks: (B:33:0x00ec, B:39:0x00f8, B:41:0x00ff, B:42:0x012e, B:46:0x0134, B:48:0x013c, B:50:0x0140, B:51:0x014e, B:58:0x0159, B:66:0x0185, B:68:0x018d, B:69:0x0194, B:70:0x019c, B:65:0x0177, B:73:0x019f, B:74:0x01a0, B:75:0x01a8, B:76:0x01a9, B:77:0x01b1, B:80:0x01b4, B:81:0x01b5, B:83:0x01e8, B:85:0x01ef, B:87:0x01f7), top: B:162:0x00ec }] */
    /* JADX WARN: Code duplicated, block: B:87:0x01f7 A[Catch: all -> 0x0168, DynamiteModule$LoadingException -> 0x016d, RemoteException -> 0x0172, TRY_LEAVE, TryCatch #11 {RemoteException -> 0x0172, DynamiteModule$LoadingException -> 0x016d, all -> 0x0168, blocks: (B:33:0x00ec, B:39:0x00f8, B:41:0x00ff, B:42:0x012e, B:46:0x0134, B:48:0x013c, B:50:0x0140, B:51:0x014e, B:58:0x0159, B:66:0x0185, B:68:0x018d, B:69:0x0194, B:70:0x019c, B:65:0x0177, B:73:0x019f, B:74:0x01a0, B:75:0x01a8, B:76:0x01a9, B:77:0x01b1, B:80:0x01b4, B:81:0x01b5, B:83:0x01e8, B:85:0x01ef, B:87:0x01f7), top: B:162:0x00ec }] */
    /* JADX WARN: Code duplicated, block: B:96:0x0212 A[Catch: all -> 0x020a, DynamiteModule$LoadingException -> 0x020c, RemoteException -> 0x020f, TryCatch #10 {RemoteException -> 0x020f, DynamiteModule$LoadingException -> 0x020c, all -> 0x020a, blocks: (B:89:0x01fb, B:102:0x0234, B:104:0x023a, B:105:0x0243, B:106:0x024b, B:96:0x0212, B:97:0x021c, B:100:0x0221, B:101:0x022b, B:107:0x024c, B:108:0x0256, B:109:0x0257, B:110:0x0261, B:118:0x0273), top: B:162:0x00ec }] */
    /* JADX WARN: Code duplicated, block: B:98:0x021d  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r29v0, types: [q43] */
    /* JADX WARN: Type inference failed for: r6v2 */
    /* JADX WARN: Type inference failed for: r6v22 */
    /* JADX WARN: Type inference failed for: r6v23 */
    /* JADX WARN: Type inference failed for: r6v3, types: [android.content.Context] */
    /* JADX WARN: Type inference failed for: r6v4, types: [android.content.Context] */
    /* JADX WARN: Type inference failed for: r6v5 */
    public static r43 c(Context context, q43 q43Var, String str) throws DynamiteModule$LoadingException {
        ?? r6;
        int i2;
        r43 r43Var;
        Cursor cursor;
        int i3;
        ?? r7;
        Boolean bool;
        ahc ahcVarH;
        int iZzi;
        lp4 lp4VarF;
        Object objG;
        fgc fgcVar;
        khc khcVar;
        fgc fgcVar2;
        boolean z;
        Cursor cursor2;
        Context applicationContext = context.getApplicationContext();
        if (applicationContext == null) {
            throw new DynamiteModule$LoadingException("null application Context", null);
        }
        ThreadLocal threadLocal = j;
        fgc fgcVar3 = (fgc) threadLocal.get();
        fgc fgcVar4 = new fgc();
        threadLocal.set(fgcVar4);
        qcc qccVar = k;
        Long l2 = (Long) qccVar.get();
        long jLongValue = l2.longValue();
        try {
            qccVar.set(Long.valueOf(SystemClock.uptimeMillis()));
            p43 p43VarD = q43Var.d(context, str, l);
            int i4 = p43VarD.a;
            int i5 = p43VarD.b;
            StringBuilder sb = new StringBuilder(str.length() + 26 + String.valueOf(i4).length() + 19 + str.length() + 1 + String.valueOf(i5).length());
            sb.append("Considering local module ");
            sb.append(str);
            sb.append(":");
            sb.append(i4);
            sb.append(" and remote module ");
            sb.append(str);
            sb.append(":");
            sb.append(i5);
            Log.i("DynamiteModule", sb.toString());
            int i6 = p43VarD.c;
            if (i6 != 0) {
                if (i6 != -1) {
                    if (i6 == 1 || p43VarD.b != 0) {
                        if (i6 == -1) {
                            Log.i("DynamiteModule", "Selected local version of ".concat(str));
                            r43 r43Var2 = new r43(applicationContext);
                            if (jLongValue == 0) {
                                qccVar.remove();
                            } else {
                                qccVar.set(l2);
                            }
                            cursor2 = fgcVar4.a;
                            if (cursor2 != null) {
                                cursor2.close();
                            }
                            threadLocal.set(fgcVar3);
                            return r43Var2;
                        }
                        if (i6 == 1) {
                            StringBuilder sb2 = new StringBuilder(String.valueOf(i6).length() + 36);
                            sb2.append("VersionPolicy returned invalid code:");
                            sb2.append(i6);
                            throw new DynamiteModule$LoadingException(sb2.toString(), null);
                        }
                        try {
                            try {
                                i3 = p43VarD.b;
                                try {
                                    try {
                                        try {
                                            synchronized (r43.class) {
                                                try {
                                                    if (e(context)) {
                                                        throw new DynamiteModule$LoadingException("Remote loading disabled", null);
                                                    }
                                                    bool = e;
                                                    if (bool != null) {
                                                        throw new DynamiteModule$LoadingException("Failed to determine which loading route to use.", null);
                                                    }
                                                    if (bool.booleanValue()) {
                                                        StringBuilder sb3 = new StringBuilder(str.length() + 40 + String.valueOf(i3).length());
                                                        sb3.append("Selected remote version of ");
                                                        sb3.append(str);
                                                        sb3.append(", version >= ");
                                                        sb3.append(i3);
                                                        Log.i("DynamiteModule", sb3.toString());
                                                        synchronized (r43.class) {
                                                            khcVar = n;
                                                        }
                                                        if (khcVar != null) {
                                                            throw new DynamiteModule$LoadingException("DynamiteLoaderV2 was not cached.", null);
                                                        }
                                                        fgcVar2 = (fgc) threadLocal.get();
                                                        if (fgcVar2 != null || fgcVar2.a == null) {
                                                            throw new DynamiteModule$LoadingException("No result cursor", null);
                                                        }
                                                        Context applicationContext2 = context.getApplicationContext();
                                                        Cursor cursor3 = fgcVar2.a;
                                                        new vb7(null);
                                                        synchronized (r43.class) {
                                                            z = f4012h >= 2;
                                                        }
                                                        Context context2 = (Context) vb7.G(z ? khcVar.G(new vb7(applicationContext2), str, i3, new vb7(cursor3)) : khcVar.F(new vb7(applicationContext2), str, i3, new vb7(cursor3)));
                                                        if (context2 == null) {
                                                            throw new DynamiteModule$LoadingException("Failed to get module context", null);
                                                        }
                                                        r43Var = new r43(context2);
                                                    } else {
                                                        StringBuilder sb4 = new StringBuilder(str.length() + 40 + String.valueOf(i3).length());
                                                        sb4.append("Selected remote version of ");
                                                        sb4.append(str);
                                                        sb4.append(", version >= ");
                                                        sb4.append(i3);
                                                        Log.i("DynamiteModule", sb4.toString());
                                                        ahcVarH = h(context);
                                                        if (ahcVarH != null) {
                                                            throw new DynamiteModule$LoadingException("Failed to create IDynamiteLoader.", null);
                                                        }
                                                        iZzi = ahcVarH.zzi();
                                                        if (iZzi >= 3) {
                                                            fgcVar = (fgc) threadLocal.get();
                                                            if (fgcVar != null) {
                                                                throw new DynamiteModule$LoadingException("No cached result cursor holder", null);
                                                            }
                                                            lp4VarF = ahcVarH.K(new vb7(context), str, i3, new vb7(fgcVar.a));
                                                        } else if (iZzi == 2) {
                                                            lp4VarF = ahcVarH.H(new vb7(context), str, i3);
                                                        } else {
                                                            lp4VarF = ahcVarH.F(new vb7(context), str, i3);
                                                        }
                                                        objG = vb7.G(lp4VarF);
                                                        if (objG != null) {
                                                            throw new DynamiteModule$LoadingException("Failed to load remote module.", null);
                                                        }
                                                        r43Var = new r43((Context) objG);
                                                    }
                                                    if (jLongValue == 0) {
                                                        k.remove();
                                                    } else {
                                                        k.set(l2);
                                                    }
                                                    cursor = fgcVar4.a;
                                                    if (cursor != null) {
                                                        cursor.close();
                                                    }
                                                    j.set(fgcVar3);
                                                    return r43Var;
                                                } catch (Throwable th) {
                                                    th = th;
                                                    throw th;
                                                }
                                            }
                                        } catch (Throwable th2) {
                                            th = th2;
                                        }
                                    } catch (RemoteException e2) {
                                        e = e2;
                                        throw new DynamiteModule$LoadingException("Failed to load remote module.", e, null);
                                    } catch (DynamiteModule$LoadingException e3) {
                                        throw e3;
                                    } catch (Throwable th3) {
                                        th = th3;
                                        r7 = context;
                                        CrashUtils.addDynamiteErrorToDropBox(r7, th);
                                        throw new DynamiteModule$LoadingException("Failed to load remote module.", th, null);
                                    }
                                } catch (RemoteException e4) {
                                    e = e4;
                                    throw new DynamiteModule$LoadingException("Failed to load remote module.", e, null);
                                } catch (DynamiteModule$LoadingException e5) {
                                    throw e5;
                                } catch (Throwable th4) {
                                    th = th4;
                                    r7 = i5;
                                    CrashUtils.addDynamiteErrorToDropBox(r7, th);
                                    throw new DynamiteModule$LoadingException("Failed to load remote module.", th, null);
                                }
                            } catch (DynamiteModule$LoadingException e6) {
                                e = e6;
                                r6 = i5;
                                new StringBuilder(String.valueOf(e.getMessage()).length() + 30);
                                i2 = p43VarD.a;
                                if (i2 != 0 || q43Var.d(r6, str, new a0b(i2, 10)).c != -1) {
                                    throw new DynamiteModule$LoadingException("Remote load failed. No local fallback found.", e, null);
                                }
                                Log.i("DynamiteModule", "Selected local version of ".concat(str));
                                r43Var = new r43(applicationContext);
                            }
                        } catch (DynamiteModule$LoadingException e7) {
                            e = e7;
                            r6 = context;
                            new StringBuilder(String.valueOf(e.getMessage()).length() + 30);
                            i2 = p43VarD.a;
                            if (i2 != 0) {
                            }
                            throw new DynamiteModule$LoadingException("Remote load failed. No local fallback found.", e, null);
                        }
                    }
                } else if (p43VarD.a != 0) {
                    i6 = -1;
                    if (i6 == 1) {
                    }
                    if (i6 == -1) {
                        Log.i("DynamiteModule", "Selected local version of ".concat(str));
                        r43 r43Var3 = new r43(applicationContext);
                        if (jLongValue == 0) {
                            qccVar.remove();
                        } else {
                            qccVar.set(l2);
                        }
                        cursor2 = fgcVar4.a;
                        if (cursor2 != null) {
                            cursor2.close();
                        }
                        threadLocal.set(fgcVar3);
                        return r43Var3;
                    }
                    if (i6 == 1) {
                        StringBuilder sb5 = new StringBuilder(String.valueOf(i6).length() + 36);
                        sb5.append("VersionPolicy returned invalid code:");
                        sb5.append(i6);
                        throw new DynamiteModule$LoadingException(sb5.toString(), null);
                    }
                    i3 = p43VarD.b;
                    synchronized (r43.class) {
                        if (e(context)) {
                            throw new DynamiteModule$LoadingException("Remote loading disabled", null);
                        }
                        bool = e;
                        if (bool != null) {
                            throw new DynamiteModule$LoadingException("Failed to determine which loading route to use.", null);
                        }
                        if (bool.booleanValue()) {
                            StringBuilder sb6 = new StringBuilder(str.length() + 40 + String.valueOf(i3).length());
                            sb6.append("Selected remote version of ");
                            sb6.append(str);
                            sb6.append(", version >= ");
                            sb6.append(i3);
                            Log.i("DynamiteModule", sb6.toString());
                            synchronized (r43.class) {
                                khcVar = n;
                                if (khcVar != null) {
                                    throw new DynamiteModule$LoadingException("DynamiteLoaderV2 was not cached.", null);
                                }
                                fgcVar2 = (fgc) threadLocal.get();
                                if (fgcVar2 != null) {
                                }
                                throw new DynamiteModule$LoadingException("No result cursor", null);
                            }
                        }
                        StringBuilder sb7 = new StringBuilder(str.length() + 40 + String.valueOf(i3).length());
                        sb7.append("Selected remote version of ");
                        sb7.append(str);
                        sb7.append(", version >= ");
                        sb7.append(i3);
                        Log.i("DynamiteModule", sb7.toString());
                        ahcVarH = h(context);
                        if (ahcVarH != null) {
                            throw new DynamiteModule$LoadingException("Failed to create IDynamiteLoader.", null);
                        }
                        iZzi = ahcVarH.zzi();
                        if (iZzi >= 3) {
                            fgcVar = (fgc) threadLocal.get();
                            if (fgcVar != null) {
                                throw new DynamiteModule$LoadingException("No cached result cursor holder", null);
                            }
                            lp4VarF = ahcVarH.K(new vb7(context), str, i3, new vb7(fgcVar.a));
                        } else if (iZzi == 2) {
                            lp4VarF = ahcVarH.H(new vb7(context), str, i3);
                        } else {
                            lp4VarF = ahcVarH.F(new vb7(context), str, i3);
                        }
                        objG = vb7.G(lp4VarF);
                        if (objG != null) {
                            throw new DynamiteModule$LoadingException("Failed to load remote module.", null);
                        }
                        r43Var = new r43((Context) objG);
                        if (jLongValue == 0) {
                            k.remove();
                        } else {
                            k.set(l2);
                        }
                        cursor = fgcVar4.a;
                        if (cursor != null) {
                            cursor.close();
                        }
                        j.set(fgcVar3);
                        return r43Var;
                    }
                }
            }
            int i7 = p43VarD.a;
            int i8 = p43VarD.b;
            StringBuilder sb8 = new StringBuilder(str.length() + 46 + String.valueOf(i7).length() + 23 + String.valueOf(i8).length() + 1);
            sb8.append("No acceptable module ");
            sb8.append(str);
            sb8.append(" found. Local version is ");
            sb8.append(i7);
            sb8.append(" and remote version is ");
            sb8.append(i8);
            sb8.append(".");
            throw new DynamiteModule$LoadingException(sb8.toString(), null);
        } catch (Throwable th5) {
            if (jLongValue == 0) {
                k.remove();
            } else {
                k.set(l2);
            }
            Cursor cursor4 = fgcVar4.a;
            if (cursor4 != null) {
                cursor4.close();
            }
            j.set(fgcVar3);
            throw th5;
        }
    }

    /* JADX WARN: Code duplicated, block: B:101:0x0161  */
    /* JADX WARN: Code duplicated, block: B:112:0x0175 A[Catch: all -> 0x00e1, TRY_LEAVE, TryCatch #0 {all -> 0x00e1, blocks: (B:3:0x0002, B:63:0x00d6, B:65:0x00dc, B:73:0x00fb, B:103:0x0164, B:112:0x0175, B:128:0x01b3, B:129:0x01b6, B:123:0x01aa, B:71:0x00e7, B:131:0x01b8, B:4:0x0003, B:7:0x000a, B:8:0x0026, B:61:0x00d3, B:21:0x004a, B:44:0x00a1, B:47:0x00a4, B:54:0x00bc, B:62:0x00d5, B:60:0x00c2), top: B:135:0x0002, inners: #6, #11 }] */
    /* JADX WARN: Code duplicated, block: B:50:0x00b0 A[Catch: all -> 0x0037, TryCatch #10 {all -> 0x0037, blocks: (B:9:0x0027, B:11:0x0033, B:51:0x00b9, B:16:0x003c, B:18:0x0043, B:20:0x0049, B:25:0x0050, B:27:0x0054, B:30:0x005d, B:32:0x0065, B:35:0x006c, B:42:0x0098, B:43:0x00a0, B:38:0x0073, B:40:0x0079, B:41:0x008a, B:46:0x00a3, B:49:0x00a6, B:50:0x00b0, B:17:0x003f), top: B:143:0x0027, inners: #12 }] */
    public static int d(Context context, String str, boolean z) {
        Throwable th;
        RemoteException remoteException;
        Cursor cursor;
        try {
            synchronized (r43.class) {
                Boolean bool = e;
                boolean z2 = true;
                Cursor cursor2 = null;
                int I = 0;
                if (bool == null) {
                    try {
                        Field declaredField = context.getApplicationContext().getClassLoader().loadClass(DynamiteModule$DynamiteLoaderClassLoader.class.getName()).getDeclaredField("sClassLoader");
                        synchronized (declaredField.getDeclaringClass()) {
                            try {
                                ClassLoader classLoader = (ClassLoader) declaredField.get(null);
                                if (classLoader == ClassLoader.getSystemClassLoader()) {
                                    bool = Boolean.FALSE;
                                } else if (classLoader != null) {
                                    try {
                                        g(classLoader);
                                    } catch (DynamiteModule$LoadingException unused) {
                                    }
                                    bool = Boolean.TRUE;
                                } else {
                                    if (!e(context)) {
                                        return 0;
                                    }
                                    if (g) {
                                        declaredField.set(null, ClassLoader.getSystemClassLoader());
                                        bool = Boolean.FALSE;
                                    } else {
                                        Boolean bool2 = Boolean.TRUE;
                                        if (bool2.equals(null)) {
                                            declaredField.set(null, ClassLoader.getSystemClassLoader());
                                            bool = Boolean.FALSE;
                                        } else {
                                            try {
                                                int iF = f(context, str, z, true);
                                                String str2 = f;
                                                if (str2 != null && !str2.isEmpty()) {
                                                    ClassLoader classLoaderJ = abc.J();
                                                    if (classLoaderJ == null) {
                                                        if (Build.VERSION.SDK_INT >= 29) {
                                                            g43.c();
                                                            String str3 = f;
                                                            Preconditions.checkNotNull(str3);
                                                            classLoaderJ = g43.a(ClassLoader.getSystemClassLoader(), str3);
                                                        } else {
                                                            String str4 = f;
                                                            Preconditions.checkNotNull(str4);
                                                            classLoaderJ = new kcc(ClassLoader.getSystemClassLoader(), str4);
                                                        }
                                                    }
                                                    g(classLoaderJ);
                                                    declaredField.set(null, classLoaderJ);
                                                    e = bool2;
                                                    return iF;
                                                }
                                                return iF;
                                            } catch (DynamiteModule$LoadingException unused2) {
                                                declaredField.set(null, ClassLoader.getSystemClassLoader());
                                                bool = Boolean.FALSE;
                                            }
                                        }
                                    }
                                }
                                e = bool;
                            } catch (Throwable th2) {
                                throw th2;
                            }
                        }
                    } catch (ClassNotFoundException | IllegalAccessException | NoSuchFieldException e2) {
                        new StringBuilder(e2.toString().length() + 30);
                        bool = Boolean.FALSE;
                    }
                }
                if (bool.booleanValue()) {
                    try {
                        return f(context, str, z, false);
                    } catch (DynamiteModule$LoadingException e3) {
                        new StringBuilder(String.valueOf(e3.getMessage()).length() + 42);
                        return 0;
                    }
                }
                ahc ahcVarH = h(context);
                if (ahcVarH != null) {
                    try {
                        try {
                            int iZzi = ahcVarH.zzi();
                            if (iZzi >= 3) {
                                ThreadLocal threadLocal = j;
                                fgc fgcVar = (fgc) threadLocal.get();
                                if (fgcVar == null || (cursor = fgcVar.a) == null) {
                                    Cursor cursor3 = (Cursor) vb7.G(ahcVarH.J(new vb7(context), str, z, ((Long) k.get()).longValue()));
                                    if (cursor3 != null) {
                                        try {
                                            if (cursor3.moveToFirst()) {
                                                int i2 = cursor3.getInt(0);
                                                if (i2 > 0) {
                                                    fgc fgcVar2 = (fgc) threadLocal.get();
                                                    if (fgcVar2 == null || fgcVar2.a != null) {
                                                        z2 = false;
                                                    } else {
                                                        fgcVar2.a = cursor3;
                                                    }
                                                    cursor2 = z2 ? null : cursor3;
                                                }
                                                if (cursor2 != null) {
                                                    cursor2.close();
                                                }
                                                I = i2;
                                            } else if (cursor3 != null) {
                                                cursor3.close();
                                            }
                                        } catch (RemoteException e4) {
                                            remoteException = e4;
                                            cursor2 = cursor3;
                                            new StringBuilder(String.valueOf(remoteException.getMessage()).length() + 42);
                                            if (cursor2 != null) {
                                                cursor2.close();
                                            }
                                        } catch (Throwable th3) {
                                            th = th3;
                                            cursor2 = cursor3;
                                            if (cursor2 == null) {
                                                throw th;
                                            }
                                            cursor2.close();
                                            throw th;
                                        }
                                    } else if (cursor3 != null) {
                                        cursor3.close();
                                    }
                                } else {
                                    I = cursor.getInt(0);
                                }
                            } else {
                                I = iZzi == 2 ? ahcVarH.I(new vb7(context), str, z) : ahcVarH.G(new vb7(context), str, z);
                            }
                        } catch (RemoteException e5) {
                            remoteException = e5;
                        }
                    } catch (Throwable th4) {
                        th = th4;
                    }
                }
                return I;
            }
        } catch (Throwable th5) {
            CrashUtils.addDynamiteErrorToDropBox(context, th5);
            throw th5;
        }
    }

    public static boolean e(Context context) {
        ApplicationInfo applicationInfo;
        Boolean bool = Boolean.TRUE;
        if (bool.equals(null) || bool.equals(f4013i)) {
            return true;
        }
        boolean z = false;
        if (f4013i == null) {
            ProviderInfo providerInfoResolveContentProvider = context.getPackageManager().resolveContentProvider("com.google.android.gms.chimera", true != PlatformVersion.isAtLeastQ() ? 0 : 268435456);
            if (GoogleApiAvailabilityLight.getInstance().isGooglePlayServicesAvailable(context, 10000000) == 0 && providerInfoResolveContentProvider != null && "com.google.android.gms".equals(providerInfoResolveContentProvider.packageName)) {
                z = true;
            }
            f4013i = Boolean.valueOf(z);
            if (z && (applicationInfo = providerInfoResolveContentProvider.applicationInfo) != null && (applicationInfo.flags & 129) == 0) {
                Log.i("DynamiteModule", "Non-system-image GmsCore APK, forcing V1");
                g = true;
            }
        }
        if (!z) {
            Log.e("DynamiteModule", "Invalid GmsCore APK, remote loading disabled.");
        }
        return z;
    }

    /* JADX WARN: Code duplicated, block: B:108:0x016c A[Catch: all -> 0x0155, TryCatch #3 {all -> 0x0155, blocks: (B:59:0x00ef, B:61:0x00f5, B:64:0x00fd, B:79:0x012c, B:81:0x0136, B:83:0x013a, B:92:0x0147, B:96:0x014d, B:97:0x0154, B:103:0x015f, B:104:0x0166, B:106:0x0168, B:108:0x016c, B:109:0x018e, B:110:0x018f), top: B:120:0x0003 }] */
    /* JADX WARN: Code duplicated, block: B:110:0x018f A[Catch: all -> 0x0155, TRY_LEAVE, TryCatch #3 {all -> 0x0155, blocks: (B:59:0x00ef, B:61:0x00f5, B:64:0x00fd, B:79:0x012c, B:81:0x0136, B:83:0x013a, B:92:0x0147, B:96:0x014d, B:97:0x0154, B:103:0x015f, B:104:0x0166, B:106:0x0168, B:108:0x016c, B:109:0x018e, B:110:0x018f), top: B:120:0x0003 }] */
    /* JADX WARN: Code duplicated, block: B:112:0x0192  */
    /* JADX WARN: Code duplicated, block: B:133:? A[SYNTHETIC] */
    /* JADX WARN: Not initialized variable reg: 8, insn: 0x0157: MOVE (r2 I:??[OBJECT, ARRAY]) = (r8 I:??[OBJECT, ARRAY]) (LINE:344), block:B:99:0x0156 */
    public static int f(Context context, String str, boolean z, boolean z2) throws Throwable {
        Throwable th;
        Exception exc;
        Cursor cursor;
        MatrixCursor matrixCursor;
        boolean z3;
        Cursor cursor2 = null;
        try {
            try {
                boolean z4 = true;
                Uri uriBuild = new Uri.Builder().scheme("content").authority("com.google.android.gms.chimera").path(true != z ? "api" : "api_force_staging").appendPath(str).appendQueryParameter("requestStartUptime", String.valueOf(((Long) k.get()).longValue())).build();
                ContentProviderClient contentProviderClientAcquireUnstableContentProviderClient = context.getContentResolver().acquireUnstableContentProviderClient(uriBuild);
                boolean z5 = false;
                if (contentProviderClientAcquireUnstableContentProviderClient == null) {
                    matrixCursor = null;
                } else {
                    try {
                        Cursor cursorQuery = contentProviderClientAcquireUnstableContentProviderClient.query(uriBuild, null, null, null, null);
                        if (cursorQuery == null) {
                            contentProviderClientAcquireUnstableContentProviderClient.release();
                            matrixCursor = null;
                        } else {
                            try {
                                int count = cursorQuery.getCount();
                                int columnCount = cursorQuery.getColumnCount();
                                matrixCursor = new MatrixCursor(cursorQuery.getColumnNames(), count);
                                for (int i2 = 0; i2 < count; i2++) {
                                    if (!cursorQuery.moveToPosition(i2)) {
                                        throw new RemoteException("Cursor read incomplete (ContentProvider dead?)");
                                    }
                                    Object[] objArr = new Object[columnCount];
                                    for (int i3 = 0; i3 < columnCount; i3++) {
                                        int type = cursorQuery.getType(i3);
                                        if (type == 0) {
                                            objArr[i3] = null;
                                        } else if (type == 1) {
                                            objArr[i3] = Long.valueOf(cursorQuery.getLong(i3));
                                        } else if (type == 2) {
                                            objArr[i3] = Double.valueOf(cursorQuery.getDouble(i3));
                                        } else if (type == 3) {
                                            objArr[i3] = cursorQuery.getString(i3);
                                        } else {
                                            if (type != 4) {
                                                throw new RemoteException("Unknown column type");
                                            }
                                            objArr[i3] = cursorQuery.getBlob(i3);
                                        }
                                    }
                                    matrixCursor.addRow(objArr);
                                }
                                cursorQuery.close();
                                contentProviderClientAcquireUnstableContentProviderClient.release();
                            } catch (Throwable th2) {
                                try {
                                    cursorQuery.close();
                                    throw th2;
                                } catch (Throwable th3) {
                                    th2.addSuppressed(th3);
                                    throw th2;
                                }
                            }
                        }
                    } catch (RemoteException unused) {
                    } catch (Throwable th4) {
                        contentProviderClientAcquireUnstableContentProviderClient.release();
                        throw th4;
                    }
                }
                if (matrixCursor != null) {
                    try {
                        if (matrixCursor.moveToFirst()) {
                            int i4 = matrixCursor.getInt(0);
                            if (i4 > 0) {
                                synchronized (r43.class) {
                                    try {
                                        f = matrixCursor.getString(2);
                                        int columnIndex = matrixCursor.getColumnIndex("loaderVersion");
                                        if (columnIndex >= 0) {
                                            f4012h = matrixCursor.getInt(columnIndex);
                                        }
                                        int columnIndex2 = matrixCursor.getColumnIndex("disableStandaloneDynamiteLoader2");
                                        if (columnIndex2 >= 0) {
                                            z3 = matrixCursor.getInt(columnIndex2) != 0;
                                            g = z3;
                                        } else {
                                            z3 = false;
                                        }
                                    } catch (Throwable th5) {
                                        throw th5;
                                    }
                                }
                                fgc fgcVar = (fgc) j.get();
                                if (fgcVar == null || fgcVar.a != null) {
                                    z4 = false;
                                } else {
                                    fgcVar.a = matrixCursor;
                                }
                                z5 = z3;
                                if (z4) {
                                    matrixCursor = null;
                                }
                            }
                            if (z2 && z5) {
                                throw new DynamiteModule$LoadingException("forcing fallback to container DynamiteLoader impl", null);
                            }
                            if (matrixCursor != null) {
                                matrixCursor.close();
                            }
                            return i4;
                        }
                    } catch (Exception e2) {
                        exc = e2;
                        if (!(exc instanceof DynamiteModule$LoadingException)) {
                            throw exc;
                        }
                        String message = exc.getMessage();
                        StringBuilder sb = new StringBuilder(String.valueOf(message).length() + 25);
                        sb.append("V2 version check failed: ");
                        sb.append(message);
                        throw new DynamiteModule$LoadingException(sb.toString(), exc, null);
                    }
                }
                throw new DynamiteModule$LoadingException("Failed to connect to dynamite module ContentResolver.", null);
            } catch (Throwable th6) {
                th = th6;
                cursor2 = cursor;
                if (cursor2 != null) {
                    throw th;
                }
                cursor2.close();
                throw th;
            }
        } catch (Exception e3) {
            exc = e3;
            if (!(exc instanceof DynamiteModule$LoadingException)) {
                throw exc;
            }
            String message2 = exc.getMessage();
            StringBuilder sb2 = new StringBuilder(String.valueOf(message2).length() + 25);
            sb2.append("V2 version check failed: ");
            sb2.append(message2);
            throw new DynamiteModule$LoadingException(sb2.toString(), exc, null);
        } catch (Throwable th7) {
            th = th7;
            if (cursor2 != null) {
                throw th;
            }
            cursor2.close();
            throw th;
        }
    }

    public static void g(ClassLoader classLoader) throws DynamiteModule$LoadingException {
        khc khcVar;
        try {
            IBinder iBinder = (IBinder) classLoader.loadClass("com.google.android.gms.dynamiteloader.DynamiteLoaderV2").getConstructor(null).newInstance(null);
            if (iBinder == null) {
                khcVar = null;
            } else {
                IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.dynamite.IDynamiteLoaderV2");
                khcVar = iInterfaceQueryLocalInterface instanceof khc ? (khc) iInterfaceQueryLocalInterface : new khc(iBinder, "com.google.android.gms.dynamite.IDynamiteLoaderV2");
            }
            n = khcVar;
        } catch (ClassNotFoundException e2) {
            e = e2;
            throw new DynamiteModule$LoadingException("Failed to instantiate dynamite loader", e, null);
        } catch (IllegalAccessException e3) {
            e = e3;
            throw new DynamiteModule$LoadingException("Failed to instantiate dynamite loader", e, null);
        } catch (InstantiationException e4) {
            e = e4;
            throw new DynamiteModule$LoadingException("Failed to instantiate dynamite loader", e, null);
        } catch (NoSuchMethodException e5) {
            e = e5;
            throw new DynamiteModule$LoadingException("Failed to instantiate dynamite loader", e, null);
        } catch (InvocationTargetException e6) {
            e = e6;
            throw new DynamiteModule$LoadingException("Failed to instantiate dynamite loader", e, null);
        }
    }

    public static ahc h(Context context) {
        ahc ahcVar;
        synchronized (r43.class) {
            ahc ahcVar2 = m;
            if (ahcVar2 != null) {
                return ahcVar2;
            }
            try {
                IBinder iBinder = (IBinder) context.createPackageContext("com.google.android.gms", 3).getClassLoader().loadClass("com.google.android.gms.chimera.container.DynamiteLoaderImpl").newInstance();
                if (iBinder == null) {
                    ahcVar = null;
                } else {
                    IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.dynamite.IDynamiteLoader");
                    ahcVar = iInterfaceQueryLocalInterface instanceof ahc ? (ahc) iInterfaceQueryLocalInterface : new ahc(iBinder);
                }
                if (ahcVar != null) {
                    m = ahcVar;
                    return ahcVar;
                }
            } catch (Exception e2) {
                String message = e2.getMessage();
                StringBuilder sb = new StringBuilder(String.valueOf(message).length() + 45);
                sb.append("Failed to load IDynamiteLoader from GmsCore: ");
                sb.append(message);
                Log.e("DynamiteModule", sb.toString());
            }
            return null;
        }
    }

    public final IBinder b(String str) throws DynamiteModule$LoadingException {
        try {
            return (IBinder) this.a.getClassLoader().loadClass(str).newInstance();
        } catch (ClassNotFoundException | IllegalAccessException | InstantiationException e2) {
            throw new DynamiteModule$LoadingException("Failed to instantiate module class: ".concat(String.valueOf(str)), e2, null);
        }
    }
}
