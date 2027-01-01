package com.newleaf.app.android.victor.task.main;

import android.app.Application;
import android.content.Context;
import com.crazymaple.common.base.AppConfig;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import com.newleaf.app.android.victor.VictorApplication;
import com.newleaf.app.android.victor.util.g;
import com.tencent.mmkv.MMKV;
import com.tencent.mmkv.MMKVLogLevel;
import defpackage.g58;
import defpackage.j36;
import defpackage.jp;
import defpackage.uu9;
import defpackage.xz1;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/newleaf/app/android/victor/task/main/AppConfigInitializer;", "Luu9;", "", "<init>", "()V", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class AppConfigInitializer implements uu9 {
    @Override // defpackage.uu9
    public final Unit create(Context context) {
        context.getClass();
        String str = jp.b;
        VictorApplication victorApplication = jp.a;
        if (victorApplication == null) {
            Intrinsics.h(MimeTypes.BASE_TYPE_APPLICATION);
            throw null;
        }
        if (Intrinsics.b(str, victorApplication.getPackageName())) {
            g gVar = g.a;
            Application application = AppConfig.INSTANCE.getApplication();
            application.getClass();
            try {
                j36 j36Var = j36.a;
                synchronized (j36.class) {
                    if (!j36.b) {
                        Context applicationContext = application.getApplicationContext();
                        MMKV.p(applicationContext, new xz1(applicationContext, false), MMKVLogLevel.LevelNone);
                        j36.b = true;
                    }
                }
                g.b = new g58("kiss_read", 0);
            } catch (UnsatisfiedLinkError unused) {
            }
        }
        return Unit.a;
    }

    @Override // defpackage.uu9
    public final List dependencies() {
        return EmptyList.INSTANCE;
    }
}
