package defpackage;

import android.os.SystemClock;
import com.facebook.react.bridge.ReactMarker;
import com.facebook.react.bridge.ReactMarkerConstants;
import com.google.android.gms.fido.u2f.api.common.ErrorResponseData;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Pair;
import kotlin.collections.b;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class cu0 implements ReactMarker.MarkerListener {
    public final String a;
    public final Map b;
    public final hb c;
    public volatile long d = -1;
    public final AtomicBoolean e = new AtomicBoolean(false);

    public cu0(String str, Map map, hb hbVar) {
        this.a = str;
        this.b = map;
        this.c = hbVar;
    }

    public final void a(Throwable th) {
        if (this.e.compareAndSet(false, true)) {
            yzb.F("rn_bundle_load", b.k(this.b, b.h(new Pair("success", 0), new Pair(ErrorResponseData.JSON_ERROR_CODE, th != null ? th.getClass().getSimpleName() : "dropping_work"))));
            this.c.invoke(Boolean.FALSE);
        }
        ReactMarker.removeListener(this);
    }

    @Override // com.facebook.react.bridge.ReactMarker.MarkerListener
    public final void logMarker(ReactMarkerConstants reactMarkerConstants, String str, int i2) {
        reactMarkerConstants.getClass();
        if (Intrinsics.b(str, this.a)) {
            int i3 = bu0.$EnumSwitchMapping$0[reactMarkerConstants.ordinal()];
            if (i3 == 1) {
                this.d = SystemClock.elapsedRealtime();
                return;
            }
            if (i3 != 2) {
                return;
            }
            long j = this.d;
            if (j < 0) {
                return;
            }
            if (this.e.compareAndSet(false, true)) {
                yzb.F("rn_bundle_load", b.k(this.b, b.h(new Pair("success", 1L), new Pair("cost", Long.valueOf(SystemClock.elapsedRealtime() - j)))));
                this.c.invoke(Boolean.TRUE);
            }
            ReactMarker.removeListener(this);
        }
    }
}
