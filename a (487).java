package com.facebook.cache.disk;

import com.facebook.cache.common.CacheErrorLogger$CacheErrorCategory;
import com.facebook.common.file.FileUtils$ParentDirNotFoundException;
import com.facebook.common.file.FileUtils$RenameException;
import defpackage.ib9;
import defpackage.ij6;
import defpackage.it0;
import defpackage.j;
import defpackage.jt1;
import defpackage.n39;
import defpackage.o83;
import defpackage.ou0;
import defpackage.p57;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public final class a {
    public final String a;
    public final File b;
    public final /* synthetic */ ou0 c;

    public a(ou0 ou0Var, String str, File file) {
        this.c = ou0Var;
        this.a = str;
        this.b = file;
    }

    public final com.facebook.binaryresource.a a() throws FileUtils$RenameException {
        ou0 ou0Var = this.c;
        ((ib9) ou0Var.e).getClass();
        long jCurrentTimeMillis = System.currentTimeMillis();
        File fileJ = ou0Var.j(this.a);
        try {
            n39.B(this.b, fileJ);
            if (fileJ.exists()) {
                fileJ.setLastModified(jCurrentTimeMillis);
            }
            return new com.facebook.binaryresource.a(fileJ);
        } catch (FileUtils$RenameException e) {
            Throwable cause = e.getCause();
            if (cause == null || (cause instanceof FileUtils$ParentDirNotFoundException) || (cause instanceof FileNotFoundException)) {
                CacheErrorLogger$CacheErrorCategory cacheErrorLogger$CacheErrorCategory = CacheErrorLogger$CacheErrorCategory.READ_DECODE;
            } else {
                CacheErrorLogger$CacheErrorCategory cacheErrorLogger$CacheErrorCategory2 = CacheErrorLogger$CacheErrorCategory.READ_DECODE;
            }
            ((p57) ou0Var.d).getClass();
            throw e;
        }
    }

    public final void b(j jVar) throws IOException {
        File file = this.b;
        try {
            FileOutputStream fileOutputStream = new FileOutputStream(file);
            try {
                jt1 jt1Var = new jt1(fileOutputStream);
                jt1Var.a = 0L;
                o83 o83Var = (o83) jVar.b;
                it0 it0Var = (it0) jVar.c;
                o83Var.getClass();
                InputStream inputStreamH = o83Var.h();
                if (inputStreamH == null) {
                    throw new IllegalStateException("Required value was null.");
                }
                it0Var.c.n(inputStreamH, jt1Var);
                jt1Var.flush();
                final long j = jt1Var.a;
                fileOutputStream.close();
                if (file.length() == j) {
                    return;
                }
                final long length = file.length();
                throw new IOException(j, length) { // from class: com.facebook.cache.disk.DefaultDiskStorage$IncompleteFileException
                    /* JADX WARN: Illegal instructions before constructor call */
                    {
                        StringBuilder sbR = ij6.r(j, "File was not written completely. Expected: ", ", found: ");
                        sbR.append(length);
                        super(sbR.toString());
                    }
                };
            } catch (Throwable th) {
                fileOutputStream.close();
                throw th;
            }
        } catch (FileNotFoundException e) {
            p57 p57Var = (p57) this.c.d;
            CacheErrorLogger$CacheErrorCategory cacheErrorLogger$CacheErrorCategory = CacheErrorLogger$CacheErrorCategory.READ_DECODE;
            p57Var.getClass();
            throw e;
        }
    }
}
