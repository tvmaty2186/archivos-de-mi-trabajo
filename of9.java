package defpackage;

import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.os.Build;
import android.provider.Settings;
import android.util.AtomicFile;
import android.util.Base64;
import androidx.core.app.NotificationCompat;
import com.crazymaple.apm.crash.b;
import com.crazymaple.apm.runtime.recovery.ExitEvidenceDispatcher$Route;
import com.crazymaple.apm.transport.c;
import com.crazymaple.eventtracking.apm.EventEnvelope;
import com.mbridge.msdk.playercommon.exoplayer2.DefaultRenderersFactory;
import com.newleaf.app.android.victor.VictorApplication;
import java.io.File;
import java.io.IOException;
import kotlin.Pair;
import kotlin.Result;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlin.text.Regex;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public final class of9 {
    public final VictorApplication a;
    public final gq b;
    public final ts c;
    public final String d;
    public final zs e;
    public final us f;
    public final zr g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final or f3801h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final jq f3802i;
    public final c0 j;
    public final lq k;
    public final cr l;
    public final c m;
    public final File n;
    public final File o;
    public final lr p;
    public boolean q;
    public boolean r;

    public of9(VictorApplication victorApplication, gq gqVar, ts tsVar, String str, zs zsVar, us usVar, File file, zr zrVar, or orVar, jq jqVar, kq kqVar, c0 c0Var, lq lqVar, cr crVar) {
        gqVar.getClass();
        str.getClass();
        this.a = victorApplication;
        this.b = gqVar;
        this.c = tsVar;
        this.d = str;
        this.e = zsVar;
        this.f = usVar;
        this.g = zrVar;
        this.f3801h = orVar;
        this.f3802i = jqVar;
        this.j = c0Var;
        this.k = lqVar;
        this.l = crVar;
        this.m = gqVar.k();
        this.n = zsVar.f4763h;
        this.o = new File(file, "session.json");
        this.p = new lr(victorApplication, tsVar.e);
    }

    public final long a() throws PackageManager.NameNotFoundException {
        Long l = ((fr) this.b.a.e.invoke()).n;
        if (l != null) {
            return l.longValue();
        }
        VictorApplication victorApplication = this.a;
        PackageInfo packageInfo = victorApplication.getPackageManager().getPackageInfo(victorApplication.getPackageName(), 0);
        return Build.VERSION.SDK_INT >= 28 ? packageInfo.getLongVersionCode() : packageInfo.versionCode;
    }

    public final nf9 b(JSONObject jSONObject, JSONObject jSONObject2, boolean z) {
        ExitEvidenceDispatcher$Route exitEvidenceDispatcher$Route;
        Object obj;
        JSONObject jSONObject3 = jSONObject2;
        jSONObject3.getClass();
        int iOptInt = jSONObject3.optInt("reason", -1);
        if (iOptInt == 3) {
            exitEvidenceDispatcher$Route = ExitEvidenceDispatcher$Route.LOW_MEMORY;
        } else if (iOptInt == 4) {
            exitEvidenceDispatcher$Route = ExitEvidenceDispatcher$Route.JAVA_CRASH;
        } else if (iOptInt != 5) {
            exitEvidenceDispatcher$Route = iOptInt != 6 ? ExitEvidenceDispatcher$Route.OTHER : ExitEvidenceDispatcher$Route.ANR;
        } else {
            exitEvidenceDispatcher$Route = ExitEvidenceDispatcher$Route.NATIVE_CRASH;
        }
        int i2 = se3.$EnumSwitchMapping$0[exitEvidenceDispatcher$Route.ordinal()];
        if (i2 == 1) {
            return new nf9("crash", true);
        }
        if (i2 == 2) {
            return new nf9("crash", true);
        }
        String str = "freeze_killed";
        if (i2 == 3) {
            String strD = d(jSONObject, z);
            if (strD == null) {
                strD = "freeze_killed";
            }
            boolean zEquals = strD.equals("crash");
            if (!strD.equals("freeze_killed")) {
                jSONObject3 = new JSONObject();
            }
            return new nf9(jSONObject3, strD, zEquals);
        }
        String str2 = "boom";
        if (i2 == 4) {
            String strD2 = d(jSONObject, z);
            if (strD2 != null) {
                str2 = strD2;
            } else if (jSONObject.optBoolean("in_fg")) {
                str2 = "foom";
            }
            return new nf9(str2, str2.equals("crash"));
        }
        if (i2 != 5) {
            l2c.g();
            return null;
        }
        Integer numValueOf = jSONObject3.has("reason") ? Integer.valueOf(jSONObject3.getInt("reason")) : null;
        if ((numValueOf == null || numValueOf.intValue() != 4) && (numValueOf == null || numValueOf.intValue() != 5)) {
            String strD3 = d(jSONObject, z);
            if (strD3 == null) {
                Integer numValueOf2 = jSONObject3.has(NotificationCompat.CATEGORY_STATUS) ? Integer.valueOf(jSONObject3.getInt(NotificationCompat.CATEGORY_STATUS)) : null;
                obj = "crash";
                boolean z2 = jSONObject.optLong("hang_ms") >= jSONObject.optLong("freeze_ms", DefaultRenderersFactory.DEFAULT_ALLOWED_VIDEO_JOINING_TIME_MS);
                boolean zOptBoolean = jSONObject.optBoolean("in_fg");
                if ((numValueOf == null || numValueOf.intValue() != 4) && (numValueOf == null || numValueOf.intValue() != 5)) {
                    if (numValueOf != null && numValueOf.intValue() == 3) {
                        str = zOptBoolean ? "foom" : "boom";
                    } else if (numValueOf != null && numValueOf.intValue() == 9) {
                        str = "resource_kill";
                    } else if (numValueOf == null || numValueOf.intValue() != 6) {
                        if (numValueOf != null && numValueOf.intValue() == 1 && numValueOf2 != null && numValueOf2.intValue() == 0) {
                            str = "normal";
                        } else if (!z2) {
                            str = ((numValueOf != null && numValueOf.intValue() == 10) || numValueOf == null) ? "unexplained" : "unknown";
                        }
                    }
                }
            } else {
                obj = "crash";
                str = strD3;
            }
            return new nf9(str, str.equals(obj));
        }
        obj = "crash";
        str = obj;
        return new nf9(str, str.equals(obj));
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Unreachable block: B:359:0x08ca
        	at jadx.core.dex.visitors.blocks.BlockProcessor.checkForUnreachableBlocks(BlockProcessor.java:143)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:58)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public final void c() {
        /*
            Method dump skipped, instruction units count: 2664
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.of9.c():void");
    }

    /* JADX WARN: Code duplicated, block: B:28:0x004f  */
    public final String d(JSONObject jSONObject, boolean z) {
        boolean z2;
        Object objH;
        yq yqVar;
        xn5 xn5Var;
        boolean z3 = false;
        if (jSONObject.optBoolean("early_crash")) {
            z2 = true;
        } else {
            if (z && jSONObject.optBoolean("crash_engine_started", true)) {
                try {
                    px8 px8Var = Result.Companion;
                    b bVar = this.c.d;
                    objH = Result.m806constructorimpl(Boolean.valueOf((bVar == null || (yqVar = bVar.e) == null || (xn5Var = yqVar.e) == null || !xn5Var.a) ? false : true));
                } catch (Throwable th) {
                    px8 px8Var2 = Result.Companion;
                    objH = y02.h(th);
                }
                Boolean bool = Boolean.FALSE;
                if (Result.m812isFailureimpl(objH)) {
                    objH = bool;
                }
                if (((Boolean) objH).booleanValue()) {
                    z2 = true;
                }
            }
            z2 = false;
        }
        boolean zOptBoolean = jSONObject.optBoolean("debugger");
        boolean z4 = jSONObject.has("build_id") && jSONObject.optLong("build_id") != a();
        boolean zB = Intrinsics.b(jSONObject.optString("os_version"), Build.VERSION.RELEASE);
        int i2 = Settings.Global.getInt(this.a.getContentResolver(), "boot_count", -1);
        if (jSONObject.optInt("boot_count", -1) >= 0 && i2 >= 0 && jSONObject.optInt("boot_count") != i2) {
            z3 = true;
        }
        if (z2) {
            return "crash";
        }
        if (zOptBoolean) {
            return "debugger";
        }
        if (z4) {
            return "app_upgrade";
        }
        if (!zB) {
            return "os_upgrade";
        }
        if (z3) {
            return "reboot";
        }
        return null;
    }

    public final JSONObject e(File file) throws IOException {
        file.getClass();
        if (!file.exists() && !new File(v10.e(file, new StringBuilder(), ".bak")).exists()) {
            return new JSONObject();
        }
        byte[] fully = new AtomicFile(file).readFully();
        fully.getClass();
        String str = new String(fully, Charsets.UTF_8);
        try {
            return new JSONObject(str);
        } catch (JSONException unused) {
            this.g.d("ledger", str);
            return new JSONObject();
        }
    }

    public final void f(String str, String str2, JSONObject jSONObject) throws JSONException {
        ExitEvidenceDispatcher$Route exitEvidenceDispatcher$Route;
        str.getClass();
        str2.getClass();
        jSONObject.getClass();
        c cVar = this.m;
        for (Pair pair : cVar.h()) {
            File file = (File) pair.component1();
            JSONObject jSONObject2 = (JSONObject) pair.component2();
            Regex regex = c.n;
            if (xj6.m(jSONObject2) && !jSONObject2.optBoolean("ready") && !jSONObject2.optBoolean("session_summary")) {
                if (Intrinsics.b(jSONObject2.optString("launch_id"), str)) {
                    if (str2.equals("freeze_killed") && jSONObject2.optLong("duration_ms") >= jSONObject2.optLong("freeze_ms", DefaultRenderersFactory.DEFAULT_ALLOWED_VIDEO_JOINING_TIME_MS)) {
                        int iOptInt = jSONObject.optInt("reason", -1);
                        if (iOptInt == 3) {
                            exitEvidenceDispatcher$Route = ExitEvidenceDispatcher$Route.LOW_MEMORY;
                        } else if (iOptInt == 4) {
                            exitEvidenceDispatcher$Route = ExitEvidenceDispatcher$Route.JAVA_CRASH;
                        } else if (iOptInt != 5) {
                            exitEvidenceDispatcher$Route = iOptInt != 6 ? ExitEvidenceDispatcher$Route.OTHER : ExitEvidenceDispatcher$Route.ANR;
                        } else {
                            exitEvidenceDispatcher$Route = ExitEvidenceDispatcher$Route.NATIVE_CRASH;
                        }
                        if (exitEvidenceDispatcher$Route == ExitEvidenceDispatcher$Route.ANR) {
                            wg6.f.getClass();
                            wg6.c(jSONObject2, jSONObject);
                        }
                        String strOptString = jSONObject2.optString(NotificationCompat.CATEGORY_EVENT);
                        strOptString.getClass();
                        EventEnvelope eventEnvelopeS = rv.s(strOptString, this.b.a.a, this.g);
                        if (eventEnvelopeS == null) {
                            cVar.i(file);
                        } else {
                            EventEnvelope eventEnvelopeBuild = eventEnvelopeS.toBuilder().setPropertiesJson(new JSONObject(eventEnvelopeS.getPropertiesJson()).put("lag_type", "freeze_killed").put("threshold_ms", jSONObject2.optLong("freeze_ms", DefaultRenderersFactory.DEFAULT_ALLOWED_VIDEO_JOINING_TIME_MS)).put("duration_is_lower_bound", true).toString()).build();
                            eventEnvelopeBuild.getClass();
                            String strEncodeToString = Base64.encodeToString(eventEnvelopeBuild.toByteArray(), 2);
                            strEncodeToString.getClass();
                            jSONObject2.put(NotificationCompat.CATEGORY_EVENT, strEncodeToString).put("ready", true).put("ready_at_ms", System.currentTimeMillis());
                            mw4.b(jSONObject2);
                            String string = jSONObject2.getString("id");
                            string.getClass();
                            cVar.j(string, jSONObject2);
                        }
                    } else if (this.c.e.e) {
                        String string2 = jSONObject2.getString("id");
                        string2.getClass();
                        this.k.invoke(string2);
                    } else {
                        cVar.i(file);
                    }
                }
            }
        }
    }
}
