package com.google.api.client.googleapis.json;

import com.google.api.client.http.HttpResponseException;
import com.google.api.client.json.JsonToken;
import defpackage.d94;
import defpackage.em4;
import defpackage.hk5;
import defpackage.ja4;
import defpackage.jm4;
import defpackage.om4;
import defpackage.rm4;
import defpackage.vj5;
import defpackage.wy9;
import java.io.IOException;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public class GoogleJsonResponseException extends HttpResponseException {
    private static final long serialVersionUID = 409811126989994864L;
    private final transient ja4 details;

    public GoogleJsonResponseException(rm4 rm4Var, ja4 ja4Var) {
        super(rm4Var);
    }

    public static om4 execute(vj5 vj5Var, jm4 jm4Var) throws IOException {
        vj5Var.getClass();
        boolean z = jm4Var.q;
        if (z) {
            jm4Var.q = false;
        }
        om4 om4VarB = jm4Var.b();
        jm4Var.q = z;
        if (!z || d94.F(om4VarB.f)) {
            return om4VarB;
        }
        throw from(vj5Var, om4VarB);
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0044 A[Catch: IOException -> 0x00a2, TRY_LEAVE, TryCatch #3 {IOException -> 0x00a2, blocks: (B:3:0x0011, B:5:0x0019, B:7:0x001f, B:9:0x0033, B:15:0x0044, B:54:0x00ac, B:56:0x00b3, B:55:0x00b0, B:48:0x009e, B:51:0x00a5, B:12:0x003f, B:57:0x00b4), top: B:70:0x0011 }] */
    /* JADX WARN: Code duplicated, block: B:20:0x0058 A[Catch: all -> 0x005d, IOException -> 0x005f, TryCatch #4 {IOException -> 0x005f, blocks: (B:18:0x0052, B:20:0x0058, B:26:0x0063, B:28:0x0070, B:29:0x0075, B:32:0x007e, B:35:0x0087, B:36:0x008c), top: B:71:0x0052 }] */
    /* JADX WARN: Code duplicated, block: B:26:0x0063 A[Catch: all -> 0x005d, IOException -> 0x005f, TryCatch #4 {IOException -> 0x005f, blocks: (B:18:0x0052, B:20:0x0058, B:26:0x0063, B:28:0x0070, B:29:0x0075, B:32:0x007e, B:35:0x0087, B:36:0x008c), top: B:71:0x0052 }] */
    /* JADX WARN: Code duplicated, block: B:28:0x0070 A[Catch: all -> 0x005d, IOException -> 0x005f, TryCatch #4 {IOException -> 0x005f, blocks: (B:18:0x0052, B:20:0x0058, B:26:0x0063, B:28:0x0070, B:29:0x0075, B:32:0x007e, B:35:0x0087, B:36:0x008c), top: B:71:0x0052 }] */
    /* JADX WARN: Code duplicated, block: B:29:0x0075 A[Catch: all -> 0x005d, IOException -> 0x005f, TryCatch #4 {IOException -> 0x005f, blocks: (B:18:0x0052, B:20:0x0058, B:26:0x0063, B:28:0x0070, B:29:0x0075, B:32:0x007e, B:35:0x0087, B:36:0x008c), top: B:71:0x0052 }] */
    /* JADX WARN: Code duplicated, block: B:31:0x007d  */
    /* JADX WARN: Code duplicated, block: B:32:0x007e A[Catch: all -> 0x005d, IOException -> 0x005f, TRY_LEAVE, TryCatch #4 {IOException -> 0x005f, blocks: (B:18:0x0052, B:20:0x0058, B:26:0x0063, B:28:0x0070, B:29:0x0075, B:32:0x007e, B:35:0x0087, B:36:0x008c), top: B:71:0x0052 }] */
    /* JADX WARN: Code duplicated, block: B:34:0x0086 A[Catch: all -> 0x005d, TRY_ENTER, TRY_LEAVE, TryCatch #5 {all -> 0x005d, blocks: (B:18:0x0052, B:20:0x0058, B:26:0x0063, B:28:0x0070, B:29:0x0075, B:32:0x007e, B:34:0x0086, B:35:0x0087, B:36:0x008c, B:46:0x0099), top: B:72:0x0048 }] */
    /* JADX WARN: Code duplicated, block: B:35:0x0087 A[Catch: all -> 0x005d, IOException -> 0x005f, TRY_ENTER, TryCatch #4 {IOException -> 0x005f, blocks: (B:18:0x0052, B:20:0x0058, B:26:0x0063, B:28:0x0070, B:29:0x0075, B:32:0x007e, B:35:0x0087, B:36:0x008c), top: B:71:0x0052 }] */
    /* JADX WARN: Code duplicated, block: B:37:0x008d  */
    /* JADX WARN: Code duplicated, block: B:57:0x00b4 A[Catch: IOException -> 0x00a2, TRY_LEAVE, TryCatch #3 {IOException -> 0x00a2, blocks: (B:3:0x0011, B:5:0x0019, B:7:0x001f, B:9:0x0033, B:15:0x0044, B:54:0x00ac, B:56:0x00b3, B:55:0x00b0, B:48:0x009e, B:51:0x00a5, B:12:0x003f, B:57:0x00b4), top: B:70:0x0011 }] */
    /* JADX WARN: Code duplicated, block: B:73:0x004a A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v12 */
    /* JADX WARN: Type inference failed for: r6v6, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r6v7 */
    public static GoogleJsonResponseException from(vj5 vj5Var, om4 om4Var) throws Throwable {
        String strE;
        boolean z;
        ?? r6;
        hk5 hk5VarCreateJsonParser;
        JsonToken currentToken;
        rm4 rm4Var = new rm4(om4Var.f, om4Var.g, om4Var.f3821h.c);
        vj5Var.getClass();
        try {
            if (d94.F(om4Var.f)) {
                strE = om4Var.e();
            } else {
                String str = om4Var.c;
                if (str != null) {
                    em4 em4Var = new em4("application/json; charset=UTF-8");
                    em4 em4Var2 = new em4(str);
                    if (em4Var.a.equalsIgnoreCase(em4Var2.a) && em4Var.b.equalsIgnoreCase(em4Var2.b)) {
                        z = true;
                    }
                    if (!z) {
                        try {
                            if (om4Var.a() != null) {
                                try {
                                    hk5VarCreateJsonParser = vj5Var.createJsonParser(om4Var.a());
                                    try {
                                        currentToken = hk5VarCreateJsonParser.getCurrentToken();
                                        if (currentToken == null) {
                                            currentToken = hk5VarCreateJsonParser.nextToken();
                                        }
                                        if (currentToken != null) {
                                            hk5VarCreateJsonParser.skipToKey("error");
                                            if (hk5VarCreateJsonParser.getCurrentToken() == JsonToken.VALUE_STRING) {
                                                strE = hk5VarCreateJsonParser.getText();
                                            } else {
                                                if (hk5VarCreateJsonParser.getCurrentToken() != JsonToken.START_OBJECT) {
                                                    if (hk5VarCreateJsonParser.parseAndClose(ja4.class) == null) {
                                                        throw null;
                                                    }
                                                    throw new ClassCastException();
                                                }
                                                strE = null;
                                            }
                                        } else {
                                            strE = null;
                                        }
                                        try {
                                            hk5VarCreateJsonParser.close();
                                        } catch (IOException e) {
                                            e = e;
                                            e.printStackTrace();
                                        }
                                    } catch (IOException e2) {
                                        e = e2;
                                        e.printStackTrace();
                                        if (hk5VarCreateJsonParser == null) {
                                            om4Var.c();
                                        } else {
                                            hk5VarCreateJsonParser.close();
                                        }
                                        strE = null;
                                    }
                                } catch (IOException e3) {
                                    e = e3;
                                    hk5VarCreateJsonParser = null;
                                } catch (Throwable th) {
                                    th = th;
                                    r6 = 0;
                                    if (r6 != 0) {
                                        r6.close();
                                    } else {
                                        om4Var.c();
                                    }
                                    throw th;
                                }
                            } else {
                                strE = om4Var.e();
                            }
                        } catch (Throwable th2) {
                            th = th2;
                            r6 = vj5Var;
                        }
                    } else {
                        strE = om4Var.e();
                    }
                } else {
                    Pattern pattern = em4.e;
                }
                z = false;
                if (!z) {
                    strE = om4Var.e();
                } else if (om4Var.a() != null) {
                    hk5VarCreateJsonParser = vj5Var.createJsonParser(om4Var.a());
                    currentToken = hk5VarCreateJsonParser.getCurrentToken();
                    if (currentToken == null) {
                        currentToken = hk5VarCreateJsonParser.nextToken();
                    }
                    if (currentToken != null) {
                        hk5VarCreateJsonParser.skipToKey("error");
                        if (hk5VarCreateJsonParser.getCurrentToken() == JsonToken.VALUE_STRING) {
                            strE = hk5VarCreateJsonParser.getText();
                        } else {
                            if (hk5VarCreateJsonParser.getCurrentToken() != JsonToken.START_OBJECT) {
                                if (hk5VarCreateJsonParser.parseAndClose(ja4.class) == null) {
                                    throw null;
                                }
                                throw new ClassCastException();
                            }
                            strE = null;
                        }
                    } else {
                        strE = null;
                    }
                    hk5VarCreateJsonParser.close();
                } else {
                    strE = om4Var.e();
                }
            }
        } catch (IOException e4) {
            e = e4;
            strE = null;
        }
        StringBuilder sbComputeMessageBuffer = HttpResponseException.computeMessageBuffer(om4Var);
        if (strE != null && !strE.isEmpty()) {
            sbComputeMessageBuffer.append(wy9.a);
            sbComputeMessageBuffer.append(strE);
            rm4Var.d = strE;
        }
        rm4Var.e = sbComputeMessageBuffer.toString();
        return new GoogleJsonResponseException(rm4Var, null);
    }

    public final ja4 getDetails() {
        return null;
    }
}
