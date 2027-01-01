package com.unity3d.ads.core.extensions;

import defpackage.qh1;
import java.io.File;
import java.util.LinkedList;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\t\n\u0002\u0018\u0002\n\u0000\u001a\n\u0010\u0000\u001a\u00020\u0001*\u00020\u0002¨\u0006\u0003"}, d2 = {"getDirectorySize", "", "Ljava/io/File;", "unity-ads_defaultRelease"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class FileExtensionsKt {
    public static final long getDirectorySize(@NotNull File file) {
        File[] fileArrListFiles;
        file.getClass();
        if (!file.exists()) {
            return 0L;
        }
        if (!file.isDirectory()) {
            return file.length();
        }
        LinkedList linkedList = new LinkedList();
        linkedList.add(file);
        long length = 0;
        while (!linkedList.isEmpty()) {
            File file2 = (File) linkedList.remove(0);
            if (file2.exists() && (fileArrListFiles = file2.listFiles()) != null && fileArrListFiles.length != 0) {
                int i2 = 0;
                while (true) {
                    if (i2 < fileArrListFiles.length) {
                        int i3 = i2 + 1;
                        try {
                            File file3 = fileArrListFiles[i2];
                            if (file3.isDirectory()) {
                                linkedList.add(file3);
                            } else {
                                length += file3.length();
                            }
                            i2 = i3;
                        } catch (ArrayIndexOutOfBoundsException e) {
                            qh1.d(e.getMessage());
                            return 0L;
                        }
                    }
                }
            }
        }
        return length;
    }
}
