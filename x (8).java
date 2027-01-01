package io.adjoe.johttp;

import defpackage.yz0;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.util.Map;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class x extends Lambda implements Function1 {
    public final /* synthetic */ Url a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x(Url url) {
        super(1);
        this.a = url;
    }

    /* JADX WARN: Code duplicated, block: B:6:0x0033  */
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) throws UnsupportedEncodingException {
        String strEncode;
        Map.Entry entry = (Map.Entry) obj;
        entry.getClass();
        String str = (String) entry.getKey();
        String str2 = (String) entry.getValue();
        String strEncode2 = URLEncoder.encode(str, this.a.charset.name());
        strEncode2.getClass();
        if (str2 != null) {
            strEncode = URLEncoder.encode(str2, this.a.charset.name());
            strEncode.getClass();
            if (strEncode == null) {
                strEncode = "";
            }
        } else {
            strEncode = "";
        }
        return yz0.f('=', strEncode2, strEncode);
    }
}
