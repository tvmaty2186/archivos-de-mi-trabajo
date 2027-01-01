package com.bytedance.sdk.openadsdk.zb;

import com.bytedance.sdk.component.utils.ul;
import java.io.File;
import java.io.IOException;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public abstract class zb {
    protected boolean ycx = false;
    private final ExecutorService zb = Executors.newSingleThreadExecutor();

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public class ycx implements Callable<Void> {
        private final File zb;

        private ycx(File file) {
            this.zb = file;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: ycx, reason: merged with bridge method [inline-methods] */
        public Void call() throws Exception {
            zb.this.zb(this.zb);
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void zb(File file) throws IOException {
        if (this.ycx) {
            List<File> listYcx = ul.ycx(file);
            listYcx.toString();
            ycx(listYcx);
        } else {
            try {
                ul.zb(file);
            } catch (Throwable th) {
                com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE4gYsyNY7y6dBg==", "d/w4sQqvYuGJRtI=", "T+E4lguVZ+WBSdxanh61Jl8=", 60);
            }
            ycx(ul.ycx(file.getParentFile()));
        }
    }

    public void ycx(File file) throws IOException {
        this.zb.submit(new ycx(file));
    }

    public abstract void ycx(List<File> list);

    public abstract boolean ycx(long j, int i2);

    public abstract boolean ycx(File file, long j, int i2);

    public long zb(List<File> list) {
        Iterator<File> it = list.iterator();
        long length = 0;
        while (it.hasNext()) {
            length += it.next().length();
        }
        return length;
    }
}
