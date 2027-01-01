package retrofit2;

import defpackage.bt0;
import defpackage.cg6;
import defpackage.ex8;
import defpackage.ey0;
import defpackage.fx8;
import defpackage.fy0;
import defpackage.in8;
import defpackage.iy0;
import defpackage.j2b;
import defpackage.kx8;
import defpackage.lt0;
import defpackage.my3;
import defpackage.ou8;
import java.io.IOException;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
final class OkHttpCall<T> implements Call<T> {
    private final Object[] args;
    private final ey0 callFactory;
    private volatile boolean canceled;
    private Throwable creationFailure;
    private boolean executed;
    private fy0 rawCall;
    private final RequestFactory requestFactory;
    private final Converter<kx8, T> responseConverter;

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    /* JADX INFO: loaded from: classes9.dex */
    public static final class ExceptionCatchingResponseBody extends kx8 {
        private final kx8 delegate;
        private final lt0 delegateSource;
        IOException thrownException;

        public ExceptionCatchingResponseBody(kx8 kx8Var) {
            this.delegate = kx8Var;
            this.delegateSource = new in8(new my3(kx8Var.getSource()) { // from class: retrofit2.OkHttpCall.ExceptionCatchingResponseBody.1
                @Override // defpackage.my3, defpackage.fq9
                public long read(bt0 bt0Var, long j) throws IOException {
                    try {
                        return super.read(bt0Var, j);
                    } catch (IOException e) {
                        ExceptionCatchingResponseBody.this.thrownException = e;
                        throw e;
                    }
                }
            });
        }

        @Override // defpackage.kx8, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            this.delegate.close();
        }

        @Override // defpackage.kx8
        /* JADX INFO: renamed from: contentLength */
        public long getContentLength() {
            return this.delegate.getContentLength();
        }

        @Override // defpackage.kx8
        public cg6 contentType() {
            return this.delegate.contentType();
        }

        @Override // defpackage.kx8
        /* JADX INFO: renamed from: source */
        public lt0 getSource() {
            return this.delegateSource;
        }

