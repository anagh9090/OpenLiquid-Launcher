package com.google.android.gms.internal.ads;

import android.net.Uri;
import android.text.TextUtils;
import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import java.io.SequenceInputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.ArrayDeque;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* renamed from: com.google.android.gms.internal.ads.De, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0272De extends Jr implements InterfaceC1371vy {

    /* renamed from: F, reason: collision with root package name */
    public static final Pattern f7635F = Pattern.compile("^bytes (\\d+)-(\\d+)/(\\d+)$");

    /* renamed from: A, reason: collision with root package name */
    public long f7636A;

    /* renamed from: B, reason: collision with root package name */
    public long f7637B;

    /* renamed from: C, reason: collision with root package name */
    public long f7638C;

    /* renamed from: D, reason: collision with root package name */
    public final long f7639D;

    /* renamed from: E, reason: collision with root package name */
    public final long f7640E;

    /* renamed from: o, reason: collision with root package name */
    public final int f7641o;

    /* renamed from: p, reason: collision with root package name */
    public final int f7642p;

    /* renamed from: q, reason: collision with root package name */
    public final String f7643q;

    /* renamed from: r, reason: collision with root package name */
    public final C1064oy f7644r;

    /* renamed from: s, reason: collision with root package name */
    public C1455xu f7645s;

    /* renamed from: t, reason: collision with root package name */
    public HttpURLConnection f7646t;

    /* renamed from: u, reason: collision with root package name */
    public final ArrayDeque f7647u;

    /* renamed from: v, reason: collision with root package name */
    public InputStream f7648v;

    /* renamed from: w, reason: collision with root package name */
    public boolean f7649w;

    /* renamed from: x, reason: collision with root package name */
    public int f7650x;

    /* renamed from: y, reason: collision with root package name */
    public long f7651y;

    /* renamed from: z, reason: collision with root package name */
    public long f7652z;

    public C0272De(String str, C0258Be c0258Be, int i6, int i7, long j6, long j7) {
        super(true);
        if (!TextUtils.isEmpty(str)) {
            this.f7643q = str;
            this.f7644r = new C1064oy();
            this.f7641o = i6;
            this.f7642p = i7;
            this.f7647u = new ArrayDeque();
            this.f7639D = j6;
            this.f7640E = j7;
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
        HttpURLConnection httpURLConnection = this.f7646t;
        if (httpURLConnection == null) {
            return null;
        }
        return httpURLConnection.getHeaderFields();
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0447at
    public final long d(C1455xu c1455xu) {
        this.f7645s = c1455xu;
        this.f7652z = 0L;
        long j6 = c1455xu.f15465c;
        long j7 = this.f7639D;
        long j8 = c1455xu.f15466d;
        if (j8 != -1) {
            j7 = Math.min(j7, j8);
        }
        this.f7636A = j6;
        HttpURLConnection l2 = l(1, j6, (j7 + j6) - 1);
        this.f7646t = l2;
        String headerField = l2.getHeaderField("Content-Range");
        if (!TextUtils.isEmpty(headerField)) {
            Matcher matcher = f7635F.matcher(headerField);
            if (matcher.find()) {
                try {
                    Long.parseLong(matcher.group(1));
                    long parseLong = Long.parseLong(matcher.group(2));
                    long parseLong2 = Long.parseLong(matcher.group(3));
                    if (j8 != -1) {
                        this.f7651y = j8;
                        this.f7637B = Math.max(parseLong, (this.f7636A + j8) - 1);
                    } else {
                        this.f7651y = parseLong2 - this.f7636A;
                        this.f7637B = parseLong2 - 1;
                    }
                    this.f7638C = parseLong;
                    this.f7649w = true;
                    k(c1455xu);
                    return this.f7651y;
                } catch (NumberFormatException unused) {
                    E1.k.e("Unexpected Content-Range [" + headerField + "]");
                }
            }
        }
        throw new Dx("Invalid content range: ".concat(String.valueOf(headerField)), 2000, 1);
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0469bE
    public final int e(byte[] bArr, int i6, int i7) {
        if (i7 == 0) {
            return 0;
        }
        try {
            long j6 = this.f7651y;
            long j7 = this.f7652z;
            if (j6 - j7 == 0) {
                return -1;
            }
            long j8 = this.f7636A + j7;
            long j9 = i7;
            long j10 = j8 + j9 + this.f7640E;
            long j11 = this.f7638C;
            long j12 = j11 + 1;
            if (j10 > j12) {
                long j13 = this.f7637B;
                if (j11 < j13) {
                    long min = Math.min(j13, Math.max(((this.f7639D + j12) - r4) - 1, (-1) + j12 + j9));
                    l(2, j12, min);
                    this.f7638C = min;
                    j11 = min;
                }
            }
            int read = this.f7648v.read(bArr, i6, (int) Math.min(j9, ((j11 + 1) - this.f7636A) - this.f7652z));
            if (read != -1) {
                this.f7652z += read;
                y(read);
                return read;
            }
            throw new EOFException();
        } catch (IOException e) {
            throw new Dx(2000, 2, e);
        }
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0447at
    public final Uri f() {
        HttpURLConnection httpURLConnection = this.f7646t;
        if (httpURLConnection == null) {
            return null;
        }
        return Uri.parse(httpURLConnection.getURL().toString());
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0447at
    public final void j() {
        try {
            InputStream inputStream = this.f7648v;
            if (inputStream != null) {
                try {
                    inputStream.close();
                } catch (IOException e) {
                    throw new Dx(2000, 3, e);
                }
            }
        } finally {
            this.f7648v = null;
            m();
            if (this.f7649w) {
                this.f7649w = false;
                g();
            }
        }
    }

    public final HttpURLConnection l(int i6, long j6, long j7) {
        String uri = this.f7645s.f15463a.toString();
        try {
            HttpURLConnection httpURLConnection = (HttpURLConnection) new URL(uri).openConnection();
            httpURLConnection.setConnectTimeout(this.f7641o);
            httpURLConnection.setReadTimeout(this.f7642p);
            for (Map.Entry entry : this.f7644r.b().entrySet()) {
                httpURLConnection.setRequestProperty((String) entry.getKey(), (String) entry.getValue());
            }
            httpURLConnection.setRequestProperty("Range", "bytes=" + j6 + "-" + j7);
            httpURLConnection.setRequestProperty("User-Agent", this.f7643q);
            httpURLConnection.setRequestProperty("Accept-Encoding", "identity");
            httpURLConnection.setRequestMethod("GET");
            httpURLConnection.connect();
            this.f7647u.add(httpURLConnection);
            String uri2 = this.f7645s.f15463a.toString();
            try {
                int responseCode = httpURLConnection.getResponseCode();
                this.f7650x = responseCode;
                if (responseCode >= 200 && responseCode <= 299) {
                    try {
                        InputStream inputStream = httpURLConnection.getInputStream();
                        if (this.f7648v != null) {
                            inputStream = new SequenceInputStream(this.f7648v, inputStream);
                        }
                        this.f7648v = inputStream;
                        return httpURLConnection;
                    } catch (IOException e) {
                        m();
                        throw new Dx(2000, i6, e);
                    }
                }
                httpURLConnection.getHeaderFields();
                m();
                throw new Dx(Up.j(this.f7650x, "Response code: "), 2000, i6);
            } catch (IOException e4) {
                m();
                throw new Dx("Unable to connect to ".concat(String.valueOf(uri2)), e4, 2000, i6);
            }
        } catch (IOException e6) {
            throw new Dx("Unable to connect to ".concat(String.valueOf(uri)), e6, 2000, i6);
        }
    }

    public final void m() {
        while (true) {
            ArrayDeque arrayDeque = this.f7647u;
            if (!arrayDeque.isEmpty()) {
                try {
                    ((HttpURLConnection) arrayDeque.remove()).disconnect();
                } catch (Exception unused) {
                    E1.k.f();
                }
            } else {
                this.f7646t = null;
                return;
            }
        }
    }
}
