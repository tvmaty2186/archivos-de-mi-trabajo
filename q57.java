package defpackage;

import android.content.Context;
import android.content.Intent;
import android.graphics.PointF;
import android.graphics.Typeface;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import com.airbnb.lottie.parser.moshi.JsonReader$Token;
import com.airbnb.lottie.parser.moshi.a;
import com.alibaba.netspeed.network.Diagnosis;
import com.alibaba.netspeed.network.Log;
import com.aliyun.sls.android.network_diagnosis.INetworkDiagnosis;
import com.cicada.player.utils.webVtt.VttCssStyle;
import com.google.android.gms.internal.measurement.zznu;
import com.google.android.gms.internal.measurement.zzoh;
import com.google.common.collect.ImmutableList;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import com.newleaf.app.android.victor.bean.UserInfo;
import com.newleaf.app.android.victor.hall.tag.FilterTagBookActivity;
import com.newleaf.app.android.victor.report.kissreport.c;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.concurrent.Executor;
import javax.net.SocketFactory;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;
import org.slf4j.helpers.NOPLogger;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class q57 implements sk1, nza, w35, x35, mi2, ro4, ao4, ns7, ed7, ycc {
    public static q57 b;
    public static final q57 c = new q57(1);
    public static final q57 d = new q57(2);
    public final /* synthetic */ int a;

    public q57() {
        this.a = 4;
        new y73();
    }

    public static byte[] f(long j, ImmutableList immutableList) {
        qh1 qh1Var = new qh1(24);
        ArrayList<? extends Parcelable> arrayList = new ArrayList<>(immutableList.size());
        int size = immutableList.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = immutableList.get(i2);
            i2++;
            arrayList.add((Bundle) qh1Var.apply(obj));
        }
        Bundle bundle = new Bundle();
        bundle.putParcelableArrayList("c", arrayList);
        bundle.putLong(DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, j);
        Parcel parcelObtain = Parcel.obtain();
        parcelObtain.writeBundle(bundle);
        byte[] bArrMarshall = parcelObtain.marshall();
        parcelObtain.recycle();
        return bArrMarshall;
    }

    public static void g(Context context, String str, String str2, int i2, int i3, int i4, String str3, String str4, String str5, Integer num, Integer num2, Integer num3, Integer num4, String str6, Integer num5, String str7, int i5) {
        int i6 = FilterTagBookActivity.H;
        Integer num6 = 0;
        String str8 = (i5 & 2) != 0 ? "discover" : str;
        String str9 = (i5 & 128) != 0 ? "" : str4;
        Integer num7 = (i5 & 1024) != 0 ? null : num2;
        Integer num8 = (i5 & VttCssStyle.STYLE_HAS_SHADOW_WIDTH) != 0 ? num6 : num3;
        num6 = (i5 & 4096) == 0 ? num4 : 0;
        String str10 = (i5 & 8192) != 0 ? "" : str6;
        Integer num9 = (i5 & 16384) != 0 ? null : num5;
        String str11 = (i5 & 32768) != 0 ? null : str7;
        context.getClass();
        str2.getClass();
        str9.getClass();
        c.a1(lt8.a, str8, str3, str9, str5, str2, num, num7, null, 128);
        Intent intent = new Intent(context, (Class<?>) FilterTagBookActivity.class);
        intent.putExtra("tab_name", str2);
        intent.putExtra("see_all_jump_mode", i3);
        intent.putExtra("shelf_id_position", i2);
        intent.putExtra("_pre_page_name", str8);
        intent.putExtra("channel_id", i4);
        intent.putExtra("hall_data_id", num8);
        intent.putExtra("shelf_id", num6);
        intent.putExtra("second_channel_id", str10);
        intent.putExtra("book_type", num9);
        intent.putExtra("genre_text", str11);
        context.startActivity(intent);
    }

    public static void h(String str, String str2, List list) {
        str.getClass();
        str2.getClass();
        list.getClass();
        UserInfo userInfoB = xxa.a.B();
        if (userInfoB == null || !userInfoB.getH5_performance_monitor_switch()) {
            return;
        }
        aa4 aa4Var = tt8.a;
        LinkedHashMap linkedHashMapN = v10.n("activity_id", str, "trace_id", str2);
        linkedHashMapN.put("is_tab", 1);
        linkedHashMapN.put("action_info", list);
        Unit unit = Unit.a;
        aa4Var.m("m_performance_event", "h5_load_stat", linkedHashMapN);
    }

    @Override // defpackage.ns7
    public Typeface a(pv3 pv3Var, int i2) {
        pv3Var.getClass();
        if (i2 == 0 && Intrinsics.b(pv3Var, pv3.d)) {
            Typeface typeface = Typeface.DEFAULT;
            typeface.getClass();
            return typeface;
        }
        Typeface typefaceDefaultFromStyle = Typeface.defaultFromStyle(qhc.A(pv3Var, i2));
        typefaceDefaultFromStyle.getClass();
        return typefaceDefaultFromStyle;
    }

    @Override // defpackage.ed7
    public long b(ei3 ei3Var) {
        return -1L;
    }

    @Override // defpackage.sk1
    public Object c(tr trVar) {
        Object objC = trVar.c(new xd8(dra.class, Executor.class));
        objC.getClass();
        return xz8.B((Executor) objC);
    }

    @Override // defpackage.ed7
    /* JADX INFO: renamed from: createSeekMap */
    public n99 mo0createSeekMap() {
        return new oa0(C.TIME_UNSET);
    }

    @Override // defpackage.ao4
    public cz5 d(String str) {
        return NOPLogger.NOP_LOGGER;
    }

    @Override // defpackage.ns7
    public Typeface e(f74 f74Var, pv3 pv3Var, int i2) {
        f74Var.getClass();
        pv3Var.getClass();
        int i3 = pv3Var.a / 100;
        if (i3 >= 0 && i3 < 2) {
            throw null;
        }
        if ((2 <= i3 && i3 < 4) || i3 == 4 || i3 == 5) {
            throw null;
        }
        if ((6 > i3 || i3 >= 8) && 8 <= i3 && i3 < 11) {
            throw null;
        }
        throw null;
    }

    @Override // defpackage.nza
    public Object k(a aVar, float f) {
        JsonReader$Token jsonReader$TokenZ = aVar.Z();
        if (jsonReader$TokenZ == JsonReader$Token.BEGIN_ARRAY) {
            return uk5.b(aVar, f);
        }
        if (jsonReader$TokenZ == JsonReader$Token.BEGIN_OBJECT) {
            return uk5.b(aVar, f);
        }
        if (jsonReader$TokenZ != JsonReader$Token.NUMBER) {
            ho3.g(jsonReader$TokenZ, "Cannot convert json to point. Next token is ");
            return null;
        }
        PointF pointF = new PointF(((float) aVar.s()) * f, ((float) aVar.s()) * f);
        while (aVar.p()) {
            aVar.m0();
        }
        return pointF;
    }

    @Override // defpackage.mi2
    public void o(String str, String str2, long j, JSONObject jSONObject, Object obj, li2 li2Var) {
        nx2 nx2Var = (nx2) obj;
        String strAddToTaskMap = Diagnosis.addToTaskMap(new ni2(str, jSONObject, nx2Var));
        if (strAddToTaskMap != null) {
            String string = nx2Var.m;
            if (string == null || string.equalsIgnoreCase("")) {
                try {
                    string = jSONObject.getString("dns");
                } catch (JSONException e) {
                    e.printStackTrace();
                }
            }
            String str3 = string;
            if (yk7.z(str3) || yk7.z(nx2Var.b)) {
                Diagnosis.directCallback(nx2Var, -90003, "param domain or nameServer null");
                return;
            }
            if (yk7.z(nx2Var.n)) {
                nx2Var.n = INetworkDiagnosis.DNS_TYPE_IPv4;
            }
            if (yk7.z(strAddToTaskMap) || yk7.z(str) || yk7.z(str2)) {
                Diagnosis.directCallback(nx2Var, -90004, "param null, internal error");
                return;
            }
            Diagnosis.startDns(strAddToTaskMap, str, j, str2, nx2Var.b, str3, nx2Var.n, nx2Var.e);
            StringBuilder sb = new StringBuilder("start dns ");
            dv9.x(sb, nx2Var.b, ", server: ", str3, ", type: ");
            dv9.x(sb, nx2Var.n, " by ", str2, " with netId: ");
            sb.append(j);
            Log.c("Diagnosis", sb.toString());
        }
    }

    @Override // defpackage.ycc
    public Object zza() {
        switch (this.a) {
            case 19:
                return Integer.valueOf((int) zznu.zzk());
            case 20:
                return Long.valueOf(zznu.zzam());
            case 21:
                return Long.valueOf(zznu.zzak());
            default:
                return Boolean.valueOf(zzoh.zzb());
        }
    }

    public /* synthetic */ q57(int i2) {
        this.a = i2;
    }

    @Override // defpackage.ed7
    public void startSeek(long j) {
    }

    @Override // defpackage.mi2
    public void w(String str, String str2, SocketFactory socketFactory, JSONObject jSONObject, ul4 ul4Var, li2 li2Var) {
    }
}
