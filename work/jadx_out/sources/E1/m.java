package E1;

import B1.C0035p;
import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.URL;

/* loaded from: classes.dex */
public final class m implements e {

    /* renamed from: k, reason: collision with root package name */
    public final String f1077k;

    public m(String str) {
        this.f1077k = str;
    }

    @Override // E1.e
    public final boolean e(String str) {
        boolean z5 = false;
        try {
            k.d("Pinging URL: " + str);
            HttpURLConnection httpURLConnection = (HttpURLConnection) new URL(str).openConnection();
            try {
                f fVar = C0035p.f435f.f436a;
                String str2 = this.f1077k;
                httpURLConnection.setConnectTimeout(60000);
                httpURLConnection.setInstanceFollowRedirects(true);
                httpURLConnection.setReadTimeout(60000);
                if (str2 != null) {
                    httpURLConnection.setRequestProperty("User-Agent", str2);
                }
                httpURLConnection.setUseCaches(false);
                j jVar = new j();
                jVar.a(httpURLConnection, null);
                int responseCode = httpURLConnection.getResponseCode();
                jVar.b(httpURLConnection, responseCode);
                if (responseCode >= 200 && responseCode < 300) {
                    z5 = true;
                    return z5;
                }
                k.h("Received non-success response code " + responseCode + " from pinging URL: " + str);
                return z5;
            } finally {
                httpURLConnection.disconnect();
            }
        } catch (IOException e) {
            e = e;
            k.h("Error while pinging URL: " + str + ". " + e.getMessage());
            return false;
        } catch (IndexOutOfBoundsException e4) {
            k.h("Error while parsing ping URL: " + str + ". " + e4.getMessage());
            return false;
        } catch (RuntimeException e6) {
            e = e6;
            k.h("Error while pinging URL: " + str + ". " + e.getMessage());
            return false;
        } finally {
        }
    }
}
