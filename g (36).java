package androidx.datastore.core;

import defpackage.j2b;
import defpackage.kc9;
import defpackage.l8c;
import defpackage.lm8;
import defpackage.m55;
import java.io.Closeable;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public class g implements lm8 {
    public final File a;
    public final kc9 b;
    public final AtomicBoolean c;

    public g(File file, kc9 kc9Var) {
        kc9Var.getClass();
        this.a = file;
        this.b = kc9Var;
        this.c = new AtomicBoolean(false);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0, types: [int] */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v11, types: [androidx.datastore.core.g] */
    /* JADX WARN: Type inference failed for: r2v5 */
    /* JADX WARN: Type inference failed for: r2v9 */
    /* JADX WARN: Type inference failed for: r7v0, types: [androidx.datastore.core.g, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v1 */
    /* JADX WARN: Type inference failed for: r7v2, types: [androidx.datastore.core.g] */
    public static Object a(g gVar, ContinuationImpl continuationImpl) {
        FileReadScope$readData$1 fileReadScope$readData$1;
        Throwable th;
        Closeable closeable;
        Closeable closeable2;
        Throwable th2;
        if (continuationImpl instanceof FileReadScope$readData$1) {
            fileReadScope$readData$1 = (FileReadScope$readData$1) continuationImpl;
            int i2 = fileReadScope$readData$1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                fileReadScope$readData$1.label = i2 - Integer.MIN_VALUE;
            } else {
                fileReadScope$readData$1 = new FileReadScope$readData$1(gVar, continuationImpl);
            }
        } else {
            fileReadScope$readData$1 = new FileReadScope$readData$1(gVar, continuationImpl);
        }
        Object obj = fileReadScope$readData$1.result;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        ?? r2 = fileReadScope$readData$1.label;
        try {
            if (r2 != 0) {
                if (r2 == 1) {
                    closeable2 = (Closeable) fileReadScope$readData$1.L$1;
                    r2 = (g) fileReadScope$readData$1.L$0;
                    try {
                        kotlin.b.b(obj);
                        l8c.b(closeable2, null);
                        return obj;
                    } catch (Throwable th3) {
                        th2 = th3;
                        try {
                            throw th2;
                        } catch (Throwable th4) {
                            l8c.b(closeable2, th2);
                            throw th4;
                        }
                    }
                }
                if (r2 != 2) {
                    j2b.h("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                closeable = (Closeable) fileReadScope$readData$1.L$0;
                try {
                    kotlin.b.b(obj);
                    l8c.b(closeable, null);
                    return obj;
                } catch (Throwable th5) {
                    th = th5;
                    try {
                        throw th;
                    } catch (Throwable th6) {
                        l8c.b(closeable, th);
                        throw th6;
                    }
                }
            }
            kotlin.b.b(obj);
            if (gVar.c.get()) {
                j2b.h("This scope has already been closed.");
                return null;
            }
            try {
                FileInputStream fileInputStream = new FileInputStream(gVar.a);
                try {
                    kc9 kc9Var = gVar.b;
                    fileReadScope$readData$1.L$0 = gVar;
                    fileReadScope$readData$1.L$1 = fileInputStream;
                    fileReadScope$readData$1.label = 1;
                    Object from = kc9Var.readFrom(fileInputStream, fileReadScope$readData$1);
                    if (from != coroutine_suspended) {
                        closeable2 = fileInputStream;
                        obj = from;
                        l8c.b(closeable2, null);
                        return obj;
                    }
                    return coroutine_suspended;
                } catch (Throwable th7) {
                    r2 = gVar;
                    closeable2 = fileInputStream;
                    th2 = th7;
                    throw th2;
                }
            } catch (FileNotFoundException unused) {
                File file = gVar.a;
                kc9 kc9Var2 = gVar.b;
                if (!file.exists()) {
                    return kc9Var2.getDefaultValue();
                }
                FileInputStream fileInputStream2 = new FileInputStream(gVar.a);
                try {
                    fileReadScope$readData$1.L$0 = fileInputStream2;
                    fileReadScope$readData$1.L$1 = null;
                    fileReadScope$readData$1.label = 2;
                    Object from2 = kc9Var2.readFrom(fileInputStream2, fileReadScope$readData$1);
                    if (from2 != coroutine_suspended) {
                        obj = from2;
                        closeable = fileInputStream2;
                        l8c.b(closeable, null);
                        return obj;
                    }
                } catch (Throwable th8) {
                    th = th8;
                    closeable = fileInputStream2;
                    throw th;
                }
            }
        } catch (FileNotFoundException unused2) {
            gVar = r2;
        }
    }

    @Override // defpackage.xa1
    public final void close() {
        this.c.set(true);
    }
}
