package com.google.api.client.googleapis.auth.oauth2;

import defpackage.vea;
import defpackage.vj5;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.Socket;
import java.util.LinkedList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
@Deprecated
public class CloudShellCredential extends GoogleCredential {
    private static final int ACCESS_TOKEN_INDEX = 2;
    protected static final String GET_AUTH_TOKEN_REQUEST = "2\n[]";
    private static final int READ_TIMEOUT_MS = 5000;
    private final int authPort;
    private final vj5 jsonFactory;

    public CloudShellCredential(int i2, vj5 vj5Var) {
        this.authPort = i2;
        this.jsonFactory = vj5Var;
    }

    @Override // com.google.api.client.googleapis.auth.oauth2.GoogleCredential, defpackage.hw1
    public vea executeRefreshToken() throws IOException {
        Socket socket = new Socket("localhost", getAuthPort());
        socket.setSoTimeout(5000);
        vea veaVar = new vea();
        try {
            new PrintWriter(socket.getOutputStream(), true).println(GET_AUTH_TOKEN_REQUEST);
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(socket.getInputStream()));
            bufferedReader.readLine();
            veaVar.setAccessToken(((List) this.jsonFactory.createJsonParser(bufferedReader).parseArray(LinkedList.class, Object.class)).get(2).toString());
            return veaVar;
        } finally {
            socket.close();
        }
    }

    public int getAuthPort() {
        return this.authPort;
    }
}
