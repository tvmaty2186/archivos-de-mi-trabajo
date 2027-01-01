package com.mbridge.msdk.foundation.same.net.utils;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public class a {
    public static String a(com.mbridge.msdk.foundation.same.net.exception.a aVar) {
        if (aVar == null) {
            return "Network error,Load failed";
        }
        try {
            int i2 = aVar.a;
            com.mbridge.msdk.foundation.same.net.toolbox.a aVar2 = aVar.c;
            int i3 = aVar2 != null ? aVar2.d : 0;
            if (i2 == -2) {
                return "Network is canceled";
            }
            if (i2 == 15) {
                return "Network error,I/O exception contents null";
            }
            if (i2 == 880023) {
                return "timeout";
            }
            if (i2 == 880041) {
                return "Network error,UnknownHostException";
            }
            switch (i2) {
                case 1:
                    return "Network error,Load failed";
                case 2:
                    return "Network error,I/O exception";
                case 3:
                    return "Network error,timeout exception";
                case 4:
                    return "Network unknown error";
                case 5:
                    return "Network error，https is not work,please check your phone time";
                case 6:
                    if (i3 == 0) {
                        return "Network error,please check ";
                    }
                    return "Network error,please check state code " + i3;
                case 7:
                    if (i3 == 0) {
                        return "The server returns an exception ";
                    }
                    return "The server returns an exception state code " + i3;
                case 8:
                    return "Cast exception, return data can not be casted correctly";
                default:
                    switch (i2) {
                        case 10:
                            return "Network error,socket timeout exception";
                        case 11:
                            return "Network error，sslp exception";
                        case 12:
                            return "Network error,ConnectException";
                        case 13:
                            if (aVar2 == null) {
                                return "Unknown socket exception";
                            }
                            byte[] bArr = aVar2.a;
                            return bArr != null ? new String(bArr) : "Socket exception message is NULL";
                        default:
                            return "Network error,unknown";
                    }
            }
        } catch (Exception e) {
            e.printStackTrace();
            return "Network error,Load failed";
        }
    }
}
