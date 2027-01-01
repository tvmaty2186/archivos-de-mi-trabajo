package com.facebook.soloader;

import android.os.Trace;
import defpackage.hc7;
import defpackage.kc7;
import java.util.HashSet;
import java.util.concurrent.atomic.AtomicReference;
import java.util.concurrent.locks.ReentrantReadWriteLock;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public abstract class s {
    public static final HashSet a;

    static {
        new ReentrantReadWriteLock();
        a = new HashSet<String>() { // from class: com.facebook.soloader.NativeDeps$1
            {
                add("libEGL.so");
                add("libGLESv2.so");
                add("libGLESv3.so");
                add("libOpenSLES.so");
                add("libandroid.so");
                add("libc.so");
                add("libdl.so");
                add("libjnigraphics.so");
                add("liblog.so");
                add("libm.so");
                add("libstdc++.so");
                add("libz.so");
            }
        };
    }

    public static String[] a(String str, g gVar) {
        boolean z = SoLoader.a;
        if (z) {
            Api18TraceUtils.a("soloader.NativeDeps.getDependencies[", str, "]");
        }
        AtomicReference atomicReference = kc7.a;
        hc7[] hc7VarArr = (hc7[]) atomicReference.get();
        if (hc7VarArr != null && hc7VarArr.length > 0) {
            hc7 hc7Var = hc7VarArr[0];
            throw null;
        }
        try {
            try {
                String[] strArrB = q.b(gVar);
                hc7[] hc7VarArr2 = (hc7[]) atomicReference.get();
                if (hc7VarArr2 != null && hc7VarArr2.length > 0) {
                    hc7 hc7Var2 = hc7VarArr2[0];
                    throw null;
                }
                if (z) {
                    Trace.endSection();
                }
                return strArrB;
            } catch (MinElf$ElfError e) {
                throw q.a(str, e);
            } catch (Error e2) {
                throw e2;
            } catch (RuntimeException e3) {
                throw e3;
            }
        } catch (Throwable th) {
            hc7[] hc7VarArr3 = (hc7[]) kc7.a.get();
            if (hc7VarArr3 != null && hc7VarArr3.length > 0) {
                hc7 hc7Var3 = hc7VarArr3[0];
                throw null;
            }
            if (SoLoader.a) {
                Trace.endSection();
            }
            throw th;
        }
    }
}
