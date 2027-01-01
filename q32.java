package defpackage;

import android.net.Uri;
import com.facebook.react.common.DebugServerException;
import java.util.Collection;
import java.util.List;
import java.util.ListIterator;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.text.Regex;
import kotlin.text.d;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class q32 {
    public static DebugServerException a(String str, String str2, String str3, Throwable th) {
        str.getClass();
        str2.getClass();
        str3.getClass();
        return new DebugServerException(js1.i(str2, d.u(DebugServerException.GENERIC_ERROR_MESSAGE, "<PORT>", String.valueOf(Uri.parse(str).getPort()), false), str3), th);
    }

    public static String b(String str) {
        Collection collectionL0;
        List<String> listSplit = new Regex("/").split(str, 0);
        if (!listSplit.isEmpty()) {
            ListIterator<String> listIterator = listSplit.listIterator(listSplit.size());
            while (true) {
                if (!listIterator.hasPrevious()) {
                    collectionL0 = EmptyList.INSTANCE;
                    break;
                }
                if (listIterator.previous().length() != 0) {
                    collectionL0 = CollectionsKt.l0(listSplit, listIterator.nextIndex() + 1);
                    break;
                }
            }
        } else {
            collectionL0 = EmptyList.INSTANCE;
            break;
        }
        String[] strArr = (String[]) collectionL0.toArray(new String[0]);
        strArr.getClass();
        if (strArr.length != 0) {
            return strArr[strArr.length - 1];
        }
        qh1.d("Array is empty.");
        return null;
    }
}
