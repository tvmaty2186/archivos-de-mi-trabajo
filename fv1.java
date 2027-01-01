package defpackage;

import android.util.Base64;
import android.util.JsonReader;
import com.tapjoy.TJKeyValueStorageKt;
import java.io.IOException;
import java.io.StringReader;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public final class fv1 {
    public static final aa4 a;

    static {
        oj5 oj5Var = new oj5();
        v40 v40Var = v40.a;
        oj5Var.a(dv1.class, v40Var);
        oj5Var.a(a70.class, v40Var);
        b50 b50Var = b50.a;
        oj5Var.a(cv1.class, b50Var);
        oj5Var.a(k70.class, b50Var);
        y40 y40Var = y40.a;
        oj5Var.a(ku1.class, y40Var);
        oj5Var.a(l70.class, y40Var);
        z40 z40Var = z40.a;
        oj5Var.a(ju1.class, z40Var);
        oj5Var.a(m70.class, z40Var);
        r50 r50Var = r50.a;
        oj5Var.a(bv1.class, r50Var);
        oj5Var.a(r80.class, r50Var);
        q50 q50Var = q50.a;
        oj5Var.a(av1.class, q50Var);
        oj5Var.a(p80.class, q50Var);
        a50 a50Var = a50.a;
        oj5Var.a(lu1.class, a50Var);
        oj5Var.a(o70.class, a50Var);
        l50 l50Var = l50.a;
        oj5Var.a(zu1.class, l50Var);
        oj5Var.a(q70.class, l50Var);
        c50 c50Var = c50.a;
        oj5Var.a(tu1.class, c50Var);
        oj5Var.a(s70.class, c50Var);
        e50 e50Var = e50.a;
        oj5Var.a(ru1.class, e50Var);
        oj5Var.a(t70.class, e50Var);
        h50 h50Var = h50.a;
        oj5Var.a(qu1.class, h50Var);
        oj5Var.a(b80.class, h50Var);
        i50 i50Var = i50.a;
        oj5Var.a(pu1.class, i50Var);
        oj5Var.a(d80.class, i50Var);
        f50 f50Var = f50.a;
        oj5Var.a(nu1.class, f50Var);
        oj5Var.a(x70.class, f50Var);
        t40 t40Var = t40.a;
        oj5Var.a(fu1.class, t40Var);
        oj5Var.a(d70.class, t40Var);
        s40 s40Var = s40.a;
        oj5Var.a(eu1.class, s40Var);
        oj5Var.a(e70.class, s40Var);
        g50 g50Var = g50.a;
        oj5Var.a(ou1.class, g50Var);
        oj5Var.a(z70.class, g50Var);
        d50 d50Var = d50.a;
        oj5Var.a(mu1.class, d50Var);
        oj5Var.a(v70.class, d50Var);
        u40 u40Var = u40.a;
        oj5Var.a(gu1.class, u40Var);
        oj5Var.a(g70.class, u40Var);
        j50 j50Var = j50.a;
        oj5Var.a(su1.class, j50Var);
        oj5Var.a(f80.class, j50Var);
        k50 k50Var = k50.a;
        oj5Var.a(uu1.class, k50Var);
        oj5Var.a(h80.class, k50Var);
        m50 m50Var = m50.a;
        oj5Var.a(vu1.class, m50Var);
        oj5Var.a(i80.class, m50Var);
        p50 p50Var = p50.a;
        oj5Var.a(yu1.class, p50Var);
        oj5Var.a(n80.class, p50Var);
        n50 n50Var = n50.a;
        oj5Var.a(xu1.class, n50Var);
        oj5Var.a(k80.class, n50Var);
        o50 o50Var = o50.a;
        oj5Var.a(wu1.class, o50Var);
        oj5Var.a(l80.class, o50Var);
        w40 w40Var = w40.a;
        oj5Var.a(iu1.class, w40Var);
        oj5Var.a(h70.class, w40Var);
        x40 x40Var = x40.a;
        oj5Var.a(hu1.class, x40Var);
        oj5Var.a(i70.class, x40Var);
        oj5Var.d = true;
        a = new aa4(oj5Var, 19);
    }

    public static d80 a(JsonReader jsonReader) throws IOException {
        c80 c80VarA = pu1.a();
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.getClass();
            switch (strNextName) {
                case "offset":
                    c80VarA.d(jsonReader.nextLong());
                    break;
                case "symbol":
                    c80VarA.f(jsonReader.nextString());
                    break;
                case "pc":
                    c80VarA.e(jsonReader.nextLong());
                    break;
                case "file":
                    c80VarA.b(jsonReader.nextString());
                    break;
                case "importance":
                    c80VarA.c(jsonReader.nextInt());
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
        jsonReader.endObject();
        return c80VarA.a();
    }

    public static g70 b(JsonReader jsonReader) throws IOException {
        f70 f70VarA = gu1.a();
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.getClass();
            if (strNextName.equals(TJKeyValueStorageKt.KEY)) {
                f70VarA.b(jsonReader.nextString());
            } else if (strNextName.equals("value")) {
                f70VarA.c(jsonReader.nextString());
            } else {
                jsonReader.skipValue();
            }
        }
        jsonReader.endObject();
        return f70VarA.a();
    }

    public static d70 c(JsonReader jsonReader) throws IOException {
        c70 c70VarA = fu1.a();
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.getClass();
            switch (strNextName) {
                case "buildIdMappingForArch":
                    c70VarA.b(d(jsonReader, new qh1(9)));
                    break;
                case "pid":
                    c70VarA.d(jsonReader.nextInt());
                    break;
                case "pss":
                    c70VarA.f(jsonReader.nextLong());
                    break;
                case "rss":
                    c70VarA.h(jsonReader.nextLong());
                    break;
                case "timestamp":
                    c70VarA.i(jsonReader.nextLong());
                    break;
                case "processName":
                    c70VarA.e(jsonReader.nextString());
                    break;
                case "reasonCode":
                    c70VarA.g(jsonReader.nextInt());
                    break;
                case "traceFile":
                    c70VarA.j(jsonReader.nextString());
                    break;
                case "importance":
                    c70VarA.c(jsonReader.nextInt());
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
        jsonReader.endObject();
        return c70VarA.a();
    }

    public static List d(JsonReader jsonReader, qh1 qh1Var) throws IOException {
        ArrayList arrayList = new ArrayList();
        jsonReader.beginArray();
        while (jsonReader.hasNext()) {
            arrayList.add(qh1Var.h(jsonReader));
        }
        jsonReader.endArray();
        return Collections.unmodifiableList(arrayList);
    }

    public static q70 e(JsonReader jsonReader) throws IOException {
        p70 p70VarA = zu1.a();
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.getClass();
            switch (strNextName) {
                case "device":
                    g80 g80VarA = uu1.a();
                    jsonReader.beginObject();
                    while (jsonReader.hasNext()) {
                        String strNextName2 = jsonReader.nextName();
                        strNextName2.getClass();
                        switch (strNextName2) {
                            case "batteryLevel":
                                g80VarA.b(Double.valueOf(jsonReader.nextDouble()));
                                break;
                            case "batteryVelocity":
                                g80VarA.c(jsonReader.nextInt());
                                break;
                            case "orientation":
                                g80VarA.e(jsonReader.nextInt());
                                break;
                            case "diskUsed":
                                g80VarA.d(jsonReader.nextLong());
                                break;
                            case "ramUsed":
                                g80VarA.g(jsonReader.nextLong());
                                break;
                            case "proximityOn":
                                g80VarA.f(jsonReader.nextBoolean());
                                break;
                            default:
                                jsonReader.skipValue();
                                break;
                        }
                    }
                    jsonReader.endObject();
                    p70VarA.c(g80VarA.a());
                    break;
                case "rollouts":
                    m80 m80VarA = yu1.a();
                    jsonReader.beginObject();
                    while (jsonReader.hasNext()) {
                        String strNextName3 = jsonReader.nextName();
                        strNextName3.getClass();
                        if (strNextName3.equals("assignments")) {
                            m80VarA.b(d(jsonReader, new qh1(11)));
                        } else {
                            jsonReader.skipValue();
                        }
                    }
                    jsonReader.endObject();
                    p70VarA.e(m80VarA.a());
                    break;
                case "app":
                    r70 r70VarA = tu1.a();
                    jsonReader.beginObject();
                    while (jsonReader.hasNext()) {
                        String strNextName4 = jsonReader.nextName();
                        strNextName4.getClass();
                        switch (strNextName4) {
                            case "appProcessDetails":
                                ArrayList arrayList = new ArrayList();
                                jsonReader.beginArray();
                                while (jsonReader.hasNext()) {
                                    arrayList.add(g(jsonReader));
                                }
                                jsonReader.endArray();
                                r70VarA.b(Collections.unmodifiableList(arrayList));
                                break;
                            case "background":
                                r70VarA.c(Boolean.valueOf(jsonReader.nextBoolean()));
                                break;
                            case "execution":
                                x72 x72VarA = ru1.a();
                                jsonReader.beginObject();
                                while (jsonReader.hasNext()) {
                                    String strNextName5 = jsonReader.nextName();
                                    strNextName5.getClass();
                                    switch (strNextName5) {
                                        case "appExitInfo":
                                            x72VarA.i(c(jsonReader));
                                            break;
                                        case "threads":
                                            x72VarA.m(d(jsonReader, new qh1(12)));
                                            break;
                                        case "signal":
                                            y70 y70VarA = ou1.a();
                                            jsonReader.beginObject();
                                            while (jsonReader.hasNext()) {
                                                String strNextName6 = jsonReader.nextName();
                                                strNextName6.getClass();
                                                switch (strNextName6) {
                                                    case "address":
                                                        y70VarA.b(jsonReader.nextLong());
                                                        break;
                                                    case "code":
                                                        y70VarA.c(jsonReader.nextString());
                                                        break;
                                                    case "name":
                                                        y70VarA.d(jsonReader.nextString());
                                                        break;
                                                    default:
                                                        jsonReader.skipValue();
                                                        break;
                                                }
                                            }
                                            jsonReader.endObject();
                                            x72VarA.l(y70VarA.a());
                                            break;
                                        case "binaries":
                                            x72VarA.j(d(jsonReader, new qh1(13)));
                                            break;
                                        case "exception":
                                            x72VarA.k(f(jsonReader));
                                            break;
                                        default:
                                            jsonReader.skipValue();
                                            break;
                                    }
                                }
                                jsonReader.endObject();
                                r70VarA.f(x72VarA.c());
                                break;
                            case "internalKeys":
                                ArrayList arrayList2 = new ArrayList();
                                jsonReader.beginArray();
                                while (jsonReader.hasNext()) {
                                    arrayList2.add(b(jsonReader));
                                }
                                jsonReader.endArray();
                                r70VarA.g(Collections.unmodifiableList(arrayList2));
                                break;
                            case "customAttributes":
                                ArrayList arrayList3 = new ArrayList();
                                jsonReader.beginArray();
                                while (jsonReader.hasNext()) {
                                    arrayList3.add(b(jsonReader));
                                }
                                jsonReader.endArray();
                                r70VarA.e(Collections.unmodifiableList(arrayList3));
                                break;
                            case "uiOrientation":
                                r70VarA.h(jsonReader.nextInt());
                                break;
                            case "currentProcessDetails":
                                r70VarA.d(g(jsonReader));
                                break;
                            default:
                                jsonReader.skipValue();
                                break;
                        }
                    }
                    jsonReader.endObject();
                    p70VarA.b(r70VarA.a());
                    break;
                case "log":
                    h9c h9cVarA = vu1.a();
                    jsonReader.beginObject();
                    while (jsonReader.hasNext()) {
                        if (jsonReader.nextName().equals("content")) {
                            h9cVarA.E(jsonReader.nextString());
                        } else {
                            jsonReader.skipValue();
                        }
                    }
                    jsonReader.endObject();
                    p70VarA.d(h9cVarA.u());
                    break;
                case "type":
                    p70VarA.g(jsonReader.nextString());
                    break;
                case "timestamp":
                    p70VarA.f(jsonReader.nextLong());
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
        jsonReader.endObject();
        return p70VarA.a();
    }

    public static x70 f(JsonReader jsonReader) throws IOException {
        w70 w70VarA = nu1.a();
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.getClass();
            switch (strNextName) {
                case "frames":
                    w70VarA.c(d(jsonReader, new qh1(15)));
                    break;
                case "reason":
                    w70VarA.e(jsonReader.nextString());
                    break;
                case "type":
                    w70VarA.f(jsonReader.nextString());
                    break;
                case "causedBy":
                    w70VarA.b(f(jsonReader));
                    break;
                case "overflowCount":
                    w70VarA.d(jsonReader.nextInt());
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
        jsonReader.endObject();
        return w70VarA.a();
    }

    public static f80 g(JsonReader jsonReader) throws IOException {
        e80 e80Var = new e80();
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.getClass();
            switch (strNextName) {
                case "pid":
                    e80Var.b = jsonReader.nextInt();
                    e80Var.e = (byte) (e80Var.e | 1);
                    break;
                case "processName":
                    String strNextString = jsonReader.nextString();
                    if (strNextString == null) {
                        j2b.o("Null processName");
                        return null;
                    }
                    e80Var.a = strNextString;
                    break;
                    break;
                case "defaultProcess":
                    e80Var.d = jsonReader.nextBoolean();
                    e80Var.e = (byte) (e80Var.e | 4);
                    break;
                case "importance":
                    e80Var.c = jsonReader.nextInt();
                    e80Var.e = (byte) (e80Var.e | 2);
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
        jsonReader.endObject();
        return e80Var.a();
    }

    /* JADX WARN: Code duplicated, block: B:162:0x0248  */
    public static a70 h(JsonReader jsonReader) throws IOException {
        byte b;
        Charset charset = dv1.a;
        z60 z60Var = new z60();
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.getClass();
            switch (strNextName) {
                case "ndkPayload":
                    pz pzVarA = iu1.a();
                    jsonReader.beginObject();
                    while (jsonReader.hasNext()) {
                        String strNextName2 = jsonReader.nextName();
                        strNextName2.getClass();
                        if (strNextName2.equals("files")) {
                            pzVarA.i0(d(jsonReader, new qh1(10)));
                        } else if (strNextName2.equals("orgId")) {
                            pzVarA.l0(jsonReader.nextString());
                        } else {
                            jsonReader.skipValue();
                        }
                    }
                    jsonReader.endObject();
                    z60Var.k = pzVarA.Q();
                    continue;
                    break;
                case "sdkVersion":
                    String strNextString = jsonReader.nextString();
                    if (strNextString == null) {
                        j2b.o("Null sdkVersion");
                        return null;
                    }
                    z60Var.a = strNextString;
                    break;
                    break;
                case "appQualitySessionId":
                    z60Var.g = jsonReader.nextString();
                    break;
                case "appExitInfo":
                    z60Var.l = c(jsonReader);
                    break;
                case "buildVersion":
                    String strNextString2 = jsonReader.nextString();
                    if (strNextString2 == null) {
                        j2b.o("Null buildVersion");
                        return null;
                    }
                    z60Var.f4697h = strNextString2;
                    break;
                    break;
                case "firebaseAuthenticationToken":
                    z60Var.f = jsonReader.nextString();
                    break;
                case "gmpAppId":
                    String strNextString3 = jsonReader.nextString();
                    if (strNextString3 == null) {
                        j2b.o("Null gmpAppId");
                        return null;
                    }
                    z60Var.b = strNextString3;
                    break;
                    break;
                case "installationUuid":
                    String strNextString4 = jsonReader.nextString();
                    if (strNextString4 == null) {
                        j2b.o("Null installationUuid");
                        return null;
                    }
                    z60Var.d = strNextString4;
                    break;
                    break;
                case "firebaseInstallationId":
                    z60Var.e = jsonReader.nextString();
                    break;
                case "platform":
                    z60Var.c = jsonReader.nextInt();
                    z60Var.m = (byte) (z60Var.m | 1);
                    break;
                case "displayVersion":
                    String strNextString5 = jsonReader.nextString();
                    if (strNextString5 == null) {
                        j2b.o("Null displayVersion");
                        return null;
                    }
                    z60Var.f4698i = strNextString5;
                    break;
                    break;
                case "session":
                    j70 j70Var = new j70();
                    j70Var.f = false;
                    j70Var.m = (byte) (j70Var.m | 2);
                    jsonReader.beginObject();
                    while (jsonReader.hasNext()) {
                        String strNextName3 = jsonReader.nextName();
                        strNextName3.getClass();
                        switch (strNextName3) {
                            case "startedAt":
                                j70Var.d = jsonReader.nextLong();
                                j70Var.m = (byte) (j70Var.m | 1);
                                break;
                            case "appQualitySessionId":
                                j70Var.c = jsonReader.nextString();
                                break;
                            case "identifier":
                                j70Var.b = new String(Base64.decode(jsonReader.nextString(), 2), dv1.a);
                                break;
                            case "endedAt":
                                j70Var.e = Long.valueOf(jsonReader.nextLong());
                                break;
                            case "device":
                                n70 n70Var = new n70();
                                jsonReader.beginObject();
                                while (jsonReader.hasNext()) {
                                    String strNextName4 = jsonReader.nextName();
                                    strNextName4.getClass();
                                    switch (strNextName4) {
                                        case "simulator":
                                            n70Var.f = jsonReader.nextBoolean();
                                            n70Var.j = (byte) (n70Var.j | 16);
                                            break;
                                        case "manufacturer":
                                            String strNextString6 = jsonReader.nextString();
                                            if (strNextString6 == null) {
                                                j2b.o("Null manufacturer");
                                                return null;
                                            }
                                            n70Var.f3709h = strNextString6;
                                            break;
                                            break;
                                        case "ram":
                                            n70Var.d = jsonReader.nextLong();
                                            n70Var.j = (byte) (n70Var.j | 4);
                                            break;
                                        case "arch":
                                            n70Var.a = jsonReader.nextInt();
                                            n70Var.j = (byte) (n70Var.j | 1);
                                            break;
                                        case "diskSpace":
                                            n70Var.e = jsonReader.nextLong();
                                            n70Var.j = (byte) (n70Var.j | 8);
                                            break;
                                        case "cores":
                                            n70Var.c = jsonReader.nextInt();
                                            n70Var.j = (byte) (n70Var.j | 2);
                                            break;
                                        case "model":
                                            String strNextString7 = jsonReader.nextString();
                                            if (strNextString7 == null) {
                                                j2b.o("Null model");
                                                return null;
                                            }
                                            n70Var.b = strNextString7;
                                            break;
                                            break;
                                        case "state":
                                            n70Var.g = jsonReader.nextInt();
                                            n70Var.j = (byte) (n70Var.j | 32);
                                            break;
                                        case "modelClass":
                                            String strNextString8 = jsonReader.nextString();
                                            if (strNextString8 == null) {
                                                j2b.o("Null modelClass");
                                                return null;
                                            }
                                            n70Var.f3710i = strNextString8;
                                            break;
                                            break;
                                        default:
                                            jsonReader.skipValue();
                                            break;
                                    }
                                }
                                jsonReader.endObject();
                                j70Var.j = n70Var.a();
                                break;
                            case "events":
                                ArrayList arrayList = new ArrayList();
                                jsonReader.beginArray();
                                while (jsonReader.hasNext()) {
                                    arrayList.add(e(jsonReader));
                                }
                                jsonReader.endArray();
                                j70Var.k = Collections.unmodifiableList(arrayList);
                                break;
                            case "os":
                                o80 o80Var = new o80();
                                jsonReader.beginObject();
                                while (jsonReader.hasNext()) {
                                    String strNextName5 = jsonReader.nextName();
                                    strNextName5.getClass();
                                    switch (strNextName5) {
                                        case "buildVersion":
                                            String strNextString9 = jsonReader.nextString();
                                            if (strNextString9 == null) {
                                                j2b.o("Null buildVersion");
                                                return null;
                                            }
                                            o80Var.c = strNextString9;
                                            break;
                                            break;
                                        case "jailbroken":
                                            o80Var.d = jsonReader.nextBoolean();
                                            o80Var.e = (byte) (o80Var.e | 2);
                                            break;
                                        case "version":
                                            String strNextString10 = jsonReader.nextString();
                                            if (strNextString10 == null) {
                                                j2b.o("Null version");
                                                return null;
                                            }
                                            o80Var.b = strNextString10;
                                            break;
                                            break;
                                        case "platform":
                                            o80Var.a = jsonReader.nextInt();
                                            o80Var.e = (byte) (o80Var.e | 1);
                                            break;
                                        default:
                                            jsonReader.skipValue();
                                            break;
                                    }
                                }
                                jsonReader.endObject();
                                j70Var.f3375i = o80Var.a();
                                break;
                            case "app":
                                jsonReader.beginObject();
                                String strNextString11 = null;
                                String strNextString12 = null;
                                String strNextString13 = null;
                                String strNextString14 = null;
                                String strNextString15 = null;
                                String strNextString16 = null;
                                while (true) {
                                    if (!jsonReader.hasNext()) {
                                        jsonReader.endObject();
                                        if (strNextString11 != null && strNextString12 != null) {
                                            j70Var.g = new l70(strNextString11, strNextString12, strNextString13, strNextString14, strNextString15, strNextString16);
                                            break;
                                        }
                                        StringBuilder sb = new StringBuilder();
                                        if (strNextString11 == null) {
                                            sb.append(" identifier");
                                        }
                                        if (strNextString12 == null) {
                                            sb.append(" version");
                                        }
                                        j2b.h(v10.h(sb, "Missing required properties:"));
                                        return null;
                                    }
                                    String strNextName6 = jsonReader.nextName();
                                    strNextName6.getClass();
                                    switch (strNextName6.hashCode()) {
                                        case -1618432855:
                                            if (!strNextName6.equals("identifier")) {
                                                b = -1;
                                            } else {
                                                b = 0;
                                            }
                                            break;
                                        case -519438642:
                                            if (!strNextName6.equals("developmentPlatform")) {
                                                b = -1;
                                            } else {
                                                b = 1;
                                            }
                                            break;
                                        case 213652010:
                                            if (!strNextName6.equals("developmentPlatformVersion")) {
                                                b = -1;
                                            } else {
                                                b = 2;
                                            }
                                            break;
                                        case 351608024:
                                            b = !strNextName6.equals("version") ? (byte) -1 : (byte) 3;
                                            break;
                                        case 719853845:
                                            b = !strNextName6.equals("installationUuid") ? (byte) -1 : (byte) 4;
                                            break;
                                        case 1975623094:
                                            b = !strNextName6.equals("displayVersion") ? (byte) -1 : (byte) 5;
                                            break;
                                        default:
                                            b = -1;
                                            break;
                                    }
                                    switch (b) {
                                        case 0:
                                            strNextString11 = jsonReader.nextString();
                                            if (strNextString11 == null) {
                                                j2b.o("Null identifier");
                                                return null;
                                            }
                                            break;
                                            break;
                                        case 1:
                                            strNextString15 = jsonReader.nextString();
                                            break;
                                        case 2:
                                            strNextString16 = jsonReader.nextString();
                                            break;
                                        case 3:
                                            strNextString12 = jsonReader.nextString();
                                            if (strNextString12 == null) {
                                                j2b.o("Null version");
                                                return null;
                                            }
                                            break;
                                            break;
                                        case 4:
                                            strNextString14 = jsonReader.nextString();
                                            break;
                                        case 5:
                                            strNextString13 = jsonReader.nextString();
                                            break;
                                        default:
                                            jsonReader.skipValue();
                                            break;
                                    }
                                }
                                break;
                            case "user":
                                q80 q80VarA = bv1.a();
                                jsonReader.beginObject();
                                while (jsonReader.hasNext()) {
                                    if (jsonReader.nextName().equals("identifier")) {
                                        q80VarA.c(jsonReader.nextString());
                                    } else {
                                        jsonReader.skipValue();
                                    }
                                }
                                jsonReader.endObject();
                                j70Var.f3374h = q80VarA.a();
                                break;
                            case "generator":
                                String strNextString17 = jsonReader.nextString();
                                if (strNextString17 == null) {
                                    j2b.o("Null generator");
                                    return null;
                                }
                                j70Var.a = strNextString17;
                                break;
                                break;
                            case "crashed":
                                j70Var.f = jsonReader.nextBoolean();
                                j70Var.m = (byte) (j70Var.m | 2);
                                break;
                            case "generatorType":
                                j70Var.l = jsonReader.nextInt();
                                j70Var.m = (byte) (j70Var.m | 4);
                                break;
                            default:
                                jsonReader.skipValue();
                                break;
                        }
                    }
                    jsonReader.endObject();
                    z60Var.j = j70Var.a();
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
        jsonReader.endObject();
        return z60Var.a();
    }

    public static a70 i(String str) {
        try {
            JsonReader jsonReader = new JsonReader(new StringReader(str));
            try {
                a70 a70VarH = h(jsonReader);
                jsonReader.close();
                return a70VarH;
            } catch (Throwable th) {
                try {
                    jsonReader.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        } catch (IllegalStateException e) {
            throw new IOException(e);
        }
    }
}
