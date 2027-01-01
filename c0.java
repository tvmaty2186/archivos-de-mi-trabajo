package defpackage;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Bundle;
import android.util.AtomicFile;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.w;
import androidx.lifecycle.Lifecycle$State;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.q;
import androidx.recyclerview.widget.v;
import com.airbnb.lottie.LottieAnimationView;
import com.cms.ad.sdk.splashfullscreen.CmsSplashFullScreenAdActivity;
import com.crazymaple.apm.ApmEnvironment;
import com.crazymaple.common.base.AppConfig;
import com.crazymaple.reelshort.comic.read.adapter.ComicListAdapter$PayloadType;
import com.crazymaple.reelshort.comic.read.fragment.ComicControlPanelFragment;
import com.crazymaple.reelshort.common.bean.BookChapterEntity;
import com.google.gson.Gson;
import com.jeremyliao.liveeventbus.LiveEventBus;
import com.mbridge.msdk.playercommon.exoplayer2.DefaultRenderersFactory;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.VictorApplication;
import com.newleaf.app.android.victor.ad.f;
import com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder2;
import com.newleaf.app.android.victor.bean.BillFilterOptionInfo;
import com.newleaf.app.android.victor.bean.IAPGiftSkuDetail;
import com.newleaf.app.android.victor.bean.SkuDetail;
import com.newleaf.app.android.victor.bean.UpdateUidPopupInfo;
import com.newleaf.app.android.victor.bean.UserInfoDetail;
import com.newleaf.app.android.victor.config.EventBusConfigKt;
import com.newleaf.app.android.victor.dialog.ChooseUidDialog;
import com.newleaf.app.android.victor.hall.bean.BookMarkInfo;
import com.newleaf.app.android.victor.hall.bean.HallBookBean;
import com.newleaf.app.android.victor.hall.category.CategoryFilterFragment;
import com.newleaf.app.android.victor.hall.category.CategoryFilterView;
import com.newleaf.app.android.victor.hall.category.CategoryFilterViewV2;
import com.newleaf.app.android.victor.manager.e;
import com.newleaf.app.android.victor.net.exception.ErrException;
import com.newleaf.app.android.victor.player.ad.CommonVideoCardData;
import com.newleaf.app.android.victor.player.ad.view.CommonVideoCardView;
import com.newleaf.app.android.victor.player.bean.InsertAdStrategy;
import com.newleaf.app.android.victor.player.bean.InsertAdStrategyList;
import com.newleaf.app.android.victor.player.view.CatalogView;
import com.newleaf.app.android.victor.profile.about.AboutUsActivity;
import com.newleaf.app.android.victor.profile.about.AboutUsOption;
import com.newleaf.app.android.victor.profile.activateVip.AisActivateVipActivity;
import com.newleaf.app.android.victor.profile.wallet.bill.BillRecordActivity;
import com.newleaf.app.android.victor.profile.wallet.bill.dialog.BillRecordFilterDialog;
import com.newleaf.app.android.victor.report.kissreport.c;
import com.newleaf.app.android.victor.rewards.bindemail.BindEmailV2Activity;
import com.newleaf.app.android.victor.view.RecyclerViewAtBottomSheetBehavior;
import com.newleaf.app.android.victor.vip.v2.a;
import com.unity3d.ads.core.domain.CommonInitAwaitingGetHeaderBiddingToken;
import com.unity3d.ads.core.domain.attribution.AndroidAttribution;
import io.adjoe.sdk.internal.AdjoeActivity;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.lang.ref.WeakReference;
import java.nio.charset.Charset;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Objects;
import java.util.UUID;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.Result;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class c0 implements Function0 {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ c0(int i2, Object obj, Object obj2) {
        this.a = i2;
        this.b = obj;
        this.c = obj2;
    }

    /* JADX WARN: Code duplicated, block: B:143:0x04e7  */
    /* JADX WARN: Code duplicated, block: B:144:0x04e8  */
    /* JADX WARN: Code duplicated, block: B:156:0x0509 A[Catch: all -> 0x04f6, TryCatch #6 {, blocks: (B:127:0x04a8, B:141:0x04e1, B:145:0x04e9, B:147:0x04ed, B:154:0x04f8, B:156:0x0509, B:158:0x050f, B:161:0x0516, B:162:0x051d, B:163:0x051e, B:168:0x0539, B:169:0x053c, B:170:0x053d, B:171:0x0544, B:140:0x04d6, B:164:0x0530, B:128:0x04ad, B:130:0x04c4, B:138:0x04d2, B:139:0x04d5), top: B:296:0x04a8, inners: #8, #10 }] */
    /* JADX WARN: Code duplicated, block: B:170:0x053d A[Catch: all -> 0x04f6, TryCatch #6 {, blocks: (B:127:0x04a8, B:141:0x04e1, B:145:0x04e9, B:147:0x04ed, B:154:0x04f8, B:156:0x0509, B:158:0x050f, B:161:0x0516, B:162:0x051d, B:163:0x051e, B:168:0x0539, B:169:0x053c, B:170:0x053d, B:171:0x0544, B:140:0x04d6, B:164:0x0530, B:128:0x04ad, B:130:0x04c4, B:138:0x04d2, B:139:0x04d5), top: B:296:0x04a8, inners: #8, #10 }] */
    /* JADX WARN: Code duplicated, block: B:186:0x059e A[Catch: all -> 0x059b, TRY_LEAVE, TryCatch #9 {all -> 0x059b, blocks: (B:179:0x0564, B:181:0x0578, B:209:0x0606, B:186:0x059e, B:208:0x0603, B:213:0x060e, B:214:0x0611, B:187:0x05a2, B:192:0x05b6, B:196:0x05c5, B:198:0x05e4, B:200:0x05e8, B:202:0x05ee, B:204:0x05f2, B:206:0x05f8, B:211:0x060c), top: B:301:0x0564, outer: #5, inners: #3, #11 }] */
    /* JADX WARN: Code duplicated, block: B:189:0x05b2  */
    /* JADX WARN: Code duplicated, block: B:190:0x05b3  */
    /* JADX WARN: Code duplicated, block: B:192:0x05b6 A[Catch: all -> 0x05c2, TryCatch #3 {all -> 0x05c2, blocks: (B:187:0x05a2, B:192:0x05b6, B:196:0x05c5, B:198:0x05e4, B:200:0x05e8, B:202:0x05ee, B:204:0x05f2, B:206:0x05f8), top: B:292:0x05a2, outer: #9 }] */
    /* JADX WARN: Code duplicated, block: B:196:0x05c5 A[Catch: all -> 0x05c2, TryCatch #3 {all -> 0x05c2, blocks: (B:187:0x05a2, B:192:0x05b6, B:196:0x05c5, B:198:0x05e4, B:200:0x05e8, B:202:0x05ee, B:204:0x05f2, B:206:0x05f8), top: B:292:0x05a2, outer: #9 }] */
    /* JADX WARN: Code duplicated, block: B:201:0x05ed  */
    /* JADX WARN: Code duplicated, block: B:41:0x0195  */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() throws NoSuchAlgorithmException, IOException {
        String url;
        Object objM806constructorimpl;
        FileInputStream fileInputStreamOpenRead;
        hi hiVar;
        List<InsertAdStrategy> list;
        List<InsertAdStrategy> list2;
        InsertAdStrategyList insertAdStrategyList;
        Object objM806constructorimpl2;
        String string;
        File parentFile;
        AtomicFile atomicFile;
        FileOutputStream fileOutputStreamStartWrite;
        JSONObject jSONObject;
        Drawable drawable;
        Object obj = null;
        Object obj2 = null;
        boolean z = true;
        switch (this.a) {
            case 0:
                AboutUsActivity aboutUsActivity = (AboutUsActivity) this.b;
                AboutUsOption aboutUsOption = (AboutUsOption) this.c;
                int i2 = AboutUsActivity.I;
                if (aboutUsOption.getTask_type() != 1) {
                    int url_type = aboutUsOption.getUrl_type();
                    if (url_type == 1) {
                        aboutUsActivity.K(aboutUsOption.getUrl());
                    } else if (url_type == 2 && (url = aboutUsOption.getUrl()) != null && url.length() != 0) {
                        try {
                            aboutUsActivity.startActivity(new Intent("android.intent.action.VIEW", Uri.parse(url)));
                        } catch (Exception e) {
                            e.printStackTrace();
                        }
                    }
                    break;
                } else {
                    int url_type2 = aboutUsOption.getUrl_type();
                    if (url_type2 == 1) {
                        aboutUsActivity.K(aboutUsOption.getUrl());
                    } else if (url_type2 == 2) {
                        try {
                            String url2 = aboutUsOption.getUrl();
                            if (url2 != null) {
                                Intent intent = new Intent("android.intent.action.VIEW");
                                intent.setDataAndType(Uri.parse(url2), "text/html");
                                aboutUsActivity.startActivity(intent);
                                Unit unit = Unit.a;
                            }
                        } catch (Exception e2) {
                            e2.printStackTrace();
                            Unit unit2 = Unit.a;
                        }
                    }
                    break;
                }
                int task_id = aboutUsOption.getTask_id();
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                linkedHashMap.put("clicked", Integer.valueOf(task_id));
                lt8.a.I("m_custom_event", "about_page_click", linkedHashMap);
                return Unit.a;
            case 1:
                FragmentActivity fragmentActivity = (FragmentActivity) this.b;
                enb enbVar = (enb) this.c;
                LinkedHashSet linkedHashSet = f.a;
                f.m(fragmentActivity, enbVar);
                return Unit.a;
            case 2:
                qc qcVar = (qc) this.b;
                ErrException errException = (ErrException) this.c;
                LinkedHashSet linkedHashSet2 = f.a;
                f.b(qcVar);
                xw5 xw5Var = qcVar.e;
                if (xw5Var != null) {
                    xw5Var.dismiss();
                }
                qcVar.e = null;
                if (Intrinsics.b(errException.getCode(), "-2")) {
                    if (ji1.w(AppConfig.INSTANCE.getApplication())) {
                        rea.j(ji1.o(R.string.common_load_fail_data_error));
                    } else {
                        rea.j(ji1.o(R.string.common_load_fail_network_error));
                    }
                }
                return Unit.a;
            case 3:
                pc pcVar = (pc) this.b;
                String str = (String) this.c;
                LinkedHashSet linkedHashSet3 = f.a;
                if (Intrinsics.b(f.b, pcVar.b)) {
                    f.b = "";
                }
                yz0.q("warmUpPlaytimeOptions error, ", pcVar.c, ", error=", str, "AdJoeOfferWallManager");
                f.l("init_fail");
                return Unit.a;
            case 4:
                AdjoeActivity.b((WeakReference) this.b, (Context) this.c);
                return null;
            case 5:
                nh nhVar = (nh) this.b;
                QuickMultiTypeViewHolder2.Holder holder = (QuickMultiTypeViewHolder2.Holder) this.c;
                a.l(nhVar.a, "carrier_activate_click", null, null, null, null, null, 62);
                int i3 = AisActivateVipActivity.E;
                Context context = ((uf5) holder.getDataBinding()).q.getContext();
                context.getClass();
                Activity activity = (Activity) context;
                Intent intent2 = new Intent(activity, (Class<?>) AisActivateVipActivity.class);
                intent2.putExtra("_pre_page_name", "my_vip");
                activity.startActivity(intent2);
                return Unit.a;
            case 6:
                aj1 aj1Var = (aj1) this.b;
                String str2 = (String) this.c;
                synchronized (e.a) {
                    try {
                        long j = e.b;
                        com.newleaf.app.android.victor.player.ad.a aVar = com.newleaf.app.android.victor.player.ad.a.a;
                        try {
                            px8 px8Var = Result.Companion;
                            com.newleaf.app.android.victor.player.ad.a.b();
                            File fileA = com.newleaf.app.android.victor.player.ad.a.a(str2);
                            AtomicFile atomicFile2 = new AtomicFile(fileA);
                            if (fileA.exists()) {
                                fileInputStreamOpenRead = atomicFile2.openRead();
                                if (System.currentTimeMillis() - fileA.lastModified() >= 86400000) {
                                    z = false;
                                }
                                if (z) {
                                    atomicFile2.delete();
                                    fileA.getName().getClass();
                                } else {
                                    Gson gson = qc4.a;
                                    fileInputStreamOpenRead.getClass();
                                    hiVar = (hi) gson.fromJson(ki1.G(new BufferedReader(new InputStreamReader(fileInputStreamOpenRead, Charsets.UTF_8), 8192)), hi.class);
                                    if (hiVar != null) {
                                        list = null;
                                    } else {
                                        list = null;
                                    }
                                    list2 = list;
                                    if (list2 != null) {
                                    }
                                    atomicFile2.delete();
                                    fileA.getName().getClass();
                                }
                                hiVar = null;
                                l8c.b(fileInputStreamOpenRead, null);
                                objM806constructorimpl = Result.m806constructorimpl(hiVar);
                            } else {
                                if (new File(fileA.getPath() + ".bak").exists()) {
                                    fileInputStreamOpenRead = atomicFile2.openRead();
                                    try {
                                        if (System.currentTimeMillis() - fileA.lastModified() >= 86400000) {
                                            z = false;
                                        }
                                        if (z) {
                                            atomicFile2.delete();
                                            fileA.getName().getClass();
                                        } else {
                                            Gson gson2 = qc4.a;
                                            fileInputStreamOpenRead.getClass();
                                            hiVar = (hi) gson2.fromJson(ki1.G(new BufferedReader(new InputStreamReader(fileInputStreamOpenRead, Charsets.UTF_8), 8192)), hi.class);
                                            if (hiVar != null || (insertAdStrategyList = hiVar.a) == null) {
                                                list = null;
                                            } else {
                                                list = insertAdStrategyList.getList();
                                            }
                                            list2 = list;
                                            if (list2 != null || list2.isEmpty()) {
                                                atomicFile2.delete();
                                                fileA.getName().getClass();
                                            }
                                            l8c.b(fileInputStreamOpenRead, null);
                                        }
                                        hiVar = null;
                                        l8c.b(fileInputStreamOpenRead, null);
                                    } catch (Throwable th) {
                                        try {
                                            throw th;
                                        } catch (Throwable th2) {
                                            l8c.b(fileInputStreamOpenRead, th);
                                            throw th2;
                                        }
                                    }
                                } else {
                                    hiVar = null;
                                }
                                objM806constructorimpl = Result.m806constructorimpl(hiVar);
                            }
                        } catch (Throwable th3) {
                            px8 px8Var2 = Result.Companion;
                            objM806constructorimpl = Result.m806constructorimpl(new Result.Failure(th3));
                        }
                        Object obj3 = objM806constructorimpl;
                        if (Result.m809exceptionOrNullimpl(obj3) != null) {
                            com.newleaf.app.android.victor.player.ad.a aVar2 = com.newleaf.app.android.victor.player.ad.a.a;
                            try {
                                new AtomicFile(com.newleaf.app.android.victor.player.ad.a.a(str2)).delete();
                                Result.m806constructorimpl(Unit.a);
                            } catch (Throwable th4) {
                                px8 px8Var3 = Result.Companion;
                                Result.m806constructorimpl(new Result.Failure(th4));
                            }
                        }
                        if (!Result.m812isFailureimpl(obj3)) {
                            obj = obj3;
                        }
                        aj1Var.e0(new gi((hi) obj, j));
                    } catch (Throwable th5) {
                        throw th5;
                    }
                    break;
                }
                return Unit.a;
            case 7:
                return ((AndroidAttribution) this.b).getMeasurementManager((Context) this.c);
            case 8:
                vp vpVar = (vp) this.b;
                String str3 = (String) this.c;
                fi4 fi4Var = vp.g;
                File noBackupFilesDir = vpVar.b.getNoBackupFilesDir();
                str3.getClass();
                Lazy lazy = rs.a;
                MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
                Charset charset = Charsets.UTF_8;
                byte[] bytes = str3.getBytes(charset);
                bytes.getClass();
                byte[] bArrDigest = messageDigest.digest(bytes);
                bArrDigest.getClass();
                File file = new File(noBackupFilesDir, "apm-install/".concat(rs.b(bArrDigest)));
                synchronized (fi4Var) {
                    AtomicFile atomicFile3 = new AtomicFile(file);
                    try {
                        px8 px8Var4 = Result.Companion;
                        FileInputStream fileInputStreamOpenRead2 = atomicFile3.openRead();
                        fileInputStreamOpenRead2.getClass();
                        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(fileInputStreamOpenRead2, charset), 8192);
                        try {
                            String strG = ki1.G(bufferedReader);
                            bufferedReader.close();
                            objM806constructorimpl2 = Result.m806constructorimpl(strG);
                        } catch (Throwable th6) {
                            try {
                                throw th6;
                            } catch (Throwable th7) {
                                l8c.b(bufferedReader, th6);
                                throw th7;
                            }
                        }
                    } catch (Throwable th8) {
                        px8 px8Var5 = Result.Companion;
                        objM806constructorimpl2 = Result.m806constructorimpl(new Result.Failure(th8));
                        if (Result.m812isFailureimpl(objM806constructorimpl2)) {
                            obj2 = objM806constructorimpl2;
                        }
                        string = (String) obj2;
                        if (string != null) {
                        }
                        string = UUID.randomUUID().toString();
                        string.getClass();
                        parentFile = file.getParentFile();
                        if (parentFile != null) {
                            throw new IllegalArgumentException("Required value was null.");
                        }
                        if (!parentFile.mkdirs()) {
                            throw new IllegalStateException("Cannot create APM installation directory");
                        }
                        byte[] bytes2 = string.getBytes(Charsets.UTF_8);
                        bytes2.getClass();
                        atomicFile = new AtomicFile(file);
                        fileOutputStreamStartWrite = atomicFile.startWrite();
                        try {
                            fileOutputStreamStartWrite.write(bytes2);
                            atomicFile.finishWrite(fileOutputStreamStartWrite);
                            return string;
                        } catch (Throwable th9) {
                            atomicFile.failWrite(fileOutputStreamStartWrite);
                            throw th9;
                        }
                    }
                    if (Result.m812isFailureimpl(objM806constructorimpl2)) {
                        obj2 = objM806constructorimpl2;
                    }
                    string = (String) obj2;
                    if (string != null || StringsKt.V(string)) {
                        string = UUID.randomUUID().toString();
                        string.getClass();
                        parentFile = file.getParentFile();
                        if (parentFile != null) {
                            throw new IllegalArgumentException("Required value was null.");
                        }
                        if (!parentFile.mkdirs() && !parentFile.isDirectory()) {
                            throw new IllegalStateException("Cannot create APM installation directory");
                        }
                        byte[] bytes3 = string.getBytes(Charsets.UTF_8);
                        bytes3.getClass();
                        atomicFile = new AtomicFile(file);
                        fileOutputStreamStartWrite = atomicFile.startWrite();
                        fileOutputStreamStartWrite.write(bytes3);
                        atomicFile.finishWrite(fileOutputStreamStartWrite);
                    }
                }
                return string;
            case 9:
                iq iqVar = (iq) this.b;
                cn5 cn5Var = (cn5) this.c;
                if (iqVar.e) {
                    com.crazymaple.apm.runtime.incident.a aVar3 = (com.crazymaple.apm.runtime.incident.a) cn5Var.r.getValue();
                    File file2 = aVar3.c;
                    if (file2.exists() || new File(v10.e(file2, new StringBuilder(), ".bak")).exists()) {
                        byte[] fully = new AtomicFile(file2).readFully();
                        fully.getClass();
                        try {
                            jSONObject = new JSONObject(new String(fully, Charsets.UTF_8));
                        } catch (JSONException unused) {
                            jSONObject = new JSONObject();
                        }
                        aVar3.m = jSONObject;
                    } else {
                        aVar3.m = new JSONObject();
                    }
                    break;
                }
                return Unit.a;
            case 10:
                Ref$ObjectRef ref$ObjectRef = (Ref$ObjectRef) this.b;
                cs5 cs5Var = (cs5) this.c;
                T t = ref$ObjectRef.element;
                if (t != 0) {
                    return Boolean.valueOf(((nt9) t).f && cs5Var.g.a);
                }
                Intrinsics.h("stability");
                throw null;
            case 11:
                return fr.a((fr) ((uq) this.b).e.invoke(), null, null, null, null, null, null, null, null, ((os) ((com.crazymaple.apm.runtime.internal.a) this.c).e.getValue()).q.g.c, null, null, null, 0L, null, 258047);
            case 12:
                BillRecordActivity billRecordActivity = (BillRecordActivity) this.b;
                o6 o6Var = (o6) this.c;
                int i4 = BillRecordActivity.H;
                LottieAnimationView lottieAnimationView = o6Var.q;
                if (lottieAnimationView != null) {
                    lottieAnimationView.setSpeed(1.0f);
                    lottieAnimationView.i();
                }
                BillRecordFilterDialog billRecordFilterDialog = new BillRecordFilterDialog();
                billRecordFilterDialog.j = new qd0(billRecordActivity, o6Var);
                billRecordFilterDialog.show(billRecordActivity.getSupportFragmentManager(), "BillRecordFilterDialog");
                return Unit.a;
            case 13:
                yk0 yk0Var = (yk0) this.b;
                BillFilterOptionInfo billFilterOptionInfo = (BillFilterOptionInfo) this.c;
                for (Object obj4 : yk0Var.getAdapter().getItems()) {
                    if (obj4 instanceof BillFilterOptionInfo) {
                        ((BillFilterOptionInfo) obj4).setClicked(obj4.equals(billFilterOptionInfo));
                    }
                }
                yk0Var.getAdapter().notifyItemRangeChanged(0, yk0Var.getAdapter().getItemCount(), Boolean.TRUE);
                return Unit.a;
            case 14:
                xl0 xl0Var = (xl0) this.b;
                Function2 function2 = (Function2) this.c;
                xl0Var.c();
                function2.invoke(3, Boolean.FALSE);
                return Unit.a;
            case 15:
                BindEmailV2Activity bindEmailV2Activity = (BindEmailV2Activity) this.b;
                t6 t6Var = (t6) this.c;
                int i5 = BindEmailV2Activity.G;
                ((lm0) bindEmailV2Activity.D()).j((12 & 4) != 0 ? -1 : 1, "bind_page_back", StringsKt.x0(t6Var.r.getEditableText().toString()).toString(), "");
                bindEmailV2Activity.finish();
                return Unit.a;
            case 16:
                ((pp0) this.b).invoke((IAPGiftSkuDetail) this.c);
                return Unit.a;
            case 17:
                ((pp0) this.b).invoke((SkuDetail) this.c);
                return Unit.a;
            case 18:
                CatalogView catalogView = (CatalogView) this.b;
                CatalogView.GroupName groupName = (CatalogView.GroupName) this.c;
                catalogView.getMBinding().q.removeOnScrollListener(catalogView.getOnScrollListener());
                catalogView.c = groupName.getBegin();
                v layoutManager = catalogView.getMBinding().q.getLayoutManager();
                LinearLayoutManager linearLayoutManager = layoutManager instanceof LinearLayoutManager ? (LinearLayoutManager) layoutManager : null;
                if (linearLayoutManager != null) {
                    int begin = groupName.getBegin() - 1;
                    if (begin < 0) {
                        begin = 0;
                    }
                    linearLayoutManager.scrollToPositionWithOffset(begin, 0);
                }
                RecyclerViewAtBottomSheetBehavior recyclerViewAtBottomSheetBehavior = catalogView.getMBinding().q;
                recyclerViewAtBottomSheetBehavior.getClass();
                gf7.a(recyclerViewAtBottomSheetBehavior, new i11(recyclerViewAtBottomSheetBehavior, catalogView, 0));
                q adapter = catalogView.getMBinding().r.getAdapter();
                if (adapter != null) {
                    adapter.notifyDataSetChanged();
                }
                return Unit.a;
            case 19:
                p11 p11Var = (p11) this.b;
                ff4 ff4Var = (ff4) this.c;
                HallBookBean hallBookBean = ff4Var.b;
                String strL = ji1.l("-1", "-1", "-1", ff4Var.d + 1, "-1", false, ff4Var.c, ff4Var.a + 1);
                c cVar = lt8.a;
                String book_id = hallBookBean.getBook_id();
                int i6 = ff4Var.c;
                String t_book_id = hallBookBean.getT_book_id();
                boolean z2 = hallBookBean.getBook_type() == 2;
                BookMarkInfo book_mark = hallBookBean.getBook_mark();
                c.j(cVar, "categories", book_id, null, "main_scene", i6, 0, t_book_id, null, strL, z2, book_mark != null ? Integer.valueOf(book_mark.getType()) : null, hallBookBean.getReport(), null, null, ff4Var.l, -1, "", 12420);
                Activity activityD = goa.d((CategoryFilterFragment) p11Var.b);
                if (activityD != null) {
                    com.newleaf.app.android.victor.common.a.f(activityD, hallBookBean.getBook_id(), hallBookBean.getBook_type(), "", null, "categories", false, ff4Var.c, strL, hallBookBean.getStart_play(), null, null, hallBookBean.getReport(), false, ff4Var.l, -1, "", null, null, null, null, false, true, 266582104);
                }
                return Unit.a;
            case 20:
                a21 a21Var = (a21) this.b;
                CategoryFilterView categoryFilterView = (CategoryFilterView) this.c;
                boolean z3 = !a21Var.a;
                a21Var.a = z3;
                CategoryFilterView.b(categoryFilterView, z3);
                return Unit.a;
            case 21:
                g21 g21Var = (g21) this.b;
                CategoryFilterViewV2 categoryFilterViewV2 = (CategoryFilterViewV2) this.c;
                g21Var.a = !g21Var.a;
                CategoryFilterViewV2.b(categoryFilterViewV2, g21Var);
                return Unit.a;
            case 22:
                ChooseUidDialog chooseUidDialog = (ChooseUidDialog) this.b;
                UpdateUidPopupInfo updateUidPopupInfo = (UpdateUidPopupInfo) this.c;
                UserInfoDetail userInfoDetail = chooseUidDialog.f1951i;
                z = userInfoDetail != null && userInfoDetail.getUid() == xxa.a.z();
                boolean z4 = !z;
                if (z) {
                    lt8.a.n0(updateUidPopupInfo.getPreLoginAccount().getUid(), "return_click");
                } else {
                    lt8.a.n0(updateUidPopupInfo.getPreLoginAccount().getUid(), "continue_click");
                }
                Bundle bundle = new Bundle();
                bundle.putBoolean("result_switch_account", z4);
                Unit unit3 = Unit.a;
                w parentFragmentManager = chooseUidDialog.getParentFragmentManager();
                p04 p04Var = (p04) parentFragmentManager.m.get("choose_uid_dialog_request");
                if (p04Var == null) {
                    parentFragmentManager.l.put("choose_uid_dialog_request", bundle);
                } else if (p04Var.a.b().isAtLeast(Lifecycle$State.STARTED)) {
                    p04Var.a(bundle);
                } else {
                    parentFragmentManager.l.put("choose_uid_dialog_request", bundle);
                }
                if (w.J(2)) {
                    Objects.toString(bundle);
                }
                chooseUidDialog.dismissAllowingStateLoss();
                return Unit.a;
            case 23:
                ea1 ea1Var = (ea1) this.b;
                Context context2 = (Context) this.c;
                int i7 = ea1Var.a;
                return (i7 != 0 || (drawable = ea1Var.b) == null) ? m03.b(context2, i7) : drawable;
            case 24:
                VictorApplication victorApplication = (VictorApplication) this.b;
                gd7 gd7Var = (gd7) this.c;
                tq tqVar = new tq();
                tqVar.a = "";
                tqVar.b = "";
                tqVar.c = ApmEnvironment.PRODUCTION;
                tqVar.d = "";
                tqVar.e = "";
                tqVar.f = sq.a;
                tqVar.g = new q(27);
                tqVar.f4225h = new rq(0);
                tqVar.f4226i = DefaultRenderersFactory.DEFAULT_ALLOWED_VIDEO_JOINING_TIME_MS;
                String string2 = victorApplication.getString(R.string.cms_apm_app_id);
                string2.getClass();
                String string3 = StringsKt.x0(string2).toString();
                string3.getClass();
                tqVar.a = string3;
                String string4 = victorApplication.getString(R.string.cms_apm_channel_id);
                string4.getClass();
                String string5 = StringsKt.x0(string4).toString();
                string5.getClass();
                tqVar.b = string5;
                String string6 = victorApplication.getString(R.string.cms_apm_environment);
                string6.getClass();
                String string7 = StringsKt.x0(string6).toString();
                Locale locale = Locale.ROOT;
                locale.getClass();
                String upperCase = string7.toUpperCase(locale);
                upperCase.getClass();
                ApmEnvironment apmEnvironmentValueOf = ApmEnvironment.valueOf(upperCase);
                apmEnvironmentValueOf.getClass();
                tqVar.c = apmEnvironmentValueOf;
                gd7Var.invoke(tqVar);
                return tqVar;
            case 25:
                return CmsSplashFullScreenAdActivity.onCreate$lambda$4((CmsSplashFullScreenAdActivity) this.b, (String) this.c);
            case 26:
                BookChapterEntity bookChapterEntity = (BookChapterEntity) this.b;
                ComicControlPanelFragment comicControlPanelFragment = (ComicControlPanelFragment) this.c;
                bookChapterEntity.setAdult_content_remind(0);
                LiveEventBus.get(EventBusConfigKt.EVENT_BOOK_ADULT_CHANGE).post(new Pair(bookChapterEntity.getBook_id(), Integer.valueOf(bookChapterEntity.getAdult_content_remind())));
                comicControlPanelFragment.y().Y();
                com.crazymaple.reelshort.comic.read.activity.c.K(comicControlPanelFragment.y(), bookChapterEntity);
                return Unit.a;
            case 27:
                ed0 ed0Var = (ed0) this.b;
                wf1 wf1Var = (wf1) this.c;
                if (((ag1) ed0Var).f62h) {
                    zf1 zf1Var = wf1Var.d;
                    zf1Var.notifyItemRangeChanged(0, zf1Var.getItemCount(), ComicListAdapter$PayloadType.LOAD_IMAGE_NETWORK);
                }
                return Unit.a;
            case 28:
                return CommonInitAwaitingGetHeaderBiddingToken.tokenSuccess$lambda$0((CommonInitAwaitingGetHeaderBiddingToken) this.b, (String) this.c);
            default:
                return CommonVideoCardView.u((CommonVideoCardView) this.b, (CommonVideoCardData) this.c);
        }
    }
}
