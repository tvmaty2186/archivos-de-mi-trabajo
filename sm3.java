package defpackage;

import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.EmptyList;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public class sm3 {
    public static final int a(String str) {
        int iS;
        char c = File.separatorChar;
        int iS2 = StringsKt.S(str, c, 0, 4);
        if (iS2 == 0) {
            if (str.length() <= 1 || str.charAt(1) != c || (iS = StringsKt.S(str, c, 2, 4)) < 0) {
                return 1;
            }
            int iS3 = StringsKt.S(str, c, iS + 1, 4);
            return iS3 >= 0 ? iS3 + 1 : str.length();
        }
        if (iS2 > 0 && str.charAt(iS2 - 1) == ':') {
            return iS2 + 1;
        }
        if (iS2 == -1 && StringsKt.Q(str, ':')) {
            return str.length();
        }
        return 0;
    }

    public static final boolean b(File file) {
        String path = file.getPath();
        path.getClass();
        return a(path) > 0;
    }

    public static final yl3 c(File file) {
        List list;
        file.getClass();
        String path = file.getPath();
        path.getClass();
        int iA = a(path);
        String strSubstring = path.substring(0, iA);
        String strSubstring2 = path.substring(iA);
        if (strSubstring2.length() == 0) {
            list = EmptyList.INSTANCE;
        } else {
            List listD0 = StringsKt.d0(strSubstring2, new char[]{File.separatorChar}, 6);
            ArrayList arrayList = new ArrayList(dd1.o(listD0, 10));
            Iterator it = listD0.iterator();
            while (it.hasNext()) {
                arrayList.add(new File((String) it.next()));
            }
            list = arrayList;
        }
        return new yl3(new File(strSubstring), list);
    }
}
