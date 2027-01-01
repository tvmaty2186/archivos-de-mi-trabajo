package io.bidmachine.util.cache;

import com.tapjoy.TJAdUnitConstants;
import defpackage.abc;
import defpackage.c33;
import defpackage.d33;
import defpackage.dd6;
import defpackage.ki1;
import defpackage.rv;
import defpackage.vm3;
import defpackage.ws1;
import defpackage.wya;
import java.io.File;
import java.util.Date;
import java.util.LinkedHashMap;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.coroutines.f;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.time.DurationUnit;
import org.jetbrains.annotations.NotNull;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public final class b {
    public final io.bidmachine.util.b a;
    public final wya b;
    public final Object c;
    public final LinkedHashMap d;
    public final Lazy e;

    public b(io.bidmachine.util.b bVar, wya wyaVar) {
        bVar.getClass();
        this.a = bVar;
        this.b = wyaVar;
        this.c = new Object();
        this.d = new LinkedHashMap();
        this.e = kotlin.a.b(new Function0<ws1>() { // from class: io.bidmachine.util.cache.MediaFileMetadataManager$scope$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final ws1 invoke() {
                return abc.b(f.plus(rv.b(), this.this$0.a.a()));
            }
        });
    }

    public static final JSONObject a(b bVar, dd6 dd6Var) throws JSONException {
        bVar.getClass();
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("file", dd6Var.a.getPath());
        jSONObject.put("mime", dd6Var.b);
        jSONObject.put(TJAdUnitConstants.String.SIZE, dd6Var.c);
        jSONObject.put("frequency", dd6Var.d);
        jSONObject.put("pingTime", d33.f(dd6Var.e));
        jSONObject.put("downloadTime", d33.f(dd6Var.f));
        jSONObject.put("lastUsed", dd6Var.g.getTime());
        jSONObject.put("createdAt", dd6Var.f2618h.getTime());
        return jSONObject;
    }

    public static File d(File file) {
        file.getClass();
        return vm3.l(file).equals("meta") ? file : new File(file.getParentFile(), vm3.m(file).concat(".meta"));
    }

    public static dd6 f(JSONObject jSONObject) {
        try {
            File file = new File(jSONObject.getString("file"));
            String string = jSONObject.getString("mime");
            string.getClass();
            long j = jSONObject.getLong(TJAdUnitConstants.String.SIZE);
            long j2 = jSONObject.getLong("frequency");
            c33 c33Var = d33.b;
            long j3 = jSONObject.getLong("pingTime");
            DurationUnit durationUnit = DurationUnit.MILLISECONDS;
            return new dd6(file, string, j, j2, rv.q0(j3, durationUnit), rv.q0(jSONObject.getLong("downloadTime"), durationUnit), new Date(jSONObject.getLong("lastUsed")), new Date(jSONObject.getLong("createdAt")));
        } catch (Throwable unused) {
            return null;
        }
    }

    public final void b(File file) {
        file.getClass();
        synchronized (this.c) {
        }
        ki1.C((ws1) this.e.getValue(), null, null, new MediaFileMetadataManager$deleteMediaFileMetadata$2(file, null), 3);
    }

    public final Object c(File file, SuspendLambda suspendLambda) {
        return ki1.S(this.a.a(), new MediaFileMetadataManager$getMediaFileMetadata$2(file, this, null), suspendLambda);
    }

    public final void e(dd6 dd6Var) {
        synchronized (this.c) {
            LinkedHashMap linkedHashMap = this.d;
            String name = dd6Var.a.getName();
            name.getClass();
            linkedHashMap.put(name, dd6Var);
            Unit unit = Unit.a;
        }
        ki1.C((ws1) this.e.getValue(), null, null, new MediaFileMetadataManager$saveMediaFileMetadata$2(this, dd6Var, null), 3);
    }
}
