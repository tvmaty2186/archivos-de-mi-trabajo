package io.bidmachine.internal;

import android.location.Location;
import android.os.Handler;
import com.explorestack.protobuf.adcom.Context;
import com.mbridge.msdk.playercommon.exoplayer2.source.chunk.ChunkedTrackBlacklistUtil;
import defpackage.abc;
import defpackage.dd1;
import defpackage.j2b;
import defpackage.jr0;
import defpackage.m55;
import defpackage.px8;
import defpackage.rv;
import defpackage.rya;
import defpackage.tv;
import defpackage.ws1;
import defpackage.y02;
import io.bidmachine.ExternalUserId;
import io.bidmachine.TargetingParams;
import io.bidmachine.protobuf.sdk.MaskedSignals;
import io.bidmachine.utils.Gender;
import java.util.ArrayList;
import java.util.List;
import java.util.TimeZone;
import kotlin.Pair;
import kotlin.Result;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public abstract class b {

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    final class a extends Lambda implements Function0 {
        final /* synthetic */ io.bidmachine.internal.f a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(io.bidmachine.internal.f fVar) {
            super(0);
            this.a = fVar;
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final ws1 invoke() {
            return abc.b(kotlin.coroutines.f.plus(rv.b(), this.a.a));
        }
    }

    /* JADX INFO: renamed from: io.bidmachine.internal.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    final class C0467b extends ContinuationImpl {
        Object a;
        Object b;
        Object c;
        Object d;
        Object e;
        int f;
        /* synthetic */ Object g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        final /* synthetic */ io.bidmachine.internal.f f3194h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        int f3195i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0467b(io.bidmachine.internal.f fVar, Continuation continuation) {
            super(continuation);
            this.f3194h = fVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.g = obj;
            this.f3195i |= Integer.MIN_VALUE;
            return this.f3194h.f(null, 0, null, this);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    final class c extends ContinuationImpl {
        /* synthetic */ Object a;
        final /* synthetic */ io.bidmachine.internal.f b;
        int c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(io.bidmachine.internal.f fVar, Continuation continuation) {
            super(continuation);
            this.b = fVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.a = obj;
            this.c |= Integer.MIN_VALUE;
            return this.b.getCacheParams(null, this);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    final class d extends ContinuationImpl {
        /* synthetic */ Object a;
        final /* synthetic */ io.bidmachine.internal.f b;
        int c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(io.bidmachine.internal.f fVar, Continuation continuation) {
            super(continuation);
            this.b = fVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.a = obj;
            this.c |= Integer.MIN_VALUE;
            return this.b.d(null, this);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    final class e extends ContinuationImpl {
        Object a;
        Object b;
        Object c;
        Object d;
        Object e;
        Object f;
        /* synthetic */ Object g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        final /* synthetic */ io.bidmachine.internal.f f3196h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        int f3197i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(io.bidmachine.internal.f fVar, Continuation continuation) {
            super(continuation);
            this.f3196h = fVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.g = obj;
            this.f3197i |= Integer.MIN_VALUE;
            return this.f3196h.c(null, null, this);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    final class f extends ContinuationImpl {
        Object a;
        Object b;
        Object c;
        Object d;
        Object e;
        Object f;
        /* synthetic */ Object g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        final /* synthetic */ io.bidmachine.internal.f f3198h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        int f3199i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(io.bidmachine.internal.f fVar, Continuation continuation) {
            super(continuation);
            this.f3198h = fVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.g = obj;
            this.f3199i |= Integer.MIN_VALUE;
            return this.f3198h.e(null, null, this);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    final class g extends ContinuationImpl {
        /* synthetic */ Object a;
        final /* synthetic */ io.bidmachine.internal.f b;
        int c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(io.bidmachine.internal.f fVar, Continuation continuation) {
            super(continuation);
            this.b = fVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.a = obj;
            this.c |= Integer.MIN_VALUE;
            return this.b.a(null, null, this);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    final class h extends SuspendLambda implements Function2 {
        int a;
        final /* synthetic */ io.bidmachine.util.cache.a b;
        final /* synthetic */ String c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public h(io.bidmachine.util.cache.a aVar, String str, Continuation continuation) {
            super(2, continuation);
            this.b = aVar;
            this.c = str;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(ws1 ws1Var, Continuation continuation) {
            return ((h) create(ws1Var, continuation)).invokeSuspend(Unit.a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new h(this.b, this.c, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
            int i2 = this.a;
            if (i2 != 0) {
                if (i2 == 1) {
                    kotlin.b.b(obj);
                    return obj;
                }
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            kotlin.b.b(obj);
            io.bidmachine.util.cache.a aVar = this.b;
            String str = this.c;
            this.a = 1;
            Object objF = aVar.f(str, this);
            return objF == coroutine_suspended ? coroutine_suspended : objF;
        }
    }

    public static final Context.Geo.Builder a(final MaskedSignals.Builder builder, k kVar, final j jVar, final Function0 function0) {
        builder.getClass();
        jVar.getClass();
        final Context.Geo.Builder builderNewBuilder = Context.Geo.newBuilder();
        Handler handler = rya.a;
        builderNewBuilder.setUtcoffset((int) (((long) TimeZone.getDefault().getOffset(System.currentTimeMillis())) / ChunkedTrackBlacklistUtil.DEFAULT_TRACK_BLACKLIST_MS));
        k.a(kVar.c, new Function0() { // from class: io.bidmachine.internal.m$a
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            public final void a() {
                Location location = (Location) function0.invoke();
                if (location != null) {
                    Context.Geo.Builder builder2 = builderNewBuilder;
                    builder2.setLat((float) location.getLatitude());
                    builder2.setLon((float) location.getLongitude());
                    builder2.setAccur((int) location.getAccuracy());
                    builder2.setLastfix(location.getTime());
                }
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Object invoke() {
                a();
                return Unit.a;
            }
        }, new Function0() { // from class: io.bidmachine.internal.m$b
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            public final void a() {
                Location location = (Location) function0.invoke();
                if (location != null) {
                    MaskedSignals.Builder builder2 = builder;
                    j jVar2 = jVar;
                    builder2.setDeviceLat(jr0.Y(jVar2.a(tv.P((float) location.getLatitude()))));
                    builder2.setDeviceLon(jr0.Y(jVar2.a(tv.P((float) location.getLongitude()))));
                    builder2.setAccuracy(jr0.Y(jVar2.a(tv.Q((int) location.getAccuracy()))));
                    builder2.setLastfix(jr0.Y(jVar2.a(tv.R(location.getTime()))));
                }
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Object invoke() {
                a();
                return Unit.a;
            }
        }, w$i.a);
        return builderNewBuilder;
    }

    public static final void b(TargetingParams targetingParams, final Context.User.Builder builder, final MaskedSignals.Builder builder2, k kVar, final j jVar) {
        builder.getClass();
        builder2.getClass();
        final TargetingParams.Data data = targetingParams.getData();
        k.b(kVar, new Function0() { // from class: io.bidmachine.internal.L$a
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            public final void a() {
                Object objH;
                Object objH2;
                String userId = data.getUserId();
                if (userId != null) {
                    builder.setId(userId);
                }
                List<ExternalUserId> externalUserIdList = data.getExternalUserIdList();
                Context.Data.Builder builder3 = null;
                if (externalUserIdList != null && !externalUserIdList.isEmpty()) {
                    Context.Data.Builder id = Context.Data.newBuilder().setId("external_user_ids");
                    for (ExternalUserId externalUserId : externalUserIdList) {
                        try {
                            px8 px8Var = Result.Companion;
                            objH = Result.m806constructorimpl(externalUserId.getSourceId());
                        } catch (Throwable th) {
                            px8 px8Var2 = Result.Companion;
                            objH = y02.h(th);
                        }
                        if (Result.m812isFailureimpl(objH)) {
                            objH = null;
                        }
                        String str = (String) objH;
                        try {
                            objH2 = Result.m806constructorimpl(externalUserId.getValue());
                        } catch (Throwable th2) {
                            px8 px8Var3 = Result.Companion;
                            objH2 = y02.h(th2);
                        }
                        if (Result.m812isFailureimpl(objH2)) {
                            objH2 = null;
                        }
                        String str2 = (String) objH2;
                        if (str != null && str.length() != 0 && str2 != null && str2.length() != 0) {
                            id.addSegment(Context.Data.Segment.newBuilder().setId(str).setValue(str2));
                        }
                    }
                    builder3 = id;
                }
                if (builder3 != null) {
                    builder.addData(builder3.build());
                }
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Object invoke() {
                a();
                return Unit.a;
            }
        }, new Function0() { // from class: io.bidmachine.internal.L$b
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            public final void a() {
                String userId = data.getUserId();
                if (userId != null) {
                    builder2.setUserId(jr0.Y(jVar.a(tv.S(userId))));
                }
                List<ExternalUserId> externalUserIdList = data.getExternalUserIdList();
                if (externalUserIdList != null) {
                    MaskedSignals.Builder builder3 = builder2;
                    j jVar2 = jVar;
                    ArrayList arrayList = new ArrayList(dd1.o(externalUserIdList, 10));
                    for (ExternalUserId externalUserId : externalUserIdList) {
                        arrayList.add(kotlin.collections.b.h(new Pair("id", externalUserId.getSourceId()), new Pair("value", externalUserId.getValue())));
                    }
                    builder3.setExternalUserIds(jr0.Y(jVar2.a(tv.T(arrayList))));
                }
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Object invoke() {
                a();
                return Unit.a;
            }
        });
        k.a(kVar.e, new Function0() { // from class: io.bidmachine.internal.L$c
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            public final void a() {
                Integer birthdayYear = data.getBirthdayYear();
                if (birthdayYear != null) {
                    builder.setYob(birthdayYear.intValue());
                }
                Gender gender = data.getGender();
                if (gender != null) {
                    builder.setGender(gender.getOrtbValue());
                }
                List<String> keywords = data.getKeywords();
                String strU = (keywords == null || keywords.isEmpty()) ? null : CollectionsKt.U(keywords, ",", null, null, null, 62);
                if (strU != null) {
                    builder.setKeywords(strU);
                }
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Object invoke() {
                a();
                return Unit.a;
            }
        }, new Function0() { // from class: io.bidmachine.internal.L$d
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            public final void a() {
                Integer birthdayYear = data.getBirthdayYear();
                if (birthdayYear != null) {
                    builder2.setYob(jr0.Y(jVar.a(tv.Q(birthdayYear.intValue()))));
                }
                Gender gender = data.getGender();
                if (gender != null) {
                    MaskedSignals.Builder builder3 = builder2;
                    j jVar2 = jVar;
                    String ortbValue = gender.getOrtbValue();
                    ortbValue.getClass();
                    builder3.setGender(jr0.Y(jVar2.a(tv.S(ortbValue))));
                }
                List<String> keywords = data.getKeywords();
                String strU = (keywords == null || keywords.isEmpty()) ? null : CollectionsKt.U(keywords, ",", null, null, null, 62);
                if (strU != null) {
                    builder2.setKeywords(jr0.Y(jVar.a(tv.S(strU))));
                }
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Object invoke() {
                a();
                return Unit.a;
            }
        }, new Function0() { // from class: io.bidmachine.internal.w$d
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Object invoke() {
                a();
                return Unit.a;
            }

            public final void a() {
            }
        });
        data.getClass();
        final Context.Geo.Builder builderNewBuilder = Context.Geo.newBuilder();
        String country = data.getCountry();
        if (country != null) {
            builderNewBuilder.getClass();
            builderNewBuilder.setCountry(country);
        }
        k.a(kVar.c, new Function0() { // from class: io.bidmachine.internal.m$c
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            public final void a() {
                String city = data.getCity();
                if (city != null) {
                    Context.Geo.Builder builder3 = builderNewBuilder;
                    builder3.getClass();
                    builder3.setCity(city);
                }
                String zip = data.getZip();
                if (zip != null) {
                    Context.Geo.Builder builder4 = builderNewBuilder;
                    builder4.getClass();
                    builder4.setZip(zip);
                }
                Location deviceLocation = data.getDeviceLocation();
                if (deviceLocation != null) {
                    Context.Geo.Builder builder5 = builderNewBuilder;
                    builder5.setLat((float) deviceLocation.getLatitude());
                    builder5.setLon((float) deviceLocation.getLongitude());
                }
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Object invoke() {
                a();
                return Unit.a;
            }
        }, new Function0() { // from class: io.bidmachine.internal.m$d
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            public final void a() {
                String city = data.getCity();
                if (city != null) {
                    builder2.setUserCity(jr0.Y(jVar.a(tv.S(city))));
                }
                String zip = data.getZip();
                if (zip != null) {
                    builder2.setUserZip(jr0.Y(jVar.a(tv.S(zip))));
                }
                Location deviceLocation = data.getDeviceLocation();
                if (deviceLocation != null) {
                    MaskedSignals.Builder builder3 = builder2;
                    j jVar2 = jVar;
                    builder3.setUserLat(jr0.Y(jVar2.a(tv.P((float) deviceLocation.getLatitude()))));
                    builder3.setUserLon(jr0.Y(jVar2.a(tv.P((float) deviceLocation.getLongitude()))));
                }
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Object invoke() {
                a();
                return Unit.a;
            }
        }, w$i.a);
        builderNewBuilder.getClass();
        builder.setGeo(builderNewBuilder.build());
    }
}
