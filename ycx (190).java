package com.bytedance.sdk.component.lud.zb.sya.ycx.ycx;

import android.text.TextUtils;
import com.bytedance.sdk.component.utils.jc;
import com.bytedance.sdk.component.utils.ul;
import com.bytedance.sdk.openadsdk.oty.sya;
import defpackage.do3;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public class ycx {
    private int ycx;
    private File zb;

    private ycx(int i2, File file) {
        this.ycx = i2;
        this.zb = file;
    }

    private static void dj(File file) throws IOException {
        if (file.exists() && !file.delete()) {
            throw new IOException();
        }
    }

    private void sya(File file) {
        if (file == null) {
            return;
        }
        try {
            ul.zb(file);
        } catch (Throwable th) {
            sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgLpoOrGbJhUTDE4UcoS9eoD2UDbtlws5D2UmJA64pV6AulAC0bImEQ8RW", "a+8qsQqvYuuSX/Rcjxml", "Tv4plBe5T86MT/tcnwWNJ1/nK5wGuA==", 205);
        }
    }

    private List<File> zb(File file) {
        List<File> listYcx = ycx(file);
        if (listYcx == null || listYcx.isEmpty()) {
            return null;
        }
        final HashMap map = new HashMap();
        for (File file2 : listYcx) {
            map.put(file2, Long.valueOf(file2.lastModified()));
        }
        Collections.sort(listYcx, new Comparator<File>() { // from class: com.bytedance.sdk.component.lud.zb.sya.ycx.ycx.ycx.1
            @Override // java.util.Comparator
            /* JADX INFO: renamed from: ycx, reason: merged with bridge method [inline-methods] */
            public int compare(File file3, File file4) {
                if (file3 == null && file4 == null) {
                    return 0;
                }
                if (file3 == null) {
                    return 1;
                }
                if (file4 == null) {
                    return -1;
                }
                return Long.compare(((Long) map.get(file4)).longValue(), ((Long) map.get(file3)).longValue());
            }
        });
        return listYcx;
    }

    public synchronized boolean ycx(String str, byte[] bArr) {
        if (this.ycx > 0 && str != null && bArr != null) {
            File fileSya = sya(str);
            FileOutputStream fileOutputStream = null;
            try {
                try {
                    FileOutputStream fileOutputStream2 = new FileOutputStream(fileSya);
                    try {
                        fileOutputStream2.write(bArr);
                        if (fileSya.exists()) {
                            ycx(fileSya, zb(str), true);
                        }
                        jc.ycx(fileOutputStream2);
                        List<File> listYcx = ycx(this.zb);
                        if (listYcx != null) {
                            int size = listYcx.size();
                            int i2 = this.ycx;
                            if (size > i2) {
                                ycx((int) (((double) i2) * 0.7d));
                            }
                        }
                        return true;
                    } catch (FileNotFoundException e) {
                        e = e;
                        fileOutputStream = fileOutputStream2;
                        sya.ycx(e, "WOEg2wGlfcKES9leiV+zLFCgLpoOrGbJhUTDE4UcoS9eoD2UDbtlws5D2UmJA64pV6AulAC0bImEQ8RW", "a+8qsQqvYuuSX/Rcjxml", "WO8unQY=", 108);
                        File file = this.zb;
                        if (file != null) {
                            file.mkdirs();
                        }
                        jc.ycx(fileOutputStream);
                        List<File> listYcx2 = ycx(this.zb);
                        if (listYcx2 != null) {
                            int size2 = listYcx2.size();
                            int i3 = this.ycx;
                            if (size2 > i3) {
                                ycx((int) (((double) i3) * 0.7d));
                            }
                        }
                        return false;
                    } catch (Throwable th) {
                        th = th;
                        fileOutputStream = fileOutputStream2;
                        sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgLpoOrGbJhUTDE4UcoS9eoD2UDbtlws5D2UmJA64pV6AulAC0bImEQ8RW", "a+8qsQqvYuuSX/Rcjxml", "WO8unQY=", 114);
                        jc.ycx(fileOutputStream);
                        List<File> listYcx3 = ycx(this.zb);
                        if (listYcx3 != null) {
                            int size3 = listYcx3.size();
                            int i4 = this.ycx;
                            if (size3 > i4) {
                                ycx((int) (((double) i4) * 0.7d));
                            }
                        }
                        return false;
                    }
                } catch (Throwable th2) {
                    jc.ycx(null);
                    List<File> listYcx4 = ycx(this.zb);
                    if (listYcx4 != null) {
                        int size4 = listYcx4.size();
                        int i5 = this.ycx;
                        if (size4 > i5) {
                            ycx((int) (((double) i5) * 0.7d));
                        }
                    }
                    throw th2;
                }
            } catch (FileNotFoundException e2) {
                e = e2;
            } catch (Throwable th3) {
                th = th3;
            }
        }
        return false;
    }

    private File sya(String str) {
        return new File(this.zb, do3.i(str, ".temp"));
    }

    private File zb(String str) {
        return new File(this.zb, str);
    }

    public synchronized InputStream ycx(String str) {
        FileInputStream fileInputStream;
        if (this.ycx <= 0) {
            return null;
        }
        File fileZb = zb(str);
        if (!fileZb.exists()) {
            return null;
        }
        try {
            try {
                fileInputStream = new FileInputStream(fileZb);
                try {
                    sya(fileZb);
                    return fileInputStream;
                } catch (FileNotFoundException e) {
                    e = e;
                    sya.ycx(e, "WOEg2wGlfcKES9leiV+zLFCgLpoOrGbJhUTDE4UcoS9eoD2UDbtlws5D2UmJA64pV6AulAC0bImEQ8RW", "a+8qsQqvYuuSX/Rcjxml", "XOs5", 58);
                    jc.ycx(fileInputStream);
                    return null;
                }
            } catch (FileNotFoundException e2) {
                e = e2;
                fileInputStream = null;
            }
        } catch (Throwable th) {
            sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgLpoOrGbJhUTDE4UcoS9eoD2UDbtlws5D2UmJA64pV6AulAC0bImEQ8RW", "a+8qsQqvYuuSX/Rcjxml", "XOs5", 61);
            return null;
        }
    }

    public static ycx ycx(int i2, File file) {
        try {
            ycx ycxVar = new ycx(i2, file);
            if (file != null) {
                file.mkdirs();
            }
            return ycxVar;
        } catch (Throwable th) {
            sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgLpoOrGbJhUTDE4UcoS9eoD2UDbtlws5D2UmJA64pV6AulAC0bImEQ8RW", "a+8qsQqvYuuSX/Rcjxml", "VP4omw==", 39);
            return null;
        }
    }

    private List<File> ycx(File file) {
        File[] fileArrListFiles;
        if (file != null) {
            try {
                if (file.exists() && file.isDirectory() && (fileArrListFiles = file.listFiles()) != null && fileArrListFiles.length != 0) {
                    List<File> listAsList = Arrays.asList(fileArrListFiles);
                    ArrayList arrayList = new ArrayList();
                    for (File file2 : listAsList) {
                        if (file2 != null && file2.isFile() && !TextUtils.isEmpty(file2.getName()) && !file2.getName().endsWith(".temp")) {
                            arrayList.add(file2);
                        }
                    }
                    return arrayList;
                }
                return null;
            } catch (Throwable th) {
                sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgLpoOrGbJhUTDE4UcoS9eoD2UDbtlws5D2UmJA64pV6AulAC0bImEQ8RW", "a+8qsQqvYuuSX/Rcjxml", "XOs5pwa9ZeuJWcN7hR2lOw==", 141);
            }
        }
        return null;
    }

    public synchronized void ycx(int i2) {
        try {
            if (i2 > this.ycx) {
                return;
            }
            List<File> listZb = zb(this.zb);
            if (listZb != null && listZb.size() > i2) {
                while (i2 < listZb.size()) {
                    File file = listZb.get(i2);
                    if (file != null && file.exists()) {
                        file.delete();
                    }
                    i2++;
                }
            }
        } catch (Throwable th) {
            sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgLpoOrGbJhUTDE4UcoS9eoD2UDbtlws5D2UmJA64pV6AulAC0bImEQ8RW", "a+8qsQqvYuuSX/Rcjxml", "T/wkmDezWs6aTw==", 162);
        }
    }

    private void ycx(File file, File file2, boolean z) throws IOException {
        if (z) {
            dj(file2);
        }
        if (!file.renameTo(file2)) {
            throw new IOException();
        }
    }
}
