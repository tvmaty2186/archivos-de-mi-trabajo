package com.newleaf.app.android.victor.report.kissreport;

import android.app.Activity;
import android.app.Application;
import android.content.pm.PackageInfo;
import android.content.pm.Signature;
import android.os.Build;
import com.crazymaple.common.base.AppConfig;
import com.crazymaple.eventtracking.TrackingParamKeys;
import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.util.SBUtil;
import defpackage.bu8;
import defpackage.g58;
import defpackage.gx;
import defpackage.j2b;
import defpackage.m55;
import defpackage.os6;
import defpackage.oz;
import defpackage.r32;
import defpackage.ws1;
import defpackage.z69;
import java.security.MessageDigest;
import java.util.LinkedHashMap;
import java.util.Locale;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V"}, k = 3, mv = {2, 3, 0})
@DebugMetadata(c = "com.newleaf.app.android.victor.report.kissreport.ReportManage$appLaunchDeal$1", f = "ReportManage.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
final class ReportManage$appLaunchDeal$1 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    final /* synthetic */ Activity $activity;
    final /* synthetic */ int $startupType;
    int label;
    final /* synthetic */ c this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ReportManage$appLaunchDeal$1(c cVar, Activity activity, int i2, Continuation<? super ReportManage$appLaunchDeal$1> continuation) {
        super(2, continuation);
        this.this$0 = cVar;
        this.$activity = activity;
        this.$startupType = i2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ReportManage$appLaunchDeal$1(this.this$0, this.$activity, this.$startupType, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((ReportManage$appLaunchDeal$1) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code duplicated, block: B:33:0x016e A[Catch: Exception -> 0x0156, TryCatch #1 {Exception -> 0x0156, blocks: (B:20:0x0133, B:22:0x0143, B:24:0x0147, B:26:0x0151, B:31:0x015c, B:33:0x016e, B:35:0x0189, B:36:0x018e, B:37:0x0199), top: B:46:0x0133 }] */
    /* JADX WARN: Code duplicated, block: B:35:0x0189 A[Catch: Exception -> 0x0156, TryCatch #1 {Exception -> 0x0156, blocks: (B:20:0x0133, B:22:0x0143, B:24:0x0147, B:26:0x0151, B:31:0x015c, B:33:0x016e, B:35:0x0189, B:36:0x018e, B:37:0x0199), top: B:46:0x0133 }] */
    /* JADX WARN: Code duplicated, block: B:50:0x018e A[SYNTHETIC] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object obj2;
        String strValueOf;
        String string;
        int i2;
        byte[] byteArray;
        byte[] bArrDigest;
        StringBuilder sb;
        int length;
        String upperCase;
        Signature[] signatureArr;
        m55.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            j2b.h("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        kotlin.b.b(obj);
        int[] iArrT = r32.t(os6.a.d());
        g58 g58Var = bu8.a;
        if (g58Var.a("app_first_install", false).booleanValue()) {
            obj2 = "tablet";
        } else {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            obj2 = "tablet";
            Activity activity = this.$activity;
            linkedHashMap.put(TrackingParamKeys.DEVICE_BRAND, Build.BRAND);
            linkedHashMap.put(TrackingParamKeys.DEVICE_MODEL, Build.MODEL);
            linkedHashMap.put("_device_screen_h", Boxing.boxInt(iArrT[1]));
            linkedHashMap.put("_device_screen_w", Boxing.boxInt(iArrT[0]));
            linkedHashMap.put("_device_ram", gx.d());
            linkedHashMap.put("_device_lang", Locale.getDefault().getLanguage());
            linkedHashMap.put("_device_category", z69.n(activity) ? obj2 : "phone");
            linkedHashMap.put(TrackingParamKeys.FRONT_BACK_TYPE, Boxing.boxInt(1));
            linkedHashMap.put("_cpu_hertz", Boxing.boxInt(r32.m() / 1000));
            linkedHashMap.put("_cpu_no", r32.o());
            linkedHashMap.put("_device_rom", Boxing.boxLong(((r32.x() / 1024) / 1024) / 1024));
            this.this$0.v0("m_app_install", "", linkedHashMap);
            g58Var.g("app_first_install", true);
        }
        try {
            strValueOf = SBUtil.getRequestLaunchTime(gx.b());
        } catch (Exception unused) {
            strValueOf = String.valueOf(System.currentTimeMillis());
        }
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        Activity activity2 = this.$activity;
        int i3 = this.$startupType;
        linkedHashMap2.put(TrackingParamKeys.DEVICE_BRAND, Build.BRAND);
        linkedHashMap2.put(TrackingParamKeys.DEVICE_MODEL, Build.MODEL);
        linkedHashMap2.put("_device_screen_h", Boxing.boxInt(iArrT[1]));
        linkedHashMap2.put("_device_screen_w", Boxing.boxInt(iArrT[0]));
        linkedHashMap2.put("_device_lang", Locale.getDefault().getLanguage());
        linkedHashMap2.put("_device_category", z69.n(activity2) ? obj2 : "phone");
        Lazy lazy = gx.a;
        Application application = AppConfig.INSTANCE.getApplication();
        application.getClass();
        try {
            PackageInfo packageInfo = application.getPackageManager().getPackageInfo(application.getPackageName(), 64);
            if (packageInfo != null && (signatureArr = packageInfo.signatures) != null) {
                i2 = 0;
                Signature signature = (Signature) oz.B(0, signatureArr);
                if (signature != null) {
                    byteArray = signature.toByteArray();
                }
                bArrDigest = MessageDigest.getInstance("SHA1").digest(byteArray);
                sb = new StringBuilder();
                length = bArrDigest.length;
                while (i2 < length) {
                    String hexString = Integer.toHexString(bArrDigest[i2] & 255);
                    hexString.getClass();
                    upperCase = hexString.toUpperCase(Locale.ROOT);
                    upperCase.getClass();
                    if (upperCase.length() == 1) {
                        sb.append(MBridgeConstans.ENDCARD_URL_TYPE_PL);
                    }
                    sb.append(upperCase);
                    sb.append(":");
                    i2++;
                }
                string = sb.toString();
                linkedHashMap2.put("gp_sign", string);
                linkedHashMap2.put("launch_time", strValueOf);
                linkedHashMap2.put(TrackingParamKeys.FRONT_BACK_TYPE, Boxing.boxInt(1));
                linkedHashMap2.put("_cpu_hertz", Boxing.boxInt(r32.m() / 1024));
                linkedHashMap2.put("_cpu_no", r32.o());
                linkedHashMap2.put("_device_rom", Boxing.boxLong(((r32.x() / 1024) / 1024) / 1024));
                linkedHashMap2.put("startup_type", Boxing.boxInt(i3));
                linkedHashMap2.put("abi_type", Build.SUPPORTED_ABIS);
                c cVar = this.this$0;
                cVar.getClass();
                cVar.I("m_app_start", "", linkedHashMap2);
                return Unit.a;
            }
            i2 = 0;
            byteArray = null;
            bArrDigest = MessageDigest.getInstance("SHA1").digest(byteArray);
            sb = new StringBuilder();
            length = bArrDigest.length;
            while (i2 < length) {
                String hexString2 = Integer.toHexString(bArrDigest[i2] & 255);
                hexString2.getClass();
                upperCase = hexString2.toUpperCase(Locale.ROOT);
                upperCase.getClass();
                if (upperCase.length() == 1) {
                    sb.append(MBridgeConstans.ENDCARD_URL_TYPE_PL);
                }
                sb.append(upperCase);
                sb.append(":");
                i2++;
            }
            string = sb.toString();
        } catch (Exception e) {
            e.printStackTrace();
            string = null;
        }
        linkedHashMap2.put("gp_sign", string);
        linkedHashMap2.put("launch_time", strValueOf);
        linkedHashMap2.put(TrackingParamKeys.FRONT_BACK_TYPE, Boxing.boxInt(1));
        linkedHashMap2.put("_cpu_hertz", Boxing.boxInt(r32.m() / 1024));
        linkedHashMap2.put("_cpu_no", r32.o());
        linkedHashMap2.put("_device_rom", Boxing.boxLong(((r32.x() / 1024) / 1024) / 1024));
        linkedHashMap2.put("startup_type", Boxing.boxInt(i3));
        linkedHashMap2.put("abi_type", Build.SUPPORTED_ABIS);
        c cVar2 = this.this$0;
        cVar2.getClass();
        cVar2.I("m_app_start", "", linkedHashMap2);
        return Unit.a;
    }
}
