package com.newleaf.app.android.victor.profile;

import com.alibaba.sdk.android.oss.OSSClient;
import com.alibaba.sdk.android.oss.model.PutObjectRequest;
import com.newleaf.app.android.victor.config.AppConstants;
import com.newleaf.app.android.victor.manager.g;
import com.newleaf.app.android.victor.upload.LocalMediaEx;
import com.newleaf.app.android.victor.upload.StsInfoBean;
import defpackage.dv9;
import defpackage.ee6;
import defpackage.i93;
import defpackage.j2b;
import defpackage.jl5;
import defpackage.m55;
import defpackage.mq5;
import defpackage.rv;
import defpackage.ws1;
import defpackage.xxa;
import defpackage.zy5;
import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.zip.ZipOutputStream;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V"}, k = 3, mv = {2, 3, 0})
@DebugMetadata(c = "com.newleaf.app.android.victor.profile.ProfileFragment$logReport$2", f = "ProfileFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
final class ProfileFragment$logReport$2 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    int label;
    final /* synthetic */ ProfileFragment this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ProfileFragment$logReport$2(ProfileFragment profileFragment, Continuation<? super ProfileFragment$logReport$2> continuation) {
        super(2, continuation);
        this.this$0 = profileFragment;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ProfileFragment$logReport$2(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((ProfileFragment$logReport$2) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code duplicated, block: B:93:0x0201  */
    /* JADX WARN: Code duplicated, block: B:96:0x0228  */
    /* JADX WARN: Code duplicated, block: B:98:0x0247  */
    /* JADX WARN: Code duplicated, block: B:99:0x0269  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        boolean z;
        String absolutePath;
        com.newleaf.app.android.victor.upload.b bVarX;
        LocalMediaEx localMediaEx;
        StsInfoBean stsInfoBean;
        i93 i93Var;
        File[] fileArr;
        int i2;
        m55.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            j2b.h("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        kotlin.b.b(obj);
        if (!g.a.equals("") && g.a.length() >= 4) {
            int i3 = 0;
            g.c = jl5.d(3, 0, g.a);
            File[] fileArrListFiles = new File(g.c).listFiles();
            if (fileArrListFiles != null) {
                for (File file : fileArrListFiles) {
                    if (file.isFile()) {
                        file.delete();
                    }
                }
            }
            String strA = g.a();
            g.b = g.c.concat(strA);
            String str = AppConstants.APPID;
            long jZ = xxa.a.z();
            StringBuilder sb = new StringBuilder("log/");
            sb.append(str);
            sb.append("/");
            sb.append(jZ);
            g.d = dv9.l(sb, "/", strA);
            String str2 = g.a;
            String str3 = g.b;
            ArrayList arrayList = new ArrayList();
            File file2 = new File(str3);
            try {
                File file3 = new File(str2);
                if (file3.exists() && file3.isDirectory()) {
                    File[] fileArrListFiles2 = file3.listFiles();
                    if (fileArrListFiles2 == null) {
                        try {
                            rv.C("ZipUtils", "files null error");
                        } catch (Exception e) {
                            e = e;
                            z = false;
                            e.printStackTrace();
                            rv.C("ZipUtils", "error");
                            if (z && file2.exists()) {
                                file2.delete();
                            }
                        }
                    } else {
                        long jCurrentTimeMillis = System.currentTimeMillis();
                        ArrayList arrayList2 = new ArrayList();
                        HashSet hashSet = new HashSet();
                        StringBuilder sb2 = new StringBuilder();
                        sb2.append("ReelShort_");
                        sb2.append(mq5.j0(jCurrentTimeMillis));
                        sb2.append(".xlog");
                        int i4 = 0;
                        long length = 0;
                        while (length <= 5242880 && i4 < fileArrListFiles2.length) {
                            int length2 = fileArrListFiles2.length;
                            int i5 = i3;
                            while (i5 < length2) {
                                File file4 = fileArrListFiles2[i5];
                                if (file4.isFile()) {
                                    fileArr = fileArrListFiles2;
                                    i2 = i5;
                                    if (file4.getName().equals(sb2.toString())) {
                                        length += file4.length();
                                        arrayList2.add(file4);
                                        hashSet.add(file4.getAbsolutePath());
                                    }
                                } else {
                                    fileArr = fileArrListFiles2;
                                    i2 = i5;
                                }
                                i5 = i2 + 1;
                                fileArrListFiles2 = fileArr;
                            }
                            i4++;
                            sb2.setLength(0);
                            sb2.append("ReelShort_");
                            long j = jCurrentTimeMillis;
                            sb2.append(mq5.j0(j - (86400000 * ((long) i4))));
                            sb2.append(".xlog");
                            fileArrListFiles2 = fileArrListFiles2;
                            jCurrentTimeMillis = j;
                            i3 = 0;
                        }
                        int size = arrayList.size();
                        int i6 = 0;
                        while (i6 < size) {
                            Object obj2 = arrayList.get(i6);
                            i6++;
                            File file5 = (File) obj2;
                            if (file5 != null && file5.isFile() && file5.length() > 0 && hashSet.add(file5.getAbsolutePath())) {
                                arrayList2.add(file5);
                            }
                        }
                        File parentFile = file2.getParentFile();
                        if (parentFile == null || !(parentFile.exists() || parentFile.mkdirs())) {
                            rv.C("ZipUtils", "zip parent directory error");
                        } else if (file2.createNewFile()) {
                            z = true;
                            try {
                                ZipOutputStream zipOutputStream = new ZipOutputStream(new BufferedOutputStream(new FileOutputStream(file2)));
                                try {
                                    int size2 = arrayList2.size();
                                    int i7 = 0;
                                    while (i7 < size2) {
                                        Object obj3 = arrayList2.get(i7);
                                        i7++;
                                        rv.v0(zipOutputStream, (File) obj3);
                                    }
                                    zipOutputStream.close();
                                    rv.C("ZipUtils", "zip file size=" + file2.length());
                                    absolutePath = file2.getAbsolutePath();
                                } catch (Throwable th) {
                                    try {
                                        zipOutputStream.close();
                                        throw th;
                                    } catch (Throwable th2) {
                                        th.addSuppressed(th2);
                                        throw th;
                                    }
                                }
                            } catch (Exception e2) {
                                e = e2;
                                e.printStackTrace();
                                rv.C("ZipUtils", "error");
                                if (z) {
                                    file2.delete();
                                }
                                absolutePath = null;
                                if (absolutePath != null) {
                                    this.this$0.x().d.setUploadKeyPath(g.d);
                                    this.this$0.x().d.setUploadFilePath(g.b);
                                    bVarX = this.this$0.x();
                                    localMediaEx = bVarX.d;
                                    stsInfoBean = bVarX.b;
                                    if (stsInfoBean != null) {
                                        LocalMediaEx.Companion.getClass();
                                        localMediaEx.setStatus(LocalMediaEx.UPLOADING);
                                        localMediaEx.setProgress(0);
                                        dv9.v("uploadVideo ", stsInfoBean.getEndPoint(), bVarX.a);
                                        i93Var = bVarX.c;
                                        if (i93Var != null) {
                                            ((OSSClient) i93Var.b).asyncPutObject(new PutObjectRequest((String) i93Var.c, localMediaEx.getUploadKeyPath(), localMediaEx.getUploadFilePath()), new ee6(i93Var, 8, null, false));
                                        }
                                    }
                                } else {
                                    zy5.a.e("LogManager", "GZipUtil.compress error");
                                }
                                return Unit.a;
                            }
                        } else {
                            rv.C("ZipUtils", "the named file already exists");
                        }
                    }
                    if (absolutePath != null) {
                        this.this$0.x().d.setUploadKeyPath(g.d);
                        this.this$0.x().d.setUploadFilePath(g.b);
                        bVarX = this.this$0.x();
                        localMediaEx = bVarX.d;
                        stsInfoBean = bVarX.b;
                        if (stsInfoBean != null) {
                            LocalMediaEx.Companion.getClass();
                            localMediaEx.setStatus(LocalMediaEx.UPLOADING);
                            localMediaEx.setProgress(0);
                            dv9.v("uploadVideo ", stsInfoBean.getEndPoint(), bVarX.a);
                            i93Var = bVarX.c;
                            if (i93Var != null) {
                                ((OSSClient) i93Var.b).asyncPutObject(new PutObjectRequest((String) i93Var.c, localMediaEx.getUploadKeyPath(), localMediaEx.getUploadFilePath()), new ee6(i93Var, 8, null, false));
                            }
                        }
                    } else {
                        zy5.a.e("LogManager", "GZipUtil.compress error");
                    }
                } else {
                    rv.C("ZipUtils", "sourceDirFile null error");
                }
            } catch (Exception e3) {
                e = e3;
                z = false;
            }
            absolutePath = null;
            if (absolutePath != null) {
                this.this$0.x().d.setUploadKeyPath(g.d);
                this.this$0.x().d.setUploadFilePath(g.b);
                bVarX = this.this$0.x();
                localMediaEx = bVarX.d;
                stsInfoBean = bVarX.b;
                if (stsInfoBean != null) {
                    LocalMediaEx.Companion.getClass();
                    localMediaEx.setStatus(LocalMediaEx.UPLOADING);
                    localMediaEx.setProgress(0);
                    dv9.v("uploadVideo ", stsInfoBean.getEndPoint(), bVarX.a);
                    i93Var = bVarX.c;
                    if (i93Var != null) {
                        ((OSSClient) i93Var.b).asyncPutObject(new PutObjectRequest((String) i93Var.c, localMediaEx.getUploadKeyPath(), localMediaEx.getUploadFilePath()), new ee6(i93Var, 8, null, false));
                    }
                }
            } else {
                zy5.a.e("LogManager", "GZipUtil.compress error");
            }
        }
        return Unit.a;
    }
}
