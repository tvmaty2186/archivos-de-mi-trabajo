package com.google.ads.interactivemedia.v3.internal;

import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import defpackage.js1;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.Arrays;
import java.util.HashSet;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class zznu {
    public static boolean zza(int i2) {
        int i3 = i2 - 1;
        return i3 == 2 || i3 == 4 || i3 == 5 || i3 == 6 || i3 == 7;
    }

    /* JADX WARN: Code duplicated, block: B:52:0x00bd  */
    /* JADX WARN: Code duplicated, block: B:54:0x00c7  */
    /* JADX WARN: Code duplicated, block: B:56:0x00ce  */
    /* JADX WARN: Code duplicated, block: B:60:0x00de  */
    /* JADX WARN: Code duplicated, block: B:77:0x0116 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:78:0x0118 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:79:0x011a A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:80:0x011c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:81:0x011e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:82:0x0120  */
    /* JADX WARN: Code duplicated, block: B:83:0x0123  */
    /* JADX WARN: Code duplicated, block: B:84:0x0126  */
    /* JADX WARN: Code duplicated, block: B:85:0x0129  */
    /* JADX WARN: Code duplicated, block: B:86:0x012c  */
    /* JADX WARN: Code duplicated, block: B:87:0x012f  */
    /* JADX WARN: Code duplicated, block: B:88:0x0132  */
    public static final int zzb(Context context, zznf zznfVar) {
        int i2;
        String str;
        String strZzd;
        File file = new File(new File(context.getApplicationInfo().dataDir), "lib");
        if (file.exists()) {
            File[] fileArrListFiles = file.listFiles(new zzsi(Pattern.compile(".*\\.so$", 2)));
            if (fileArrListFiles == null || fileArrListFiles.length == 0) {
                zznfVar.zze(5017, "No .so");
            } else {
                try {
                    FileInputStream fileInputStream = new FileInputStream(fileArrListFiles[0]);
                    try {
                        byte[] bArr = new byte[20];
                        if (fileInputStream.read(bArr) == 20) {
                            byte[] bArr2 = {0, 0};
                            if (bArr[5] == 2) {
                                zzc(bArr, null, context, zznfVar);
                            } else {
                                bArr2[0] = bArr[19];
                                bArr2[1] = bArr[18];
                                short s = ByteBuffer.wrap(bArr2).getShort();
                                if (s == 3) {
                                    i2 = 5;
                                } else if (s == 40) {
                                    i2 = 3;
                                } else if (s == 62) {
                                    i2 = 7;
                                } else if (s == 183) {
                                    i2 = 6;
                                } else if (s != 243) {
                                    zzc(bArr, null, context, zznfVar);
                                    i2 = 1;
                                } else {
                                    i2 = 8;
                                }
                                fileInputStream.close();
                            }
                        }
                        fileInputStream.close();
                    } catch (Throwable th) {
                        try {
                            fileInputStream.close();
                        } catch (Throwable th2) {
                            th.addSuppressed(th2);
                        }
                        throw th;
                    }
                } catch (IOException e) {
                    zzc(null, e.toString(), context, zznfVar);
                }
                i2 = 1;
            }
            if (i2 == 1000) {
                strZzd = zzd(context, zznfVar);
                if (TextUtils.isEmpty(strZzd)) {
                    zzc(null, "Empty dev arch", context, zznfVar);
                } else if (!strZzd.equalsIgnoreCase("i686") || strZzd.equalsIgnoreCase("x86")) {
                    i2 = 5;
                } else if (strZzd.equalsIgnoreCase("x86_64")) {
                    i2 = 7;
                } else if (strZzd.equalsIgnoreCase("arm64-v8a")) {
                    i2 = 6;
                } else if (strZzd.equalsIgnoreCase("armeabi-v7a") || strZzd.equalsIgnoreCase("armv71")) {
                    i2 = 3;
                } else if (strZzd.equalsIgnoreCase("riscv64")) {
                    i2 = 8;
                } else {
                    zzc(null, strZzd, context, zznfVar);
                }
                i2 = 1;
            }
            if (i2 != 1) {
                str = "UNSUPPORTED";
            } else if (i2 != 3) {
                str = "ARM7";
            } else if (i2 != 5) {
                str = "X86";
            } else if (i2 != 6) {
                str = "ARM64";
            } else if (i2 != 7) {
                str = "X86_64";
            } else if (i2 != 8) {
                str = "null";
            } else {
                str = "RISCV64";
            }
            zznfVar.zze(5018, str);
            return i2;
        }
        zznfVar.zze(5017, "No lib/");
        i2 = 1000;
        if (i2 == 1000) {
            strZzd = zzd(context, zznfVar);
            if (TextUtils.isEmpty(strZzd)) {
                zzc(null, "Empty dev arch", context, zznfVar);
            } else if (strZzd.equalsIgnoreCase("i686")) {
                i2 = 5;
            } else {
                i2 = 5;
            }
            i2 = 1;
        }
        if (i2 != 1) {
            str = "UNSUPPORTED";
        } else if (i2 != 3) {
            str = "ARM7";
        } else if (i2 != 5) {
            str = "X86";
        } else if (i2 != 6) {
            str = "ARM64";
        } else if (i2 != 7) {
            str = "X86_64";
        } else if (i2 != 8) {
            str = "null";
        } else {
            str = "RISCV64";
        }
        zznfVar.zze(5018, str);
        return i2;
    }

    private static final void zzc(byte[] bArr, String str, Context context, zznf zznfVar) {
        StringBuilder sb = new StringBuilder("os.arch:");
        sb.append(zzpr.OS_ARCH.zza());
        sb.append(";");
        try {
            String[] strArr = (String[]) Build.class.getField("SUPPORTED_ABIS").get(null);
            if (strArr != null) {
                sb.append("supported_abis:");
                sb.append(Arrays.toString(strArr));
                sb.append(";");
            }
        } catch (IllegalAccessException | NoSuchFieldException unused) {
        }
        sb.append("CPU_ABI:");
        sb.append(Build.CPU_ABI);
        sb.append(";CPU_ABI2:");
        sb.append(Build.CPU_ABI2);
        sb.append(";");
        if (bArr != null) {
            sb.append("ELF:");
            sb.append(Arrays.toString(bArr));
            sb.append(";");
        }
        if (str != null) {
            js1.s(sb, "dbg:", str, ";");
        }
        zznfVar.zze(4007, sb.toString());
    }

    private static final String zzd(Context context, zznf zznfVar) {
        HashSet hashSet = new HashSet(Arrays.asList("i686", "armv71"));
        String strZza = zzpr.OS_ARCH.zza();
        if (!TextUtils.isEmpty(strZza) && hashSet.contains(strZza)) {
            return strZza;
        }
        try {
            String[] strArr = (String[]) Build.class.getField("SUPPORTED_ABIS").get(null);
            if (strArr != null && strArr.length > 0) {
                return strArr[0];
            }
        } catch (IllegalAccessException e) {
            zznfVar.zzc(2024, 0L, e);
        } catch (NoSuchFieldException e2) {
            zznfVar.zzc(2024, 0L, e2);
        }
        String str = Build.CPU_ABI;
        return str != null ? str : Build.CPU_ABI2;
    }
}
