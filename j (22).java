package androidx.datastore.core;

import defpackage.gwb;
import defpackage.ira;
import defpackage.j2b;
import defpackage.kc9;
import defpackage.l8c;
import defpackage.m55;
import java.io.Closeable;
import java.io.FileOutputStream;
import kotlin.Unit;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public final class j extends g implements gwb {
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object b(Object obj, ContinuationImpl continuationImpl) {
        FileWriteScope$writeData$1 fileWriteScope$writeData$1;
        Closeable closeable;
        FileOutputStream fileOutputStream;
        if (continuationImpl instanceof FileWriteScope$writeData$1) {
            fileWriteScope$writeData$1 = (FileWriteScope$writeData$1) continuationImpl;
            int i2 = fileWriteScope$writeData$1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                fileWriteScope$writeData$1.label = i2 - Integer.MIN_VALUE;
            } else {
                fileWriteScope$writeData$1 = new FileWriteScope$writeData$1(this, continuationImpl);
            }
        } else {
            fileWriteScope$writeData$1 = new FileWriteScope$writeData$1(this, continuationImpl);
        }
        Object obj2 = fileWriteScope$writeData$1.result;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i3 = fileWriteScope$writeData$1.label;
        if (i3 == 0) {
            kotlin.b.b(obj2);
            if (this.c.get()) {
                j2b.h("This scope has already been closed.");
                return null;
            }
            FileOutputStream fileOutputStream2 = new FileOutputStream(this.a);
            try {
                kc9 kc9Var = this.b;
                ira iraVar = new ira(fileOutputStream2);
                fileWriteScope$writeData$1.L$0 = fileOutputStream2;
                fileWriteScope$writeData$1.L$1 = fileOutputStream2;
                fileWriteScope$writeData$1.label = 1;
                if (kc9Var.writeTo(obj, iraVar, fileWriteScope$writeData$1) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                fileOutputStream = fileOutputStream2;
                closeable = fileOutputStream;
            } catch (Throwable th) {
                th = th;
                closeable = fileOutputStream2;
                throw th;
            }
        } else {
            if (i3 != 1) {
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            fileOutputStream = (FileOutputStream) fileWriteScope$writeData$1.L$1;
            closeable = (Closeable) fileWriteScope$writeData$1.L$0;
            try {
                kotlin.b.b(obj2);
            } catch (Throwable th2) {
                th = th2;
                try {
                    throw th;
                } catch (Throwable th3) {
                    l8c.b(closeable, th);
                    throw th3;
                }
            }
        }
        fileOutputStream.getFD().sync();
        Unit unit = Unit.a;
        l8c.b(closeable, null);
        return Unit.a;
    }
}
