package com.appsflyer.internal;

import android.content.Intent;
import android.os.Parcelable;
import com.appsflyer.AFLogger;
import defpackage.oz;
import defpackage.px8;
import defpackage.wq8;
import defpackage.yz0;
import java.util.ConcurrentModificationException;
import kotlin.Result;
import kotlin.jvm.functions.Function0;
import kotlin.reflect.KClass;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class AFj1jSDK {

    @NotNull
    final Intent getRevenue;

    public AFj1jSDK(@NotNull Intent intent) {
        intent.getClass();
        this.getRevenue = intent;
    }

    private final <T> T AFAdRevenueData(Function0<? extends T> function0, String str, T t, boolean z) {
        Object objM806constructorimpl;
        Object objM806constructorimpl2;
        Object objAFAdRevenueData;
        synchronized (this.getRevenue) {
            try {
                px8 px8Var = Result.Companion;
                objM806constructorimpl = Result.m806constructorimpl(function0.invoke());
            } catch (Throwable th) {
                px8 px8Var2 = Result.Companion;
                objM806constructorimpl = Result.m806constructorimpl(new Result.Failure(th));
            }
            KClass[] kClassArr = {wq8.a(ConcurrentModificationException.class), wq8.a(ArrayIndexOutOfBoundsException.class)};
            Throwable thM809exceptionOrNullimpl = Result.m809exceptionOrNullimpl(objM806constructorimpl);
            if (thM809exceptionOrNullimpl != null) {
                try {
                    if (!oz.u(kClassArr, wq8.a(thM809exceptionOrNullimpl.getClass()))) {
                        throw thM809exceptionOrNullimpl;
                    }
                    if (z) {
                        objAFAdRevenueData = AFAdRevenueData(function0, str, t, false);
                    } else {
                        AFLogger.afErrorLog(str, thM809exceptionOrNullimpl, false, false);
                        objAFAdRevenueData = t;
                    }
                    objM806constructorimpl2 = Result.m806constructorimpl(objAFAdRevenueData);
                    objM806constructorimpl = objM806constructorimpl2;
                } catch (Throwable th2) {
                    px8 px8Var3 = Result.Companion;
                    objM806constructorimpl2 = Result.m806constructorimpl(new Result.Failure(th2));
                }
            }
            Throwable thM809exceptionOrNullimpl2 = Result.m809exceptionOrNullimpl(objM806constructorimpl);
            if (thM809exceptionOrNullimpl2 == null) {
                t = (T) objM806constructorimpl;
            } else {
                AFLogger.afErrorLog(str, thM809exceptionOrNullimpl2, false, false);
            }
        }
        return t;
    }

    @Nullable
    public final <T extends Parcelable> T G_(@NotNull final String str) {
        str.getClass();
        return (T) AFAdRevenueData(new Function0<T>() { // from class: com.appsflyer.internal.AFj1jSDK.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Incorrect return type in method signature: ()TT; */
            @Override // kotlin.jvm.functions.Function0
            @Nullable
            /* JADX INFO: renamed from: I_, reason: merged with bridge method [inline-methods] */
            public final Parcelable invoke() {
                return AFj1jSDK.this.getRevenue.getParcelableExtra(str);
            }
        }, yz0.h("Error while trying to read ", str, " extra from intent"), null, true);
    }

    @Nullable
    public final Intent H_(@NotNull final String str, final long j) {
        str.getClass();
        return (Intent) AFAdRevenueData(new Function0<Intent>() { // from class: com.appsflyer.internal.AFj1jSDK.3
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            /* JADX INFO: renamed from: J_, reason: merged with bridge method [inline-methods] */
            public final Intent invoke() {
                return AFj1jSDK.this.getRevenue.putExtra(str, j);
            }
        }, yz0.h("Error while trying to write ", str, " extra to intent"), null, true);
    }

    @Nullable
    public final String getCurrencyIso4217Code(@NotNull final String str) {
        str.getClass();
        return (String) AFAdRevenueData(new Function0<String>() { // from class: com.appsflyer.internal.AFj1jSDK.2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @Nullable
            /* JADX INFO: renamed from: getMonetizationNetwork, reason: merged with bridge method [inline-methods] */
            public final String invoke() {
                return AFj1jSDK.this.getRevenue.getStringExtra(str);
            }
        }, yz0.h("Error while trying to read ", str, " extra from intent"), null, true);
    }

    public final boolean AFAdRevenueData(@NotNull final String str) {
        str.getClass();
        Boolean bool = (Boolean) AFAdRevenueData(new Function0<Boolean>() { // from class: com.appsflyer.internal.AFj1jSDK.5
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            /* JADX INFO: renamed from: getCurrencyIso4217Code, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke() {
                return Boolean.valueOf(AFj1jSDK.this.getRevenue.hasExtra(str));
            }
        }, yz0.h("Error while trying to check presence of ", str, " extra from intent"), Boolean.TRUE, true);
        if (bool != null) {
            return bool.booleanValue();
        }
        return true;
    }
}
