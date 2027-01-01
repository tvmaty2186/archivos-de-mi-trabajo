package com.google.api.client.googleapis.auth.oauth2;

import defpackage.dk5;
import defpackage.ho3;
import defpackage.ij6;
import defpackage.jl5;
import defpackage.jm4;
import defpackage.k74;
import defpackage.om4;
import defpackage.sm4;
import defpackage.vea;
import defpackage.vj5;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.security.AccessControlException;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
class DefaultCredentialProvider extends SystemEnvironmentProvider {
    static final String APP_ENGINE_CREDENTIAL_CLASS = "com.google.api.client.googleapis.extensions.appengine.auth.oauth2.AppIdentityCredential$AppEngineCredentialWrapper";
    static final String CLOUDSDK_CONFIG_DIRECTORY = "gcloud";
    static final String CLOUD_SHELL_ENV_VAR = "DEVSHELL_CLIENT_PORT";
    static final String CREDENTIAL_ENV_VAR = "GOOGLE_APPLICATION_CREDENTIALS";
    static final String HELP_PERMALINK = "https://developers.google.com/accounts/docs/application-default-credentials";
    static final String WELL_KNOWN_CREDENTIALS_FILE = "application_default_credentials.json";
    private GoogleCredential cachedCredential = null;
    private Environment detectedEnvironment = null;

