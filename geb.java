package defpackage;

import android.content.SharedPreferences;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.os.Bundle;
import android.util.Log;
import android.view.ViewStub;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.internal.measurement.zzoy;
import com.google.android.play.core.hsdp.service.HsdpShimActivity;
import com.google.common.collect.ImmutableList;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import com.newleaf.app.android.victor.ad.h;
import com.newleaf.app.android.victor.webReward.NativeProtocol;
import com.newleaf.app.android.victor.webReward.WatchAdsParams;
import com.newleaf.app.android.victor.webReward.WebProtocol;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Map;
import java.util.zip.Inflater;
import kotlin.jvm.functions.Function1;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class geb implements z1a, dl4 {
    public Object a;
    public Object b;
    public Object c;
    public Object d;

    public geb(ydc ydcVar, String str) {
        this.d = ydcVar;
        Preconditions.checkNotEmpty(str);
        this.a = str;
        this.b = new Bundle();
    }

    public static void a(geb gebVar) {
        WebProtocol webProtocol = (WebProtocol) gebVar.a;
        String json = qc4.a.toJson(new NativeProtocol(webProtocol.getId(), 2, "ad load fail", webProtocol.getName(), (WatchAdsParams) gebVar.b));
        json.getClass();
        ((Function1) gebVar.c).invoke(json);
    }

    /* JADX WARN: Code duplicated, block: B:50:0x0102 A[Catch: NumberFormatException | JSONException -> 0x010e, NumberFormatException | JSONException -> 0x010e, TRY_LEAVE, TryCatch #0 {NumberFormatException | JSONException -> 0x010e, blocks: (B:9:0x002f, B:21:0x005b, B:21:0x005b, B:23:0x0063, B:23:0x0063, B:25:0x0069, B:25:0x0069, B:27:0x0073, B:27:0x0073, B:29:0x0085, B:29:0x0085, B:30:0x008e, B:30:0x008e, B:50:0x0102, B:50:0x0102, B:31:0x0093, B:31:0x0093, B:33:0x009b, B:33:0x009b, B:35:0x00a1, B:35:0x00a1, B:37:0x00ab, B:37:0x00ab, B:39:0x00bd, B:39:0x00bd, B:40:0x00c6, B:40:0x00c6, B:41:0x00ca, B:41:0x00ca, B:43:0x00d2, B:43:0x00d2, B:44:0x00da, B:44:0x00da, B:46:0x00e2, B:46:0x00e2, B:47:0x00ee, B:47:0x00ee, B:49:0x00f6, B:49:0x00f6), top: B:62:0x002f, outer: #1 }] */
    public Bundle b() {
        ydc ydcVar = (ydc) this.d;
        oec oecVar = (oec) ydcVar.b;
        if (((Bundle) this.c) == null) {
            String string = ydcVar.P().getString((String) this.a, null);
            if (string != null) {
                try {
                    Bundle bundle = new Bundle();
                    JSONArray jSONArray = new JSONArray(string);
                    for (int i2 = 0; i2 < jSONArray.length(); i2++) {
                        try {
                            JSONObject jSONObject = jSONArray.getJSONObject(i2);
                            String string2 = jSONObject.getString("n");
                            String string3 = jSONObject.getString("t");
                            int iHashCode = string3.hashCode();
                            if (iHashCode != 100) {
                                if (iHashCode != 108) {
                                    if (iHashCode != 115) {
                                        if (iHashCode != 3352) {
                                            if (iHashCode != 3445 || !string3.equals("la")) {
                                                ydcVar.zzj().g.b("Unrecognized persisted bundle type. Type", string3);
                                            } else if (zzoy.zza() && oecVar.g.R(null, vbc.Q0)) {
                                                JSONArray jSONArray2 = new JSONArray(jSONObject.getString("v"));
                                                int length = jSONArray2.length();
                                                long[] jArr = new long[length];
                                                for (int i3 = 0; i3 < length; i3++) {
                                                    jArr[i3] = jSONArray2.optLong(i3);
                                                }
                                                bundle.putLongArray(string2, jArr);
                                            }
                                        } else if (!string3.equals("ia")) {
                                            ydcVar.zzj().g.b("Unrecognized persisted bundle type. Type", string3);
                                        } else if (zzoy.zza() && oecVar.g.R(null, vbc.Q0)) {
                                            JSONArray jSONArray3 = new JSONArray(jSONObject.getString("v"));
                                            int length2 = jSONArray3.length();
                                            int[] iArr = new int[length2];
                                            for (int i4 = 0; i4 < length2; i4++) {
                                                iArr[i4] = jSONArray3.optInt(i4);
                                            }
                                            bundle.putIntArray(string2, iArr);
                                        }
                                    } else if (string3.equals("s")) {
                                        bundle.putString(string2, jSONObject.getString("v"));
                                    } else {
                                        ydcVar.zzj().g.b("Unrecognized persisted bundle type. Type", string3);
                                    }
                                } else if (string3.equals("l")) {
                                    bundle.putLong(string2, Long.parseLong(jSONObject.getString("v")));
                                } else {
                                    ydcVar.zzj().g.b("Unrecognized persisted bundle type. Type", string3);
                                }
                            } else if (string3.equals(DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D)) {
                                bundle.putDouble(string2, Double.parseDouble(jSONObject.getString("v")));
                            } else {
                                ydcVar.zzj().g.b("Unrecognized persisted bundle type. Type", string3);
                            }
                        } catch (NumberFormatException | JSONException unused) {
                            ydcVar.zzj().g.a("Error reading value from SharedPreferences. Value dropped");
                        }
                    }
                    this.c = bundle;
                } catch (JSONException unused2) {
                    ydcVar.zzj().g.a("Error loading bundle from SharedPreferences. Values will be lost");
                }
            }
            if (((Bundle) this.c) == null) {
                this.c = (Bundle) this.b;
            }
        }
        return new Bundle((Bundle) Preconditions.checkNotNull((Bundle) this.c));
    }

    public void c(Bundle bundle) {
        ydc ydcVar;
        Iterator<String> it;
        ydc ydcVar2 = (ydc) this.d;
        Bundle bundle2 = bundle == null ? new Bundle() : new Bundle(bundle);
        SharedPreferences.Editor editorEdit = ydcVar2.P().edit();
        int size = bundle2.size();
        String str = (String) this.a;
        if (size == 0) {
            editorEdit.remove(str);
        } else {
            JSONArray jSONArray = new JSONArray();
            Iterator<String> it2 = bundle2.keySet().iterator();
            while (it2.hasNext()) {
                String next = it2.next();
                Object obj = bundle2.get(next);
                if (obj != null) {
                    try {
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("n", next);
                        if (zzoy.zza()) {
                            ydcVar = ydcVar2;
                            try {
                                it = it2;
                                try {
                                    if (((oec) ydcVar2.b).g.R(null, vbc.Q0)) {
                                        if (obj instanceof String) {
                                            jSONObject.put("v", String.valueOf(obj));
                                            jSONObject.put("t", "s");
                                        } else if (obj instanceof Long) {
                                            jSONObject.put("v", String.valueOf(obj));
                                            jSONObject.put("t", "l");
                                        } else if (obj instanceof int[]) {
                                            jSONObject.put("v", Arrays.toString((int[]) obj));
                                            jSONObject.put("t", "ia");
                                        } else if (obj instanceof long[]) {
                                            jSONObject.put("v", Arrays.toString((long[]) obj));
                                            jSONObject.put("t", "la");
                                        } else if (obj instanceof Double) {
                                            jSONObject.put("v", String.valueOf(obj));
                                            jSONObject.put("t", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D);
                                        } else {
                                            ydcVar.zzj().g.b("Cannot serialize bundle value to SharedPreferences. Type", obj.getClass());
                                        }
                                        jSONArray.put(jSONObject);
                                    }
                                } catch (JSONException e) {
                                    e = e;
                                    ydcVar.zzj().g.b("Cannot serialize bundle value to SharedPreferences", e);
                                }
                            } catch (JSONException e2) {
                                e = e2;
                                it = it2;
                                ydcVar.zzj().g.b("Cannot serialize bundle value to SharedPreferences", e);
                                it2 = it;
                                ydcVar2 = ydcVar;
                            }
                            it2 = it;
                            ydcVar2 = ydcVar;
                        } else {
                            ydcVar = ydcVar2;
                            it = it2;
                        }
                        jSONObject.put("v", String.valueOf(obj));
                        if (obj instanceof String) {
                            jSONObject.put("t", "s");
                        } else if (obj instanceof Long) {
                            jSONObject.put("t", "l");
                        } else {
                            if (obj instanceof Double) {
                                jSONObject.put("t", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D);
                            } else {
                                ydcVar.zzj().g.b("Cannot serialize bundle value to SharedPreferences. Type", obj.getClass());
                            }
                            it2 = it;
                            ydcVar2 = ydcVar;
                        }
                        jSONArray.put(jSONObject);
                    } catch (JSONException e3) {
                        e = e3;
                        ydcVar = ydcVar2;
                    }
                    it2 = it;
                    ydcVar2 = ydcVar;
                }
            }
            editorEdit.putString(str, jSONArray.toString());
        }
        editorEdit.apply();
        this.c = bundle2;
    }

    @Override // defpackage.z1a
    public void j(byte[] bArr, int i2, int i3, y1a y1aVar, xo1 xo1Var) {
        Rect rect;
        gl7 gl7Var = (gl7) this.a;
        gl7Var.D(bArr, i2 + i3);
        gl7Var.F(i2);
        gl7 gl7Var2 = (gl7) this.b;
        rib ribVar = (rib) this.c;
        if (((Inflater) this.d) == null) {
            this.d = new Inflater();
        }
        Inflater inflater = (Inflater) this.d;
        int i4 = jya.a;
        if (gl7Var.a() > 0 && (gl7Var.a[gl7Var.b] & 255) == 120 && jya.I(gl7Var, gl7Var2, inflater)) {
            gl7Var.D(gl7Var2.a, gl7Var2.c);
        }
        ribVar.c = false;
        ax1 ax1Var = null;
        ribVar.g = null;
        ribVar.f4054h = -1;
        ribVar.f4055i = -1;
        int iA = gl7Var.a();
        if (iA >= 2 && gl7Var.z() == iA) {
            int[] iArr = ribVar.d;
            if (iArr != null && ribVar.b) {
                gl7Var.G(gl7Var.z() - 2);
                int iZ = gl7Var.z();
                int[] iArr2 = ribVar.a;
                while (gl7Var.b < iZ && gl7Var.a() > 0) {
                    switch (gl7Var.t()) {
                        case 0:
                        case 1:
                        case 2:
                            continue;
                        case 3:
                            if (gl7Var.a() >= 2) {
                                int iT = gl7Var.t();
                                int iT2 = gl7Var.t();
                                iArr2[3] = rib.a(iT >> 4, iArr);
                                iArr2[2] = rib.a(iT & 15, iArr);
                                iArr2[1] = rib.a(iT2 >> 4, iArr);
                                iArr2[0] = rib.a(iT2 & 15, iArr);
                                ribVar.c = true;
                            }
                            break;
                        case 4:
                            if (gl7Var.a() >= 2 && ribVar.c) {
                                int iT3 = gl7Var.t();
                                int iT4 = gl7Var.t();
                                iArr2[3] = rib.c(iArr2[3], iT3 >> 4);
                                iArr2[2] = rib.c(iArr2[2], iT3 & 15);
                                iArr2[1] = rib.c(iArr2[1], iT4 >> 4);
                                iArr2[0] = rib.c(iArr2[0], iT4 & 15);
                            }
                            break;
                        case 5:
                            if (gl7Var.a() >= 6) {
                                int iT5 = gl7Var.t();
                                int iT6 = gl7Var.t();
                                int i5 = (iT5 << 4) | (iT6 >> 4);
                                int iT7 = ((iT6 & 15) << 8) | gl7Var.t();
                                int iT8 = gl7Var.t();
                                int iT9 = gl7Var.t();
                                ribVar.g = new Rect(i5, (iT8 << 4) | (iT9 >> 4), iT7 + 1, (((iT9 & 15) << 8) | gl7Var.t()) + 1);
                            }
                            break;
                        case 6:
                            if (gl7Var.a() >= 4) {
                                ribVar.f4054h = gl7Var.z();
                                ribVar.f4055i = gl7Var.z();
                            }
                            break;
                    }
                }
            }
            if (ribVar.d != null && ribVar.b && ribVar.c && (rect = ribVar.g) != null && ribVar.f4054h != -1 && ribVar.f4055i != -1 && rect.width() >= 2 && ribVar.g.height() >= 2) {
                Rect rect2 = ribVar.g;
                int[] iArr3 = new int[rect2.height() * rect2.width()];
                b31 b31Var = new b31(2);
                gl7Var.F(ribVar.f4054h);
                b31Var.o(gl7Var);
                ribVar.b(b31Var, true, rect2, iArr3);
                gl7Var.F(ribVar.f4055i);
                b31Var.o(gl7Var);
                ribVar.b(b31Var, false, rect2, iArr3);
                ax1Var = new ax1(null, null, null, Bitmap.createBitmap(iArr3, rect2.width(), rect2.height(), Bitmap.Config.ARGB_8888), rect2.top / ribVar.f, 0, 0, rect2.left / ribVar.e, 0, Integer.MIN_VALUE, -3.4028235E38f, rect2.width() / ribVar.e, rect2.height() / ribVar.f, false, -16777216, Integer.MIN_VALUE, 0.0f);
            }
        }
        xo1Var.accept(new gx1(ax1Var != null ? ImmutableList.of(ax1Var) : ImmutableList.of(), C.TIME_UNSET, 5000000L));
    }

    @Override // defpackage.dl4
    public void onAffordanceEnded() {
        throw new UnsupportedOperationException("not supported when to call HSDP service from shim activity");
    }

    @Override // defpackage.dl4
    public void onAffordanceStarted() {
        throw new UnsupportedOperationException("not supported when to call HSDP service from shim activity");
    }

    @Override // defpackage.dl4
    public void onDeepLinkStarted() {
        throw new UnsupportedOperationException("not supported when to call HSDP service from shim activity");
    }

    @Override // defpackage.dl4
    public void onDismissed(Bundle bundle) {
        HsdpShimActivity hsdpShimActivity = (HsdpShimActivity) this.d;
        if (Log.isLoggable("HsdpShimActivity", 4)) {
            Log.i("HsdpShimActivity", "HSDP service based UI dismissed. hasBeenShown=" + hsdpShimActivity.b);
        }
        boolean z = bundle.getBoolean("dldpRedirect", false);
        if (!hsdpShimActivity.b && !z) {
            Log.i("HsdpShimActivity", "Ignore dismiss before shown (likely temporary reuse cleanup)");
            return;
        }
        Log.i("HsdpShimActivity", "Finish the shim activity.");
        hsdpShimActivity.a = null;
        hsdpShimActivity.finish();
    }

    @Override // defpackage.dl4
    public void onError(Bundle bundle) {
        Log.e("HsdpShimActivity", "HSDP service based UI error: " + String.valueOf(bundle) + ". Finish the shim activity.");
        String str = (String) this.a;
        String str2 = (String) this.b;
        Map map = (Map) this.c;
        HsdpShimActivity hsdpShimActivity = (HsdpShimActivity) this.d;
        hsdpShimActivity.startActivityForResult(hya.x0(str, str2, map), 0);
        hsdpShimActivity.a = null;
        hsdpShimActivity.b = false;
        hsdpShimActivity.finish();
    }

    @Override // defpackage.dl4
    public void onShown(Bundle bundle) {
        Log.i("HsdpShimActivity", "HSDP service based UI shown");
        ((HsdpShimActivity) this.d).b = true;
    }

    @Override // defpackage.z1a
    public int q() {
        return 2;
    }

    public geb(ViewStub viewStub) {
        feb febVar = new feb(this);
        this.a = viewStub;
        viewStub.setOnInflateListener(febVar);
    }

    public geb(WebProtocol webProtocol, WatchAdsParams watchAdsParams, Function1 function1, h hVar) {
        this.a = webProtocol;
        this.b = watchAdsParams;
        this.c = function1;
        this.d = hVar;
    }
}
