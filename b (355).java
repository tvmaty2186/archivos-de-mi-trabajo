package com.bykv.vk.openvk.preload.geckox.e;

import android.content.Context;
import android.text.TextUtils;
import com.bykv.vk.openvk.preload.geckox.logger.GeckoLogger;
import defpackage.dv9;
import defpackage.my5;
import java.io.File;
import java.io.InputStream;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class b {
    private final Map<String, a> a = new HashMap();
    private AtomicBoolean b = new AtomicBoolean(false);
    private String c;

    public b(Context context, String str, File file) {
        if (TextUtils.isEmpty(str)) {
            my5.h("access key empty");
            throw null;
        }
        if (file == null) {
            this.c = new File(context.getFilesDir(), dv9.l(new StringBuilder("gecko_offline_res_x"), File.separator, str)).getAbsolutePath();
        } else {
            this.c = new File(file, str).getAbsolutePath();
        }
    }

    private a d(String str) {
        a aVar;
        int iIndexOf = str.indexOf("/");
        if (iIndexOf == -1) {
            new RuntimeException("channel：".concat(str));
        }
        String strSubstring = str.substring(0, iIndexOf);
        synchronized (this.a) {
            try {
                aVar = this.a.get(strSubstring);
                if (aVar == null) {
                    aVar = new a(this.c, strSubstring);
                    this.a.put(strSubstring, aVar);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return aVar;
    }

    public final InputStream a(String str) throws Exception {
        if (this.b.get()) {
            my5.h("released");
            return null;
        }
        if (!TextUtils.isEmpty(str)) {
            return d(str.trim()).a(str);
        }
        my5.h("relativePath empty");
        return null;
    }

    public final Map<String, Long> b() {
        HashMap map = new HashMap();
        synchronized (this.a) {
            try {
                Collection<a> collectionValues = this.a.values();
                if (collectionValues == null) {
                    return map;
                }
                for (a aVar : collectionValues) {
                    map.put(aVar.b(), aVar.a());
                }
                return map;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void c() throws Exception {
        if (this.b.getAndSet(true)) {
            return;
        }
        GeckoLogger.d("Loader", "release version res loader");
        synchronized (this.a) {
            try {
                Iterator<a> it = this.a.values().iterator();
                while (it.hasNext()) {
                    it.next().c();
                }
                this.a.clear();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final String a() {
        return this.c;
    }

    public final int b(String str) throws Exception {
        if (!this.b.get()) {
            if (!TextUtils.isEmpty(str)) {
                return d(str.trim()).c(str);
            }
            my5.h("relativePath empty");
            return 0;
        }
        my5.h("released");
        return 0;
    }

    public final boolean c(String str) throws Exception {
        if (!this.b.get()) {
            if (!TextUtils.isEmpty(str)) {
                return d(str.trim()).b(str);
            }
            my5.h("relativePath empty");
            return false;
        }
        my5.h("released");
        return false;
    }
}
