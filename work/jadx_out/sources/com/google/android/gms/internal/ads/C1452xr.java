package com.google.android.gms.internal.ads;

import android.content.Context;
import android.content.res.AssetManager;
import android.net.Uri;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;

/* renamed from: com.google.android.gms.internal.ads.xr, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1452xr extends Jr {

    /* renamed from: o, reason: collision with root package name */
    public final AssetManager f15455o;

    /* renamed from: p, reason: collision with root package name */
    public Uri f15456p;

    /* renamed from: q, reason: collision with root package name */
    public InputStream f15457q;

    /* renamed from: r, reason: collision with root package name */
    public long f15458r;

    /* renamed from: s, reason: collision with root package name */
    public boolean f15459s;

    public C1452xr(Context context) {
        super(false);
        this.f15455o = context.getAssets();
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0447at
    public final long d(C1455xu c1455xu) {
        int i6;
        try {
            Uri uri = c1455xu.f15463a;
            long j6 = c1455xu.f15465c;
            this.f15456p = uri;
            String path = uri.getPath();
            if (path != null) {
                if (path.startsWith("/android_asset/")) {
                    path = path.substring(15);
                } else if (path.startsWith("/")) {
                    path = path.substring(1);
                }
                h(c1455xu);
                InputStream open = this.f15455o.open(path, 1);
                this.f15457q = open;
                if (open.skip(j6) >= j6) {
                    long j7 = c1455xu.f15466d;
                    if (j7 != -1) {
                        this.f15458r = j7;
                    } else {
                        long available = this.f15457q.available();
                        this.f15458r = available;
                        if (available == 2147483647L) {
                            this.f15458r = -1L;
                        }
                    }
                    this.f15459s = true;
                    k(c1455xu);
                    return this.f15458r;
                }
                throw new C1059ot(2008, (Exception) null);
            }
            throw null;
        } catch (C1013nr e) {
            throw e;
        } catch (IOException e4) {
            if (true != (e4 instanceof FileNotFoundException)) {
                i6 = 2000;
            } else {
                i6 = 2005;
            }
            throw new C1059ot(i6, e4);
        }
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0469bE
    public final int e(byte[] bArr, int i6, int i7) {
        if (i7 == 0) {
            return 0;
        }
        long j6 = this.f15458r;
        if (j6 != 0) {
            if (j6 != -1) {
                try {
                    i7 = (int) Math.min(j6, i7);
                } catch (IOException e) {
                    throw new C1059ot(2000, e);
                }
            }
            InputStream inputStream = this.f15457q;
            int i8 = AbstractC1230sp.f14158a;
            int read = inputStream.read(bArr, i6, i7);
            if (read != -1) {
                long j7 = this.f15458r;
                if (j7 != -1) {
                    this.f15458r = j7 - read;
                }
                y(read);
                return read;
            }
        }
        return -1;
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0447at
    public final Uri f() {
        return this.f15456p;
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0447at
    public final void j() {
        this.f15456p = null;
        try {
            try {
                InputStream inputStream = this.f15457q;
                if (inputStream != null) {
                    inputStream.close();
                }
                this.f15457q = null;
                if (this.f15459s) {
                    this.f15459s = false;
                    g();
                }
            } catch (IOException e) {
                throw new C1059ot(2000, e);
            }
        } catch (Throwable th) {
            this.f15457q = null;
            if (this.f15459s) {
                this.f15459s = false;
                g();
            }
            throw th;
        }
    }
}
