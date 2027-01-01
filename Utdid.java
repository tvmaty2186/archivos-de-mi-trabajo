package com.aliyun.sls.android.core.utdid;

import android.content.Context;
import android.text.TextUtils;
import android.util.Base64;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import defpackage.jl5;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.io.RandomAccessFile;
import java.nio.channels.FileChannel;
import java.nio.channels.FileLock;
import java.util.UUID;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class Utdid {

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static class Holder {
        static final Utdid INSTANCE = new Utdid();

        private Holder() {
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static class Lock {
        private static FileChannel channel;
        private static FileLock lock;
        private static File lockFile;

        private Lock() {
        }

        public static synchronized void lock(Context context) {
            try {
                if (lockFile == null) {
                    lockFile = Storage.getInstance().getFile(context);
                }
                if (!lockFile.exists()) {
                    try {
                        lockFile.createNewFile();
                    } catch (IOException unused) {
                        return;
                    }
                }
                if (channel == null) {
                    try {
                        channel = new RandomAccessFile(lockFile, "rw").getChannel();
                    } catch (FileNotFoundException unused2) {
                        return;
                    }
                }
                try {
                    lock = channel.lock();
                } catch (IOException unused3) {
                }
            } catch (Throwable th) {
                throw th;
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static synchronized void unlock() {
            try {
                FileLock fileLock = lock;
                if (fileLock != null) {
                    try {
                        fileLock.release();
                    } catch (IOException unused) {
                    } finally {
                        lock = null;
                    }
                }
                FileChannel fileChannel = channel;
                if (fileChannel != null) {
                    try {
                        fileChannel.close();
                    } catch (IOException unused2) {
                    } finally {
                        channel = null;
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static class Storage {
        final String FILE_PATH;

        /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
        public static class Holder {
            static final Storage INSTANCE = new Storage();

            private Holder() {
            }
        }

        private Storage() {
            this.FILE_PATH = "/sls_android/files";
        }

        public static Storage getInstance() {
            return Holder.INSTANCE;
        }

        private String validUtdid(String str) {
            if (TextUtils.isEmpty(str)) {
                return "ffffffffffffffffffffffff";
            }
            return str.endsWith("\n") ? jl5.d(1, 0, str) : str;
        }

        public File getFile(Context context) {
            File file = new File(context.getFilesDir(), "/sls_android/files");
            if (!file.exists()) {
                file.mkdirs();
            }
            return new File(file, "unique");
        }

        public String getUtdid(Context context) {
            File file = getFile(context);
            if (!file.exists()) {
                return "";
            }
            try {
                BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(new FileInputStream(file)));
                String line = bufferedReader.readLine();
                bufferedReader.close();
                return validUtdid(line);
            } catch (IOException e) {
                e.printStackTrace();
                return "";
            }
        }

        public void setUtdid(Context context, String str) {
            try {
                OutputStreamWriter outputStreamWriter = new OutputStreamWriter(new FileOutputStream(getFile(context)), C.UTF8_NAME);
                outputStreamWriter.write(str);
                outputStreamWriter.close();
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
    }

    public static Utdid getInstance() {
        return Holder.INSTANCE;
    }

    /* JADX WARN: Unreachable blocks removed: 3, instructions: 3 */
    public synchronized String getUtdid(Context context) {
        String strEncodeToString;
        String utdid = Storage.getInstance().getUtdid(context);
        if (!TextUtils.isEmpty(utdid)) {
            return utdid;
        }
        try {
            Lock.lock(context);
            String[] strArrSplit = UUID.randomUUID().toString().split("-");
            strEncodeToString = Base64.encodeToString((strArrSplit[0] + strArrSplit[1] + strArrSplit[2]).getBytes(C.UTF8_NAME), 0);
            Storage.getInstance().setUtdid(context, strEncodeToString);
        } catch (Throwable unused) {
            strEncodeToString = "ffffffffffffffffffffffff";
        }
        Lock.unlock();
        return strEncodeToString;
    }

    public synchronized void setUtdid(Context context, String str) {
        if (context != null) {
            if (!TextUtils.isEmpty(str)) {
                try {
                    Lock.lock(context);
                    Storage.getInstance().setUtdid(context, str);
                } catch (Throwable unused) {
                }
                Lock.unlock();
            }
        }
    }

    private Utdid() {
    }
}
