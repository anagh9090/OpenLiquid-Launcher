package com.google.android.gms.internal.ads;

import android.net.Uri;
import android.text.TextUtils;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.RandomAccessFile;

/* renamed from: com.google.android.gms.internal.ads.jx, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0843jx extends Jr {

    /* renamed from: o, reason: collision with root package name */
    public RandomAccessFile f12722o;

    /* renamed from: p, reason: collision with root package name */
    public Uri f12723p;

    /* renamed from: q, reason: collision with root package name */
    public long f12724q;

    /* renamed from: r, reason: collision with root package name */
    public boolean f12725r;

    @Override // com.google.android.gms.internal.ads.InterfaceC0447at
    public final long d(C1455xu c1455xu) {
        boolean b2;
        Uri uri = c1455xu.f15463a;
        long j6 = c1455xu.f15465c;
        this.f12723p = uri;
        h(c1455xu);
        int i6 = 2006;
        try {
            String path = uri.getPath();
            if (path != null) {
                RandomAccessFile randomAccessFile = new RandomAccessFile(path, "r");
                this.f12722o = randomAccessFile;
                try {
                    randomAccessFile.seek(j6);
                    long j7 = c1455xu.f15466d;
                    if (j7 == -1) {
                        j7 = this.f12722o.length() - j6;
                    }
                    this.f12724q = j7;
                    if (j7 >= 0) {
                        this.f12725r = true;
                        k(c1455xu);
                        return this.f12724q;
                    }
                    throw new C1059ot(null, null, 2008);
                } catch (IOException e) {
                    throw new C1059ot(2000, e);
                }
            }
            throw null;
        } catch (FileNotFoundException e4) {
            if (TextUtils.isEmpty(uri.getQuery()) && TextUtils.isEmpty(uri.getFragment())) {
                int i7 = AbstractC1230sp.f14158a;
                b2 = Rw.b(e4.getCause());
                if (true != b2) {
                    i6 = 2005;
                }
                throw new C1059ot(i6, e4);
            }
            throw new C1059ot("uri has query and/or fragment, which are not supported. Did you call Uri.parse() on a string containing '?' or '#'? Use Uri.fromFile(new File(path)) to avoid this. path=" + uri.getPath() + ",query=" + uri.getQuery() + ",fragment=" + uri.getFragment(), e4, 1004);
        } catch (SecurityException e6) {
            throw new C1059ot(2006, e6);
        } catch (RuntimeException e7) {
            throw new C1059ot(2000, e7);
        }
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0469bE
    public final int e(byte[] bArr, int i6, int i7) {
        if (i7 == 0) {
            return 0;
        }
        long j6 = this.f12724q;
        if (j6 == 0) {
            return -1;
        }
        try {
            RandomAccessFile randomAccessFile = this.f12722o;
            int i8 = AbstractC1230sp.f14158a;
            int read = randomAccessFile.read(bArr, i6, (int) Math.min(j6, i7));
            if (read > 0) {
                this.f12724q -= read;
                y(read);
            }
            return read;
        } catch (IOException e) {
            throw new C1059ot(2000, e);
        }
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0447at
    public final Uri f() {
        return this.f12723p;
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0447at
    public final void j() {
        this.f12723p = null;
        try {
            try {
                RandomAccessFile randomAccessFile = this.f12722o;
                if (randomAccessFile != null) {
                    randomAccessFile.close();
                }
                this.f12722o = null;
                if (this.f12725r) {
                    this.f12725r = false;
                    g();
                }
            } catch (IOException e) {
                throw new C1059ot(2000, e);
            }
        } catch (Throwable th) {
            this.f12722o = null;
            if (this.f12725r) {
                this.f12725r = false;
                g();
            }
            throw th;
        }
    }
}
