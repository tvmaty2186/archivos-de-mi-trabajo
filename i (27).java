package androidx.datastore.core;

import android.os.Build;
import defpackage.ho3;
import defpackage.ip;
import defpackage.j2b;
import defpackage.kc9;
import defpackage.m55;
import defpackage.nd3;
import defpackage.p05;
import defpackage.rv;
import defpackage.u44;
import defpackage.vw9;
import defpackage.xa1;
import defpackage.y02;
import java.io.File;
import java.io.IOException;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Unit;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.sync.Mutex;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public final class i implements vw9 {
    public final File a;
    public final kc9 b;
    public final p05 c;
    public final Function0 d;
    public final AtomicBoolean e;
    public final kotlinx.coroutines.sync.a f;

    public i(File file, kc9 kc9Var, p05 p05Var, Function0 function0) {
        kc9Var.getClass();
        p05Var.getClass();
        this.a = file;
        this.b = kc9Var;
        this.c = p05Var;
        this.d = function0;
        this.e = new AtomicBoolean(false);
        this.f = rv.a();
    }

    /* JADX WARN: Code duplicated, block: B:30:0x0079 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:31:0x007b  */
    /* JADX WARN: Code duplicated, block: B:50:0x0081 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v1, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r10v10, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r10v11 */
    /* JADX WARN: Type inference failed for: r10v13 */
    /* JADX WARN: Type inference failed for: r10v15 */
    /* JADX WARN: Type inference failed for: r10v16 */
    /* JADX WARN: Type inference failed for: r10v2 */
    /* JADX WARN: Type inference failed for: r10v3 */
    /* JADX WARN: Type inference failed for: r10v8 */
    /* JADX WARN: Type inference failed for: r10v9 */
    /* JADX WARN: Type inference failed for: r9v0, types: [u44] */
    public final Object a(u44 u44Var, ContinuationImpl continuationImpl) throws Throwable {
        FileStorageConnection$readScope$1 fileStorageConnection$readScope$1;
        Throwable th;
        xa1 xa1Var;
        i iVar;
        boolean z;
        ?? r10;
        if (continuationImpl instanceof FileStorageConnection$readScope$1) {
            fileStorageConnection$readScope$1 = (FileStorageConnection$readScope$1) continuationImpl;
            int i2 = fileStorageConnection$readScope$1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                fileStorageConnection$readScope$1.label = i2 - Integer.MIN_VALUE;
            } else {
                fileStorageConnection$readScope$1 = new FileStorageConnection$readScope$1(this, continuationImpl);
            }
        } else {
            fileStorageConnection$readScope$1 = new FileStorageConnection$readScope$1(this, continuationImpl);
        }
        ?? r11 = fileStorageConnection$readScope$1.result;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i3 = fileStorageConnection$readScope$1.label;
        try {
            if (i3 == 0) {
                kotlin.b.b(r11);
                if (this.e.get()) {
                    j2b.h("StorageConnection has already been disposed.");
                    return null;
                }
                boolean zH = this.f.h();
                g gVar = new g(this.a, this.b);
                try {
                    Boolean boolBoxBoolean = Boxing.boxBoolean(zH);
                    fileStorageConnection$readScope$1.L$0 = this;
                    fileStorageConnection$readScope$1.L$1 = gVar;
                    fileStorageConnection$readScope$1.Z$0 = zH;
                    fileStorageConnection$readScope$1.label = 1;
                    Object objInvoke = u44Var.invoke(gVar, boolBoxBoolean, fileStorageConnection$readScope$1);
                    if (objInvoke == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    iVar = this;
                    z = zH ? 1 : 0;
                    r10 = objInvoke;
                    xa1Var = gVar;
                    xa1Var.close();
                    th = null;
                    if (th != null) {
                        throw th;
                    }
                    if (z) {
                        iVar.f.b(null);
                    }
                    return r10;
                } catch (Throwable th2) {
                    th = th2;
                    xa1Var = gVar;
                    r11 = zH;
                    xa1Var.close();
                    throw th;
                }
            }
            if (i3 != 1) {
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            z = fileStorageConnection$readScope$1.Z$0;
            xa1Var = (xa1) fileStorageConnection$readScope$1.L$1;
            iVar = (i) fileStorageConnection$readScope$1.L$0;
            try {
                kotlin.b.b(r11);
                r10 = r11;
                try {
                    xa1Var.close();
                    th = null;
                } catch (Throwable th3) {
                    th = th3;
                }
                if (th != null) {
                    if (z) {
                        iVar.f.b(null);
                    }
                    return r10;
                }
                try {
                    throw th;
                } catch (Throwable th4) {
                    th = th4;
                    r11 = z;
                    this = iVar;
                }
            } catch (Throwable th5) {
                r11 = z ? 1 : 0;
                this = iVar;
                th = th5;
                try {
                    xa1Var.close();
                    throw th;
                } catch (Throwable th6) {
                    nd3.a(th, th6);
                    throw th;
                }
            }
        } catch (Throwable th7) {
            th = th7;
        }
        if (r11 != 0) {
            this.f.b(null);
        }
        throw th;
    }

    /* JADX WARN: Code duplicated, block: B:43:0x00dc A[Catch: all -> 0x0117, IOException -> 0x011a, TRY_ENTER, TryCatch #2 {IOException -> 0x011a, blocks: (B:43:0x00dc, B:45:0x00e2, B:47:0x00ea, B:51:0x00f6, B:52:0x0116, B:48:0x00ef, B:60:0x0126, B:67:0x0134, B:66:0x0131), top: B:83:0x0025 }] */
    /* JADX WARN: Code duplicated, block: B:45:0x00e2 A[Catch: all -> 0x0117, IOException -> 0x011a, TryCatch #2 {IOException -> 0x011a, blocks: (B:43:0x00dc, B:45:0x00e2, B:47:0x00ea, B:51:0x00f6, B:52:0x0116, B:48:0x00ef, B:60:0x0126, B:67:0x0134, B:66:0x0131), top: B:83:0x0025 }] */
    /* JADX WARN: Code duplicated, block: B:47:0x00ea A[Catch: all -> 0x0117, IOException -> 0x011a, TryCatch #2 {IOException -> 0x011a, blocks: (B:43:0x00dc, B:45:0x00e2, B:47:0x00ea, B:51:0x00f6, B:52:0x0116, B:48:0x00ef, B:60:0x0126, B:67:0x0134, B:66:0x0131), top: B:83:0x0025 }] */
    /* JADX WARN: Code duplicated, block: B:48:0x00ef A[Catch: all -> 0x0117, IOException -> 0x011a, TryCatch #2 {IOException -> 0x011a, blocks: (B:43:0x00dc, B:45:0x00e2, B:47:0x00ea, B:51:0x00f6, B:52:0x0116, B:48:0x00ef, B:60:0x0126, B:67:0x0134, B:66:0x0131), top: B:83:0x0025 }] */
    /* JADX WARN: Code duplicated, block: B:50:0x00f5  */
    /* JADX WARN: Code duplicated, block: B:51:0x00f6 A[Catch: all -> 0x0117, IOException -> 0x011a, TryCatch #2 {IOException -> 0x011a, blocks: (B:43:0x00dc, B:45:0x00e2, B:47:0x00ea, B:51:0x00f6, B:52:0x0116, B:48:0x00ef, B:60:0x0126, B:67:0x0134, B:66:0x0131), top: B:83:0x0025 }] */
    /* JADX WARN: Code duplicated, block: B:60:0x0126 A[Catch: all -> 0x0117, IOException -> 0x011a, TRY_ENTER, TRY_LEAVE, TryCatch #2 {IOException -> 0x011a, blocks: (B:43:0x00dc, B:45:0x00e2, B:47:0x00ea, B:51:0x00f6, B:52:0x0116, B:48:0x00ef, B:60:0x0126, B:67:0x0134, B:66:0x0131), top: B:83:0x0025 }] */
    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    /* JADX WARN: Instruction removed from duplicated block: B:51:0x00f6, please report this as an issue */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v11, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r10v17, types: [java.lang.StringBuilder] */
    /* JADX WARN: Type inference failed for: r10v19 */
    /* JADX WARN: Type inference failed for: r10v2 */
    /* JADX WARN: Type inference failed for: r10v20 */
    /* JADX WARN: Type inference failed for: r10v3 */
    /* JADX WARN: Type inference failed for: r10v4, types: [kotlinx.coroutines.sync.Mutex] */
    /* JADX WARN: Type inference failed for: r10v5 */
    /* JADX WARN: Type inference failed for: r10v6 */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v2 */
    /* JADX WARN: Type inference failed for: r2v3, types: [kotlinx.coroutines.sync.Mutex] */
    /* JADX WARN: Type inference failed for: r2v8 */
    /* JADX WARN: Type inference failed for: r3v1 */
    /* JADX WARN: Type inference failed for: r3v2, types: [java.io.File] */
    /* JADX WARN: Type inference failed for: r3v7, types: [java.io.File, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r9v11 */
    /* JADX WARN: Type inference failed for: r9v5 */
    /* JADX WARN: Type inference failed for: r9v6, types: [java.io.File, java.lang.Object] */
    public final Object b(Function2 function2, ContinuationImpl continuationImpl) throws Throwable {
        FileStorageConnection$writeScope$1 fileStorageConnection$writeScope$1;
        ?? r10;
        ?? file;
        j jVar;
        Throwable th;
        xa1 xa1Var;
        i iVar;
        ?? r2;
        ?? r9;
        File file2;
        boolean zRenameTo;
        if (continuationImpl instanceof FileStorageConnection$writeScope$1) {
            fileStorageConnection$writeScope$1 = (FileStorageConnection$writeScope$1) continuationImpl;
            int i2 = fileStorageConnection$writeScope$1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                fileStorageConnection$writeScope$1.label = i2 - Integer.MIN_VALUE;
            } else {
                fileStorageConnection$writeScope$1 = new FileStorageConnection$writeScope$1(this, continuationImpl);
            }
        } else {
            fileStorageConnection$writeScope$1 = new FileStorageConnection$writeScope$1(this, continuationImpl);
        }
        Object obj = fileStorageConnection$writeScope$1.result;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i3 = fileStorageConnection$writeScope$1.label;
        try {
            try {
                try {
                    try {
                        try {
                            if (i3 == 0) {
                                kotlin.b.b(obj);
                                if (this.e.get()) {
                                    j2b.h("StorageConnection has already been disposed.");
                                    return null;
                                }
                                File file3 = this.a;
                                File parentFile = file3.getCanonicalFile().getParentFile();
                                if (parentFile != null) {
                                    parentFile.mkdirs();
                                    if (!parentFile.isDirectory()) {
                                        ho3.h(y02.l(file3, "Unable to create parent directories of "));
                                        return null;
                                    }
                                }
                                fileStorageConnection$writeScope$1.L$0 = this;
                                fileStorageConnection$writeScope$1.L$1 = function2;
                                kotlinx.coroutines.sync.a aVar = this.f;
                                fileStorageConnection$writeScope$1.L$2 = aVar;
                                fileStorageConnection$writeScope$1.label = 1;
                                Object objA = aVar.a(fileStorageConnection$writeScope$1);
                                r10 = aVar;
                                if (objA != coroutine_suspended) {
                                }
                                return coroutine_suspended;
                            }
                            if (i3 != 1) {
                                if (i3 != 2) {
                                    j2b.h("call to 'resume' before 'invoke' with coroutine");
                                    return null;
                                }
                                xa1Var = (xa1) fileStorageConnection$writeScope$1.L$3;
                                File file4 = (File) fileStorageConnection$writeScope$1.L$2;
                                Mutex mutex = (Mutex) fileStorageConnection$writeScope$1.L$1;
                                iVar = (i) fileStorageConnection$writeScope$1.L$0;
                                try {
                                    kotlin.b.b(obj);
                                    r2 = mutex;
                                    r9 = file4;
                                    Unit unit = Unit.a;
                                    try {
                                        xa1Var.close();
                                        th = null;
                                    } catch (Throwable th2) {
                                        th = th2;
                                    }
                                    if (th == null) {
                                        throw th;
                                    }
                                    if (r9.exists()) {
                                        file2 = iVar.a;
                                        if (Build.VERSION.SDK_INT >= 26) {
                                            zRenameTo = ip.a(r9, file2);
                                        } else {
                                            zRenameTo = r9.renameTo(file2);
                                        }
                                        if (zRenameTo) {
                                            throw new IOException("Unable to rename " + r9 + " to " + iVar.a + ". This likely means that there are multiple instances of DataStore for this file. Ensure that you are only creating a single instance of datastore for this file.");
                                        }
                                    }
                                    Unit unit2 = Unit.a;
                                    r2.b(null);
                                    return Unit.a;
                                } catch (Throwable th3) {
                                    th = th3;
                                    try {
                                        xa1Var.close();
                                    } catch (Throwable th4) {
                                        nd3.a(th, th4);
                                    }
                                    throw th;
                                }
                            }
                            Mutex mutex2 = (Mutex) fileStorageConnection$writeScope$1.L$2;
                            function2 = (Function2) fileStorageConnection$writeScope$1.L$1;
                            i iVar2 = (i) fileStorageConnection$writeScope$1.L$0;
                            kotlin.b.b(obj);
                            r10 = mutex2;
                            this = iVar2;
                            fileStorageConnection$writeScope$1.L$0 = this;
                            fileStorageConnection$writeScope$1.L$1 = r10;
                            fileStorageConnection$writeScope$1.L$2 = file;
                            fileStorageConnection$writeScope$1.L$3 = jVar;
                            fileStorageConnection$writeScope$1.label = 2;
                            if (function2.invoke(jVar, fileStorageConnection$writeScope$1) != coroutine_suspended) {
                                iVar = this;
                                r2 = r10;
                                r9 = file;
                                xa1Var = jVar;
                                Unit unit3 = Unit.a;
                                xa1Var.close();
                                th = null;
                                if (th == null) {
                                    throw th;
                                }
                                if (r9.exists()) {
                                    file2 = iVar.a;
                                    if (Build.VERSION.SDK_INT >= 26) {
                                        zRenameTo = ip.a(r9, file2);
                                    } else {
                                        zRenameTo = r9.renameTo(file2);
                                    }
                                    if (zRenameTo) {
                                        throw new IOException("Unable to rename " + r9 + " to " + iVar.a + ". This likely means that there are multiple instances of DataStore for this file. Ensure that you are only creating a single instance of datastore for this file.");
                                    }
                                }
                                Unit unit4 = Unit.a;
                                r2.b(null);
                                return Unit.a;
                            }
                            return coroutine_suspended;
                        } catch (Throwable th5) {
                            th = th5;
                            xa1Var = jVar;
                            xa1Var.close();
                            throw th;
                        }
                        kc9 kc9Var = this.b;
                        kc9Var.getClass();
                        jVar = new j(file, kc9Var);
                    } catch (IOException e) {
                        e = e;
                        if (file.exists()) {
                            file.delete();
                        }
                        throw e;
                    }
                    file = new File(this.a.getAbsolutePath() + ".tmp");
                } catch (Throwable th6) {
                    th = th6;
                    r10.b(null);
                    throw th;
                }
            } catch (IOException e2) {
                e = e2;
                file = function2;
                r10 = coroutine_suspended;
            }
        } catch (Throwable th7) {
            th = th7;
            r10 = coroutine_suspended;
            r10.b(null);
            throw th;
        }
    }

    @Override // defpackage.xa1
    public final void close() {
        this.e.set(true);
        this.d.invoke();
    }
}
