package defpackage;

import android.app.Application;
import android.content.Context;
import android.graphics.SurfaceTexture;
import android.view.Surface;
import com.aliyun.player.AliPlayerGlobalSettings;
import com.crazymaple.common.base.AppConfig;
import com.newleaf.app.android.victor.bean.PlayInfo;
import com.newleaf.app.android.victor.bean.PlayMapInfo;
import com.newleaf.app.android.victor.player.realPlayer.Controller;
import com.newleaf.app.android.victor.player.realPlayer.ReelScaleMode;
import com.newleaf.app.android.victor.util.g;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Executors;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Lazy;
import kotlin.a;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Ref$IntRef;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public abstract class yi {
    public static final AtomicReference a = new AtomicReference(null);
    public static final AtomicReference b = new AtomicReference(Boolean.FALSE);
    public static final AtomicReference c = new AtomicReference(null);
    public static final AtomicInteger d = new AtomicInteger(0);
    public static final AtomicInteger e = new AtomicInteger(0);
    public static final Lazy f = a.b(new q(23));
    public static SurfaceTexture g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static Surface f4634h;

    static {
        Application application = AppConfig.INSTANCE.getApplication();
        application.getClass();
        if (bxb.e == null) {
            bxb.e = new WeakReference(application.getApplicationContext());
            if (bxb.d == null) {
                bxb.d = Executors.newSingleThreadExecutor(new fj());
            }
            rv.S("PlayerCore", "[Pool_Ali] AliPlayerPool init true");
        }
        AliPlayerGlobalSettings.setUseHttp2(true);
    }

    public static void a() {
        wi wiVar = (wi) a.getAndSet(null);
        if (wiVar != null) {
            wiVar.B(c(), false);
        }
        c().a();
        c.set(null);
        d();
        js1.q(wiVar != null ? wiVar.hashCode() : 0, "[ParallelPlayer] clearPersistentPlayer ", "PlayEpisode");
    }

    public static void b(wi wiVar) {
        try {
            d();
            SurfaceTexture surfaceTexture = new SurfaceTexture(0);
            surfaceTexture.setDefaultBufferSize(960, 540);
            surfaceTexture.setOnFrameAvailableListener(new xi());
            g = surfaceTexture;
            Surface surface = new Surface(g);
            f4634h = surface;
            wiVar.x(surface);
        } catch (Exception e2) {
            rv.C("PlayEpisode", "[ParallelPlayer] 创建Surface失败: " + e2.getMessage());
            d();
        }
    }

    public static ei1 c() {
        return (ei1) f.getValue();
    }

    public static void d() {
        try {
            if (f4634h != null) {
                f4634h = null;
            }
            SurfaceTexture surfaceTexture = g;
            if (surfaceTexture != null) {
                try {
                    surfaceTexture.release();
                } catch (Exception e2) {
                    rv.C("PlayEpisode", "[ParallelPlayer] 释放SurfaceTexture异常: " + e2.getMessage());
                }
                g = null;
            }
        } catch (Exception e3) {
            jl5.t("[ParallelPlayer] 释放Surface资源异常: ", e3.getMessage(), "PlayEpisode");
        }
    }

    /* JADX WARN: Code duplicated, block: B:117:0x01cc A[Catch: all -> 0x006c, Exception -> 0x02da, TryCatch #0 {Exception -> 0x02da, blocks: (B:14:0x003a, B:16:0x003e, B:22:0x004e, B:24:0x0066, B:27:0x006f, B:29:0x0075, B:30:0x0080, B:32:0x0086, B:34:0x0093, B:37:0x009a, B:41:0x00a2, B:43:0x00a9, B:45:0x00b8, B:50:0x00c2, B:56:0x00d3, B:59:0x00db, B:62:0x00e3, B:64:0x00f6, B:66:0x0100, B:68:0x0106, B:70:0x010c, B:71:0x0110, B:73:0x0117, B:75:0x011d, B:76:0x0123, B:78:0x0129, B:79:0x013b, B:81:0x014b, B:82:0x0157, B:84:0x015d, B:86:0x016c, B:87:0x0170, B:89:0x0178, B:91:0x0187, B:90:0x017d, B:93:0x018b, B:96:0x0194, B:99:0x019a, B:101:0x01a0, B:107:0x01af, B:109:0x01b5, B:115:0x01c6, B:117:0x01cc, B:120:0x01d9, B:122:0x01dd, B:128:0x01e9, B:130:0x01ef, B:133:0x01f7, B:135:0x01ff, B:138:0x0207, B:140:0x020d, B:142:0x0213, B:144:0x0219, B:145:0x021c, B:147:0x0226, B:149:0x022d, B:151:0x0233, B:152:0x0237, B:154:0x023e, B:156:0x0245, B:158:0x024b, B:160:0x0252, B:162:0x0258, B:164:0x025f, B:166:0x026a, B:168:0x0270, B:170:0x0276, B:172:0x027c, B:173:0x027f, B:175:0x0292, B:177:0x0299, B:178:0x02a3, B:180:0x02b3, B:183:0x02c3, B:118:0x01d2, B:184:0x02d3, B:53:0x00c8), top: B:197:0x003a, outer: #1 }] */
    /* JADX WARN: Code duplicated, block: B:118:0x01d2 A[Catch: all -> 0x006c, Exception -> 0x02da, TryCatch #0 {Exception -> 0x02da, blocks: (B:14:0x003a, B:16:0x003e, B:22:0x004e, B:24:0x0066, B:27:0x006f, B:29:0x0075, B:30:0x0080, B:32:0x0086, B:34:0x0093, B:37:0x009a, B:41:0x00a2, B:43:0x00a9, B:45:0x00b8, B:50:0x00c2, B:56:0x00d3, B:59:0x00db, B:62:0x00e3, B:64:0x00f6, B:66:0x0100, B:68:0x0106, B:70:0x010c, B:71:0x0110, B:73:0x0117, B:75:0x011d, B:76:0x0123, B:78:0x0129, B:79:0x013b, B:81:0x014b, B:82:0x0157, B:84:0x015d, B:86:0x016c, B:87:0x0170, B:89:0x0178, B:91:0x0187, B:90:0x017d, B:93:0x018b, B:96:0x0194, B:99:0x019a, B:101:0x01a0, B:107:0x01af, B:109:0x01b5, B:115:0x01c6, B:117:0x01cc, B:120:0x01d9, B:122:0x01dd, B:128:0x01e9, B:130:0x01ef, B:133:0x01f7, B:135:0x01ff, B:138:0x0207, B:140:0x020d, B:142:0x0213, B:144:0x0219, B:145:0x021c, B:147:0x0226, B:149:0x022d, B:151:0x0233, B:152:0x0237, B:154:0x023e, B:156:0x0245, B:158:0x024b, B:160:0x0252, B:162:0x0258, B:164:0x025f, B:166:0x026a, B:168:0x0270, B:170:0x0276, B:172:0x027c, B:173:0x027f, B:175:0x0292, B:177:0x0299, B:178:0x02a3, B:180:0x02b3, B:183:0x02c3, B:118:0x01d2, B:184:0x02d3, B:53:0x00c8), top: B:197:0x003a, outer: #1 }] */
    /* JADX WARN: Code duplicated, block: B:120:0x01d9 A[Catch: all -> 0x006c, Exception -> 0x02da, TryCatch #0 {Exception -> 0x02da, blocks: (B:14:0x003a, B:16:0x003e, B:22:0x004e, B:24:0x0066, B:27:0x006f, B:29:0x0075, B:30:0x0080, B:32:0x0086, B:34:0x0093, B:37:0x009a, B:41:0x00a2, B:43:0x00a9, B:45:0x00b8, B:50:0x00c2, B:56:0x00d3, B:59:0x00db, B:62:0x00e3, B:64:0x00f6, B:66:0x0100, B:68:0x0106, B:70:0x010c, B:71:0x0110, B:73:0x0117, B:75:0x011d, B:76:0x0123, B:78:0x0129, B:79:0x013b, B:81:0x014b, B:82:0x0157, B:84:0x015d, B:86:0x016c, B:87:0x0170, B:89:0x0178, B:91:0x0187, B:90:0x017d, B:93:0x018b, B:96:0x0194, B:99:0x019a, B:101:0x01a0, B:107:0x01af, B:109:0x01b5, B:115:0x01c6, B:117:0x01cc, B:120:0x01d9, B:122:0x01dd, B:128:0x01e9, B:130:0x01ef, B:133:0x01f7, B:135:0x01ff, B:138:0x0207, B:140:0x020d, B:142:0x0213, B:144:0x0219, B:145:0x021c, B:147:0x0226, B:149:0x022d, B:151:0x0233, B:152:0x0237, B:154:0x023e, B:156:0x0245, B:158:0x024b, B:160:0x0252, B:162:0x0258, B:164:0x025f, B:166:0x026a, B:168:0x0270, B:170:0x0276, B:172:0x027c, B:173:0x027f, B:175:0x0292, B:177:0x0299, B:178:0x02a3, B:180:0x02b3, B:183:0x02c3, B:118:0x01d2, B:184:0x02d3, B:53:0x00c8), top: B:197:0x003a, outer: #1 }] */
    /* JADX WARN: Code duplicated, block: B:126:0x01e6  */
    /* JADX WARN: Code duplicated, block: B:128:0x01e9 A[Catch: all -> 0x006c, Exception -> 0x02da, TryCatch #0 {Exception -> 0x02da, blocks: (B:14:0x003a, B:16:0x003e, B:22:0x004e, B:24:0x0066, B:27:0x006f, B:29:0x0075, B:30:0x0080, B:32:0x0086, B:34:0x0093, B:37:0x009a, B:41:0x00a2, B:43:0x00a9, B:45:0x00b8, B:50:0x00c2, B:56:0x00d3, B:59:0x00db, B:62:0x00e3, B:64:0x00f6, B:66:0x0100, B:68:0x0106, B:70:0x010c, B:71:0x0110, B:73:0x0117, B:75:0x011d, B:76:0x0123, B:78:0x0129, B:79:0x013b, B:81:0x014b, B:82:0x0157, B:84:0x015d, B:86:0x016c, B:87:0x0170, B:89:0x0178, B:91:0x0187, B:90:0x017d, B:93:0x018b, B:96:0x0194, B:99:0x019a, B:101:0x01a0, B:107:0x01af, B:109:0x01b5, B:115:0x01c6, B:117:0x01cc, B:120:0x01d9, B:122:0x01dd, B:128:0x01e9, B:130:0x01ef, B:133:0x01f7, B:135:0x01ff, B:138:0x0207, B:140:0x020d, B:142:0x0213, B:144:0x0219, B:145:0x021c, B:147:0x0226, B:149:0x022d, B:151:0x0233, B:152:0x0237, B:154:0x023e, B:156:0x0245, B:158:0x024b, B:160:0x0252, B:162:0x0258, B:164:0x025f, B:166:0x026a, B:168:0x0270, B:170:0x0276, B:172:0x027c, B:173:0x027f, B:175:0x0292, B:177:0x0299, B:178:0x02a3, B:180:0x02b3, B:183:0x02c3, B:118:0x01d2, B:184:0x02d3, B:53:0x00c8), top: B:197:0x003a, outer: #1 }] */
    /* JADX WARN: Code duplicated, block: B:130:0x01ef A[Catch: all -> 0x006c, Exception -> 0x02da, TryCatch #0 {Exception -> 0x02da, blocks: (B:14:0x003a, B:16:0x003e, B:22:0x004e, B:24:0x0066, B:27:0x006f, B:29:0x0075, B:30:0x0080, B:32:0x0086, B:34:0x0093, B:37:0x009a, B:41:0x00a2, B:43:0x00a9, B:45:0x00b8, B:50:0x00c2, B:56:0x00d3, B:59:0x00db, B:62:0x00e3, B:64:0x00f6, B:66:0x0100, B:68:0x0106, B:70:0x010c, B:71:0x0110, B:73:0x0117, B:75:0x011d, B:76:0x0123, B:78:0x0129, B:79:0x013b, B:81:0x014b, B:82:0x0157, B:84:0x015d, B:86:0x016c, B:87:0x0170, B:89:0x0178, B:91:0x0187, B:90:0x017d, B:93:0x018b, B:96:0x0194, B:99:0x019a, B:101:0x01a0, B:107:0x01af, B:109:0x01b5, B:115:0x01c6, B:117:0x01cc, B:120:0x01d9, B:122:0x01dd, B:128:0x01e9, B:130:0x01ef, B:133:0x01f7, B:135:0x01ff, B:138:0x0207, B:140:0x020d, B:142:0x0213, B:144:0x0219, B:145:0x021c, B:147:0x0226, B:149:0x022d, B:151:0x0233, B:152:0x0237, B:154:0x023e, B:156:0x0245, B:158:0x024b, B:160:0x0252, B:162:0x0258, B:164:0x025f, B:166:0x026a, B:168:0x0270, B:170:0x0276, B:172:0x027c, B:173:0x027f, B:175:0x0292, B:177:0x0299, B:178:0x02a3, B:180:0x02b3, B:183:0x02c3, B:118:0x01d2, B:184:0x02d3, B:53:0x00c8), top: B:197:0x003a, outer: #1 }] */
    /* JADX WARN: Code duplicated, block: B:131:0x01f4  */
    /* JADX WARN: Code duplicated, block: B:166:0x026a A[Catch: all -> 0x006c, Exception -> 0x02da, TryCatch #0 {Exception -> 0x02da, blocks: (B:14:0x003a, B:16:0x003e, B:22:0x004e, B:24:0x0066, B:27:0x006f, B:29:0x0075, B:30:0x0080, B:32:0x0086, B:34:0x0093, B:37:0x009a, B:41:0x00a2, B:43:0x00a9, B:45:0x00b8, B:50:0x00c2, B:56:0x00d3, B:59:0x00db, B:62:0x00e3, B:64:0x00f6, B:66:0x0100, B:68:0x0106, B:70:0x010c, B:71:0x0110, B:73:0x0117, B:75:0x011d, B:76:0x0123, B:78:0x0129, B:79:0x013b, B:81:0x014b, B:82:0x0157, B:84:0x015d, B:86:0x016c, B:87:0x0170, B:89:0x0178, B:91:0x0187, B:90:0x017d, B:93:0x018b, B:96:0x0194, B:99:0x019a, B:101:0x01a0, B:107:0x01af, B:109:0x01b5, B:115:0x01c6, B:117:0x01cc, B:120:0x01d9, B:122:0x01dd, B:128:0x01e9, B:130:0x01ef, B:133:0x01f7, B:135:0x01ff, B:138:0x0207, B:140:0x020d, B:142:0x0213, B:144:0x0219, B:145:0x021c, B:147:0x0226, B:149:0x022d, B:151:0x0233, B:152:0x0237, B:154:0x023e, B:156:0x0245, B:158:0x024b, B:160:0x0252, B:162:0x0258, B:164:0x025f, B:166:0x026a, B:168:0x0270, B:170:0x0276, B:172:0x027c, B:173:0x027f, B:175:0x0292, B:177:0x0299, B:178:0x02a3, B:180:0x02b3, B:183:0x02c3, B:118:0x01d2, B:184:0x02d3, B:53:0x00c8), top: B:197:0x003a, outer: #1 }] */
    /* JADX WARN: Code duplicated, block: B:168:0x0270 A[Catch: all -> 0x006c, Exception -> 0x02da, TryCatch #0 {Exception -> 0x02da, blocks: (B:14:0x003a, B:16:0x003e, B:22:0x004e, B:24:0x0066, B:27:0x006f, B:29:0x0075, B:30:0x0080, B:32:0x0086, B:34:0x0093, B:37:0x009a, B:41:0x00a2, B:43:0x00a9, B:45:0x00b8, B:50:0x00c2, B:56:0x00d3, B:59:0x00db, B:62:0x00e3, B:64:0x00f6, B:66:0x0100, B:68:0x0106, B:70:0x010c, B:71:0x0110, B:73:0x0117, B:75:0x011d, B:76:0x0123, B:78:0x0129, B:79:0x013b, B:81:0x014b, B:82:0x0157, B:84:0x015d, B:86:0x016c, B:87:0x0170, B:89:0x0178, B:91:0x0187, B:90:0x017d, B:93:0x018b, B:96:0x0194, B:99:0x019a, B:101:0x01a0, B:107:0x01af, B:109:0x01b5, B:115:0x01c6, B:117:0x01cc, B:120:0x01d9, B:122:0x01dd, B:128:0x01e9, B:130:0x01ef, B:133:0x01f7, B:135:0x01ff, B:138:0x0207, B:140:0x020d, B:142:0x0213, B:144:0x0219, B:145:0x021c, B:147:0x0226, B:149:0x022d, B:151:0x0233, B:152:0x0237, B:154:0x023e, B:156:0x0245, B:158:0x024b, B:160:0x0252, B:162:0x0258, B:164:0x025f, B:166:0x026a, B:168:0x0270, B:170:0x0276, B:172:0x027c, B:173:0x027f, B:175:0x0292, B:177:0x0299, B:178:0x02a3, B:180:0x02b3, B:183:0x02c3, B:118:0x01d2, B:184:0x02d3, B:53:0x00c8), top: B:197:0x003a, outer: #1 }] */
    /* JADX WARN: Code duplicated, block: B:175:0x0292 A[Catch: all -> 0x006c, Exception -> 0x02da, TryCatch #0 {Exception -> 0x02da, blocks: (B:14:0x003a, B:16:0x003e, B:22:0x004e, B:24:0x0066, B:27:0x006f, B:29:0x0075, B:30:0x0080, B:32:0x0086, B:34:0x0093, B:37:0x009a, B:41:0x00a2, B:43:0x00a9, B:45:0x00b8, B:50:0x00c2, B:56:0x00d3, B:59:0x00db, B:62:0x00e3, B:64:0x00f6, B:66:0x0100, B:68:0x0106, B:70:0x010c, B:71:0x0110, B:73:0x0117, B:75:0x011d, B:76:0x0123, B:78:0x0129, B:79:0x013b, B:81:0x014b, B:82:0x0157, B:84:0x015d, B:86:0x016c, B:87:0x0170, B:89:0x0178, B:91:0x0187, B:90:0x017d, B:93:0x018b, B:96:0x0194, B:99:0x019a, B:101:0x01a0, B:107:0x01af, B:109:0x01b5, B:115:0x01c6, B:117:0x01cc, B:120:0x01d9, B:122:0x01dd, B:128:0x01e9, B:130:0x01ef, B:133:0x01f7, B:135:0x01ff, B:138:0x0207, B:140:0x020d, B:142:0x0213, B:144:0x0219, B:145:0x021c, B:147:0x0226, B:149:0x022d, B:151:0x0233, B:152:0x0237, B:154:0x023e, B:156:0x0245, B:158:0x024b, B:160:0x0252, B:162:0x0258, B:164:0x025f, B:166:0x026a, B:168:0x0270, B:170:0x0276, B:172:0x027c, B:173:0x027f, B:175:0x0292, B:177:0x0299, B:178:0x02a3, B:180:0x02b3, B:183:0x02c3, B:118:0x01d2, B:184:0x02d3, B:53:0x00c8), top: B:197:0x003a, outer: #1 }] */
    /* JADX WARN: Code duplicated, block: B:176:0x0298  */
    /* JADX WARN: Code duplicated, block: B:180:0x02b3 A[Catch: all -> 0x006c, Exception -> 0x02da, TRY_LEAVE, TryCatch #0 {Exception -> 0x02da, blocks: (B:14:0x003a, B:16:0x003e, B:22:0x004e, B:24:0x0066, B:27:0x006f, B:29:0x0075, B:30:0x0080, B:32:0x0086, B:34:0x0093, B:37:0x009a, B:41:0x00a2, B:43:0x00a9, B:45:0x00b8, B:50:0x00c2, B:56:0x00d3, B:59:0x00db, B:62:0x00e3, B:64:0x00f6, B:66:0x0100, B:68:0x0106, B:70:0x010c, B:71:0x0110, B:73:0x0117, B:75:0x011d, B:76:0x0123, B:78:0x0129, B:79:0x013b, B:81:0x014b, B:82:0x0157, B:84:0x015d, B:86:0x016c, B:87:0x0170, B:89:0x0178, B:91:0x0187, B:90:0x017d, B:93:0x018b, B:96:0x0194, B:99:0x019a, B:101:0x01a0, B:107:0x01af, B:109:0x01b5, B:115:0x01c6, B:117:0x01cc, B:120:0x01d9, B:122:0x01dd, B:128:0x01e9, B:130:0x01ef, B:133:0x01f7, B:135:0x01ff, B:138:0x0207, B:140:0x020d, B:142:0x0213, B:144:0x0219, B:145:0x021c, B:147:0x0226, B:149:0x022d, B:151:0x0233, B:152:0x0237, B:154:0x023e, B:156:0x0245, B:158:0x024b, B:160:0x0252, B:162:0x0258, B:164:0x025f, B:166:0x026a, B:168:0x0270, B:170:0x0276, B:172:0x027c, B:173:0x027f, B:175:0x0292, B:177:0x0299, B:178:0x02a3, B:180:0x02b3, B:183:0x02c3, B:118:0x01d2, B:184:0x02d3, B:53:0x00c8), top: B:197:0x003a, outer: #1 }] */
    /* JADX WARN: Code duplicated, block: B:183:0x02c3 A[Catch: all -> 0x006c, Exception -> 0x02da, TRY_ENTER, TryCatch #0 {Exception -> 0x02da, blocks: (B:14:0x003a, B:16:0x003e, B:22:0x004e, B:24:0x0066, B:27:0x006f, B:29:0x0075, B:30:0x0080, B:32:0x0086, B:34:0x0093, B:37:0x009a, B:41:0x00a2, B:43:0x00a9, B:45:0x00b8, B:50:0x00c2, B:56:0x00d3, B:59:0x00db, B:62:0x00e3, B:64:0x00f6, B:66:0x0100, B:68:0x0106, B:70:0x010c, B:71:0x0110, B:73:0x0117, B:75:0x011d, B:76:0x0123, B:78:0x0129, B:79:0x013b, B:81:0x014b, B:82:0x0157, B:84:0x015d, B:86:0x016c, B:87:0x0170, B:89:0x0178, B:91:0x0187, B:90:0x017d, B:93:0x018b, B:96:0x0194, B:99:0x019a, B:101:0x01a0, B:107:0x01af, B:109:0x01b5, B:115:0x01c6, B:117:0x01cc, B:120:0x01d9, B:122:0x01dd, B:128:0x01e9, B:130:0x01ef, B:133:0x01f7, B:135:0x01ff, B:138:0x0207, B:140:0x020d, B:142:0x0213, B:144:0x0219, B:145:0x021c, B:147:0x0226, B:149:0x022d, B:151:0x0233, B:152:0x0237, B:154:0x023e, B:156:0x0245, B:158:0x024b, B:160:0x0252, B:162:0x0258, B:164:0x025f, B:166:0x026a, B:168:0x0270, B:170:0x0276, B:172:0x027c, B:173:0x027f, B:175:0x0292, B:177:0x0299, B:178:0x02a3, B:180:0x02b3, B:183:0x02c3, B:118:0x01d2, B:184:0x02d3, B:53:0x00c8), top: B:197:0x003a, outer: #1 }] */
    /* JADX WARN: Code duplicated, block: B:52:0x00c6 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:53:0x00c8 A[Catch: all -> 0x006c, Exception -> 0x02da, TryCatch #0 {Exception -> 0x02da, blocks: (B:14:0x003a, B:16:0x003e, B:22:0x004e, B:24:0x0066, B:27:0x006f, B:29:0x0075, B:30:0x0080, B:32:0x0086, B:34:0x0093, B:37:0x009a, B:41:0x00a2, B:43:0x00a9, B:45:0x00b8, B:50:0x00c2, B:56:0x00d3, B:59:0x00db, B:62:0x00e3, B:64:0x00f6, B:66:0x0100, B:68:0x0106, B:70:0x010c, B:71:0x0110, B:73:0x0117, B:75:0x011d, B:76:0x0123, B:78:0x0129, B:79:0x013b, B:81:0x014b, B:82:0x0157, B:84:0x015d, B:86:0x016c, B:87:0x0170, B:89:0x0178, B:91:0x0187, B:90:0x017d, B:93:0x018b, B:96:0x0194, B:99:0x019a, B:101:0x01a0, B:107:0x01af, B:109:0x01b5, B:115:0x01c6, B:117:0x01cc, B:120:0x01d9, B:122:0x01dd, B:128:0x01e9, B:130:0x01ef, B:133:0x01f7, B:135:0x01ff, B:138:0x0207, B:140:0x020d, B:142:0x0213, B:144:0x0219, B:145:0x021c, B:147:0x0226, B:149:0x022d, B:151:0x0233, B:152:0x0237, B:154:0x023e, B:156:0x0245, B:158:0x024b, B:160:0x0252, B:162:0x0258, B:164:0x025f, B:166:0x026a, B:168:0x0270, B:170:0x0276, B:172:0x027c, B:173:0x027f, B:175:0x0292, B:177:0x0299, B:178:0x02a3, B:180:0x02b3, B:183:0x02c3, B:118:0x01d2, B:184:0x02d3, B:53:0x00c8), top: B:197:0x003a, outer: #1 }] */
    /* JADX WARN: Code duplicated, block: B:54:0x00d0  */
    public static boolean e(String str, String str2, String str3, long j, boolean z, String str4, int i2, float f2) {
        AtomicReference atomicReference;
        AtomicReference atomicReference2;
        ArrayList arrayList;
        PlayInfo playInfo;
        int height;
        String str5;
        boolean z2;
        Integer multiBit;
        int iIntValue;
        String playURL;
        Integer multiBit2;
        int iIntValue2;
        String playURL2;
        List<PlayMapInfo> multiMap;
        String playURL3;
        PlayMapInfo currentMapInfo;
        PlayMapInfo currentMapInfo2;
        List<PlayMapInfo> multiMap2;
        Object obj;
        Integer multiBit3;
        str.getClass();
        str2.getClass();
        if (str2.length() != 0 && str3.length() != 0) {
            String strI = js1.i(str, "_", str2);
            do {
                atomicReference = c;
                if (atomicReference.compareAndSet(null, strI)) {
                    Boolean bool = Boolean.FALSE;
                    Boolean bool2 = Boolean.TRUE;
                    do {
                        atomicReference2 = b;
                        try {
                            if (atomicReference2.compareAndSet(bool, bool2)) {
                                try {
                                    WeakReference weakReference = bxb.e;
                                    Context context = weakReference != null ? (Context) weakReference.get() : null;
                                    if (context != null) {
                                        wi wiVar = new wi(context);
                                        wiVar.c(Controller.COMMON_FORWARD);
                                        wiVar.e(-1, strI);
                                        if (wiVar.g(c()) != 0) {
                                            rv.C("PlayEpisode", "[ParallelPlayer] bindVideoPlayerDirect error");
                                        } else {
                                            List listA = rq8.a(str3);
                                            if (listA != null) {
                                                arrayList = new ArrayList();
                                                for (Object obj2 : listA) {
                                                    String playURL4 = ((PlayInfo) obj2).getPlayURL();
                                                    if (playURL4 != null && !StringsKt.V(playURL4)) {
                                                        arrayList.add(obj2);
                                                    }
                                                }
                                            } else {
                                                arrayList = null;
                                            }
                                            if (arrayList != null) {
                                                int size = arrayList.size();
                                                int i3 = 0;
                                                do {
                                                    if (i3 >= size) {
                                                        obj = null;
                                                        break;
                                                    }
                                                    obj = arrayList.get(i3);
                                                    i3++;
                                                    multiBit3 = ((PlayInfo) obj).getMultiBit();
                                                } while ((multiBit3 != null ? multiBit3.intValue() : 0) < 1);
                                                playInfo = (PlayInfo) obj;
                                                if (playInfo == null) {
                                                    if (arrayList != null) {
                                                        playInfo = (PlayInfo) CollectionsKt.firstOrNull(arrayList);
                                                    } else {
                                                        playInfo = null;
                                                    }
                                                }
                                            } else if (arrayList != null) {
                                                playInfo = (PlayInfo) CollectionsKt.firstOrNull(arrayList);
                                            } else {
                                                playInfo = null;
                                            }
                                            String playURL5 = playInfo != null ? playInfo.getPlayURL() : null;
                                            if (playURL5 == null || StringsKt.V(playURL5)) {
                                                rv.C("PlayEpisode", "[ParallelPlayer] bindVideoPlayerDirect error url is null or blank");
                                            } else {
                                                Ref$IntRef ref$IntRef = new Ref$IntRef();
                                                if (xxa.a.r().equals("1")) {
                                                    g gVar = g.a;
                                                    int iS = g.s();
                                                    ref$IntRef.element = iS;
                                                    if (iS != 0) {
                                                        if (ofa.A(iS) && !ofa.w()) {
                                                            ref$IntRef.element = 720;
                                                        }
                                                        ArrayList arrayList2 = new ArrayList();
                                                        if (playInfo != null && (multiMap2 = playInfo.getMultiMap()) != null) {
                                                            Iterator<T> it = multiMap2.iterator();
                                                            while (it.hasNext()) {
                                                                arrayList2.add(Integer.valueOf(((PlayMapInfo) it.next()).getDpi()));
                                                            }
                                                        }
                                                        List listH0 = CollectionsKt.h0(arrayList2);
                                                        if (!listH0.contains(Integer.valueOf(ref$IntRef.element))) {
                                                            ArrayList arrayList3 = new ArrayList();
                                                            for (Object obj3 : listH0) {
                                                                if (((Number) obj3).intValue() < ref$IntRef.element) {
                                                                    arrayList3.add(obj3);
                                                                }
                                                            }
                                                            Integer num = (Integer) CollectionsKt.X(arrayList3);
                                                            ref$IntRef.element = num != null ? num.intValue() : ((Number) CollectionsKt.P(listH0)).intValue();
                                                        }
                                                    }
                                                }
                                                if (playInfo != null) {
                                                    int i4 = ref$IntRef.element;
                                                    f6c.P(playInfo, i4 != 0 ? Integer.valueOf(i4) : null);
                                                }
                                                int width = (playInfo == null || (currentMapInfo2 = playInfo.getCurrentMapInfo()) == null) ? f2 == 0.0f ? 540 : 0 : currentMapInfo2.getWidth();
                                                if (playInfo == null || (currentMapInfo = playInfo.getCurrentMapInfo()) == null) {
                                                    if (f2 == 0.0f) {
                                                        height = 960;
                                                    } else {
                                                        height = 0;
                                                    }
                                                    if (com.newleaf.app.android.victor.common.a.e(i2, f2, width, height) == 0) {
                                                        wiVar.v(ReelScaleMode.SCALE_ASPECT_FIT);
                                                    } else {
                                                        wiVar.v(ReelScaleMode.SCALE_ASPECT_FILL);
                                                    }
                                                    if (playInfo != null) {
                                                        str5 = wiVar.f;
                                                        if (str5 != null || StringsKt.V(str5)) {
                                                            z2 = true;
                                                        } else {
                                                            z2 = false;
                                                        }
                                                        if (z2) {
                                                            multiBit = playInfo.getMultiBit();
                                                            if (multiBit != null) {
                                                                iIntValue = multiBit.intValue();
                                                            } else {
                                                                iIntValue = 0;
                                                            }
                                                            if (iIntValue >= 1 || (multiMap = playInfo.getMultiMap()) == null || multiMap.isEmpty()) {
                                                                playURL = playInfo.getPlayURL();
                                                                if (playURL != null && playURL.length() > 0 && (playURL2 = playInfo.getPlayURL()) != null) {
                                                                    wiVar.u(playURL2);
                                                                }
                                                                PlayInfo playInfo2 = playInfo;
                                                                int dpi = playInfo2.getDpi();
                                                                int dpi2 = playInfo2.getDpi();
                                                                int dpi3 = playInfo2.getDpi();
                                                                multiBit2 = playInfo2.getMultiBit();
                                                                if (multiBit2 != null) {
                                                                    iIntValue2 = multiBit2.intValue();
                                                                } else {
                                                                    iIntValue2 = 0;
                                                                }
                                                                wiVar.d(dpi, 0, dpi2, dpi3, 0, iIntValue2, str4, false);
                                                            } else {
                                                                String playURL6 = playInfo.getPlayURL();
                                                                if (playURL6 != null && playURL6.length() > 0 && (playURL3 = playInfo.getPlayURL()) != null) {
                                                                    wiVar.u(playURL3);
                                                                }
                                                                int i5 = ref$IntRef.element;
                                                                PlayMapInfo currentMapInfo3 = playInfo.getCurrentMapInfo();
                                                                int dpi4 = currentMapInfo3 != null ? currentMapInfo3.getDpi() : 270;
                                                                PlayMapInfo currentMapInfo4 = playInfo.getCurrentMapInfo();
                                                                int dpi5 = currentMapInfo4 != null ? currentMapInfo4.getDpi() : 270;
                                                                PlayMapInfo currentMapInfo5 = playInfo.getCurrentMapInfo();
                                                                int width2 = currentMapInfo5 != null ? currentMapInfo5.getWidth() : 0;
                                                                PlayMapInfo currentMapInfo6 = playInfo.getCurrentMapInfo();
                                                                int height2 = currentMapInfo6 != null ? currentMapInfo6.getHeight() : 0;
                                                                Integer multiBit4 = playInfo.getMultiBit();
                                                                wiVar.d(i5, dpi4, dpi5, width2, height2, multiBit4 != null ? multiBit4.intValue() : 0, str4, false);
                                                            }
                                                        }
                                                    }
                                                    wiVar.w(j);
                                                    wiVar.f3750h = z;
                                                    b(wiVar);
                                                    if (wiVar.p() == 0) {
                                                        a.set(wiVar);
                                                        d.incrementAndGet();
                                                        atomicReference2.set(Boolean.FALSE);
                                                        return true;
                                                    }
                                                    wiVar.B(c(), false);
                                                    c().a();
                                                } else {
                                                    height = currentMapInfo.getHeight();
                                                }
                                                if (com.newleaf.app.android.victor.common.a.e(i2, f2, width, height) == 0) {
                                                    wiVar.v(ReelScaleMode.SCALE_ASPECT_FIT);
                                                } else {
                                                    wiVar.v(ReelScaleMode.SCALE_ASPECT_FILL);
                                                }
                                                if (playInfo != null) {
                                                    str5 = wiVar.f;
                                                    if (str5 != null) {
                                                        z2 = true;
                                                    } else {
                                                        z2 = true;
                                                    }
                                                    if (z2) {
                                                        multiBit = playInfo.getMultiBit();
                                                        if (multiBit != null) {
                                                            iIntValue = multiBit.intValue();
                                                        } else {
                                                            iIntValue = 0;
                                                        }
                                                        if (iIntValue >= 1) {
                                                            playURL = playInfo.getPlayURL();
                                                            if (playURL != null) {
                                                                wiVar.u(playURL2);
                                                            }
                                                            PlayInfo playInfo3 = playInfo;
                                                            int dpi6 = playInfo3.getDpi();
                                                            int dpi7 = playInfo3.getDpi();
                                                            int dpi8 = playInfo3.getDpi();
                                                            multiBit2 = playInfo3.getMultiBit();
                                                            if (multiBit2 != null) {
                                                                iIntValue2 = multiBit2.intValue();
                                                            } else {
                                                                iIntValue2 = 0;
                                                            }
                                                            wiVar.d(dpi6, 0, dpi7, dpi8, 0, iIntValue2, str4, false);
                                                        } else {
                                                            playURL = playInfo.getPlayURL();
                                                            if (playURL != null) {
                                                                wiVar.u(playURL2);
                                                            }
                                                            PlayInfo playInfo4 = playInfo;
                                                            int dpi9 = playInfo4.getDpi();
                                                            int dpi10 = playInfo4.getDpi();
                                                            int dpi11 = playInfo4.getDpi();
                                                            multiBit2 = playInfo4.getMultiBit();
                                                            if (multiBit2 != null) {
                                                                iIntValue2 = multiBit2.intValue();
                                                            } else {
                                                                iIntValue2 = 0;
                                                            }
                                                            wiVar.d(dpi9, 0, dpi10, dpi11, 0, iIntValue2, str4, false);
                                                        }
                                                    }
                                                }
                                                wiVar.w(j);
                                                wiVar.f3750h = z;
                                                b(wiVar);
                                                if (wiVar.p() == 0) {
                                                    a.set(wiVar);
                                                    d.incrementAndGet();
                                                    atomicReference2.set(Boolean.FALSE);
                                                    return true;
                                                }
                                                wiVar.B(c(), false);
                                                c().a();
                                            }
                                        }
                                    }
                                } catch (Exception unused) {
                                    rv.C("PlayEpisode", "[ParallelPlayer] 创建播放器异常");
                                }
                                atomicReference2.set(Boolean.FALSE);
                                return false;
                            }
                        } catch (Throwable th) {
                            atomicReference2.set(Boolean.FALSE);
                            throw th;
                        }
                    } while (atomicReference2.get() == bool);
                    atomicReference.set(null);
                    return false;
                }
            } while (atomicReference.get() == null);
        }
        return false;
    }
}