        public void throwIfCaught() throws IOException {
            IOException iOException = this.thrownException;
            if (iOException != null) {
                throw iOException;
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    /* JADX INFO: loaded from: classes9.dex */
    public static final class NoContentResponseBody extends kx8 {
        private final long contentLength;
        private final cg6 contentType;

        public NoContentResponseBody(cg6 cg6Var, long j) {
            this.contentType = cg6Var;
            this.contentLength = j;
        }

        @Override // defpackage.kx8
        /* JADX INFO: renamed from: contentLength */
        public long getContentLength() {
            return this.contentLength;
        }

        @Override // defpackage.kx8
        public cg6 contentType() {
            return this.contentType;
        }

        @Override // defpackage.kx8
        /* JADX INFO: renamed from: source */
        public lt0 getSource() {
            throw new IllegalStateException("Cannot read raw response body of a converted body.");
        }
    }

    public OkHttpCall(RequestFactory requestFactory, Object[] objArr, ey0 ey0Var, Converter<kx8, T> converter) {
        this.requestFactory = requestFactory;
        this.args = objArr;
        this.callFactory = ey0Var;
        this.responseConverter = converter;
    }

    private fy0 createRawCall() throws IOException {
        fy0 fy0VarA = this.callFactory.a(this.requestFactory.create(this.args));
        if (fy0VarA != null) {
            return fy0VarA;
        }
        j2b.o("Call.Factory returned null.");
        return null;
    }

    @Override // retrofit2.Call
    public void cancel() {
        fy0 fy0Var;
        this.canceled = true;
        synchronized (this) {
            fy0Var = this.rawCall;
        }
        if (fy0Var != null) {
            fy0Var.cancel();
        }
    }

    @Override // retrofit2.Call
    public OkHttpCall<T> clone() {
        return new OkHttpCall<>(this.requestFactory, this.args, this.callFactory, this.responseConverter);
    }

    @Override // retrofit2.Call
    public void enqueue(final Callback<T> callback) {
        fy0 fy0Var;
        Throwable th;
        Objects.requireNonNull(callback, "callback == null");
        synchronized (this) {
            try {
                if (this.executed) {
                    throw new IllegalStateException("Already executed.");
                }
                this.executed = true;
                fy0Var = this.rawCall;
                th = this.creationFailure;
                if (fy0Var == null && th == null) {
                    try {
                        fy0 fy0VarCreateRawCall = createRawCall();
                        this.rawCall = fy0VarCreateRawCall;
                        fy0Var = fy0VarCreateRawCall;
                    } catch (Throwable th2) {
                        th = th2;
                        Utils.throwIfFatal(th);
                        this.creationFailure = th;
                    }
                }
            } catch (Throwable th3) {
                throw th3;
            }
        }
        if (th != null) {
            callback.onFailure(this, th);
            return;
        }
        if (this.canceled) {
            fy0Var.cancel();
        }
        fy0Var.enqueue(new iy0() { // from class: retrofit2.OkHttpCall.1
            private void callFailure(Throwable th4) {
                try {
                    callback.onFailure(OkHttpCall.this, th4);
                } catch (Throwable th5) {
                    Utils.throwIfFatal(th5);
                    th5.printStackTrace();
                }
            }

            @Override // defpackage.iy0
            public void onFailure(fy0 fy0Var2, IOException iOException) {
                callFailure(iOException);
            }

            @Override // defpackage.iy0
            public void onResponse(fy0 fy0Var2, fx8 fx8Var) {
                try {
                    try {
                        callback.onResponse(OkHttpCall.this, OkHttpCall.this.parseResponse(fx8Var));
                    } catch (Throwable th4) {
                        Utils.throwIfFatal(th4);
                        th4.printStackTrace();
                    }
                } catch (Throwable th5) {
                    Utils.throwIfFatal(th5);
                    callFailure(th5);
                }
            }
        });
    }

    @Override // retrofit2.Call
    public Response<T> execute() throws IOException {
        fy0 fy0VarCreateRawCall;
        synchronized (this) {
            try {
                if (this.executed) {
                    throw new IllegalStateException("Already executed.");
                }
                this.executed = true;
                Throwable th = this.creationFailure;
                if (th != null) {
                    if (th instanceof IOException) {
                        throw ((IOException) th);
                    }
                    if (th instanceof RuntimeException) {
                        throw ((RuntimeException) th);
                    }
                    throw ((Error) th);
                }
                fy0VarCreateRawCall = this.rawCall;
                if (fy0VarCreateRawCall == null) {
                    try {
                        fy0VarCreateRawCall = createRawCall();
                        this.rawCall = fy0VarCreateRawCall;
                    } catch (IOException | Error | RuntimeException e) {
                        Utils.throwIfFatal(e);
                        this.creationFailure = e;
                        throw e;
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        if (this.canceled) {
            fy0VarCreateRawCall.cancel();
        }
        return parseResponse(fy0VarCreateRawCall.execute());
    }

    @Override // retrofit2.Call
    public boolean isCanceled() {
        boolean z = true;
        if (this.canceled) {
            return true;
        }
        synchronized (this) {
            try {
                fy0 fy0Var = this.rawCall;
                if (fy0Var == null || !fy0Var.getCanceled()) {
                    z = false;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return z;
    }

    @Override // retrofit2.Call
    public synchronized boolean isExecuted() {
        return this.executed;
    }

    public Response<T> parseResponse(fx8 fx8Var) throws IOException {
        kx8 kx8VarD = fx8Var.d();
        ex8 ex8VarY = fx8Var.Y();
        ex8VarY.b(new NoContentResponseBody(kx8VarD.contentType(), kx8VarD.getContentLength()));
        fx8 fx8VarC = ex8VarY.c();
        int iM = fx8VarC.m();
        if (iM < 200 || iM >= 300) {
            try {
                return Response.error(Utils.buffer(kx8VarD), fx8VarC);
            } finally {
                kx8VarD.close();
            }
        }
        if (iM == 204 || iM == 205) {
            kx8VarD.close();
            return Response.success((Object) null, fx8VarC);
        }
        ExceptionCatchingResponseBody exceptionCatchingResponseBody = new ExceptionCatchingResponseBody(kx8VarD);
        try {
            return Response.success(this.responseConverter.convert(exceptionCatchingResponseBody), fx8VarC);
        } catch (RuntimeException e) {
            exceptionCatchingResponseBody.throwIfCaught();
            throw e;
        }
    }

    @Override // retrofit2.Call
    public synchronized ou8 request() {
        fy0 fy0Var = this.rawCall;
        if (fy0Var != null) {
            return fy0Var.request();
        }
        Throwable th = this.creationFailure;
        if (th != null) {
            if (th instanceof IOException) {
                throw new RuntimeException("Unable to create request.", th);
            }
            if (th instanceof RuntimeException) {
                throw ((RuntimeException) th);
            }
            throw ((Error) th);
        }
        try {
            fy0 fy0VarCreateRawCall = createRawCall();
            this.rawCall = fy0VarCreateRawCall;
            return fy0VarCreateRawCall.request();
        } catch (IOException e) {
            this.creationFailure = e;
            throw new RuntimeException("Unable to create request.", e);
        } catch (Error e2) {
            e = e2;
            Utils.throwIfFatal(e);
            this.creationFailure = e;
            throw e;
        } catch (RuntimeException e3) {
            e = e3;
            Utils.throwIfFatal(e);
            this.creationFailure = e;
            throw e;
        }
    }
}
