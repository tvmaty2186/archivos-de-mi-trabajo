package io.bidmachine.rendering.model;

import android.webkit.MimeTypeMap;
import defpackage.in7;
import defpackage.nz;
import defpackage.qn3;
import defpackage.wwa;
import defpackage.x20;
import java.util.List;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public abstract class b {
    public static final wwa a(List list) {
        list.getClass();
        qn3 qn3VarK = kotlin.sequences.a.k(new nz(list, 1), new Function1() { // from class: io.bidmachine.rendering.model.MediaSourceKt$a
            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final String invoke(String str) {
                str.getClass();
                return in7.t0(str);
            }
        });
        MediaSourceKt$b mediaSourceKt$b = new Function1() { // from class: io.bidmachine.rendering.model.MediaSourceKt$b
            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(String str) {
                str.getClass();
                return Boolean.valueOf(x20.C(str));
            }
        };
        mediaSourceKt$b.getClass();
        List listN = kotlin.sequences.a.n(new qn3(qn3VarK, true, mediaSourceKt$b));
        Object obj = null;
        if (listN.isEmpty()) {
            return null;
        }
        for (Object obj2 : listN) {
            boolean zEqualsIgnoreCase = false;
            try {
                String fileExtensionFromUrl = MimeTypeMap.getFileExtensionFromUrl((String) obj2);
                if (fileExtensionFromUrl == null) {
                    if (fileExtensionFromUrl != "m3u8") {
                        if (fileExtensionFromUrl != null && fileExtensionFromUrl.length() == 4) {
                            int length = fileExtensionFromUrl.length();
                            int i2 = 0;
                            while (true) {
                                if (i2 < length) {
                                    if (!kotlin.text.a.a(fileExtensionFromUrl.charAt(i2), "m3u8".charAt(i2), true)) {
                                        break;
                                    }
                                    i2++;
                                }
                            }
                        }
                    }
                    zEqualsIgnoreCase = true;
                    break;
                } else {
                    zEqualsIgnoreCase = fileExtensionFromUrl.equalsIgnoreCase("m3u8");
                }
            } catch (Throwable unused) {
            }
            if (zEqualsIgnoreCase) {
                obj = obj2;
                break;
            }
        }
        String str = (String) obj;
        return str != null ? new wwa(str, MediaSource$DeliveryType.STREAM) : new wwa(listN, MediaSource$DeliveryType.PRELOAD);
    }
}
