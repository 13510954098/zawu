package com.byazt.vl;

import com.byazt.zp.c;
import com.kugou.framework.libcommon.netcore.BaseConnection;
import com.kugou.qmethod.pandoraex.monitor.NetHttpMonitor;
import com.tencent.ams.fusion.service.splash.SplashConstants;
import java.io.BufferedReader;
import java.io.DataOutputStream;
import java.io.File;
import java.io.IOException;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.security.KeyStore;
import java.util.Arrays;
import java.util.Map;
import java.util.UUID;
import javax.net.ssl.HttpsURLConnection;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLSocketFactory;
import javax.net.ssl.TrustManager;
import javax.net.ssl.TrustManagerFactory;
import javax.net.ssl.X509TrustManager;

/* JADX INFO: loaded from: classes11.dex */
@com.byazt.vzx.pr(pr = {0, 1, SplashConstants.EVENT.PRELOAD_RES_CLEAN_FINISH, 37})
public class pr {

    /* JADX INFO: renamed from: com.byazt.vl.pr$pr, reason: collision with other inner class name */
    public interface InterfaceC0263pr {
        void pr(int i11, String str);

        void pr(String str);
    }

    private static SSLSocketFactory pr(X509TrustManager x509TrustManager) {
        try {
            SSLContext sSLContext = SSLContext.getInstance("TLS");
            sSLContext.init(null, new TrustManager[]{x509TrustManager}, null);
            return sSLContext.getSocketFactory();
        } catch (Throwable th2) {
            throw new RuntimeException("No System TLS", th2);
        }
    }

    private static X509TrustManager pr() {
        try {
            TrustManagerFactory trustManagerFactory = TrustManagerFactory.getInstance(TrustManagerFactory.getDefaultAlgorithm());
            trustManagerFactory.init((KeyStore) null);
            TrustManager[] trustManagers = trustManagerFactory.getTrustManagers();
            if (trustManagers.length == 1) {
                TrustManager trustManager = trustManagers[0];
                if (trustManager instanceof X509TrustManager) {
                    return (X509TrustManager) trustManager;
                }
            }
            throw new IllegalStateException("Unexpected default trust managers:" + Arrays.toString(trustManagers));
        } catch (Throwable unused) {
            return null;
        }
    }

    public void pr(String str, File file, Map<String, String> map, InterfaceC0263pr interfaceC0263pr, Map<String, String> map2) {
        DataOutputStream dataOutputStream;
        HttpsURLConnection httpsURLConnection = null;
        try {
            HttpsURLConnection httpsURLConnection2 = (HttpsURLConnection) NetHttpMonitor.openConnection(new URL(str));
            try {
                httpsURLConnection2.setRequestMethod("POST");
                httpsURLConnection2.setReadTimeout(20000);
                httpsURLConnection2.setConnectTimeout(10000);
                httpsURLConnection2.setDoOutput(true);
                httpsURLConnection2.setDoInput(true);
                httpsURLConnection2.setUseCaches(false);
                String string = UUID.randomUUID().toString();
                if (map2 != null) {
                    for (Map.Entry<String, String> entry : map2.entrySet()) {
                        httpsURLConnection2.setRequestProperty(entry.getKey(), entry.getValue());
                    }
                }
                httpsURLConnection2.setRequestProperty("Content-Type", "multipart/form-data;boundary=" + string);
                httpsURLConnection2.setSSLSocketFactory(pr(pr()));
                httpsURLConnection2.connect();
                dataOutputStream = new DataOutputStream(httpsURLConnection2.getOutputStream());
                try {
                    dataOutputStream.writeBytes(BaseConnection.HTTP_REQ_ENTITY_PREFIX + string + "\r\nContent-Disposition: form-data; name=\"logFile\"; filename=\"" + file.getName() + "\"\r\nContent-Type: multipart/form-data\r\nContent-Length: " + file.length() + "\r\n\r\n");
                    dataOutputStream.flush();
                    c.pr(dataOutputStream, file);
                    dataOutputStream.writeBytes("\r\n");
                    if (map != null) {
                        for (Map.Entry<String, String> entry2 : map.entrySet()) {
                            String key = entry2.getKey();
                            String value = entry2.getValue();
                            if (value != null && key != null) {
                                pr(dataOutputStream, key, value, string);
                            }
                        }
                    }
                    dataOutputStream.writeBytes(BaseConnection.HTTP_REQ_ENTITY_PREFIX + string + "--\r\n");
                    dataOutputStream.flush();
                    dataOutputStream.close();
                    pr(httpsURLConnection2, interfaceC0263pr);
                    httpsURLConnection2.disconnect();
                    c.pr(dataOutputStream);
                } catch (Throwable th2) {
                    th = th2;
                    httpsURLConnection = httpsURLConnection2;
                    if (interfaceC0263pr != null) {
                        try {
                            interfaceC0263pr.pr(-1, th.getMessage());
                        } finally {
                            if (httpsURLConnection != null) {
                                httpsURLConnection.disconnect();
                            }
                            c.pr(dataOutputStream);
                        }
                    }
                }
            } catch (Throwable th3) {
                th = th3;
                dataOutputStream = null;
            }
        } catch (Throwable th4) {
            th = th4;
            dataOutputStream = null;
        }
    }

    private void pr(DataOutputStream dataOutputStream, String str, String str2, String str3) throws IOException {
        dataOutputStream.writeBytes("\r\n--" + str3 + "\r\nContent-Disposition: form-data; name=\"" + str + "\";\r\nContent-Length: " + str2.length() + "\r\n\r\n" + str2 + "\r\n");
    }

    private void pr(HttpURLConnection httpURLConnection, InterfaceC0263pr interfaceC0263pr) throws IOException {
        int responseCode = httpURLConnection.getResponseCode();
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(httpURLConnection.getInputStream()));
        StringBuilder sb2 = new StringBuilder();
        while (true) {
            String line = bufferedReader.readLine();
            if (line == null) {
                break;
            } else {
                sb2.append(line);
            }
        }
        if (responseCode == 200) {
            if (interfaceC0263pr != null) {
                interfaceC0263pr.pr(sb2.toString());
            }
        } else if (interfaceC0263pr != null) {
            interfaceC0263pr.pr(responseCode, sb2.toString());
        }
    }
}
