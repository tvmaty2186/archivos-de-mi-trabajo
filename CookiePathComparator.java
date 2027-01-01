package org.apache.http.cookie;

import defpackage.ur1;
import java.io.Serializable;
import java.util.Comparator;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public class CookiePathComparator implements Serializable, Comparator<ur1> {
    public static final CookiePathComparator INSTANCE = new CookiePathComparator();
    private static final long serialVersionUID = 7523645369616405818L;

    private String normalizePath(ur1 ur1Var) {
        String path = ur1Var.getPath();
        if (path == null) {
            path = "/";
        }
        return !path.endsWith("/") ? path.concat("/") : path;
    }

    @Override // java.util.Comparator
    public int compare(ur1 ur1Var, ur1 ur1Var2) {
        String strNormalizePath = normalizePath(ur1Var);
        String strNormalizePath2 = normalizePath(ur1Var2);
        if (strNormalizePath.equals(strNormalizePath2)) {
            return 0;
        }
        if (strNormalizePath.startsWith(strNormalizePath2)) {
            return -1;
        }
        return strNormalizePath2.startsWith(strNormalizePath) ? 1 : 0;
    }
}
