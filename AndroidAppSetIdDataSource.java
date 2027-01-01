package com.unity3d.ads.core.data.datasource;

import android.content.Context;
import com.google.android.gms.appset.AppSet;
import com.google.android.gms.appset.AppSetIdInfo;
import defpackage.abc;
import defpackage.as6;
import defpackage.b0;
import defpackage.zc;
import kotlin.Metadata;
import kotlin.Unit;
import kotlinx.coroutines.flow.f0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006H\u0086\u0002¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\tR\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\rR\u001c\u0010\u000f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000e0\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\rR\u0013\u0010\u0012\u001a\u0004\u0018\u00010\u000e8F¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0013"}, d2 = {"Lcom/unity3d/ads/core/data/datasource/AndroidAppSetIdDataSource;", "", "Landroid/content/Context;", "applicationContext", "<init>", "(Landroid/content/Context;)V", "", "invoke", "()V", "Landroid/content/Context;", "Las6;", "", "isCollecting", "Las6;", "", "_appSetIdFlow", "getAppSetId", "()Ljava/lang/String;", "appSetId", "unity-ads_defaultRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class AndroidAppSetIdDataSource {

    @NotNull
    private final as6 _appSetIdFlow;

    @NotNull
    private final Context applicationContext;

    @NotNull
    private final as6 isCollecting;

    public AndroidAppSetIdDataSource(@NotNull Context context) {
        context.getClass();
        this.applicationContext = context;
        this.isCollecting = abc.d(Boolean.FALSE);
        this._appSetIdFlow = abc.d(null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$1(AndroidAppSetIdDataSource androidAppSetIdDataSource, AppSetIdInfo appSetIdInfo) {
        String id = appSetIdInfo.getId();
        id.getClass();
        ((f0) androidAppSetIdDataSource._appSetIdFlow).j(id);
        return Unit.a;
    }

    @Nullable
    public final String getAppSetId() {
        return (String) ((f0) this._appSetIdFlow).getValue();
    }

    public final void invoke() {
        f0 f0Var;
        Object value;
        Boolean bool;
        as6 as6Var = this.isCollecting;
        do {
            f0Var = (f0) as6Var;
            value = f0Var.getValue();
            bool = (Boolean) value;
            bool.getClass();
        } while (!f0Var.i(value, Boolean.TRUE));
        if (bool.booleanValue()) {
            return;
        }
        try {
            AppSet.getClient(this.applicationContext).getAppSetIdInfo().addOnSuccessListener(new zc(new b0(this, 11), 10)).getClass();
        } catch (Throwable unused) {
        }
    }
}
