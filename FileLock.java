package com.bykv.vk.openvk.preload.geckox.utils;

import android.os.Process;
import defpackage.do3;
import defpackage.js1;
import defpackage.l2c;
import defpackage.m53;
import defpackage.my5;
import java.io.File;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public class FileLock {
    private static final Map<String, Integer> a = new HashMap();
    private final int b;
    private final String c;

    static {
        System.loadLibrary("file_lock_pgl");
    }

    private FileLock(String str, int i2) {
        this.c = str;
        this.b = i2;
    }

    public static FileLock a(String str) {
        try {
            int iD = d(str);
            nLockFile(iD);
            return new FileLock(str, iD);
        } catch (Exception e) {
            StringBuilder sbO = js1.o("lock failed, file:", str, ", pid:");
            sbO.append(Process.myPid());
            sbO.append(" caused by:");
            m53.k(sbO, e.getMessage());
            return null;
        }
    }

    public static FileLock c(String str) throws Exception {
        try {
            int iD = d(str);
            if (nTryLock(iD)) {
                return new FileLock(str, iD);
            }
            new FileLock(str, iD).b();
            return null;
        } catch (Exception e) {
            my5.h(do3.g(e, js1.o("try lock failed, file:", str, " caused by:")));
            return null;
        }
    }

    private static int d(String str) throws Exception {
        Integer numValueOf;
        Map<String, Integer> map = a;
        synchronized (map) {
            try {
                numValueOf = map.get(str);
                if (numValueOf == null) {
                    new File(str).getParentFile().mkdirs();
                    numValueOf = Integer.valueOf(nGetFD(str));
                    map.put(str, numValueOf);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return numValueOf.intValue();
    }

    private static native int nGetFD(String str) throws Exception;

    private static native void nLockFile(int i2) throws Exception;

    private static native void nLockFileSegment(int i2, int i3) throws Exception;

    private static native void nRelease(int i2) throws Exception;

    private static native boolean nTryLock(int i2) throws Exception;

    private static native void nUnlockFile(int i2) throws Exception;

    public final void b() {
        Integer numRemove;
        Map<String, Integer> map = a;
        synchronized (map) {
            numRemove = map.remove(this.c);
        }
        try {
            nRelease(numRemove.intValue());
        } catch (Exception e) {
            my5.j("release lock failed, file:", this.c, " caused by:", e.getMessage());
        }
    }

    public static FileLock b(String str) {
        try {
            int iD = d(str);
            if (nTryLock(iD)) {
                return new FileLock(str, iD);
            }
            return null;
        } catch (Exception e) {
            my5.h(do3.g(e, js1.o("try lock failed, file:", str, " caused by:")));
            return null;
        }
    }

    public static FileLock a(String str, int i2) {
        try {
            int iD = d(str);
            nLockFileSegment(iD, i2);
            return new FileLock(str, iD);
        } catch (Exception e) {
            my5.h(do3.g(e, js1.o("lock segment failed, file:", str, " caused by:")));
            return null;
        }
    }

    public final void a() {
        try {
            nUnlockFile(this.b);
        } catch (Exception unused) {
            l2c.p(this.c, "release lock failed，path:");
        }
    }
}
