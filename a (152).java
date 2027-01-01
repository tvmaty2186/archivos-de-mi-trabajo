package androidx.multidex;

import android.content.SharedPreferences;
import android.util.Log;
import defpackage.dv9;
import defpackage.ed6;
import defpackage.ij6;
import defpackage.j2b;
import defpackage.mr0;
import defpackage.w34;
import defpackage.wp6;
import java.io.BufferedOutputStream;
import java.io.Closeable;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.RandomAccessFile;
import java.nio.channels.FileChannel;
import java.nio.channels.FileLock;
import java.util.ArrayList;
import java.util.zip.CRC32;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;
import java.util.zip.ZipOutputStream;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class a implements Closeable {
    public final File a;
    public final long b;
    public final File c;
    public final RandomAccessFile d;
    public final FileChannel e;
    public final FileLock f;

    public a(File file, File file2) throws Throwable {
        Log.i("MultiDex", "MultiDexExtractor(" + file.getPath() + ", " + file2.getPath() + ")");
        this.a = file;
        this.c = file2;
        this.b = b(file);
        File file3 = new File(file2, "MultiDex.lock");
        RandomAccessFile randomAccessFile = new RandomAccessFile(file3, "rw");
        this.d = randomAccessFile;
        try {
            try {
                FileChannel channel = randomAccessFile.getChannel();
                this.e = channel;
                try {
                    Log.i("MultiDex", "Blocking on lock " + file3.getPath());
                    this.f = channel.lock();
                    Log.i("MultiDex", file3.getPath() + " locked");
                } catch (IOException e) {
                    e = e;
                    try {
                        this.e.close();
                    } catch (IOException unused) {
                    }
                    throw e;
                } catch (Error e2) {
                    e = e2;
                    this.e.close();
                    throw e;
                } catch (RuntimeException e3) {
                    e = e3;
                    this.e.close();
                    throw e;
                }
            } catch (IOException e4) {
                e = e4;
                try {
                    this.d.close();
                } catch (IOException unused2) {
                }
                throw e;
            }
        } catch (Error e5) {
            e = e5;
            this.d.close();
            throw e;
        } catch (RuntimeException e6) {
            e = e6;
            this.d.close();
            throw e;
        }
    }

    public static void a(File file, String str, ZipEntry zipEntry, ZipFile zipFile) throws IOException {
        InputStream inputStream = zipFile.getInputStream(zipEntry);
        File fileCreateTempFile = File.createTempFile("tmp-".concat(str), ".zip", file.getParentFile());
        Log.i("MultiDex", "Extracting " + fileCreateTempFile.getPath());
        try {
            ZipOutputStream zipOutputStream = new ZipOutputStream(new BufferedOutputStream(new FileOutputStream(fileCreateTempFile)));
            try {
                ZipEntry zipEntry2 = new ZipEntry("classes.dex");
                zipEntry2.setTime(zipEntry.getTime());
                zipOutputStream.putNextEntry(zipEntry2);
                byte[] bArr = new byte[16384];
                for (int i2 = inputStream.read(bArr); i2 != -1; i2 = inputStream.read(bArr)) {
                    zipOutputStream.write(bArr, 0, i2);
                }
                zipOutputStream.closeEntry();
                zipOutputStream.close();
                if (!fileCreateTempFile.setReadOnly()) {
                    throw new IOException("Failed to mark readonly \"" + fileCreateTempFile.getAbsolutePath() + "\" (tmp of \"" + file.getAbsolutePath() + "\")");
                }
                Log.i("MultiDex", "Renaming to " + file.getPath());
                if (fileCreateTempFile.renameTo(file)) {
                    try {
                        inputStream.close();
                    } catch (IOException unused) {
                    }
                    fileCreateTempFile.delete();
                    return;
                }
                throw new IOException("Failed to rename \"" + fileCreateTempFile.getAbsolutePath() + "\" to \"" + file.getAbsolutePath() + "\"");
            } catch (Throwable th) {
                zipOutputStream.close();
                throw th;
            }
        } catch (Throwable th2) {
            try {
                inputStream.close();
            } catch (IOException unused2) {
            }
            fileCreateTempFile.delete();
            throw th2;
        }
    }

    public static long b(File file) throws IOException {
        RandomAccessFile randomAccessFile = new RandomAccessFile(file, "r");
        try {
            mr0 mr0VarS = w34.s(randomAccessFile);
            CRC32 crc32 = new CRC32();
            long j = mr0VarS.b;
            randomAccessFile.seek(mr0VarS.a);
            byte[] bArr = new byte[16384];
            int i2 = randomAccessFile.read(bArr, 0, (int) Math.min(16384L, j));
            while (i2 != -1) {
                crc32.update(bArr, 0, i2);
                j -= (long) i2;
                if (j == 0) {
                    break;
                }
                i2 = randomAccessFile.read(bArr, 0, (int) Math.min(16384L, j));
            }
            long value = crc32.getValue();
            randomAccessFile.close();
            return value == -1 ? value - 1 : value;
        } catch (Throwable th) {
            randomAccessFile.close();
            throw th;
        }
    }

    public static void i(MultiDexApplication multiDexApplication, long j, long j2, ArrayList arrayList) {
        SharedPreferences.Editor editorEdit = multiDexApplication.getSharedPreferences("multidex.version", 4).edit();
        editorEdit.putLong("timestamp", j);
        editorEdit.putLong("crc", j2);
        editorEdit.putInt("dex.number", arrayList.size() + 1);
        int size = arrayList.size();
        int i2 = 2;
        int i3 = 0;
        while (i3 < size) {
            Object obj = arrayList.get(i3);
            i3++;
            MultiDexExtractor$ExtractedDex multiDexExtractor$ExtractedDex = (MultiDexExtractor$ExtractedDex) obj;
            editorEdit.putLong(dv9.h("dex.crc.", i2), multiDexExtractor$ExtractedDex.crc);
            editorEdit.putLong("dex.time." + i2, multiDexExtractor$ExtractedDex.lastModified());
            i2++;
        }
        editorEdit.commit();
    }

    /* JADX WARN: Code duplicated, block: B:21:0x007b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:22:0x007d  */
    /* JADX WARN: Code duplicated, block: B:23:0x0083  */
    /* JADX WARN: Code duplicated, block: B:26:0x0094  */
    public final ArrayList c(MultiDexApplication multiDexApplication, boolean z) {
        ArrayList arrayListH;
        long jLastModified;
        ArrayList arrayListD;
        StringBuilder sb = new StringBuilder("MultiDexExtractor.load(");
        File file = this.a;
        sb.append(file.getPath());
        sb.append(", ");
        sb.append(z);
        sb.append(", )");
        Log.i("MultiDex", sb.toString());
        if (!this.f.isValid()) {
            j2b.h("MultiDexExtractor was closed");
            return null;
        }
        if (z) {
            if (z) {
                Log.i("MultiDex", "Forced extraction must be performed.");
            } else {
                Log.i("MultiDex", "Detected that extraction must be performed.");
            }
            arrayListH = h();
            jLastModified = file.lastModified();
            if (jLastModified == -1) {
                jLastModified--;
            }
            i(multiDexApplication, jLastModified, this.b, arrayListH);
            arrayListD = arrayListH;
        } else {
            SharedPreferences sharedPreferences = multiDexApplication.getSharedPreferences("multidex.version", 4);
            long j = sharedPreferences.getLong("timestamp", -1L);
            long jLastModified2 = file.lastModified();
            if (jLastModified2 == -1) {
                jLastModified2--;
            }
            if (j == jLastModified2 && sharedPreferences.getLong("crc", -1L) == this.b) {
                try {
                    arrayListD = d(multiDexApplication);
                } catch (IOException unused) {
                    arrayListH = h();
                    long jLastModified3 = file.lastModified();
                    if (jLastModified3 == -1) {
                        jLastModified3--;
                    }
                    i(multiDexApplication, jLastModified3, this.b, arrayListH);
                    arrayListD = arrayListH;
                }
            } else {
                if (z) {
                    Log.i("MultiDex", "Forced extraction must be performed.");
                } else {
                    Log.i("MultiDex", "Detected that extraction must be performed.");
                }
                arrayListH = h();
                jLastModified = file.lastModified();
                if (jLastModified == -1) {
                    jLastModified--;
                }
                i(multiDexApplication, jLastModified, this.b, arrayListH);
            }
            arrayListD = arrayListH;
        }
        Log.i("MultiDex", "load found " + arrayListD.size() + " secondary dex files");
        return arrayListD;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        this.f.release();
        this.e.close();
        this.d.close();
    }

    public final ArrayList d(MultiDexApplication multiDexApplication) throws IOException {
        Log.i("MultiDex", "loading existing secondary dex files");
        String str = this.a.getName() + ".classes";
        SharedPreferences sharedPreferences = multiDexApplication.getSharedPreferences("multidex.version", 4);
        int i2 = sharedPreferences.getInt("dex.number", 1);
        ArrayList arrayList = new ArrayList(i2 - 1);
        for (int i3 = 2; i3 <= i2; i3++) {
            MultiDexExtractor$ExtractedDex multiDexExtractor$ExtractedDex = new MultiDexExtractor$ExtractedDex(this.c, str + i3 + ".zip");
            if (!multiDexExtractor$ExtractedDex.isFile()) {
                ed6.g("Missing extracted secondary dex file '", multiDexExtractor$ExtractedDex.getPath(), "'");
                return null;
            }
            multiDexExtractor$ExtractedDex.crc = b(multiDexExtractor$ExtractedDex);
            long j = sharedPreferences.getLong("dex.crc." + i3, -1L);
            long j2 = sharedPreferences.getLong("dex.time." + i3, -1L);
            long jLastModified = multiDexExtractor$ExtractedDex.lastModified();
            if (j2 != jLastModified || j != multiDexExtractor$ExtractedDex.crc) {
                StringBuilder sb = new StringBuilder("Invalid extracted dex: ");
                sb.append(multiDexExtractor$ExtractedDex);
                sb.append(" (key \"\"), expected modification time: ");
                sb.append(j2);
                ij6.y(sb, jLastModified, ", modification time: ", ", expected crc: ");
                sb.append(j);
                sb.append(", file crc: ");
                sb.append(multiDexExtractor$ExtractedDex.crc);
                throw new IOException(sb.toString());
            }
            arrayList.add(multiDexExtractor$ExtractedDex);
        }
        return arrayList;
    }

    public final ArrayList h() {
        StringBuilder sb = new StringBuilder();
        File file = this.a;
        sb.append(file.getName());
        sb.append(".classes");
        String string = sb.toString();
        wp6 wp6Var = new wp6();
        File file2 = this.c;
        File[] fileArrListFiles = file2.listFiles(wp6Var);
        if (fileArrListFiles == null) {
            file2.getPath();
        } else {
            for (File file3 : fileArrListFiles) {
                Log.i("MultiDex", "Trying to delete old file " + file3.getPath() + " of size " + file3.length());
                if (file3.delete()) {
                    Log.i("MultiDex", "Deleted old file " + file3.getPath());
                } else {
                    file3.getPath();
                }
            }
        }
        ArrayList arrayList = new ArrayList();
        ZipFile zipFile = new ZipFile(file);
        try {
            StringBuilder sb2 = new StringBuilder();
            sb2.append("classes");
            int i2 = 2;
            sb2.append(2);
            sb2.append(".dex");
            ZipEntry entry = zipFile.getEntry(sb2.toString());
            while (entry != null) {
                MultiDexExtractor$ExtractedDex multiDexExtractor$ExtractedDex = new MultiDexExtractor$ExtractedDex(file2, string + i2 + ".zip");
                arrayList.add(multiDexExtractor$ExtractedDex);
                Log.i("MultiDex", "Extraction is needed for file " + multiDexExtractor$ExtractedDex);
                int i3 = 0;
                boolean z = false;
                while (i3 < 3 && !z) {
                    i3++;
                    a(multiDexExtractor$ExtractedDex, string, entry, zipFile);
                    try {
                        multiDexExtractor$ExtractedDex.crc = b(multiDexExtractor$ExtractedDex);
                        z = true;
                    } catch (IOException unused) {
                        multiDexExtractor$ExtractedDex.getAbsolutePath();
                        z = false;
                    }
                    StringBuilder sb3 = new StringBuilder();
                    sb3.append("Extraction ");
                    sb3.append(z ? "succeeded" : "failed");
                    sb3.append(" '");
                    sb3.append(multiDexExtractor$ExtractedDex.getAbsolutePath());
                    sb3.append("': length ");
                    sb3.append(multiDexExtractor$ExtractedDex.length());
                    sb3.append(" - crc: ");
                    sb3.append(multiDexExtractor$ExtractedDex.crc);
                    Log.i("MultiDex", sb3.toString());
                    if (!z) {
                        multiDexExtractor$ExtractedDex.delete();
                        if (multiDexExtractor$ExtractedDex.exists()) {
                            multiDexExtractor$ExtractedDex.getPath();
                        }
                    }
                }
                if (!z) {
                    throw new IOException("Could not create zip file " + multiDexExtractor$ExtractedDex.getAbsolutePath() + " for secondary dex (" + i2 + ")");
                }
                i2++;
                entry = zipFile.getEntry("classes" + i2 + ".dex");
            }
            try {
                zipFile.close();
            } catch (IOException unused2) {
            }
            return arrayList;
        } catch (Throwable th) {
            try {
                zipFile.close();
            } catch (IOException unused3) {
            }
            throw th;
        }
    }
}
