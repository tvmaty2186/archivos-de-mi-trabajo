package defpackage;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.io.RandomAccessFile;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Logger;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public class al5 extends fm3 {
    @Override // defpackage.fm3
    public final im9 a(ul7 ul7Var) {
        ul7Var.getClass();
        File file = ul7Var.toFile();
        Logger logger = qd7.a;
        return sa2.P(new FileOutputStream(file, true));
    }

    @Override // defpackage.fm3
    public void b(ul7 ul7Var, ul7 ul7Var2) throws IOException {
        ul7Var.getClass();
        ul7Var2.getClass();
        if (ul7Var.toFile().renameTo(ul7Var2.toFile())) {
            return;
        }
        kd4.h("failed to move ", ul7Var, ul7Var2);
    }

    @Override // defpackage.fm3
    public final void c(ul7 ul7Var) throws IOException {
        if (ul7Var.toFile().mkdir()) {
            return;
        }
        ef2 ef2VarI = i(ul7Var);
        if (ef2VarI == null || !ef2VarI.c) {
            j2b.g(ul7Var, "failed to create directory: ");
        }
    }

    @Override // defpackage.fm3
    public final void d(ul7 ul7Var) throws IOException {
        ul7Var.getClass();
        if (Thread.interrupted()) {
            throw new InterruptedIOException("interrupted");
        }
        File file = ul7Var.toFile();
        if (file.delete() || !file.exists()) {
            return;
        }
        j2b.g(ul7Var, "failed to delete ");
    }

    @Override // defpackage.fm3
    public final List g(ul7 ul7Var) throws IOException {
        File file = ul7Var.toFile();
        String[] list = file.list();
        if (list == null) {
            if (file.exists()) {
                j2b.g(ul7Var, "failed to list ");
                return null;
            }
            m53.h(ul7Var, "no such file: ");
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (String str : list) {
            str.getClass();
            arrayList.add(ul7Var.e(str));
        }
        gd1.q(arrayList);
        return arrayList;
    }

    @Override // defpackage.fm3
    public ef2 i(ul7 ul7Var) {
        ul7Var.getClass();
        File file = ul7Var.toFile();
        boolean zIsFile = file.isFile();
        boolean zIsDirectory = file.isDirectory();
        long jLastModified = file.lastModified();
        long length = file.length();
        if (!zIsFile && !zIsDirectory && jLastModified == 0 && length == 0 && !file.exists()) {
            return null;
        }
        return new ef2(zIsFile, zIsDirectory, null, Long.valueOf(length), null, Long.valueOf(jLastModified), null);
    }

    @Override // defpackage.fm3
    public final zk5 j(ul7 ul7Var) {
        return new zk5(new RandomAccessFile(ul7Var.toFile(), "r"));
    }

    @Override // defpackage.fm3
    public final im9 k(ul7 ul7Var) {
        ul7Var.getClass();
        return sa2.R(ul7Var.toFile());
    }

    @Override // defpackage.fm3
    public final fq9 l(ul7 ul7Var) {
        ul7Var.getClass();
        return sa2.S(ul7Var.toFile());
    }

    public String toString() {
        return "JvmSystemFileSystem";
    }
}
