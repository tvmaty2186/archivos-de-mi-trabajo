package defpackage;

import android.os.Debug;
import android.os.SystemClock;
import android.support.v4.media.session.PlaybackStateCompat;
import com.crazymaple.apm.transport.c;
import com.mbridge.msdk.playercommon.exoplayer2.source.chunk.ChunkedTrackBlacklistUtil;
import java.io.File;
import kotlin.jvm.functions.Function0;
import kotlin.text.Regex;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public final class us {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final String f4315i = do3.d();
    public final File a;
    public final long b;
    public final Function0 c;
    public final String d;
    public JSONObject e;
    public boolean f;
    public long g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public long f4316h;

    public us(File file, long j, Function0 function0) {
        file.getClass();
        this.a = file;
        this.b = j;
        this.c = function0;
        this.d = f4315i;
        this.e = new JSONObject();
        this.g = j;
    }

    public final void a(long j, String str, boolean z) throws JSONException {
        str.getClass();
        long jMax = Math.max(this.g, j);
        this.f4316h = jMax;
        String str2 = this.f ? "fg_ms" : "bg_ms";
        JSONObject jSONObject = this.e;
        long jOptLong = jSONObject.optLong(str2);
        long j2 = jMax - this.g;
        if (j2 < 0) {
            j2 = 0;
        }
        jSONObject.put(str2, jOptLong + j2);
        this.g = jMax;
        this.f = z;
        long jCurrentTimeMillis = System.currentTimeMillis();
        long jElapsedRealtime = SystemClock.elapsedRealtime() - jMax;
        this.e.put("in_fg", z).put("page", str).put("last_wall_ms", jCurrentTimeMillis - (jElapsedRealtime >= 0 ? jElapsedRealtime : 0L)).put("debugger", Debug.isDebuggerConnected()).put("last_elapsed_ms", jMax).put("duration_checkpoint_elapsed_ms", jMax);
        Runtime runtime = Runtime.getRuntime();
        this.e.put("memory_limit_mb", runtime.maxMemory() / PlaybackStateCompat.ACTION_SET_CAPTIONING_ENABLED).put("java_heap_used_mb", (runtime.totalMemory() - runtime.freeMemory()) / PlaybackStateCompat.ACTION_SET_CAPTIONING_ENABLED);
        if (jMax - this.e.optLong("memory_level_elapsed_ms") > ChunkedTrackBlacklistUtil.DEFAULT_TRACK_BLACKLIST_MS) {
            this.e.remove("memory_level");
            this.e.put("memory_level_source", "no_recent_pressure_signal");
        }
        b();
    }

    public final void b() {
        try {
            ki1.T(this.e, (fr) this.c.invoke());
        } catch (Exception unused) {
        }
        Regex regex = c.n;
        String string = this.e.toString();
        string.getClass();
        xj6.v(this.a, string);
    }
}
