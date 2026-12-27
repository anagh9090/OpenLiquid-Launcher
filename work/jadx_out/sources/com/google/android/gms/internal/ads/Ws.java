package com.google.android.gms.internal.ads;

import java.io.Closeable;
import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;
import java.util.Set;

/* loaded from: classes.dex */
public final class Ws implements Closeable {

    /* renamed from: k, reason: collision with root package name */
    public Lt f10871k;

    /* renamed from: l, reason: collision with root package name */
    public C0974mw f10872l;

    /* renamed from: m, reason: collision with root package name */
    public HttpURLConnection f10873m;

    public final HttpURLConnection a(C0974mw c0974mw) {
        this.f10871k = new C1189rs(2);
        this.f10872l = c0974mw;
        ((Integer) this.f10871k.mo5b()).getClass();
        C0974mw c0974mw2 = this.f10872l;
        c0974mw2.getClass();
        Set set = C1132qe.f13836p;
        C0515ca c0515ca = A1.r.f67A.f80o;
        int intValue = ((Integer) B1.r.f441d.f444c.a(AbstractC1293u7.f14669t)).intValue();
        URL url = new URL(c0974mw2.f13202l);
        int i6 = 0;
        while (true) {
            i6++;
            if (i6 <= 20) {
                URLConnection openConnection = url.openConnection();
                openConnection.setConnectTimeout(intValue);
                openConnection.setReadTimeout(intValue);
                if (openConnection instanceof HttpURLConnection) {
                    HttpURLConnection httpURLConnection = (HttpURLConnection) openConnection;
                    E1.j jVar = new E1.j();
                    jVar.a(httpURLConnection, null);
                    httpURLConnection.setInstanceFollowRedirects(false);
                    int responseCode = httpURLConnection.getResponseCode();
                    jVar.b(httpURLConnection, responseCode);
                    if (responseCode / 100 == 3) {
                        String headerField = httpURLConnection.getHeaderField("Location");
                        if (headerField != null) {
                            URL url2 = new URL(url, headerField);
                            String protocol = url2.getProtocol();
                            if (protocol != null) {
                                if (!protocol.equals("http") && !protocol.equals("https")) {
                                    throw new IOException("Unsupported scheme: ".concat(protocol));
                                }
                                E1.k.d("Redirecting to ".concat(headerField));
                                httpURLConnection.disconnect();
                                url = url2;
                            } else {
                                throw new IOException("Protocol is null");
                            }
                        } else {
                            throw new IOException("Missing Location header in redirect");
                        }
                    } else {
                        this.f10873m = httpURLConnection;
                        return httpURLConnection;
                    }
                } else {
                    throw new IOException("Invalid protocol.");
                }
            } else {
                throw new IOException("Too many redirects (20)");
            }
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        HttpURLConnection httpURLConnection = this.f10873m;
        if (httpURLConnection != null) {
            httpURLConnection.disconnect();
        }
    }
}
