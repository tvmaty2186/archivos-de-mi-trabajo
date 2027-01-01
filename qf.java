package defpackage;

import android.view.View;
import android.widget.TextView;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.player.view.PlayerContainerView2;
import io.bidmachine.BidMachine;
import io.bidmachine.BidMachineFetcher;
import io.bidmachine.UrlProvider;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class qf implements kq5, iv2, qea {
    public final /* synthetic */ int a;
    public final /* synthetic */ String b;

    public /* synthetic */ qf(String str, int i2) {
        this.a = i2;
        this.b = str;
    }

    @Override // defpackage.qea
    public void c(View view) {
        int i2 = this.a;
        String str = this.b;
        switch (i2) {
            case 11:
                int i3 = PlayerContainerView2.m0;
                TextView textView = (TextView) view.findViewById(R.id.tv_content);
                if (textView != null) {
                    textView.setText(str);
                }
                if (textView != null) {
                    w34.J(textView, new String[]{"#F0BB86", "#FFF5DA"}, 0);
                }
                break;
            case 12:
                ((TextView) view.findViewById(android.R.id.message)).setText(str);
                break;
            default:
                ((TextView) view.findViewById(android.R.id.message)).setText(str);
                break;
        }
    }

    @Override // defpackage.kq5
    public Object get() {
        int i2 = this.a;
        String str = this.b;
        switch (i2) {
            case 0:
                str.getClass();
                return "Incorrect gradient type parameter - ".concat(str);
            case 1:
                str.getClass();
                return "Incorrect gradient direction parameter - ".concat(str);
            case 2:
                return BidMachine.lambda$initialize$0(str);
            case 3:
                return BidMachine.lambda$getBidToken$17(str);
            case 4:
                return BidMachine.lambda$setEndpoint$1(str);
            case 5:
                return BidMachine.lambda$setUSPrivacyString$11(str);
            case 6:
                return BidMachineFetcher.lambda$release$1(str);
            case 7:
            case 8:
            case 9:
            case 11:
            case 12:
            case 13:
            default:
                return yz0.h("Network (", str, ") load fail!");
            case 10:
                return jl5.h("Initialization error: ", str);
            case 14:
                return UrlProvider.lambda$setEndpoint$0(str);
            case 15:
                return "Animation duration don't found - ".concat(str);
            case 16:
                str.getClass();
                return "Not found animation effect name - ".concat(str);
            case 17:
                return "Unsupported animation effect - ".concat(str);
            case 18:
                return jl5.h("BidTokenId from bidPayload - ", str);
            case 19:
                return jl5.h("BidToken is null by bidTokenId - ", str);
            case 20:
                return yz0.h("Network (", str, ") adUnit register fail: format not provided");
            case 21:
                return yz0.h("Network (", str, ") adUnit register fail: format not provided");
            case 22:
                return yz0.h("Network (", str, ") load fail!");
        }
    }

    @Override // defpackage.iv2
    public boolean i(final File file) {
        int i2 = this.a;
        String str = this.b;
        switch (i2) {
            case 7:
                file.getClass();
                q21 q21Var = q21.a;
                final String strD = q21.d(str);
                mu8 mu8Var = new mu8();
                strD.getClass();
                mu8Var.h(strD);
                mu8Var.d();
                ou8 ou8VarB = mu8Var.b();
                uw8 uw8Var = new uw8(10, 15, 15, 17);
                jd7 jd7Var = ow8.a;
                final int i3 = 0;
                return ((Boolean) ow8.b(ou8VarB, uw8Var, new Function1(file, strD, i3) { // from class: lg1
                    public final /* synthetic */ int a;
                    public final /* synthetic */ File b;

                    {
                        this.a = i3;
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) throws IOException {
                        lt0 lt0VarSource;
                        lt0 lt0VarSource2;
                        lt0 lt0VarSource3;
                        int i4 = this.a;
                        InputStream inputStream = null;
                        boolean z = false;
                        File file2 = this.b;
                        fx8 fx8Var = (fx8) obj;
                        switch (i4) {
                            case 0:
                                fx8Var.getClass();
                                if (fx8Var.s()) {
                                    kx8 kx8Var = fx8Var.g;
                                    if (kx8Var != null && (lt0VarSource = kx8Var.source()) != null) {
                                        lt0 lt0Var = lt0VarSource;
                                        try {
                                            lt0 lt0Var2 = lt0Var;
                                            file2.getClass();
                                            y00 y00VarR = sa2.R(file2);
                                            try {
                                                lt0Var2.q0(y00VarR);
                                                y00VarR.close();
                                                lt0Var.close();
                                            } catch (Throwable th) {
                                                try {
                                                    throw th;
                                                } catch (Throwable th2) {
                                                    l8c.b(y00VarR, th);
                                                    throw th2;
                                                }
                                            }
                                        } catch (Throwable th3) {
                                            try {
                                                throw th3;
                                            } catch (Throwable th4) {
                                                l8c.b(lt0Var, th3);
                                                throw th4;
                                            }
                                        }
                                    }
                                    z = true;
                                }
                                return Boolean.valueOf(z);
                            case 1:
                                fx8Var.getClass();
                                if (fx8Var.s()) {
                                    kx8 kx8Var2 = fx8Var.g;
                                    if (kx8Var2 != null && (lt0VarSource2 = kx8Var2.source()) != null) {
                                        inputStream = lt0VarSource2.inputStream();
                                    }
                                    ex0.i(new FileOutputStream(file2), inputStream);
                                    z = true;
                                }
                                return Boolean.valueOf(z);
                            default:
                                fx8Var.getClass();
                                if (fx8Var.d == 200) {
                                    kx8 kx8Var3 = fx8Var.g;
                                    if (kx8Var3 != null && (lt0VarSource3 = kx8Var3.source()) != null) {
                                        inputStream = lt0VarSource3.inputStream();
                                    }
                                    ex0.i(new FileOutputStream(file2), inputStream);
                                    z = true;
                                }
                                return Boolean.valueOf(z);
                        }
                    }
                }, 4)).booleanValue();
            case 8:
                file.getClass();
                q21 q21Var2 = q21.a;
                final String strD2 = q21.d(str);
                mu8 mu8Var2 = new mu8();
                strD2.getClass();
                mu8Var2.h(strD2);
                mu8Var2.d();
                ou8 ou8VarB2 = mu8Var2.b();
                jd7 jd7Var2 = ow8.a;
                final int i4 = 1;
                return ((Boolean) ow8.b(ou8VarB2, null, new Function1(file, strD2, i4) { // from class: lg1
                    public final /* synthetic */ int a;
                    public final /* synthetic */ File b;

                    {
                        this.a = i4;
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) throws IOException {
                        lt0 lt0VarSource;
                        lt0 lt0VarSource2;
                        lt0 lt0VarSource3;
                        int i5 = this.a;
                        InputStream inputStream = null;
                        boolean z = false;
                        File file2 = this.b;
                        fx8 fx8Var = (fx8) obj;
                        switch (i5) {
                            case 0:
                                fx8Var.getClass();
                                if (fx8Var.s()) {
                                    kx8 kx8Var = fx8Var.g;
                                    if (kx8Var != null && (lt0VarSource = kx8Var.source()) != null) {
                                        lt0 lt0Var = lt0VarSource;
                                        try {
                                            lt0 lt0Var2 = lt0Var;
                                            file2.getClass();
                                            y00 y00VarR = sa2.R(file2);
                                            try {
                                                lt0Var2.q0(y00VarR);
                                                y00VarR.close();
                                                lt0Var.close();
                                            } catch (Throwable th) {
                                                try {
                                                    throw th;
                                                } catch (Throwable th2) {
                                                    l8c.b(y00VarR, th);
                                                    throw th2;
                                                }
                                            }
                                        } catch (Throwable th3) {
                                            try {
                                                throw th3;
                                            } catch (Throwable th4) {
                                                l8c.b(lt0Var, th3);
                                                throw th4;
                                            }
                                        }
                                    }
                                    z = true;
                                }
                                return Boolean.valueOf(z);
                            case 1:
                                fx8Var.getClass();
                                if (fx8Var.s()) {
                                    kx8 kx8Var2 = fx8Var.g;
                                    if (kx8Var2 != null && (lt0VarSource2 = kx8Var2.source()) != null) {
                                        inputStream = lt0VarSource2.inputStream();
                                    }
                                    ex0.i(new FileOutputStream(file2), inputStream);
                                    z = true;
                                }
                                return Boolean.valueOf(z);
                            default:
                                fx8Var.getClass();
                                if (fx8Var.d == 200) {
                                    kx8 kx8Var3 = fx8Var.g;
                                    if (kx8Var3 != null && (lt0VarSource3 = kx8Var3.source()) != null) {
                                        inputStream = lt0VarSource3.inputStream();
                                    }
                                    ex0.i(new FileOutputStream(file2), inputStream);
                                    z = true;
                                }
                                return Boolean.valueOf(z);
                        }
                    }
                }, 6)).booleanValue();
            default:
                file.getClass();
                q21 q21Var3 = q21.a;
                final String strD3 = q21.d(str);
                mu8 mu8Var3 = new mu8();
                strD3.getClass();
                mu8Var3.h(strD3);
                mu8Var3.d();
                ou8 ou8VarB3 = mu8Var3.b();
                jd7 jd7Var3 = ow8.a;
                final int i5 = 2;
                return ((Boolean) ow8.b(ou8VarB3, null, new Function1(file, strD3, i5) { // from class: lg1
                    public final /* synthetic */ int a;
                    public final /* synthetic */ File b;

                    {
                        this.a = i5;
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) throws IOException {
                        lt0 lt0VarSource;
                        lt0 lt0VarSource2;
                        lt0 lt0VarSource3;
                        int i6 = this.a;
                        InputStream inputStream = null;
                        boolean z = false;
                        File file2 = this.b;
                        fx8 fx8Var = (fx8) obj;
                        switch (i6) {
                            case 0:
                                fx8Var.getClass();
                                if (fx8Var.s()) {
                                    kx8 kx8Var = fx8Var.g;
                                    if (kx8Var != null && (lt0VarSource = kx8Var.source()) != null) {
                                        lt0 lt0Var = lt0VarSource;
                                        try {
                                            lt0 lt0Var2 = lt0Var;
                                            file2.getClass();
                                            y00 y00VarR = sa2.R(file2);
                                            try {
                                                lt0Var2.q0(y00VarR);
                                                y00VarR.close();
                                                lt0Var.close();
                                            } catch (Throwable th) {
                                                try {
                                                    throw th;
                                                } catch (Throwable th2) {
                                                    l8c.b(y00VarR, th);
                                                    throw th2;
                                                }
                                            }
                                        } catch (Throwable th3) {
                                            try {
                                                throw th3;
                                            } catch (Throwable th4) {
                                                l8c.b(lt0Var, th3);
                                                throw th4;
                                            }
                                        }
                                    }
                                    z = true;
                                }
                                return Boolean.valueOf(z);
                            case 1:
                                fx8Var.getClass();
                                if (fx8Var.s()) {
                                    kx8 kx8Var2 = fx8Var.g;
                                    if (kx8Var2 != null && (lt0VarSource2 = kx8Var2.source()) != null) {
                                        inputStream = lt0VarSource2.inputStream();
                                    }
                                    ex0.i(new FileOutputStream(file2), inputStream);
                                    z = true;
                                }
                                return Boolean.valueOf(z);
                            default:
                                fx8Var.getClass();
                                if (fx8Var.d == 200) {
                                    kx8 kx8Var3 = fx8Var.g;
                                    if (kx8Var3 != null && (lt0VarSource3 = kx8Var3.source()) != null) {
                                        inputStream = lt0VarSource3.inputStream();
                                    }
                                    ex0.i(new FileOutputStream(file2), inputStream);
                                    z = true;
                                }
                                return Boolean.valueOf(z);
                        }
                    }
                }, 6)).booleanValue();
        }
    }
}
