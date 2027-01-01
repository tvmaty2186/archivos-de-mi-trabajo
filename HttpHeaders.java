package okhttp3.internal.http;

import com.alibaba.sdk.android.oss.common.RequestParameters;
import defpackage.aw0;
import defpackage.bt0;
import defpackage.ff2;
import defpackage.fx8;
import defpackage.js1;
import defpackage.r31;
import defpackage.tr1;
import defpackage.vm4;
import defpackage.vr1;
import defpackage.wr1;
import defpackage.zg0;
import defpackage.zh4;
import java.io.EOFException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.regex.Pattern;
import kotlin.Metadata;
import kotlin.collections.EmptyList;
import kotlin.collections.b;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlin.text.d;
import okhttp3.internal.Util;
import okhttp3.internal.platform.Platform;
import okio.ByteString;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010!\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0005\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u001f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0005\u0010\u0006\u001a!\u0010\u000b\u001a\u00020\n*\u00020\u00072\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00040\bH\u0002¢\u0006\u0004\b\u000b\u0010\f\u001a\u0013\u0010\u000e\u001a\u00020\r*\u00020\u0007H\u0002¢\u0006\u0004\b\u000e\u0010\u000f\u001a\u001b\u0010\u0012\u001a\u00020\r*\u00020\u00072\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0012\u0010\u0013\u001a\u0015\u0010\u0014\u001a\u0004\u0018\u00010\u0001*\u00020\u0007H\u0002¢\u0006\u0004\b\u0014\u0010\u0015\u001a\u0015\u0010\u0016\u001a\u0004\u0018\u00010\u0001*\u00020\u0007H\u0002¢\u0006\u0004\b\u0016\u0010\u0015\u001a!\u0010\u001b\u001a\u00020\n*\u00020\u00172\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001a\u001a\u00020\u0000¢\u0006\u0004\b\u001b\u0010\u001c\u001a\u0011\u0010\u001e\u001a\u00020\r*\u00020\u001d¢\u0006\u0004\b\u001e\u0010\u001f\u001a\u0017\u0010!\u001a\u00020\r2\u0006\u0010 \u001a\u00020\u001dH\u0007¢\u0006\u0004\b!\u0010\u001f\"\u0014\u0010#\u001a\u00020\"8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010$\"\u0014\u0010%\u001a\u00020\"8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010$¨\u0006&"}, d2 = {"Lzh4;", "", "headerName", "", "Lr31;", "parseChallenges", "(Lzh4;Ljava/lang/String;)Ljava/util/List;", "Lbt0;", "", "result", "", "readChallengeHeader", "(Lbt0;Ljava/util/List;)V", "", "skipCommasAndWhitespace", "(Lbt0;)Z", "", RequestParameters.PREFIX, "startsWith", "(Lbt0;B)Z", "readQuotedString", "(Lbt0;)Ljava/lang/String;", "readToken", "Lwr1;", "Lvm4;", "url", "headers", "receiveHeaders", "(Lwr1;Lvm4;Lzh4;)V", "Lfx8;", "promisesBody", "(Lfx8;)Z", "response", "hasBody", "Lokio/ByteString;", "QUOTED_STRING_DELIMITERS", "Lokio/ByteString;", "TOKEN_DELIMITERS", "okhttp"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class HttpHeaders {

    @NotNull
    private static final ByteString QUOTED_STRING_DELIMITERS;

    @NotNull
    private static final ByteString TOKEN_DELIMITERS;

    static {
        ByteString.Companion.getClass();
        QUOTED_STRING_DELIMITERS = aw0.c("\"\\");
        TOKEN_DELIMITERS = aw0.c("\t ,=");
    }

    @ff2
    public static final boolean hasBody(@NotNull fx8 fx8Var) {
        fx8Var.getClass();
        return promisesBody(fx8Var);
    }

    @NotNull
    public static final List<r31> parseChallenges(@NotNull zh4 zh4Var, @NotNull String str) {
        zh4Var.getClass();
        str.getClass();
        ArrayList arrayList = new ArrayList();
        int size = zh4Var.size();
        for (int i2 = 0; i2 < size; i2++) {
            if (str.equalsIgnoreCase(zh4Var.e(i2))) {
                bt0 bt0Var = new bt0();
                bt0Var.C0(zh4Var.l(i2));
                try {
                    readChallengeHeader(bt0Var, arrayList);
                } catch (EOFException e) {
                    Platform.INSTANCE.get().log("Unable to parse challenge", 5, e);
                }
            }
        }
        return arrayList;
    }

    public static final boolean promisesBody(@NotNull fx8 fx8Var) {
        fx8Var.getClass();
        if (Intrinsics.b(fx8Var.a.b, "HEAD")) {
            return false;
        }
        int i2 = fx8Var.d;
        if (((i2 >= 100 && i2 < 200) || i2 == 204 || i2 == 304) && Util.headersContentLength(fx8Var) == -1) {
            String strC = fx8Var.f.c("Transfer-Encoding");
            if (strC == null) {
                strC = null;
            }
            if (!"chunked".equalsIgnoreCase(strC)) {
                return false;
            }
        }
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:27:0x0080  */
    /* JADX WARN: Code duplicated, block: B:35:0x0093  */
    /* JADX WARN: Code duplicated, block: B:36:0x0098  */
    /* JADX WARN: Code duplicated, block: B:59:0x00b7 A[EDGE_INSN: B:59:0x00b7->B:48:0x00b7 BREAK  A[LOOP:2: B:22:0x006d->B:47:0x00b5], SYNTHETIC] */
    private static final void readChallengeHeader(bt0 bt0Var, List<r31> list) throws EOFException {
        String token;
        while (true) {
            String token2 = null;
            while (true) {
                if (token2 == null) {
                    skipCommasAndWhitespace(bt0Var);
                    token2 = readToken(bt0Var);
                    if (token2 == null) {
                        return;
                    }
                }
                boolean zSkipCommasAndWhitespace = skipCommasAndWhitespace(bt0Var);
                String token3 = readToken(bt0Var);
                if (token3 == null) {
                    if (bt0Var.exhausted()) {
                        list.add(new r31(token2, b.d()));
                        return;
                    }
                    return;
                }
                int iSkipAll = Util.skipAll(bt0Var, (byte) 61);
                boolean zSkipCommasAndWhitespace2 = skipCommasAndWhitespace(bt0Var);
                if (zSkipCommasAndWhitespace || !(zSkipCommasAndWhitespace2 || bt0Var.exhausted())) {
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    int iSkipAll2 = Util.skipAll(bt0Var, (byte) 61) + iSkipAll;
                    while (true) {
                        if (token3 != null) {
                            if (iSkipAll2 != 0) {
                                break;
                                break;
                            }
                            if (iSkipAll2 <= 1) {
                                return;
                            }
                            if (startsWith(bt0Var, (byte) 34)) {
                                token = readQuotedString(bt0Var);
                            } else {
                                token = readToken(bt0Var);
                            }
                            if (token != null) {
                                return;
                            }
                            if (skipCommasAndWhitespace(bt0Var)) {
                            }
                            token3 = null;
                        } else {
                            token3 = readToken(bt0Var);
                            if (!skipCommasAndWhitespace(bt0Var)) {
                                iSkipAll2 = Util.skipAll(bt0Var, (byte) 61);
                                if (iSkipAll2 != 0) {
                                    break;
                                }
                                if (iSkipAll2 <= 1 || skipCommasAndWhitespace(bt0Var)) {
                                    return;
                                }
                                if (startsWith(bt0Var, (byte) 34)) {
                                    token = readQuotedString(bt0Var);
                                } else {
                                    token = readToken(bt0Var);
                                }
                                if (token != null || ((String) linkedHashMap.put(token3, token)) != null) {
                                    return;
                                }
                                if (skipCommasAndWhitespace(bt0Var) && !bt0Var.exhausted()) {
                                    return;
                                } else {
                                    token3 = null;
                                }
                            } else {
                                break;
                            }
                        }
                    }
                    list.add(new r31(token2, linkedHashMap));
                    token2 = token3;
                } else {
                    StringBuilder sbN = js1.n(token3);
                    sbN.append(d.t(iSkipAll, "="));
                    Map mapSingletonMap = Collections.singletonMap(null, sbN.toString());
                    mapSingletonMap.getClass();
                    list.add(new r31(token2, mapSingletonMap));
                }
            }
        }
    }

    private static final String readQuotedString(bt0 bt0Var) throws EOFException {
        if (bt0Var.readByte() != 34) {
            zg0.p("Failed requirement.");
            return null;
        }
        bt0 bt0Var2 = new bt0();
        while (true) {
            long jU = bt0Var.U(QUOTED_STRING_DELIMITERS);
            if (jU == -1) {
                return null;
            }
            if (bt0Var.r(jU) == 34) {
                bt0Var2.write(bt0Var, jU);
                bt0Var.readByte();
                return bt0Var2.readUtf8();
            }
            if (bt0Var.b == jU + 1) {
                return null;
            }
            bt0Var2.write(bt0Var, jU);
            bt0Var.readByte();
            bt0Var2.write(bt0Var, 1L);
        }
    }

    private static final String readToken(bt0 bt0Var) {
        long jU = bt0Var.U(TOKEN_DELIMITERS);
        if (jU == -1) {
            jU = bt0Var.b;
        }
        if (jU != 0) {
            return bt0Var.readString(jU, Charsets.UTF_8);
        }
        return null;
    }

    public static final void receiveHeaders(@NotNull wr1 wr1Var, @NotNull vm4 vm4Var, @NotNull zh4 zh4Var) {
        List listUnmodifiableList;
        wr1Var.getClass();
        vm4Var.getClass();
        zh4Var.getClass();
        if (wr1Var == wr1.Z8) {
            return;
        }
        Pattern pattern = vr1.j;
        List listM = zh4Var.m("Set-Cookie");
        int size = listM.size();
        ArrayList arrayList = null;
        for (int i2 = 0; i2 < size; i2++) {
            String str = (String) listM.get(i2);
            str.getClass();
            vr1 vr1VarB = tr1.b(System.currentTimeMillis(), vm4Var, str);
            if (vr1VarB != null) {
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                arrayList.add(vr1VarB);
            }
        }
        if (arrayList != null) {
            listUnmodifiableList = Collections.unmodifiableList(arrayList);
            listUnmodifiableList.getClass();
        } else {
            listUnmodifiableList = EmptyList.INSTANCE;
        }
        if (listUnmodifiableList.isEmpty()) {
            return;
        }
        wr1Var.n(vm4Var, listUnmodifiableList);
    }

    private static final boolean skipCommasAndWhitespace(bt0 bt0Var) {
        boolean z = false;
        while (!bt0Var.exhausted()) {
            byte bR = bt0Var.r(0L);
            if (bR == 44) {
                bt0Var.readByte();
                z = true;
            } else {
                if (bR != 32 && bR != 9) {
                    break;
                }
                bt0Var.readByte();
            }
        }
        return z;
    }

    private static final boolean startsWith(bt0 bt0Var, byte b) {
        return !bt0Var.exhausted() && bt0Var.r(0L) == b;
    }
}
