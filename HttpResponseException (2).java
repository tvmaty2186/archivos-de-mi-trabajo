package com.google.api.client.http;

import defpackage.d94;
import defpackage.dm4;
import defpackage.jm4;
import defpackage.om4;
import defpackage.rm4;
import defpackage.wy9;
import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public class HttpResponseException extends IOException {
    private static final long serialVersionUID = -1875819453475890043L;
    private final String content;
    private final transient dm4 headers;
    private final int statusCode;
    private final String statusMessage;

    public HttpResponseException(om4 om4Var) {
        rm4 rm4Var = new rm4(om4Var.f, om4Var.g, om4Var.f3821h.c);
        try {
            String strE = om4Var.e();
            rm4Var.d = strE;
            if (strE.length() == 0) {
                rm4Var.d = null;
            }
        } catch (IOException e) {
            e.printStackTrace();
        } catch (IllegalArgumentException e2) {
            e2.printStackTrace();
        }
        StringBuilder sbComputeMessageBuffer = computeMessageBuffer(om4Var);
        if (rm4Var.d != null) {
            sbComputeMessageBuffer.append(wy9.a);
            sbComputeMessageBuffer.append(rm4Var.d);
        }
        rm4Var.e = sbComputeMessageBuffer.toString();
        this(rm4Var);
    }

    public static StringBuilder computeMessageBuffer(om4 om4Var) {
        StringBuilder sb = new StringBuilder();
        int i2 = om4Var.f;
        if (i2 != 0) {
            sb.append(i2);
        }
        String str = om4Var.g;
        if (str != null) {
            if (i2 != 0) {
                sb.append(' ');
            }
            sb.append(str);
        }
        jm4 jm4Var = om4Var.f3821h;
        if (sb.length() > 0) {
            sb.append('\n');
        }
        String str2 = jm4Var.j;
        if (str2 != null) {
            sb.append(str2);
            sb.append(' ');
        }
        sb.append(jm4Var.k);
        return sb;
    }

    public final String getContent() {
        return this.content;
    }

    public dm4 getHeaders() {
        return this.headers;
    }

    public final int getStatusCode() {
        return this.statusCode;
    }

    public final String getStatusMessage() {
        return this.statusMessage;
    }

    public final boolean isSuccessStatusCode() {
        return d94.F(this.statusCode);
    }

    public HttpResponseException(rm4 rm4Var) {
        super(rm4Var.e);
        this.statusCode = rm4Var.a;
        this.statusMessage = rm4Var.b;
        this.headers = rm4Var.c;
        this.content = rm4Var.d;
    }
}
