package defpackage;

import android.os.Message;
import androidx.datastore.preferences.protobuf.ByteString;
import com.crazymaple.apm.crash.a;
import java.io.File;
import java.util.Comparator;
import java.util.Map;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public final class uo implements Comparator {
    public final /* synthetic */ int a;

    public uo(a aVar) {
        this.a = 0;
    }

    /* JADX WARN: Code duplicated, block: B:23:0x00a8 A[RETURN, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r0v7, types: [java.util.Iterator, zv0] */
    /* JADX WARN: Type inference failed for: r6v24, types: [java.util.Iterator, zv0] */
    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        switch (this.a) {
            case 0:
                return ti1.b(Long.valueOf(a.a((File) obj2).lastModified()), Long.valueOf(a.a((File) obj).lastModified()));
            case 1:
                return ti1.b(Long.valueOf(((gr) obj2).c), Long.valueOf(((gr) obj).c));
            case 2:
                File file = (File) obj2;
                File file2 = (File) obj;
                return ti1.b(Long.valueOf(Math.max(file.lastModified(), new File(v10.e(file, new StringBuilder(), ".bak")).lastModified())), Long.valueOf(Math.max(file2.lastModified(), new File(v10.e(file2, new StringBuilder(), ".bak")).lastModified())));
            case 3:
                return ti1.b(Long.valueOf(((JSONObject) ((Map.Entry) obj2).getValue()).optLong("created_at_ms")), Long.valueOf(((JSONObject) ((Map.Entry) obj).getValue()).optLong("created_at_ms")));
            case 4:
                return ti1.b(Long.valueOf(((JSONObject) ((Pair) obj2).getSecond()).optLong("created_at_ms")), Long.valueOf(((JSONObject) ((Pair) obj).getSecond()).optLong("created_at_ms")));
            case 5:
                return ti1.b(Long.valueOf(((JSONObject) obj).optLong("start_wall_ms")), Long.valueOf(((JSONObject) obj2).optLong("start_wall_ms")));
            case 6:
                File file3 = (File) obj2;
                File file4 = (File) obj;
                return ti1.b(Long.valueOf(Math.max(file3.lastModified(), new File(v10.e(file3, new StringBuilder(), ".bak")).lastModified())), Long.valueOf(Math.max(file4.lastModified(), new File(v10.e(file4, new StringBuilder(), ".bak")).lastModified())));
            case 7:
                ByteString byteString = (ByteString) obj;
                ByteString byteString2 = (ByteString) obj2;
                ?? it = byteString.iterator();
                ?? it2 = byteString2.iterator();
                while (true) {
                    if (!it.hasNext() || !it2.hasNext()) {
                        return Integer.valueOf(byteString.size()).compareTo(Integer.valueOf(byteString2.size()));
                    }
                    int iCompareTo = Integer.valueOf(ByteString.toInt(it.nextByte())).compareTo(Integer.valueOf(ByteString.toInt(it2.nextByte())));
                    if (iCompareTo != 0) {
                        return iCompareTo;
                    }
                }
                break;
            case 8:
                String str = (String) obj;
                String str2 = (String) obj2;
                str.getClass();
                str2.getClass();
                int iMin = Math.min(str.length(), str2.length());
                int i2 = 4;
                while (true) {
                    if (i2 >= iMin) {
                        int length = str.length();
                        int length2 = str2.length();
                        if (length == length2) {
                            return 0;
                        }
                        if (length < length2) {
                            return -1;
                        }
                    } else {
                        char cCharAt = str.charAt(i2);
                        char cCharAt2 = str2.charAt(i2);
                        if (cCharAt == cCharAt2) {
                            i2++;
                        } else if (Intrinsics.c(cCharAt, cCharAt2) < 0) {
                            return -1;
                        }
                    }
                }
                return 1;
            case 9:
                return ti1.b(Long.valueOf(((File) obj).lastModified()), Long.valueOf(((File) obj2).lastModified()));
            case 10:
                return ti1.b(Long.valueOf(((File) obj).lastModified()), Long.valueOf(((File) obj2).lastModified()));
            case 11:
                return ti1.b(Long.valueOf(((JSONObject) obj).optLong("start_wall_ms")), Long.valueOf(((JSONObject) obj2).optLong("start_wall_ms")));
            default:
                return ti1.b(Long.valueOf(((Message) obj).getWhen()), Long.valueOf(((Message) obj2).getWhen()));
        }
    }

    public /* synthetic */ uo(int i2) {
        this.a = i2;
    }
}
