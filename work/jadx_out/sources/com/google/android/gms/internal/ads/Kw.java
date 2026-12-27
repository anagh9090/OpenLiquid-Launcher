package com.google.android.gms.internal.ads;

import android.net.Uri;
import android.text.TextUtils;
import java.io.IOException;
import java.io.InputStream;
import java.io.InterruptedIOException;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.NoRouteToHostException;
import java.net.URL;
import java.util.HashMap;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.zip.GZIPInputStream;

/* loaded from: classes.dex */
public final class Kw extends Jr implements InterfaceC1371vy {

    /* renamed from: o, reason: collision with root package name */
    public final boolean f9116o;

    /* renamed from: p, reason: collision with root package name */
    public final int f9117p;

    /* renamed from: q, reason: collision with root package name */
    public final int f9118q;

    /* renamed from: r, reason: collision with root package name */
    public final String f9119r;

    /* renamed from: s, reason: collision with root package name */
    public final C1064oy f9120s;

    /* renamed from: t, reason: collision with root package name */
    public final C1064oy f9121t;

    /* renamed from: u, reason: collision with root package name */
    public HttpURLConnection f9122u;

    /* renamed from: v, reason: collision with root package name */
    public InputStream f9123v;

    /* renamed from: w, reason: collision with root package name */
    public boolean f9124w;

    /* renamed from: x, reason: collision with root package name */
    public int f9125x;

    /* renamed from: y, reason: collision with root package name */
    public long f9126y;

    /* renamed from: z, reason: collision with root package name */
    public long f9127z;

    public /* synthetic */ Kw(String str, int i6, int i7, boolean z5, C1064oy c1064oy) {
        super(true);
        this.f9119r = str;
        this.f9117p = i6;
        this.f9118q = i7;
        this.f9116o = z5;
        this.f9120s = c1064oy;
        this.f9121t = new C1064oy();
    }

    @Override // com.google.android.gms.internal.ads.Jr, com.google.android.gms.internal.ads.InterfaceC0447at
    public final Map a() {
        HttpURLConnection httpURLConnection = this.f9122u;
        if (httpURLConnection == null) {
            return Nu.f9516q;
        }
        return new C0930lw(httpURLConnection.getHeaderFields());
    }

