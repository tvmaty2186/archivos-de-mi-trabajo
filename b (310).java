package com.newleaf.app.android.victor.performance;

import android.support.v4.media.session.PlaybackStateCompat;
import defpackage.bxb;
import defpackage.cd1;
import defpackage.l8c;
import defpackage.om3;
import defpackage.qn3;
import defpackage.um3;
import defpackage.vm3;
import io.bidmachine.protobuf.EventTypeExtended;
import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.zip.ZipEntry;
import java.util.zip.ZipOutputStream;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.io.FileWalkDirection;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$IntRef;
import kotlin.jvm.internal.Ref$LongRef;
import kotlin.text.Charsets;
import kotlin.text.d;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public abstract class b {
    public static void a(File file, File file2, File file3, File file4, String str) {
        boolean z;
        int i2;
        boolean z2;
        String path;
        Object obj = str;
        String str2 = "unsupported_api";
        JSONArray jSONArray = new JSONArray();
        JSONArray jSONArray2 = new JSONArray();
        Ref$LongRef ref$LongRef = new Ref$LongRef();
        ref$LongRef.element = 268435456L;
        Ref$IntRef ref$IntRef = new Ref$IntRef();
        try {
            ZipOutputStream zipOutputStream = new ZipOutputStream(new BufferedOutputStream(new FileOutputStream(file), 8192));
            if (file4 != null) {
                try {
                    b(ref$IntRef, ref$LongRef, jSONArray, file, zipOutputStream, file4, "anr/system-diagnostics.zip");
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        l8c.b(zipOutputStream, th);
                        throw th2;
                    }
                }
            }
            for (Pair pair : cd1.i(new Pair("logs", file2), new Pair("anr/legacy", file3))) {
                String str3 = (String) pair.component1();
                File file5 = (File) pair.component2();
                boolean z3 = true;
                if (file5.isDirectory()) {
                    om3 om3VarJ = um3.j(file5, FileWalkDirection.TOP_DOWN);
                    om3 om3Var = new om3(om3VarJ.a, om3VarJ.b, om3VarJ.c, om3VarJ.d, om3VarJ.e, 4);
                    ReelShortImLogArchive$create$1$1$1 reelShortImLogArchive$create$1$1$1 = ReelShortImLogArchive$create$1$1$1.INSTANCE;
                    reelShortImLogArchive$create$1$1$1.getClass();
                    int i3 = 0;
                    for (File file6 : kotlin.sequences.a.m(new qn3(om3Var, true, reelShortImLogArchive$create$1$1$1), EventTypeExtended.EVENT_TYPE_EXTENDED_TOKEN_GENERATED_VALUE)) {
                        int i4 = i3 + 1;
                        if (i4 <= 512) {
                            File fileO = vm3.o(file6, file5);
                            char c = File.separatorChar;
                            if (c != '/') {
                                String path2 = fileO.getPath();
                                path2.getClass();
                                path = path2.replace(c, '/');
                                path.getClass();
                            } else {
                                path = fileO.getPath();
                                path.getClass();
                            }
                            String canonicalPath = file6.getCanonicalPath();
                            canonicalPath.getClass();
                            Ref$IntRef ref$IntRef2 = ref$IntRef;
                            Ref$LongRef ref$LongRef2 = ref$LongRef;
                            if (d.y(canonicalPath, file5.getCanonicalPath() + File.separator, false)) {
                                ref$LongRef = ref$LongRef2;
                                z2 = true;
                                ref$IntRef = ref$IntRef2;
                                b(ref$IntRef, ref$LongRef, jSONArray, file, zipOutputStream, file6, str3 + "/" + path);
                            } else {
                                ref$IntRef = ref$IntRef2;
                                ref$LongRef = ref$LongRef2;
                                z2 = true;
                            }
                        } else {
                            z2 = z3;
                        }
                        i3 = i4;
                        z3 = z2;
                    }
                    z = false;
                    i2 = i3;
                } else {
                    z = false;
                    i2 = 0;
                }
                boolean z4 = z3;
                JSONObject jSONObjectPut = new JSONObject().put("directory", str3).put("exists", file5.isDirectory()).put("max_depth", 4);
                if (i2 > 512) {
                    z = z4;
                }
                jSONArray2.put(jSONObjectPut.put("scan_limit_reached", z));
            }
            JSONObject jSONObjectPut2 = new JSONObject().put("format", "reelshort_im_logs_v1").put("files", jSONArray).put("scans", jSONArray2);
            if (!Intrinsics.b(obj, "unsupported_api")) {
                str2 = (obj != null || file4 == null) ? "unavailable" : "available";
            }
            JSONObject jSONObjectPut3 = jSONObjectPut2.put("system_anr_export", str2);
            if (obj == null) {
                obj = JSONObject.NULL;
            }
            JSONObject jSONObjectPut4 = jSONObjectPut3.put("system_anr_export_error", obj).put("max_uncompressed_bytes", 268435456L).put("max_files", 256);
            zipOutputStream.putNextEntry(new ZipEntry("manifest.json"));
            String string = jSONObjectPut4.toString();
            string.getClass();
            byte[] bytes = string.getBytes(Charsets.UTF_8);
            bytes.getClass();
            zipOutputStream.write(bytes);
            zipOutputStream.closeEntry();
            Unit unit = Unit.a;
            zipOutputStream.close();
        } catch (Throwable th3) {
            file.delete();
            throw th3;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v0 */
    /* JADX WARN: Type inference failed for: r12v1, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r12v11 */
    /* JADX WARN: Type inference failed for: r12v5 */
    /* JADX WARN: Type inference failed for: r12v8 */
    public static final void b(Ref$IntRef ref$IntRef, Ref$LongRef ref$LongRef, JSONArray jSONArray, File file, ZipOutputStream zipOutputStream, File file2, String str) throws JSONException {
        ?? r12;
        long length = file2.length();
        JSONObject jSONObjectPut = new JSONObject().put("file", str).put("source_bytes", length);
        if (ref$IntRef.element >= 256 || 1 > length || length > ref$LongRef.element) {
            jSONArray.put(jSONObjectPut.put("included", false).put("reason", "empty_or_budget"));
            return;
        }
        File file3 = new File(file.getParentFile(), "entry.tmp");
        try {
            FileInputStream fileInputStream = new FileInputStream(file2);
            try {
                BufferedOutputStream bufferedOutputStream = new BufferedOutputStream(new FileOutputStream(file3), 8192);
                try {
                    byte[] bArr = new byte[8192];
                    long j = length;
                    while (j > 0) {
                        try {
                            BufferedOutputStream bufferedOutputStream2 = bufferedOutputStream;
                            try {
                                byte[] bArr2 = bArr;
                                long j2 = j;
                                int i2 = fileInputStream.read(bArr2, 0, (int) Math.min(PlaybackStateCompat.ACTION_PLAY_FROM_URI, j));
                                if (i2 < 0) {
                                    throw new IOException("Source changed");
                                }
                                try {
                                    bufferedOutputStream2.write(bArr2, 0, i2);
                                    bArr = bArr2;
                                    bufferedOutputStream = bufferedOutputStream2;
                                    j = j2 - ((long) i2);
                                } catch (Throwable th) {
                                    th = th;
                                    r12 = bufferedOutputStream2;
                                    Throwable th2 = th;
                                    try {
                                        throw th2;
                                    } catch (Throwable th3) {
                                        l8c.b(r12, th2);
                                        throw th3;
                                    }
                                }
                            } catch (Throwable th4) {
                                th = th4;
                                r12 = bufferedOutputStream2;
                            }
                        } catch (Throwable th5) {
                            th = th5;
                            r12 = j;
                        }
                    }
                    BufferedOutputStream bufferedOutputStream3 = bufferedOutputStream;
                    Unit unit = Unit.a;
                    bufferedOutputStream3.close();
                    fileInputStream.close();
                    try {
                        zipOutputStream.putNextEntry(new ZipEntry(str));
                        FileInputStream fileInputStream2 = new FileInputStream(file3);
                        try {
                            bxb.q(fileInputStream2, zipOutputStream);
                            fileInputStream2.close();
                            zipOutputStream.closeEntry();
                            file3.delete();
                            ref$LongRef.element -= length;
                            ref$IntRef.element++;
                            jSONArray.put(jSONObjectPut.put("included", true).put("bytes", length));
                        } catch (Throwable th6) {
                            try {
                                throw th6;
                            } catch (Throwable th7) {
                                l8c.b(fileInputStream2, th6);
                                throw th7;
                            }
                        }
                    } catch (Throwable th8) {
                        file3.delete();
                        throw th8;
                    }
                } catch (Throwable th9) {
                    th = th9;
                    r12 = bufferedOutputStream;
                }
            } catch (Throwable th10) {
                try {
                    throw th10;
                } catch (Throwable th11) {
                    l8c.b(fileInputStream, th10);
                    throw th11;
                }
            }
        } catch (Exception e) {
            file3.delete();
            jSONArray.put(jSONObjectPut.put("included", false).put("reason", e.getClass().getSimpleName()));
        }
    }
}
