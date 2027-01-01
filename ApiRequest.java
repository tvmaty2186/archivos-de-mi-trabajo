package io.bidmachine;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.explorestack.protobuf.openrtb.Openrtb;
import com.explorestack.protobuf.openrtb.Request;
import com.explorestack.protobuf.openrtb.Response;
import com.unity3d.ads.gatewayclient.CommonGatewayClient;
import defpackage.a07;
import defpackage.az5;
import defpackage.d07;
import defpackage.eb0;
import defpackage.ij6;
import defpackage.j07;
import defpackage.yz6;
import defpackage.zz6;
import io.bidmachine.core.NetworkRequest$Method;
import io.bidmachine.protobuf.InitRequest;
import io.bidmachine.protobuf.InitResponse;
import io.bidmachine.protobuf.analytics.events.SDKEvent;
import java.net.SocketTimeoutException;
import java.net.URLConnection;
import java.net.UnknownHostException;
import org.apache.http.conn.ConnectTimeoutException;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public class ApiRequest<RequestDataType, ResponseType> extends j07 {
    static int REQUEST_TIMEOUT = 10000;
    String requiredUrl;
    int timeOut;

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static class ApiAuctionDataBinder extends ApiResponseAuctionDataBinder {
        @Override // io.bidmachine.ApiRequest.ApiResponseAuctionDataBinder, defpackage.d07
        @Nullable
        public byte[] obtainData(j07 j07Var, URLConnection uRLConnection, @Nullable Request request) throws Exception {
            Openrtb.Builder builderNewBuilder = Openrtb.newBuilder();
            builderNewBuilder.setRequest(request);
            builderNewBuilder.setVer("3.0");
            builderNewBuilder.setDomainspec("adcom");
            builderNewBuilder.setDomainver("1.0");
            az5.a(new defpackage.j(0, "Auction Request", builderNewBuilder));
            return builderNewBuilder.build().toByteArray();
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static abstract class ApiDataBinder<RequestDataType, ResponseDataType> extends d07 {
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static class ApiInitDataBinder extends ApiDataBinder<InitRequest, InitResponse> {
        @Override // defpackage.d07
        public InitResponse createSuccessResult(j07 j07Var, URLConnection uRLConnection, byte[] bArr) throws Exception {
            InitResponse from = InitResponse.parseFrom(bArr);
            if (from != null) {
                az5.a(new defpackage.j(0, "Init Response", from));
            }
            return from;
        }

        @Override // defpackage.d07
        @Nullable
        public byte[] obtainData(j07 j07Var, URLConnection uRLConnection, @Nullable InitRequest initRequest) throws Exception {
            if (initRequest != null) {
                az5.a(new defpackage.j(0, "Init Request", initRequest));
            }
            if (initRequest != null) {
                return initRequest.toByteArray();
            }
            return null;
        }

        @Override // defpackage.d07
        public void prepareHeaders(j07 j07Var, URLConnection uRLConnection) {
            uRLConnection.setRequestProperty("Content-Type", CommonGatewayClient.HEADER_PROTOBUF);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static class Builder<RequestDataType, ResponseDataType> {
        private yz6 callback;
        private zz6 cancelCallback;
        private ApiDataBinder<RequestDataType, ResponseDataType> dataBinder;
        private RequestDataType requestData;
        private String url;
        private int timeOut = ApiRequest.REQUEST_TIMEOUT;
        private NetworkRequest$Method method = NetworkRequest$Method.Post;

        /* JADX WARN: Multi-variable type inference failed */
        public ApiRequest<RequestDataType, ResponseDataType> build() {
            ApiRequest<RequestDataType, ResponseDataType> apiRequest = new ApiRequest<>(this.method, null, this.requestData);
            apiRequest.setCallback(this.callback);
            apiRequest.setCancelCallback(this.cancelCallback);
            apiRequest.setDataBinder(this.dataBinder);
            apiRequest.requiredUrl = this.url;
            apiRequest.timeOut = this.timeOut;
            return apiRequest;
        }

        public String getUrl() {
            return this.url;
        }

        public ApiRequest<RequestDataType, ResponseDataType> request() {
            ApiRequest<RequestDataType, ResponseDataType> apiRequestBuild = build();
            apiRequestBuild.request();
            return apiRequestBuild;
        }

        public Builder<RequestDataType, ResponseDataType> setCallback(yz6 yz6Var) {
            this.callback = yz6Var;
            return this;
        }

        public Builder<RequestDataType, ResponseDataType> setCancelCallback(zz6 zz6Var) {
            this.cancelCallback = zz6Var;
            return this;
        }

        public Builder<RequestDataType, ResponseDataType> setDataBinder(ApiDataBinder<RequestDataType, ResponseDataType> apiDataBinder) {
            this.dataBinder = apiDataBinder;
            return this;
        }

        public Builder<RequestDataType, ResponseDataType> setLoadingTimeOut(int i2) {
            if (i2 <= 0) {
                i2 = ApiRequest.REQUEST_TIMEOUT;
            }
            this.timeOut = i2;
            return this;
        }

        public Builder<RequestDataType, ResponseDataType> setMethod(@NonNull NetworkRequest$Method networkRequest$Method) {
            this.method = networkRequest$Method;
            return this;
        }

        public Builder<RequestDataType, ResponseDataType> setRequestData(RequestDataType requestdatatype) {
            this.requestData = requestdatatype;
            return this;
        }

        public Builder<RequestDataType, ResponseDataType> url(String str) {
            this.url = str;
            return this;
        }
    }

    private ApiRequest(@NonNull NetworkRequest$Method networkRequest$Method, @Nullable String str, @Nullable RequestDataType requestdatatype) {
        super(networkRequest$Method, str, requestdatatype);
        addContentEncoder(new a07());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ String lambda$obtainError$0(Throwable th, URLConnection uRLConnection) {
        return "obtainError: " + th + "(" + uRLConnection + ")";
    }

    @Override // defpackage.j07
    public String getBaseUrl() {
        return this.requiredUrl;
    }

    @Override // defpackage.j07
    @NonNull
    public eb0 obtainError(@Nullable URLConnection uRLConnection, int i2) {
        eb0 eb0VarC;
        if (i2 >= 200 && i2 < 300) {
            return eb0.r;
        }
        if (i2 < 400 || i2 >= 500) {
            eb0VarC = (i2 < 500 || i2 >= 600) ? eb0.c("Unknown server error") : eb0.f2670h;
        } else {
            eb0VarC = eb0.g;
        }
        return new eb0(eb0VarC, i2, ij6.k(i2, "Server returned ", " code"));
    }

    @Override // defpackage.j07
    public void prepareRequestParams(URLConnection uRLConnection) {
        uRLConnection.setConnectTimeout(40000);
        uRLConnection.setReadTimeout(40000);
        uRLConnection.setConnectTimeout(this.timeOut);
        uRLConnection.setReadTimeout(this.timeOut);
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static class ApiEventDataBinder extends ApiDataBinder<SDKEvent, Void> {
        @Override // defpackage.d07
        @Nullable
        public byte[] obtainData(j07 j07Var, URLConnection uRLConnection, @Nullable SDKEvent sDKEvent) throws Exception {
            if (sDKEvent != null) {
                return sDKEvent.toByteArray();
            }
            return null;
        }

        @Override // defpackage.d07
        public void prepareHeaders(j07 j07Var, URLConnection uRLConnection) {
            uRLConnection.setRequestProperty("Content-Type", CommonGatewayClient.HEADER_PROTOBUF);
        }

        @Override // defpackage.d07
        public Void createSuccessResult(j07 j07Var, URLConnection uRLConnection, byte[] bArr) throws Exception {
            return null;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static class ApiTrackerDataBinder extends ApiDataBinder<Object, String> {
        @Override // defpackage.d07
        @Nullable
        public byte[] obtainData(j07 j07Var, URLConnection uRLConnection, @Nullable Object obj) throws Exception {
            return null;
        }

        @Override // defpackage.d07
        public void prepareHeaders(j07 j07Var, URLConnection uRLConnection) {
            String userAgent = UserAgentManager.getUserAgent();
            if (TextUtils.isEmpty(userAgent)) {
                return;
            }
            uRLConnection.setRequestProperty("User-Agent", userAgent);
        }

        @Override // defpackage.d07
        public String createSuccessResult(j07 j07Var, URLConnection uRLConnection, byte[] bArr) throws Exception {
            return null;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static class ApiResponseAuctionDataBinder extends ApiDataBinder<Request, Response> {
        @Override // defpackage.d07
        public Response createSuccessResult(j07 j07Var, URLConnection uRLConnection, byte[] bArr) throws Exception {
            Openrtb from = Openrtb.parseFrom(bArr);
            if (from == null) {
                return null;
            }
            az5.a(new defpackage.j(0, "Auction Response", from));
            return from.getResponse();
        }

        @Override // defpackage.d07
        public void prepareHeaders(j07 j07Var, URLConnection uRLConnection) {
            uRLConnection.setRequestProperty("Content-Type", CommonGatewayClient.HEADER_PROTOBUF);
        }

        @Override // defpackage.d07
        @Nullable
        public byte[] obtainData(j07 j07Var, URLConnection uRLConnection, @Nullable Request request) throws Exception {
            return null;
        }
    }

    @Override // defpackage.j07
    @NonNull
    public eb0 obtainError(@Nullable URLConnection uRLConnection, @Nullable Throwable th) {
        az5.a(new defpackage.j(9, th, uRLConnection));
        if (th instanceof UnknownHostException) {
            return eb0.e;
        }
        if (!(th instanceof SocketTimeoutException) && !(th instanceof ConnectTimeoutException)) {
            return eb0.e("Unknown api request error", th);
        }
        return eb0.f;
    }
}
