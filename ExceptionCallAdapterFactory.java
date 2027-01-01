package retrofit2;

import com.google.android.gms.ads.RequestConfiguration;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import com.newleaf.app.android.victor.base.BaseResp;
import com.newleaf.app.android.victor.config.AppConstants;
import com.newleaf.app.android.victor.manager.l;
import com.newleaf.app.android.victor.net.TimeOutException;
import com.newleaf.app.android.victor.report.kissreport.c;
import defpackage.fy8;
import defpackage.lt8;
import defpackage.ou8;
import defpackage.qc4;
import defpackage.xxa;
import defpackage.zg0;
import java.io.IOException;
import java.lang.annotation.Annotation;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010\u001b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 \u000e2\u00020\u0001:\u0002\u000e\u000fB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J8\u0010\u0004\u001a\f\u0012\u0002\b\u0003\u0012\u0002\b\u0003\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u000e\u0010\b\u001a\n\u0012\u0006\b\u0001\u0012\u00020\n0\t2\u0006\u0010\u000b\u001a\u00020\fH\u0096\u0002¢\u0006\u0002\u0010\r¨\u0006\u0010"}, d2 = {"Lretrofit2/ExceptionCallAdapterFactory;", "Lretrofit2/CallAdapter$Factory;", "<init>", "()V", "get", "Lretrofit2/CallAdapter;", "returnType", "Ljava/lang/reflect/Type;", "annotations", "", "", "retrofit", "Lretrofit2/Retrofit;", "(Ljava/lang/reflect/Type;[Ljava/lang/annotation/Annotation;Lretrofit2/Retrofit;)Lretrofit2/CallAdapter;", "Companion", "ExceptionCallbackCall", "common"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class ExceptionCallAdapterFactory extends CallAdapter.Factory {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002B\u0015\u0012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001d\u0010\t\u001a\u00020\b2\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ\u001f\u0010\u000e\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ#\u0010\u0012\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b2\n\u0010\u0011\u001a\u0006\u0012\u0002\b\u00030\u0010H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u0015\u0010\u0014\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u0015\u0010\u0017\u001a\b\u0012\u0004\u0012\u00028\u00000\u0016H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u001a\u001a\u00020\u0019H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001c\u001a\u00020\bH\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u000f\u0010\u001e\u001a\u00020\u0019H\u0016¢\u0006\u0004\b\u001e\u0010\u001bJ\u000f\u0010 \u001a\u00020\u001fH\u0016¢\u0006\u0004\b \u0010!J\u001d\u0010\"\u001a\u00020\b2\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u0006H\u0016¢\u0006\u0004\b\"\u0010\nR\u001c\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0003\u0010#¨\u0006$"}, d2 = {"Lretrofit2/ExceptionCallAdapterFactory$ExceptionCallbackCall;", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "Lretrofit2/Call;", "delegate", "<init>", "(Lretrofit2/Call;)V", "Lretrofit2/Callback;", "callback", "", "syncExecute", "(Lretrofit2/Callback;)V", "", "url", "errorMsg", "reportException", "(Ljava/lang/String;Ljava/lang/String;)V", "Lcom/newleaf/app/android/victor/base/BaseResp;", TtmlNode.TAG_BODY, "checkReportError", "(Ljava/lang/String;Lcom/newleaf/app/android/victor/base/BaseResp;)V", "clone", "()Lretrofit2/Call;", "Lretrofit2/Response;", "execute", "()Lretrofit2/Response;", "", "isExecuted", "()Z", "cancel", "()V", "isCanceled", "Lou8;", "request", "()Lou8;", "enqueue", "Lretrofit2/Call;", "common"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class ExceptionCallbackCall<T> implements Call<T> {

        @NotNull
        private Call<T> delegate;

        public ExceptionCallbackCall(@NotNull Call<T> call) {
            call.getClass();
            this.delegate = call;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void checkReportError(String url, BaseResp<?> body) {
            String str;
            try {
                int i2 = body.code;
                if (i2 == 0 || i2 == 10000) {
                    str = url;
                } else {
                    c cVar = lt8.a;
                    StringBuilder sb = new StringBuilder();
                    sb.append(i2);
                    str = url;
                    cVar.q(sb.toString(), body.msg, str, "", "");
                }
                AppConstants appConstants = AppConstants.INSTANCE;
                if (StringsKt.M(str, appConstants.getUSER_LOGIN(), false) || StringsKt.M(str, appConstants.getUSER_LOGOUT(), false)) {
                    return;
                }
                if (i2 == 103 || i2 == 101) {
                    fy8 fy8Var = fy8.j;
                    l.G0(xxa.a, true, null, 4);
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void reportException(String url, String errorMsg) {
            lt8.a.q("-1", errorMsg, url, "", "");
        }

        private final void syncExecute(final Callback<T> callback) throws Exception {
            try {
                this.delegate.enqueue(new Callback<T>() { // from class: retrofit2.ExceptionCallAdapterFactory$ExceptionCallbackCall$syncExecute$1
                    @Override // retrofit2.Callback
                    public void onFailure(Call<T> call, Throwable t) {
                        call.getClass();
                        t.getClass();
                        callback.onFailure(this, t);
                        if (t instanceof TimeOutException) {
                            return;
                        }
                        this.reportException(call.request().a.f4393i, t.toString());
                    }

                    @Override // retrofit2.Callback
                    public void onResponse(Call<T> call, Response<T> response) {
                        call.getClass();
                        response.getClass();
                        callback.onResponse(this, response);
                        T tBody = response.body();
                        if (tBody instanceof BaseResp) {
                            this.checkReportError(call.request().a.f4393i, (BaseResp) tBody);
                            return;
                        }
                        if (tBody instanceof JsonObject) {
                            BaseResp baseResp = (BaseResp) qc4.a.fromJson((JsonElement) tBody, (Class) BaseResp.class);
                            ExceptionCallAdapterFactory.ExceptionCallbackCall<T> exceptionCallbackCall = this;
                            String str = call.request().a.f4393i;
                            baseResp.getClass();
                            exceptionCallbackCall.checkReportError(str, baseResp);
                        }
                    }
                });
            } catch (Exception e) {
                callback.onFailure(this, e);
                reportException(this.delegate.request().a.f4393i, e.toString());
                throw e;
            }
        }

        @Override // retrofit2.Call
        public void cancel() {
            this.delegate.cancel();
        }

        @Override // retrofit2.Call
        @NotNull
        public Call<T> clone() {
            Call<T> callClone = this.delegate.clone();
            callClone.getClass();
            return callClone;
        }

        @Override // retrofit2.Call
        public void enqueue(@NotNull Callback<T> callback) throws Exception {
            callback.getClass();
            syncExecute(callback);
        }

        @Override // retrofit2.Call
        @NotNull
        public Response<T> execute() throws IOException {
            Response<T> responseExecute = this.delegate.execute();
            responseExecute.getClass();
            return responseExecute;
        }

        @Override // retrofit2.Call
        public boolean isCanceled() {
            return this.delegate.isCanceled();
        }

        @Override // retrofit2.Call
        public boolean isExecuted() {
            return this.delegate.isExecuted();
        }

        @Override // retrofit2.Call
        @NotNull
        public ou8 request() {
            ou8 ou8VarRequest = this.delegate.request();
            ou8VarRequest.getClass();
            return ou8VarRequest;
        }
    }

    public /* synthetic */ ExceptionCallAdapterFactory(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    @Override // retrofit2.CallAdapter.Factory
    @Nullable
    public CallAdapter<?, ?> get(@NotNull Type returnType, @NotNull Annotation[] annotations, @NotNull Retrofit retrofit) {
        returnType.getClass();
        annotations.getClass();
        retrofit.getClass();
        if (!Intrinsics.b(CallAdapter.Factory.getRawType(returnType), Call.class)) {
            return null;
        }
        if (returnType instanceof ParameterizedType) {
            final Type parameterUpperBound = Utils.getParameterUpperBound(0, (ParameterizedType) returnType);
            return new CallAdapter<Object, Call<Object>>() { // from class: retrofit2.ExceptionCallAdapterFactory.get.1
                @Override // retrofit2.CallAdapter
                public Call<Object> adapt(Call<Object> call) {
                    call.getClass();
                    return new ExceptionCallbackCall(call);
                }

                @Override // retrofit2.CallAdapter
                public Type responseType() {
                    Type type = parameterUpperBound;
                    type.getClass();
                    return type;
                }
            };
        }
        zg0.p("Call return type must be parameterized as Call<Foo> or Call<? extends Foo>");
        return null;
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u0004\u001a\u00020\u0005¨\u0006\u0006"}, d2 = {"Lretrofit2/ExceptionCallAdapterFactory$Companion;", "", "<init>", "()V", "create", "Lretrofit2/ExceptionCallAdapterFactory;", "common"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final ExceptionCallAdapterFactory create() {
            return new ExceptionCallAdapterFactory(null);
        }

        private Companion() {
        }
    }

    private ExceptionCallAdapterFactory() {
    }
}
