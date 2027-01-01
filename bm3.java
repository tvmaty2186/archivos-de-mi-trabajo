package defpackage;

import android.net.Uri;
import android.text.TextUtils;
import androidx.core.content.FileProvider;
import java.io.File;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class bm3 implements am3 {
    public final String a;
    public final HashMap b = new HashMap();

    public bm3(String str) {
        this.a = str;
    }

    public static boolean b(String str, String str2) {
        String strRemoveTrailingSlash = FileProvider.removeTrailingSlash(str);
        String strRemoveTrailingSlash2 = FileProvider.removeTrailingSlash(str2);
        if (strRemoveTrailingSlash.equals(strRemoveTrailingSlash2)) {
            return true;
        }
        StringBuilder sb = new StringBuilder();
        sb.append(strRemoveTrailingSlash2);
        sb.append('/');
        return strRemoveTrailingSlash.startsWith(sb.toString());
    }

    public final void a(File file, String str) {
        if (TextUtils.isEmpty(str)) {
            zg0.p("Name must not be empty");
            return;
        }
        try {
            this.b.put(str, file.getCanonicalFile());
        } catch (IOException e) {
            l2c.l(y02.l(file, "Failed to resolve canonical path for "), e);
        }
    }

    public final File c(Uri uri) {
        String encodedPath = uri.getEncodedPath();
        int iIndexOf = encodedPath.indexOf(47, 1);
        String strDecode = Uri.decode(encodedPath.substring(1, iIndexOf));
        String strDecode2 = Uri.decode(encodedPath.substring(iIndexOf + 1));
        File file = (File) this.b.get(strDecode);
        if (file == null) {
            zg0.p(dv9.g(uri, "Unable to find configured root for "));
            return null;
        }
        File file2 = new File(file, strDecode2);
        try {
            File canonicalFile = file2.getCanonicalFile();
            if (b(canonicalFile.getPath(), file.getPath())) {
                return canonicalFile;
            }
            m53.i("Resolved path jumped beyond configured root");
            return null;
        } catch (IOException unused) {
            zg0.p(y02.l(file2, "Failed to resolve canonical path for "));
            return null;
        }
    }

    public final Uri d(File file) {
        try {
            String canonicalPath = file.getCanonicalPath();
            Map.Entry entry = null;
            for (Map.Entry entry2 : this.b.entrySet()) {
                String path = ((File) entry2.getValue()).getPath();
                if (b(canonicalPath, path) && (entry == null || path.length() > ((File) entry.getValue()).getPath().length())) {
                    entry = entry2;
                }
            }
            if (entry == null) {
                zg0.p(jl5.h("Failed to find configured root that contains ", canonicalPath));
                return null;
            }
            String path2 = ((File) entry.getValue()).getPath();
            return new Uri.Builder().scheme("content").authority(this.a).encodedPath(Uri.encode((String) entry.getKey()) + '/' + Uri.encode(path2.endsWith("/") ? canonicalPath.substring(path2.length()) : canonicalPath.substring(path2.length() + 1), "/")).build();
        } catch (IOException unused) {
            zg0.p(y02.l(file, "Failed to resolve canonical path for "));
            return null;
        }
    }
}
