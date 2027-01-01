package defpackage;

import android.content.Context;
import android.content.Intent;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.os.IBinder;
import android.os.IInterface;
import android.os.ParcelFileDescriptor;
import android.util.Log;
import com.alibaba.netspeed.network.Diagnosis;
import com.facebook.internal.g1;
import com.google.android.gms.ads.OnUserEarnedRewardListener;
import com.google.android.gms.ads.rewarded.RewardItem;
import com.google.android.gms.internal.measurement.zznu;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import com.newleaf.app.android.victor.login.email.v2.EmailCodeActivity;
import io.bidmachine.media3.common.b;
import java.io.File;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import javax.net.SocketFactory;
import kotlin.collections.CollectionsKt;
import kotlinx.coroutines.flow.SharingCommand;
import okio.ByteString;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class nl4 implements h5, yv0, x1a, mi2, wl3, mp4, ek9, OnUserEarnedRewardListener, ycc, gbc {
    public static final nl4 b = new nl4(1);
    public static final nl4 c = new nl4(2);
    public static final nl4 d = new nl4(3);
    public final /* synthetic */ int a;

    public /* synthetic */ nl4(int i2) {
        this.a = i2;
    }

    public static void B(Context context, String str, String str2, String str3, String str4, String str5) {
        context.getClass();
        str.getClass();
        str2.getClass();
        str3.getClass();
        str4.getClass();
        str5.getClass();
        Intent intent = new Intent(context, (Class<?>) EmailCodeActivity.class);
        intent.putExtra("email", str);
        intent.putExtra("fromPage", str2);
        intent.putExtra("scene", str3);
        intent.putExtra("userScene", str4);
        intent.putExtra("pageName", str5);
        context.startActivity(intent);
    }

    public static void C(int i2, String str, String str2) {
        Log.println(i2, "unknown:" + str, str2);
    }

    public static void D(String str, int i2, String str2, Throwable th) {
        String strH = jl5.h("unknown:", str);
        StringBuilder sbM = do3.m(str2, '\n');
        sbM.append(th == null ? "" : Log.getStackTraceString(th));
        Log.println(i2, strH, sbM.toString());
    }

    public static void E() {
        File[] fileArrListFiles;
        if (g1.w()) {
            return;
        }
        File fileB = d12.B();
        int i2 = 5;
        if (fileB == null) {
            fileArrListFiles = new File[0];
        } else {
            fileArrListFiles = fileB.listFiles(new tt1(i2));
            if (fileArrListFiles == null) {
                fileArrListFiles = new File[0];
            }
        }
        ArrayList arrayList = new ArrayList(fileArrListFiles.length);
        for (File file : fileArrListFiles) {
            arrayList.add(ju1.G(file));
        }
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        int i3 = 0;
        while (i3 < size) {
            Object obj = arrayList.get(i3);
            i3++;
            if (((rz4) obj).a()) {
                arrayList2.add(obj);
            }
        }
        List listI0 = CollectionsKt.i0(arrayList2, new u(8));
        JSONArray jSONArray = new JSONArray();
        e05 e05VarB = jg8.j(0, Math.min(listI0.size(), 5)).iterator();
        while (e05VarB.c) {
            jSONArray.put(listI0.get(e05VarB.nextInt()));
        }
        d12.Q("crash_reports", jSONArray, new v(listI0, 1));
    }

    public static ul7 x(String str) {
        str.getClass();
        ByteString byteString = e.a;
        bt0 bt0Var = new bt0();
        bt0Var.C0(str);
        return e.d(bt0Var, false);
    }

    public static ul7 y(File file) {
        String str = ul7.b;
        String string = file.toString();
        string.getClass();
        return x(string);
    }

    public static boolean z(int i2) {
        return 5 <= i2;
    }

    @Override // defpackage.wl3
    public Class a() {
        return ParcelFileDescriptor.class;
    }

    @Override // defpackage.gbc
    public Object b(IBinder iBinder) {
        int i2 = xac.a;
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.play.core.hsdp.protocol.IHpoaService");
        return iInterfaceQueryLocalInterface instanceof dcc ? (dcc) iInterfaceQueryLocalInterface : new o9c(iBinder, "com.google.android.play.core.hsdp.protocol.IHpoaService");
    }

    @Override // defpackage.x1a
    public boolean c(b bVar) {
        String str = bVar.n;
        return Objects.equals(str, MimeTypes.TEXT_SSA) || Objects.equals(str, MimeTypes.TEXT_VTT) || Objects.equals(str, MimeTypes.APPLICATION_MP4VTT) || Objects.equals(str, MimeTypes.APPLICATION_SUBRIP) || Objects.equals(str, MimeTypes.APPLICATION_TX3G) || Objects.equals(str, MimeTypes.APPLICATION_PGS) || Objects.equals(str, MimeTypes.APPLICATION_VOBSUB) || Objects.equals(str, MimeTypes.APPLICATION_DVBSUBS) || Objects.equals(str, MimeTypes.APPLICATION_TTML);
    }

    @Override // defpackage.yv0
    public byte[] copyFrom(byte[] bArr, int i2, int i3) {
        return Arrays.copyOfRange(bArr, i2, i3 + i2);
    }

    @Override // defpackage.wl3
    public Object g(File file) {
        return ParcelFileDescriptor.open(file, 268435456);
    }

    @Override // defpackage.ek9
    public gr3 i(f1a f1aVar) {
        return new jo1(SharingCommand.START, 1);
    }

    @Override // defpackage.x1a
    public int l(b bVar) {
        String str = bVar.n;
        if (str != null) {
            switch (str) {
                case "application/dvbsubs":
                case "application/pgs":
                case "application/x-mp4-vtt":
                    return 2;
                case "text/vtt":
                    return 1;
                case "application/x-quicktime-tx3g":
                    return 2;
                case "text/x-ssa":
                    return 1;
                case "application/vobsub":
                    return 2;
                case "application/x-subrip":
                case "application/ttml+xml":
                    return 1;
            }
        }
        zg0.p(jl5.h("Unsupported MIME type: ", str));
        return 0;
    }

    @Override // defpackage.x1a
    public z1a m(b bVar) {
        int i2;
        String str = bVar.n;
        List list = bVar.q;
        if (str != null) {
            switch (str) {
                case "application/dvbsubs":
                    kfa kfaVar = new kfa();
                    gl7 gl7Var = new gl7((byte[]) list.get(0));
                    int iZ = gl7Var.z();
                    int iZ2 = gl7Var.z();
                    Paint paint = new Paint();
                    kfaVar.a = paint;
                    paint.setStyle(Paint.Style.FILL_AND_STROKE);
                    paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC));
                    paint.setPathEffect(null);
                    Paint paint2 = new Paint();
                    kfaVar.b = paint2;
                    paint2.setStyle(Paint.Style.FILL);
                    paint2.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OVER));
                    paint2.setPathEffect(null);
                    kfaVar.c = new Canvas();
                    kfaVar.d = new p33(719, 575, 0, 719, 0, 575);
                    kfaVar.e = new n33(0, new int[]{0, -1, -16777216, -8421505}, kfa.f(), kfa.h());
                    kfaVar.f = new z33(iZ, iZ2, 0);
                    return kfaVar;
                case "application/pgs":
                    return new ve9(15);
                case "application/x-mp4-vtt":
                    return new fo4(8);
                case "text/vtt":
                    return new ah6(24);
                case "application/x-quicktime-tx3g":
                    return new tla(list);
                case "text/x-ssa":
                    return new et9(list);
                case "application/vobsub":
                    geb gebVar = new geb();
                    gebVar.a = new gl7();
                    gebVar.b = new gl7();
                    rib ribVar = new rib();
                    gebVar.c = ribVar;
                    String strTrim = new String((byte[]) list.get(0), StandardCharsets.UTF_8).trim();
                    int i3 = jya.a;
                    for (String str2 : strTrim.split("\\r?\\n", -1)) {
                        if (str2.startsWith("palette: ")) {
                            String[] strArrSplit = str2.substring(9).split(",", -1);
                            ribVar.d = new int[strArrSplit.length];
                            for (int i4 = 0; i4 < strArrSplit.length; i4++) {
                                int[] iArr = ribVar.d;
                                try {
                                    i2 = Integer.parseInt(strArrSplit[i4].trim(), 16);
                                } catch (RuntimeException unused) {
                                    i2 = 0;
                                }
                                iArr[i4] = i2;
                            }
                        } else if (str2.startsWith("size: ")) {
                            String[] strArrSplit2 = str2.substring(6).trim().split("x", -1);
                            if (strArrSplit2.length == 2) {
                                try {
                                    ribVar.e = Integer.parseInt(strArrSplit2[0]);
                                    ribVar.f = Integer.parseInt(strArrSplit2[1]);
                                    ribVar.b = true;
                                } catch (RuntimeException e) {
                                    te6.K0("Parsing IDX failed", e);
                                }
                            }
                        }
                    }
                    return gebVar;
                case "application/x-subrip":
                    return new n0a();
                case "application/ttml+xml":
                    return new lla();
            }
        }
        zg0.p(jl5.h("Unsupported MIME type: ", str));
        return null;
    }

    @Override // defpackage.mi2
    public void o(String str, String str2, long j, JSONObject jSONObject, Object obj, li2 li2Var) {
        String str3;
        String str4;
        String str5;
        String str6;
        String str7;
        long j2;
        String strAddToTaskMap;
        String strAddToTaskMap2;
        qp6 qp6Var = (qp6) obj;
        if (yk7.z(str) || yk7.z(str2) || yk7.z(qp6Var.b)) {
            Diagnosis.directCallback(qp6Var, -90004, "param null, internal error");
            return;
        }
        String str8 = qp6Var.o;
        if (str8 == null || (!(str8.equalsIgnoreCase("all") || qp6Var.o.equalsIgnoreCase("icmp")) || (strAddToTaskMap2 = Diagnosis.addToTaskMap(new ni2(str, jSONObject, qp6Var))) == null)) {
            str3 = ", maxTimes: ";
            str4 = "Diagnosis";
            str5 = " with netId: ";
            str6 = str2;
            str7 = "start mtr ";
            j2 = j;
        } else {
            str3 = ", maxTimes: ";
            str6 = str2;
            str7 = "start mtr ";
            j2 = j;
            Diagnosis.startMtr(strAddToTaskMap2, str, 1, j2, str6, qp6Var.b, qp6Var.m, qp6Var.n, qp6Var.d, qp6Var.e, qp6Var.g);
            StringBuilder sb = new StringBuilder(str7);
            sb.append(qp6Var.b);
            sb.append(str3);
            str5 = " with netId: ";
            y02.p(qp6Var.d, " by", str6, str5, sb);
            sb.append(j2);
            str4 = "Diagnosis";
            com.alibaba.netspeed.network.Log.c(str4, sb.toString());
        }
        String str9 = qp6Var.o;
        if (str9 != null) {
            if ((str9.equalsIgnoreCase("all") || qp6Var.o.equalsIgnoreCase("udp")) && (strAddToTaskMap = Diagnosis.addToTaskMap(new ni2(str, jSONObject, qp6Var))) != null) {
                Diagnosis.startMtr(strAddToTaskMap, str, 17, j2, str6, qp6Var.b, qp6Var.m, qp6Var.n, qp6Var.d, qp6Var.e, qp6Var.g);
                StringBuilder sb2 = new StringBuilder(str7);
                sb2.append(qp6Var.b);
                sb2.append(str3);
                y02.p(qp6Var.d, " by", str6, str5, sb2);
                sb2.append(j2);
                com.alibaba.netspeed.network.Log.c(str4, sb2.toString());
            }
        }
    }

    @Override // defpackage.wl3
    public void r(Object obj) throws IOException {
        ((ParcelFileDescriptor) obj).close();
    }

    public String toString() {
        switch (this.a) {
            case 2:
                return "coil.request.NullRequestData";
            case 16:
                return "SharingStarted.Eagerly";
            default:
                return super.toString();
        }
    }

    @Override // defpackage.ycc
    public Object zza() {
        switch (this.a) {
            case 19:
                return Integer.valueOf((int) zznu.zzar());
            case 20:
                return Long.valueOf(zznu.zzs());
            case 21:
                return Integer.valueOf((int) zznu.zzj());
            default:
                return Boolean.valueOf(zznu.zzbo());
        }
    }

    @Override // com.google.android.gms.ads.OnUserEarnedRewardListener
    public void onUserEarnedReward(RewardItem rewardItem) {
    }

    @Override // defpackage.mp4
    public void k(uk4 uk4Var, int i2, int i3) {
    }

    @Override // defpackage.mi2
    public void w(String str, String str2, SocketFactory socketFactory, JSONObject jSONObject, ul4 ul4Var, li2 li2Var) {
    }
}
