package com.google.common.net;

import defpackage.hya;
import defpackage.i51;
import defpackage.xz8;
import defpackage.zg0;
import java.io.Serializable;
import java.util.Arrays;
import org.slf4j.Marker;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class HostAndPort implements Serializable {
    private static final int NO_PORT = -1;
    private static final long serialVersionUID = 0;
    private final boolean hasBracketlessColons;
    private final String host;
    private final int port;

    private HostAndPort(String str, int i2, boolean z) {
        this.host = str;
        this.port = i2;
        this.hasBracketlessColons = z;
    }

    public static HostAndPort fromHost(String str) {
        HostAndPort hostAndPortFromString = fromString(str);
        xz8.k(!hostAndPortFromString.hasPort(), "Host has a port: %s", str);
        return hostAndPortFromString;
    }

    public static HostAndPort fromParts(String str, int i2) {
        xz8.g(i2, "Port out of range: %s", isValidPort(i2));
        HostAndPort hostAndPortFromString = fromString(str);
        xz8.k(!hostAndPortFromString.hasPort(), "Host has a port: %s", str);
        return new HostAndPort(hostAndPortFromString.host, i2, hostAndPortFromString.hasBracketlessColons);
    }

    /* JADX WARN: Code duplicated, block: B:16:0x003d  */
    /* JADX WARN: Code duplicated, block: B:21:0x004c  */
    /* JADX WARN: Code duplicated, block: B:23:0x0058  */
    /* JADX WARN: Code duplicated, block: B:26:0x0063 A[LOOP:0: B:22:0x0056->B:26:0x0063, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:27:0x0066 A[EDGE_INSN: B:27:0x0066->B:28:0x0067 BREAK  A[LOOP:0: B:22:0x0056->B:26:0x0063]] */
    /* JADX WARN: Code duplicated, block: B:38:0x0066 A[SYNTHETIC] */
    public static HostAndPort fromString(String str) {
        String str2;
        boolean z;
        String strSubstring;
        String strSubstring2;
        i51 i51Var;
        int length;
        str.getClass();
        int i2 = -1;
        boolean z2 = true;
        if (!str.startsWith("[")) {
            int iIndexOf = str.indexOf(58);
            if (iIndexOf >= 0) {
                int i3 = iIndexOf + 1;
                if (str.indexOf(58, i3) == -1) {
                    strSubstring2 = str.substring(0, iIndexOf);
                    strSubstring = str.substring(i3);
                }
                if (strSubstring != null && !strSubstring.isEmpty()) {
                    if (strSubstring.startsWith(Marker.ANY_NON_NULL_MARKER)) {
                        z2 = false;
                        break;
                    }
                    i51Var = i51.c;
                    i51Var.getClass();
                    for (length = strSubstring.length() - 1; length >= 0; length--) {
                        if (!i51Var.c(strSubstring.charAt(length))) {
                            z2 = false;
                            break;
                        }
                    }
                    xz8.k(z2, "Unparseable port number: %s", str);
                    try {
                        i2 = Integer.parseInt(strSubstring);
                        xz8.k(isValidPort(i2), "Port number out of range: %s", str);
                    } catch (NumberFormatException unused) {
                        zg0.p("Unparseable port number: ".concat(str));
                        return null;
                    }
                }
                return new HostAndPort(str2, i2, z);
            }
            str2 = str;
            z = iIndexOf >= 0;
            strSubstring = null;
            if (strSubstring != null) {
                if (strSubstring.startsWith(Marker.ANY_NON_NULL_MARKER)) {
                    z2 = false;
                    break;
                }
                i51Var = i51.c;
                i51Var.getClass();
                while (length >= 0) {
                    if (!i51Var.c(strSubstring.charAt(length))) {
                        z2 = false;
                        break;
                    }
                }
                xz8.k(z2, "Unparseable port number: %s", str);
                i2 = Integer.parseInt(strSubstring);
                xz8.k(isValidPort(i2), "Port number out of range: %s", str);
            }
            return new HostAndPort(str2, i2, z);
        }
        String[] hostAndPortFromBracketedHost = getHostAndPortFromBracketedHost(str);
        strSubstring2 = hostAndPortFromBracketedHost[0];
        strSubstring = hostAndPortFromBracketedHost[1];
        str2 = strSubstring2;
        z = false;
        if (strSubstring != null) {
            if (strSubstring.startsWith(Marker.ANY_NON_NULL_MARKER)) {
                z2 = false;
                break;
            }
            i51Var = i51.c;
            i51Var.getClass();
            while (length >= 0) {
                if (!i51Var.c(strSubstring.charAt(length))) {
                    z2 = false;
                    break;
                }
            }
            xz8.k(z2, "Unparseable port number: %s", str);
            i2 = Integer.parseInt(strSubstring);
            xz8.k(isValidPort(i2), "Port number out of range: %s", str);
        }
        return new HostAndPort(str2, i2, z);
    }

    private static String[] getHostAndPortFromBracketedHost(String str) {
        xz8.k(str.charAt(0) == '[', "Bracketed host-port string must start with a bracket: %s", str);
        int iIndexOf = str.indexOf(58);
        int iLastIndexOf = str.lastIndexOf(93);
        xz8.k(iIndexOf > -1 && iLastIndexOf > iIndexOf, "Invalid bracketed host/port: %s", str);
        String strSubstring = str.substring(1, iLastIndexOf);
        int i2 = iLastIndexOf + 1;
        if (i2 == str.length()) {
            return new String[]{strSubstring, ""};
        }
        xz8.k(str.charAt(i2) == ':', "Only a colon may follow a close bracket: %s", str);
        int i3 = iLastIndexOf + 2;
        for (int i4 = i3; i4 < str.length(); i4++) {
            xz8.k(Character.isDigit(str.charAt(i4)), "Port must be numeric: %s", str);
        }
        return new String[]{strSubstring, str.substring(i3)};
    }

    private static boolean isValidPort(int i2) {
        return i2 >= 0 && i2 <= 65535;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof HostAndPort) {
            HostAndPort hostAndPort = (HostAndPort) obj;
            if (hya.y(this.host, hostAndPort.host) && this.port == hostAndPort.port) {
                return true;
            }
        }
        return false;
    }

    public String getHost() {
        return this.host;
    }

    public int getPort() {
        xz8.t(hasPort());
        return this.port;
    }

    public int getPortOrDefault(int i2) {
        return hasPort() ? this.port : i2;
    }

    public boolean hasPort() {
        return this.port >= 0;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.host, Integer.valueOf(this.port)});
    }

    public HostAndPort requireBracketsForIPv6() {
        xz8.k(!this.hasBracketlessColons, "Possible bracketless IPv6 literal: %s", this.host);
        return this;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder(this.host.length() + 8);
        if (this.host.indexOf(58) >= 0) {
            sb.append('[');
            sb.append(this.host);
            sb.append(']');
        } else {
            sb.append(this.host);
        }
        if (hasPort()) {
            sb.append(':');
            sb.append(this.port);
        }
        return sb.toString();
    }

    public HostAndPort withDefaultPort(int i2) {
        xz8.i(isValidPort(i2));
        return hasPort() ? this : new HostAndPort(this.host, i2, this.hasBracketlessColons);
    }
}
