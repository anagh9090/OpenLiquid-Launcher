package com.google.android.gms.internal.ads;

import android.net.Uri;
import android.text.TextUtils;
import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import java.io.InterruptedIOException;
import java.net.HttpURLConnection;
import java.net.NoRouteToHostException;
import java.net.ProtocolException;
import java.net.URL;
import java.util.HashSet;
import java.util.Map;
import java.util.concurrent.atomic.AtomicReference;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import javax.net.ssl.HttpsURLConnection;

/* renamed from: com.google.android.gms.internal.ads.we, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1395we extends Jr implements InterfaceC1371vy {

    /* renamed from: D, reason: collision with root package name */
    public static final Pattern f15167D = Pattern.compile("^bytes (\\d+)-(\\d+)/(\\d+)$");

    /* renamed from: E, reason: collision with root package name */
    public static final AtomicReference f15168E = new AtomicReference();

    /* renamed from: A, reason: collision with root package name */
    public long f15169A;

    /* renamed from: B, reason: collision with root package name */
    public int f15170B;

    /* renamed from: C, reason: collision with root package name */
    public final HashSet f15171C;

    /* renamed from: o, reason: collision with root package name */
    public final C1351ve f15172o;

    /* renamed from: p, reason: collision with root package name */
    public final int f15173p;

    /* renamed from: q, reason: collision with root package name */
    public final int f15174q;

    /* renamed from: r, reason: collision with root package name */
    public final String f15175r;

    /* renamed from: s, reason: collision with root package name */
    public final C1064oy f15176s;

    /* renamed from: t, reason: collision with root package name */
    public HttpURLConnection f15177t;

    /* renamed from: u, reason: collision with root package name */
    public InputStream f15178u;

    /* renamed from: v, reason: collision with root package name */
    public boolean f15179v;

    /* renamed from: w, reason: collision with root package name */
    public int f15180w;

    /* renamed from: x, reason: collision with root package name */
    public long f15181x;

    /* renamed from: y, reason: collision with root package name */
    public long f15182y;

    /* renamed from: z, reason: collision with root package name */
    public long f15183z;

    public C1395we(String str, C0258Be c0258Be, int i6, int i7, int i8) {
        super(true);
        this.f15172o = new C1351ve(this);
        this.f15171C = new HashSet();
        if (!TextUtils.isEmpty(str)) {
            this.f15175r = str;
            this.f15176s = new C1064oy();
            this.f15173p = i6;
            this.f15174q = i7;
            this.f15170B = i8;
            if (c0258Be != null) {
                b(c0258Be);
                return;
            }
            return;
        }
        throw new IllegalArgumentException();
    }

    @Override // com.google.android.gms.internal.ads.Jr, com.google.android.gms.internal.ads.InterfaceC0447at
    public final Map a() {
        HttpURLConnection httpURLConnection = this.f15177t;
        if (httpURLConnection == null) {
            return null;
        }
        return httpURLConnection.getHeaderFields();
    }

    /* JADX WARN: Removed duplicated region for block: B:107:0x024a A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0148  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x01af  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x01b4  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x01ec  */
    /* JADX WARN: Removed duplicated region for block: B:89:? A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:96:0x021a A[Catch: IOException -> 0x0033, TryCatch #4 {IOException -> 0x0033, blocks: (B:3:0x000d, B:4:0x001a, B:6:0x0020, B:8:0x002a, B:9:0x0036, B:10:0x004e, B:12:0x0054, B:19:0x0089, B:21:0x00a3, B:22:0x00b5, B:23:0x00ba, B:37:0x00ef, B:94:0x020f, B:96:0x021a, B:98:0x022b, B:104:0x0234, B:105:0x0243, B:108:0x024a, B:109:0x0251, B:113:0x0252, B:114:0x0268), top: B:2:0x000d }] */
    @Override // com.google.android.gms.internal.ads.InterfaceC0447at
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final long d(C1455xu c1455xu) {
        long j6;
        long j7;
        long j8;
        int responseCode;
        String headerField;
        int responseCode2;
        long parseLong;
        String headerField2;
        long j9;
        long j10 = 0;
        this.f15169A = 0L;
        this.f15183z = 0L;
        try {
            URL url = new URL(c1455xu.f15463a.toString());
            int i6 = 0;
            while (true) {
                int i7 = i6 + 1;
                if (i6 <= 20) {
                    HttpURLConnection httpURLConnection = (HttpURLConnection) url.openConnection();
                    if (httpURLConnection instanceof HttpsURLConnection) {
                        ((HttpsURLConnection) httpURLConnection).setSSLSocketFactory(this.f15172o);
                    }
                    httpURLConnection.setConnectTimeout(this.f15173p);
                    httpURLConnection.setReadTimeout(this.f15174q);
                    for (Map.Entry entry : this.f15176s.b().entrySet()) {
                        httpURLConnection.setRequestProperty((String) entry.getKey(), (String) entry.getValue());
                    }
                    long j11 = c1455xu.f15465c;
                    long j12 = j10;
                    long j13 = c1455xu.f15466d;
                    if (j11 == j12) {
                        if (j13 != -1) {
                            j6 = -1;
                            j7 = j12;
                            j8 = j7;
                        } else {
                            j6 = -1;
                            j8 = j12;
                            httpURLConnection.setRequestProperty("User-Agent", this.f15175r);
                            httpURLConnection.setRequestProperty("Accept-Encoding", "identity");
                            httpURLConnection.setInstanceFollowRedirects(false);
                            httpURLConnection.setDoOutput(false);
                            httpURLConnection.connect();
                            responseCode = httpURLConnection.getResponseCode();
                            if (responseCode != 300 && responseCode != 301 && responseCode != 302 && responseCode != 303 && responseCode != 307 && responseCode != 308) {
                                this.f15177t = httpURLConnection;
                                try {
                                    responseCode2 = httpURLConnection.getResponseCode();
                                    this.f15180w = responseCode2;
                                    if (responseCode2 < 200 && responseCode2 <= 299) {
                                        if (responseCode2 != 200 || j11 == j12) {
                                            j11 = j8;
                                        }
                                        this.f15181x = j11;
                                        if (j13 != j6) {
                                            this.f15182y = j13;
                                        } else {
                                            HttpURLConnection httpURLConnection2 = this.f15177t;
                                            String headerField3 = httpURLConnection2.getHeaderField("Content-Length");
                                            if (!TextUtils.isEmpty(headerField3)) {
                                                try {
                                                    parseLong = Long.parseLong(headerField3);
                                                } catch (NumberFormatException unused) {
                                                    E1.k.e("Unexpected Content-Length [" + headerField3 + "]");
                                                }
                                                headerField2 = httpURLConnection2.getHeaderField("Content-Range");
                                                if (!TextUtils.isEmpty(headerField2)) {
                                                    Matcher matcher = f15167D.matcher(headerField2);
                                                    if (matcher.find()) {
                                                        try {
                                                            long parseLong2 = (Long.parseLong(matcher.group(2)) - Long.parseLong(matcher.group(1))) + 1;
                                                            if (parseLong < j8) {
                                                                parseLong = parseLong2;
                                                            } else if (parseLong != parseLong2) {
                                                                E1.k.h("Inconsistent headers [" + headerField3 + "] [" + headerField2 + "]");
                                                                parseLong = Math.max(parseLong, parseLong2);
                                                            }
                                                        } catch (NumberFormatException unused2) {
                                                            E1.k.e("Unexpected Content-Range [" + headerField2 + "]");
                                                        }
                                                    }
                                                }
                                                if (parseLong == j6) {
                                                    j9 = parseLong - this.f15181x;
                                                } else {
                                                    j9 = j6;
                                                }
                                                this.f15182y = j9;
                                            }
                                            parseLong = j6;
                                            headerField2 = httpURLConnection2.getHeaderField("Content-Range");
                                            if (!TextUtils.isEmpty(headerField2)) {
                                            }
                                            if (parseLong == j6) {
                                            }
                                            this.f15182y = j9;
                                        }
                                        try {
                                            this.f15178u = this.f15177t.getInputStream();
                                            this.f15179v = true;
                                            k(c1455xu);
                                            return this.f15182y;
                                        } catch (IOException e) {
                                            l();
                                            throw new Dx(2000, 1, e);
                                        }
                                    }
                                    this.f15177t.getHeaderFields();
                                    l();
                                    int i8 = this.f15180w;
                                    int i9 = AbstractC1230sp.f14158a;
                                    C0539cy c0539cy = new C0539cy(i8, null);
                                    if (this.f15180w != 416) {
                                        c0539cy.initCause(new C1059ot());
                                        throw c0539cy;
                                    }
                                    throw c0539cy;
                                } catch (IOException e4) {
                                    l();
                                    throw new Dx("Unable to connect to ".concat(String.valueOf(c1455xu.f15463a.toString())), e4, 2000, 1);
                                }
                            }
                            headerField = httpURLConnection.getHeaderField("Location");
                            httpURLConnection.disconnect();
                            if (headerField == null) {
                                URL url2 = new URL(url, headerField);
                                String protocol = url2.getProtocol();
                                if (!"https".equals(protocol) && !"http".equals(protocol)) {
                                    throw new ProtocolException("Unsupported protocol redirect: ".concat(String.valueOf(protocol)));
                                }
                                url = url2;
                                i6 = i7;
                                j10 = j8;
                            } else {
                                throw new ProtocolException("Null location redirect");
                            }
                        }
                    } else {
                        j6 = -1;
                        j7 = j11;
                        j8 = j12;
                    }
                    String str = "bytes=" + j7 + "-";
                    if (j13 != j6) {
                        str = str + (j7 + j13 + j6);
                    }
                    httpURLConnection.setRequestProperty("Range", str);
                    httpURLConnection.setRequestProperty("User-Agent", this.f15175r);
                    httpURLConnection.setRequestProperty("Accept-Encoding", "identity");
                    httpURLConnection.setInstanceFollowRedirects(false);
                    httpURLConnection.setDoOutput(false);
                    httpURLConnection.connect();
                    responseCode = httpURLConnection.getResponseCode();
                    if (responseCode != 300) {
                        this.f15177t = httpURLConnection;
                        responseCode2 = httpURLConnection.getResponseCode();
                        this.f15180w = responseCode2;
                        if (responseCode2 < 200) {
                        }
                        this.f15177t.getHeaderFields();
                        l();
                        int i82 = this.f15180w;
                        int i92 = AbstractC1230sp.f14158a;
                        C0539cy c0539cy2 = new C0539cy(i82, null);
                        if (this.f15180w != 416) {
                        }
                    }
                    headerField = httpURLConnection.getHeaderField("Location");
                    httpURLConnection.disconnect();
                    if (headerField == null) {
                    }
                } else {
                    throw new NoRouteToHostException("Too many redirects: " + i7);
                }
            }
        } catch (IOException e6) {
            throw new Dx("Unable to connect to ".concat(String.valueOf(c1455xu.f15463a.toString())), e6, 2000, 1);
        }
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0469bE
    public final int e(byte[] bArr, int i6, int i7) {
        try {
            if (this.f15183z != this.f15181x) {
                AtomicReference atomicReference = f15168E;
                byte[] bArr2 = (byte[]) atomicReference.getAndSet(null);
                if (bArr2 == null) {
                    bArr2 = new byte[4096];
                }
                while (true) {
                    long j6 = this.f15183z;
                    long j7 = this.f15181x;
                    if (j6 != j7) {
                        int read = this.f15178u.read(bArr2, 0, (int) Math.min(j7 - j6, bArr2.length));
                        if (!Thread.interrupted()) {
                            if (read != -1) {
                                this.f15183z += read;
                                y(read);
                            } else {
                                throw new EOFException();
                            }
                        } else {
                            throw new InterruptedIOException();
                        }
                    } else {
                        atomicReference.set(bArr2);
                        break;
                    }
                }
            }
            if (i7 == 0) {
                return 0;
            }
            long j8 = this.f15182y;
            if (j8 != -1) {
                long j9 = j8 - this.f15169A;
                if (j9 == 0) {
                    return -1;
                }
                i7 = (int) Math.min(i7, j9);
            }
            int read2 = this.f15178u.read(bArr, i6, i7);
            if (read2 == -1) {
                if (this.f15182y != -1) {
                    throw new EOFException();
                }
                return -1;
            }
            this.f15169A += read2;
            y(read2);
            return read2;
        } catch (IOException e) {
            throw new Dx(2000, 2, e);
        }
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0447at
    public final Uri f() {
        HttpURLConnection httpURLConnection = this.f15177t;
        if (httpURLConnection == null) {
            return null;
        }
        return Uri.parse(httpURLConnection.getURL().toString());
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0447at
    public final void j() {
        HashSet hashSet = this.f15171C;
        try {
            InputStream inputStream = this.f15178u;
            if (inputStream != null) {
                int i6 = AbstractC1230sp.f14158a;
                try {
                    inputStream.close();
                } catch (IOException e) {
                    throw new Dx(2000, 3, e);
                }
            }
        } finally {
            this.f15178u = null;
            l();
            if (this.f15179v) {
                this.f15179v = false;
                g();
            }
            hashSet.clear();
        }
    }

    public final void l() {
        HttpURLConnection httpURLConnection = this.f15177t;
        if (httpURLConnection != null) {
            try {
                httpURLConnection.disconnect();
            } catch (Exception unused) {
                E1.k.f();
            }
            this.f15177t = null;
        }
    }
}
