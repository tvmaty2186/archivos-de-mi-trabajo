package com.facebook.internal;

import com.facebook.LoggingBehavior;
import com.mbridge.msdk.foundation.tools.SameMD5;
import com.tapjoy.TJKeyValueStorageKt;
import defpackage.ed6;
import defpackage.ho3;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Date;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public final class i0 {
    public static final AtomicLong g = new AtomicLong();
    public final String a;
    public final File b;
    public boolean c;
    public final ReentrantLock d;
    public final Condition e;
    public final AtomicLong f;

    public i0(String str, com.facebook.l lVar) {
        File[] fileArrListFiles;
        str.getClass();
        this.a = str;
        com.facebook.j0 j0Var = com.facebook.j0.a;
        com.facebook.appevents.g.r();
        s0 s0Var = com.facebook.j0.f920h;
        if (s0Var == null) {
            Intrinsics.h("cacheDir");
            throw null;
        }
        CountDownLatch countDownLatch = s0Var.b;
        if (countDownLatch != null) {
            try {
                countDownLatch.await();
            } catch (InterruptedException unused) {
            }
        }
        File file = new File((File) s0Var.a, this.a);
        this.b = file;
        ReentrantLock reentrantLock = new ReentrantLock();
        this.d = reentrantLock;
        this.e = reentrantLock.newCondition();
        this.f = new AtomicLong(0L);
        if ((file.mkdirs() || file.isDirectory()) && (fileArrListFiles = file.listFiles(i.c)) != null) {
            for (File file2 : fileArrListFiles) {
                file2.delete();
            }
        }
    }

    public final BufferedInputStream a(String str, String str2) throws IOException {
        String string;
        str.getClass();
        byte[] bytes = str.getBytes(Charsets.UTF_8);
        bytes.getClass();
        try {
            MessageDigest messageDigest = MessageDigest.getInstance(SameMD5.TAG);
            messageDigest.getClass();
            messageDigest.update(bytes);
            byte[] bArrDigest = messageDigest.digest();
            StringBuilder sb = new StringBuilder();
            bArrDigest.getClass();
            for (byte b : bArrDigest) {
                sb.append(Integer.toHexString((b >> 4) & 15));
                sb.append(Integer.toHexString(b & 15));
            }
            string = sb.toString();
        } catch (NoSuchAlgorithmException unused) {
            string = null;
        }
        File file = new File(this.b, string);
        try {
            BufferedInputStream bufferedInputStream = new BufferedInputStream(new FileInputStream(file), 8192);
            try {
                JSONObject jSONObjectD = i.d(bufferedInputStream);
                if (jSONObjectD == null) {
                    bufferedInputStream.close();
                    return null;
                }
                if (!Intrinsics.b(jSONObjectD.optString(TJKeyValueStorageKt.KEY), str)) {
                    bufferedInputStream.close();
                    return null;
                }
                String strOptString = jSONObjectD.optString("tag", null);
                if (str2 == null && !Intrinsics.b(str2, strOptString)) {
                    bufferedInputStream.close();
                    return null;
                }
                long time = new Date().getTime();
                com.facebook.g gVar = t0.d;
                com.facebook.g.o(LoggingBehavior.CACHE, "i0", "Setting lastModified to " + Long.valueOf(time) + " for " + file.getName());
                file.setLastModified(time);
                return bufferedInputStream;
            } catch (Throwable th) {
                bufferedInputStream.close();
                throw th;
            }
        } catch (IOException unused2) {
            return null;
        }
    }

    public final BufferedOutputStream b(String str, String str2) throws IOException {
        str.getClass();
        File file = new File(this.b, "buffer" + g.incrementAndGet());
        file.delete();
        if (!file.createNewFile()) {
            ed6.e(file.getAbsolutePath(), "Could not create file at ");
            return null;
        }
        try {
            BufferedOutputStream bufferedOutputStream = new BufferedOutputStream(new e0(new FileOutputStream(file), new h0(System.currentTimeMillis(), this, file, str)), 8192);
            try {
                try {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put(TJKeyValueStorageKt.KEY, str);
                    if (!g1.y(str2)) {
                        jSONObject.put("tag", str2);
                    }
                    String string = jSONObject.toString();
                    string.getClass();
                    byte[] bytes = string.getBytes(Charsets.UTF_8);
                    bytes.getClass();
                    bufferedOutputStream.write(0);
                    bufferedOutputStream.write((bytes.length >> 16) & 255);
                    bufferedOutputStream.write((bytes.length >> 8) & 255);
                    bufferedOutputStream.write(bytes.length & 255);
                    bufferedOutputStream.write(bytes);
                    return bufferedOutputStream;
                } catch (JSONException e) {
                    com.facebook.g gVar = t0.d;
                    com.facebook.g.q(LoggingBehavior.CACHE, "i0", "Error creating JSON header for cache file: " + e);
                    throw new IOException(e.getMessage());
                }
            } catch (Throwable th) {
                bufferedOutputStream.close();
                throw th;
            }
        } catch (FileNotFoundException e2) {
            com.facebook.g gVar2 = t0.d;
            com.facebook.g.q(LoggingBehavior.CACHE, "i0", "Error creating buffer output stream: " + e2);
            ho3.h(e2.getMessage());
            return null;
        }
    }

    public final String toString() {
        return "{FileLruCache: tag:" + this.a + " file:" + this.b.getName() + '}';
    }
}
