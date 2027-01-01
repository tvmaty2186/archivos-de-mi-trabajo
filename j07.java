package defpackage;

import android.os.Handler;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.alibaba.sdk.android.oss.common.utils.HttpHeaders;
import io.bidmachine.core.NetworkRequest$Method;
import io.bidmachine.core.NetworkRequest$State;
import java.io.BufferedOutputStream;
import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public abstract class j07 {

    @NonNull
    private static final h8a TASK_MANAGER = new x07();

    @Nullable
    private yz6 callback;

    @Nullable
    private zz6 cancelCallback;

    @Nullable
    private ArrayList<e07> contentEncoders;

    @Nullable
    private URLConnection currentConnection;
    private NetworkRequest$State currentState = NetworkRequest$State.Idle;

    @Nullable
    private d07 dataBinder;

    @Nullable
    private ArrayList<e07> dataEncoders;

    @Nullable
    private Object errorResult;

    @NonNull
    private final NetworkRequest$Method method;

    @Nullable
    private final String path;

    @Nullable
    private final Object requestData;

    @Nullable
    private Object requestResult;

    public j07(NetworkRequest$Method networkRequest$Method, String str, Object obj) {
        this.method = networkRequest$Method;
        this.path = str;
        this.requestData = obj;
    }

    /* JADX WARN: Code duplicated, block: B:89:0x0148  */
    /* JADX WARN: Undo finally extract visitor
    java.lang.NullPointerException: Cannot invoke "Object.hashCode()" because "this.second" is null
    	at jadx.core.utils.Pair.hashCode(Pair.java:35)
    	at java.base/java.util.HashMap.hash(HashMap.java:338)
    	at java.base/java.util.HashMap.getNode(HashMap.java:576)
    	at java.base/java.util.HashMap.containsKey(HashMap.java:602)
    	at jadx.core.dex.visitors.finaly.traverser.state.TraverserGlobalCommonState.hasBlocksBeenCached(TraverserGlobalCommonState.java:35)
    	at jadx.core.dex.visitors.finaly.traverser.handlers.MergePathActivePathTraverserHandler.handle(MergePathActivePathTraverserHandler.java:174)
    	at jadx.core.dex.visitors.finaly.traverser.handlers.AbstractActivePathTraverserHandler.process(AbstractActivePathTraverserHandler.java:19)
    	at jadx.core.dex.visitors.finaly.traverser.TraverserController.processHandlerImplementations(TraverserController.java:43)
    	at jadx.core.dex.visitors.finaly.traverser.TraverserController.advance(TraverserController.java:156)
    	at jadx.core.dex.visitors.finaly.traverser.TraverserController.process(TraverserController.java:79)
    	at jadx.core.dex.visitors.finaly.traverser.handlers.MergePathActivePathTraverserHandler.handle(MergePathActivePathTraverserHandler.java:158)
    	at jadx.core.dex.visitors.finaly.traverser.handlers.AbstractActivePathTraverserHandler.process(AbstractActivePathTraverserHandler.java:19)
    	at jadx.core.dex.visitors.finaly.traverser.TraverserController.processHandlerImplementations(TraverserController.java:43)
    	at jadx.core.dex.visitors.finaly.traverser.TraverserController.advance(TraverserController.java:156)
    	at jadx.core.dex.visitors.finaly.traverser.TraverserController.process(TraverserController.java:79)
    	at jadx.core.dex.visitors.finaly.MarkFinallyVisitor.findCommonInsns(MarkFinallyVisitor.java:404)
    	at jadx.core.dex.visitors.finaly.MarkFinallyVisitor.extractFinally(MarkFinallyVisitor.java:284)
    	at jadx.core.dex.visitors.finaly.MarkFinallyVisitor.processTryBlock(MarkFinallyVisitor.java:202)
    	at jadx.core.dex.visitors.finaly.MarkFinallyVisitor.visit(MarkFinallyVisitor.java:135)
     */
    public static void access$100(j07 j07Var) {
        URLConnection uRLConnection;
        NetworkRequest$State networkRequest$State;
        URL url;
        InputStream inputStream;
        Throwable th;
        InputStream inputStream2;
        ByteArrayOutputStream byteArrayOutputStream;
        d07 d07Var;
        BufferedOutputStream bufferedOutputStream;
        j07Var.getClass();
        j07Var.currentState = NetworkRequest$State.Running;
        try {
            if (j07Var.path != null) {
                url = new URL(j07Var.getBaseUrl() + "/" + j07Var.path);
            } else {
                url = new URL(j07Var.getBaseUrl());
            }
            URLConnection uRLConnectionOpenConnection = url.openConnection();
            try {
                j07Var.currentConnection = uRLConnectionOpenConnection;
                j07Var.method.apply(uRLConnectionOpenConnection);
                j07Var.prepareRequestParams(uRLConnectionOpenConnection);
                byte[] bArrObtainRequestData = j07Var.obtainRequestData(uRLConnectionOpenConnection);
                if (bArrObtainRequestData != null) {
                    byte[] bArrEncodeRequestData = j07Var.encodeRequestData(uRLConnectionOpenConnection, bArrObtainRequestData);
                    uRLConnectionOpenConnection.setDoOutput(true);
                    try {
                        bufferedOutputStream = new BufferedOutputStream(uRLConnectionOpenConnection.getOutputStream());
                        try {
                            bufferedOutputStream.write(bArrEncodeRequestData);
                            rya.d(bufferedOutputStream);
                            rya.a(bufferedOutputStream);
                        } catch (Throwable th2) {
                            th = th2;
                            rya.d(bufferedOutputStream);
                            rya.a(bufferedOutputStream);
                            throw th;
                        }
                    } catch (Throwable th3) {
                        th = th3;
                        bufferedOutputStream = null;
                    }
                }
                try {
                    int responseCode = uRLConnectionOpenConnection instanceof HttpURLConnection ? ((HttpURLConnection) uRLConnectionOpenConnection).getResponseCode() : -1;
                    if (j07Var.isCanceled()) {
                        Handler handler = rya.a;
                        if (uRLConnectionOpenConnection instanceof HttpURLConnection) {
                            ((HttpURLConnection) uRLConnectionOpenConnection).disconnect();
                        }
                        j07Var.currentConnection = null;
                        if (j07Var.isCanceled()) {
                            return;
                        }
                        j07Var.currentState = j07Var.errorResult == null ? NetworkRequest$State.Success : NetworkRequest$State.Fail;
                        return;
                    }
                    if (responseCode != 200) {
                        j07Var.errorResult = j07Var.obtainError(uRLConnectionOpenConnection, responseCode);
                        inputStream2 = null;
                        byteArrayOutputStream = null;
                    } else {
                        inputStream2 = uRLConnectionOpenConnection.getInputStream();
                        try {
                            byteArrayOutputStream = new ByteArrayOutputStream();
                            try {
                                byte[] bArr = new byte[1024];
                                while (true) {
                                    int i2 = inputStream2.read(bArr);
                                    if (i2 == -1) {
                                        break;
                                    } else {
                                        byteArrayOutputStream.write(bArr, 0, i2);
                                    }
                                }
                                byte[] byteArray = byteArrayOutputStream.toByteArray();
                                if (byteArray != null) {
                                    byteArray = j07Var.decodeResponseData(uRLConnectionOpenConnection, byteArray);
                                }
                                if (byteArray != null && byteArray.length > 0 && (d07Var = j07Var.dataBinder) != null) {
                                    Object objCreateSuccessResult = d07Var.createSuccessResult(j07Var, uRLConnectionOpenConnection, byteArray);
                                    j07Var.requestResult = objCreateSuccessResult;
                                    if (objCreateSuccessResult == null) {
                                        j07Var.errorResult = j07Var.dataBinder.createFailResult(j07Var, uRLConnectionOpenConnection, byteArray);
                                    }
                                }
                            } catch (Throwable th4) {
                                th = th4;
                                rya.d(byteArrayOutputStream);
                                rya.a(byteArrayOutputStream);
                                rya.a(inputStream2);
                                throw th;
                            }
                        } catch (Throwable th5) {
                            inputStream = inputStream2;
                            th = th5;
                            InputStream inputStream3 = inputStream;
                            th = th;
                            inputStream2 = inputStream3;
                            byteArrayOutputStream = null;
                            rya.d(byteArrayOutputStream);
                            rya.a(byteArrayOutputStream);
                            rya.a(inputStream2);
                            throw th;
                        }
                    }
                    rya.d(byteArrayOutputStream);
                    rya.a(byteArrayOutputStream);
                    rya.a(inputStream2);
                    if (uRLConnectionOpenConnection instanceof HttpURLConnection) {
                        ((HttpURLConnection) uRLConnectionOpenConnection).disconnect();
                    }
                    j07Var.currentConnection = null;
                    if (j07Var.isCanceled()) {
                        return;
                    }
                    if (j07Var.errorResult == null) {
                        networkRequest$State = NetworkRequest$State.Success;
                    } else {
                        networkRequest$State = NetworkRequest$State.Fail;
                    }
                    j07Var.currentState = networkRequest$State;
                } catch (Throwable th6) {
                    th = th6;
                    inputStream = null;
                }
            } catch (Throwable th7) {
                uRLConnection = uRLConnectionOpenConnection;
                th = th7;
                try {
                    az5.i(th);
                    j07Var.errorResult = j07Var.obtainError(uRLConnection, th);
                    if (uRLConnection instanceof HttpURLConnection) {
                        ((HttpURLConnection) uRLConnection).disconnect();
                    }
                    j07Var.currentConnection = null;
                    if (j07Var.isCanceled()) {
                        return;
                    }
                    if (j07Var.errorResult == null) {
                        networkRequest$State = NetworkRequest$State.Success;
                    }
                    j07Var.currentState = networkRequest$State;
                } catch (Throwable th8) {
                    if (uRLConnection instanceof HttpURLConnection) {
                        ((HttpURLConnection) uRLConnection).disconnect();
                    }
                    j07Var.currentConnection = null;
                    if (!j07Var.isCanceled()) {
                        j07Var.currentState = j07Var.errorResult == null ? NetworkRequest$State.Success : NetworkRequest$State.Fail;
                    }
                    throw th8;
                }
            }
        } catch (Throwable th9) {
            th = th9;
            uRLConnection = null;
        }
    }

    public void addContentEncoder(e07 e07Var) {
        if (this.contentEncoders == null) {
            this.contentEncoders = new ArrayList<>();
        }
        this.contentEncoders.add(e07Var);
    }

    public void addDataEncoder(e07 e07Var) {
        if (this.dataEncoders == null) {
            this.dataEncoders = new ArrayList<>();
        }
        this.dataEncoders.add(e07Var);
    }

    public void cancel() {
        this.currentState = NetworkRequest$State.Canceled;
        zz6 zz6Var = this.cancelCallback;
        if (zz6Var != null) {
            zz6Var.onCanceled();
        }
    }

    public byte[] decodeResponseData(URLConnection uRLConnection, byte[] bArr) throws Exception {
        ArrayList<e07> arrayList = this.contentEncoders;
        int i2 = 0;
        if (arrayList != null) {
            int size = arrayList.size();
            int i3 = 0;
            while (i3 < size) {
                e07 e07Var = arrayList.get(i3);
                i3++;
                bArr = e07Var.a(uRLConnection, bArr);
            }
        }
        ArrayList<e07> arrayList2 = this.dataEncoders;
        if (arrayList2 != null) {
            int size2 = arrayList2.size();
            while (i2 < size2) {
                e07 e07Var2 = arrayList2.get(i2);
                i2++;
                bArr = e07Var2.a(uRLConnection, bArr);
            }
        }
        return bArr;
    }

    public byte[] encodeRequestData(URLConnection uRLConnection, byte[] bArr) throws Exception {
        ArrayList<e07> arrayList = this.dataEncoders;
        int i2 = 0;
        if (arrayList != null) {
            int size = arrayList.size();
            int i3 = 0;
            while (i3 < size) {
                e07 e07Var = arrayList.get(i3);
                i3++;
                e07 e07Var2 = e07Var;
                ((a07) e07Var2).getClass();
                uRLConnection.setRequestProperty("Accept-Encoding", "gzip");
                uRLConnection.setRequestProperty(HttpHeaders.CONTENT_ENCODING, "gzip");
                bArr = e07Var2.b(bArr);
            }
        }
        ArrayList<e07> arrayList2 = this.contentEncoders;
        if (arrayList2 != null) {
            int size2 = arrayList2.size();
            while (i2 < size2) {
                e07 e07Var3 = arrayList2.get(i2);
                i2++;
                e07 e07Var4 = e07Var3;
                ((a07) e07Var4).getClass();
                uRLConnection.setRequestProperty("Accept-Encoding", "gzip");
                uRLConnection.setRequestProperty(HttpHeaders.CONTENT_ENCODING, "gzip");
                bArr = e07Var4.b(bArr);
            }
        }
        return bArr;
    }

    public abstract String getBaseUrl();

    @NonNull
    public NetworkRequest$Method getMethod() {
        return this.method;
    }

    @Nullable
    public String getPath() {
        return this.path;
    }

    public boolean isCanceled() {
        return this.currentState == NetworkRequest$State.Canceled;
    }

    public abstract Object obtainError(URLConnection uRLConnection, int i2);

    public abstract Object obtainError(URLConnection uRLConnection, Throwable th);

    public byte[] obtainRequestData(URLConnection uRLConnection) throws Exception {
        d07 d07Var = this.dataBinder;
        if (d07Var == null) {
            return null;
        }
        d07Var.prepareRequest(this, uRLConnection);
        this.dataBinder.prepareHeaders(this, uRLConnection);
        return this.dataBinder.obtainData(this, uRLConnection, this.requestData);
    }

    public abstract void prepareRequestParams(URLConnection uRLConnection);

    public void request(@NonNull h8a h8aVar) {
        try {
            h8aVar.execute(new gi5(this, 11));
        } catch (Throwable th) {
            az5.i(th);
            yz6 yz6Var = this.callback;
            if (yz6Var != null) {
                yz6Var.o(obtainError((URLConnection) null, th));
            }
        }
    }

    public void setCallback(@Nullable yz6 yz6Var) {
        this.callback = yz6Var;
    }

    public void setCancelCallback(@Nullable zz6 zz6Var) {
        this.cancelCallback = zz6Var;
    }

    public void setDataBinder(@Nullable d07 d07Var) {
        this.dataBinder = d07Var;
    }

    public void request() {
        request(TASK_MANAGER);
    }
}
