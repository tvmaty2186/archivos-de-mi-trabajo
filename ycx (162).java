package com.bytedance.sdk.component.ul.zb;

import android.text.TextUtils;
import android.util.Log;
import com.alibaba.sdk.android.oss.common.utils.HttpHeaders;
import com.bytedance.sdk.component.zb.ycx.ea;
import com.bytedance.sdk.component.zb.ycx.lt;
import com.bytedance.sdk.component.zb.ycx.ok;
import com.bytedance.sdk.component.zb.ycx.syc;
import com.bytedance.sdk.component.zb.ycx.xkz;
import defpackage.do3;
import defpackage.dv9;
import defpackage.jl5;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.RandomAccessFile;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import java.util.zip.GZIPInputStream;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public class ycx extends sya {
    private volatile boolean ea;
    public File ycx;
    public File zb;

    public ycx(ea eaVar) {
        super(eaVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void jc() {
        try {
            this.ycx.delete();
        } catch (Throwable th) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgLpoOrGbJhUTDE4IUtGZe9iiWFqhm1Q==", "f+E6mw+zaMOlUtJemQWvOg==", "X+shkBe5T86MT+BViR+FOknhPw==", 540);
        }
        try {
            this.zb.delete();
        } catch (Throwable th2) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(th2, "WOEg2wGlfcKES9leiV+zLFCgLpoOrGbJhUTDE4IUtGZe9iiWFqhm1Q==", "f+E6mw+zaMOlUtJemQWvOg==", "X+shkBe5T86MT+BViR+FOknhPw==", 544);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static long lt(Map<String, String> map) {
        String str;
        if (map.containsKey("content-length")) {
            str = map.get("content-length");
        } else {
            str = map.containsKey(HttpHeaders.CONTENT_LENGTH) ? map.get(HttpHeaders.CONTENT_LENGTH) : null;
        }
        if (!TextUtils.isEmpty(str) && str != null) {
            try {
                return Long.valueOf(str).longValue();
            } catch (Throwable th) {
                com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgLpoOrGbJhUTDE4IUtGZe9iiWFqhm1Q==", "f+E6mw+zaMOlUtJemQWvOg==", "XOs5tgyyfcKOXvtYgha0IA==", 518);
            }
        }
        return 0L;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean lud(Map<String, String> map) {
        if (TextUtils.equals(map.get("Accept-Ranges"), "bytes") || TextUtils.equals(map.get("accept-ranges"), "bytes")) {
            return true;
        }
        String str = map.get("Content-Range");
        if (TextUtils.isEmpty(str)) {
            str = map.get("content-range");
        }
        return str != null && str.startsWith("bytes");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean ul(Map<String, String> map) {
        return TextUtils.equals(map.get(HttpHeaders.CONTENT_ENCODING), "gzip");
    }

    /* JADX WARN: Code duplicated, block: B:56:0x0150 A[PHI: r14
      0x0150: PHI (r14v3 long) = (r14v2 long), (r14v7 long) binds: [B:49:0x0115, B:51:0x0124] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r13v10 */
    /* JADX WARN: Type inference failed for: r13v3 */
    /* JADX WARN: Type inference failed for: r13v4, types: [java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r5v10, types: [java.io.RandomAccessFile] */
    /* JADX WARN: Type inference failed for: r5v26 */
    /* JADX WARN: Type inference failed for: r5v27 */
    @Override // com.bytedance.sdk.component.ul.zb.sya
    public com.bytedance.sdk.component.ul.zb ycx() {
        com.bytedance.sdk.component.ul.zb zbVar;
        Object obj;
        Object obj2;
        long j;
        ?? r5;
        ?? r13;
        InputStream inputStreamSya;
        InputStream gZIPInputStream;
        byte[] bArr;
        int i2;
        long j2;
        File file = this.ycx;
        com.bytedance.sdk.component.ul.zb zbVar2 = null;
        if (file == null || this.zb == null) {
            return null;
        }
        if (file.exists() && this.ycx.length() != 0) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            com.bytedance.sdk.component.ul.zb zbVar3 = new com.bytedance.sdk.component.ul.zb(true, 200, "Success", null, null, jCurrentTimeMillis, jCurrentTimeMillis);
            zbVar3.ycx(this.ycx);
            return zbVar3;
        }
        long length = this.zb.length();
        if (length < 0) {
            length = 0;
        }
        ok.ycx ycxVar = new ok.ycx();
        ycxVar.ycx((Object) dj());
        ycx(ycxVar);
        zb("Range", jl5.g(length, "-", new StringBuilder("bytes=")));
        if (TextUtils.isEmpty(this.fby)) {
            Log.e("DownloadExecutor", "execute: Url is Empty");
            return null;
        }
        try {
            ycxVar.zb(this.fby);
            zb(ycxVar);
            try {
                com.bytedance.sdk.component.zb.ycx.zb zbVarYcx = this.sya.ycx(ycxVar.ycx().zb());
                if (zbVarYcx == null) {
                    return null;
                }
                xkz xkzVarZb = zbVarYcx.zb();
                if (xkzVarZb != null) {
                    ycx(xkzVarZb.jw());
                }
                if (xkzVarZb == null || !xkzVarZb.dj()) {
                    return null;
                }
                HashMap map = new HashMap();
                lt ltVarUl = xkzVarZb.ul();
                if (ltVarUl != null) {
                    int i3 = 0;
                    while (i3 < ltVarUl.ycx()) {
                        zbVar = zbVar2;
                        try {
                            map.put(ltVarUl.ycx(i3), ltVarUl.zb(i3));
                            i3++;
                            zbVar2 = zbVar;
                        } catch (IOException e) {
                            e = e;
                        }
                    }
                }
                zbVar = zbVar2;
                com.bytedance.sdk.component.ul.zb zbVar4 = new com.bytedance.sdk.component.ul.zb(xkzVarZb.dj(), xkzVarZb.sya(), xkzVarZb.lud(), map, null, xkzVarZb.zb(), xkzVarZb.ycx());
                syc sycVarLt = xkzVarZb.lt();
                if (sycVarLt == null) {
                    throw new IOException("response body is null");
                }
                long jYcx = sycVarLt.ycx();
                if (jYcx <= 0) {
                    jYcx = lt(map);
                }
                long length2 = this.zb.length();
                boolean zLud = lud(map);
                if (zLud) {
                    jYcx += length2;
                    String str = (String) map.get("Content-Range");
                    if (!TextUtils.isEmpty(str)) {
                        if (TextUtils.indexOf(str, "bytes " + length2 + "-" + (jYcx - 1)) == -1) {
                            Objects.toString(this.zb);
                            jc();
                            return zbVar;
                        }
                    }
                }
                if (jYcx > 0 && this.zb.exists() && this.zb.length() == jYcx) {
                    if (!this.zb.renameTo(this.ycx)) {
                        return zbVar;
                    }
                    zbVar4.ycx(this.ycx);
                    return zbVar4;
                }
                try {
                    try {
                        try {
                            RandomAccessFile randomAccessFile = new RandomAccessFile(this.zb, "rw");
                            try {
                                if (zLud) {
                                    randomAccessFile.seek(length);
                                    j = length;
                                    r5 = randomAccessFile;
                                } else {
                                    randomAccessFile.setLength(0L);
                                    obj2 = randomAccessFile;
                                    j = 0;
                                    r5 = obj2;
                                }
                                while (true) {
                                    int i4 = gZIPInputStream.read(bArr, i2, 16384 - i2);
                                    long j3 = length;
                                    if (i4 != -1) {
                                        i2 += i4;
                                        j2 += (long) i4;
                                        if (j2 % 16384 == 0 || j2 == jYcx - j3) {
                                            r5.seek(j);
                                            r5.write(bArr, 0, i2);
                                            j += (long) i2;
                                            i2 = 0;
                                        }
                                        if (this.ea) {
                                            throw new IOException("net is cancel");
                                        }
                                        length = j3;
                                    } else {
                                        if (i4 != 0) {
                                            r5.seek(j);
                                            r5.write(bArr, 0, i2);
                                        }
                                        if (!zLud || j3 == 0) {
                                            jYcx = this.zb.length();
                                        }
                                        if (jYcx <= 0 || !this.zb.exists() || this.zb.length() != jYcx) {
                                            this.zb.length();
                                            try {
                                                gZIPInputStream.close();
                                            } catch (Throwable th) {
                                                com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgLpoOrGbJhUTDE4IUtGZe9iiWFqhm1Q==", "f+E6mw+zaMOlUtJemQWvOg==", "XvYolhaobO6OXtJPghCs", 468);
                                            }
                                            try {
                                                r5.close();
                                            } catch (Throwable th2) {
                                                com.bytedance.sdk.openadsdk.oty.sya.ycx(th2, "WOEg2wGlfcKES9leiV+zLFCgLpoOrGbJhUTDE4IUtGZe9iiWFqhm1Q==", "f+E6mw+zaMOlUtJemQWvOg==", "XvYolhaobO6OXtJPghCs", 474);
                                            }
                                            return zbVar;
                                        }
                                        if (!this.zb.renameTo(this.ycx)) {
                                            try {
                                                gZIPInputStream.close();
                                            } catch (Throwable th3) {
                                                com.bytedance.sdk.openadsdk.oty.sya.ycx(th3, "WOEg2wGlfcKES9leiV+zLFCgLpoOrGbJhUTDE4IUtGZe9iiWFqhm1Q==", "f+E6mw+zaMOlUtJemQWvOg==", "XvYolhaobO6OXtJPghCs", 468);
                                            }
                                            try {
                                                r5.close();
                                            } catch (Throwable th4) {
                                                com.bytedance.sdk.openadsdk.oty.sya.ycx(th4, "WOEg2wGlfcKES9leiV+zLFCgLpoOrGbJhUTDE4IUtGZe9iiWFqhm1Q==", "f+E6mw+zaMOlUtJemQWvOg==", "XvYolhaobO6OXtJPghCs", 474);
                                            }
                                            return zbVar;
                                        }
                                        zbVar4.ycx(this.ycx);
                                        try {
                                            gZIPInputStream.close();
                                        } catch (Throwable th5) {
                                            com.bytedance.sdk.openadsdk.oty.sya.ycx(th5, "WOEg2wGlfcKES9leiV+zLFCgLpoOrGbJhUTDE4IUtGZe9iiWFqhm1Q==", "f+E6mw+zaMOlUtJemQWvOg==", "XvYolhaobO6OXtJPghCs", 468);
                                        }
                                        try {
                                            r5.close();
                                        } catch (Throwable th6) {
                                            com.bytedance.sdk.openadsdk.oty.sya.ycx(th6, "WOEg2wGlfcKES9leiV+zLFCgLpoOrGbJhUTDE4IUtGZe9iiWFqhm1Q==", "f+E6mw+zaMOlUtJemQWvOg==", "XvYolhaobO6OXtJPghCs", 474);
                                        }
                                        return zbVar4;
                                        e = e;
                                    }
                                }
                            } catch (Throwable th7) {
                                th = th7;
                                obj = randomAccessFile;
                                com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgLpoOrGbJhUTDE4IUtGZe9iiWFqhm1Q==", "f+E6mw+zaMOlUtJemQWvOg==", "XvYolhaobO6OXtJPghCs", 404);
                                obj2 = obj;
                            }
                        } catch (Throwable th8) {
                            th = th8;
                            obj = zbVar;
                        }
                        gZIPInputStream = inputStreamSya;
                        if (ul(map) && !(inputStreamSya instanceof GZIPInputStream)) {
                            gZIPInputStream = inputStreamSya;
                            gZIPInputStream = new GZIPInputStream(inputStreamSya);
                        }
                        gZIPInputStream = inputStreamSya;
                        bArr = new byte[16384];
                        i2 = 0;
                        j2 = 0;
                    } catch (Throwable th9) {
                        th = th9;
                        r13 = inputStreamSya;
                        try {
                            com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgLpoOrGbJhUTDE4IUtGZe9iiWFqhm1Q==", "f+E6mw+zaMOlUtJemQWvOg==", "XvYolhaobO6OXtJPghCs", 456);
                            if (!zLud) {
                                jc();
                            }
                            if (r13 != 0) {
                                try {
                                    r13.close();
                                } catch (Throwable th10) {
                                    com.bytedance.sdk.openadsdk.oty.sya.ycx(th10, "WOEg2wGlfcKES9leiV+zLFCgLpoOrGbJhUTDE4IUtGZe9iiWFqhm1Q==", "f+E6mw+zaMOlUtJemQWvOg==", "XvYolhaobO6OXtJPghCs", 468);
                                }
                            }
                            try {
                                r5.close();
                            } catch (Throwable th11) {
                                com.bytedance.sdk.openadsdk.oty.sya.ycx(th11, "WOEg2wGlfcKES9leiV+zLFCgLpoOrGbJhUTDE4IUtGZe9iiWFqhm1Q==", "f+E6mw+zaMOlUtJemQWvOg==", "XvYolhaobO6OXtJPghCs", 474);
                            }
                            return zbVar;
                        } catch (Throwable th12) {
                            if (r13 != 0) {
                                try {
                                    r13.close();
                                } catch (Throwable th13) {
                                    com.bytedance.sdk.openadsdk.oty.sya.ycx(th13, "WOEg2wGlfcKES9leiV+zLFCgLpoOrGbJhUTDE4IUtGZe9iiWFqhm1Q==", "f+E6mw+zaMOlUtJemQWvOg==", "XvYolhaobO6OXtJPghCs", 468);
                                }
                            }
                            try {
                                r5.close();
                                throw th12;
                            } catch (Throwable th14) {
                                com.bytedance.sdk.openadsdk.oty.sya.ycx(th14, "WOEg2wGlfcKES9leiV+zLFCgLpoOrGbJhUTDE4IUtGZe9iiWFqhm1Q==", "f+E6mw+zaMOlUtJemQWvOg==", "XvYolhaobO6OXtJPghCs", 474);
                                throw th12;
                            }
                        }
                    }
                    inputStreamSya = sycVarLt.sya();
                } catch (Throwable th15) {
                    th = th15;
                    r13 = zbVar;
                }
            } catch (IOException e2) {
                e = e2;
                zbVar = zbVar2;
            }
            com.bytedance.sdk.openadsdk.oty.sya.ycx(e, "WOEg2wGlfcKES9leiV+zLFCgLpoOrGbJhUTDE4IUtGZe9iiWFqhm1Q==", "f+E6mw+zaMOlUtJemQWvOg==", "XvYolhaobO6OXtJPghCs", 480);
            jc();
            return zbVar;
        } catch (IllegalArgumentException e3) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(e3, "WOEg2wGlfcKES9leiV+zLFCgLpoOrGbJhUTDE4IUtGZe9iiWFqhm1Q==", "f+E6mw+zaMOlUtJemQWvOg==", "XvYolhaobO6OXtJPghCs", 325);
            Log.e("DownloadExecutor", "execute: Url is not a valid HTTP or HTTPS URL");
            return null;
        }
    }

    @Override // com.bytedance.sdk.component.ul.zb.sya
    public void zb() {
        this.ea = true;
        super.zb();
    }

    public void ycx(String str, String str2) {
        File file = new File(str);
        if (file.isFile()) {
            file.delete();
        }
        if (!file.exists()) {
            file.mkdirs();
        }
        this.ycx = new File(str, str2);
        this.zb = new File(str, do3.i(str2, ".temp"));
    }

    @Override // com.bytedance.sdk.component.ul.zb.sya
    public void ycx(final com.bytedance.sdk.component.ul.ycx.ycx ycxVar) {
        File file = this.ycx;
        if (file == null || this.zb == null) {
            if (ycxVar != null) {
                ycxVar.ycx(this, new IOException("File info is null, please exec setFileInfo(String dir, String fileName)"));
                return;
            }
            return;
        }
        if (file.exists() && this.ycx.length() != 0 && ycxVar != null) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            com.bytedance.sdk.component.ul.zb zbVar = new com.bytedance.sdk.component.ul.zb(true, 200, "Success", null, null, jCurrentTimeMillis, jCurrentTimeMillis);
            zbVar.ycx(this.ycx);
            ycxVar.ycx(this, zbVar);
            return;
        }
        long length = this.zb.length();
        final long j = length >= 0 ? length : 0L;
        ok.ycx ycxVar2 = new ok.ycx();
        ycxVar2.ycx((Object) dj());
        ycx(ycxVar2);
        zb("Range", jl5.g(j, "-", new StringBuilder("bytes=")));
        if (TextUtils.isEmpty(this.fby)) {
            ycxVar.ycx(this, new IOException("Url is Empty"));
            return;
        }
        try {
            ycxVar2.zb(this.fby);
            if (!TextUtils.isEmpty(this.lud)) {
                ycxVar2.ycx(this.lud);
            }
            int i2 = this.lt;
            if (i2 > 0) {
                ycxVar2.ycx(i2);
            }
            zb(ycxVar2);
            com.bytedance.sdk.component.zb.ycx.zb zbVarYcx = this.sya.ycx(ycxVar2.ycx().zb());
            if (zbVarYcx == null) {
                ycxVar.ycx(this, new IOException("new call error"));
            } else {
                zbVarYcx.ycx(new com.bytedance.sdk.component.zb.ycx.sya() { // from class: com.bytedance.sdk.component.ul.zb.ycx.1
                    /* JADX WARN: Code duplicated, block: B:158:0x01b9 A[SYNTHETIC] */
                    /* JADX WARN: Code duplicated, block: B:72:0x01b6 A[LOOP:1: B:61:0x017e->B:72:0x01b6, LOOP_END] */
                    /* JADX WARN: Multi-variable type inference failed */
                    /* JADX WARN: Type inference failed for: r11v10 */
                    /* JADX WARN: Type inference failed for: r11v11 */
                    /* JADX WARN: Type inference failed for: r11v4, types: [com.bytedance.sdk.component.zb.ycx.syc] */
                    @Override // com.bytedance.sdk.component.zb.ycx.sya
                    public void ycx(com.bytedance.sdk.component.zb.ycx.zb zbVar2, xkz xkzVar) throws IOException {
                        Object obj;
                        RandomAccessFile randomAccessFile;
                        Object obj2;
                        long j2;
                        ?? r11;
                        InputStream inputStream;
                        boolean z;
                        long j3;
                        if (ycxVar == null) {
                            return;
                        }
                        HashMap map = new HashMap();
                        if (xkzVar == null) {
                            return;
                        }
                        ycx.this.ycx(xkzVar.jw());
                        lt ltVarUl = xkzVar.ul();
                        if (ltVarUl != null) {
                            for (int i3 = 0; i3 < ltVarUl.ycx(); i3++) {
                                map.put(ltVarUl.ycx(i3), ltVarUl.zb(i3));
                            }
                        }
                        com.bytedance.sdk.component.ul.zb zbVar3 = new com.bytedance.sdk.component.ul.zb(xkzVar.dj(), xkzVar.sya(), xkzVar.lud(), map, null, xkzVar.zb(), xkzVar.ycx());
                        if (!xkzVar.dj()) {
                            ycxVar.ycx(ycx.this, zbVar3);
                            return;
                        }
                        syc sycVarLt = xkzVar.lt();
                        if (sycVarLt == null) {
                            ycxVar.ycx(ycx.this, new IOException(xkzVar.lud()));
                            ycx.this.jc();
                            return;
                        }
                        long jYcx = sycVarLt.ycx();
                        if (jYcx <= 0) {
                            jYcx = ycx.lt(map);
                        }
                        boolean zLud = ycx.lud(map);
                        if (zLud) {
                            jYcx += j;
                            String str = (String) map.get("Content-Range");
                            if (!TextUtils.isEmpty(str)) {
                                String str2 = "bytes " + j + "-" + (jYcx - 1);
                                if (TextUtils.indexOf(str, str2) == -1) {
                                    ycx.this.jc();
                                    com.bytedance.sdk.component.ul.ycx.ycx ycxVar3 = ycxVar;
                                    ycx ycxVar4 = ycx.this;
                                    StringBuilder sbO = dv9.o("The Content-Range Header is invalid Assume[", str2, "] vs Real[", str, "], please remove the temporary file [");
                                    sbO.append(ycx.this.zb);
                                    sbO.append("].");
                                    ycxVar3.ycx(ycxVar4, new IOException(sbO.toString()));
                                    return;
                                }
                            }
                        }
                        if (jYcx > 0 && ycx.this.zb.exists() && ycx.this.zb.length() == jYcx) {
                            ycx ycxVar5 = ycx.this;
                            if (!ycxVar5.zb.renameTo(ycxVar5.ycx)) {
                                ycxVar.ycx(ycx.this, new IOException("Rename fail"));
                                return;
                            } else {
                                zbVar3.ycx(ycx.this.ycx);
                                ycxVar.ycx(ycx.this, zbVar3);
                                return;
                            }
                        }
                        try {
                            String str3 = "rw";
                            randomAccessFile = new RandomAccessFile(ycx.this.zb, "rw");
                            try {
                                if (zLud) {
                                    r11 = sycVarLt;
                                    jYcx = jYcx;
                                    randomAccessFile.seek(j);
                                    j2 = j;
                                } else {
                                    obj2 = sycVarLt;
                                    randomAccessFile.setLength(0L);
                                    j2 = 0;
                                    r11 = obj2;
                                }
                            } catch (Throwable th) {
                                th = th;
                                obj = str3;
                                com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgLpoOrGbJhUTDE4IUtGZe9iiWFqhm1Q==", "f+E6mw+zaMOlUtJemQWvOh+/", "VOAfkBCsZsmTTw==", 195);
                                obj2 = obj;
                            }
                        } catch (Throwable th2) {
                            th = th2;
                            obj = sycVarLt;
                            randomAccessFile = null;
                        }
                        try {
                            InputStream inputStreamSya = r11.sya();
                            try {
                                if (ycx.ul(map) && !(inputStreamSya instanceof GZIPInputStream)) {
                                    inputStreamSya = new GZIPInputStream(inputStreamSya);
                                }
                                byte[] bArr = new byte[16384];
                                long j4 = j2;
                                long j5 = 0;
                                int i4 = 0;
                                while (true) {
                                    int i5 = inputStreamSya.read(bArr, i4, 16384 - i4);
                                    long j6 = j5;
                                    if (i5 == -1) {
                                        if (i4 != 0) {
                                            randomAccessFile.seek(j4);
                                            z = false;
                                            randomAccessFile.write(bArr, 0, i4);
                                        } else {
                                            z = false;
                                        }
                                        long length2 = !zLud ? ycx.this.zb.length() : jYcx;
                                        if (length2 > 0 && ycx.this.zb.exists() && ycx.this.zb.length() == length2) {
                                            ycx ycxVar6 = ycx.this;
                                            if (ycxVar6.zb.renameTo(ycxVar6.ycx)) {
                                                zbVar3.ycx(ycx.this.ycx);
                                                ycxVar.ycx(ycx.this, zbVar3);
                                            } else {
                                                ycxVar.ycx(ycx.this, new IOException("Rename fail"));
                                            }
                                        } else {
                                            com.bytedance.sdk.component.ul.ycx.ycx ycxVar7 = ycxVar;
                                            ycx ycxVar8 = ycx.this;
                                            StringBuilder sb = new StringBuilder(" tempFile.length() == fileSize is");
                                            sb.append(ycx.this.zb.length() == length2 ? true : z);
                                            ycxVar7.ycx(ycxVar8, new IOException(sb.toString()));
                                        }
                                        try {
                                            inputStreamSya.close();
                                        } catch (Throwable th3) {
                                            com.bytedance.sdk.openadsdk.oty.sya.ycx(th3, "WOEg2wGlfcKES9leiV+zLFCgLpoOrGbJhUTDE4IUtGZe9iiWFqhm1Q==", "f+E6mw+zaMOlUtJemQWvOh+/", "VOAfkBCsZsmTTw==", 259);
                                        }
                                        try {
                                            randomAccessFile.close();
                                            return;
                                        } catch (Throwable th4) {
                                            com.bytedance.sdk.openadsdk.oty.sya.ycx(th4, "WOEg2wGlfcKES9leiV+zLFCgLpoOrGbJhUTDE4IUtGZe9iiWFqhm1Q==", "f+E6mw+zaMOlUtJemQWvOh+/", "VOAfkBCsZsmTTw==", 265);
                                            return;
                                        }
                                    }
                                    i4 += i5;
                                    long j7 = j6 + ((long) i5);
                                    if (j7 % 16384 != 0) {
                                        j3 = j7;
                                        if (j3 == jYcx - j) {
                                        }
                                        if (!ycx.this.ea) {
                                            throw new IOException("net is cancel");
                                        }
                                        j5 = j3;
                                    } else {
                                        j3 = j7;
                                    }
                                    randomAccessFile.seek(j4);
                                    randomAccessFile.write(bArr, 0, i4);
                                    j4 += (long) i4;
                                    i4 = 0;
                                    if (!ycx.this.ea) {
                                        throw new IOException("net is cancel");
                                    }
                                    j5 = j3;
                                }
                            } catch (Throwable th5) {
                                th = th5;
                                inputStream = inputStreamSya;
                                try {
                                    com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgLpoOrGbJhUTDE4IUtGZe9iiWFqhm1Q==", "f+E6mw+zaMOlUtJemQWvOh+/", "VOAfkBCsZsmTTw==", 247);
                                    ycxVar.ycx(ycx.this, new IOException(th.getMessage()));
                                    if (!zLud) {
                                        ycx.this.jc();
                                    }
                                } finally {
                                    if (inputStream != null) {
                                        try {
                                            inputStream.close();
                                        } catch (Throwable th6) {
                                            com.bytedance.sdk.openadsdk.oty.sya.ycx(th6, "WOEg2wGlfcKES9leiV+zLFCgLpoOrGbJhUTDE4IUtGZe9iiWFqhm1Q==", "f+E6mw+zaMOlUtJemQWvOh+/", "VOAfkBCsZsmTTw==", 259);
                                        }
                                    }
                                    try {
                                        randomAccessFile.close();
                                    } catch (Throwable th7) {
                                        com.bytedance.sdk.openadsdk.oty.sya.ycx(th7, "WOEg2wGlfcKES9leiV+zLFCgLpoOrGbJhUTDE4IUtGZe9iiWFqhm1Q==", "f+E6mw+zaMOlUtJemQWvOh+/", "VOAfkBCsZsmTTw==", 265);
                                    }
                                }
                            }
                        } catch (Throwable th8) {
                            th = th8;
                            inputStream = null;
                        }
                    }

                    @Override // com.bytedance.sdk.component.zb.ycx.sya
                    public void ycx(com.bytedance.sdk.component.zb.ycx.zb zbVar2, IOException iOException) {
                        com.bytedance.sdk.component.ul.ycx.ycx ycxVar3 = ycxVar;
                        if (ycxVar3 != null) {
                            ycxVar3.ycx(ycx.this, iOException);
                        }
                        ycx.this.jc();
                    }
                });
            }
        } catch (IllegalArgumentException e) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(e, "WOEg2wGlfcKES9leiV+zLFCgLpoOrGbJhUTDE4IUtGZe9iiWFqhm1Q==", "f+E6mw+zaMOlUtJemQWvOg==", "XuA8gAapbO6OXtJPghCs", 106);
            ycxVar.ycx(this, new IOException("Url is not a valid HTTP or HTTPS URL"));
        }
    }
}
