package com.crazymaple.im.core;

import defpackage.do3;
import defpackage.dv9;
import defpackage.js1;
import kotlin.Metadata;
import kotlin.text.d;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0002\n\u0000¨\u0006\u0000"}, d2 = {"module_im_release"}, k = 2, mv = {1, 9, 0}, xi = 48)
public final class IMMessageKt {
    public static final void access$appendIntField(StringBuilder sb, String str, int i2) {
        do3.p(i2, "\"", str, "\":", sb);
        sb.append(",");
    }

    public static final void access$appendJsonField(StringBuilder sb, String str, String str2) {
        if (str2 == null) {
            return;
        }
        js1.s(sb, "\"", str, "\":\"");
        sb.append(d.u(d.u(str2, "\\", "\\\\", false), "\"", "\\\"", false));
        sb.append("\",");
    }

    public static final void access$appendLongField(StringBuilder sb, String str, Long l) {
        if (l == null) {
            return;
        }
        sb.append("\"");
        sb.append(str);
        sb.append("\":");
        sb.append(l.longValue());
        sb.append(",");
    }

    public static final void access$appendRawJsonField(StringBuilder sb, String str, String str2) {
        if (str2 == null) {
            return;
        }
        dv9.x(sb, "\"", str, "\":", str2);
        sb.append(",");
    }
}
