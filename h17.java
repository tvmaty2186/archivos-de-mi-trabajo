package defpackage;

import android.util.Base64;
import com.alibaba.sdk.android.oss.common.utils.HttpHeaders;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.WritableMap;
import com.facebook.react.modules.network.NetworkingModule;
import com.tapjoy.TJAdUnitConstants;
import java.io.IOException;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.regex.Pattern;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.d;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class h17 implements iy0 {
    public final /* synthetic */ NetworkingModule a;
    public final /* synthetic */ int b;
    public final /* synthetic */ ReactApplicationContext c;
    public final /* synthetic */ String d;
    public final /* synthetic */ String e;
    public final /* synthetic */ String f;
    public final /* synthetic */ boolean g;

    public h17(NetworkingModule networkingModule, int i2, ReactApplicationContext reactApplicationContext, String str, String str2, String str3, boolean z) {
        this.a = networkingModule;
        this.b = i2;
        this.c = reactApplicationContext;
        this.d = str;
        this.e = str2;
        this.f = str3;
        this.g = z;
    }

    @Override // defpackage.iy0
    public final void onFailure(fy0 fy0Var, IOException iOException) {
        fy0Var.getClass();
        NetworkingModule networkingModule = this.a;
        if (networkingModule.shuttingDown) {
            return;
        }
        int i2 = this.b;
        networkingModule.removeRequest(i2);
        String message = iOException.getMessage();
        if (message == null) {
            message = "Error while executing request: ".concat(iOException.getClass().getSimpleName());
        }
        yk7.M(this.c, i2, this.d, message, iOException);
    }

    @Override // defpackage.iy0
    public final void onResponse(fy0 fy0Var, fx8 fx8Var) {
        String str;
        e17 e17Var;
        fy0Var.getClass();
        fx8Var.getClass();
        zh4 zh4Var = fx8Var.f;
        NetworkingModule networkingModule = this.a;
        if (networkingModule.shuttingDown) {
            return;
        }
        int i2 = this.b;
        networkingModule.removeRequest(i2);
        int i3 = fx8Var.d;
        kx8 ix8Var = fx8Var.g;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        int size = zh4Var.size();
        for (int i4 = 0; i4 < size; i4++) {
            String strE = zh4Var.e(i4);
            if (linkedHashMap.containsKey(strE)) {
                linkedHashMap.put(strE, linkedHashMap.get(strE) + ", " + zh4Var.l(i4));
            } else {
                linkedHashMap.put(strE, zh4Var.l(i4));
            }
        }
        long contentLength = ix8Var != null ? ix8Var.getContentLength() : 0L;
        ReactApplicationContext reactApplicationContext = this.c;
        int i5 = this.b;
        String str2 = this.d;
        yk7.O(reactApplicationContext, i5, str2, this.e, i3, linkedHashMap, contentLength);
        ReactApplicationContext reactApplicationContext2 = this.c;
        cg6 cg6VarE = null;
        try {
            if (ix8Var == null) {
                yk7.M(reactApplicationContext2, i2, str2, "Response body is null", null);
                return;
            }
            String strC = zh4Var.c(HttpHeaders.CONTENT_ENCODING);
            if (strC == null) {
                strC = null;
            }
            if ("gzip".equalsIgnoreCase(strC)) {
                wc4 wc4Var = new wc4(ix8Var.getSource());
                String strC2 = zh4Var.c("Content-Type");
                if (strC2 == null) {
                    strC2 = null;
                }
                if (strC2 != null) {
                    Pattern pattern = cg6.e;
                    try {
                        cg6VarE = xz8.E(strC2);
                    } catch (IllegalArgumentException unused) {
                    }
                }
                jx8 jx8Var = kx8.Companion;
                in8 in8Var = new in8(wc4Var);
                jx8Var.getClass();
                ix8Var = new ix8(cg6VarE, -1L, in8Var);
            }
            Iterator it = networkingModule.responseHandlers.iterator();
            do {
                boolean zHasNext = it.hasNext();
                str = this.f;
                if (!zHasNext) {
                    if (this.g && Intrinsics.b(str, "text")) {
                        networkingModule.readWithProgress(i2, str2, ix8Var);
                        yk7.N(reactApplicationContext2, i2, str2, ix8Var.getContentLength());
                        return;
                    }
                    String strString = "";
                    if (Intrinsics.b(str, "text")) {
                        try {
                            strString = ix8Var.string();
                        } catch (IOException e) {
                            if (!d.q(fx8Var.a.b, "HEAD", true)) {
                                yk7.M(reactApplicationContext2, i2, str2, e.getMessage(), e);
                            }
                        }
                    } else if (Intrinsics.b(str, "base64")) {
                        strString = Base64.encodeToString(ix8Var.bytes(), 2);
                    }
                    yk7.I(reactApplicationContext2, i2, str2, strString, str);
                    yk7.N(reactApplicationContext2, i2, str2, ix8Var.getContentLength());
                    return;
                }
                e17Var = (e17) it.next();
                ((zn0) e17Var).getClass();
                str.getClass();
            } while (!str.equals("blob"));
            byte[] bArrBytes = ix8Var.bytes();
            bArrBytes.getClass();
            WritableMap writableMapCreateMap = Arguments.createMap();
            writableMapCreateMap.putString("blobId", ((zn0) e17Var).a.store(bArrBytes));
            writableMapCreateMap.putInt("offset", 0);
            writableMapCreateMap.putInt(TJAdUnitConstants.String.SIZE, bArrBytes.length);
            yk7.H(reactApplicationContext2, i2, str2, writableMapCreateMap, bArrBytes);
            yk7.N(reactApplicationContext2, i2, str2, ix8Var.getContentLength());
        } catch (IOException e2) {
            yk7.M(reactApplicationContext2, i2, str2, e2.getMessage(), e2);
        }
    }
}
