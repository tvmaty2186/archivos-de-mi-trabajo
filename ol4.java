package defpackage;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.IBinder;
import android.os.IInterface;
import androidx.compose.ui.unit.LayoutDirection;
import com.airbnb.lottie.parser.moshi.a;
import com.alibaba.netspeed.network.Diagnosis;
import com.alibaba.netspeed.network.Log;
import com.google.android.gms.ads.OnUserEarnedRewardListener;
import com.google.android.gms.ads.rewarded.RewardItem;
import com.google.android.gms.internal.measurement.zznu;
import com.google.android.gms.tasks.SuccessContinuation;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import com.newleaf.app.android.victor.hall.plantgrass.PlantGrassSeriesDetailActivity;
import com.newleaf.app.android.victor.login.email.EmailOperateSuccessActivity;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.Arrays;
import java.util.concurrent.Executor;
import java.util.regex.Pattern;
import javax.net.SocketFactory;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class ol4 implements sk1, nza, pr5, SuccessContinuation, mi2, wl3, kh4, zg9, OnUserEarnedRewardListener, ycc, gbc {
    public static final ol4 b = new ol4(1);
    public static final ol4 c = new ol4(2);
    public static final ol4 d = new ol4(3);
    public static ol4 e;
    public final /* synthetic */ int a;

    public /* synthetic */ ol4(int i2) {
        this.a = i2;
    }

    public static void B(Context context, String str, int i2, String str2) {
        context.getClass();
        str.getClass();
        str2.getClass();
        Intent intent = new Intent(context, (Class<?>) PlantGrassSeriesDetailActivity.class);
        intent.putExtra("_pre_page_name", str);
        intent.putExtra("extra_playlist_id", str2);
        intent.putExtra("extra_hall_id", i2);
        if (!(context instanceof Activity)) {
            intent.addFlags(268435456);
        }
        context.startActivity(intent);
    }

    public static void C(int i2, Context context) {
        int i3 = EmailOperateSuccessActivity.F;
        context.getClass();
        Intent intent = new Intent(context, (Class<?>) EmailOperateSuccessActivity.class);
        intent.putExtra("_pre_page_name", "");
        intent.putExtra("from", i2);
        if (!(context instanceof Activity)) {
            intent.addFlags(268435456);
        }
        context.startActivity(intent);
    }

    public static final String x(int i2) {
        Lazy lazy = dw0.c;
        return i2 == Integer.MAX_VALUE ? "" : String.valueOf(i2);
    }

    public static dw0 y(String str) {
        if (str == null) {
            return null;
        }
        try {
            Object value = dw0.c.getValue();
            value.getClass();
            String[] strArrSplit = ((Pattern) value).split(str);
            gf8.h(Boolean.valueOf(strArrSplit.length == 4));
            gf8.h(Boolean.valueOf(Intrinsics.b(strArrSplit[0], "bytes")));
            String str2 = strArrSplit[1];
            str2.getClass();
            int i2 = Integer.parseInt(str2);
            String str3 = strArrSplit[2];
            str3.getClass();
            int i3 = Integer.parseInt(str3);
            String str4 = strArrSplit[3];
            str4.getClass();
            int i4 = Integer.parseInt(str4);
            gf8.h(Boolean.valueOf(i3 > i2));
            gf8.h(Boolean.valueOf(i4 > i3));
            return i3 < i4 - 1 ? new dw0(i2, i3) : new dw0(i2, Integer.MAX_VALUE);
        } catch (IllegalArgumentException e2) {
            l2c.l(String.format(null, "Invalid Content-Range header value: \"%s\"", Arrays.copyOf(new Object[]{str}, 1)), e2);
            return null;
        }
    }

    @Override // defpackage.wl3
    public Class a() {
        return InputStream.class;
    }

    @Override // defpackage.gbc
    public Object b(IBinder iBinder) {
        int i2 = cdc.a;
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.play.core.hsdp.protocol.IHsdpService");
        return iInterfaceQueryLocalInterface instanceof wdc ? (wdc) iInterfaceQueryLocalInterface : new vcc(iBinder, "com.google.android.play.core.hsdp.protocol.IHsdpService");
    }

    @Override // defpackage.sk1
    public Object c(tr trVar) {
        Object objC = trVar.c(new xd8(hb0.class, Executor.class));
        objC.getClass();
        return xz8.B((Executor) objC);
    }

    @Override // defpackage.wl3
    public Object g(File file) {
        return new FileInputStream(file);
    }

    @Override // defpackage.pr5
    public void i(yr5 yr5Var) {
        yr5Var.onStart();
    }

    @Override // defpackage.nza
    public Object k(a aVar, float f) {
        return uk5.b(aVar, f);
    }

    @Override // defpackage.zg9
    public jx6 l(long j, LayoutDirection layoutDirection, xe2 xe2Var) {
        layoutDirection.getClass();
        xe2Var.getClass();
        return new yh7(gf8.b(vc7.b, j));
    }

    @Override // defpackage.wl3
    public void r(Object obj) throws IOException {
        ((InputStream) obj).close();
    }

    @Override // com.google.android.gms.tasks.SuccessContinuation
    public Task then(Object obj) {
        return Tasks.forResult(Boolean.TRUE);
    }

    public String toString() {
        switch (this.a) {
            case 15:
                return "RectangleShape";
            default:
                return super.toString();
        }
    }

    @Override // defpackage.mi2
    public void w(String str, String str2, SocketFactory socketFactory, JSONObject jSONObject, ul4 ul4Var, li2 li2Var) {
        String strAddToTaskMap = Diagnosis.addToTaskMap(new ni2(str, jSONObject, ul4Var));
        if (strAddToTaskMap != null) {
            ul4Var.a = str;
            ul4Var.o = strAddToTaskMap;
            Diagnosis.startHttp(socketFactory, ul4Var);
            String str3 = Diagnosis.TAG;
            StringBuilder sb = new StringBuilder("start http ping ");
            dv9.x(sb, ul4Var.m, " by ", str2, " with connectionType: ");
            sb.append(str2);
            sb.append(", key: ");
            sb.append(strAddToTaskMap);
            Log.c(str3, sb.toString());
        }
    }

    public String z(String str) {
        char c2;
        long j;
        long j2;
        byte b2;
        long j3;
        byte[] bytes = str.getBytes(Charsets.b);
        bytes.getClass();
        int length = str.length();
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(bytes);
        byteBufferWrap.order(ByteOrder.LITTLE_ENDIAN);
        long jRotateLeft = 0;
        long jRotateLeft2 = 0;
        while (byteBufferWrap.remaining() >= 16) {
            long j4 = byteBufferWrap.getLong();
            long j5 = byteBufferWrap.getLong();
            long jRotateLeft3 = ((Long.rotateLeft((Long.rotateLeft(j4 * (-8663945395140668459L), 31) * 5545529020109919103L) ^ jRotateLeft, 27) + jRotateLeft2) * 5) + 1390208809;
            jRotateLeft2 = ((Long.rotateLeft(jRotateLeft2 ^ (Long.rotateLeft(5545529020109919103L * j5, 33) * (-8663945395140668459L)), 31) + jRotateLeft3) * 5) + 944331445;
            jRotateLeft = jRotateLeft3;
        }
        byteBufferWrap.compact();
        byteBufferWrap.flip();
        if (byteBufferWrap.remaining() > 0) {
            switch (byteBufferWrap.remaining()) {
                case 1:
                    jRotateLeft = jRotateLeft;
                    j = ((long) byteBufferWrap.get(0)) & 255;
                    j3 = 0;
                    jRotateLeft ^= Long.rotateLeft(j * (-8663945395140668459L), 31) * 5545529020109919103L;
                    c2 = '!';
                    jRotateLeft2 ^= Long.rotateLeft(j3 * 5545529020109919103L, 33) * (-8663945395140668459L);
                    break;
                case 2:
                    j2 = (((long) byteBufferWrap.get(1)) & 255) << 8;
                    b2 = byteBufferWrap.get(0);
                    j = (((long) b2) & 255) ^ j2;
                    j3 = 0;
                    jRotateLeft ^= Long.rotateLeft(j * (-8663945395140668459L), 31) * 5545529020109919103L;
                    c2 = '!';
                    jRotateLeft2 ^= Long.rotateLeft(j3 * 5545529020109919103L, 33) * (-8663945395140668459L);
                    break;
                case 3:
                    jRotateLeft = jRotateLeft;
                    j = (((((long) byteBufferWrap.get(2)) & 255) << 16) ^ ((((long) byteBufferWrap.get(1)) & 255) << 8)) ^ (((long) byteBufferWrap.get(0)) & 255);
                    j3 = 0;
                    jRotateLeft ^= Long.rotateLeft(j * (-8663945395140668459L), 31) * 5545529020109919103L;
                    c2 = '!';
                    jRotateLeft2 ^= Long.rotateLeft(j3 * 5545529020109919103L, 33) * (-8663945395140668459L);
                    break;
                case 4:
                    j2 = (((((long) byteBufferWrap.get(3)) & 255) << 24) ^ ((((long) byteBufferWrap.get(2)) & 255) << 16)) ^ ((((long) byteBufferWrap.get(1)) & 255) << 8);
                    b2 = byteBufferWrap.get(0);
                    j = (((long) b2) & 255) ^ j2;
                    j3 = 0;
                    jRotateLeft ^= Long.rotateLeft(j * (-8663945395140668459L), 31) * 5545529020109919103L;
                    c2 = '!';
                    jRotateLeft2 ^= Long.rotateLeft(j3 * 5545529020109919103L, 33) * (-8663945395140668459L);
                    break;
                case 5:
                    j2 = ((((((long) byteBufferWrap.get(4)) & 255) << 32) ^ ((((long) byteBufferWrap.get(3)) & 255) << 24)) ^ ((((long) byteBufferWrap.get(2)) & 255) << 16)) ^ ((((long) byteBufferWrap.get(1)) & 255) << 8);
                    b2 = byteBufferWrap.get(0);
                    j = (((long) b2) & 255) ^ j2;
                    j3 = 0;
                    jRotateLeft ^= Long.rotateLeft(j * (-8663945395140668459L), 31) * 5545529020109919103L;
                    c2 = '!';
                    jRotateLeft2 ^= Long.rotateLeft(j3 * 5545529020109919103L, 33) * (-8663945395140668459L);
                    break;
                case 6:
                    j2 = (((((((long) byteBufferWrap.get(5)) & 255) << 40) ^ ((((long) byteBufferWrap.get(4)) & 255) << 32)) ^ ((((long) byteBufferWrap.get(3)) & 255) << 24)) ^ ((((long) byteBufferWrap.get(2)) & 255) << 16)) ^ ((((long) byteBufferWrap.get(1)) & 255) << 8);
                    b2 = byteBufferWrap.get(0);
                    j = (((long) b2) & 255) ^ j2;
                    j3 = 0;
                    jRotateLeft ^= Long.rotateLeft(j * (-8663945395140668459L), 31) * 5545529020109919103L;
                    c2 = '!';
                    jRotateLeft2 ^= Long.rotateLeft(j3 * 5545529020109919103L, 33) * (-8663945395140668459L);
                    break;
                case 7:
                    j2 = ((((((((long) byteBufferWrap.get(6)) & 255) << 48) ^ ((((long) byteBufferWrap.get(5)) & 255) << 40)) ^ ((((long) byteBufferWrap.get(4)) & 255) << 32)) ^ ((((long) byteBufferWrap.get(3)) & 255) << 24)) ^ ((((long) byteBufferWrap.get(2)) & 255) << 16)) ^ ((((long) byteBufferWrap.get(1)) & 255) << 8);
                    b2 = byteBufferWrap.get(0);
                    j = (((long) b2) & 255) ^ j2;
                    j3 = 0;
                    jRotateLeft ^= Long.rotateLeft(j * (-8663945395140668459L), 31) * 5545529020109919103L;
                    c2 = '!';
                    jRotateLeft2 ^= Long.rotateLeft(j3 * 5545529020109919103L, 33) * (-8663945395140668459L);
                    break;
                case 8:
                    jRotateLeft = jRotateLeft;
                    j = byteBufferWrap.getLong();
                    j3 = 0;
                    jRotateLeft ^= Long.rotateLeft(j * (-8663945395140668459L), 31) * 5545529020109919103L;
                    c2 = '!';
                    jRotateLeft2 ^= Long.rotateLeft(j3 * 5545529020109919103L, 33) * (-8663945395140668459L);
                    break;
                case 9:
                    jRotateLeft = jRotateLeft;
                    j3 = ((long) byteBufferWrap.get(8)) & 255;
                    j = byteBufferWrap.getLong();
                    jRotateLeft ^= Long.rotateLeft(j * (-8663945395140668459L), 31) * 5545529020109919103L;
                    c2 = '!';
                    jRotateLeft2 ^= Long.rotateLeft(j3 * 5545529020109919103L, 33) * (-8663945395140668459L);
                    break;
                case 10:
                    jRotateLeft = jRotateLeft;
                    j3 = ((((long) byteBufferWrap.get(9)) & 255) << 8) ^ (((long) byteBufferWrap.get(8)) & 255);
                    j = byteBufferWrap.getLong();
                    jRotateLeft ^= Long.rotateLeft(j * (-8663945395140668459L), 31) * 5545529020109919103L;
                    c2 = '!';
                    jRotateLeft2 ^= Long.rotateLeft(j3 * 5545529020109919103L, 33) * (-8663945395140668459L);
                    break;
                case 11:
                    jRotateLeft = jRotateLeft;
                    j3 = (((((long) byteBufferWrap.get(10)) & 255) << 16) ^ ((((long) byteBufferWrap.get(9)) & 255) << 8)) ^ (((long) byteBufferWrap.get(8)) & 255);
                    j = byteBufferWrap.getLong();
                    jRotateLeft ^= Long.rotateLeft(j * (-8663945395140668459L), 31) * 5545529020109919103L;
                    c2 = '!';
                    jRotateLeft2 ^= Long.rotateLeft(j3 * 5545529020109919103L, 33) * (-8663945395140668459L);
                    break;
                case 12:
                    jRotateLeft = jRotateLeft;
                    j3 = ((((((long) byteBufferWrap.get(11)) & 255) << 24) ^ ((((long) byteBufferWrap.get(10)) & 255) << 16)) ^ ((((long) byteBufferWrap.get(9)) & 255) << 8)) ^ (((long) byteBufferWrap.get(8)) & 255);
                    j = byteBufferWrap.getLong();
                    jRotateLeft ^= Long.rotateLeft(j * (-8663945395140668459L), 31) * 5545529020109919103L;
                    c2 = '!';
                    jRotateLeft2 ^= Long.rotateLeft(j3 * 5545529020109919103L, 33) * (-8663945395140668459L);
                    break;
                case 13:
                    jRotateLeft = jRotateLeft;
                    j3 = (((((((long) byteBufferWrap.get(12)) & 255) << 32) ^ ((((long) byteBufferWrap.get(11)) & 255) << 24)) ^ ((((long) byteBufferWrap.get(10)) & 255) << 16)) ^ ((((long) byteBufferWrap.get(9)) & 255) << 8)) ^ (((long) byteBufferWrap.get(8)) & 255);
                    j = byteBufferWrap.getLong();
                    jRotateLeft ^= Long.rotateLeft(j * (-8663945395140668459L), 31) * 5545529020109919103L;
                    c2 = '!';
                    jRotateLeft2 ^= Long.rotateLeft(j3 * 5545529020109919103L, 33) * (-8663945395140668459L);
                    break;
                case 14:
                    jRotateLeft = jRotateLeft;
                    j3 = ((((((((long) byteBufferWrap.get(13)) & 255) << 40) ^ ((((long) byteBufferWrap.get(12)) & 255) << 32)) ^ ((((long) byteBufferWrap.get(11)) & 255) << 24)) ^ ((((long) byteBufferWrap.get(10)) & 255) << 16)) ^ ((((long) byteBufferWrap.get(9)) & 255) << 8)) ^ (((long) byteBufferWrap.get(8)) & 255);
                    j = byteBufferWrap.getLong();
                    jRotateLeft ^= Long.rotateLeft(j * (-8663945395140668459L), 31) * 5545529020109919103L;
                    c2 = '!';
                    jRotateLeft2 ^= Long.rotateLeft(j3 * 5545529020109919103L, 33) * (-8663945395140668459L);
                    break;
                case 15:
                    jRotateLeft = jRotateLeft;
                    j3 = (((((((((long) byteBufferWrap.get(13)) & 255) << 40) ^ ((((long) byteBufferWrap.get(14)) & 255) << 48)) ^ ((((long) byteBufferWrap.get(12)) & 255) << 32)) ^ ((((long) byteBufferWrap.get(11)) & 255) << 24)) ^ ((((long) byteBufferWrap.get(10)) & 255) << 16)) ^ ((((long) byteBufferWrap.get(9)) & 255) << 8)) ^ (((long) byteBufferWrap.get(8)) & 255);
                    j = byteBufferWrap.getLong();
                    jRotateLeft ^= Long.rotateLeft(j * (-8663945395140668459L), 31) * 5545529020109919103L;
                    c2 = '!';
                    jRotateLeft2 ^= Long.rotateLeft(j3 * 5545529020109919103L, 33) * (-8663945395140668459L);
                    break;
                default:
                    zg0.o("Code should not reach here!");
                    return null;
            }
        } else {
            c2 = '!';
        }
        long j6 = length;
        long j7 = jRotateLeft ^ j6;
        long j8 = j6 ^ jRotateLeft2;
        long j9 = j7 + j8;
        long j10 = j8 + j9;
        long j11 = (j9 ^ (j9 >>> c2)) * (-49064778989728563L);
        long j12 = (j11 ^ (j11 >>> c2)) * (-4265267296055464877L);
        long j13 = j12 ^ (j12 >>> c2);
        long j14 = (j10 ^ (j10 >>> c2)) * (-49064778989728563L);
        long j15 = (j14 ^ (j14 >>> c2)) * (-4265267296055464877L);
        long j16 = j15 ^ (j15 >>> c2);
        long j17 = j13 + j16;
        long[] jArr = {j17, j16 + j17};
        StringBuilder sb = new StringBuilder();
        for (int i2 = 0; i2 < 2; i2++) {
            sb.append(Long.toHexString(jArr[i2]));
        }
        return sb.toString();
    }

    @Override // defpackage.ycc
    public Object zza() {
        switch (this.a) {
            case 19:
                return Integer.valueOf((int) zznu.zzat());
            case 20:
                return Long.valueOf(zznu.zze());
            case 21:
                return Integer.valueOf((int) zznu.zzn());
            default:
                return Boolean.valueOf(zznu.zzbn());
        }
    }

    public void E() {
    }

    public void F() {
    }

    public void G() {
    }

    @Override // defpackage.pr5
    public void m(yr5 yr5Var) {
    }

    @Override // com.google.android.gms.ads.OnUserEarnedRewardListener
    public void onUserEarnedReward(RewardItem rewardItem) {
    }

    @Override // defpackage.mi2
    public void o(String str, String str2, long j, JSONObject jSONObject, Object obj, li2 li2Var) {
    }
}
