package defpackage;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.drawable.Drawable;
import android.widget.ImageView;
import android.widget.TextView;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.database.room.VictorRoomDao_Impl;
import com.newleaf.app.android.victor.library.viewmodel.c;
import com.newleaf.app.android.victor.library.widget.MyListBooksEditView;
import com.newleaf.app.android.victor.library.widget.NewMyListDeleteView;
import com.newleaf.app.android.victor.view.HallSecondChannelTabViewV2;
import com.newleaf.app.android.victor.webReward.BrowserParams;
import com.newleaf.app.android.victor.webReward.RewardWebActivity;
import io.ktor.client.engine.android.AndroidClientEngine;
import io.ktor.client.plugins.sse.DefaultClientSSESession;
import io.ktor.client.request.HttpRequestData;
import io.ktor.client.request.HttpRequestKt;
import io.ktor.client.request.HttpResponseData;
import io.ktor.client.request.ResponseAdapter;
import io.ktor.http.HeadersImpl;
import io.ktor.http.HttpProtocolVersion;
import io.ktor.http.HttpStatusCode;
import io.ktor.http.content.OutgoingContent;
import io.ktor.util.cio.ByteBufferPoolKt;
import io.ktor.util.date.GMTDate;
import io.ktor.utils.io.ByteReadChannel;
import io.ktor.utils.io.jvm.javaio.RawSourceChannel;
import java.io.BufferedInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.atomic.AtomicLong;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$IntRef;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class sk implements Function1 {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ sk(ImageView imageView, Object obj, TextView textView, HallSecondChannelTabViewV2 hallSecondChannelTabViewV2, iq4 iq4Var) {
        this.a = 1;
        this.b = imageView;
        this.c = obj;
        this.d = textView;
        this.e = iq4Var;
    }

    /* JADX WARN: Code duplicated, block: B:57:0x017a  */
    /* JADX WARN: Code duplicated, block: B:58:0x018a  */
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) throws IOException {
        HttpStatusCode httpStatusCode;
        BufferedInputStream bufferedInputStream;
        ByteReadChannel rawSourceChannel;
        ByteReadChannel byteReadChannel;
        HttpStatusCode httpStatusCode2;
        ByteReadChannel byteReadChannel2;
        String lowerCase;
        int i2 = this.a;
        BufferedInputStream bufferedInputStream2 = null;
        Object obj2 = this.e;
        Object obj3 = this.d;
        Object obj4 = this.c;
        Object obj5 = this.b;
        switch (i2) {
            case 0:
                CoroutineContext coroutineContext = (CoroutineContext) obj5;
                HttpRequestData httpRequestData = (HttpRequestData) obj4;
                OutgoingContent outgoingContent = (OutgoingContent) obj3;
                GMTDate gMTDate = (GMTDate) obj2;
                HttpURLConnection httpURLConnection = (HttpURLConnection) obj;
                int i3 = AndroidClientEngine.f;
                httpURLConnection.getClass();
                int responseCode = httpURLConnection.getResponseCode();
                String responseMessage = httpURLConnection.getResponseMessage();
                if (responseMessage != null) {
                    httpStatusCode = new HttpStatusCode(responseCode, responseMessage);
                } else {
                    HttpStatusCode.c.getClass();
                    HttpStatusCode httpStatusCode3 = (HttpStatusCode) HttpStatusCode.t.get(Integer.valueOf(responseCode));
                    if (httpStatusCode3 == null) {
                        httpStatusCode3 = new HttpStatusCode(responseCode, "Unknown Status Code");
                    }
                    httpStatusCode = httpStatusCode3;
                }
                HttpStatusCode httpStatusCode4 = httpStatusCode;
                coroutineContext.getClass();
                HttpStatusCode.c.getClass();
                if (cd1.i(Integer.valueOf(HttpStatusCode.j.a), Integer.valueOf(HttpStatusCode.f.a)).contains(Integer.valueOf(responseCode))) {
                    ByteReadChannel.a.getClass();
                    rawSourceChannel = ByteReadChannel.Companion.b;
                } else {
                    try {
                        InputStream inputStream = httpURLConnection.getInputStream();
                        if (inputStream != null) {
                            if (inputStream instanceof BufferedInputStream) {
                                bufferedInputStream = (BufferedInputStream) inputStream;
                                bufferedInputStream2 = bufferedInputStream;
                            } else {
                                bufferedInputStream2 = new BufferedInputStream(inputStream, 8192);
                            }
                        }
                    } catch (IOException unused) {
                        InputStream errorStream = httpURLConnection.getErrorStream();
                        if (errorStream != null) {
                            if (errorStream instanceof BufferedInputStream) {
                                bufferedInputStream = (BufferedInputStream) errorStream;
                            } else {
                                bufferedInputStream2 = new BufferedInputStream(errorStream, 8192);
                            }
                        }
                        if (bufferedInputStream2 != null) {
                            ByteBufferPoolKt.a.getClass();
                            rawSourceChannel = new RawSourceChannel(new sy4(bufferedInputStream2), coroutineContext);
                        } else {
                            ByteReadChannel.a.getClass();
                            rawSourceChannel = ByteReadChannel.Companion.b;
                        }
                    }
                    if (bufferedInputStream2 != null) {
                        ByteBufferPoolKt.a.getClass();
                        rawSourceChannel = new RawSourceChannel(new sy4(bufferedInputStream2), coroutineContext);
                    } else {
                        ByteReadChannel.a.getClass();
                        rawSourceChannel = ByteReadChannel.Companion.b;
                    }
                }
                Map<String, List<String>> headerFields = httpURLConnection.getHeaderFields();
                headerFields.getClass();
                LinkedHashMap linkedHashMap = new LinkedHashMap(t76.b(headerFields.size()));
                Iterator<T> it = headerFields.entrySet().iterator();
                while (it.hasNext()) {
                    Map.Entry entry = (Map.Entry) it.next();
                    String str = (String) entry.getKey();
                    if (str != null) {
                        Locale locale = Locale.getDefault();
                        locale.getClass();
                        lowerCase = str.toLowerCase(locale);
                        lowerCase.getClass();
                    } else {
                        lowerCase = "";
                    }
                    linkedHashMap.put(lowerCase, entry.getValue());
                }
                LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                for (Map.Entry entry2 : linkedHashMap.entrySet()) {
                    if (!StringsKt.V((CharSequence) entry2.getKey())) {
                        linkedHashMap2.put(entry2.getKey(), entry2.getValue());
                    }
                }
                HttpProtocolVersion.d.getClass();
                HttpProtocolVersion httpProtocolVersion = HttpProtocolVersion.f;
                HeadersImpl headersImpl = new HeadersImpl(linkedHashMap2, true);
                ResponseAdapter responseAdapter = (ResponseAdapter) httpRequestData.f.e(HttpRequestKt.a);
                if (responseAdapter != null) {
                    byteReadChannel = rawSourceChannel;
                    DefaultClientSSESession defaultClientSSESessionA = responseAdapter.a(httpRequestData, httpStatusCode4, headersImpl, byteReadChannel, outgoingContent, coroutineContext);
                    httpStatusCode2 = httpStatusCode4;
                    if (defaultClientSSESessionA != null) {
                        byteReadChannel2 = defaultClientSSESessionA;
                    }
                    return new HttpResponseData(httpStatusCode2, gMTDate, headersImpl, httpProtocolVersion, byteReadChannel2, coroutineContext);
                }
                byteReadChannel = rawSourceChannel;
                httpStatusCode2 = httpStatusCode4;
                byteReadChannel2 = byteReadChannel;
                return new HttpResponseData(httpStatusCode2, gMTDate, headersImpl, httpProtocolVersion, byteReadChannel2, coroutineContext);
            case 1:
                ImageView imageView = (ImageView) obj5;
                TextView textView = (TextView) obj3;
                iq4 iq4Var = (iq4) obj2;
                Drawable drawable = (Drawable) obj;
                int i4 = HallSecondChannelTabViewV2.f2368h;
                if (drawable == null) {
                    return Unit.a;
                }
                if (imageView.getTag() != obj4) {
                    return Unit.a;
                }
                textView.setVisibility(8);
                imageView.setVisibility(0);
                imageView.setImageDrawable(drawable);
                nu4.c(imageView, iq4Var.getIsItemSelect() ? null : ColorStateList.valueOf(ji1.g(R.color.rs_texticon_default_tertiary)));
                imageView.setBackground(null);
                return Unit.a;
            case 2:
                NewMyListDeleteView newMyListDeleteView = (NewMyListDeleteView) obj5;
                String str2 = (String) obj4;
                c cVar = (c) obj3;
                MyListBooksEditView myListBooksEditView = (MyListBooksEditView) obj2;
                v17 v17Var = (v17) obj;
                v17Var.getClass();
                v17Var.b = newMyListDeleteView.getContext().getString(Intrinsics.b(str2, "300") ? R.string.my_list_catch_up_remove_tips : R.string.my_list_reserved_remove_tips);
                v17Var.c = newMyListDeleteView.getContext().getString(R.string.cancel);
                v17Var.d = newMyListDeleteView.getContext().getString(R.string.remove);
                v17Var.g = new we(cVar, str2, 29, myListBooksEditView);
                return Unit.a;
            case 3:
                return VictorRoomDao_Impl.lambda$findInteractWatch$44((String) obj5, (String) obj4, (String) obj3, (String) obj2, (g29) obj);
            default:
                Context context = (Context) obj5;
                Ref$IntRef ref$IntRef = (Ref$IntRef) obj4;
                Ref$ObjectRef ref$ObjectRef = (Ref$ObjectRef) obj3;
                BrowserParams browserParams = (BrowserParams) obj2;
                String str3 = (String) obj;
                str3.getClass();
                if (str3.length() > 0) {
                    int i5 = RewardWebActivity.H;
                    AtomicLong atomicLong = com.newleaf.app.android.victor.webReward.c.a;
                    w34.A(com.newleaf.app.android.victor.webReward.c.b(context), new t3b(browserParams, str3));
                } else {
                    zy5 zy5Var = zy5.a;
                    zy5.a.e("reelshort", "url is empty");
                    ref$IntRef.element = 3;
                    ref$ObjectRef.element = "params error";
                }
                return Unit.a;
        }
    }

    public /* synthetic */ sk(Object obj, Object obj2, Object obj3, Object obj4, int i2) {
        this.a = i2;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
    }
}
