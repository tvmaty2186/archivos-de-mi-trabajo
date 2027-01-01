package com.bytedance.sdk.component.ul.zb;

import android.net.Uri;
import android.text.TextUtils;
import com.bytedance.sdk.component.zb.ycx.ea;
import com.bytedance.sdk.component.zb.ycx.lt;
import com.bytedance.sdk.component.zb.ycx.ok;
import com.bytedance.sdk.component.zb.ycx.syc;
import com.bytedance.sdk.component.zb.ycx.ul;
import com.bytedance.sdk.component.zb.ycx.xkz;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import java.io.IOException;
import java.net.URLEncoder;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public class zb extends sya {
    public static final com.bytedance.sdk.component.zb.ycx.ycx ycx = new com.bytedance.sdk.component.zb.ycx.ycx.C0080ycx().ycx().zb();
    public static final com.bytedance.sdk.component.zb.ycx.ycx zb = new com.bytedance.sdk.component.zb.ycx.ycx.C0080ycx().zb();
    private com.bytedance.sdk.component.zb.ycx.ycx ea;
    private boolean ok;
    private Map<String, String> ry;

    public zb(ea eaVar) {
        super(eaVar);
        this.ea = ycx;
        this.ok = false;
        this.ry = new HashMap();
    }

    @Override // com.bytedance.sdk.component.ul.zb.sya
    public com.bytedance.sdk.component.ul.zb ycx() {
        try {
            ok.ycx ycxVar = new ok.ycx();
            if (this.ok) {
                ycxVar.zb(this.fby);
            } else {
                ul.ycx ycxVar2 = new ul.ycx();
                Uri uri = Uri.parse(this.fby);
                ycxVar2.ycx(uri.getScheme());
                ycxVar2.zb(uri.getHost());
                String encodedPath = uri.getEncodedPath();
                if (!TextUtils.isEmpty(encodedPath)) {
                    if (encodedPath.startsWith("/")) {
                        encodedPath = encodedPath.substring(1);
                    }
                    ycxVar2.sya(encodedPath);
                }
                Set<String> queryParameterNames = uri.getQueryParameterNames();
                if (queryParameterNames != null && queryParameterNames.size() > 0) {
                    for (String str : queryParameterNames) {
                        this.ry.put(str, uri.getQueryParameter(str));
                    }
                }
                for (Map.Entry<String, String> entry : this.ry.entrySet()) {
                    String key = entry.getKey();
                    String value = entry.getValue();
                    if (!TextUtils.isEmpty(key)) {
                        String strEncode = URLEncoder.encode(key, C.UTF8_NAME);
                        if (value == null) {
                            value = "";
                        }
                        ycxVar2.ycx(strEncode, URLEncoder.encode(value, C.UTF8_NAME));
                    }
                }
                ycxVar.ycx(ycxVar2.zb());
            }
            zb(ycxVar);
            ycx(ycxVar);
            ycxVar.ycx(this.ea);
            ycxVar.ycx((Object) dj());
            xkz xkzVarZb = this.sya.ycx(ycxVar.ycx().zb()).zb();
            if (xkzVarZb == null) {
                return null;
            }
            ycx(xkzVarZb.jw());
            HashMap map = new HashMap();
            lt ltVarUl = xkzVarZb.ul();
            if (ltVarUl != null) {
                for (int i2 = 0; i2 < ltVarUl.ycx(); i2++) {
                    map.put(ltVarUl.ycx(i2), ltVarUl.zb(i2));
                }
            }
            syc sycVarLt = xkzVarZb.lt();
            return new com.bytedance.sdk.component.ul.zb(xkzVarZb.dj(), xkzVarZb.sya(), xkzVarZb.lud(), map, sycVarLt != null ? sycVarLt.zb() : "", xkzVarZb.zb(), xkzVarZb.ycx());
        } catch (Throwable th) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgLpoOrGbJhUTDE4IUtGZe9iiWFqhm1Q==", "fOs5sBu5atKURcU=", "XvYolhaobO6OXtJPghCs", 258);
            return null;
        }
    }

    @Override // com.bytedance.sdk.component.ul.zb.sya
    public void ycx(final com.bytedance.sdk.component.ul.ycx.ycx ycxVar) {
        try {
            ok.ycx ycxVar2 = new ok.ycx();
            if (this.ok) {
                ycxVar2.zb(this.fby);
            } else {
                ul.ycx ycxVar3 = new ul.ycx();
                Uri uri = Uri.parse(this.fby);
                ycxVar3.ycx(uri.getScheme());
                ycxVar3.zb(uri.getHost());
                String encodedPath = uri.getEncodedPath();
                if (!TextUtils.isEmpty(encodedPath)) {
                    if (encodedPath.startsWith("/")) {
                        encodedPath = encodedPath.substring(1);
                    }
                    ycxVar3.sya(encodedPath);
                }
                Set<String> queryParameterNames = uri.getQueryParameterNames();
                if (queryParameterNames != null && queryParameterNames.size() > 0) {
                    for (String str : queryParameterNames) {
                        this.ry.put(str, uri.getQueryParameter(str));
                    }
                }
                for (Map.Entry<String, String> entry : this.ry.entrySet()) {
                    String key = entry.getKey();
                    String value = entry.getValue();
                    if (!TextUtils.isEmpty(key)) {
                        String strEncode = URLEncoder.encode(key, C.UTF8_NAME);
                        if (value == null) {
                            value = "";
                        }
                        ycxVar3.ycx(strEncode, URLEncoder.encode(value, C.UTF8_NAME));
                    }
                }
                ycxVar2.ycx(ycxVar3.zb());
            }
            zb(ycxVar2);
            ycx(ycxVar2);
            ycxVar2.ycx(this.ea);
            ycxVar2.ycx((Object) dj());
            if (!TextUtils.isEmpty(this.lud)) {
                ycxVar2.ycx(this.lud);
            }
            int i2 = this.lt;
            if (i2 > 0) {
                ycxVar2.ycx(i2);
            }
            this.sya.ycx(ycxVar2.ycx().zb()).ycx(new com.bytedance.sdk.component.zb.ycx.sya() { // from class: com.bytedance.sdk.component.ul.zb.zb.1
                @Override // com.bytedance.sdk.component.zb.ycx.sya
                public void ycx(com.bytedance.sdk.component.zb.ycx.zb zbVar, xkz xkzVar) throws IOException {
                    if (ycxVar != null) {
                        HashMap map = new HashMap();
                        if (xkzVar != null) {
                            zb.this.ycx(xkzVar.jw());
                            lt ltVarUl = xkzVar.ul();
                            if (ltVarUl != null) {
                                for (int i3 = 0; i3 < ltVarUl.ycx(); i3++) {
                                    map.put(ltVarUl.ycx(i3), ltVarUl.zb(i3));
                                }
                            }
                            syc sycVarLt = xkzVar.lt();
                            ycxVar.ycx(zb.this, new com.bytedance.sdk.component.ul.zb(xkzVar.dj(), xkzVar.sya(), xkzVar.lud(), map, sycVarLt == null ? "" : sycVarLt.zb(), xkzVar.zb(), xkzVar.ycx()));
                        }
                    }
                }

                @Override // com.bytedance.sdk.component.zb.ycx.sya
                public void ycx(com.bytedance.sdk.component.zb.ycx.zb zbVar, IOException iOException) {
                    com.bytedance.sdk.component.ul.ycx.ycx ycxVar4 = ycxVar;
                    if (ycxVar4 != null) {
                        ycxVar4.ycx(zb.this, iOException);
                    }
                }
            });
        } catch (Throwable th) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgLpoOrGbJhUTDE4IUtGZe9iiWFqhm1Q==", "fOs5sBu5atKURcU=", "XuA8gAapbO6OXtJPghCs", 175);
            if (ycxVar != null) {
                ycxVar.ycx(this, new IOException(th.getMessage()));
            }
        }
    }

    public void ycx(boolean z) {
        this.ok = z;
    }
}
