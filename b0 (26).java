package com.facebook.soloader;

import android.content.Context;
import android.os.Parcel;
import android.util.Log;
import defpackage.ed6;
import defpackage.ho3;
import defpackage.ij6;
import defpackage.y02;
import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.io.SyncFailedException;
import java.util.Arrays;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public abstract class b0 extends e {
    public final Context d;

    public b0(Context context, String str, boolean z) {
        super(new File(ij6.q(new StringBuilder(), context.getApplicationInfo().dataDir, "/", str)), z ? 1 : 0);
        this.d = context;
    }

    public static void i(File file, byte b, boolean z) throws IOException {
        try {
            RandomAccessFile randomAccessFile = new RandomAccessFile(file, "rw");
            try {
                randomAccessFile.seek(0L);
                randomAccessFile.write(b);
                randomAccessFile.setLength(randomAccessFile.getFilePointer());
                if (z) {
                    randomAccessFile.getFD().sync();
                }
                randomAccessFile.close();
            } catch (Throwable th) {
                try {
                    randomAccessFile.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        } catch (SyncFailedException unused) {
        }
    }

    @Override // com.facebook.soloader.u
    public void d(int i2) throws IOException {
        File file = this.a;
        if (!file.mkdirs() && !file.isDirectory()) {
            ho3.h(y02.l(file, "cannot mkdir: "));
            return;
        }
        if (!file.canWrite() && !file.setWritable(true)) {
            ed6.g("error adding ", file.getCanonicalPath(), " write permission");
            return;
        }
        p pVar = null;
        try {
            try {
                p pVarD = v.d(file, new File(file, "dso_lock"));
                try {
                    Objects.toString(file);
                    q.e(2, "fb-UnpackingSoSource");
                    if (!file.canWrite() && !file.setWritable(true)) {
                        throw new IOException("error adding " + file.getCanonicalPath() + " write permission");
                    }
                    if (!h(pVarD, i2)) {
                        String str = "dso store is up-to-date: " + file;
                        if (q.e(4, "fb-UnpackingSoSource")) {
                            Log.i("fb-UnpackingSoSource", str);
                        }
                        pVar = pVarD;
                    }
                    if (pVar != null) {
                        Objects.toString(file);
                        q.e(2, "fb-UnpackingSoSource");
                        pVar.close();
                    } else {
                        Objects.toString(file);
                        q.e(2, "fb-UnpackingSoSource");
                    }
                    if (!file.canWrite() || file.setWritable(false)) {
                        return;
                    }
                    ed6.g("error removing ", file.getCanonicalPath(), " write permission");
                } catch (Throwable th) {
                    th = th;
                    pVar = pVarD;
                    if (pVar != null) {
                        Objects.toString(file);
                        q.e(2, "fb-UnpackingSoSource");
                        pVar.close();
                    } else {
                        Objects.toString(file);
                        q.e(2, "fb-UnpackingSoSource");
                    }
                    throw th;
                }
            } catch (Throwable th2) {
                if (!file.canWrite() || file.setWritable(false)) {
                    throw th2;
                }
                ed6.g("error removing ", file.getCanonicalPath(), " write permission");
            }
        } catch (Throwable th3) {
            th = th3;
        }
    }

    public byte[] e() {
        Parcel parcelObtain = Parcel.obtain();
        a0 a0VarG = g();
        try {
            z[] zVarArrD = a0VarG.d();
            parcelObtain.writeInt(zVarArrD.length);
            for (z zVar : zVarArrD) {
                parcelObtain.writeString(zVar.a);
                parcelObtain.writeString(zVar.b);
            }
            a0VarG.close();
            byte[] bArrMarshall = parcelObtain.marshall();
            parcelObtain.recycle();
            return bArrMarshall;
        } catch (Throwable th) {
            try {
                a0VarG.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    public z[] f() {
        a0 a0VarG = g();
        try {
            z[] zVarArrD = a0VarG.d();
            a0VarG.close();
            return zVarArrD;
        } catch (Throwable th) {
            try {
                a0VarG.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    public abstract a0 g();

    /* JADX WARN: Code duplicated, block: B:27:0x005f  */
    /* JADX WARN: Code duplicated, block: B:33:0x0074 A[Catch: all -> 0x007b, IOException -> 0x007e, TRY_LEAVE, TryCatch #7 {IOException -> 0x007e, blocks: (B:31:0x006e, B:33:0x0074), top: B:95:0x006e, outer: #6 }] */
    /* JADX WARN: Code duplicated, block: B:39:0x0088  */
    /* JADX WARN: Code duplicated, block: B:46:0x0096  */
    /* JADX WARN: Code duplicated, block: B:95:0x006e A[EXC_TOP_SPLITTER, SYNTHETIC] */
    public final boolean h(p pVar, int i2) throws IOException {
        byte b;
        boolean z;
        RandomAccessFile randomAccessFile;
        File file = this.a;
        File file2 = new File(file, "dso_state");
        byte[] bArrE = e();
        if ((i2 & 2) != 0) {
            b = 0;
        } else {
            try {
                RandomAccessFile randomAccessFile2 = new RandomAccessFile(new File(file, "dso_deps"), "rw");
                try {
                    if (randomAccessFile2.length() != 0) {
                        int length = (int) randomAccessFile2.length();
                        byte[] bArr = new byte[length];
                        if (randomAccessFile2.read(bArr) != length) {
                            q.e(2, "fb-UnpackingSoSource");
                        } else {
                            z = !Arrays.equals(bArr, bArrE);
                            randomAccessFile2.close();
                        }
                        if (z) {
                            b = 0;
                        } else {
                            randomAccessFile = new RandomAccessFile(file2, "rw");
                            try {
                                if (randomAccessFile.length() == 1) {
                                    try {
                                        b = randomAccessFile.readByte();
                                        if (b == 1) {
                                            Objects.toString(file);
                                            q.e(2, "fb-UnpackingSoSource");
                                        } else {
                                            b = 0;
                                        }
                                    } catch (IOException e) {
                                        Objects.toString(file);
                                        e.getMessage();
                                        q.e(2, "fb-UnpackingSoSource");
                                    }
                                } else {
                                    b = 0;
                                }
                                randomAccessFile.close();
                            } catch (Throwable th) {
                                try {
                                    randomAccessFile.close();
                                    throw th;
                                } catch (Throwable th2) {
                                    th.addSuppressed(th2);
                                    throw th;
                                }
                            }
                        }
                    }
                    randomAccessFile2.close();
                } catch (Throwable th3) {
                    try {
                        randomAccessFile2.close();
                        throw th3;
                    } catch (Throwable th4) {
                        th3.addSuppressed(th4);
                        throw th3;
                    }
                }
            } catch (IOException unused) {
            }
            z = true;
            if (z) {
                randomAccessFile = new RandomAccessFile(file2, "rw");
                if (randomAccessFile.length() == 1) {
                    b = randomAccessFile.readByte();
                    if (b == 1) {
                        Objects.toString(file);
                        q.e(2, "fb-UnpackingSoSource");
                    } else {
                        b = 0;
                    }
                } else {
                    b = 0;
                }
                randomAccessFile.close();
            } else {
                b = 0;
            }
        }
        if (b == 1) {
            return false;
        }
        boolean z2 = (i2 & 4) == 0;
        q.e(2, "fb-UnpackingSoSource");
        i(file2, (byte) 0, z2);
        File[] fileArrListFiles = file.listFiles(new x());
        if (fileArrListFiles == null) {
            ho3.h(y02.l(file, "unable to list directory "));
            return false;
        }
        for (File file3 : fileArrListFiles) {
            Objects.toString(file3);
            q.e(2, "fb-UnpackingSoSource");
            v.b(file3);
        }
        a0 a0VarG = g();
        try {
            a0VarG.h(file);
            a0VarG.close();
            RandomAccessFile randomAccessFile3 = new RandomAccessFile(new File(file, "dso_deps"), "rw");
            try {
                randomAccessFile3.write(bArrE);
                randomAccessFile3.setLength(randomAccessFile3.getFilePointer());
                randomAccessFile3.close();
                y yVar = new y(this, z2, file2, pVar);
                if ((i2 & 1) != 0) {
                    new Thread(yVar, "SoSync:" + file.getName()).start();
                } else {
                    yVar.run();
                }
                return true;
            } catch (Throwable th5) {
                try {
                    randomAccessFile3.close();
                    throw th5;
                } catch (Throwable th6) {
                    th5.addSuppressed(th6);
                    throw th5;
                }
            }
        } catch (Throwable th7) {
            try {
                a0VarG.close();
                throw th7;
            } catch (Throwable th8) {
                th7.addSuppressed(th8);
                throw th7;
            }
        }
    }
}