    /* JADX INFO: renamed from: com.google.api.client.googleapis.auth.oauth2.DefaultCredentialProvider$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$google$api$client$googleapis$auth$oauth2$DefaultCredentialProvider$Environment;

        static {
            int[] iArr = new int[Environment.values().length];
            $SwitchMap$com$google$api$client$googleapis$auth$oauth2$DefaultCredentialProvider$Environment = iArr;
            try {
                iArr[Environment.ENVIRONMENT_VARIABLE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$google$api$client$googleapis$auth$oauth2$DefaultCredentialProvider$Environment[Environment.WELL_KNOWN_FILE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$google$api$client$googleapis$auth$oauth2$DefaultCredentialProvider$Environment[Environment.APP_ENGINE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$com$google$api$client$googleapis$auth$oauth2$DefaultCredentialProvider$Environment[Environment.CLOUD_SHELL.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                $SwitchMap$com$google$api$client$googleapis$auth$oauth2$DefaultCredentialProvider$Environment[Environment.COMPUTE_ENGINE.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static class ComputeGoogleCredential extends GoogleCredential {
        private static final String TOKEN_SERVER_ENCODED_URL = OAuth2Utils.getMetadataServerUrl() + "/computeMetadata/v1/instance/service-accounts/default/token";

        public ComputeGoogleCredential(sm4 sm4Var, vj5 vj5Var) {
            super(new GoogleCredential.Builder().setTransport(sm4Var).setJsonFactory(vj5Var).setTokenServerEncodedUrl(TOKEN_SERVER_ENCODED_URL));
        }

        @Override // com.google.api.client.googleapis.auth.oauth2.GoogleCredential, defpackage.hw1
        public vea executeRefreshToken() throws IOException {
            k74 k74Var = new k74(getTokenServerEncodedUrl());
            sm4 transport = getTransport();
            transport.getClass();
            jm4 jm4Var = new jm4(transport);
            jm4Var.k = k74Var;
            jm4Var.d("GET");
            dk5 dk5Var = new dk5(getJsonFactory());
            jm4Var.o = dk5Var;
            jm4Var.b.l("Metadata-Flavor", "Google");
            jm4Var.q = false;
            om4 om4VarB = jm4Var.b();
            int i2 = om4VarB.f;
            if (i2 == 200) {
                InputStream inputStreamA = om4VarB.a();
                if (inputStreamA != null) {
                    return (vea) dk5Var.a(inputStreamA, om4VarB.b(), vea.class);
                }
                ho3.h("Empty content from metadata token server request.");
                return null;
            }
            if (i2 == 404) {
                ho3.h(ij6.k(i2, "Error code ", " trying to get security access token from Compute Engine metadata for the default service account. This may be because the virtual machine instance does not have permission scopes specified."));
                return null;
            }
            ho3.h(jl5.f(i2, "Unexpected Error code ", " trying to get security access token from Compute Engine metadata for the default service account: ", om4VarB.e()));
            return null;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public enum Environment {
        UNKNOWN,
        ENVIRONMENT_VARIABLE,
        WELL_KNOWN_FILE,
        CLOUD_SHELL,
        APP_ENGINE,
        COMPUTE_ENGINE
    }

    private final Environment detectEnvironment(sm4 sm4Var) throws IOException {
        if (runningUsingEnvironmentVariable()) {
            return Environment.ENVIRONMENT_VARIABLE;
        }
        if (runningUsingWellKnownFile()) {
            return Environment.WELL_KNOWN_FILE;
        }
        if (useGAEStandardAPI()) {
            return Environment.APP_ENGINE;
        }
        if (runningOnCloudShell()) {
            return Environment.CLOUD_SHELL;
        }
        return OAuth2Utils.runningOnComputeEngine(sm4Var, this) ? Environment.COMPUTE_ENGINE : Environment.UNKNOWN;
    }

    private final GoogleCredential getAppEngineCredential(sm4 sm4Var, vj5 vj5Var) throws IOException {
        try {
            return (GoogleCredential) forName(APP_ENGINE_CREDENTIAL_CLASS).getConstructor(sm4.class, vj5.class).newInstance(sm4Var, vj5Var);
        } catch (ClassNotFoundException | IllegalAccessException | InstantiationException | NoSuchMethodException | InvocationTargetException e) {
            throw ((IOException) OAuth2Utils.exceptionWithCause(new IOException("Application Default Credentials failed to create the Google App Engine service account credentials class com.google.api.client.googleapis.extensions.appengine.auth.oauth2.AppIdentityCredential$AppEngineCredentialWrapper. Check that the component 'google-api-client-appengine' is deployed."), e));
        }
    }

    private GoogleCredential getCloudShellCredential(vj5 vj5Var) {
        return new CloudShellCredential(Integer.parseInt(getEnv(CLOUD_SHELL_ENV_VAR)), vj5Var);
    }

    private final GoogleCredential getComputeCredential(sm4 sm4Var, vj5 vj5Var) {
        return new ComputeGoogleCredential(sm4Var, vj5Var);
    }

    private GoogleCredential getCredentialUsingEnvironmentVariable(sm4 sm4Var, vj5 vj5Var) throws Throwable {
        String env = getEnv(CREDENTIAL_ENV_VAR);
        FileInputStream fileInputStream = null;
        try {
            try {
                FileInputStream fileInputStream2 = new FileInputStream(env);
                try {
                    GoogleCredential googleCredentialFromStream = GoogleCredential.fromStream(fileInputStream2, sm4Var, vj5Var);
                    fileInputStream2.close();
                    return googleCredentialFromStream;
                } catch (IOException e) {
                    e = e;
                    throw ((IOException) OAuth2Utils.exceptionWithCause(new IOException("Error reading credential file from environment variable GOOGLE_APPLICATION_CREDENTIALS, value '" + env + "': " + e.getMessage()), e));
                } catch (Throwable th) {
                    th = th;
                    fileInputStream = fileInputStream2;
                    if (fileInputStream != null) {
                        fileInputStream.close();
                    }
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (IOException e2) {
            e = e2;
        }
    }

    private GoogleCredential getCredentialUsingWellKnownFile(sm4 sm4Var, vj5 vj5Var) throws Throwable {
        File wellKnownCredentialsFile = getWellKnownCredentialsFile();
        FileInputStream fileInputStream = null;
        try {
            try {
                FileInputStream fileInputStream2 = new FileInputStream(wellKnownCredentialsFile);
                try {
                    GoogleCredential googleCredentialFromStream = GoogleCredential.fromStream(fileInputStream2, sm4Var, vj5Var);
                    fileInputStream2.close();
                    return googleCredentialFromStream;
                } catch (IOException e) {
                    e = e;
                    fileInputStream = fileInputStream2;
                    throw new IOException(String.format("Error reading credential file from location %s: %s", wellKnownCredentialsFile, e.getMessage()));
                } catch (Throwable th) {
                    th = th;
                    fileInputStream = fileInputStream2;
                    if (fileInputStream != null) {
                        fileInputStream.close();
                    }
                    throw th;
                }
            } catch (IOException e2) {
                e = e2;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    private final GoogleCredential getDefaultCredentialUnsynchronized(sm4 sm4Var, vj5 vj5Var) throws IOException {
        if (this.detectedEnvironment == null) {
            this.detectedEnvironment = detectEnvironment(sm4Var);
        }
        int i2 = AnonymousClass1.$SwitchMap$com$google$api$client$googleapis$auth$oauth2$DefaultCredentialProvider$Environment[this.detectedEnvironment.ordinal()];
        if (i2 == 1) {
            return getCredentialUsingEnvironmentVariable(sm4Var, vj5Var);
        }
        if (i2 == 2) {
            return getCredentialUsingWellKnownFile(sm4Var, vj5Var);
        }
        if (i2 == 3) {
            return getAppEngineCredential(sm4Var, vj5Var);
        }
        if (i2 == 4) {
            return getCloudShellCredential(vj5Var);
        }
        if (i2 != 5) {
            return null;
        }
        return getComputeCredential(sm4Var, vj5Var);
    }

    private final File getWellKnownCredentialsFile() {
        return new File(getProperty("os.name", "").toLowerCase(Locale.US).indexOf("windows") >= 0 ? new File(new File(getEnv("APPDATA")), CLOUDSDK_CONFIG_DIRECTORY) : new File(new File(getProperty("user.home", ""), ".config"), CLOUDSDK_CONFIG_DIRECTORY), WELL_KNOWN_CREDENTIALS_FILE);
    }

    private boolean runningOnCloudShell() {
        return getEnv(CLOUD_SHELL_ENV_VAR) != null;
    }

    private boolean runningUsingEnvironmentVariable() throws IOException {
        String env = getEnv(CREDENTIAL_ENV_VAR);
        if (env != null && env.length() != 0) {
            try {
                File file = new File(env);
                if (file.exists() && !file.isDirectory()) {
                    return true;
                }
                throw new IOException("Error reading credential file from environment variable GOOGLE_APPLICATION_CREDENTIALS, value '" + env + "': File does not exist.");
            } catch (AccessControlException unused) {
            }
        }
        return false;
    }

    private boolean runningUsingWellKnownFile() {
        try {
            return fileExists(getWellKnownCredentialsFile());
        } catch (AccessControlException unused) {
            return false;
        }
    }

    private boolean useGAEStandardAPI() {
        try {
            try {
                Field field = forName("com.google.appengine.api.utils.SystemProperty").getField("environment");
                return field.getType().getMethod("value", null).invoke(field.get(null), null) != null;
            } catch (IllegalAccessException | IllegalArgumentException | NoSuchFieldException | NoSuchMethodException | SecurityException | InvocationTargetException e) {
                throw ((RuntimeException) OAuth2Utils.exceptionWithCause(new RuntimeException(jl5.h("Unexpcted error trying to determine if runnning on Google App Engine: ", e.getMessage())), e));
            }
        } catch (ClassNotFoundException unused) {
            return false;
        }
    }

    public boolean fileExists(File file) {
        return file.exists() && !file.isDirectory();
    }

    public Class<?> forName(String str) throws ClassNotFoundException {
        return Class.forName(str);
    }

    public final GoogleCredential getDefaultCredential(sm4 sm4Var, vj5 vj5Var) throws IOException {
        synchronized (this) {
            try {
                if (this.cachedCredential == null) {
                    this.cachedCredential = getDefaultCredentialUnsynchronized(sm4Var, vj5Var);
                }
                GoogleCredential googleCredential = this.cachedCredential;
                if (googleCredential != null) {
                    return googleCredential;
                }
                ho3.h("The Application Default Credentials are not available. They are available if running on Google App Engine, Google Compute Engine, or Google Cloud Shell. Otherwise, the environment variable GOOGLE_APPLICATION_CREDENTIALS must be defined pointing to a file defining the credentials. See https://developers.google.com/accounts/docs/application-default-credentials for more information.");
                return null;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public String getProperty(String str, String str2) {
        return System.getProperty(str, str2);
    }
}
