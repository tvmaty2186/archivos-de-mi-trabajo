package com.newleaf.app.android.victor.net;

import defpackage.fx8;
import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public class HttpException extends IOException {
    public HttpException(fx8 fx8Var) {
        super("HTTP " + fx8Var.d + " " + fx8Var.c);
    }

    public HttpException(String str) {
        super(str);
    }
}
