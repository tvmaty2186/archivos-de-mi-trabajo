package defpackage;

import android.content.Context;
import android.content.Intent;
import android.graphics.PointF;
import android.media.MediaCodecInfo;
import android.media.MediaCodecList;
import android.os.Bundle;
import android.util.Log;
import androidx.core.app.NotificationCompat;
import androidx.datastore.core.CorruptionException;
import com.explorestack.protobuf.InvalidProtocolBufferException;
import com.facebook.appevents.AppEvent;
import com.facebook.appevents.ondeviceprocessing.RemoteServiceWrapper$EventType;
import com.facebook.internal.a0;
import com.facebook.internal.c0;
import com.google.android.gms.internal.measurement.zznu;
import com.google.android.gms.internal.measurement.zzog;
import com.google.android.gms.internal.measurement.zzoy;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import com.newleaf.app.android.victor.hall.series.second.SeriesSecondActivity;
import io.bidmachine.protobuf.rendering.RenderingTaskPermission;
import java.net.HttpURLConnection;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import java.util.Set;
import kotlin.collections.CollectionsKt;
import org.json.JSONArray;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public final class bs8 implements b91, lx8, x35, gi3, jc6, zs1, p88, vw8, ycc {
    public static final bs8 b = new bs8(0);
    public static final bs8 c = new bs8(1);
    public static final bs8 d = new bs8(2);
    public static final bs8 e = new bs8(3);
    public final /* synthetic */ int a;

    public bs8(mk3 mk3Var) {
        this.a = 12;
    }

    public static final Bundle f(RemoteServiceWrapper$EventType remoteServiceWrapper$EventType, String str, List list) {
        if (!st1.a.contains(bs8.class)) {
            try {
                remoteServiceWrapper$EventType.getClass();
                str.getClass();
                list.getClass();
                Bundle bundle = new Bundle();
                bundle.putString(NotificationCompat.CATEGORY_EVENT, remoteServiceWrapper$EventType.getEventType());
                bundle.putString(MBridgeConstans.APP_ID, str);
                if (RemoteServiceWrapper$EventType.CUSTOM_APP_EVENTS != remoteServiceWrapper$EventType) {
                    return bundle;
                }
                JSONArray jSONArrayI = b.i(str, list);
                if (jSONArrayI.length() != 0) {
                    bundle.putString("custom_events", jSONArrayI.toString());
                    return bundle;
                }
            } catch (Throwable th) {
                st1.a(bs8.class, th);
                return null;
            }
        }
        return null;
    }

    public static void k(Context context, String str, int i2, int i3, int i4, int i5, String str2) {
        int i6 = SeriesSecondActivity.G;
        context.getClass();
        Intent intent = new Intent(context, (Class<?>) SeriesSecondActivity.class);
        intent.putExtra("_pre_page_name", "discover");
        intent.putExtra("hall_data_id", i4);
        intent.putExtra("shelf_id", i2);
        intent.putExtra("tab_name", str);
        intent.putExtra("shelf_id_position", i3);
        intent.putExtra("channel_id", -1);
        intent.putExtra("batch_id", i5);
        intent.putExtra("last_playlist_id", str2);
        context.startActivity(intent);
    }

    @Override // defpackage.jc6
    public boolean a(String str, MediaCodecInfo.CodecCapabilities codecCapabilities) {
        return false;
    }

    @Override // defpackage.lx8
    public Object b(HttpURLConnection httpURLConnection) throws InvalidProtocolBufferException {
        RenderingTaskPermission from = RenderingTaskPermission.parseFrom(ll4.G(httpURLConnection));
        from.getClass();
        return from;
    }

    @Override // defpackage.jc6
    public boolean c(String str, String str2, MediaCodecInfo.CodecCapabilities codecCapabilities) {
        return "secure-playback".equals(str) && "video/avc".equals(str2);
    }

    @Override // defpackage.b91
    public PointF e(Random random, y81 y81Var) {
        y81Var.getClass();
        PointF pointF = y81Var.a;
        float f = pointF.x;
        PointF pointF2 = y81Var.b;
        float f2 = pointF2.x;
        float fA = (float) ij6.a(random.nextDouble(), f2, 2.0d, f - f2);
        float f3 = pointF.y;
        float f4 = pointF2.y;
        return new PointF(fA, (float) ij6.a(random.nextDouble(), f4, 2.0d, f3 - f4));
    }

    @Override // defpackage.p88
    public void g(int i2, Object obj) {
        String str;
        switch (i2) {
            case 1:
                str = "RESULT_INSTALL_SUCCESS";
                break;
            case 2:
                str = "RESULT_ALREADY_INSTALLED";
                break;
            case 3:
                str = "RESULT_UNSUPPORTED_ART_VERSION";
                break;
            case 4:
                str = "RESULT_NOT_WRITABLE";
                break;
            case 5:
                str = "RESULT_DESIRED_FORMAT_UNSUPPORTED";
                break;
            case 6:
                str = "RESULT_BASELINE_PROFILE_NOT_FOUND";
                break;
            case 7:
                str = "RESULT_IO_EXCEPTION";
                break;
            case 8:
                str = "RESULT_PARSE_EXCEPTION";
                break;
            case 9:
            default:
                str = "";
                break;
            case 10:
                str = "RESULT_INSTALL_SKIP_FILE_SUCCESS";
                break;
            case 11:
                str = "RESULT_DELETE_SKIP_FILE_SUCCESS";
                break;
        }
        if (i2 == 6 || i2 == 7 || i2 == 8) {
            Log.e("ProfileInstaller", str, (Throwable) obj);
        }
    }

    @Override // defpackage.jc6
    public int getCodecCount() {
        return MediaCodecList.getCodecCount();
    }

    @Override // defpackage.jc6
    public MediaCodecInfo getCodecInfoAt(int i2) {
        return MediaCodecList.getCodecInfoAt(i2);
    }

    /* JADX WARN: Code duplicated, block: B:8:0x001f  */
    public JSONArray i(String str, List list) {
        boolean z;
        Set set = st1.a;
        if (set.contains(this)) {
            return null;
        }
        try {
            JSONArray jSONArray = new JSONArray();
            ArrayList arrayListR0 = CollectionsKt.r0(list);
            cc3.b(arrayListR0);
            int i2 = 0;
            if (set.contains(this)) {
                z = false;
            } else {
                try {
                    a0 a0VarK = c0.k(str, false);
                    if (a0VarK != null) {
                        z = a0VarK.a;
                    } else {
                        z = false;
                    }
                } catch (Throwable th) {
                    st1.a(this, th);
                }
            }
            int size = arrayListR0.size();
            while (i2 < size) {
                Object obj = arrayListR0.get(i2);
                i2++;
                AppEvent appEvent = (AppEvent) obj;
                if (!appEvent.isImplicit() || (appEvent.isImplicit() && z)) {
                    jSONArray.put(appEvent.getJsonObject());
                }
            }
            return jSONArray;
        } catch (Throwable th2) {
            st1.a(this, th2);
            return null;
        }
    }

    public jna j(ox3 ox3Var) {
        String str = ox3Var.l;
        if (str != null) {
            switch (str) {
                case "application/vnd.dvb.ait":
                    return new iw();
                case "application/x-icy":
                    return new kr4();
                case "application/id3":
                    return new qr4(null);
                case "application/x-emsg":
                    return new wc3();
                case "application/x-scte35":
                    return new ks9();
            }
        }
        zg0.p(jl5.h("Attempted to create decoder for unsupported MIME type: ", str));
        return null;
    }

    /*  JADX ERROR: JadxRuntimeException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't find top splitter block for handler:B:30:0x002c
        	at jadx.core.utils.BlockUtils.getTopSplitterForHandler(BlockUtils.java:1478)
        	at jadx.core.dex.visitors.regions.maker.ExcHandlersRegionMaker.collectHandlerRegions(ExcHandlersRegionMaker.java:53)
        	at jadx.core.dex.visitors.regions.maker.ExcHandlersRegionMaker.process(ExcHandlersRegionMaker.java:38)
        	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:27)
        */
    public io.bidmachine.LabelData l(com.explorestack.protobuf.adcom.Ad.Display.Native.Asset.LabelAsset r5) {
        /*
            r4 = this;
            r5.getClass()
            r4 = 0
            com.explorestack.protobuf.adcom.NativeAssetPosition r0 = r5.getPos()     // Catch: java.lang.Throwable -> L62
            r0.getClass()     // Catch: java.lang.Throwable -> L62
            r1 = 2
            int[] r2 = defpackage.a48.$EnumSwitchMapping$0     // Catch: java.lang.Throwable -> L2c
            int r0 = r0.ordinal()     // Catch: java.lang.Throwable -> L2c
            r0 = r2[r0]     // Catch: java.lang.Throwable -> L2c
            r2 = 1
            if (r0 == r2) goto L29
            if (r0 == r1) goto L26
            r2 = 3
            if (r0 == r2) goto L23
            r2 = 4
            if (r0 == r2) goto L20
            goto L2c
        L20:
            io.bidmachine.PositionData r0 = io.bidmachine.PositionData.BottomRight     // Catch: java.lang.Throwable -> L2c
            goto L2d
        L23:
            io.bidmachine.PositionData r0 = io.bidmachine.PositionData.BottomLeft     // Catch: java.lang.Throwable -> L2c
            goto L2d
        L26:
            io.bidmachine.PositionData r0 = io.bidmachine.PositionData.TopRight     // Catch: java.lang.Throwable -> L2c
            goto L2d
        L29:
            io.bidmachine.PositionData r0 = io.bidmachine.PositionData.TopLeft     // Catch: java.lang.Throwable -> L2c
            goto L2d
        L2c:
            r0 = r4
        L2d:
            if (r0 != 0) goto L30
            goto L62
        L30:
            java.lang.String r2 = r5.getContent()     // Catch: java.lang.Throwable -> L62
            r2.getClass()     // Catch: java.lang.Throwable -> L62
            java.nio.charset.Charset r3 = kotlin.text.Charsets.UTF_8     // Catch: java.lang.Throwable -> L62
            byte[] r2 = r2.getBytes(r3)     // Catch: java.lang.Throwable -> L62
            r2.getClass()     // Catch: java.lang.Throwable -> L62
            byte[] r1 = android.util.Base64.decode(r2, r1)     // Catch: java.lang.Throwable -> L45
            goto L46
        L45:
            r1 = r4
        L46:
            if (r1 != 0) goto L49
            goto L62
        L49:
            int r2 = r1.length     // Catch: java.lang.Throwable -> L62
            r3 = 0
            android.graphics.Bitmap r1 = android.graphics.BitmapFactory.decodeByteArray(r1, r3, r2)     // Catch: java.lang.Throwable -> L62
            io.bidmachine.LabelData r2 = new io.bidmachine.LabelData     // Catch: java.lang.Throwable -> L62
            int r3 = r5.getW()     // Catch: java.lang.Throwable -> L62
            float r3 = (float) r3     // Catch: java.lang.Throwable -> L62
            int r5 = r5.getH()     // Catch: java.lang.Throwable -> L62
            float r5 = (float) r5     // Catch: java.lang.Throwable -> L62
            r1.getClass()     // Catch: java.lang.Throwable -> L62
            r2.<init>(r3, r5, r1, r0)     // Catch: java.lang.Throwable -> L62
            r4 = r2
        L62:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bs8.l(com.explorestack.protobuf.adcom.Ad$Display$Native$Asset$LabelAsset):io.bidmachine.LabelData");
    }

    public boolean m(ox3 ox3Var) {
        String str = ox3Var.l;
        return MimeTypes.APPLICATION_ID3.equals(str) || MimeTypes.APPLICATION_EMSG.equals(str) || MimeTypes.APPLICATION_SCTE35.equals(str) || "application/x-icy".equals(str) || "application/vnd.dvb.ait".equals(str);
    }

    @Override // defpackage.jc6
    public boolean secureDecodersExplicit() {
        return false;
    }

    @Override // defpackage.gi3
    /* JADX INFO: renamed from: track */
    public dha mo564track(int i2, int i3) {
        return new a33();
    }

    @Override // defpackage.ycc
    public Object zza() {
        switch (this.a) {
            case 19:
                return Boolean.valueOf(zzoy.zzc());
            case 20:
                return Integer.valueOf((int) zznu.zzy());
            case 21:
                return Long.valueOf(zznu.zzx());
            case 22:
                return zznu.zzbm();
            default:
                return Boolean.valueOf(zzog.zzc());
        }
    }

    public /* synthetic */ bs8(int i2) {
        this.a = i2;
    }

    @Override // defpackage.gi3
    public void endTracks() {
    }

    @Override // defpackage.zs1
    public Object d(CorruptionException corruptionException) throws CorruptionException {
        throw corruptionException;
    }

    @Override // defpackage.gi3
    public void h(n99 n99Var) {
    }
}
