package com.bumptech.glide.load.data;

import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Log;
import d1.C1715i;
import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.URISyntaxException;
import java.net.URL;
import java.util.Map;

/* loaded from: classes.dex */
public final class l implements e {

    /* renamed from: k, reason: collision with root package name */
    public final C1715i f6837k;

    /* renamed from: l, reason: collision with root package name */
    public final int f6838l;

    /* renamed from: m, reason: collision with root package name */
    public HttpURLConnection f6839m;

    /* renamed from: n, reason: collision with root package name */
    public InputStream f6840n;

    /* renamed from: o, reason: collision with root package name */
    public volatile boolean f6841o;

    public l(C1715i c1715i, int i6) {
        this.f6837k = c1715i;
        this.f6838l = i6;
    }

    @Override // com.bumptech.glide.load.data.e
    public final Class a() {
        return InputStream.class;
    }

    @Override // com.bumptech.glide.load.data.e
    public final void b() {
        InputStream inputStream = this.f6840n;
        if (inputStream != null) {
            try {
                inputStream.close();
            } catch (IOException unused) {
            }
        }
        HttpURLConnection httpURLConnection = this.f6839m;
        if (httpURLConnection != null) {
            httpURLConnection.disconnect();
        }
        this.f6839m = null;
    }

    @Override // com.bumptech.glide.load.data.e
    public final int c() {
        return 2;
    }

    @Override // com.bumptech.glide.load.data.e
    public final void cancel() {
        this.f6841o = true;
    }

    @Override // com.bumptech.glide.load.data.e
    public final void d(com.bumptech.glide.h hVar, d dVar) {
        C1715i c1715i = this.f6837k;
        int i6 = s1.h.f23986a;
        SystemClock.elapsedRealtimeNanos();
        try {
            try {
                dVar.h(e(c1715i.d(), 0, null, c1715i.f21066b.b()));
                if (Log.isLoggable("HttpUrlFetcher", 2)) {
                    SystemClock.elapsedRealtimeNanos();
                }
            } catch (IOException e) {
                Log.isLoggable("HttpUrlFetcher", 3);
                dVar.g(e);
                if (Log.isLoggable("HttpUrlFetcher", 2)) {
                    SystemClock.elapsedRealtimeNanos();
                }
            }
        } catch (Throwable th) {
            if (Log.isLoggable("HttpUrlFetcher", 2)) {
                SystemClock.elapsedRealtimeNanos();
            }
            throw th;
        }
    }

    public final InputStream e(URL url, int i6, URL url2, Map map) {
        int i7;
        int i8 = -1;
        if (i6 < 5) {
            if (url2 != null) {
                try {
                    if (url.toURI().equals(url2.toURI())) {
                        throw new X0.c("In re-direct loop", -1, null);
                    }
                } catch (URISyntaxException unused) {
                }
            }
            try {
                HttpURLConnection httpURLConnection = (HttpURLConnection) url.openConnection();
                for (Map.Entry entry : map.entrySet()) {
                    httpURLConnection.addRequestProperty((String) entry.getKey(), (String) entry.getValue());
                }
                int i9 = this.f6838l;
                httpURLConnection.setConnectTimeout(i9);
                httpURLConnection.setReadTimeout(i9);
                httpURLConnection.setUseCaches(false);
                httpURLConnection.setDoInput(true);
                httpURLConnection.setInstanceFollowRedirects(false);
                this.f6839m = httpURLConnection;
                try {
                    httpURLConnection.connect();
                    this.f6840n = this.f6839m.getInputStream();
                    if (this.f6841o) {
                        return null;
                    }
                    try {
                        i7 = this.f6839m.getResponseCode();
                    } catch (IOException unused2) {
                        Log.isLoggable("HttpUrlFetcher", 3);
                        i7 = -1;
                    }
                    int i10 = i7 / 100;
                    if (i10 == 2) {
                        HttpURLConnection httpURLConnection2 = this.f6839m;
                        try {
                            if (TextUtils.isEmpty(httpURLConnection2.getContentEncoding())) {
                                this.f6840n = new s1.d(httpURLConnection2.getInputStream(), httpURLConnection2.getContentLength());
                            } else {
                                if (Log.isLoggable("HttpUrlFetcher", 3)) {
                                    httpURLConnection2.getContentEncoding();
                                }
                                this.f6840n = httpURLConnection2.getInputStream();
                            }
                            return this.f6840n;
                        } catch (IOException e) {
                            try {
                                i8 = httpURLConnection2.getResponseCode();
                            } catch (IOException unused3) {
                                Log.isLoggable("HttpUrlFetcher", 3);
                            }
                            throw new X0.c("Failed to obtain InputStream", i8, e);
                        }
                    }
                    if (i10 == 3) {
                        String headerField = this.f6839m.getHeaderField("Location");
                        if (!TextUtils.isEmpty(headerField)) {
                            try {
                                URL url3 = new URL(url, headerField);
                                b();
                                return e(url3, i6 + 1, url, map);
                            } catch (MalformedURLException e4) {
                                throw new X0.c("Bad redirect url: " + headerField, i7, e4);
                            }
                        }
                        throw new X0.c("Received empty or null redirect url", i7, null);
                    }
                    if (i7 == -1) {
                        throw new X0.c("Http request failed", i7, null);
                    }
                    try {
                        throw new X0.c(this.f6839m.getResponseMessage(), i7, null);
                    } catch (IOException e6) {
                        throw new X0.c("Failed to get a response message", i7, e6);
                    }
                } catch (IOException e7) {
                    try {
                        i8 = this.f6839m.getResponseCode();
                    } catch (IOException unused4) {
                        Log.isLoggable("HttpUrlFetcher", 3);
                    }
                    throw new X0.c("Failed to connect or obtain data", i8, e7);
                }
            } catch (IOException e8) {
                throw new X0.c("URL.openConnection threw", 0, e8);
            }
        }
        throw new X0.c("Too many (> 5) redirects!", -1, null);
    }
}
