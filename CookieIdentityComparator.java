package org.apache.http.cookie;

import defpackage.ur1;
import java.io.Serializable;
import java.util.Comparator;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public class CookieIdentityComparator implements Serializable, Comparator<ur1> {
    private static final long serialVersionUID = 4466565437490631532L;

    @Override // java.util.Comparator
    public int compare(ur1 ur1Var, ur1 ur1Var2) {
        int iCompareTo = ur1Var.getName().compareTo(ur1Var2.getName());
        if (iCompareTo == 0) {
            String domain = ur1Var.getDomain();
            String strConcat = "";
            if (domain == null) {
                domain = "";
            } else if (domain.indexOf(46) == -1) {
                domain = domain.concat(".local");
            }
            String domain2 = ur1Var2.getDomain();
            if (domain2 != null) {
                strConcat = domain2.indexOf(46) == -1 ? domain2.concat(".local") : domain2;
            }
            iCompareTo = domain.compareToIgnoreCase(strConcat);
        }
        if (iCompareTo != 0) {
            return iCompareTo;
        }
        String path = ur1Var.getPath();
        if (path == null) {
            path = "/";
        }
        String path2 = ur1Var2.getPath();
        return path.compareTo(path2 != null ? path2 : "/");
    }
}
