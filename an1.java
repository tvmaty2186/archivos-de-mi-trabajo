package defpackage;

import com.alibaba.sdk.android.oss.common.utils.HttpHeaders;
import com.liulishuo.okdownload.core.exception.DownloadSecurityException;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class an1 {
    public static final Pattern f = Pattern.compile("attachment;\\s*filename\\s*=\\s*\"([^\"]*)\"");
    public static final Pattern g = Pattern.compile("attachment;\\s*filename\\s*=\\s*(.*)");
    public boolean a;
    public long b;
    public String c;
    public String d;
    public int e;

    public static String a(ky2 ky2Var) throws DownloadSecurityException {
        String strGroup;
        String strH = ky2Var.h(HttpHeaders.CONTENT_DISPOSITION);
        if (strH != null) {
            try {
                Matcher matcher = f.matcher(strH);
                if (matcher.find()) {
                    strGroup = matcher.group(1);
                } else {
                    Matcher matcher2 = g.matcher(strH);
                    strGroup = matcher2.find() ? matcher2.group(1) : null;
                }
                if (strGroup != null && strGroup.contains("../")) {
                    throw new DownloadSecurityException("The filename [" + strGroup + "] from the response is not allowable, because it contains '../', which can raise the directory traversal vulnerability");
                }
                return strGroup;
            } catch (IllegalStateException unused) {
            }
        }
        return null;
    }
}