    /* JADX WARN: Removed duplicated region for block: B:114:0x022e  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0188 A[Catch: IOException -> 0x0192, TRY_LEAVE, TryCatch #3 {IOException -> 0x0192, blocks: (B:24:0x0180, B:26:0x0188), top: B:23:0x0180 }] */
    /* JADX WARN: Removed duplicated region for block: B:30:0x019e  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00fa  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0170  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0173  */
    @Override // com.google.android.gms.internal.ads.InterfaceC0447at
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final long d(C1455xu c1455xu) {
        URL url;
        long j6;
        long j7;
        boolean z5;
        Kw kw;
        HttpURLConnection httpURLConnection;
        C1059ot c1059ot;
        long j8;
        long j9;
        long j10;
        Throwable th;
        long parseLong;
        long j11;
        String group;
        Kw kw2 = this;
        long j12 = 0;
        kw2.f9127z = 0L;
        kw2.f9126y = 0L;
        h(c1455xu);
        try {
            url = new URL(c1455xu.f15463a.toString());
            j6 = c1455xu.f15465c;
            j7 = c1455xu.f15466d;
            z5 = false;
        } catch (IOException e) {
            e = e;
        }
        try {
            if (!kw2.f9116o) {
                httpURLConnection = kw2.l(url, j6, j7, false, true, c1455xu.f15464b);
                kw = this;
            } else {
                int i6 = 0;
                while (true) {
                    int i7 = i6 + 1;
                    if (i6 <= 20) {
                        kw = this;
                        HttpURLConnection l2 = kw.l(url, j6, j7, z5, false, c1455xu.f15464b);
                        int responseCode = l2.getResponseCode();
                        String headerField = l2.getHeaderField("Location");
                        if (responseCode == 300 || responseCode == 301 || responseCode == 302 || responseCode == 303 || responseCode == 307 || responseCode == 308) {
                            long j13 = j12;
                            l2.disconnect();
                            url = kw.m(url, headerField);
                            i6 = i7;
                            j12 = j13;
                            z5 = false;
                        } else {
                            httpURLConnection = l2;
                            break;
                        }
                    } else {
                        throw new Dx(2001, 1, new NoRouteToHostException("Too many redirects: " + i7));
                    }
                }
            }
            kw.f9122u = httpURLConnection;
            kw.f9125x = httpURLConnection.getResponseCode();
            httpURLConnection.getResponseMessage();
            int i8 = kw.f9125x;
            long j14 = c1455xu.f15465c;
            long j15 = c1455xu.f15466d;
            if (i8 < 200 || i8 > 299) {
                long j16 = j12;
                httpURLConnection.getHeaderFields();
                if (kw.f9125x == 416) {
                    String headerField2 = httpURLConnection.getHeaderField("Content-Range");
                    Pattern pattern = Fy.f8236a;
                    if (!TextUtils.isEmpty(headerField2)) {
                        Matcher matcher = Fy.f8237b.matcher(headerField2);
                        if (matcher.matches()) {
                            String group2 = matcher.group(1);
                            group2.getClass();
                            j8 = Long.parseLong(group2);
                            if (j14 == j8) {
                                kw.f9124w = true;
                                k(c1455xu);
                                if (j15 != -1) {
                                    return j15;
                                }
                                return j16;
                            }
                        }
                    }
                    j8 = -1;
                    if (j14 == j8) {
                    }
                }
                InputStream errorStream = httpURLConnection.getErrorStream();
                try {
                    if (errorStream != null) {
                        Zu.a(errorStream);
                    } else {
                        int i9 = AbstractC1230sp.f14158a;
                    }
                } catch (IOException unused) {
                    int i10 = AbstractC1230sp.f14158a;
                }
                kw.n();
                if (kw.f9125x == 416) {
                    c1059ot = new C1059ot();
                } else {
                    c1059ot = null;
                }
                throw new C0539cy(kw.f9125x, c1059ot);
            }
            httpURLConnection.getContentType();
            if (kw.f9125x != 200 || j14 == j12) {
                j14 = j12;
            }
            boolean equalsIgnoreCase = "gzip".equalsIgnoreCase(httpURLConnection.getHeaderField("Content-Encoding"));
            if (!equalsIgnoreCase) {
                if (j15 != -1) {
                    kw.f9126y = j15;
                    j9 = j12;
                    j10 = j14;
                } else {
                    String headerField3 = httpURLConnection.getHeaderField("Content-Length");
                    String headerField4 = httpURLConnection.getHeaderField("Content-Range");
                    Pattern pattern2 = Fy.f8236a;
                    if (!TextUtils.isEmpty(headerField3)) {
                        try {
                            j9 = j12;
                            parseLong = Long.parseLong(headerField3);
                            th = null;
                        } catch (NumberFormatException unused2) {
                            th = null;
                            AbstractC0821jb.p("Unexpected Content-Length [" + headerField3 + "]");
                        }
                        if (!TextUtils.isEmpty(headerField4)) {
                            Matcher matcher2 = Fy.f8236a.matcher(headerField4);
                            if (matcher2.matches()) {
                                try {
                                    group = matcher2.group(2);
                                    try {
                                    } catch (NumberFormatException unused3) {
                                        AbstractC0821jb.p("Unexpected Content-Range [" + headerField4 + "]");
                                        if (parseLong == -1) {
                                        }
                                        kw.f9126y = j11;
                                        kw.f9123v = httpURLConnection.getInputStream();
                                        if (equalsIgnoreCase) {
                                        }
                                        kw.f9124w = true;
                                        k(c1455xu);
                                        if (j10 != j9) {
                                        }
                                        return kw.f9126y;
                                    }
                                } catch (NumberFormatException unused4) {
                                    j10 = j14;
                                }
                                if (group != null) {
                                    long parseLong2 = Long.parseLong(group);
                                    String group3 = matcher2.group(1);
                                    if (group3 != null) {
                                        j10 = j14;
                                        long parseLong3 = (parseLong2 - Long.parseLong(group3)) + 1;
                                        if (parseLong < j9) {
                                            parseLong = parseLong3;
                                        } else if (parseLong != parseLong3) {
                                            AbstractC0821jb.x("Inconsistent headers [" + headerField3 + "] [" + headerField4 + "]");
                                            parseLong = Math.max(parseLong, parseLong3);
                                        }
                                        if (parseLong == -1) {
                                            j11 = parseLong - j10;
                                        } else {
                                            j11 = -1;
                                        }
                                        kw.f9126y = j11;
                                    } else {
                                        throw th;
                                    }
                                } else {
                                    throw th;
                                }
                            }
                        }
                        j10 = j14;
                        if (parseLong == -1) {
                        }
                        kw.f9126y = j11;
                    } else {
                        th = null;
                    }
                    j9 = j12;
                    parseLong = -1;
                    if (!TextUtils.isEmpty(headerField4)) {
                    }
                    j10 = j14;
                    if (parseLong == -1) {
                    }
                    kw.f9126y = j11;
                }
            } else {
                j9 = j12;
                j10 = j14;
                kw.f9126y = j15;
            }
            try {
                kw.f9123v = httpURLConnection.getInputStream();
                if (equalsIgnoreCase) {
                    kw.f9123v = new GZIPInputStream(kw.f9123v);
                }
                kw.f9124w = true;
                k(c1455xu);
                if (j10 != j9) {
                    try {
                        byte[] bArr = new byte[4096];
                        long j17 = j10;
                        while (j17 > j9) {
                            int min = (int) Math.min(j17, 4096L);
                            InputStream inputStream = kw.f9123v;
                            int i11 = AbstractC1230sp.f14158a;
                            int read = inputStream.read(bArr, 0, min);
                            if (!Thread.currentThread().isInterrupted()) {
                                if (read != -1) {
                                    j17 -= read;
                                    kw.y(read);
                                } else {
                                    throw new Dx();
                                }
                            } else {
                                throw new Dx(2000, 1, new InterruptedIOException());
                            }
                        }
                    } catch (IOException e4) {
                        kw.n();
                        if (e4 instanceof Dx) {
                            throw ((Dx) e4);
                        }
                        throw new Dx(2000, 1, e4);
                    }
                }
                return kw.f9126y;
            } catch (IOException e6) {
                kw.n();
                throw new Dx(2000, 1, e6);
            }
        } catch (IOException e7) {
            e = e7;
            kw2 = this;
            kw2.n();
            throw Dx.a(1, e);
        }
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0469bE
    public final int e(byte[] bArr, int i6, int i7) {
        if (i7 == 0) {
            return 0;
        }
        try {
            long j6 = this.f9126y;
            if (j6 != -1) {
                long j7 = j6 - this.f9127z;
                if (j7 == 0) {
                    return -1;
                }
                i7 = (int) Math.min(i7, j7);
            }
            InputStream inputStream = this.f9123v;
            int i8 = AbstractC1230sp.f14158a;
            int read = inputStream.read(bArr, i6, i7);
            if (read != -1) {
                this.f9127z += read;
                y(read);
                return read;
            }
            return -1;
        } catch (IOException e) {
            int i9 = AbstractC1230sp.f14158a;
            throw Dx.a(2, e);
        }
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0447at
    public final Uri f() {
        HttpURLConnection httpURLConnection = this.f9122u;
        if (httpURLConnection == null) {
            return null;
        }
        return Uri.parse(httpURLConnection.getURL().toString());
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0447at
    public final void j() {
        try {
            InputStream inputStream = this.f9123v;
            if (inputStream != null) {
                if (this.f9122u != null) {
                    int i6 = AbstractC1230sp.f14158a;
                }
                try {
                    inputStream.close();
                } catch (IOException e) {
                    int i7 = AbstractC1230sp.f14158a;
                    throw new Dx(2000, 3, e);
                }
            }
        } finally {
            this.f9123v = null;
            n();
            if (this.f9124w) {
                this.f9124w = false;
                g();
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x008f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final HttpURLConnection l(URL url, long j6, long j7, boolean z5, boolean z6, Map map) {
        String sb;
        String str;
        String str2;
        HttpURLConnection httpURLConnection = (HttpURLConnection) url.openConnection();
        httpURLConnection.setConnectTimeout(this.f9117p);
        httpURLConnection.setReadTimeout(this.f9118q);
        HashMap hashMap = new HashMap();
        hashMap.putAll(this.f9120s.b());
        hashMap.putAll(this.f9121t.b());
        hashMap.putAll(map);
        for (Map.Entry entry : hashMap.entrySet()) {
            httpURLConnection.setRequestProperty((String) entry.getKey(), (String) entry.getValue());
        }
        if (j6 == 0) {
            if (j7 == -1) {
                sb = null;
                if (sb != null) {
                    httpURLConnection.setRequestProperty("Range", sb);
                }
                str = this.f9119r;
                if (str != null) {
                    httpURLConnection.setRequestProperty("User-Agent", str);
                }
                if (true == z5) {
                    str2 = "identity";
                } else {
                    str2 = "gzip";
                }
                httpURLConnection.setRequestProperty("Accept-Encoding", str2);
                httpURLConnection.setInstanceFollowRedirects(z6);
                httpURLConnection.setDoOutput(false);
                int i6 = C1455xu.f15462f;
                httpURLConnection.setRequestMethod("GET");
                httpURLConnection.connect();
                return httpURLConnection;
            }
            j6 = 0;
        }
        StringBuilder sb2 = new StringBuilder("bytes=");
        sb2.append(j6);
        sb2.append("-");
        if (j7 != -1) {
            sb2.append((j6 + j7) - 1);
        }
        sb = sb2.toString();
        if (sb != null) {
        }
        str = this.f9119r;
        if (str != null) {
        }
        if (true == z5) {
        }
        httpURLConnection.setRequestProperty("Accept-Encoding", str2);
        httpURLConnection.setInstanceFollowRedirects(z6);
        httpURLConnection.setDoOutput(false);
        int i62 = C1455xu.f15462f;
        httpURLConnection.setRequestMethod("GET");
        httpURLConnection.connect();
        return httpURLConnection;
    }

    public final URL m(URL url, String str) {
        if (str != null) {
            try {
                URL url2 = new URL(url, str);
                String protocol = url2.getProtocol();
                if (!"https".equals(protocol) && !"http".equals(protocol)) {
                    throw new Dx("Unsupported protocol redirect: ".concat(String.valueOf(protocol)), 2001, 1);
                }
                if (!this.f9116o && !protocol.equals(url.getProtocol())) {
                    throw new Dx("Disallowed cross-protocol redirect (" + url.getProtocol() + " to " + protocol + ")", 2001, 1);
                }
                return url2;
            } catch (MalformedURLException e) {
                throw new Dx(2001, 1, e);
            }
        }
        throw new Dx("Null location redirect", 2001, 1);
    }

    public final void n() {
        HttpURLConnection httpURLConnection = this.f9122u;
        if (httpURLConnection != null) {
            try {
                httpURLConnection.disconnect();
            } catch (Exception e) {
                AbstractC0821jb.s("Unexpected error while disconnecting", e);
            }
            this.f9122u = null;
        }
    }
}
